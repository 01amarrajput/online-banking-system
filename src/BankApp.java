import java.util.Scanner;

public class BankApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank();
        int choice;

        do {
            System.out.println("\n===== ONLINE BANKING SYSTEM =====");
            System.out.println("1. Create Account");
            System.out.println("2. Balance Inquiry");
            System.out.println("3. Deposit");
            System.out.println("4. Withdraw");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            try {
                switch (choice) {
                    case 1:
                        System.out.print("Account Number: ");
                        int accNo = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Customer Name: ");
                        String name = sc.nextLine();
                        System.out.print("Initial Balance: ");
                        double bal = sc.nextDouble();
                        bank.createAccount(accNo, name, bal);
                        break;

                    case 2:
                        System.out.print("Account Number: ");
                        System.out.println("Balance: " +
                                bank.getAccount(sc.nextInt()).getBalance());
                        break;

                    case 3:
                        System.out.print("Account Number: ");
                        int dAcc = sc.nextInt();
                        System.out.print("Amount: ");
                        bank.getAccount(dAcc).deposit(sc.nextDouble());
                        System.out.println("Deposit successful.");
                        break;

                    case 4:
                        System.out.print("Account Number: ");
                        int wAcc = sc.nextInt();
                        System.out.print("Amount: ");
                        bank.getAccount(wAcc).withdraw(sc.nextDouble());
                        System.out.println("Withdrawal successful.");
                        break;

                    case 5:
                        System.out.println("Thank you for using Online Banking System.");
                        break;

                    default:
                        System.out.println("Invalid choice.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        } while (choice != 5);

        sc.close();
    }
}
