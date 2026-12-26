import java.util.Scanner;

public class MinMaxChallange {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int counter = 0;
        double min = 0;
        double max = 0;
        int a = 0;

        while (a < 1) {
            System.out.println("Enter number :");
            String nextnumber = scanner.nextLine();
            try {
                double number = Double.parseDouble(nextnumber);
                if (counter == 0 || number < min){
                    min = number;
                }
                if (counter == 0 || number > max){
                    max = number ; }

            counter++;
            } catch (NumberFormatException nfe) {
                a++;
            }
        }
        if (counter>0) {
            System.out.println("Minimum number is " + min + " and Maximum number is " + max);
        } else {
            System.out.println(" No valid data entered ");
        }
    }
}