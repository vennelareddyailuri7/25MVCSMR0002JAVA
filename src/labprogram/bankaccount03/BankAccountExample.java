package labprogram.bankaccount03;

class BankAccount {
    private double balance;


    //setter method
    public void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        } else {
            System.out.println("negative balance  not allowed");
        }
    }

    public double getBalance() {
        return balance;
    }
}


public class BankAccountExample {
    public static void main(String[] args) {
        BankAccount b1 = new BankAccount();

        //setting valid
        b1.setBalance(-2000);
        //balance should remain unchanged
        System.out.println("Balance: " + b1.getBalance());

        //direct access is not allowed
        //b1.balance=-5000 //complication


    }
}
