// Name: Issah Hasana
// Student ID: 22490209
// Question: 3 - Polymorphism

public class PayrollTest {

    public static void main(String[] args) {

        Employee[] staff = {
            new Employee("Kwame Mensah", "ST001", 5000.00),
            new HourlyEmployee("Ama Serwaa", "ST002", 25.00, 180),
            new CommissionEmployee("Kojo Asante", "ST003",
                                   3000.00, 20000.00, 0.05),
            new Intern("Abena Owusu", "ST004")
        };

        System.out.println("STAFF PAYROLL");
        System.out.println("=============");

        for (Employee employee : staff) {
            System.out.println(employee);
        }

        System.out.println();

        System.out.printf("Total Payroll: GHS %.2f%n",
                          Payroll.totalPayroll(staff));

        System.out.println();

        System.out.printf("Default Bonus (10%%) for %s: GHS %.2f%n",
                          staff[0].getName(),
                          Payroll.calculateBonus(staff[0]));

        System.out.printf("Custom Bonus (15%%) for %s: GHS %.2f%n",
                          staff[0].getName(),
                          Payroll.calculateBonus(staff[0], 15.0));

        System.out.println();

        System.out.println("EMPLOYEE DESCRIPTIONS");
        System.out.println("=====================");

        for (Employee employee : staff) {
            System.out.println(Payroll.describe(employee));
        }
    }
}