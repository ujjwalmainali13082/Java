public class ModernSwitchChallange {
    public static void main(String[] args) {
printWeekDay(2);
        printDayOfWeek(4);

    }
    public static void printDayOfWeek (int day){
        String nameOfDay=switch (day){
            case 0 -> "Sunday";
            case 1 -> "Monday";
            case 2 -> "Tuesday";
            case 3 -> "Wednesday";
            case 4 -> "Thursday";
            case 5 -> "Friday";
            case 6 -> "Saturday";
            default -> "Invalid day";
        };
        System.out.println(day + " Stands for " +nameOfDay);
        //  return 0;
    }
    public static void printWeekDay(int dayss){
       if (dayss==0){
           System.out.println("sunday");
       }
       else if (dayss==1){
           System.out.println("monday");
       }
       else if (dayss==2){
           System.out.println("tuesday");
       }
       else if (dayss==3){
           System.out.println("wednesday");
       }
       else if (dayss==4){
           System.out.println("thursday");
       }
       else if (dayss==5){
           System.out.println("friday");
       }
       else if (dayss==6){
           System.out.println("saturday");
       }
       else {
           System.out.println("invalid day");
       }

        }




}
