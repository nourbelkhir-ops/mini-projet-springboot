package isgb.edu.PROJECT.repositories;

import isgb.edu.PROJECT.entities.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course, Integer> {
}
