import java.util.List;
import java.util.ArrayList;

public class ScheduleService {

	// service class for creating schedule 
	private List<Schedule> schedules;
	private int nextId;
	
	// references for employee and shift services 
	private EmployeeService employeeService;
	private ShiftService shiftService;
	
	// initialize services and schedule 
	public ScheduleService(EmployeeService employeeService, ShiftService shiftService) {
	   this.employeeService = employeeService;
	   this.shiftService = shiftService;
	   schedules = new ArrayList<>();
	   nextId = 1;
	}

	// create new schedule entry 
	public Schedule createSchedule(int employeeId, int shiftId) {
		
		// validates employee
		Employee e = employeeService.findById(employeeId);
		if ( e == null) {
			return null;
		}
		
		// validates shift
		Shift shift = shiftService.findById(shiftId);
		
		if (shift == null) {
			return null;
		}
		
		// creates schedule 
		Schedule schedule = new Schedule(nextId, employeeId, shiftId);
		
		schedules.add(schedule);
		
		nextId = nextId +1; // increment id for next schedule 
		return schedule;
	}
	
	// returns all schedules for a specific employee
	public List<Schedule> getSchedulesForEmployee(int employeeId){
			List<Schedule>result = new ArrayList<>();
					for (Schedule s : schedules) {
						if(s.getEmployeeId() == employeeId) {
							result.add(s);
						}
					}
					return result; 
		}
		
		// returns all schedules for a specific shift 
		public List<Schedule> getSchedulesForShift(int shiftId) {
			List<Schedule>result = new ArrayList<>();
					for (Schedule s : schedules) {
						if(s.getShiftId() == shiftId) {
							result.add(s);
						}
					}
					return result; 
		}
	
	// returns all schedules 
	public List<Schedule> getAllSchedules() {
	    return schedules;
	}
}
