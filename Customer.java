package bank;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Customer {
  private static int nextId = 1;

  private final int id;
  private String name;
  private String email;
  private final List<Account> accounts = new ArrayList<>();

  public Customer(String name, String email) {
    this.id = nextId++;
    setName(name);
    setEmail(email);
  }

  public int getId() { return id; }
  public String getName() { return name; }
  public String getEmail() { return email; }

  public final void setName(String name) {
    if (name == null || name.trim().isEmpty()) {
      throw new IllegalArgumentException("Name must not be empty.");
    }
    this.name = name.trim();
  }

  public final void setEmail(String email) {
    if (email == null || !email.contains("@")) {
      throw new IllegalArgumentException("E-mail must contain '@'.");
    }
    this.email = email.trim();
  }

  void addAccount(Account account) {
    accounts.add(account);
  }

  public List<Account> getAccounts() {
    return Collections.unmodifiableList(accounts);
  }

  public double getTotalBalance() {
    double total = 0;
    for (Account a : accounts) {
      total += a.getBalance();
    }
    return total;
  }

  @Override
  public String toString() {
    return "#" + id + " " + name + " <" + email + ">";
  }
}
