// Name: Zephaniah Kwaku Akuffo
// Student ID: 22460437
// Question 3: Polymorphism (test program)

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Abena Owusu", "S001", 4500),
            new HourlyEmployee("Kwame Addo", "H001", 20, 170),
            new CommissionEmployee("Efua Sarpong", "C001", 2000, 30000, 0.05),
            new Intern("Yaw Darko", "I001")
        };

        System.out.println("--- Staff ---");
        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.println("--- Total payroll ---");
        System.out.printf("GHS %.2f%n", Payroll.totalPayroll(staff));

        System.out.println("--- Bonus for " + staff[0].getName() + " ---");
        System.out.printf("Default (10%%): GHS %.2f%n", Payroll.calculateBonus(staff[0]));
        System.out.printf("At 15%%: GHS %.2f%n", Payroll.calculateBonus(staff[0], 15));

        System.out.println("--- Descriptions ---");
        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }

        System.out.println("--- Overtime boundary ---");
        Employee exactly160 = new HourlyEmployee("Esi Quaye", "H002", 20, 160);
        System.out.println(exactly160 + " (160 hours, no overtime)");
    }
}
