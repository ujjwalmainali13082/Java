public class Main {

    public static void main(String[] args) {

//     Account bobsAccount = new Account(500.00 , 633180 , 988786 , "Bob Marley" ,
//          "bobsisgay123@gmail.com");  // same as calling method


        Account bobsAccount = new Account();
//     bobsAccount.setCostumerName("Bob Marley");
//     bobsAccount.setEmailAddress("bobsisgay123@gmail.com");
//     bobsAccount.setAccountNumber(000032123);
//     bobsAccount.setPhoneNumber(9768898);

        System.out.println(bobsAccount.getbalance());
        System.out.println(bobsAccount.getCostumerName());


     bobsAccount.depositeFund(105) ;
     bobsAccount.withdrawalAmount(100);
     bobsAccount.withdrawalAmount(10);
     //here all three methods are using bobsAccount that means all are working with same balance variable
         Account johnAccount = new Account();
         johnAccount.depositeFund(5000);
         johnAccount.withdrawalAmount(100);

     Account timsAccount = new Account("tims@email.com" , 234123 , "tims" ) ;
        System.out.println("Account No :" + timsAccount.getAccountNumber()
        + " .; Name of Account holder is " + timsAccount.getCostumerName());


    }
}
