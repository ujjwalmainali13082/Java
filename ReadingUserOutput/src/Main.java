import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int currentYear=2026;
        String message = getInputFromConsole(currentYear) ;
        System.out.println();


    }
    public static String getInputFromConsole(int currentYear){
        Scanner scanner = new Scanner(System.in);
     //   String name= System.console().readLine("Hi , Whats your name ?");
        System.out.println("Hi Whats your name ?");
        String name = scanner.nextLine();
        System.out.println(" Hi " + name + " Thank u for choosing this course");

       // String DOB= System.console().readLine("What year were you born ?");
        System.out.println("What year were you born ?");
        String DOB= scanner.nextLine();

        int Age= currentYear-Integer.parseInt(DOB);

        return " so you are " + Age +"years old";

    }

}
