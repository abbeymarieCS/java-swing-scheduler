public class Employee {

	// employee properties
	private int id;
	private String name;
	private String role;
	
	// initialize employee
	public Employee(int id, String name, String role) {
		this.id = id;
		this.name = name;
		this.role = role;
	}

	// returns employee id
	public int getId() {
		return id;
	}

	// update the id
	public void setId(int id) {
		this.id = id;
	}

	//returns employee name
	public String getName() {
		return name;
	}

	// updates employee name
	public void setName(String name) {
		this.name = name;
	}

	// return employee role
	public String getRole() {
		return role;
	}

	// updates employee role
	public void setRole(String role) {
		this.role = role;
	}

	@Override
	public String toString() {
		return id + " | " + name + "(" + role + ")";
	} 
	
	
}
