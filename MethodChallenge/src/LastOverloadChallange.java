public class LastOverloadChallange {
    public static void main(String[] args) {
        System.out.println(getDurationString(-3950));
        System.out.println(getDurationString(45, -65));
        System.out.println(getDurationString(145,65));
        System.out.println(getDurationString(45,65));

        System.out.println(getDurationString(3950));

    }
    public static String getDurationString(int seconds){
        if (seconds<0){
            return "invalid no of seconds ie "+seconds + " Must be a positive integers";
        }
        int minutes=seconds/60;
        return getDurationString(seconds,minutes);
    }
    public static String getDurationString(int seconds, int minutes){
        if (minutes<0){
            return "invalid no of minutes ie "+minutes + " Must be a positive integers";
        }
        if (seconds<=0 || seconds>=59){
            return "invalid no of seconds ie "+seconds+" Must be a in a range";
        }
        int totalsec=(minutes*60)+seconds;
        int min=totalsec/60;

        int hours= min /60;
        int remainingMinutes= min %60;
        int remainingSeconds=totalsec%60;
        return hours+"h "+remainingMinutes+ "m "+remainingSeconds +"s ";
        
    }
}
