public class ForLoopChallange {
    public static void main(String[] args) {
       int count=0;
       for (int i=10;i<=50;i++){
           if (isPrime(i)){
               System.out.println("The number "+ i+" is a prime");
               count++;
           if (count==3){
               System.out.println(" 3 Prime nums are printed now exitting");
               break;
           } }
       }
    }
    public static boolean isPrime(int wholeNumber){
        if (wholeNumber<=2){
            return (wholeNumber==2);
        }
        for (int divisor=2; divisor < wholeNumber ;divisor++){
            if (wholeNumber%divisor==0){
                return false;
            }
        }
        return true;
    }
}
