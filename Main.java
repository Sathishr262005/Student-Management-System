import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StudentService service = new StudentService();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1.Add\n2.View\n3.Update\n4.Delete\n5.Exit");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Course: ");
                    String course = sc.nextLine();
                    System.out.print("Marks: ");
                    int marks = sc.nextInt();

                    service.addStudent(new Student(id, name, course, marks));
                    break;

                case 2:
                    service.viewStudents();
                    break;

                case 3:
                    System.out.print("ID: ");
                    int uid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("New Name: ");
                    String newName = sc.nextLine();
                    System.out.print("New Course: ");
                    String newCourse = sc.nextLine();
                    System.out.print("New Marks: ");
                    int newMarks = sc.nextInt();

                    service.updateStudent(uid, newName, newCourse, newMarks);
                    break;

                case 4:
                    System.out.print("ID: ");
                    int did = sc.nextInt();
                    service.deleteStudent(did);
                    break;

                case 5:
                    System.exit(0);
            }
        }
    }
}
