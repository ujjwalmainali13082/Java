import java.util.Scanner;

public class ReadingUSerInputChallange {

    public static void main(String[] args) {

        int counter = 1;
        double sum = 0 ;
        Scanner scanner = new Scanner(System.in);
        while (counter <= 5) {
            System.out.println("Enter Number#" + counter + ":");
            String Num = scanner.nextLine();
            try {
             //   int Number = Integer.parseInt(Num);
                double Number = Double.parseDouble(Num);
                counter++;
                sum+=Number;

            }
            catch (NumberFormatException nfe){
                System.out.println("Invalid Number");
            }


        }
        System.out.println("The sum of 5 entered number is " + sum);

    }
}
