package auca.ac.rw.StudentRegistration.service;

import auca.ac.rw.StudentRegistration.repository.*;
import auca.ac.rw.StudentRegistration.model.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor // Lombok: injects repository via constructor
public class StudentService {

    private final StudentRepository studentRepository;

    // ── READ ALL ──────────────────────────────────────────────
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // ── READ ONE ──────────────────────────────────────────────
    public Student getStudentById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + id));
    }

    // ── CREATE ────────────────────────────────────────────────
    public Student createStudent(Student student) {
        // Check for duplicate email
        if (studentRepository.findByEmail(student.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists: " + student.getEmail());
        }
        return studentRepository.save(student);
    }

    // ── UPDATE ────────────────────────────────────────────────
    public Student updateStudent(Long id, Student updatedStudent) {
        Student existing = getStudentById(id); // throws if not found

        // Check email isn't taken by another student
        if (studentRepository.existsByEmailAndIdNot(updatedStudent.getEmail(), id)) {
            throw new RuntimeException("Email already in use: " + updatedStudent.getEmail());
        }

        existing.setFirstName(updatedStudent.getFirstName());
        existing.setLastName(updatedStudent.getLastName());
        existing.setEmail(updatedStudent.getEmail());
        existing.setAge(updatedStudent.getAge());
        existing.setDepartment(updatedStudent.getDepartment());

        return studentRepository.save(existing);
    }

    // ── DELETE ────────────────────────────────────────────────
    public void deleteStudent(Long id) {
        if (!studentRepository.existsById(id)) {
            throw new RuntimeException("Student not found with id: " + id);
        }
        studentRepository.deleteById(id);
    }

    // ── SEARCH ────────────────────────────────────────────────
    public List<Student> searchStudents(String keyword) {
        return studentRepository
                .findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(
                        keyword, keyword);
    }
}
