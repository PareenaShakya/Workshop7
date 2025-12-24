package Workshop7;



public class main1
{
    public static void main(String[] args) 
    {
        BankAccount acc1 = new BankAccount();
        acc1.accountNumber = 101;
        acc1.holderName = "Ram";
        acc1.balance = 5000;
        
        BankAccount acc2 = new BankAccount();
        acc2.accountNumber = 102;
        acc2.holderName = "Sita";
        acc2.balance = 8000;

        acc1.deposit(2000);
        acc1.withdraw(1500);

        acc2.deposit(1000);
        acc2.withdraw(3000);

    
        acc1.displayBalance();
        acc2.displayBalance();
    }
}