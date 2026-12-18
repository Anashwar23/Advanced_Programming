package bank;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Base class of every account. The balance is private and only changes through
// deposit, withdraw, or the protected credit/debit helpers below.
public abstract class Account {
  private static int nextNumber = 1001;

  private final String number;
  private final Customer owner;
  private double balance;
  private final List<Transaction> history = new ArrayList<>();

  protected Account(Customer owner, double start) {
    if (owner == null) {
      throw new IllegalArgumentException("An account needs an owner.");
    }
    if (start < 0) {
      throw new IllegalArgumentException("Opening deposit cannot be negative.");
    }
    this.number = "AC" + nextNumber++;
    this.owner = owner;
    if (start > 0) {
      credit(start, TransactionType.DEPOSIT);
    }
  }

  public String getNumber() { return number; }
  public Customer getOwner() { return owner; }
  public double getBalance() { return balance; }

  public List<Transaction> getHistory() {
    return Collections.unmodifiableList(history);
  }

  public void deposit(double amount) {
    if (amount <= 0) {
      throw new IllegalArgumentException("Deposit must be greater than zero.");
    }
    credit(amount, TransactionType.DEPOSIT);
  }

  public void withdraw(double amount) throws InsufficientFundsException {
    if (amount <= 0) {
      throw new IllegalArgumentException("Withdrawal must be greater than zero.");
    }
    if (!canWithdraw(amount)) {
      throw new InsufficientFundsException(number, amount, balance);
    }
    debit(amount, TransactionType.WITHDRAWAL);
  }

  // Each account type fills these in.
  public abstract String typeName();
  protected abstract boolean canWithdraw(double amount);
  public abstract void monthEnd();

  protected final void credit(double amount, TransactionType type) {
    balance += amount;
    history.add(new Transaction(type, amount, balance));
  }

  protected final void debit(double amount, TransactionType type) {
    balance -= amount;
    history.add(new Transaction(type, amount, balance));
  }

  @Override
  public String toString() {
    return String.format("%s  %-9s %-18s balance: %9.2f", number, typeName(), owner.getName(), balance);
  }
}
