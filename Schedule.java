public class Schedule {

	// schedule properties 
	private int scheduleId;
	private int employeeId;
	private int shiftId;
	
	// initialize schedule entry 
	public Schedule(int scheduleId, int employeeId, int shiftId) {
		this.scheduleId = scheduleId;
		this.employeeId = employeeId;
		this.shiftId = shiftId;
	}

	// returns schedule id 
	public int getScheduleId() {
		return scheduleId;
	}

	// updates schedule id
	public void setScheduleId(int scheduleId) {
		this.scheduleId = scheduleId;
	}

	// returns employee id
	public int getEmployeeId() {
		return employeeId;
	}

	// updates employee id
	public void setEmployeeId(int employeeId) {
		this.employeeId = employeeId;
	}

	// returns shift id
	public int getShiftId() {
		return shiftId;
	}

	// updates shift id
	public void setShiftId(int shiftId) {
		this.shiftId = shiftId;
	}

	@Override
	public String toString() {
		return "Schedule " + scheduleId + " | " + employeeId + " | " + shiftId;
	}
}
