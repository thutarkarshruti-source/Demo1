package enquiry;

import java.awt.Font;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;

import javax.swing.ImageIcon;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollBar;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import newadmission.NewAdmission;

public class AllEnquiry extends JFrame {

	public AllEnquiry() {
		ImageIcon imageIcon = new ImageIcon("C:\\Users\\ASUS\\Pictures\\bg2.jpg");
		setIconImage(imageIcon.getImage());
		setVisible(true);
		setExtendedState(JFrame.MAXIMIZED_BOTH);
		setLayout(null);
		setTitle("All Enquiry");
		
		
		JLabel allStudentAdmissionLabel = new JLabel("All Enquiry");
		allStudentAdmissionLabel.setBounds(500, 0, 800, 100);
		allStudentAdmissionLabel.setFont(new Font("Arial", Font.BOLD, 50));
		add(allStudentAdmissionLabel);
		
		String column[] = { "StudentId", "FName", "MName", "LName", "CNumber", "DOB", "Courses", "Gender", "Address",
				"Remark" };
		ArrayList<Enquiry> arrayList = new ArrayList<Enquiry>();
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/javaproject", "root", "Shumayla@123");
			Statement statement = connection.createStatement();
			String query = "select * from enquiry";
			ResultSet resultSet = statement.executeQuery(query);
			while (resultSet.next()) {
				Enquiry enquiry = new Enquiry();
				int studnetId = resultSet.getInt(1);
				String firstName = resultSet.getString(2);
				String middleName = resultSet.getString(3);
				String lastName = resultSet.getString(4);
				String contactNumber = resultSet.getString(5);
				String dateOfBirth = resultSet.getString(6);
				String courses = resultSet.getString(7);
				String gender = resultSet.getString(8);
				String address = resultSet.getString(9);
				String remark = resultSet.getString(10);

				enquiry.setStudentId(studnetId);
				enquiry.setFirstName(firstName);
				enquiry.setMiddleName(middleName);
				enquiry.setLastName(lastName);
				enquiry.setContactNumber(contactNumber);
				enquiry.setDateOfBirth(dateOfBirth);
				enquiry.setCourses(courses);
				enquiry.setGender(gender);
				enquiry.setAddress(address);
				enquiry.setRemark(remark);

				arrayList.add(enquiry);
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
		jScrollPane.setBounds(300, 100, 800, 600);
		add(jScrollPane);
		for (int i = 0; i < arrayList.size(); i++) {
			Enquiry enquiry = arrayList.get(i);
			defaultTableModel
					.addRow(new Object[] { enquiry.getStudentId(), enquiry.getFirstName(), enquiry.getMiddleName(),
							enquiry.getLastName(), enquiry.getContactNumber(), enquiry.getDateOfBirth(),
							enquiry.getCourses(), enquiry.getGender(), enquiry.getAddress(), enquiry.getRemark() });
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
				Object[] objects = { "Update Enquiry", "Convert to admission" };
				int enquiry = JOptionPane.showOptionDialog(null, "Please select", "Enquiry", JOptionPane.DEFAULT_OPTION,
						JOptionPane.INFORMATION_MESSAGE, null, objects, objects[0]);
				if (enquiry == 0) {
					new EnquiryFrame(vector);
				} else {
					new newadmission.NewAdmission(vector, "Convert to admission");
				}

			}
		});
	}

	public static void main(String[] args) {
		new AllEnquiry();
	}
}