public class Main {

    public static void main(String[] args) {

        Costumer oldCostumer = new Costumer() ;
        System.out.println("Account holders name is " + oldCostumer.getName());
        System.out.println("Account holders credit limit is " + oldCostumer.getCreditLimit());
        System.out.println("Account holders email name is " + oldCostumer.getEmailAddress());


        Costumer secondCostumer = new Costumer("Ujjwal" , "ujjwalmainali03@gmail.com") ;
        System.out.println("Account holders name is " + secondCostumer.getName());
        System.out.println("Account holders credit limit is " + secondCostumer.getCreditLimit());
        System.out.println("Account holders email name is " + secondCostumer.getEmailAddress());

        Costumer thirdCostumer = new Costumer("tims" , 100 , "timsisgay@gmail.com") ;
        System.out.println("Account holders name is " + thirdCostumer.getName());
        System.out.println("Account holders credit limit is " + thirdCostumer.getCreditLimit());
        System.out.println("Account holders email name is " + thirdCostumer.getEmailAddress());
    }
}
