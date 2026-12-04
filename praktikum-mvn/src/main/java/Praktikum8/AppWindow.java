package Praktikum8;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import java.awt.Color;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class AppWindow extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JPasswordField passwordField;
	private JTextField UsernameField;
	private String username = "VanJake";
	private String password =  "jakemylop";

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					AppWindow frame = new AppWindow();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public AppWindow() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel LabelUsername = new JLabel("Username");
		LabelUsername.setForeground(new Color(0, 0, 128));
		LabelUsername.setBounds(20, 10, 63, 13);
		contentPane.add(LabelUsername);
		
		JLabel lblNewLabel_1 = new JLabel("Password");
		lblNewLabel_1.setBounds(21, 33, 44, 12);
		contentPane.add(lblNewLabel_1);
		
		passwordField = new JPasswordField();
		passwordField.setBounds(95, 30, 95, 18);
		contentPane.add(passwordField);
		
		UsernameField = new JTextField();
		UsernameField.setBounds(94, 7, 96, 18);
		contentPane.add(UsernameField);
		UsernameField.setColumns(10);
		
		JButton btnNewButton = new JButton("Login");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				handleLogin();
			}
		});
		btnNewButton.setBounds(95, 58, 84, 20);
		contentPane.add(btnNewButton);

	}
	
	private void handleLogin() {
		String inputusername = UsernameField.getText();
		String inputpassword = new String(passwordField.getPassword());
		JOptionPane jop = new JOptionPane();
		if (username == inputusername &&  inputpassword == inputpassword) {
			jop.showMessageDialog(this, "Login Berhasil");
			
		return;
	}
		
		jop.showMessageDialog(this, "Identitas Salah Blog");
	}
	
}
