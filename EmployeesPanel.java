import javax.swing.*;
import java.awt.*;
import javax.swing.table.DefaultTableModel;

// managing employee panel
public class EmployeesPanel extends JPanel{
	
	private static final long serialVersionUID = 1L;

	// input fields and action buttons 
	private JTextField nameField;
	private JTextField roleField;
	private JButton addButton;
	private EmployeeService employeeService;
	
	private JPanel formPanel;
	
	// table components
	private JTable employeeTable;
	private DefaultTableModel tableModel;
	
	// builds the employee management 
	public EmployeesPanel(EmployeeService employeeService) {
		this.employeeService = employeeService;
		setLayout(new BorderLayout());

		// form employee input panel
		formPanel = new JPanel();
		formPanel.setLayout(new GridLayout(0, 2, 8, 8));
		formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		
		nameField = new JTextField();
		roleField = new JTextField();
		addButton = new JButton("Add");
		
		// add components to form panel
		formPanel.add(new JLabel("Name: "));
		formPanel.add(nameField);
		
		formPanel.add(new JLabel("Role: "));
		formPanel.add(roleField);
		
		formPanel.add(new JLabel(""));
		formPanel.add(addButton);
		add(formPanel, BorderLayout.NORTH);
		
		// table model for non editable cells
		tableModel = new DefaultTableModel(new Object[] { "ID", "Name", "Role"}, 0) {
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};
		
		// employee table
		employeeTable = new JTable(tableModel);
		add(new JScrollPane(employeeTable), BorderLayout.CENTER);
		
		// load table data 
		refreshEmployeeTable();
		
		// add button action 
		addButton.addActionListener(e -> {
			String name = nameField.getText().trim();
			String role = roleField.getText().trim();
			
			// if invalid input, display warning message 
			if (name.isEmpty() || role.isEmpty()) {
				JOptionPane.showMessageDialog(this,"Please Enter Both a Name and a Role to Continue.",
				"Missing Information.", JOptionPane.WARNING_MESSAGE);
				return;
			}
			
			// create new employee
			employeeService.createEmployee(name, role);
			
			// refresh table and reset form
			refreshEmployeeTable();
			nameField.setText("");
			roleField.setText("");
			nameField.requestFocusInWindow();
		});
	}
	
	// reloads employee data into the table
	private void refreshEmployeeTable() {
		tableModel.setRowCount(0);
		
		for (Employee emp : employeeService.getAllEmployees()) {
			tableModel.addRow(new Object[] {
					emp.getId(), emp.getName(), emp.getRole()
			});
		}
	}
}
