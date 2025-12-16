import java.util.ArrayList;

public class StudentService {

    private ArrayList<Student> students = FileUtil.load();

    public void addStudent(Student s) {
        students.add(s);
        FileUtil.save(students);
        System.out.println("Student added successfully");
    }

    public void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No records found");
            return;
        }
        students.forEach(System.out::println);
    }

    public void updateStudent(int id, String name, String course, int marks) {
        for (Student s : students) {
            if (s.getId() == id) {
                s.setName(name);
                s.setCourse(course);
                s.setMarks(marks);
                FileUtil.save(students);
                System.out.println("Student updated successfully");
                return;
            }
        }
        System.out.println("Student not found");
    }

    public void deleteStudent(int id) {
        students.removeIf(s -> s.getId() == id);
        FileUtil.save(students);
        System.out.println("Student deleted successfully");
    }
}
