public class ForStatement {
    public static void main(String[] args) {

        for (double rate=2;rate<=7;rate++) {
            double interest = calculateIntrest(10000, rate);
            System.out.println("Intrest of 10000 at "+rate+ "% is " + interest);
        }
        for (double i =7.5;i<=10;i+=0.25){
            double Interestss=calculateIntrest(100.00,i);
            if (Interestss >8.50){
                break;
            }
            System.out.println("Interest of $100 at rate "+i+ " is $" + Interestss);
        }
    }
    public static double calculateIntrest(double principle, double rate){
        return principle * (rate/100);
    }
}
