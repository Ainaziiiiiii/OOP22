package bankAccount;

public class BankAccount {
   public String ownerName;
  public double balance;

    public BankAccount(String ownerName, double balance) {
        this.ownerName = ownerName;
        this.balance = balance;
    }

    public void deposit(double amount){
        balance+=amount;
    }

    public void withdraw(double amount){
        if(amount>balance){
            System.out.println("Акча жетишпейт");
            return;
        }
        balance-=amount;
    }

    public void printBalance(){
        System.out.println("остаток средств: " + balance);
    }
}
