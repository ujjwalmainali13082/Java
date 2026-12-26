public class ModernSwitch {
    public static void main(String[] args) {
        int switchValue=7;
        switch (switchValue){
            case 1 -> System.out.println("The number is 1");
            case 2-> System.out.println("The number is 2");
            case 3, 4, 5->{
                System.out.println("The number is either 3,4 or 5");
                System.out.println("Actually it was "+switchValue);
            }
            default-> System.out.println("The number is not on the range");
        }
        String months="mzhh";
        System.out.println(months+" is in " + getQuarter(months)+" quarter");
    }
    public static String getQuarter(String months){
        return switch (months){
            case "january","february","march" ->"1st";
            case "april", "may","june"-> "2nd";
            case "july","august","september" ->"3rd";
            case "october","november","december" ->"4th";
            default -> "bad";
        };
    }
    }

