import java.util.Scanner;
public class Account {

    String name;
    String lastname;
    double balance;
    String id;
    String email;
    Scanner scanner;

    Account(Scanner scanner ){
        this.scanner = scanner;
    }
    Account(String name, String lastname, String id, String email, double balance,Scanner scanner){
        this.name = name;
        this.lastname = lastname;
        this.id = id;
        this.email = email;
        this.balance = balance;
        this.scanner = scanner;
    }

    void createAccount(){
        System.out.print("Enter your name: ");
        name = scanner.nextLine();
        System.out.print("Enter your lastname: ");
        lastname = scanner.nextLine();
        while (true){
            System.out.print("Enter your ID(5 digits): ");
            id = scanner.nextLine();
            if (id.matches("\\d{5}")) {
                break;
            }
            else {
                System.out.println("Error: ID must contain exactly 5 digits.");
            }
        }
        while (true) {
            System.out.print("Enter your email: ");
            email = scanner.nextLine();

            if (email.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
                break;
            }
            System.out.println("Invalid email format. Example: user@example.com");
        }


    }
    void deposit(){
        while (true){
            System.out.print("Enter amount to deposit: ");
            double amount = scanner.nextDouble();
            if (amount > 0){
                balance += amount;
                System.out.printf("Successfully added %.2f$ to the balance!\n",amount);
                return;
            }
            else {
                System.out.println("Amount cant be 0 or negative!");
            }
        }
    }
    void withdraw(){
        while (true) {
            System.out.print("Enter amount to withdraw: ");
            double amount = scanner.nextDouble();
            if (amount <= balance && amount >= 0){
                balance -= amount;
                System.out.printf("Successfully withdraw %.2f$\n",amount);
                return;
            }
            else {
                System.out.println("Not enough funds on balance!");
            }

        }
    }
    void checkBalance(){
        System.out.println("Your balance is: " + balance + "$");
    }
    void viewAccount(){
        System.out.println("Name: " + name + " " + lastname);
        System.out.println("ID: " + id);
        System.out.println("Email: " + email);
        System.out.printf("Balance: %.2f$\n",balance);
    }

}

