package bank;

// Anything that earns interest can implement this.
public interface InterestBearing {
  double getInterestRate();   // yearly, e.g. 0.03 = 3%
  void addInterest();         // one month of interest
}
