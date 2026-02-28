// ÖĞRETMEN İŞLEMLERİ İÇİN INTERFACE CLASS

package database;

import java.util.List;

public interface ITeacherOperations {
	Department getDepartment();
    void setDepartment(Department department);
    public List<Course> getCourses();
    void addCourse(Course course);
	void addAssignedCourse(Course course);
	List<Course> getAssignedCourses();
    void removeAssignedCourse(Course course);
    void addStudent(Student student);
	void removeStudent(Student student);

}
