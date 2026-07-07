package studentExam;

import java.awt.Component;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

import newadmission.Admission;

public class StudentLogin extends JFrame implements ActionListener {

	ArrayList<Admission> arrayList = new ArrayList<Admission>();
	private JButton loginButton;
	private JTextField userNameTextField;
	private JPasswordField passwordField;

	public StudentLogin() {
		ImageIcon imageIcon = new ImageIcon("C:\\Users\\ASUS\\Pictures\\bg2.jpg");
		setIconImage(imageIcon.getImage());
		setVisible(true);
		setExtendedState(JFrame.MAXIMIZED_BOTH);
		setLayout(null);
		setTitle("Student Login");

		JLabel studentLoginJLabel = new JLabel("Student Login");
		studentLoginJLabel.setBounds(500, 0, 500, 100);
		studentLoginJLabel.setFont(new Font("Arial", Font.BOLD, 40));
		add(studentLoginJLabel);

		JLabel userNameJLabel = new JLabel("UserName");
		userNameJLabel.setBounds(400, 100, 300, 100);
		userNameJLabel.setFont(new Font("Arial", Font.BOLD, 30));
		add(userNameJLabel);

		userNameTextField = new JTextField();
		userNameTextField.setBounds(600, 130, 300, 40);
		add(userNameTextField);

		JLabel passwordJLabel = new JLabel("Password");
		passwordJLabel.setBounds(400, 200, 300, 100);
		passwordJLabel.setFont(new Font("Arial", Font.BOLD, 30));
		add(passwordJLabel);

		passwordField = new JPasswordField();
		passwordField.setBounds(600, 230, 300, 40);
		add(passwordField);

		loginButton = new JButton("Login");
		loginButton.setBounds(600, 300, 300, 40);
		add(loginButton);
		loginButton.addActionListener(this);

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
				String studentPhoto = resultSet.getString(18);
				String password = resultSet.getString(19);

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
				admission.setStudentPhotoPath(studentPhoto);
				admission.setPassword(password);

				arrayList.add(admission);
			}
			connection.close();
		} catch (Exception e) {
			e.printStackTrace();
		}

		invalidate();
		validate();
		repaint();

	}

	public static void main(String[] args) {
		new StudentLogin();
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		boolean studentLogin = false;
		if (e.getSource() == loginButton) {
			for (int i = 0; i < arrayList.size(); i++) {
				String username = arrayList.get(i).getContactNumber();
				String password = arrayList.get(i).getPassword();
				String firstName = arrayList.get(i).getFirstName();
				String middleName = arrayList.get(i).getMiddleName();
				String lastName = arrayList.get(i).getLastName();
				String studentPhoto = arrayList.get(i).getStudentPhotoPath();
				String studentName = firstName +" "+ middleName+" "+ lastName;

				if (username.equals(userNameTextField.getText()) && password.equals(passwordField.getText())) {
					studentLogin = true;
					new StudentExamFrame(studentName,studentPhoto);
					break;
				} else {
					studentLogin = false;
				}
			}

			if (!studentLogin) {
				JOptionPane.showMessageDialog(loginButton, "Please enter correct username and password");
			}
		}

	}
}