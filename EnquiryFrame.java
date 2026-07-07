package enquiry;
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
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;

public class EnquiryFrame extends JFrame implements ActionListener {

	private JButton submitButton;
	private JTextField firstNameJTextField;
	private JTextField middleNameJTextField;
	private JTextField lastNameJTextField;
	private JTextField contactNumberJTextField;
	private JTextField addressJTextField;
	private JTextField remarkJTextField;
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
	Object enquiryId = "";
	public EnquiryFrame(Vector<String> enquiryVector) {
		setVisible(true);
		setExtendedState(JFrame.MAXIMIZED_BOTH);
		setLayout(null);
		setTitle("Enquiry");
		ImageIcon imageIcon = new ImageIcon("C:\\Users\\ASUS\\Pictures\\bg2.jpg");
		setIconImage(imageIcon.getImage());
		
		JLabel studentEnquiryLabel = new JLabel("Student Enquiry");
		studentEnquiryLabel.setBounds(650, 10, 500, 100);
		studentEnquiryLabel.setFont(new Font("Arial", Font.BOLD, 50));
		add(studentEnquiryLabel);
		
		
		JLabel firstNameJLabel = new JLabel("First Name");
		firstNameJLabel.setBounds(600, 110, 120, 40);
		add(firstNameJLabel);

		firstNameJTextField = new JTextField();
		firstNameJTextField.setBounds(750, 110, 250, 40);
		add(firstNameJTextField);

		JLabel middleNameJLabel = new JLabel("Middle Name");
		middleNameJLabel.setBounds(600, 160, 120, 40);
		add(middleNameJLabel);

		middleNameJTextField = new JTextField();
		middleNameJTextField.setBounds(750, 160, 250, 40);
		add(middleNameJTextField);

		JLabel lastNameJLabel = new JLabel("Last Name");
		lastNameJLabel.setBounds(600, 210, 120, 40);
		add(lastNameJLabel);

		lastNameJTextField = new JTextField();
		lastNameJTextField.setBounds(750, 210, 250, 40);
		add(lastNameJTextField);

		JLabel contactNumberJLabel = new JLabel("Contact Number");
		contactNumberJLabel.setBounds(600, 260, 120, 40);
		add(contactNumberJLabel);

		contactNumberJTextField = new JTextField();
		contactNumberJTextField.setBounds(750, 260, 250, 40);
		add(contactNumberJTextField);

		JLabel dateOfBirthJLabel = new JLabel("Date of Birth");
		dateOfBirthJLabel.setBounds(600, 320, 120, 40);
		add(dateOfBirthJLabel);

		JPanel dateOfBirthJPanel = new JPanel();
		dateOfBirthJPanel.setBounds(750, 320, 250, 40);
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
		interestedCourseJLabel.setBounds(600, 370, 120, 40);
		add(interestedCourseJLabel);

		JPanel interestedCourseJPanel = new JPanel();
		interestedCourseJPanel.setBounds(665, 370, 500, 40);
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
		genderJLabel.setBounds(600, 420, 120, 40);
		add(genderJLabel);

		JPanel genderJPanel = new JPanel();
		genderJPanel.setBounds(680, 420, 250, 40);
		add(genderJPanel);

		maleJRadioButton = new JRadioButton("Male");
		genderJPanel.add(maleJRadioButton);
		femaleJRadioButton = new JRadioButton("Female");
		genderJPanel.add(femaleJRadioButton);

		ButtonGroup buttonGroup = new ButtonGroup();
		buttonGroup.add(maleJRadioButton);
		buttonGroup.add(femaleJRadioButton);

		JLabel addressJLabel = new JLabel("Address");
		addressJLabel.setBounds(600, 470, 120, 40);
		add(addressJLabel);

		addressJTextField = new JTextField();
		addressJTextField.setBounds(750, 470, 250, 40);
		add(addressJTextField);

		JLabel remarkJLabel = new JLabel("Remark");
		remarkJLabel.setBounds(600, 520, 120, 40);
		add(remarkJLabel);

		remarkJTextField = new JTextField();
		remarkJTextField.setBounds(750, 520, 250, 40);
		add(remarkJTextField);

		JPanel buttonJPanel = new JPanel();
		buttonJPanel.setBounds(620, 580, 500, 80);
		add(buttonJPanel);

		submitButton = new JButton("Submit");
		buttonJPanel.add(submitButton);

		updateButton = new JButton("Update");
		buttonJPanel.add(updateButton);

		clearButton = new JButton("Clear");
		buttonJPanel.add(clearButton);

		submitButton.addActionListener(this);
		updateButton.addActionListener(this);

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

		if (enquiryVector != null) {
		    enquiryId = enquiryVector.get(0);
			String firstName = enquiryVector.get(1);
			String middleName = enquiryVector.get(2);
			String lastName = enquiryVector.get(3);
			String contactNumber = enquiryVector.get(4);
			String[] dateOfBirth = enquiryVector.get(5).split("/");
			String courses[] = enquiryVector.get(6).split("_");
			String gender = enquiryVector.get(7);
			String address = enquiryVector.get(8);
			String remark = enquiryVector.get(9);

			firstNameJTextField.setText(firstName);
			middleNameJTextField.setText(middleName);
			lastNameJTextField.setText(lastName);
			contactNumberJTextField.setText(contactNumber);
			addressJTextField.setText(address);
			remarkJTextField.setText(remark);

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
			updateButton.setEnabled(false);
			submitButton.setEnabled(true);
		}
		

		invalidate();
		validate();
		repaint();
	}

