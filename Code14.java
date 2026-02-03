class ATM {
    private double balance = 10000; 
    private int pin = 1234;         
    private boolean validatePin(int enteredPin) {
        if (enteredPin == pin) {
            return true;
        } else {
            System.out.println("Invalid PIN!");
            return false;
        }
    }
    public void withdraw(int enteredPin, double amount) {

        if (validatePin(enteredPin)) {

            if (amount <= balance) {
                balance = balance - amount;
                System.out.println("Withdrawal successful!");
                System.out.println("Remaining Balance: " + balance);
            } else {
                System.out.println("Insufficient balance!");
            }
        }
    }

    public static void main(String[] args) {

        ATM atm = new ATM();

        atm.withdraw(1234, 3000); 
        atm.withdraw(1111, 2000); 
        atm.withdraw(1234, 8000); 
    }
}
