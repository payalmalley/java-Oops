//Problem:BankAccount: private balance, private accountNo — deposit(), withdraw(), getBalance(). Validation daalo — negative amount reject karo.
package OOPS;
class BankAccount{
 private double balance=80000;
 private String accountNumber="sbi0001abc";
    BankAccount(double Balance,String AccountNumber){
    this.accountNumber=AccountNumber;
    this.balance=Balance;
  }  
public double getBalance(){
    return balance;
}
public String getAccountNumber(){
    return accountNumber;
}
public void deposit(double amount){
    if (amount>0) {
        balance+=amount;
        System.out.println("deposited:"+amount);
        
    } else {
        System.out.println("invalid amount!");
    }
  }
  public void withdraw(double amount){
   if (amount>0 && amount<= balance) {
    balance-=amount;
    System.out.println("withdrawl amount:"+amount);
   } else {
    System.out.println("insufficient balance");
   }
  }

}
public class Oops3 {
public static void main(String[] args) {
     BankAccount acc = new BankAccount(7000000,"hegddfu78000");
    acc.deposit(500000);
    acc.withdraw(4000);
    System.out.println(acc.getBalance());
}
    
}
