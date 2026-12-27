// Name: Okondu Fortune Chibuikem
// Student ID: 22492506
// Question 3: Polymorphism (Staff Payroll)

public class Intern extends Employee {
    public static final double STIPEND = 1200.0;

    public Intern(String name, String staffId) {
        super(name, staffId, STIPEND);
    }

    @Override
    public String getRole() {
        return "Intern";
    }
}
