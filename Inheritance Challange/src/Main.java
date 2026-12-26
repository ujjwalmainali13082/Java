public class Main {
    public static void main(String[] args) {

        Employee tim = new Employee("Tim", "01/01/2001","01/01/1900");

        System.out.println(tim);
        System.out.println("Age = " +tim.getAge());
        System.out.println("Pay = " + tim.collectPay());

        Employee joe = new Employee("joe" , "02/02/2002" ,"02/02/2020");
        System.out.println(joe);
        System.out.println("Age = " + joe.getAge());
        System.out.println("Pay = " +joe.collectPay());

        HourlyEmployed marry= new HourlyEmployed("marry" ,
                "01/01/2010","01/01/2015",15);
        System.out.println(marry);
        System.out.println("Age = "+ marry.getAge());
        System.out.println("Marry paycheck =$ " + marry.collectPay());
        System.out.println("Marry weekend pay = $ "+marry.getDoublePay());

    }
}
