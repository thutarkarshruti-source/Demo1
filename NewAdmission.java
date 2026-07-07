package newadmission;

import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.time.Year;
import java.util.ArrayList;
import java.util.Vector;
import javax.swing.ButtonGroup;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import javax.swing.filechooser.FileSystemView;

public class NewAdmission extends JFrame implements ActionListener {
	private JButton submitButton;
	private JTextField firstNameJTextField;
	private JTextField middleNameJTextField;
	private JTextField lastNameJTextField;
	private JTextField contactNumberJTextField;
	private JTextField addressJTextField;
	private JButton updateButton;
	private JButton clearButton;
	private JRadioButton maleJRadioButton;
	private JRadioButton femaleJRadioButton;
	private JCheckBox javaCheckBox;
	private JCheckBox androidCheckBox;
	private JCheckBox cppCheckBox;
	private JCheckBox cCheckBox;
	private JCheckBox sqlCheckBox;
	private JCheckBox htmlCheckBox;
	private JComboBox dayComboBox;
	private JComboBox monthComboBox;
	private JComboBox yearComboBox;
	private JTextField cityJTextField;
	private JTextField pinCodeJTextField;
	private JTextField totalFeesJTextField;
	private JTextField paidFeesJTextField;
	private JTextField balanceFeesJTextField;
	private JTextField adharCardNumberJTextField;
	private JTextField referByJTextField;
	private JComboBox facultyComboBox;
	Object admissionId = "";
	private JButton uploadPhotoButton;
	private JLabel studentPhotoJLabel;
	private String studentPhotoPath = "";

