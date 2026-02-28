//DERS SINIFI

package database;

import java.util.ArrayList;
import java.util.List;

public class Course extends Education {
    private Teacher assignedTeacher;
    private List<Teacher> teachers;
    private List<Student> students;
    private Department department;

    public Course(String id, String name, Department department) {
        super(id, name);
        this.department = department;
        this.assignedTeacher = new Teacher(null, null, null, null, null, null);
        this.teachers = new ArrayList<>();
        this.students = new ArrayList<>();
    }
    
    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    @Override
    public void displayDetails() {
        System.out.println("Course: " + name + " | Department: " + department.getName());
    }
    
    public void addTeachers(Teacher teacher) {
        teachers.add(teacher);
        System.out.println("Teacher added to course: " + getName());

    }
    
    public List<Teacher> getTeachers() {
        return teachers;
    }

    public Teacher getAssignedTeacher() {
        return assignedTeacher;
    }
    
    public void addStudents(Student student) {
        students.add(student);
        System.out.println("student added to course: " + getName());
    }
    
    public void removeStudent(Student student) {
        students.remove(student);
    }
    
    public List<Student> getStudents() {
        return students;
    }

    public void setAssignedTeacher(Teacher assignedTeacher) {
        this.assignedTeacher = assignedTeacher;
    }

    @Override
    public String toString() {
        return "Ders ID: " + id + ", Ders Adı: " + name +
               (assignedTeacher != null ? ", Atanan Öğretmen: " + assignedTeacher.getFullName() : "" ) + ", Dersin ait olduğu bölüm: " + department.getName() ;
    }
}