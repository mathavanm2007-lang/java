import java.util.Scanner;

public class Home {
    private static class LoanApplication {
        private final String name;
        private final int age;
        private final double salary;
        private final int cibil;
        private final double loanAmount;
        LoanApplication(String name, int age, double salary, int cibil, double loanAmount) {
            this.name = name;
            this.age = age;
            this.salary = salary;
            this.cibil = cibil;
            this.loanAmount = loanAmount;
        }
        void printDetails() {
            System.out.println("Customer Name: " + name);
            System.out.println("Age: " + age);
            System.out.println("Monthly Salary: " + salary);
            System.out.println("CIBIL Score: " + cibil);
            System.out.println("Loan Amount: " + loanAmount);
        }

        void checkLoan() {
            int reason = 1;
            boolean approved = true;

            System.out.println("\n===== LOAN RESULT =====");

            if (age < 21 || age > 60) {
                approved = false;
            }
            if (salary < 20000) {
                approved = false;
            }
            if (cibil < 700) {
                approved = false;
            }
            if (loanAmount > salary * 60) {
                approved = false;
            }

            if (approved) {
                System.out.println("HOME LOAN: APPROVED");
                System.out.println("Reason: All eligibility conditions are satisfied.");
                return;
            }

            System.out.println("HOME LOAN: NOT APPROVED");
            System.out.println("\nReasons:");

            if (age < 21 || age > 60) {
                System.out.println((reason++) + ". Age is not eligible.");
            }
            if (salary < 20000) {
                System.out.println((reason++) + ". Monthly salary is too low.");
            }
            if (cibil < 700) {
                System.out.println((reason++) + ". CIBIL score is below 700.");
            }
            if (loanAmount > salary * 60) {
                System.out.println(reason + ". Loan amount exceeds the eligible limit.");
            }
        }
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("===== HOME LOAN SYSTEM =====");

            System.out.print("\nEnter Customer Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Age: ");
            int age = sc.nextInt();

            System.out.print("Enter Monthly Salary: ");
            double salary = sc.nextDouble();

            System.out.print("Enter CIBIL Score: ");
            int cibil = sc.nextInt();

            System.out.print("Enter Loan Amount: ");
            double loanAmount = sc.nextDouble();

            LoanApplication application = new LoanApplication(name, age, salary, cibil, loanAmount);

            System.out.println("\n===== LOAN DETAILS =====");
            application.printDetails();
            application.checkLoan();
        }
    }
}