//BÖLÜM SINIFI

package database;


import java.util.ArrayList;
import java.util.List;

public class Department extends Education {
    private List<Course> courses;
    private List<Teacher> teachers;
    private List<Student> students;

   

    public Department(String id, String name) {
        super(id, name);
        this.courses = new ArrayList<>(); 
        this.teachers = new ArrayList<>();
        this.students = new ArrayList<>();
    }

    public void addCourse(Course course) {
        courses.add(course);
    }

    public void removeCourse(Course course) {
        courses.remove(course);
    }

    public List<Course> getCourses() {
        return courses;
    }
    
    public void addStudent(Student student) {
        students.add(student);
    }
    
    public List<Student> getStudents() {
        return students;
    }
    
    public void addTeacher(Teacher teacher) {
        teachers.add(teacher);
    }
    
    public List<Teacher> getTeachers() {
        return teachers;
    }
    
    @Override
    public void displayDetails() {
        System.out.println("Department: " + getName());
        for (Course course : courses) {
            System.out.println("  - " + course.getName());
        }
    }
    
    @Override
    public String toString() {
        return name; 
    }

}
