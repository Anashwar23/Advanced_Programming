package bank;

import java.util.ArrayList;
import java.util.List;

public class Bank {
  private final String name;
  private final List<Customer> customers = new ArrayList<>();

  public Bank(String name) {
    this.name = name;
  }

  public String getName() { return name; }

  public Customer addCustomer(String customerName, String email) {
    Customer c = new Customer(customerName, email);
    customers.add(c);
    return c;
  }

  public Customer findCustomer(int id) {
    for (Customer c : customers) {
      if (c.getId() == id) return c;
    }
    throw new IllegalArgumentException("No customer with id " + id + ".");
  }

  public Account openAccount(Customer owner, boolean savings, double start) {
    Account account;
    if (savings) {
      account = new SavingsAccount(owner, start);
    } else {
      account = new CheckingAccount(owner, start);
    }
    owner.addAccount(account);
    return account;
  }

  public List<Account> allAccounts() {
    List<Account> all = new ArrayList<>();
    for (Customer c : customers) {
      all.addAll(c.getAccounts());
    }
    return all;
  }

  public Account findAccount(String number) {
    for (Account a : allAccounts()) {
      if (a.getNumber().equalsIgnoreCase(number.trim())) return a;
    }
    throw new IllegalArgumentException("No account " + number + ".");
  }

  public void transfer(Account from, Account to, double amount) throws InsufficientFundsException {
    if (from == to) {
      throw new IllegalArgumentException("Cannot transfer to the same account.");
    }
    from.withdraw(amount);   // if this throws, the deposit below never runs
    to.deposit(amount);
  }

  // Same call on every account; savings and checking each do their own thing.
  public void monthEnd() {
    for (Account a : allAccounts()) {
      a.monthEnd();
    }
  }

  public List<Customer> getCustomers() {
    return new ArrayList<>(customers);
  }
}
