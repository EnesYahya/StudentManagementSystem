// ÖĞRETMEN SINIFI

package database;

import java.util.ArrayList;
import java.util.List;

public class Teacher extends User implements ITeacherOperations {
    private Department department;
    private List<Course> courses;
    private List<Course> assignedCourses;

    private List<Student> students;

    public Teacher(String id, String firstName, String lastName, String password, String gender, Department department) {
        super(id, firstName, lastName, password, gender);
        this.department = department;
        this.courses = new ArrayList<>();
        this.assignedCourses = new ArrayList<>();
        this.students = new ArrayList<>();
    }

    @Override
    public Department getDepartment() {
        return department;
    }
    
    @Override
    public void setDepartment(Department department) {
        this.department = department;
    }
    
    @Override
    public List<Course> getCourses() {
        return courses;
    }

    @Override
    public void addCourse(Course course) {
        courses.add(course);
        System.out.println("Course added to teacher: " + getFullName() + "  " + course.getName());
    }
    
    @Override
    public List<Course> getAssignedCourses() {
        return assignedCourses;
    }

    @Override
    public void addAssignedCourse(Course course) {
        assignedCourses.add(course);
        System.out.println("Course added to teacher: " + getFullName() + "  " + course.getName());
    }

    @Override
    public void removeAssignedCourse(Course course) {
        assignedCourses.remove(course);
        System.out.println("Course removed from teacher: " + course.getName());
    }

    @Override
    public void addStudent(Student student) {
        students.add(student);
    }
    
    @Override
    public void removeStudent(Student student) {
        students.remove(student);
    }
    
    @Override
    public void displayProfile() {
        System.out.println("Teacher Profile:");
        System.out.println("Name: " + getName() + " " + getSurname());
        System.out.println("id: " + getId());
        System.out.println("Cinsiyet: " + getGender());
        System.out.println("Bölüm: " + getDepartment());

        
    }

}
