public class Sum3And5Challange {
    public static void main(String[] args) {

        int counter=0;
        int sum=0;

        for (int i=1;i<=1000;i++){
            if (i%3==0 && i%5==0){
                sum=sum+i;
                counter++;
                System.out.println("The numbers divisible by 3 and 5 are "+i);
            }
            if (counter==5){
                System.out.println("5 Numbers have been printed - Excluding others ");
                break;
            }
        }
        System.out.println("The sum of numbers is "+sum);
    }
}
