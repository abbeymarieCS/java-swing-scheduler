import java.awt.GridLayout;
import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

// panel for creating and viewing shifts 
public class ShiftsPanel extends JPanel {
	private static final long serialVersionUID = 1L;
	
	// user components 
	private JPanel formPanel;
	private DefaultTableModel tableModel;
	private JTextField dateField, startField, endField, departmentField;
	private ShiftService shiftService;
	
	// builds the shift form and table 
	public ShiftsPanel(ShiftService shiftService) {
		this.shiftService = shiftService;
		setLayout(new BorderLayout());
		
		// form panel for shifts
		formPanel = new JPanel(new GridLayout( 5, 2, 5, 5));
		formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		add(formPanel, BorderLayout.NORTH);
		
		// input fields 
		dateField = new JTextField();
		startField = new JTextField();
		endField = new JTextField();
		departmentField = new JTextField();
		JButton addButton = new JButton("Add Shift");
		
		// table model for labels and fields 
		formPanel.add(new JLabel("Date:")); formPanel.add(dateField);
		formPanel.add(new JLabel("Start:")); formPanel.add(startField);
		formPanel.add(new JLabel("End:")); formPanel.add(endField);
		formPanel.add(new JLabel("Department:")); formPanel.add(departmentField);
		formPanel.add(new JLabel("")); formPanel.add(addButton);
		
		// table model for displaying shifts 
		String[] columns = {"ID", "Date", "Start", "End", "Department"};
		tableModel = new DefaultTableModel(columns, 0) {
		public boolean isCellEditable(int row, int column) {
			return false;
			}
		};
		
		// shift table 
		JTable shiftTable = new JTable(tableModel);
		add(new JScrollPane(shiftTable), BorderLayout.CENTER);
		
		// load initial table data 
		refreshShiftTable();

		addButton.addActionListener(e -> addShift());
	}
	
	// reads form input and creates shift 
	private void addShift() {
		String dateText = dateField.getText().trim();
		String startText = startField.getText().trim();
		String endText = endField.getText().trim();
		String departmentText = departmentField.getText().trim();
			
		// check if selection is valid 
		if (dateText.isEmpty() || startText.isEmpty() || endText.isEmpty() || departmentText.isEmpty()) {
			JOptionPane.showMessageDialog(this, "Please Enter All Fields to Continue.",
					"Missing Information.", JOptionPane.ERROR_MESSAGE);
			return;
		}
	
		try {
			// analyze date/time input 
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
			LocalDate date = LocalDate.parse(dateText, formatter);
			LocalTime start = LocalTime.parse(startText);
			LocalTime end = LocalTime.parse(endText);
			
			// make sure that end time is after start time 
			if (!end.isAfter(start)) {
				JOptionPane.showMessageDialog(this, "End Time Must be After Start Time", 
				"Error", JOptionPane.ERROR_MESSAGE);
				return;
			}
			
			// create shift using shift service 
			shiftService.createShift(date, start, end, departmentText);
			
			// refresh table 
			refreshShiftTable();
			dateField.setText("");
			startField.setText("");
			endField.setText("");
			departmentField.setText("");
			
		}catch(DateTimeParseException ex){
			// show error message if input is invaild 
			JOptionPane.showMessageDialog(this, "Invalid Date/Time Format.\n"+
			"Date Must be: MM/DD/YYYY (EX: 01/26/2026)\n" +
			"Start/End Must be in: HH:MM in 24-hour time.",
			"Format Error",
			JOptionPane.ERROR_MESSAGE);
			
		}
	}
	
	// reloads shift data into table 
	private void refreshShiftTable() {
		tableModel.setRowCount(0);
		
		for (Shift s : shiftService.getAllShifts()) {
			tableModel.addRow(new Object[] {
					s.getId(), s.getDate(), s.getStartTime(), s.getEndTime(), s.getDepartment()
			});
		}
	}
}
	
