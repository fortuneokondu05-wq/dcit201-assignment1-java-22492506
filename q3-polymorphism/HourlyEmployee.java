// Name: Okondu Fortune Chibuikem
// Student ID: 22492506
// Question 3: Polymorphism (Staff Payroll)

public class HourlyEmployee extends Employee {
    private double hourlyRate;
    private double hoursWorked;

    public HourlyEmployee(String name, String staffId, double hourlyRate, double hoursWorked) {
        super(name, staffId,0.0);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public double getHoursWorked() {
        return hoursWorked;
    }

    public double calculatePay() {
        if (hoursWorked <= 160.0) {
            return hoursWorked * hourlyRate;
        }
        double overtimeHours = hoursWorked - 160.0;
        return (160.0 * hourlyRate) + (overtimeHours * hourlyRate * 1.5);
    }

    public String getRole() {
        return "Hourly";
    }
}
