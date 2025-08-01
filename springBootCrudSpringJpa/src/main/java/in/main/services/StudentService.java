package in.main.services;

import in.main.entities.Students;

import java.util.List;

public interface StudentService {
    boolean addStudentsDetails(Students std);
    List<Students> getAllStudenntsDetails();
    Students getStudentById(Long id);
    boolean updateStudent(Students std);
    boolean deleteStudent(Long id);
}
