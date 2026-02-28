// ÖĞRENCİ İŞLEMLERİ İÇİN INTERFACE CLASS


package database;

import java.util.List;
import java.util.Map;

public interface IStudentOperations {
    void enrollCourse(Course course);
    void dropCourse(Course course);
    void displayProfile();
	String getSchoolNumber();
	List<Department> getDepartments();
	void addDepartment(Department department);
	List<Course> getEnrolledCourses();
	Map<Course, Grade> getCourseGrades();
}

