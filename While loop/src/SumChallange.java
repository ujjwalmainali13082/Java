public class SumChallange {
    public static void main(String[] args) {
        System.out.println("the sum of digits in number 1234 is " +sumDigits(1234));
        System.out.println("the sum of digits in number 125 is " +sumDigits(125));
        System.out.println("the sum of digits in number 4 is " +sumDigits(4));
        System.out.println("the sum of digits in number 32123 is " +sumDigits(32123));


    }
    public static int sumDigits(int number){
        int r=0;
        int s=0;
        if (number<0){
            return -1;
        }
        while (number!=0) {
            r=number%10;
            number=number/10;
            s=s+r;
        }
return s;
    }
}