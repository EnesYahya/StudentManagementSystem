// ÖĞRENCİ SINIFI

package database;

import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;


public class Student extends User implements IStudentOperations {
    private List<Department> departments;
    private String schoolNumber;
    private Map<Course, Grade> courseGrades;
    private List<Course> enrolledCourses; 


    public Student(String id, String firstName, String lastName, String password, String gender, String schoolNumber) {
        super(id, firstName, lastName, password, gender);
        this.departments = new ArrayList<>();
        this.enrolledCourses = new ArrayList<>();
        this.schoolNumber = schoolNumber;
        this.courseGrades = new HashMap<>();
    }
    
    @Override
    public String getSchoolNumber() {
        return schoolNumber;
    }
    
    @Override
    public List<Department> getDepartments() {
        return departments;
    }
    
    @Override
    public void addDepartment(Department department) {
        departments.add(department);
    }
    
    @Override
    public Map<Course, Grade> getCourseGrades() {
        return courseGrades;
    }

    @Override
    public void enrollCourse(Course course) {
        if (!courseGrades.containsKey(course)) {
            courseGrades.put(course, new Grade());
            System.out.println("Enrolled in course: " + course.getName());
            enrolledCourses.add(course);
        } else {
            System.out.println("Already enrolled in course: " + course.getName());
        }
    }
    
    @Override
    public List<Course> getEnrolledCourses() {
        return enrolledCourses;
    }

    @Override
    public void dropCourse(Course course) {
        if (courseGrades.containsKey(course)) {
            courseGrades.remove(course);
            System.out.println("Dropped course: " + course.getName());
            enrolledCourses.remove(course);
        } else {
            System.out.println("Not enrolled in course: " + course.getName());
        }
    }

    @Override
    public void displayProfile() {
        System.out.println("Student Profile:");
        System.out.println("Name: " + getName() + " " + getSurname());
        System.out.println("Department: " + departments);
        System.out.println("School Number: " + schoolNumber);
    }
    
    public List<Course> getCoursesByDepartment(Department department) {
        return department.getCourses();
    }
    
    @Override
    public String toString() {
        return " Öğrenci Adı: " + getFullName();
    }
}
