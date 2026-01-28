import java.time.LocalDate;
import java.time.LocalTime;

public class Shift {

	// shift properties 
	private int id; 
	private LocalDate date;
	private LocalTime startTime;
	private LocalTime endTime;
	private String department; 
	
	// creates a valid time range
	public Shift(int id, LocalDate date, LocalTime startTime, LocalTime endTime, String department) {
		if(!endTime.isAfter(startTime)) {
			throw new IllegalArgumentException("End Time must be after start time.");
		}
		
		this.id = id;
		this.date = date;
		this.startTime = startTime;
		this.endTime = endTime;
		this.department = department;
	}

	// returns shift id
	public int getId() {
		return id;
	}

	// updates shift id 
	public void setId(int id) {
		this.id = id;
	}

	// returns shift date
	public LocalDate getDate() {
		return date;
	}

	// updates shift date 
	public void setDate(LocalDate date) {
		this.date = date;
	}

	// returns shift start time 
	public LocalTime getStartTime() {
		return startTime;
	}

	// updates shift start time 
	public void setStartTime(LocalTime startTime) {
		this.startTime = startTime;
	}

	// returns shift end time
	public LocalTime getEndTime() {
		return endTime;
	}

	// update shift end time 
	public void setEndTime(LocalTime endTime) {
		this.endTime = endTime;
	}

	// returns shift department
	public String getDepartment() {
		return department;
	}

	// updates shift department 
	public void setDepartment(String department) {
		this.department = department;
	}

	@Override
	public String toString() {
		return "Shift " + id + " | " + date + " | " + startTime + " - " + endTime
				+ " | " + department;
	}
	
}
