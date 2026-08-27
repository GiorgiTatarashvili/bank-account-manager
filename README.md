# Bank Account Manager

a simple console application for managing multiple bank accounts. i built it to practice Java OOP, Arraylist and searching through objects

## Features
- Create a new account (name, last name, ID, email)
- Deposit money into an existing account
- Withdraw money from an existing account (with balance validation)
- Check the balance of a specific account
- View full details of a specific account
- View all accounts at once
- and at last Exit

## How it works
- Each account is represented by an Account object with its own independent balance and details
- all created accounts are stored in an Arraylist<Account> and then into the file Accounts.txt as text
- Accounts are found by searching the list for matching ID
- Input is validated for ID format (5 digits) and email format before an account can be created

## Technologies used
- Java
- ArrayList
- Scanner for user input
- Basic OOP
- File I/O for saving/loading accounts
