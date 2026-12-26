public class StringMethod {

    public static void main(String[] args) {


    String birthdate = "18/06/2007" ;
    int startingIndex = birthdate.indexOf("2007");
        System.out.println("Starting Index is "  + startingIndex);
        System.out.println("Birth year is " + birthdate.substring(startingIndex));

        System.out.println(" Month is " + birthdate.substring(3,5));

        String newDate = String.join("/" , "18" , "06" , "2007");
        System.out.println("newDate = " + newDate);

        newDate = "18" + "/" + "06" + "/" +"2007" ;
        System.out.println("newDate =  " + newDate);

        System.out.println(newDate.replace('/' , '-'));
        System.out.println(newDate.replace("1" , "00"));

        System.out.println(newDate.replaceFirst("/","--"));
        System.out.println(newDate.replaceAll("/" , "--"));

        System.out.println("ABC \n".repeat(6));
        System.out.println("___".repeat(10));

        System.out.println("ABC \n".repeat(6).indent(7));
        System.out.println("___".repeat(10).indent(2));

        System.out.println("     ABC \n".repeat(6).indent(-2));
        System.out.println("___".repeat(10));
    }
}
