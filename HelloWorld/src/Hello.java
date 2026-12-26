public class Hello {
    public static void main(String[] args){
        double a = 20.00;
        double b = 80.00;
        double sum = a + b * 100;
        System.out.println("MytotalSum is " +sum);
        double result = sum%40.00;
        System.out.println("MyRemainderIs " + result);
        boolean isvalue= (result==0.00)? true : false;
        System.out.println("The program is " +isvalue);
        if (isvalue!=true) {
            System.out.println("got some remainder");
        }
    }
}
