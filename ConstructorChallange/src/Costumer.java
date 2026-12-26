public class Costumer {
    private String name ;
    private double creditLimit ;
    private String emailAddress ;

    public String getName() {
        return name;
    }

    public double getCreditLimit() {
        return creditLimit;
    }

    public String getEmailAddress() {
        return emailAddress;
    }

    public  Costumer (){
        this("Nobody" , "npbody@gmail.com") ;

    }

    public Costumer (String name , String emailAddress) {
        this (name , 1_00_000 , emailAddress);
    }

    public Costumer(String name, double creditLimit, String emailAddress) {
            this.name = name;
            this.creditLimit = creditLimit;
            this.emailAddress = emailAddress;
        }
    }

