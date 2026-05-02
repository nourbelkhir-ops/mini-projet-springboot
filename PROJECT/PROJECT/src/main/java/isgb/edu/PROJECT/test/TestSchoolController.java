package isgb.edu.PROJECT.test;

import isgb.edu.PROJECT.entities.Course;
import isgb.edu.PROJECT.entities.Instructor;
import isgb.edu.PROJECT.entities.School;
import isgb.edu.PROJECT.entities.Student;
import isgb.edu.PROJECT.services.SchoolService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api")
public class TestSchoolController {

    @Autowired
    private SchoolService schoolService;

    @PostMapping
    public ResponseEntity<School> createSchool(@RequestBody School school) {
        return new ResponseEntity<>(schoolService.createSchool(school), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<School> getSchoolById(@PathVariable Integer id) {
        return ResponseEntity.ok(schoolService.getSchoolById(id));
    }

    @PostMapping("/{schoolId}/students")
    public ResponseEntity<Student> createStudent(@RequestBody Student student,
                                                 @PathVariable Integer schoolId) {
        return new ResponseEntity<>(schoolService.createStudent(student, schoolId), HttpStatus.CREATED);
    }

    @GetMapping("/students")
    public ResponseEntity<List<Student>> getAllStudents() {
        return ResponseEntity.ok(schoolService.getAllStudents());
    }

    @PostMapping("/instructors")
    public ResponseEntity<Instructor> createInstructor(@RequestBody Instructor instructor) {
        return new ResponseEntity<>(schoolService.createInstructor(instructor), HttpStatus.CREATED);
    }

    @GetMapping("/instructors")
    public ResponseEntity<List<Instructor>> getInstructorsByName(@RequestParam String name) {
        return ResponseEntity.ok(schoolService.getInstructorsByName(name));
    }

    @GetMapping("/instructors/{id}")
    public ResponseEntity<Instructor> getInstructorById(@PathVariable Integer id) {
        return ResponseEntity.ok(schoolService.getInstructorById(id));
    }

    @GetMapping("/courses/{id}")
    public ResponseEntity<Course> getCourseById(@PathVariable Integer id) {
        return ResponseEntity.ok(schoolService.getCourseById(id));
    }

    @GetMapping("/instructors/{id}/courses")
    public ResponseEntity<List<Course>> getCoursesByInstructor(@PathVariable Integer id) {
        return ResponseEntity.ok(schoolService.getCoursesByInstructor(id));
    }

    @PostMapping("/instructors/{id}/courses")
    public ResponseEntity<Instructor> addCourseToInstructor(@PathVariable Integer id,
                                                            @RequestBody Course course) {
        return ResponseEntity.ok(schoolService.addCourseToInstructor(id, course));
    }

    // Gestion des erreurs : renvoie 404 avec message lisible au lieu de 500
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<String> handleError(RuntimeException ex) {
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.NOT_FOUND);
    }
}
