public interface RecordActions {
    void addStudent(Student s) throws Exception;
    void deleteStudent(String name) throws Exception;
    Student searchStudent(String name) throws Exception;
    void updateStudent(int rollNo, Student updatedStudent) throws Exception;
    void viewAllStudents();
}
