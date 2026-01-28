import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class SchedulePanel extends JPanel{
	private static final long serialVersionUID = 1L;
	
	
	private JPanel formPanel;
	private EmployeeService employeeService;
	private ShiftService shiftService;
	private ScheduleService scheduleService;
	
	// user components 
	private JComboBox<Employee> employeeDropdown;
	private JComboBox<Shift> shiftDropdown;
	private JButton assignButton;
	private JTable table;
	private DefaultTableModel tableModel; 
	
	// builds the scheduling user interface 
	public SchedulePanel(EmployeeService eService, ShiftService sService, ScheduleService schService) {
		this.employeeService = eService;
		this.shiftService = sService;
		this.scheduleService = schService;
		setLayout(new BorderLayout());
		
		// top form 
		formPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
		formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		
		// drop down for shift and employee
		employeeDropdown = new JComboBox<>();
		shiftDropdown = new JComboBox<>();
		
		// top panel selection row and button row 
		JPanel topPanel = new JPanel(new BorderLayout());
		topPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

		JPanel row1 = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));

		// re-initilize drop downs used
		employeeDropdown = new JComboBox<>();
		shiftDropdown = new JComboBox<>();

		row1.add(new JLabel("Employee:"));
		row1.add(employeeDropdown);
		row1.add(new JLabel("Shift:"));
		row1.add(shiftDropdown);


		JPanel row2 = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));

		// button to assign the shift to the schedule 
		assignButton = new JButton("Assign Shift");
		row2.add(assignButton);

		
		topPanel.add(row1, BorderLayout.CENTER);
		topPanel.add(row2, BorderLayout.SOUTH);

		add(topPanel, BorderLayout.NORTH);

		// table to display the schedule assignments 
		String[] columns = {"ID", "Employee", "Shift"};
		tableModel = new DefaultTableModel(columns, 0) {
		public boolean isCellEditable(int row, int column) {
			return false;
			}
		};
		table = new JTable(tableModel);
		JScrollPane scrollPane = new JScrollPane(table);
		add(scrollPane, BorderLayout.CENTER);
		
		// load initial drop down and table data 
		populateDropdowns();
		refreshScheduleTable();
			
		// assign the button click 
		assignButton.addActionListener(e ->{
			Employee selectedE = (Employee) employeeDropdown.getSelectedItem();
			Shift selectedS = (Shift) shiftDropdown.getSelectedItem();
			
			// check if selection is valid 
			if (selectedE == null || selectedS == null) {
				JOptionPane.showMessageDialog(this, "Please Select Both the Employee and Shift.", 
				"Error", JOptionPane.ERROR_MESSAGE);
				return;
			}
			
			// create schedule entry 
			Schedule result = scheduleService.createSchedule(selectedE.getId(), selectedS.getId());
			
			// if service is rejected, display error message
			if (result == null) {
				JOptionPane.showMessageDialog(this, "Invalid Selection.",
				"Error", JOptionPane.ERROR_MESSAGE);
				return;
			}
			
			// refresh table 
			refreshScheduleTable();
		});	
	}
	
	// refreshes both drop down selections 
	public void refreshData() {
		   populateDropdowns();
		   refreshScheduleTable();
		}
	
	// loads employee and shift options into the drop downs 
	private void populateDropdowns() {
		employeeService.getAllEmployees().forEach(employeeDropdown :: addItem);
		shiftService.getAllShifts().forEach(shiftDropdown :: addItem);
	}

	// reloads schedule entries into the table 
	private void refreshScheduleTable() {
		tableModel.setRowCount(0);
		
		List<Schedule> schedules = scheduleService.getAllSchedules();
		
		for (Schedule sch : schedules) {
			Employee e = employeeService.findById(sch.getEmployeeId());
			Shift s = shiftService.findById(sch.getShiftId());
			
			String employeeText = (e != null ) ? e.toString() : "Employee #" + sch.getEmployeeId();
			String shiftText = (s != null) ? s.toString() : "Shift #" + sch.getShiftId();
			
			tableModel.addRow(new Object[]{
				sch.getScheduleId(), employeeText, shiftText
			});
		}
	}
}
