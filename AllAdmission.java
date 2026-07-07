package newadmission;

import java.awt.Font;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Vector;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import enquiry.EnquiryFrame;

public class AllAdmission extends JFrame {

	public AllAdmission() {
		ImageIcon imageIcon = new ImageIcon("C:\\Users\\ASUS\\Pictures\\bg2.jpg");
		setIconImage(imageIcon.getImage());
		setVisible(true);
		setExtendedState(JFrame.MAXIMIZED_BOTH);
		setLayout(null);
		setTitle("All Admission");
		
		JLabel allStudentAdmissionLabel = new JLabel("All Student Admission");
		allStudentAdmissionLabel.setBounds(500, 0, 800, 100);
		allStudentAdmissionLabel.setFont(new Font("Arial", Font.BOLD, 50));
		add(allStudentAdmissionLabel);

		String column[] = { "Id","FName", "MName", "LName", "CNumber", "DOB", "Courses", "Gender", "Address", "City",
				"PinCode", "TFees", "PFees", "BFees", "AdharNo", "ReferBy", "Faculty" };
		ArrayList<Admission> arrayList = new ArrayList<Admission>();
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/javaproject", "root", "Shumayla@123");
			Statement statement = connection.createStatement();
			String query = "select * from newadmission";
			ResultSet resultSet = statement.executeQuery(query);
			while (resultSet.next()) {
				Admission admission = new Admission();
				int admissionId = resultSet.getInt(1);
				String firstName = resultSet.getString(2);
				String middleName = resultSet.getString(3);
				String lastName = resultSet.getString(4);
				String contactNumber = resultSet.getString(5);
				String dateOfBirth = resultSet.getString(6);
				String courses = resultSet.getString(7);
				String gender = resultSet.getString(8);
				String address = resultSet.getString(9);
				String city = resultSet.getString(10);
				String pinCode = resultSet.getString(11);
				String totalFees = resultSet.getString(12);
				String paidFees = resultSet.getString(13);
				String balanceFees = resultSet.getString(14);
				String adharCardNumber = resultSet.getString(15);
				String referBy = resultSet.getString(16);
				String facultyName = resultSet.getString(17);

				admission.setAdmissionId(admissionId);
				admission.setFirstName(firstName);
				admission.setMiddleName(middleName);
				admission.setLastName(lastName);
				admission.setContactNumber(contactNumber);
				admission.setDateOfBirth(dateOfBirth);
				admission.setCourses(courses);
				admission.setGender(gender);
				admission.setAddress(address);
				admission.setCity(city);
				admission.setPinCode(pinCode);
				admission.setTotalFees(totalFees);
				admission.setPaidFees(paidFees);
				admission.setBalanceFees(balanceFees);
				admission.setAdharCardNumber(adharCardNumber);
				admission.setReferBy(referBy);
				admission.setFacultyName(facultyName);

				arrayList.add(admission);
			}
			connection.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		DefaultTableModel defaultTableModel = new DefaultTableModel();
		for (int i = 0; i < column.length; i++) {
			defaultTableModel.addColumn(column[i]);
		}
		JTable jTable = new JTable(defaultTableModel);
		JScrollPane jScrollPane = new JScrollPane(jTable);
		jScrollPane.setBounds(100, 100, 1400, 600);
		add(jScrollPane);
		for (int i = 0; i < arrayList.size(); i++) {
			Admission admission = arrayList.get(i);
			defaultTableModel.addRow(new Object[] { admission.getAdmissionId(),admission.getFirstName(), admission.getMiddleName(),
					admission.getLastName(), admission.getContactNumber(), admission.getDateOfBirth(),
					admission.getCourses(), admission.getGender(), admission.getAddress(), admission.getCity(),
					admission.getPinCode(), admission.getTotalFees(), admission.getPaidFees(),
					admission.getBalanceFees(),  admission.getAdharCardNumber(), admission.getReferBy(), admission.getFacultyName() });
		}

		jTable.setModel(defaultTableModel);
		jTable.invalidate();
		
		jTable.addMouseListener(new MouseListener() {
			@Override
			public void mouseReleased(MouseEvent e) {
			}

			@Override
			public void mousePressed(MouseEvent e) {

			}

			@Override
			public void mouseExited(MouseEvent e) {
			}

			@Override
			public void mouseEntered(MouseEvent e) {
			}

			@Override
			public void mouseClicked(MouseEvent e) {
				Vector<String> vector = defaultTableModel.getDataVector()
						.elementAt(jTable.convertRowIndexToModel(jTable.getSelectedRow()));
				Object[] objects = { "Update Admission"};
				int admission = JOptionPane.showOptionDialog(null, "Please select", "Admission", JOptionPane.DEFAULT_OPTION,
						JOptionPane.INFORMATION_MESSAGE, null, objects, objects[0]);
				if (admission == 0) {
					new NewAdmission(vector,"Update Admission");
				} 
			}
		});

	}

	public static void main(String[] args) {
		new AllAdmission();
	}
}
