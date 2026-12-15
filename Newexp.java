//Custom Exception 
//-A custom exception represents a business rule or application specific failure that standard java exception do not describe

//ex- withdrawing more money from bank account 

//-InsufficientBalanceException
//-AmountLimitException

//To create a checked custom exception, extend  Exception Class
//To create a unchecked custom exception , extend RuntimeException 
//A constructor that accepts a message can call super(message)
//making the message available theough e.getMessage()

public class Newexp {
    private double balance=1000.0;
    public void withdraw(double amount) throws InsufficientBalanceException{
        if(amount>balance){
            throw new InsufficientBalanceException("Insufficient Balance: "+balance);
        }
        balance-=amount;
        System.out.println("Withdrawal Successful. New Balance: "+balance);
    }
    public static void main(String[] args) {
        Newexp account=new Newexp();
        try{
            account.withdraw(1500.0);
        }
        catch(InsufficientBalanceException e){
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
    }
}
