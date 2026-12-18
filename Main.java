package bank;

import java.util.Scanner;

public class Main {
  private static final Scanner in = new Scanner(System.in);
  private static final Bank bank = new Bank("OOP Demo Bank");

  public static void main(String[] args) {
    System.out.println("=== " + bank.getName() + " ===");
    while (true) {
      printMenu();
      String choice = ask("Choose");
      if (choice == null) return;
      try {
        switch (choice.trim()) {
          case "1": addCustomer(); break;
          case "2": openAccount(); break;
          case "3": deposit(); break;
          case "4": withdraw(); break;
          case "5": transfer(); break;
          case "6": showAccount(); break;
          case "7": listAccounts(); break;
          case "8": monthEnd(); break;
          case "9": loadDemoData(); break;
          case "0":
            System.out.println("Goodbye!");
            return;
          default:
            System.out.println("Unknown option.");
        }
      } catch (InsufficientFundsException e) {
        System.out.println("! Refused: " + e.getMessage());
      } catch (IllegalArgumentException e) {
        System.out.println("! " + e.getMessage());
      }
    }
  }

  private static void printMenu() {
    System.out.println();
    System.out.println("1) Add customer     2) Open account    3) Deposit      4) Withdraw");
    System.out.println("5) Transfer         6) Account details 7) List all     8) Run month end");
    System.out.println("9) Load demo data   0) Exit");
  }

  private static void addCustomer() {
    Customer c = bank.addCustomer(ask("Name"), ask("E-mail"));
    System.out.println("Added customer " + c);
  }

  private static void openAccount() {
    Customer owner = bank.findCustomer(askInt("Customer id"));
    boolean savings = askInt("Type (1 = Savings, 2 = Checking)") == 1;
    Account a = bank.openAccount(owner, savings, askDouble("Opening deposit"));
    System.out.println("Opened: " + a);
  }

  private static void deposit() {
    Account a = bank.findAccount(ask("Account number"));
    a.deposit(askDouble("Amount"));
    System.out.println("New balance: " + money(a.getBalance()));
  }

  private static void withdraw() throws InsufficientFundsException {
    Account a = bank.findAccount(ask("Account number"));
    a.withdraw(askDouble("Amount"));
    System.out.println("New balance: " + money(a.getBalance()));
  }

  private static void transfer() throws InsufficientFundsException {
    Account from = bank.findAccount(ask("From account"));
    Account to = bank.findAccount(ask("To account"));
    bank.transfer(from, to, askDouble("Amount"));
    System.out.println("Transferred. " + from.getNumber() + ": " + money(from.getBalance())
        + ", " + to.getNumber() + ": " + money(to.getBalance()));
  }

  private static void showAccount() {
    Account a = bank.findAccount(ask("Account number"));
    System.out.println(a);
    if (a instanceof InterestBearing) {
      System.out.printf("Interest rate: %.1f%% per year%n", ((InterestBearing) a).getInterestRate() * 100);
    }
    if (a instanceof CheckingAccount) {
      System.out.printf("Overdraft limit: %.2f%n", ((CheckingAccount) a).getOverdraftLimit());
    }
    System.out.println("History:");
    for (Transaction t : a.getHistory()) {
      System.out.println("  " + t);
    }
  }

  private static void listAccounts() {
    if (bank.allAccounts().isEmpty()) {
      System.out.println("No accounts yet.");
      return;
    }
    for (Customer c : bank.getCustomers()) {
      System.out.println(c + "  (total " + money(c.getTotalBalance()) + ")");
      for (Account a : c.getAccounts()) {
        System.out.println("   " + a);
      }
    }
  }

  private static void monthEnd() {
    System.out.println("Month end: interest is paid on savings, fees are charged on checking.");
    bank.monthEnd();
    listAccounts();
  }

  private static void loadDemoData() {
    if (!bank.getCustomers().isEmpty()) {
      System.out.println("Demo data not loaded: the bank already has customers.");
      return;
    }
    Customer ahmed = bank.addCustomer("Ahmed Ali", "ahmed.ali@yahoo.com");
    Customer stephanie = bank.addCustomer("Stephanie Beatriz", "stephanie.beatriz@gmail.com");
    Customer abby = bank.addCustomer("Abby Singh", "abby.singh@outlook.com");
    bank.openAccount(ahmed, true, 1500);
    bank.openAccount(stephanie, false, 300);
    bank.openAccount(abby, false, 50);
    System.out.println("Demo data loaded.");
    listAccounts();
  }

  private static String money(double value) {
    return String.format("%.2f", value);
  }

  private static String ask(String prompt) {
    System.out.print(prompt + ": ");
    return in.hasNextLine() ? in.nextLine() : null;
  }

  private static int askInt(String prompt) {
    while (true) {
      String s = ask(prompt);
      if (s == null) throw new IllegalArgumentException("Input ended.");
      try {
        return Integer.parseInt(s.trim());
      } catch (NumberFormatException e) {
        System.out.println("Please enter a whole number.");
      }
    }
  }

  private static double askDouble(String prompt) {
    while (true) {
      String s = ask(prompt);
      if (s == null) throw new IllegalArgumentException("Input ended.");
      try {
        return Double.parseDouble(s.trim());
      } catch (NumberFormatException e) {
        System.out.println("Please enter a number.");
      }
    }
  }
}
