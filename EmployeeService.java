import java.util.List;
import java.util.ArrayList;

// manage employee class
public class EmployeeService {

	private List<Employee> employees;
	
	private int nextId;
	
	// initialize employee storage 
	public EmployeeService() {
		this.employees = new ArrayList<>();
		nextId = 1;
	}
	
	// creates and stores new employee
	public Employee createEmployee(String name, String role) {
		Employee e = new Employee(nextId, name, role);
		employees.add(e);
		
		nextId = nextId + 1;  // adds id for next employee
		
		return e;
	}
	
	// finds an employee by id
	public Employee findById(int id){
		for (Employee e : employees) {
			if (e.getId() == id) {
				return e;
			}
			
		}
		return null; 
	}
	
	// returns all employees
	public List<Employee> getAllEmployees(){
		return employees;
	}
}
