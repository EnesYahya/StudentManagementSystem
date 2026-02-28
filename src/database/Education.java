// DERS ve BÖLÜM SINIFLARI İÇİN ABSTRACT CLASS

package database;

public abstract class Education {
    protected String id;
    protected String name;

    public Education(String id, String name) {
        this.id = id;
        this.name = name;
    }
    
    public String getId() {
		return id;
	}
    
    public String getName() {
		return name;
	}

	public abstract void displayDetails();

}
