package isgb.edu.PROJECT.services;

import isgb.edu.PROJECT.entities.Course;
import isgb.edu.PROJECT.entities.Instructor;
import isgb.edu.PROJECT.entities.School;
import isgb.edu.PROJECT.entities.Student;
import isgb.edu.PROJECT.repositories.CourseRepository;
import isgb.edu.PROJECT.repositories.InstructorRepository;
import isgb.edu.PROJECT.repositories.SchoolRepository;
import isgb.edu.PROJECT.repositories.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class SchoolService {

    @Autowired private SchoolRepository schoolRepository;
    @Autowired private StudentRepository studentRepository;
    @Autowired private InstructorRepository instructorRepository;
    @Autowired private CourseRepository courseRepository;

    // a. Créer une School avec Students, Instructors, Departments
    public School createSchool(School school) {
        if (school.getDepartments() != null)
            school.getDepartments().forEach(d -> d.setSchool(school));
        if (school.getStudents() != null)
            school.getStudents().forEach(s -> s.setSchool(school));
        if (school.getInstructors() != null)
            school.getInstructors().forEach(i -> i.setSchool(school));
        return schoolRepository.save(school);
    }

    // b. Retourner une School par id
    // Avec EAGER sur les collections : tout est déjà chargé automatiquement
    public School getSchoolById(Integer id) {
        return schoolRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("School non trouvée : " + id));

    }

    // c. Créer un Student avec son Address et sa School
    public Student createStudent(Student student, Integer schoolId) {
        School school = schoolRepository.findById(schoolId)
                .orElseThrow(() -> new RuntimeException("School non trouvée : " + schoolId));
        student.setSchool(school);
        return studentRepository.save(student);
    }

    // d. Lister tous les Students
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // e. Créer un Instructor avec une liste de cours
    public Instructor createInstructor(Instructor instructor) {
        if (instructor.getCourses() != null) {
            List<Course> savedCourses = courseRepository.saveAll(instructor.getCourses());
            instructor.setCourses(savedCourses);
        }
        return instructorRepository.save(instructor);
    }

    // f. Lister les Instructors par nom (recherche partielle, insensible à la casse)
    public List<Instructor> getInstructorsByName(String name) {
        return instructorRepository.findByNameContainingIgnoreCase(name);
    }

    // g. Retourner un Instructor par id
    public Instructor getInstructorById(Integer id) {
        return instructorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Instructor non trouvé : " + id));
    }

    // h. Retourner un Course par id
    public Course getCourseById(Integer id) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        return course;
    }

    // i. Lister les Courses d'un Instructor
    public List<Course> getCoursesByInstructor(Integer id) {
        Instructor instructor = getInstructorById(id);

        // force load courses (important with LAZY)
        instructor.getCourses().size();

        return instructor.getCourses();
    }

    // j. Ajouter un Course à un Instructor existant
    public Instructor addCourseToInstructor(Integer instructorId, Course course) {
        Instructor instructor = getInstructorById(instructorId);
        Course saved = courseRepository.save(course);
        instructor.getCourses().add(saved);
        return instructorRepository.save(instructor);
    }
}
