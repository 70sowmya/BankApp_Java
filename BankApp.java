import java.util.*;

class InvalidAmountException extends Exception 
{
    public InvalidAmountException(String msg)
    {
        super(msg);
    }
}
class BankAccount 
{
    String name;
    double balance;
    ArrayList<String> transactions=new ArrayList<>();
    public BankAccount(String name) {
        this.name=name;
        this.balance=0;   
        transactions.add("Account Created with Balance: "+balance);
    }
    public void deposit(double amount) throws InvalidAmountException 
    {
        if (amount<=0) 
        {
            throw new InvalidAmountException("Amount must be greater than 0");
        }
        balance+=amount;
        transactions.add("Deposited: "+amount);
        System.out.println("Amount Deposited Successfully");
    }
    public void withdraw(double amount) throws InvalidAmountException
    {
        if(amount<=0)
        {
            throw new InvalidAmountException("Amount must be greater than 0");
        }
        if(amount>balance)
        {
            throw new InvalidAmountException("Insufficient Balance");
        }
        balance-=amount;
        transactions.add("Withdrawn: "+amount);
        System.out.println("Amount Withdrawn Successfully");
    }
    public void showBalance() 
    {
        System.out.println("Current Balance: "+balance);
    }
    public void showTransactions()
    {
        System.out.println("\nTransaction History:");
        for (String t:transactions) 
        {
            System.out.println(t);
        }
    }
}
public class BankApp 
{
    public static void main(String[] args) 
    {
        Scanner sc=new Scanner(System.in);
        BankAccount acc=new BankAccount("User");  // Balance starts at 0
        while(true) 
        {
            System.out.println("\n1.Deposit");
            System.out.println("2.Withdraw");
            System.out.println("3.Show Balance");
            System.out.println("4.Show Transactions");
            System.out.println("5.Exit");
            System.out.print("Choose option: ");
            int choice=sc.nextInt();
            try{
                switch(choice)
                {
                    case 1:
                        System.out.print("Enter amount: ");
                        acc.deposit(sc.nextDouble());
                        break;
                    case 2:
                        System.out.print("Enter amount: ");
                        acc.withdraw(sc.nextDouble());
                        break;
                    case 3:
                        acc.showBalance();
                        break;
                    case 4:
                        acc.showTransactions();
                        break;
                    case 5:
                        System.out.println("Thank You!");
                        System.exit(0);
                    default:
                        System.out.println("Invalid Choice");
                }
            } 
            catch (InvalidAmountException e) {
                System.out.println("Error: "+e.getMessage());
            }
        }
    }
}