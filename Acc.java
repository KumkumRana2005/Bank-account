import java.util.*;

class Bank_Acc {
    private String Acc_holder_name;
    private String Acc_num;
    private double balance;

    // Constructor
    public Bank_Acc(String Acc_holder_name, String Acc_num, double balance) {
        this.Acc_holder_name = Acc_holder_name;
        this.Acc_num = Acc_num;
        this.balance = balance;
    }

    // Deposit money
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Rs." + amount + " Deposited");
        } else {
            System.out.println("Error: Invalid deposit amount!");
        }
    }

    // Withdraw money
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Rs." + amount + " Withdrawn");
        } else {
            System.out.println("Insufficient Balance or Invalid amount!");
        }
    }

    // Check balance
    public void checkBalance() {
        System.out.println("Current Balance : " + balance);
    }

    // Show account details
    public String showAccountDetails() {
        return "Account Holder : " + Acc_holder_name +
               ", Account Number : " + Acc_num +
               ", Balance : " + balance;
    }

    public String getAcc_num() {
        return Acc_num;
    }
}

public class Acc {
    // Validation
    public static boolean isValidName(String name) {
        return name.matches("[a-zA-Z ]+");  // letters + spaces allowed
    }

    public static boolean isValidAcc_num(String accNo) {
        return accNo.matches("\\d{6,10}"); // 6 to 10 digits
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of users: ");
        int n = sc.nextInt();
        sc.nextLine();

        Bank_Acc[] accounts = new Bank_Acc[n];

        // Collect details
        for (int i = 0; i < n; i++) {
            System.out.println("ENTER USER DETAILS");

            System.out.print("Enter Account Holder Name: ");
            String name = sc.nextLine();
            while (!isValidName(name)) {
                System.out.print("Error: name must contain only letters! Enter again: ");
                name = sc.nextLine();
            }

            System.out.print("Enter Account Number (6-10 digits): ");
            String accNo = sc.nextLine();
            while (!isValidAcc_num(accNo)) {
                System.out.print("Error: Account number must be 6-10 digits! Enter again: ");
                accNo = sc.nextLine();
            }

            System.out.print("Enter initial Balance: ");
            while (!sc.hasNextDouble()) {
                System.out.print("Error: Balance must be a number! Enter again: ");
                sc.next();
            }
            double balance = sc.nextDouble();
            sc.nextLine();

            accounts[i] = new Bank_Acc(name, accNo, balance);
            System.out.println("Balance = " + balance);
        }

        int choice;
        do {
            System.out.println("\nWELCOME TO THE BANK ACCOUNT");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Account Details");
            System.out.println("5. Show All Accounts");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            Bank_Acc currAcc = null;

            if (choice >= 1 && choice <= 4) {
                System.out.print("Enter Account Number: ");
                String acc_No = sc.nextLine();
                for (Bank_Acc acc : accounts) {
                    if (acc.getAcc_num().equals(acc_No)) {
                        currAcc = acc;
                        break;
                    }
                }
                if (currAcc == null) {
                    System.out.println("Account not found!!");
                }
            }

            switch (choice) {
                case 1:
                    if (currAcc != null) {
                        System.out.print("Enter deposit amount: ");
                        double dep = sc.nextDouble();
                        sc.nextLine();
                        currAcc.deposit(dep);
                    }
                    break;

                case 2:
                    if (currAcc != null) {
                        System.out.print("Enter withdrawal amount: ");
                        double wd = sc.nextDouble();
                        sc.nextLine();
                        currAcc.withdraw(wd);
                    }
                    break;

                case 3:
                    if (currAcc != null) {
                        currAcc.checkBalance();
                    }
                    break;

                case 4:
                    if (currAcc != null) {
                        System.out.println(currAcc.showAccountDetails());
                    }
                    break;

                case 5:
                    System.out.println("---- All Accounts ----");
                    for (Bank_Acc acc : accounts) {
                        System.out.println(acc.showAccountDetails());
                    }
                    break;

                case 6:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 6);
    }
}


























