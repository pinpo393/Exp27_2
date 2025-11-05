
public class Employee {

	private int id;
	private String name;
	
	public Employee(int id, String name) {
		this.id = id;
		this.name = name;
	}
	
	
	//読み取り専
	public int getId() {
		return id;
	}
	
	
	//name 読み書き可
	public String getName() {return name; }
	public void setName(String n) {name = n;}
	
	
}
