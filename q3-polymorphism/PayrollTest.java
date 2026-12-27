// Name: Okondu Fortune Chibuikem
// Student ID: 22492506
// Question 3: Polymorphism (Staff Payroll)

public class PayrollTest {
    public static void main(String[] args) {
        System.out.println("=== Question 3: Staff Payroll ===");

        Employee[] staff = {
            new Employee("Kofi Mensah", "STF-001", 4500.00),
            new HourlyEmployee("Abena Owusu", "STF-002", 25.00, 172.0),
            new CommissionEmployee("Yaw Asante", "STF-003", 2000.00, 30000.00, 0.08),
            new Intern("Efua Darko", "INT-004")
        };

        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.printf("%nTotal Payroll: GHS %.2f%n", Payroll.totalPayroll(staff));

        Employee sample = staff[0];
        System.out.printf("%nBonus for %s (default 10%%): GHS %.2f%n",
                sample.getName(), Payroll.calculateBonus(sample));
        System.out.printf("Bonus for %s (custom 15%%): GHS %.2f%n",
                sample.getName(), Payroll.calculateBonus(sample, 15.0));

        System.out.println("\n--- Staff Descriptions ---");
        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}