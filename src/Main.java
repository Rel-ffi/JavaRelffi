import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Path userHome = Path.of(System.getProperty("user.home"));

        Path exampleFile = userHome.resolve("example.txt");
        try {
            if (!Files.exists(exampleFile)) {
                Files.writeString(exampleFile, "Example file.\nHello,world!");
            }
            System.out.println(Files.readString(exampleFile));

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        List<StudentTask1> studentsList = new ArrayList<>();
        studentsList.add(new StudentTask1("Petya", 31, "Java"));
        studentsList.add(new StudentTask1("Andrey", 28, "Python"));
        studentsList.add(new StudentTask1("Kolya", 39, "C++"));
        studentsList.add(new StudentTask1("Vasya", 21, "C#"));

        Path studentsFile = userHome.resolve("students.txt");

        List<String> studentLines = new ArrayList<>();
        for (StudentTask1 s : studentsList) {
            studentLines.add(s.toString());
        }
        try {
            Files.write(studentsFile, studentLines);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        try {
            List<String> readLines = Files.readAllLines(studentsFile);
            readLines.sort((a, b) -> {
                int ageA = Integer.parseInt(a.split(",")[1].trim().split(" ")[0]);
                int ageB = Integer.parseInt(b.split(",")[1].trim().split(" ")[0]);
                return ageA - ageB;
            });
            readLines.forEach(System.out::println);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        Path studentsIdFile = userHome.resolve("students_ids.txt");
        Path coursesFile = userHome.resolve("courses.txt");
        Path outputFile = userHome.resolve("students_courses.txt");

        try {
            if (!Files.exists(studentsIdFile)) {
                List<String> studentIdLines = Arrays.asList(
                        "1,Petya",
                        "2,Andrey",
                        "3,Kolya",
                        "4,Vasya"
                );
                Files.write(studentsIdFile, studentIdLines);
            }

            if (!Files.exists(coursesFile)) {
                List<String> courseLines = Arrays.asList(
                        "101,Java,1,2",
                        "102,Python,2,3",
                        "103,C++,1,3,4",
                        "104,C#,4"
                );
                Files.write(coursesFile, courseLines);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        Map<Integer, Student> studentsMap = new HashMap<>();
        List<Course> coursesList = new ArrayList<>();

        try {
            List<String> studentIdLines = Files.readAllLines(studentsIdFile);
            for (String line : studentIdLines) {
                String[] parts = line.split(",");
                int id = Integer.parseInt(parts[0].trim());
                String name = parts[1].trim();
                studentsMap.put(id, new Student(id, name));
            }

            List<String> courseLines = Files.readAllLines(coursesFile);
            for (String line : courseLines) {
                String[] parts = line.split(",");
                int courseId = Integer.parseInt(parts[0].trim());
                String courseName = parts[1].trim();
                Course course = new Course(courseId, courseName);

                for (int i = 2; i < parts.length; i++) {
                    int studentId = Integer.parseInt(parts[i].trim());
                    Student student = studentsMap.get(studentId);
                    if (student != null) course.addStudent(student);
                }
                coursesList.add(course);
            }

            coursesList.forEach(System.out::println);

            List<String> outputLines = new ArrayList<>();
            for (Course c : coursesList) {
                outputLines.add(c.toString());
            }
            Files.write(outputFile, outputLines);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
