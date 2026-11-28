
package com.student.studentmanagementsystem;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public Student addStudent(Student student) {
        if (repository.existsById(student.getStudentId())) {
            throw new RuntimeException("Student ID already exists");
        }

        return repository.save(student);
    }

    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    public Student getStudentById(int id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Student not found"));
    }

    public Student updateStudent(int id, UpdateStudentRequest request) {

        Student student = getStudentById(id);

        student.setProgrammingScore(request.getProgrammingScore());
        student.setMathematicsScore(request.getMathematicsScore());
        student.setTechnicalSkills(request.getTechnicalSkills());

        return repository.save(student);
    }

    public String deleteStudent(int id) {

        Student student = getStudentById(id);

        repository.delete(student);

        return "Student deleted successfully";
    }

    public List<Student> getMeritList() {
        return repository.findMeritList();
    }
}
