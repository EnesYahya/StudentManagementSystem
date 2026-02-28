// VERİ EKLEME SİLME GÜNCELLEME GİBİ BÜTÜN İŞLEMLER BU CLASSTAKİ MAPLER ÜZERİNDE YAPILMAKTADIR.

package database;

import java.util.*;

/* 
ADMİN GİRİŞ BİLGİLERİ :
 admin1, 1234
*/
/* 
ÖĞRETMEN GİRİŞ BİLGİLERİ :
teacher1, pass1
teacher2, pass2
teacher3, pass3
teacher4, pass4
teacher5, pass4   
*/        
/* 
ÖĞRENCİ GİRİŞ BİLGİLERİ :
student1, pass1
student2, pass2
student3, pass3
student4, pass4
student5, pass5
student6, pass6
student7, pass7
student8, pass8
student9, pass9
student10, pass10
*/

public class Database {
    public static HashMap<String, Admin> admins = new HashMap<>();
    public static HashMap<String, Teacher> teachers = new HashMap<>();
    public static HashMap<String, Student> students = new HashMap<>();
    public static HashMap<String, Course> courses = new HashMap<>();
    public static HashMap<String, Department> departments = new HashMap<>();

    static {
        admins.put("admin1", new Admin("admin1", "Yönetici", "Yönetici", "1234", "Erkek"));
        
        for (int i = 1; i <= 5; i++) { // 5 bölüm
            Department department = new Department("department" + i, "Bölüm" + i);
            departments.put("department" + i, department);
        }
        
        
        
        int courseCounter = 1;
        for (int i = 1; i <= 5; i++) { // Her bölüm için
            Department department = departments.get("department" + i); 
            for (int j = 1; j <= 2; j++) { 
                String courseId = "course" + courseCounter;
                Course course = new Course(courseId, "Ders" + courseCounter, department);
                department.addCourse(course); 
                courses.put(courseId, course); 
                courseCounter++;
            }
        }

        int teacherCounter = 1;
        for (int i = 1; i <= 5; i++) {
            Department department = departments.get("department" + i);
                String teacherId = "teacher" + teacherCounter;
                Teacher teacher = new Teacher(teacherId, "Öğretmen", "" + teacherCounter, "pass" + teacherCounter, "Kadın", department); // Kursu oluştur
                department.addTeacher(teacher);
                for (Course course : department.getCourses()) { 
                    teacher.addCourse(course); 
                    course.addTeachers(teacher); 
                }
                teachers.put(teacherId, teacher); 
                teacherCounter++;
        }

        
        int studentCounter = 1;
        for (int i = 1; i <= 5; i++) {
            Department department = departments.get("department" + i); 
            for (int j = 1; j <= 2; j++) { 
                String studentId = "student" + studentCounter;
                Student student = new Student(studentId, "Öğrenci", "" + studentCounter, "pass" + studentCounter,  "Erkek", "1306220050" + studentCounter);
                department.addStudent(student); 
                student.addDepartment(department);
                students.put(studentId, student); 
                studentCounter++;
            }
        }
             
    }
}