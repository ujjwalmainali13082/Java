public class Main {

    public static void main(String[] args) {

        String bulletIt = "Print a bulletIt : \n " +
                "\t\u2022 First Point " +
                "\t\t\u2022 Second Point " ;

        System.out.println(bulletIt);

        String textBlock = """
                Print a Bulleted list :
                        \u2022 First Point  
                        \u2022 Second Point 
                """ ;
        System.out.println(textBlock);

        int age = 23;
        System.out.printf("Your age is %d ",age);

        float birthYear = 2026-age ;
        System.out.printf("Your birth year is %.3f %n" , birthYear);

        String formattedString = String.format("Your age is %d" , age);
        System.out.println(formattedString);

    }
}
