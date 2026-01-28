import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import javax.swing.*;

public class Main extends JFrame {
	private static final long serialVersionUID = 1L;
	
	private EmployeeService employeeService;
	private ShiftService shiftService;
	private ScheduleService scheduleService;
	
	// user components
	private JTabbedPane tabbedPane;
	private JPanel employeePanel;
	private JPanel shiftPanel;
	private SchedulePanel schedulePanel;
	
	// set up main window
	public Main() {
		super("Main Window");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setSize(900, 600);
		setLocationRelativeTo(null); // center window 
		initilizeServices();
		initComponents();
		setVisible(true);
	}
	
	// initialize service objects
	private void initilizeServices() {
		this.employeeService =new EmployeeService();
		this.shiftService = new ShiftService();
		this.scheduleService = new ScheduleService(employeeService, shiftService);
	}
	
	// create the user components
	private void initComponents() {
		tabbedPane = new JTabbedPane();
		// initialize panel for each tab
		employeePanel = new EmployeesPanel(employeeService);
		shiftPanel = new ShiftsPanel(shiftService);
		schedulePanel = new SchedulePanel(employeeService, shiftService, scheduleService);
		
		// add tabs to pane
		tabbedPane.addTab("Employees", employeePanel);
		tabbedPane.addTab("Shifts", shiftPanel);
		tabbedPane.addTab("Schedule", schedulePanel);
		
		// refresh schedule data 
		tabbedPane.addChangeListener(e ->{
			if (tabbedPane.getSelectedComponent() == schedulePanel) {
			schedulePanel.refreshData();
			}
		});
		
		// add tab pane to the frame
		add(tabbedPane);
		
	}
	
	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> {
		    new Main();
		});

	}
}
