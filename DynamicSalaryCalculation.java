import java.util.Scanner;

public class DynamicSalaryCalculation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter basic salary: Rp. ");
        double basicSalary = sc.nextDouble();

        System.out.print("Enter number of children: ");
        int numberOfChildren = sc.nextInt();

        System.out.print("Enter child allowance per child: Rp. ");
        double childAllowance = sc.nextDouble();

        double pensionRate = 0.05;

        double totalAllowance = numberOfChildren * childAllowance;
        double pensionContribution = basicSalary * pensionRate;
        double netSalary = basicSalary + totalAllowance - pensionContribution;

        System.out.println("Net monthly salary: Rp. " + netSalary);

        sc.close();
    }
}