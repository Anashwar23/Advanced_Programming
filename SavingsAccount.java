package bank;

public class SavingsAccount extends Account implements InterestBearing {
  private static final double RATE = 0.03;

  public SavingsAccount(Customer owner, double start) {
    super(owner, start);
  }

  @Override
  public String typeName() { return "Savings"; }

  // no overdraft on savings
  @Override
  protected boolean canWithdraw(double amount) {
    return amount <= getBalance();
  }

  @Override
  public double getInterestRate() { return RATE; }

  @Override
  public void addInterest() {
    double interest = Math.round(getBalance() * RATE / 12 * 100) / 100.0;
    if (interest > 0) {
      credit(interest, TransactionType.INTEREST);
    }
  }

  @Override
  public void monthEnd() {
    addInterest();
  }
}
