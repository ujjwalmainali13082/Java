public class ThePrimeNumberChallange {
    public static void main(String[] args) {
        System.out.println(" 0 is a "+ (isPrime(0) ? "":"Not") + " a Prime Number");
        System.out.println(" 1 is a "+ (isPrime(1) ? "":"Not" )+ " a Prime Number");
        System.out.println(" 2 is a "+ (isPrime(2) ? "":"Not" )+ " a Prime Number");
        System.out.println(" 3 is a "+ (isPrime(3) ? "":"Not" )+ " a Prime Number");
        System.out.println(" 4 is a "+ (isPrime(4) ? "":"Not") + " a Prime Number");
        System.out.println(" 41 is a "+ (isPrime(41) ? "":"Not") + " a Prime Number");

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