	public NewAdmission(Vector<String> admissionVector, String enquiry) {

		setVisible(true);
		setExtendedState(JFrame.MAXIMIZED_BOTH);
		setLayout(null);
		setTitle("Addmission");
		ImageIcon imageIcon = new ImageIcon("C:\\Users\\ASUS\\Pictures\\bg2.jpg");
		setIconImage(imageIcon.getImage());

		JLabel studentNewAdmissionLabel = new JLabel("New Admission");
		studentNewAdmissionLabel.setBounds(650, 0, 500, 100);
		studentNewAdmissionLabel.setFont(new Font("Arial", Font.BOLD, 40));
		add(studentNewAdmissionLabel);

		studentPhotoJLabel = new JLabel("");
		studentPhotoJLabel.setBounds(1100, 80, 200, 100);
		add(studentPhotoJLabel);

		uploadPhotoButton = new JButton("Upload Photo");
		uploadPhotoButton.setBounds(1150, 200, 120, 40);
		add(uploadPhotoButton);

		JLabel firstNameJLabel = new JLabel("First Name");
		firstNameJLabel.setBounds(600, 80, 120, 40);
		add(firstNameJLabel);

		firstNameJTextField = new JTextField();
		firstNameJTextField.setBounds(750, 80, 250, 40);
		add(firstNameJTextField);

		JLabel middleNameJLabel = new JLabel("Middle Name");
		middleNameJLabel.setBounds(600, 130, 120, 40);
		add(middleNameJLabel);

		middleNameJTextField = new JTextField();
		middleNameJTextField.setBounds(750, 130, 250, 40);
		add(middleNameJTextField);

		JLabel lastNameJLabel = new JLabel("Last Name");
		lastNameJLabel.setBounds(600, 180, 120, 40);
		add(lastNameJLabel);

		lastNameJTextField = new JTextField();
		lastNameJTextField.setBounds(750, 180, 250, 40);
		add(lastNameJTextField);

		JLabel contactNumberJLabel = new JLabel("Contact Number");
		contactNumberJLabel.setBounds(600, 230, 120, 40);
		add(contactNumberJLabel);

		contactNumberJTextField = new JTextField();
		contactNumberJTextField.setBounds(750, 230, 250, 40);
		add(contactNumberJTextField);

		JLabel dateOfBirthJLabel = new JLabel("Date of Birth");
		dateOfBirthJLabel.setBounds(600, 280, 120, 40);
		add(dateOfBirthJLabel);

		JPanel dateOfBirthJPanel = new JPanel();
		dateOfBirthJPanel.setBounds(750, 280, 250, 40);
		add(dateOfBirthJPanel);

		Vector<String> vector = new Vector<String>();
		for (int i = 1; i <= 31; i++) {
			vector.add(i + "        ");
		}

		dayComboBox = new JComboBox<>(vector);
		dateOfBirthJPanel.add(dayComboBox);

		Vector<String> monthVector = new Vector<String>();
		monthVector.add("January");
		monthVector.add("February");
		monthVector.add("March");
		monthVector.add("April");
		monthVector.add("May");
		monthVector.add("June");
		monthVector.add("July");
		monthVector.add("August");
		monthVector.add("September");
		monthVector.add("October");
		monthVector.add("November");
		monthVector.add("December");

		monthComboBox = new JComboBox<>(monthVector);
		dateOfBirthJPanel.add(monthComboBox);

		Vector<String> yearVector = new Vector<String>();
		int year = Year.now().getValue();

		for (int i = 1990; i <= year; i++) {
			yearVector.add(i + "       ");
		}
		yearComboBox = new JComboBox<>(yearVector);
		dateOfBirthJPanel.add(yearComboBox);

		JLabel interestedCourseJLabel = new JLabel("Interested Course");
		interestedCourseJLabel.setBounds(600, 320, 120, 40);
		add(interestedCourseJLabel);

		JPanel interestedCourseJPanel = new JPanel();
		interestedCourseJPanel.setBounds(665, 320, 500, 40);
		add(interestedCourseJPanel);

		javaCheckBox = new JCheckBox("Java");
		interestedCourseJPanel.add(javaCheckBox);

		androidCheckBox = new JCheckBox("Android");
		interestedCourseJPanel.add(androidCheckBox);

		cppCheckBox = new JCheckBox("C++");
		interestedCourseJPanel.add(cppCheckBox);

		cCheckBox = new JCheckBox("C");
		interestedCourseJPanel.add(cCheckBox);

		sqlCheckBox = new JCheckBox("SQL");
		interestedCourseJPanel.add(sqlCheckBox);

		htmlCheckBox = new JCheckBox("HTML");
		interestedCourseJPanel.add(htmlCheckBox);

		JLabel genderJLabel = new JLabel("Gender");
		genderJLabel.setBounds(600, 370, 120, 40);
		add(genderJLabel);

		JPanel genderJPanel = new JPanel();
		genderJPanel.setBounds(680, 370, 250, 40);
		add(genderJPanel);

		maleJRadioButton = new JRadioButton("Male");
		genderJPanel.add(maleJRadioButton);
		femaleJRadioButton = new JRadioButton("Female");
		genderJPanel.add(femaleJRadioButton);

		ButtonGroup buttonGroup = new ButtonGroup();
		buttonGroup.add(maleJRadioButton);
		buttonGroup.add(femaleJRadioButton);

		JLabel addressJLabel = new JLabel("Address");
		addressJLabel.setBounds(600, 420, 120, 40);
		add(addressJLabel);

		addressJTextField = new JTextField();
		addressJTextField.setBounds(750, 420, 250, 40);
		add(addressJTextField);

		JLabel cityJLabel = new JLabel("City");
		cityJLabel.setBounds(1050, 420, 40, 40);
		add(cityJLabel);

		cityJTextField = new JTextField();
		cityJTextField.setBounds(1100, 420, 100, 40);
		add(cityJTextField);

		JLabel pinCodeJLabel = new JLabel("PinCode");
		pinCodeJLabel.setBounds(1250, 420, 80, 40);
		add(pinCodeJLabel);

		pinCodeJTextField = new JTextField();
		pinCodeJTextField.setBounds(1320, 420, 100, 40);
		add(pinCodeJTextField);

		JPanel feesPanel = new JPanel();
		feesPanel.setBounds(600, 470, 540, 50);
		add(feesPanel);

		JLabel totalFeesJLabel = new JLabel("Total Fees");
		feesPanel.add(totalFeesJLabel);

		totalFeesJTextField = new JTextField();
		feesPanel.add(totalFeesJTextField);
		totalFeesJTextField.setPreferredSize(new Dimension(100, 35));

		JLabel paidFeesJLabel = new JLabel("Paid Fees");
		feesPanel.add(paidFeesJLabel);

		paidFeesJTextField = new JTextField();
		feesPanel.add(paidFeesJTextField);
		paidFeesJTextField.setPreferredSize(new Dimension(100, 35));

		JLabel balanceFeesJLabel = new JLabel("Balance Fees");
		feesPanel.add(balanceFeesJLabel);

		balanceFeesJTextField = new JTextField();
		feesPanel.add(balanceFeesJTextField);
		balanceFeesJTextField.setPreferredSize(new Dimension(100, 35));

		JLabel adharCardNumberJLabel = new JLabel("Adhar card number");
		adharCardNumberJLabel.setBounds(600, 530, 540, 50);
		add(adharCardNumberJLabel);

		adharCardNumberJTextField = new JTextField();
		adharCardNumberJTextField.setBounds(750, 530, 250, 40);
		add(adharCardNumberJTextField);

		JLabel referByJLabel = new JLabel("ReferBy");
		referByJLabel.setBounds(600, 580, 540, 50);
		add(referByJLabel);

		referByJTextField = new JTextField();
		referByJTextField.setBounds(750, 580, 250, 40);
		add(referByJTextField);

		JLabel facultyJLabel = new JLabel("Faculty");
		facultyJLabel.setBounds(600, 620, 540, 50);
		add(facultyJLabel);

		Vector<String> facultyVector = new Vector<String>();
		facultyVector.add("Please select faculty");
		facultyVector.add("Suraj Sahu");
		facultyVector.add("Neha Makode");
		facultyVector.add("Fiyanshu Gedam");
		facultyVector.add("Fareen Mirza");
		facultyVector.add("Khusboo Nikhare");
		facultyVector.add("Kasish Gund");
		facultyVector.add("Shumayla Khan");

		facultyComboBox = new JComboBox<String>(facultyVector);
		facultyComboBox.setBounds(750, 630, 250, 40);
		add(facultyComboBox);

		JPanel buttonJPanel = new JPanel();
		buttonJPanel.setBounds(620, 700, 500, 80);
		add(buttonJPanel);

		submitButton = new JButton("Submit");
		buttonJPanel.add(submitButton);

		updateButton = new JButton("Update");
		buttonJPanel.add(updateButton);

		clearButton = new JButton("Clear");
		buttonJPanel.add(clearButton);

		submitButton.addActionListener(this);
		updateButton.addActionListener(this);
		uploadPhotoButton.addActionListener(this);

		contactNumberJTextField.addKeyListener(new KeyListener() {

			@Override
			public void keyTyped(KeyEvent e) {

			}

			@Override
			public void keyReleased(KeyEvent e) {
				String contactNumber = contactNumberJTextField.getText();
				for (int i = 0; i < contactNumber.length(); i++) {
					char c = contactNumber.charAt(i);
					boolean b = Character.isDigit(c);
					if (!b) {
						JOptionPane.showMessageDialog(contactNumberJTextField, "Please enter the contact number");
					}
				}

			}

			@Override
			public void keyPressed(KeyEvent e) {

			}
		});

		firstNameJTextField.addKeyListener(new KeyListener() {

			@Override
			public void keyTyped(KeyEvent e) {

			}

			@Override
			public void keyReleased(KeyEvent e) {
				String firstName = firstNameJTextField.getText();
				for (int i = 0; i < firstName.length(); i++) {
					char c = firstName.charAt(i);
					boolean b = Character.isDigit(c);
					if (b) {
						JOptionPane.showMessageDialog(firstNameJTextField, "Please enter the valid name");
					}
				}

			}

			@Override
			public void keyPressed(KeyEvent e) {

			}
		});

		lastNameJTextField.addKeyListener(new KeyListener() {

			@Override
			public void keyTyped(KeyEvent e) {
			}

			@Override
			public void keyReleased(KeyEvent e) {
				String lastName = lastNameJTextField.getText();
				for (int i = 0; i < lastName.length(); i++) {
					char c = lastName.charAt(i);
					boolean b = Character.isDigit(c);
					if (b) {
						JOptionPane.showMessageDialog(lastNameJTextField, "Please enter the valid last name");
					}
				}

			}

			@Override
			public void keyPressed(KeyEvent e) {

			}
		});

		middleNameJTextField.addKeyListener(new KeyListener() {

			@Override
			public void keyTyped(KeyEvent e) {

			}

			@Override
			public void keyReleased(KeyEvent e) {
				String middleName = middleNameJTextField.getText();
				for (int i = 0; i < middleName.length(); i++) {
					char c = middleName.charAt(i);
					boolean b = Character.isDigit(c);
					if (b) {
						JOptionPane.showMessageDialog(middleNameJTextField, "Please enter the valid middle name");
					}
				}

			}

			@Override
			public void keyPressed(KeyEvent e) {

			}
		});

		pinCodeJTextField.addKeyListener(new KeyListener() {

			@Override
			public void keyTyped(KeyEvent e) {

			}

			@Override
			public void keyReleased(KeyEvent e) {
				String pinCode = pinCodeJTextField.getText();
				for (int i = 0; i < pinCode.length(); i++) {
					char c = pinCode.charAt(i);
					boolean b = Character.isDigit(c);
					if (!b) {
						JOptionPane.showMessageDialog(pinCodeJTextField, "Please enter the valid pincode");
					}
				}

			}

			@Override
			public void keyPressed(KeyEvent e) {

			}
		});

		cityJTextField.addKeyListener(new KeyListener() {

			@Override
			public void keyTyped(KeyEvent e) {

			}

			@Override
			public void keyReleased(KeyEvent e) {
				String city = cityJTextField.getText();
				for (int i = 0; i < city.length(); i++) {
					char c = city.charAt(i);
					boolean b = Character.isDigit(c);
					if (b) {
						JOptionPane.showMessageDialog(cityJTextField, "Please enter the valid city name");
					}
				}

			}

			@Override
			public void keyPressed(KeyEvent e) {

			}
		});

		totalFeesJTextField.addKeyListener(new KeyListener() {

			@Override
			public void keyTyped(KeyEvent e) {

			}

			@Override
			public void keyReleased(KeyEvent e) {
				String totalFees = totalFeesJTextField.getText();
				for (int i = 0; i < totalFees.length(); i++) {
					char c = totalFees.charAt(i);
					boolean b = Character.isDigit(c);
					if (!b) {
						JOptionPane.showMessageDialog(totalFeesJTextField, "Please enter the valid total fees");
					}
				}

			}

			@Override
			public void keyPressed(KeyEvent e) {

			}
		});

		paidFeesJTextField.addKeyListener(new KeyListener() {

			@Override
			public void keyTyped(KeyEvent e) {

			}

			@Override
			public void keyReleased(KeyEvent e) {
				String paidFees = paidFeesJTextField.getText();
				for (int i = 0; i < paidFees.length(); i++) {
					char c = paidFees.charAt(i);
					boolean b = Character.isDigit(c);
					if (!b) {
						JOptionPane.showMessageDialog(paidFeesJTextField, "Please enter the valid paid fees");
					}
				}

			}

			@Override
			public void keyPressed(KeyEvent e) {

			}
		});

		balanceFeesJTextField.setEditable(false);
		paidFeesJTextField.addKeyListener(new KeyListener() {

			@Override
			public void keyTyped(KeyEvent e) {

			}

			@Override
			public void keyReleased(KeyEvent e) {

				String totalFees = totalFeesJTextField.getText();
				if (!totalFees.isEmpty()) {
					String paidFees = paidFeesJTextField.getText();
					int balanceFees = Integer.parseInt(totalFees) - Integer.parseInt(paidFees);
					balanceFeesJTextField.setText(String.valueOf(balanceFees));
				} else {
					balanceFeesJTextField.setText(totalFees);
				}
			}

			@Override
			public void keyPressed(KeyEvent e) {

			}
		});

		adharCardNumberJTextField.addKeyListener(new KeyListener() {

			@Override
			public void keyTyped(KeyEvent e) {

			}

			@Override
			public void keyReleased(KeyEvent e) {
				String adharCardNumber = adharCardNumberJTextField.getText();
				for (int i = 0; i < adharCardNumber.length(); i++) {
					char c = adharCardNumber.charAt(i);
					boolean b = Character.isDigit(c);
					if (!b) {
						JOptionPane.showMessageDialog(adharCardNumberJTextField,
								"Please enter the valid adhar card number");
					}
				}

			}

			@Override
			public void keyPressed(KeyEvent e) {

			}
		});

		referByJTextField.addKeyListener(new KeyListener() {

			@Override
			public void keyTyped(KeyEvent e) {

			}

			@Override
			public void keyReleased(KeyEvent e) {
				String referBy = referByJTextField.getText();
				for (int i = 0; i < referBy.length(); i++) {
					char c = referBy.charAt(i);
					boolean b = Character.isDigit(c);
					if (b) {
						JOptionPane.showMessageDialog(referByJTextField, "Please enter the valid refer by name");
					}
				}

			}

			@Override
			public void keyPressed(KeyEvent e) {

			}
		});

		if (admissionVector != null) {
			if (enquiry.equals("Update Admission")) {
				admissionId = admissionVector.get(0);
				String firstName = admissionVector.get(1);
				String middleName = admissionVector.get(2);
				String lastName = admissionVector.get(3);
				String contactNumber = admissionVector.get(4);
				String[] dateOfBirth = admissionVector.get(5).split("/");
				String courses[] = admissionVector.get(6).split("_");
				String gender = admissionVector.get(7);
				String address = admissionVector.get(8);
				String city = admissionVector.get(9);
				String pinCode = admissionVector.get(10);
				String totalFees = admissionVector.get(11);
				String paidFees = admissionVector.get(12);
				String balanceFees = admissionVector.get(13);
				String adharCardNumber = admissionVector.get(13);
				String referBy = admissionVector.get(14);
				String facultyName = admissionVector.get(15);

				firstNameJTextField.setText(firstName);
				middleNameJTextField.setText(middleName);
				lastNameJTextField.setText(lastName);
				contactNumberJTextField.setText(contactNumber);
				addressJTextField.setText(address);
				cityJTextField.setText(city);
				pinCodeJTextField.setText(pinCode);
				totalFeesJTextField.setText(totalFees);
				paidFeesJTextField.setText(paidFees);
				balanceFeesJTextField.setText(balanceFees);
				adharCardNumberJTextField.setText(adharCardNumber);
				referByJTextField.setText(referBy);
				facultyComboBox.setSelectedItem(facultyName);

				String day = dateOfBirth[0];
				String month = dateOfBirth[1];
				String dateOfBirthYear = dateOfBirth[2];

				dayComboBox.setSelectedItem(day + "        ");
				monthComboBox.setSelectedItem(month);
				yearComboBox.setSelectedItem(dateOfBirthYear + "       ");

				for (int i = 0; i < courses.length; i++) {
					String course = courses[i];
					if (course.equals(javaCheckBox.getText())) {
						javaCheckBox.setSelected(true);
					} else if (course.equals(androidCheckBox.getText())) {
						androidCheckBox.setSelected(true);
					} else if (course.equals(cppCheckBox.getText())) {
						cppCheckBox.setSelected(true);
					} else if (course.equals(cCheckBox.getText())) {
						cCheckBox.setSelected(true);
					} else if (course.equals(sqlCheckBox.getText())) {
						sqlCheckBox.setSelected(true);
					} else if (course.equals(htmlCheckBox.getText())) {
						htmlCheckBox.setSelected(true);
					}
				}

				if (gender.equals(maleJRadioButton.getText())) {
					maleJRadioButton.setSelected(true);
				} else {
					femaleJRadioButton.setSelected(true);
				}

				submitButton.setEnabled(false);
				updateButton.setEnabled(true);
			} else {
				admissionId = admissionVector.get(0);
				String firstName = admissionVector.get(1);
				String middleName = admissionVector.get(2);
				String lastName = admissionVector.get(3);
				String contactNumber = admissionVector.get(4);
				String[] dateOfBirth = admissionVector.get(5).split("/");
				String courses[] = admissionVector.get(6).split("_");
				String gender = admissionVector.get(7);
				String address = admissionVector.get(8);

				firstNameJTextField.setText(firstName);
				middleNameJTextField.setText(middleName);
				lastNameJTextField.setText(lastName);
				contactNumberJTextField.setText(contactNumber);
				addressJTextField.setText(address);
				String day = dateOfBirth[0];
				String month = dateOfBirth[1];
				String dateOfBirthYear = dateOfBirth[2];

				dayComboBox.setSelectedItem(day + "        ");
				monthComboBox.setSelectedItem(month);
				yearComboBox.setSelectedItem(dateOfBirthYear + "       ");

				for (int i = 0; i < courses.length; i++) {
					String course = courses[i];
					if (course.equals(javaCheckBox.getText())) {
						javaCheckBox.setSelected(true);
					} else if (course.equals(androidCheckBox.getText())) {
						androidCheckBox.setSelected(true);
					} else if (course.equals(cppCheckBox.getText())) {
						cppCheckBox.setSelected(true);
					} else if (course.equals(cCheckBox.getText())) {
						cCheckBox.setSelected(true);
					} else if (course.equals(sqlCheckBox.getText())) {
						sqlCheckBox.setSelected(true);
					} else if (course.equals(htmlCheckBox.getText())) {
						htmlCheckBox.setSelected(true);
					}
				}

				if (gender.equals(maleJRadioButton.getText())) {
					maleJRadioButton.setSelected(true);
				} else {
					femaleJRadioButton.setSelected(true);
				}
				updateButton.setEnabled(false);
				submitButton.setEnabled(true);
			}
		} else {
			updateButton.setEnabled(false);
			submitButton.setEnabled(true);
		}
		invalidate();
		validate();
		repaint();
	}

