package scenarioque;


/**
 * Write a description of class j here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Bankmain
{
    public static void main(String[] args){
    BankAccount acc1 = new BankAccount(101, "Sara", 67000);
    BankAccount acc2 = new BankAccount(102, "Sasson", 89000);
    
    acc1.deposit(5000);
    acc1.withdraw(9000);
    
    acc2.deposit(5000);
    acc2.withdraw(5700);
    
    acc1.display();
    acc2.display();
    }
}