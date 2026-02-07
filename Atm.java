package com;


	import java.util.*;

	// -------------------- Abstraction --------------------
	interface ATMOperations {
	    void checkBalance();
	    void deposit(double amount);
	    void withdraw(double amount);
	    void miniStatement();
	}

	// -------------------- Account Class --------------------
	class Account {
	    private String cardNumber;
	    private int pin;
	    private double balance;
	    private List<String> transactions = new ArrayList<>();

	    Account(String cardNumber, int pin, double balance) {
	        this.cardNumber = cardNumber;
	        this.pin = pin;
	        this.balance = balance;
	    }

	    public String getCardNumber() {
	        return cardNumber;
	    }

	    public boolean validatePin(int inputPin) {
	        return pin == inputPin;
	    }

	    protected double getBalance() {
	        return balance;
	    }

	    protected void setBalance(double balance) {
	        this.balance = balance;
	    }

	    protected void addTransaction(String txn) {
	        transactions.add(txn);
	    }

	    protected List<String> getTransactions() {
	        return transactions;
	    }
	}

	// -------------------- ATM Class --------------------
	class ATM extends Account implements ATMOperations {

	    ATM(String cardNumber, int pin, double balance) {
	        super(cardNumber, pin, balance);
	    }

	    public void checkBalance() {
	        System.out.println("Available Balance: ₹" + getBalance());
	    }

	    public void deposit(double amount) {
	        if (amount <= 0)
	            throw new IllegalArgumentException("Invalid deposit amount");

	        setBalance(getBalance() + amount);
	        addTransaction("Deposited ₹" + amount);
	        System.out.println("Deposit Successful");
	    }

	    public void withdraw(double amount) {
	        if (amount <= 0)
	            throw new IllegalArgumentException("Invalid withdrawal amount");

	        if (amount > getBalance())
	            throw new IllegalArgumentException("Insufficient Balance");

	        setBalance(getBalance() - amount);
	        addTransaction("Withdrawn ₹" + amount);
	        System.out.println("Please collect your cash");
	    }

	    public void miniStatement() {
	        System.out.println("\n--- Mini Statement ---");
	        if (getTransactions().isEmpty()) {
	            System.out.println("No transactions yet");
	        } else {
	            for (String txn : getTransactions()) {
	                System.out.println(txn);
	            }
	        }
	    }
	}

	// -------------------- Main Class --------------------
	public class Atm {
	    static Map<String, ATM> accounts = new HashMap<>();

	    public static void main(String[] args) {

	        // Dummy Accounts (like bank database)
	        accounts.put("123456789012", new ATM("123456789012", 1234, 25000));
	        accounts.put("987654321098", new ATM("987654321098", 4321, 50000));

	        Scanner sc = new Scanner(System.in);

	        System.out.println("===== WELCOME TO ATM =====");

	        System.out.print("Enter Card Number: ");
	        String card = sc.next();

	        ATM atm = accounts.get(card);

	        if (atm == null) {
	            System.out.println("Invalid Card");
	            return;
	        }

	        int attempts = 3;
	        boolean authenticated = false;

	        while (attempts > 0) {
	            System.out.print("Enter PIN: ");
	            int pin = sc.nextInt();

	            if (atm.validatePin(pin)) {
	                authenticated = true;
	                break;
	            } else {
	                attempts--;
	                System.out.println("Wrong PIN. Attempts left: " + attempts);
	            }
	        }

	        if (!authenticated) {
	            System.out.println("Card Blocked. Contact Bank.");
	            return;
	        }

	        while (true) {
	            System.out.println("\n--- ATM MENU ---");
	            System.out.println("1. Balance Inquiry");
	            System.out.println("2. Deposit");
	            System.out.println("3. Withdraw");
	            System.out.println("4. Mini Statement");
	            System.out.println("5. Logout");
	            System.out.print("Choose option: ");

	            int choice = sc.nextInt();

	            try {
	                switch (choice) {
	                    case 1 -> atm.checkBalance();

	                    case 2 -> {
	                        System.out.print("Enter amount: ");
	                        atm.deposit(sc.nextDouble());
	                    }

	                    case 3 -> {
	                        System.out.print("Enter amount: ");
	                        atm.withdraw(sc.nextDouble());
	                    }

	                    case 4 -> atm.miniStatement();

	                    case 5 -> {
	                        System.out.println("Thank you. Please remove your card.");
	                        return;
	                    }

	                    default -> System.out.println("Invalid option");
	                }
	            } catch (Exception e) {
	                System.out.println("Error: " + e.getMessage());
	            }
	        }
	    }
	}



