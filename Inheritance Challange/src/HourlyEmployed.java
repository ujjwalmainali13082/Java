public class HourlyEmployed extends Employee {

    private double hourlyPayRate ;

    public HourlyEmployed(String name, String dateOfBirth,
                          String hireDate, double hourlyPayRate) {
        super(name, dateOfBirth, hireDate);
        this.hourlyPayRate = hourlyPayRate;
    }

    @Override
    public double collectPay() {
        return 40*hourlyPayRate ;
    }
    public double getDoublePay(){
        return 2*collectPay();
    }
}
