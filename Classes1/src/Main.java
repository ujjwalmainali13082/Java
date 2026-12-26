public class Main {


    public static void main(String[] args) {


        Car car = new Car();
        car.setCompany("Hero");
        car.setModel("R15");
        car.setCC(155);
        car.setColor("Black");
        car.setFIEngine(true);

        System.out.println(" Company = " + car.getCompany());
        System.out.println(" Model = " + car.getModel());

        car.describeCar();


    }
}