import java.util.Scanner;

public class EmployeeDetails {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int id[] = new int[3];
        String name[] = new String[3];
        int age[] = new int[3];
        double salary[] = new double[3];

        for (int i = 0; i < 3; i++) {

            System.out.println("Enter details of Employee " + (i + 1));

            System.out.print("ID: ");
            id[i] = sc.nextInt();

            System.out.print("Name: ");
            name[i] = sc.next();

            System.out.print("Age: ");
            age[i] = sc.nextInt();

            System.out.print("Salary: ");
            salary[i] = sc.nextDouble();
        }

        // Sorting employees according to age
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2 - i; j++) {

                if (age[j] > age[j + 1]) {

                    int tempAge = age[j];
                    age[j] = age[j + 1];
                    age[j + 1] = tempAge;

                    String tempName = name[j];
                    name[j] = name[j + 1];
                    name[j + 1] = tempName;

                    int tempId = id[j];
                    id[j] = id[j + 1];
                    id[j + 1] = tempId;

                    double tempSalary = salary[j];
                    salary[j] = salary[j + 1];
                    salary[j + 1] = tempSalary;
                }
            }
        }

        System.out.println("\nEmployees in ascending order of age:");

        for (int i = 0; i < 3; i++) {
            System.out.println(
                id[i] + " " + name[i] + " " +
                age[i] + " " + salary[i]
            );
        }

        sc.close();
    }
}