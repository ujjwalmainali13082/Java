public class TraditionalSwitchChallange {
    public static void main(String[] args) {

        char charValue='H';
        switch (charValue){
            case 'A':
                System.out.println("A ia able");
                break;
            case 'B':
                System.out.println("B is baker");
            break;
            case 'C':
                System.out.println("C is charlie");
            case 'D':
                System.out.println("D is dog");
            case 'E':
                System.out.println("E is easy");
                break;
            default:
                System.out.println("Letter " +charValue+" was not found in the switch");
                break;
        }
    }
}
