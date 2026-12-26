public class Switch {
    public static void main(String[] args) {
        int switchValue=8;
        switch (switchValue){
            case 1:
                System.out.println("The number is 1");
                break;
            case 2:
                System.out.println("The number is 2");
                break;
            case 3: case 4: case 5:
                System.out.println("The number is either 3,4 or 5");
                System.out.println("Actually it was "+switchValue);
                break;
            default:
                System.out.println("The number is not on the range");
        }
    }
}
