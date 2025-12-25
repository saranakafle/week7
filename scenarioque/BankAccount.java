package scenarioque;


/**
 * Write a description of class main here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class BankAccount
{
    int accNo;
    String hName;
    double b;
    
    public BankAccount(int accNo, String hName, int balance){
    this.accNo = accNo;
    this.hName = hName;
    this.b = balance;
    }
    public void deposit(double amt){
        if(amt > 0){
        b = b + amt;
        }
        
    }
    public void withdraw(double amt){
        if (amt > 0 && amt <= b){
        b = b - amt;
        }
        else{
        System.out.println("Insufficient Balance in "+hName+" Account");
        }
        
    }
    public void display(){
    System.out.println("Account Holder: "+hName);
    System.out.println("Account Number: "+accNo);
    System.out.println("Final Balance: "+b);
    System.out.println();
    }
}