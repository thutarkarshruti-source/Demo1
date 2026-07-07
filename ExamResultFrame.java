package studentExam;
import java.awt.Font;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class ExamResultFrame extends JFrame {

	public ExamResultFrame(int correctAnswer, int wrongAnswer, String studentName, String studentPhoto) {
		setVisible(true);
		setExtendedState(JFrame.MAXIMIZED_BOTH);
		setLayout(null);
		setTitle("Exam Result");

		
		JLabel studentNameJLabel = new JLabel(studentName);
		studentNameJLabel.setBounds(100, 50, 600, 40);
		add(studentNameJLabel);
		studentNameJLabel.setFont(new Font("Arial", Font.ITALIC, 40));
		
		
		JLabel correctAnswerJLabel = new JLabel("Total Correct Answer - ");
		correctAnswerJLabel.setBounds(100, 100, 300, 100);
		add(correctAnswerJLabel);
		correctAnswerJLabel.setFont(new Font("Arial", Font.PLAIN, 24));

		JLabel totalCorrectAnswerJLabel = new JLabel(String.valueOf(correctAnswer));
		totalCorrectAnswerJLabel.setBounds(400, 100, 300, 100);
		add(totalCorrectAnswerJLabel);
		totalCorrectAnswerJLabel.setFont(new Font("Arial", Font.PLAIN, 24));

		JLabel incorrectAnswerJLabel = new JLabel("Total Incorrect Answer - ");
		incorrectAnswerJLabel.setBounds(100, 200, 300, 100);
		add(incorrectAnswerJLabel);
		incorrectAnswerJLabel.setFont(new Font("Arial", Font.PLAIN, 24));

		JLabel totalInCorrectAnswerJLabel = new JLabel(String.valueOf(wrongAnswer));
		totalInCorrectAnswerJLabel.setBounds(400, 200, 300, 100);
		add(totalInCorrectAnswerJLabel);
		totalInCorrectAnswerJLabel.setFont(new Font("Arial", Font.PLAIN, 24));

		JLabel resultJLabel = new JLabel("");
		resultJLabel.setBounds(400, 300, 500, 100);
		add(resultJLabel);
		resultJLabel.setFont(new Font("Arial", Font.PLAIN, 24));

		if (correctAnswer > 3) {
			resultJLabel.setText("Congratulation you have passed the exam");
		} else {
			resultJLabel.setText("You have failed the exam");
		}
		
		JLabel studentPhotoJLabel = new JLabel("");
		studentPhotoJLabel.setBounds(900, 100, 300, 200);
		add(studentPhotoJLabel);
		ImageIcon imageIcon = new ImageIcon(studentPhoto.replace(" ", "\\\\"));
		studentPhotoJLabel.setIcon(imageIcon);
		
		
		invalidate();
		validate();
		repaint();
	}

	public static void main(String[] args) {
		new ExamResultFrame(0, 0, "","");
	}
}
