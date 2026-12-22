import java.util.Scanner;


class Employee {
    String name;
    int experience;
    int performance;
    int leadership;
    int target;

    Employee(String name, int experience, int performance,
             int leadership, int target) {

        this.name = name;
        this.experience = experience;
        this.performance = performance;
        this.leadership = leadership;
        this.target = target;
    }

    void display() {
        System.out.println("\nEmployee Name: " + name);
        System.out.println("Experience: " + experience);
        System.out.println("Performance: " + performance);
        System.out.println("Leadership: " + leadership);
        System.out.println("Target: " + target + "%");
    }
}



class Manager extends Employee {

    
    Manager(String name, int experience, int performance,
            int leadership, int target) {

        super(name, experience, performance, leadership, target);
    }

    void promotion() {
        int count = 0;

        if (experience >= 5) count++;
        if (performance >= 8) count++;
        if (leadership >= 8) count++;
        if (target >= 80) count++;

        System.out.println("\n===== MANAGER PROMOTION =====");

        if (count >= 3) {
            System.out.println("Promotion: APPROVED");
            System.out.println("Reason: Good experience, performance and leadership.");
            System.out.println("New Designation: Senior Manager");
        } else {
            System.out.println("Promotion: NOT APPROVED");

            if (experience < 5)
                System.out.println("Reason: Experience is below 5 years.");
            if (performance < 8)
                System.out.println("Reason: Performance needs improvement.");
            if (leadership < 8)
                System.out.println("Reason: Leadership skills need improvement.");
            if (target < 80)
                System.out.println("Reason: Target achievement is below 80%.");
        }
    }
}


class Developer extends Employee {

    
    Developer(String name, int experience, int performance,
              int leadership, int target) {

        super(name, experience, performance, leadership, target);
    }

    void promotion() {
        int count = 0;

        if (experience >= 3) count++;
        if (performance >= 8) count++;
        if (target >= 80) count++;
        if (leadership >= 6) count++;

        System.out.println("\n===== DEVELOPER PROMOTION =====");

        if (count >= 3) {
            System.out.println("Promotion: APPROVED");
            System.out.println("Reason: Good experience, performance and teamwork.");
            System.out.println("New Designation: Senior Developer");
        } else {
            System.out.println("Promotion: NOT APPROVED");

            if (experience < 3)
                System.out.println("Reason: Experience is below 3 years.");
            if (performance < 8)
                System.out.println("Reason: Performance needs improvement.");
            if (target < 80)
                System.out.println("Reason: Target achievement is below 80%.");
            if (leadership < 6)
                System.out.println("Reason: Teamwork and leadership need improvement.");
        }
    }
}
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("1. Manager");
        System.out.println("2. Developer");

        System.out.print("Select Employee Type: ");
        int choice = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Experience: ");
        int experience = sc.nextInt();

        System.out.print("Enter Performance (1-10): ");
        int performance = sc.nextInt();

        System.out.print("Enter Leadership (1-10): ");
        int leadership = sc.nextInt();

        System.out.print("Enter Target Achievement (%): ");
        int target = sc.nextInt();

        if (choice == 1) {
            Manager m = new Manager(name, experience,
                    performance, leadership, target);

            m.display();
            m.promotion();

        } else if (choice == 2) {
            Developer d = new Developer(name, experience,
                    performance, leadership, target);

            d.display();
            d.promotion();

        } else {
            System.out.println("Invalid Choice");
        }

        sc.close();
    }
}