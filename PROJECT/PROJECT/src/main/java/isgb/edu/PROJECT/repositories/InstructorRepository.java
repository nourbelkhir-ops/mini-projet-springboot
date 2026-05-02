package isgb.edu.PROJECT.repositories;

import isgb.edu.PROJECT.entities.Instructor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface InstructorRepository extends JpaRepository<Instructor, Integer> {
    List<Instructor> findByNameContainingIgnoreCase(String name);
}
