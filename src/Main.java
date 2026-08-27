import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);
        String filePath = "src/Accounts.txt";
        boolean isRunning = true;
        int options;
        ArrayList <Account> accounts = new ArrayList<>();
        loadAccounts(accounts,filePath,scanner);

        System.out.println("========================");
        System.out.println("  BANK ACCOUNT MANAGER  ");
        System.out.println("========================");

        do {
            System.out.println("------------------------");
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

                    saveAccounts(accounts, filePath);
                }
                case 2 -> {
                    Account found = findAccount(accounts,scanner);
                    if (found != null){
                        found.deposit();
                        saveAccounts(accounts,filePath);
                    }
                    else {
                        System.out.println("Account not found!");
                    }
                }
                case 3 -> {
                    Account found = findAccount(accounts,scanner);
                    if (found != null){
                        found.withdraw();
                        saveAccounts(accounts,filePath);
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
                    else {
                        System.out.println("Account not found!");
                    }
                }
                case 5 -> {
                    Account found = findAccount(accounts,scanner);
                        if (found != null){
                            found.viewAccount();
                        }
                        else {
                            System.out.println("Account not found!");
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

        System.out.println("Exiting the program...");

    }
    static Account findAccount(ArrayList<Account> accounts,Scanner scanner){
        System.out.print("Enter account ID: ");
        String searchId = scanner.nextLine();

        for (Account account : accounts){
            if (account.id.equals(searchId)){
                return account;
            }
        }
        return null;
    }
    static void saveAccounts(ArrayList<Account> accounts,String filePath){
        try(FileWriter writer = new FileWriter(filePath)){

            for(Account account : accounts){
                writer.write(
                        account.name + "|" +
                                account.lastname + "|" +
                                account.id + "|" +
                                account.email + "|" +
                                account.balance + "\n"
                );
            }
        }
        catch (FileNotFoundException e){
            System.out.println("File not found!");
        }
        catch (IOException e){
            System.out.println("Something went wrong!");
        }
    }
    static void loadAccounts(ArrayList<Account> accounts,String filePath, Scanner scanner){
        String line;
        try(BufferedReader reader = new BufferedReader(new FileReader(filePath))){
            while ((line = reader.readLine()) != null){
                String[] parts = line.split("\\|");

                String name = parts[0];
                String lastname = parts[1];
                String id = parts[2];
                String email = parts[3];
                double balance = Double.parseDouble(parts[4]);

                Account account = new Account(name,lastname,id,email,balance,scanner);
                accounts.add(account);
            }
        }
        catch (IOException e){
            System.out.println("Something went wrong!");
        }
    }
}
