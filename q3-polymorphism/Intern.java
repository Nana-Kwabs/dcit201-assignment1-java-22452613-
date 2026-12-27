// Name: Nana Kwabena Tenkorang Abrah Danquah
// Student ID: 22452613
// Question 3: Polymorphism in Java


public class Intern extends Employee {
    public Intern(String name, String staffId) {
        super(name, staffId, 1200.0);
    }

    @Override
    public String getRole() {
        return "Intern";
    }
}

