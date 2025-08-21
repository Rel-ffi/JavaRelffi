import java.util.ArrayList;
import java.util.List;

public class Course {
    private int id;
    private String name;
    private List<Student> students = new ArrayList<>();

    public Course(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public void addStudent(Student s) {
        students.add(s);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<Student> getStudents() {
        return students;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(name).append(" (ID: ").append(id).append(") - Students: ");
        for (Student s : students) {
            sb.append(s.getName()).append(" (").append(s.getId()).append("), ");
        }
        if (!students.isEmpty()) sb.setLength(sb.length() - 2);
        return sb.toString();
    }
}
