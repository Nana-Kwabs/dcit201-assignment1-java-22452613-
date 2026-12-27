// Name: Nana Kwabena Tenkorang Abrah Danquah
// Student ID: 22452613
// Question 3: Polymorphism in Java


public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Ama Mensah", "STF-001", 4500.0),
            new HourlyEmployee("Kofi Owusu", "STF-002", 25.0, 175.0),
            new CommissionEmployee("Esi Boateng", "STF-003", 2000.0, 30000.0, 0.08),
            new Intern("Yaw Asante", "STF-004")
        };

        System.out.println("=== Staff Payroll Summary ===");
        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.printf("%nTotal Department Payroll: GHS %.2f%n", Payroll.totalPayroll(staff));

        Employee target = staff[0];
        System.out.printf("%nDefault 10%% Bonus for %s: GHS %.2f%n",
                target.getName(), Payroll.calculateBonus(target));
        System.out.printf("Custom 15%% Bonus for %s: GHS %.2f%n",
                target.getName(), Payroll.calculateBonus(target, 15.0));

        System.out.println("\n=== Staff Descriptions ===");
        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}
