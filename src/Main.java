import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);
        boolean isRunning = true;
        int options;
        ArrayList <Account> accounts = new ArrayList<>();

        System.out.println("========================");
        System.out.println("  BANK ACCOUNT MANAGER  ");
        System.out.println("========================");

        do {
            System.out.println("1. Create account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check balance");
            System.out.println("5. View account");
            System.out.println("6. View all accounts");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");
            options = scanner.nextInt();
            scanner.nextLine();

            switch (options){
                case 1 ->{
                    Account newAccount = new Account(scanner);
                    newAccount.createAccount();
                    accounts.add(newAccount);
                }
                case 2 -> {
                    Account found = findAccount(accounts,scanner);
                    if (found != null){
                        found.deposit();
                    }
                    else {
                        System.out.println("Account not found!");
                    }
                }
                case 3 -> {
                    Account found = findAccount(accounts,scanner);
                    if (found != null){
                        found.withdraw();
                    }
                    else {
                        System.out.println("Account not found!");
                    }
                }
                case 4 -> {
                    Account found = findAccount(accounts,scanner);
                    if (found != null){
                        found.checkBalance();
                    }
                }
                case 5 -> {
                    Account found = findAccount(accounts,scanner);
                        if (found != null){
                            found.viewAccount();
                        }

                }
                case 6 -> {
                    for (Account account : accounts){
                        account.viewAccount();
                    }
                }
                case 7 -> isRunning = false;
                default -> System.out.println("Wrong input! Please enter numbers 1 to 7");
            }

        }while (isRunning);

    }
    static Account findAccount(ArrayList<Account> accounts,Scanner scanner){
        System.out.println("Enter account ID: ");
        String searchId = scanner.nextLine();

        for (Account account : accounts){
            if (account.id.equals(searchId)){
                return account;
            }
        }
        return null;
    }
}
