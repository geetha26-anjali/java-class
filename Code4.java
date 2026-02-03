class BankAccount {
    String accountHolderName;
    double balance;
    BankAccount(String name, double initialBalance) {
        accountHolderName = name;
        balance = initialBalance;
    }
    void deposit(double amount) {
        balance += amount;
        System.out.println(amount + " deposited. New balance: $" + balance);
    }
    void withdraw(double amount) {
        if(amount <= balance) {
            balance -= amount;
            System.out.println(amount + " withdrawn. New balance: $" + balance);
        } else {
            System.out.println("Insufficient balance! Withdrawal failed.");
        }
    }
    void displayAccountDetails() {
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("Balance: $" + balance);
    }
    public static void main(String[] args) {
        BankAccount account1 = new BankAccount("Alice", 5000);
        account1.displayAccountDetails();
        account1.deposit(15000);  
        account1.withdraw(2000); 
        account1.withdraw(5000);  
    }
}
