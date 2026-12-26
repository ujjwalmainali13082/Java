public class Account {

     private int AccountNumber ;
     private double balance  ;
     private String CostumerName ;
     private int PhoneNumber  ;
     private String EmailAddress ;

     public void  depositeFund(double depositedAmount){

         balance += depositedAmount ;
         System.out.println("You deposited $" + depositedAmount + " . Total amount in your account is $" + balance);

    }

    public void withdrawalAmount(double withdrawalAmount){
         if (balance - withdrawalAmount < 0){
             System.out.println("Insufficient Funds ! You only have $" + balance + " in your account.");
         } else {
             balance -=withdrawalAmount ;
             System.out.println(" You withdrawal an amount of $" + withdrawalAmount + ".Remaining balance is $" + balance);
         }
    }

    public Account(){
         this(2.50 , 8897 , 7655 ,
                 "Default name" , "Default Address");
        System.out.println("Empty constructor called");
    }

    public Account(double balance , int AccountNumber , int PhoneNumber , String name , String email){
        System.out.println("Account Constructor with parameter called"); //same as method overloading
        this.balance = balance;
        this.AccountNumber = AccountNumber;
        this.PhoneNumber = PhoneNumber;
        CostumerName = name ;
       EmailAddress = email ;
    }

    public Account(String emailAddress, int phoneNumber, String costumerName) {
         this(350.55 , 9999 , 8887 , costumerName , emailAddress) ;
        EmailAddress = emailAddress;
        PhoneNumber = phoneNumber;
        CostumerName = costumerName;
    }

    public int getAccountNumber() {
        return AccountNumber;
    }

    public void setAccountNumber(int accountNumber) {
        AccountNumber = accountNumber;
    }

    public double getbalance() {
        return balance;
    }

    public void setbalance(int balance) {
        this.balance = balance;
    }

    public String getCostumerName() {
        return CostumerName;
    }

    public void setCostumerName(String costumerName) {
        CostumerName = costumerName;
    }

    public int getPhoneNumber() {
        return PhoneNumber;
    }

    public void setPhoneNumber(int phoneNumber) {
        PhoneNumber = phoneNumber;
    }

    public String getEmailAddress() {
        return EmailAddress;
    }

    public void setEmailAddress(String emailAddress) {
        EmailAddress = emailAddress;
    }
}
