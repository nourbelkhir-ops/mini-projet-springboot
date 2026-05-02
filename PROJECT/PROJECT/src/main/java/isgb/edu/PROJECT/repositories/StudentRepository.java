package isgb.edu.PROJECT.repositories;

import isgb.edu.PROJECT.entities.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Integer> {
}
