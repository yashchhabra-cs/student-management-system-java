import java.util.ArrayList;

public class StudentService {
    private final ArrayList<Student> students = new ArrayList<>();

    public boolean addStudent(Student student) {
        if (findStudentById(student.getId()) != null) {
            return false; // ID already exists
        }
        students.add(student);
        return true;
    }

    public ArrayList<Student> getAllStudents() {
        return students;
    }

    public Student findStudentById(int id) {
        for (Student s : students) {
            if (s.getId() == id) {
                return s;
            }
        }
        return null;
    }

    public boolean updateStudent(int id, String newName, int newAge, String newCourse) {
        Student s = findStudentById(id);
        if (s == null) return false;

        s.setName(newName);
        s.setAge(newAge);
        s.setCourse(newCourse);
        return true;
    }

    public boolean deleteStudent(int id) {
        Student s = findStudentById(id);
        if (s == null) return false;

        students.remove(s);
        return true;
    }
}
