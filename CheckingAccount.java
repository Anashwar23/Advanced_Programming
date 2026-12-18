package bank;

public class CheckingAccount extends Account {
  private static final double OVERDRAFT = 200.00;
  private static final double FEE = 5.00;

  public CheckingAccount(Customer owner, double start) {
    super(owner, start);
  }

  @Override
  public String typeName() { return "Checking"; }

  // balance may go below zero, but not past the overdraft
  @Override
  protected boolean canWithdraw(double amount) {
    return getBalance() - amount >= -OVERDRAFT;
  }

  @Override
  public void monthEnd() {
    debit(FEE, TransactionType.FEE);
  }

  public double getOverdraftLimit() { return OVERDRAFT; }
}
