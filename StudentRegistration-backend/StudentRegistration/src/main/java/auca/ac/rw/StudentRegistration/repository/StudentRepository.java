package auca.ac.rw.StudentRegistration.repository;

import auca.ac.rw.StudentRegistration.model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    // Find by email (for duplicate check)
    Optional<Student> findByEmail(String email);

    // Search by department
    List<Student> findByDepartmentIgnoreCase(String department);

    // Search by name (contains, case-insensitive)
    List<Student> findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(
            String firstName, String lastName);

    // Check if email exists (excluding a specific student id — used for update)
    boolean existsByEmailAndIdNot(String email, Long id);
}
