package hibernate_SchoolManagement.main;

import java.util.Scanner;

import hibernate_SchoolManagement.service.SchoolService;
import hibernate_SchoolManagement.service.PrincipalService;
import hibernate_SchoolManagement.service.StudentService;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        SchoolService schoolService = new SchoolService();
        PrincipalService principalService = new PrincipalService();
        StudentService studentService = new StudentService();

        while (true) {

            System.out.println("\n===== SCHOOL MANAGEMENT SYSTEM =====");
            System.out.println("1. School Operations");
            System.out.println("2. Principal Operations");
            System.out.println("3. Student Operations");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    schoolMenu(sc, schoolService);
                    break;

                case 2:
                    principalMenu(sc, principalService);
                    break;

                case 3:
                    studentMenu(sc, studentService);
                    break;

                case 4:
                    System.out.println("Application closed.");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    
//    Menu for School
    
    private static void schoolMenu(Scanner sc, SchoolService service) {

        while (true) {
            System.out.println("\n--- School Menu ---");
            System.out.println("1. Add School");
            System.out.println("2. View School");
            System.out.println("3. Update School");
            System.out.println("4. Delete School");
            System.out.println("5. Back");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    service.addSchool();
                    break;
                case 2:
                    service.viewSchool();
                    break;
                case 3:
                    service.updateSchool();
                    break;
                case 4:
                    service.deleteSchool();
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    
//    Menu for Principal
    
    private static void principalMenu(Scanner sc, PrincipalService service) {

        while (true) {
            System.out.println("\n--- Principal Menu ---");
            System.out.println("1. Add Principal");
            System.out.println("2. View Principal");
            System.out.println("3. Update Principal");
            System.out.println("4. Delete Principal");
            System.out.println("5. Back");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    service.addPrincipal();
                    break;
                case 2:
                    service.viewPrincipal();
                    break;
                case 3:
                    service.updatePrincipal();
                    break;
                case 4:
                    service.deletePrincipal();
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    
//    Menu for Student
    
    private static void studentMenu(Scanner sc, StudentService service) {

        while (true) {
            System.out.println("\n--- Student Menu ---");
            System.out.println("1. Add Student");
            System.out.println("2. View Student");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Back");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    service.addStudent();
                    break;
                case 2:
                    service.viewStudent();
                    break;
                case 3:
                    service.updateStudent();
                    break;
                case 4:
                    service.deleteStudent();
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