	public static void main(String[] args) {
		new NewAdmission(null, "");
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == submitButton) {
			if (firstNameJTextField.getText().isEmpty()) {
				JOptionPane.showMessageDialog(firstNameJTextField, "Please enter the first name");
			} else if (middleNameJTextField.getText().isEmpty()) {
				JOptionPane.showMessageDialog(middleNameJTextField, "Please enter the middle name");
			} else if (lastNameJTextField.getText().isEmpty()) {
				JOptionPane.showMessageDialog(lastNameJTextField, "Please enter the last name");
			} else if (contactNumberJTextField.getText().isEmpty()) {
				JOptionPane.showMessageDialog(contactNumberJTextField, "Please enter the contact number");
			} else if (addressJTextField.getText().isEmpty()) {
				JOptionPane.showMessageDialog(addressJTextField, "Please enter the address");
			} else if (checkGender()) {
				JOptionPane.showMessageDialog(maleJRadioButton, "Please enter the gender");
			} else if (checkInterestedCourse()) {
				JOptionPane.showMessageDialog(javaCheckBox, "Please select interested course");
			} else if (contactNumberJTextField.getText().length() < 10) {
				JOptionPane.showMessageDialog(contactNumberJTextField, "Please enter the valid contact number");
			} else if (cityJTextField.getText().isEmpty()) {
				JOptionPane.showMessageDialog(cityJTextField, "Please enter the city");
			} else if (pinCodeJTextField.getText().isEmpty()) {
				JOptionPane.showMessageDialog(pinCodeJTextField, "Please enter the pin code");
			} else if (totalFeesJTextField.getText().isEmpty()) {
				JOptionPane.showMessageDialog(totalFeesJTextField, "Please enter the total fees");
			} else if (paidFeesJTextField.getText().isEmpty()) {
				JOptionPane.showMessageDialog(paidFeesJTextField, "Please enter the paid fees");
			} else if (balanceFeesJTextField.getText().isEmpty()) {
				JOptionPane.showMessageDialog(balanceFeesJTextField, "Please enter the balance fees");
			} else if (adharCardNumberJTextField.getText().isEmpty()) {
				JOptionPane.showMessageDialog(adharCardNumberJTextField, "Please enter the adhar card number");
			} else if (facultyComboBox.getSelectedItem().toString().equals("Please select faculty")) {
				JOptionPane.showMessageDialog(facultyComboBox, "Please select faculty");
			} else {
				try {
					String day = dayComboBox.getSelectedItem().toString();
					String month = monthComboBox.getSelectedItem().toString();
					String year = yearComboBox.getSelectedItem().toString();

					ArrayList<String> arrayList = new ArrayList<String>();
					if (javaCheckBox.isSelected()) {
						arrayList.add(javaCheckBox.getText());
					} else {
						arrayList.remove(javaCheckBox.getText());
					}

					if (androidCheckBox.isSelected()) {
						arrayList.add(androidCheckBox.getText());
					} else {
						arrayList.remove(androidCheckBox.getText());
					}

					if (cCheckBox.isSelected()) {
						arrayList.add(cCheckBox.getText());
					} else {
						arrayList.remove(cCheckBox.getText());
					}

					if (cppCheckBox.isSelected()) {
						arrayList.add(cppCheckBox.getText());
					} else {
						arrayList.remove(cppCheckBox.getText());
					}

					if (sqlCheckBox.isSelected()) {
						arrayList.add(sqlCheckBox.getText());
					} else {
						arrayList.remove(sqlCheckBox.getText());
					}

					if (htmlCheckBox.isSelected()) {
						arrayList.add(htmlCheckBox.getText());
					} else {
						arrayList.remove(htmlCheckBox.getText());
					}

					String interestedCourse = "";
					for (int i = 0; i < arrayList.size(); i++) {
						interestedCourse = interestedCourse.concat(arrayList.get(i));
					}

					String gender = "";
					if (maleJRadioButton.isSelected()) {
						gender = maleJRadioButton.getText();
					} else {
						gender = femaleJRadioButton.getText();
					}
					String firstName = firstNameJTextField.getText().substring(0, 4);
					String mobileNumber = contactNumberJTextField.getText().substring(5, 10);
					String password = firstName + year + mobileNumber.trim();

					String dateOfBirth = day.trim() + "/" + month.trim() + "/" + year.trim();
					Class.forName("com.mysql.cj.jdbc.Driver");
					Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/javaproject",
							"root", "Shumayla@123");
					Statement statement = connection.createStatement();
					String query = "insert into newadmission(firstName,middleName,lastName,contactNumber,dateOfBirth"
							+ ",interestedCourse,gender,address,city,pinCode,totalFees,paidFees,balanceFees,adharCardNumber,referBy,facultyName, student_photo_path, password) values('"
							+ firstNameJTextField.getText() + "'," + "'" + middleNameJTextField.getText() + "'," + "'"
							+ lastNameJTextField.getText() + "'," + "'" + contactNumberJTextField.getText() + "'," + "'"
							+ dateOfBirth + "'," + "'" + interestedCourse + "'," + "'" + gender + "'," + "'"
							+ addressJTextField.getText() + "'," + "'" + cityJTextField.getText() + "','"
							+ pinCodeJTextField.getText() + "','" + totalFeesJTextField.getText() + "', '"
							+ paidFeesJTextField.getText() + "', '" + balanceFeesJTextField.getText() + "', '"
							+ adharCardNumberJTextField.getText() + "', '" + referByJTextField.getText() + "', '"
							+ facultyComboBox.getSelectedItem().toString() + "','" + studentPhotoPath.replace("//", "_")
							+ "', '" + password + "')";
					statement.executeUpdate(query);
					connection.close();
					JOptionPane.showMessageDialog(submitButton, "Record submitted succsfully");
				} catch (Exception exception) {

					exception.printStackTrace();
				}

			}

		} else if (e.getSource() == updateButton) {
			if (firstNameJTextField.getText().isEmpty()) {
				JOptionPane.showMessageDialog(firstNameJTextField, "Please enter the first name");
			} else if (middleNameJTextField.getText().isEmpty()) {
				JOptionPane.showMessageDialog(middleNameJTextField, "Please enter the middle name");
			} else if (lastNameJTextField.getText().isEmpty()) {
				JOptionPane.showMessageDialog(lastNameJTextField, "Please enter the last name");
			} else if (contactNumberJTextField.getText().isEmpty()) {
				JOptionPane.showMessageDialog(contactNumberJTextField, "Please enter the contact number");
			} else if (addressJTextField.getText().isEmpty()) {
				JOptionPane.showMessageDialog(addressJTextField, "Please enter the address");
			} else if (checkGender()) {
				JOptionPane.showMessageDialog(maleJRadioButton, "Please enter the gender");
			} else if (checkInterestedCourse()) {
				JOptionPane.showMessageDialog(javaCheckBox, "Please select interested course");
			} else if (contactNumberJTextField.getText().length() < 10) {
				JOptionPane.showMessageDialog(contactNumberJTextField, "Please enter the valid contact number");
			} else if (cityJTextField.getText().isEmpty()) {
				JOptionPane.showMessageDialog(cityJTextField, "Please enter the city");
			} else if (pinCodeJTextField.getText().isEmpty()) {
				JOptionPane.showMessageDialog(pinCodeJTextField, "Please enter the pin code");
			} else if (totalFeesJTextField.getText().isEmpty()) {
				JOptionPane.showMessageDialog(totalFeesJTextField, "Please enter the total fees");
			} else if (paidFeesJTextField.getText().isEmpty()) {
				JOptionPane.showMessageDialog(paidFeesJTextField, "Please enter the paid fees");
			} else if (balanceFeesJTextField.getText().isEmpty()) {
				JOptionPane.showMessageDialog(balanceFeesJTextField, "Please enter the balance fees");
			} else if (adharCardNumberJTextField.getText().isEmpty()) {
				JOptionPane.showMessageDialog(adharCardNumberJTextField, "Please enter the adhar card number");
			} else {
				try {
					String day = dayComboBox.getSelectedItem().toString();
					String month = monthComboBox.getSelectedItem().toString();
					String year = yearComboBox.getSelectedItem().toString();

					ArrayList<String> arrayList = new ArrayList<String>();
					if (javaCheckBox.isSelected()) {
						arrayList.add(javaCheckBox.getText());
					} else {
						arrayList.remove(javaCheckBox.getText());
					}

					if (androidCheckBox.isSelected()) {
						arrayList.add(androidCheckBox.getText());
					} else {
						arrayList.remove(androidCheckBox.getText());
					}

					if (cCheckBox.isSelected()) {
						arrayList.add(cCheckBox.getText());
					} else {
						arrayList.remove(cCheckBox.getText());
					}

					if (cppCheckBox.isSelected()) {
						arrayList.add(cppCheckBox.getText());
					} else {
						arrayList.remove(cppCheckBox.getText());
					}

					if (sqlCheckBox.isSelected()) {
						arrayList.add(sqlCheckBox.getText());
					} else {
						arrayList.remove(sqlCheckBox.getText());
					}

					if (htmlCheckBox.isSelected()) {
						arrayList.add(htmlCheckBox.getText());
					} else {
						arrayList.remove(htmlCheckBox.getText());
					}

					String interestedCourse = "";
					for (int i = 0; i < arrayList.size(); i++) {
						interestedCourse = interestedCourse.concat(arrayList.get(i));
					}

					String gender = "";
					if (maleJRadioButton.isSelected()) {
						gender = maleJRadioButton.getText();
					} else {
						gender = femaleJRadioButton.getText();
					}
					String dateOfBirth = day.trim() + "/" + month.trim() + "/" + year.trim();
					Class.forName("com.mysql.cj.jdbc.Driver");
					Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/javaproject",
							"root", "Shumayla@123");
					Statement statement = connection.createStatement();
					String query = "update  set firstName = '" + firstNameJTextField.getText()
							+ "', middleName = '" + middleNameJTextField.getText() + "', lastName = '"
							+ lastNameJTextField.getText() + "', contactNumber = '" + contactNumberJTextField.getText()
							+ "', " + "dateOfBirth = '" + dateOfBirth + "', interestedCourse = '" + interestedCourse
							+ "', gender = '" + gender + "', " + "address = '" + addressJTextField.getText()
							+ "', city = '" + cityJTextField.getText() + "', pincode = '" + pinCodeJTextField.getText()
							+ "'" + ", totalFees = '" + totalFeesJTextField.getText() + "', paidFees = '"
							+ paidFeesJTextField.getText() + "', balanceFees = '" + balanceFeesJTextField.getText()
							+ "'" + ", adharCardNumber = '" + adharCardNumberJTextField.getText() + "'"
							+ ", referBy = '" + referByJTextField.getText() + "', facultyName = '"
							+ facultyComboBox.getSelectedItem().toString() + "' where id = " + admissionId + "";
					statement.executeUpdate(query);
					connection.close();
					JOptionPane.showMessageDialog(submitButton, "Record updated succsfully");
				} catch (Exception exception) {

					exception.printStackTrace();
				}

			}
		} else if (e.getSource() == uploadPhotoButton) {
			JFileChooser fileChooser = new JFileChooser(FileSystemView.getFileSystemView().getHomeDirectory());
			int i = fileChooser.showSaveDialog(null);
			if (i == JFileChooser.APPROVE_OPTION) {
				studentPhotoPath = fileChooser.getSelectedFile().getAbsolutePath();
				ImageIcon imageIcon = new ImageIcon(studentPhotoPath);
				studentPhotoJLabel.setIcon(imageIcon);
				studentPhotoPath = studentPhotoPath.replaceAll("\\\\", " ");
			}
		}
	}

	boolean checkGender() {
		if (maleJRadioButton.isSelected()) {
			return false;
		} else if (femaleJRadioButton.isSelected()) {
			return false;
		} else {
			return true;
		}
	}

	boolean checkInterestedCourse() {
		if (javaCheckBox.isSelected()) {
			return false;
		} else if (androidCheckBox.isSelected()) {
			return false;
		} else if (cCheckBox.isSelected()) {
			return false;
		} else if (cppCheckBox.isSelected()) {
			return false;
		} else if (sqlCheckBox.isSelected()) {
			return false;
		} else if (htmlCheckBox.isSelected()) {
			return false;
		} else {
			return true;
		}
	}
}