public class SecondClass {
    public static void main(String[] args) {
        System.out.println("Hello, Ujjwal");
        System.out.println("Hello World");

        boolean isalien = false;
        if (isalien == false) {
            System.out.println("There are no aliens");
            System.out.println("There are aliens");
        }
        int topscore=90;
        if (topscore<100){
            System.out.println("You got ther higest !");
        }
        int SecondScore=80;
        if (SecondScore<topscore && SecondScore<100){
            System.out.println("You got the second higest");
        }
        if ((topscore>SecondScore) || (SecondScore == 100)){
            System.out.println("Either or both of them are correct");
        }
        int newValue = 1000;
        if (newValue == 1000){
            System.out.println("This is not an error");
        }
    }
}
