package com.groot.LibraryFrame;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPasswordField;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class AddLibrarian extends JFrame {
	AddLibrarian(){
		setTitle("Add Librarian");
		
	JLabel nameLabel=new JLabel("Name");
	nameLabel.setForeground(Color.BLACK);
//	nameLabel.setBackground();
	nameLabel.setBounds(100,40,100,30);
	add(nameLabel);
	/*
	 * Label code of name
	 */
	/*
	 * Name TextField Code
	 */
	JTextField nameTextField=new JTextField();
	nameTextField.setBounds(220,40,150,30);
	add(nameTextField);
	
	JLabel emailLabel=new JLabel("Email");
	emailLabel.setBounds(100,80,100,30);
	emailLabel.setForeground(Color.black);
//	emailLabel.setBackground(new Color (17,95,100));
	add(emailLabel);
	
	JTextField te=new JTextField();
	te.setBounds(220,80,150,30);
	add(te);
	
	JLabel pl=new JLabel("Phone no.");
	pl.setBounds(100,170,100,30);
	pl.setForeground(Color.black);
//	pl.setBackground(new Color (17,95,100));
	add(pl);

	JTextField tf3=new JTextField();
	tf3.setBounds(220, 170, 150, 30);
	add(tf3);
	
	JLabel ad=new JLabel("Address");
	ad.setBounds(100, 220, 100, 30);
	ad.setForeground(Color.black);
//	ad.setBackground(new Color (17,95,100));
	add(ad);
	
	JTextArea tf4=new JTextArea();
	tf4.setBounds(220, 220, 150, 50);
	add(tf4);
	
	JLabel password=new JLabel("Password");
	password.setBounds(100, 290, 100, 30);
	password.setForeground(Color.black);
//	password.setBackground(new Color (17,95,100));
	add(password);
	
	JPasswordField pass=new JPasswordField();
	pass.setBounds(220, 290, 150, 30);
	add(pass);
	//addLibrarian
	JButton addLibrarian=new JButton("Add Librarian");
	addLibrarian.setBounds(150, 350, 200, 50);
	add(addLibrarian);
	
	addLibrarian.addActionListener(new ActionListener() {
		
		@Override
		public void actionPerformed(ActionEvent e) {
			// TODO Auto-generated method stub
			String name=nameTextField.getText();
			String Email=te.getText();
			String Phone=tf3.getText();
			String Address=tf4.getText();
			@SuppressWarnings("deprecation")
			String Password=pass.getText();
			
			try {
				Class.forName("com.mysql.cj.jdbc.Driver");
			} catch (ClassNotFoundException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
			System.out.println("Class Loaded");
			Connection con = null;
			try {
				con = DriverManager.getConnection("jdbc:mysql://localhost:3366/lbm", "root", "root");
			} catch (SQLException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
			System.out.println("Connection Done");
			PreparedStatement ps = null;
			try {
				ps = con.prepareStatement("INSERT INTO Librarians (name, email, phone_number, address, password) VALUES (?, ?, ?, ?, ?)");
				  ps.setString(1, name);              // Name
		            ps.setString(2, Email);           // Email
		            ps.setString(3, Phone);            // Phone number
		            ps.setString(4, Address);        // Address
		            ps.setString(5,Password );        // Password (ideally hashed)

			} catch (SQLException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
			int i=0;
			try {
				i = ps.executeUpdate();
			} catch (SQLException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
			System.out.println("Query Executed "+i);
		}
	});
	
	JButton bb=new JButton("Back");
	bb.setBounds(150, 450, 200, 50);
	add(bb);
	
	ActionListener al = new ActionListener() {

		@Override
		public void actionPerformed(ActionEvent e) {
			// TODO Auto-generated method stub
			dispose();
			new AdminLogin();
		}
	};
	bb.addActionListener(al);
	setLayout(null);
	setVisible(true);
	setSize(500,1000);
}
//	public static void main(String[] args) {
//		new AddLibrarian();
//	}
}

