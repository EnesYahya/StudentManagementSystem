// ÖĞRENCİ, ÖĞRETMEN, ADMİN KULLANICI TİPLERİ İÇİN ABSTRACT SINIF

package database;

public abstract class User {
    protected String id;
    protected String name;
    protected String surname;
    protected String password;
    protected String gender;

    public User(String id, String name, String surname, String password, String gender) {
        this.id = id;
        this.name = name;
        this.surname = surname;
        this.password = password;
        this.gender = gender;
    }

    public String getId() { return id; }
    public String getPassword() { return password; }
    public String getFullName() { return name + " " + surname; }
    public String getName() { return name; }
    public String getSurname() { return surname; }

    public String getGender() { return gender; }

    public abstract void displayProfile();
    public void changePassword(String newPassword) {
        this.password = newPassword;
    }
}
