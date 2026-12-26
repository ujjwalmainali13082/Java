public class Dog extends Animal{

    private String tailShape ;
    private String earShape ;

    public Dog() {
        super("Mutt" , "Small" , 50);
    }

    public Dog(String tailShape, String earShape) {
        this.tailShape = tailShape;
        this.earShape = earShape;
    }

    public Dog(String type, double weight){
        this(type, weight, "perky" ,"Curled");
    }

    public Dog(String type, double weight, String tailShape, String earShape) {
        super(type, weight < 15 ? "Small" : (weight < 35 ? "medium" : "large"), weight);
        this.tailShape = tailShape;
        this.earShape = earShape;
    }

    @Override
    public String toString() {
        return "Dog{" +
                "tailShape='" + tailShape + '\'' +
                ", earShape='" + earShape + '\'' +
                '}';
    }



    @Override
    public void move(String speed) {
        super.move(speed);
        System.out.println("Dogs move walk and wage their tale");
    }
}
