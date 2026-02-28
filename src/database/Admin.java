// ADMİN SINIFI

package database;

import database.Database.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.swing.table.DefaultTableModel;

public class Admin extends User implements IAdminOperations {
    private List<Teacher> teachers;
    private List<Student> students;
    private List<Course> courses;

    public Admin(String id, String firstName, String lastName, String password, String gender) {
        super(id, firstName, lastName, password, gender);
        this.teachers = new ArrayList<>();
        this.students = new ArrayList<>();
        this.courses = new ArrayList<>();
    }
    
    @Override
    public void displayProfile() {
        System.out.println("Admin Profile:");
        System.out.println("Name: " + getName() + " " + getSurname());
        System.out.println("id: " + getId());
        System.out.println("Cinsiyet: " + getGender());
        
    }
    
    @Override
    public DefaultTableModel displayAllStudentsTableModel() {
        // Tablo modeli oluştur
        String[] columnNames = {"ID", "Ad", "Soyad", "Şifre", "Cinsiyet", "Öğrenci Numarası", "Bölümler", "Dersler"};
        DefaultTableModel model = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        // Verileri tabloya ekle
        for (Map.Entry<String, Student> entry : Database.students.entrySet()) {
            Student student = entry.getValue();
            List<Course> courseList = student.getEnrolledCourses();
            String courses = courseList.stream()
                                       .map(Course::getName)
                                       .reduce((c1, c2) -> c1 + ", " + c2)
                                       .orElse("Ders Yok");

            List<Department> departmentList = student.getDepartments();
            String departments = departmentList.stream()
                                               .map(Department::getName)
                                               .reduce((c1, c2) -> c1 + ", " + c2)
                                               .orElse("Bölüm Yok");

            model.addRow(new Object[]{
                    student.getId(),
                    student.getName(),
                    student.getSurname(),
                    student.getPassword(),
                    student.getGender(),
                    student.getSchoolNumber(),
                    departments,
                    courses
            });
        }

        return model;
    }
    

	@Override
	public DefaultTableModel displayAllTeachersTableModel() {
        String[] columnNames = {"ID", "Ad", "Soyad", "Şifre", "Cinsiyet", "Bölüm", "Branşları", "Atanan Dersler"};
        DefaultTableModel model = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; 
            }
        };
        // Verileri tabloya ekle
        for (Map.Entry<String, Teacher> entry : Database.teachers.entrySet()) {
            Teacher teacher = entry.getValue();
            List<Course> courseList = teacher.getCourses();
            String courses = courseList.stream()
                                       .map(Course::getName)
                                       .reduce((c1, c2) -> c1 + ", " + c2) 
                                       .orElse("Ders Yok");
            List<Course> assignedCourseList = teacher.getAssignedCourses();
            String assignedCourses = assignedCourseList.stream()
                                       .map(Course::getName)
                                       .reduce((c1, c2) -> c1 + ", " + c2) 
                                       .orElse("Ders Yok");
            
            model.addRow(new Object[]{
                    teacher.getId(),
                    teacher.getName(),
                    teacher.getSurname(),
                    teacher.getPassword(),
                    teacher.getGender(),
                    teacher.getDepartment().getName(),
                    courses,
                    assignedCourses
            });
        }		return model;
	}

	@Override
	public DefaultTableModel displayAlDepartmentsTableModel() {
        // Tablo modeli oluştur
        String[] columnNames = {"ID", "Bölüm İsmi", "Bölüm Dersleri", "Bölüm Öğretmenleri", "Bölüm Öğrencileri"};
        DefaultTableModel model = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; 
            }
        };
        // Verileri tabloya ekle
        for (Map.Entry<String, Department> entry : Database.departments.entrySet()) {
            Department department = entry.getValue();
            List<Course> courseList = department.getCourses();
            String courses = courseList.stream()
                                       .map(Course::getName)
                                       .reduce((c1, c2) -> c1 + ", " + c2) 
                                       .orElse("Ders Yok");
            
            List<Teacher> teachersList = department.getTeachers();
            String teachers = teachersList.stream()
                                       .map(Teacher::getFullName)
                                       .reduce((c1, c2) -> c1 + ", " + c2) 
                                       .orElse("Öğretmen Yok");
            
            List<Student> studentsList = department.getStudents();
            String students = studentsList.stream()
                                       .map(Student::getFullName)
                                       .reduce((c1, c2) -> c1 + ", " + c2) 
                                       .orElse("Öğrenci Yok");
            
            
            model.addRow(new Object[]{
                    department.getId(),
                    department.getName(),
                    courses,
                    teachers,
                    students
            });
        }		return model;
	}

	@Override
	public DefaultTableModel displayAllCoursesTableModel() {
        // Tablo modeli oluştur
        String[] columnNames = {"ID", "Dersin İsmi", "Dersin Bölümü", "Dersi Verebilecek Öğretmenler", "Derse Atanan Öğretmen"};
        DefaultTableModel model = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; 
            }
        };
        // Verileri tabloya ekle
        for (Map.Entry<String, Course> entry : Database.courses.entrySet()) {
            Course course = entry.getValue();
            
            List<Teacher> teachersList = course.getDepartment().getTeachers();
            String teachers = teachersList.stream()
                                       .map(Teacher::getFullName)
                                       .reduce((c1, c2) -> c1 + ", " + c2) 
                                       .orElse("Öğretmen Yok");
            
            model.addRow(new Object[]{
                    course.getId(),
                    course.getName(),
                    course.getDepartment(),
                    teachers,
                    course.getAssignedTeacher().getName() == null ? "Henüz Öğretmen Atanmadı" : course.getAssignedTeacher().getFullName()
            });
        }		return model;
	}
}
