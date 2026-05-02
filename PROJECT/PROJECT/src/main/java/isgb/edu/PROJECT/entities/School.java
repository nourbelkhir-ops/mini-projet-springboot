package isgb.edu.PROJECT.entities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "t_school")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class School implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "PK_school")
    private Integer idSchool;

    @Column(name = "cl_name_school")
    private String name;

    @Column(name = "cl_phone")
    private Integer phone;


    @OneToMany(mappedBy = "school", cascade = {CascadeType.PERSIST, CascadeType.MERGE}, fetch = FetchType.EAGER)
    @JsonIgnoreProperties({"school", "hibernateLazyInitializer", "handler"})
    private List<Department> departments = new ArrayList<>();

    @OneToMany(mappedBy = "school", cascade = {CascadeType.PERSIST, CascadeType.MERGE}, fetch = FetchType.EAGER)
    @JsonIgnoreProperties({"school", "hibernateLazyInitializer", "handler"})
    private List<Student> students = new ArrayList<>();

    @OneToMany(mappedBy = "school", cascade = {CascadeType.PERSIST, CascadeType.MERGE}, fetch = FetchType.EAGER)
    @JsonIgnoreProperties({"school", "courses", "hibernateLazyInitializer", "handler"})
    private List<Instructor> instructors = new ArrayList<>();

    public School() {}

    public Integer getIdSchool() { return idSchool; }
    public void setIdSchool(Integer idSchool) { this.idSchool = idSchool; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Integer getPhone() { return phone; }
    public void setPhone(Integer phone) { this.phone = phone; }

    public List<Department> getDepartments() { return departments; }
    public void setDepartments(List<Department> departments) { this.departments = departments; }

    public List<Student> getStudents() { return students; }
    public void setStudents(List<Student> students) { this.students = students; }

    public List<Instructor> getInstructors() { return instructors; }
    public void setInstructors(List<Instructor> instructors) { this.instructors = instructors; }
}