	public static void main(String[] args) {
		new EnquiryFrame(null);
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
			} else if (remarkJTextField.getText().isEmpty()) {
				JOptionPane.showMessageDialog(remarkJTextField, "Please enter the remark");
			} else if (checkGender()) {
				JOptionPane.showMessageDialog(remarkJTextField, "Please enter the gender");
			} else if (checkInterestedCourse()) {
				JOptionPane.showMessageDialog(javaCheckBox, "Please select interested course");
			} else if (contactNumberJTextField.getText().length() <10) {
				JOptionPane.showMessageDialog(contactNumberJTextField, "Please enter the valid contact number");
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
						interestedCourse = interestedCourse.concat(arrayList.get(i) + "_");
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
					String query = "insert into enquiry(firstName,middleName,lastName,contactNumber,dateOfBirth"
							+ ",interestedCourse,gender,address,remark) values('" + firstNameJTextField.getText() + "',"
							+ "'" + middleNameJTextField.getText() + "'," + "'" + lastNameJTextField.getText() + "',"
							+ "'" + contactNumberJTextField.getText() + "'," + "'" + dateOfBirth + "'," + "'"
							+ interestedCourse + "'," + "'" + gender + "'," + "'" + addressJTextField.getText() + "',"
							+ "'" + remarkJTextField.getText() + "')";
					statement.executeUpdate(query);
					connection.close();
					JOptionPane.showMessageDialog(submitButton, "Record submitted succsfully");
				} catch (Exception exception) {

					exception.printStackTrace();
				}

			}

		}
		else if (e.getSource() == updateButton) {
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
			} else if (remarkJTextField.getText().isEmpty()) {
				JOptionPane.showMessageDialog(remarkJTextField, "Please enter the remark");
			} else if (checkGender()) {
				JOptionPane.showMessageDialog(remarkJTextField, "Please enter the gender");
			} else if (checkInterestedCourse()) {
				JOptionPane.showMessageDialog(javaCheckBox, "Please select interested course");
			} else if (contactNumberJTextField.getText().length() < 10) {
				JOptionPane.showMessageDialog(contactNumberJTextField, "Please enter the valid contact number");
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
						interestedCourse = interestedCourse.concat(arrayList.get(i) + "_");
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
					String query = "update enquiry set firstName = '"+firstNameJTextField.getText()+"', middleName = '"+middleNameJTextField.getText()+"', lastName = '"+lastNameJTextField.getText()+"', contactNumber = '"+contactNumberJTextField.getText()+"', "
							+ "dateOfBirth = '"+dateOfBirth+"', interestedCourse = '"+interestedCourse+"', gender = '"+gender+"', "
							+ "address = '"+addressJTextField.getText()+"', remark = '"+remarkJTextField.getText()+"' where id = "+enquiryId+"";
					statement.executeUpdate(query);
					connection.close();
					JOptionPane.showMessageDialog(submitButton, "Record updated succsfully");
				} catch (Exception exception) {

					exception.printStackTrace();
				}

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