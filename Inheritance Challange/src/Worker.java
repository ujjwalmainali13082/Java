public class Worker {

    private String name;
    private String dateOfBirth;
    protected String endDate;

    public Worker(){

    }
    public Worker(String name, String dateOfBirth) {
        this.name = name;
        this.dateOfBirth = dateOfBirth;

    }

    public int getAge(){
        int currentYear = 2025;
        int dob = Integer.parseInt(dateOfBirth.substring(6));
        return (currentYear-dob);

    }
    public double collectPay(){
        return 0.00;
    }
    public void terminate(String endDate){

    }

    @Override
    public String toString() {
        return "Worker{" +
                "name='" + name + '\'' +
                ", dateOfBirth='" + dateOfBirth + '\'' +
                ", endDate='" + endDate + '\'' +
                '}';
    }
}
