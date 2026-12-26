public class Main {
    public static void main(String[] args) {
        printInformation("Hello World");
        printInformation("");
        printInformation( "     ");

        String helloWorld = "Hello World" ;
        System.out.println("index of r = " + helloWorld.indexOf('r'));
        System.out.println("index of World = " + helloWorld.indexOf("World"));

        System.out.println("index of l = " + helloWorld.indexOf('l'));
        System.out.println("index of l = " + helloWorld.lastIndexOf('l'));

        System.out.println("index of l = " + helloWorld.indexOf('l' , 3)); // search from 3rd to end
        System.out.println("index of l = " + helloWorld.lastIndexOf('l', 8));  //search from behind ie r (hello world's r) to beginning

        String helloWorldLower = helloWorld.toLowerCase();
        if (helloWorld.equals(helloWorldLower)){
            System.out.println("value matches exactly");
        }
        if (helloWorld.equalsIgnoreCase(helloWorldLower)){
            System.out.println("value does not match ignoring case");
        }
        if (helloWorld.startsWith("Hello")){
            System.out.println("String starts with Hello");
        }
        if (helloWorld.endsWith("World")){
            System.out.println("String ends with World");
        }
        if (helloWorld.contentEquals("Hello World")){
            System.out.println("Value exactly matches");
        }
    }

    public static void printInformation(String string){
        int length = string.length();
        System.out.println("Length of the string is " + length);

        if (string.isEmpty()) {
            System.out.println("The string is empty");
            return;
        }
         if (string.isBlank()){
             System.out.println("String is blank");
         }

        System.out.println("First character of the string is " + string.charAt(0));
        System.out.println("Last character  of the string " + string.charAt(length-1));

    }

}
