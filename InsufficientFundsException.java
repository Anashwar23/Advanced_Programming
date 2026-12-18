package bank;

// Checked exception, so whoever calls withdraw() has to handle it.
public class InsufficientFundsException extends Exception {
  private static final long serialVersionUID = 1L;

  public InsufficientFundsException(String number, double requested, double balance) {
    super(String.format("Account %s cannot pay %.2f (balance %.2f).", number, requested, balance));
  }
}
