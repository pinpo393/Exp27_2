
public class EmployeeApp {

	public static void main(String[] args) {

		Employee e = new Employee(1001, "Taro");
		System.out.println(e.getId());
		System.out.println(e.getName());
		e.setName("Hanamko");
		System.out.println(e.getName());
		
	}

}
