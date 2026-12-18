package bank;

// One line of an account's history. No setters, so it can't change after it is created.
public class Transaction {
  private final TransactionType type;
  private final double amount;
  private final double balanceAfter;

  public Transaction(TransactionType type, double amount, double balanceAfter) {
    this.type = type;
    this.amount = amount;
    this.balanceAfter = balanceAfter;
  }

  public TransactionType getType() { return type; }
  public double getAmount() { return amount; }
  public double getBalanceAfter() { return balanceAfter; }

  @Override
  public String toString() {
    return String.format("%-11s %9.2f   balance: %9.2f", type, amount, balanceAfter);
  }
}
