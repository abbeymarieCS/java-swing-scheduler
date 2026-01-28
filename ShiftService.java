import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

// class for managing shifts 
public class ShiftService {
private List<Shift> shifts;
	
	// tracks the next available shift 
	private int nextId;
	
	// initialize shift storage 
	public ShiftService() {
		this.shifts = new ArrayList<>();
		nextId = 1;
	}
	// creates and stores a new shift
	public Shift createShift(LocalDate date, LocalTime startTime, LocalTime endTime, String department) {
		Shift s = new Shift(nextId, date, startTime, endTime, department);
		shifts.add(s);
		
		nextId = nextId + 1;
		
		return s;
	}
	
	// finds a shift by id 
	public Shift findById(int id){
		for (Shift s : shifts) {
			if (s.getId() == id) {
				return s;
			}
			
		}
		return null; // not found 
	}
	
	// returns all shifts 
	public List<Shift> getAllShifts() {
	   return shifts;
	}
}
