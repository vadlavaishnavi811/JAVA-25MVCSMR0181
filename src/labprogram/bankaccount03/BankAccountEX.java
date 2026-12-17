package labprogram.bankaccount03;

class BankAccount {
    private double balance;

    //setter method

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        } else {
            System.out.println("Negetive balance not allowed");
        }
    }


    public class BankAccountEX {
        public static void main(String[] args) {
            BankAccount b1 = new BankAccount();

            b1.setBalance(5000);
            System.out.println("Balance" + b1.getBalance());
            b1.setBalance(-2000);
            System.out.println("Balance" + b1.getBalance());
        }



    }
}
