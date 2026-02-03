class ATM {
    double balance = 10000;  
    void deposit(double amount) {
        balance = balance + amount;
        System.out.println("Deposited Amount: " + amount);
    }
    void withdraw(double amount) {
        if (amount <= balance) {
            balance = balance - amount;
            System.out.println("Withdrawn Amount: " + amount);
        } else {
            System.out.println("Insufficient Balance!");
        }
    }
    void checkBalance() {
        System.out.println("Current Balance: " + balance);
    }
    public static void main(String[] args) {

        ATM atm = new ATM();

        atm.checkBalance();     
        atm.deposit(2000);     
        atm.checkBalance();     
        atm.withdraw(3000);     
        atm.checkBalance();     
    }
}
