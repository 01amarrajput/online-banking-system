import java.util.*;

public class Bank {

    private Map<Integer, Account> accounts = new HashMap<>();

    public void createAccount(int accNo, String name, double balance) {
        if (accounts.containsKey(accNo)) {
            throw new IllegalArgumentException("Account already exists");
        }
        accounts.put(accNo, new Account(accNo, name, balance));
        System.out.println("Account created successfully.");
    }

    public Account getAccount(int accNo) {
        Account acc = accounts.get(accNo);
        if (acc == null) {
            throw new IllegalArgumentException("Account not found");
        }
        return acc;
    }
}
