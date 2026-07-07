package studentscreen;

import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;

import enquiry.AllEnquiry;
import enquiry.EnquiryFrame;
import newadmission.AllAdmission;
import newadmission.NewAdmission;
import studentExam.StudentExamFrame;
import studentExam.StudentLogin;

public class StudentScreen extends JFrame implements ActionListener {

	private JMenuItem enquiryMenuItem;
	private JMenuItem admissionMenuItem;
	private JMenuItem displayAllEnquiryMenuItem;
	private JMenuItem displayAllaAdmissionMenuItem;
	private JMenuItem studentExamMenuItem;

	StudentScreen() {
		setVisible(true);
		setExtendedState(JFrame.MAXIMIZED_BOTH);
		setLayout(null);
		setTitle("Student Dashboard");
		
		ImageIcon imageIcon = new ImageIcon("C:\\Users\\ASUS\\Pictures\\bg2.jpg");
		
		JLabel jLabel = new JLabel("");
		jLabel.setBounds(0, 0, 1800, 1800);
		jLabel.setIcon(imageIcon);
		add(jLabel);
		
		setIconImage(imageIcon.getImage());

		JMenuBar menuBar = new JMenuBar();

		JMenu menu = new JMenu("Student");
		JMenu menu1 = new JMenu("Display All Student");
		JMenu menu2 = new JMenu("Student Exam");
		menu.setIconTextGap(20);
		menu1.setIconTextGap(20);
		menu2.setIconTextGap(20);

		enquiryMenuItem = new JMenuItem("Enquiry");
		admissionMenuItem = new JMenuItem("Admission");
		menu.add(enquiryMenuItem);
		menu.add(admissionMenuItem);

		displayAllEnquiryMenuItem = new JMenuItem("Display All Enquiry");
		displayAllaAdmissionMenuItem = new JMenuItem("Display All Admission");
		menu1.add(displayAllEnquiryMenuItem);
		menu1.add(displayAllaAdmissionMenuItem);

		studentExamMenuItem = new JMenuItem("Student Exam");
		menu2.add(studentExamMenuItem);

		menuBar.add(menu);
		menuBar.add(menu1);
		menuBar.add(menu2);
		setJMenuBar(menuBar);

		enquiryMenuItem.addActionListener(this);
		admissionMenuItem.addActionListener(this);
		displayAllEnquiryMenuItem.addActionListener(this);
		displayAllaAdmissionMenuItem.addActionListener(this);
		studentExamMenuItem.addActionListener(this);

		invalidate();
		validate();
		repaint();
	}

	public static void main(String[] args) {
		new StudentScreen();
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == enquiryMenuItem) {
			new EnquiryFrame(null);
		} else if (e.getSource() == admissionMenuItem) {
			new NewAdmission(null,"");
		} else if (e.getSource() == displayAllEnquiryMenuItem) {
			new AllEnquiry();
		} else if (e.getSource() == displayAllaAdmissionMenuItem) {
			new AllAdmission();
		} else if (e.getSource() == studentExamMenuItem) {
			new StudentLogin();
		}

	}
}