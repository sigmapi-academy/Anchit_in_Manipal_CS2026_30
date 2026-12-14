package OOPBasics;

class BankAccount {
    private double balance;  //hidden from outside

    public void deposit(double amount){
        if(amount > 0){
            balance += amount;
        }
    }

    public boolean withdraw(double amount){
        if (amount <= 0 || amount > balance){
            return false;
        }
        balance -= amount;
        return true;
    }

    public double getBalance(){
        return balance;
    }
}

public class TestBankAccount{
    public static void main(String[] args) {
        BankAccount a1 = new BankAccount();
        a1.deposit(1000);
        System.out.println("Balance: " + a1.getBalance());
        if(a1.withdraw(600)){
            System.out.println("Withdraw is successfull!");
            System.out.println("After withdraw Balance: " + a1.getBalance());
        }
        else{
            System.out.println("Insufficient balance");
        }
    }
}
