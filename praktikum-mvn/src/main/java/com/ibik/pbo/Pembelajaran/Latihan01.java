package com.ibik.pbo.Pembelajaran;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JButton;
import javax.swing.SwingConstants;

public class Latihan01 extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Latihan01 frame = new Latihan01();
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
	public Latihan01() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		
		JButton btnNewButton = new JButton("こんにちは");
		contentPane.add(btnNewButton);
		
		JButton btnIbik = new JButton("IBIK");
		contentPane.add(btnIbik);
		
		JButton btnNewButton_1_1 = new JButton("ทุกคน");
		btnNewButton_1_1.setHorizontalAlignment(SwingConstants.LEFT);
		contentPane.add(btnNewButton_1_1);
		
		btnNewButton.addActionListener(e -> {
			JOptionPane.showMessageDialog(null, "Halo! dalam bahasa Jepang");
		});
		
		bt

	}

}
