public class challange {
    public static void main(String[] args) {
        System.out.println("5ft, 11in = " + convertToCm(5,11));
        System.out.println("88in = " +convertToCm(88));
    }
    public static double convertToCm(int Inches) {
        return Inches*2.54;

    }
    public static  double convertToCm( int Feet, int Inches){
        double totalInches= (Feet*12)+Inches;
        return  totalInches*2.54;

    }
}
