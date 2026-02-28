// ADMİN İŞLEMLERİ İÇİN INTERFACE CLASS

package database;
import javax.swing.table.DefaultTableModel;


public interface IAdminOperations {
    DefaultTableModel displayAllStudentsTableModel();
    DefaultTableModel displayAllTeachersTableModel();
    DefaultTableModel displayAlDepartmentsTableModel();
    DefaultTableModel displayAllCoursesTableModel();

}