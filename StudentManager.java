import java.io.*;
import java.util.*;

public class StudentManager implements RecordActions {

    private List<Student> studentList = new ArrayList<>();
    private Map<Integer, Student> studentMap = new HashMap<>();

    private final String FILE_NAME = "students.txt";

    public StudentManager() {
        loadFromFile();
    }

    @Override
    public void addStudent(Student s) throws Exception {
        if (studentMap.containsKey(s.getRollNo()))
            throw new Exception("Duplicate Roll No!");

        Thread t = new Thread(new Loader("Adding student"));
        t.start();
        t.join();

        studentList.add(s);
        studentMap.put(s.getRollNo(), s);
    }

    @Override
    public void deleteStudent(String name) throws Exception {
        Student s = searchStudent(name);

        Thread t = new Thread(new Loader("Deleting student"));
        t.start();
        t.join();

        studentList.remove(s);
        studentMap.remove(s.getRollNo());
    }

    @Override
    public Student searchStudent(String name) throws StudentNotFoundException {
        for (Student s : studentList) {
            if (s.getName().equalsIgnoreCase(name))
                return s;
        }
        throw new StudentNotFoundException("Student Not Found: " + name);
    }

    @Override
    public void updateStudent(int rollNo, Student updated) throws Exception {
        if (!studentMap.containsKey(rollNo))
            throw new StudentNotFoundException("Roll No not found");

        Thread t = new Thread(new Loader("Updating student"));
        t.start();
        t.join();

        studentMap.put(rollNo, updated);

        for (int i = 0; i < studentList.size(); i++) {
            if (studentList.get(i).getRollNo() == rollNo) {
                studentList.set(i, updated);
                break;
            }
        }
    }

    @Override
    public void viewAllStudents() {
        if (studentList.isEmpty()) {
            System.out.println("No Students Available.");
            return;
        }

        for (Student s : studentList) {
            s.displayDetails();
            System.out.println("-------------------");
        }
    }

    public void sortByMarks() {
        studentList.sort((a, b) -> Double.compare(b.getMarks(), a.getMarks()));
    }

    public void saveToFile() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Student s : studentList) {
                bw.write(s.toString());
                bw.newLine();
            }
            System.out.println("Records saved successfully.");
        } catch (Exception e) {
            System.out.println("Error saving file.");
        }
    }

    private void loadFromFile() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                Student s = Student.fromString(line);
                studentList.add(s);
                studentMap.put(s.getRollNo(), s);
            }
        } catch (FileNotFoundException e) {
            // ignore file not found — it will be created later
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}


