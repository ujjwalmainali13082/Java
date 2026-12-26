import java.util.Scanner;

public class PreMain {

    public static void main(String[] args) {
        int currentYear=2026;
        String message = getInputFromConsole(currentYear) ;
        System.out.println(message);

    }
    public static String getInputFromConsole(int currentYear){
        Scanner scanner = new Scanner(System.in);
        //   String name= System.console().readLine("Hi , Whats your name ?");
        System.out.println("Hi Whats your name ?");
        String name = scanner.nextLine();
        System.out.println(" Hi " + name + " Thank u for choosing this course");

        // String DOB= System.console().readLine("What year were you born ?");
        System.out.println("What year were you born ?");
        boolean ValidDob = false;
        int age = 0 ;
        do {
            System.out.println("Enter a valid birth date ");
            try {
                age=CheckData(currentYear, scanner.nextLine());
                ValidDob = age < 0 ? false:true;
            } catch (NumberFormatException baduserdata){
                System.out.println("Characters not allowed !! Try again");
            }
        } while (!ValidDob);
        String DOB= scanner.nextLine();

        int Age= currentYear-Integer.parseInt(DOB);

        return " so you are " + Age +"years old";

    }

    public static int CheckData(int currentYear , String dateofbirth){
        int birthYear = Integer.parseInt(dateofbirth);
        int minYear = currentYear - birthYear;

        if ((birthYear < minYear)|| birthYear >currentYear ){
            return -1;
        }
        return ( currentYear-birthYear);


    }

}
