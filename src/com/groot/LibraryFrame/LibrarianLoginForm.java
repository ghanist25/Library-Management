package com.groot.LibraryFrame;

import java.awt.Color;
import java.awt.HeadlessException;
import java.awt.TextField;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.PasswordAuthentication;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.security.auth.callback.PasswordCallback;
import javax.swing.Icon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Base64;
import com.groot.passwordUtil.*;

public class LibrarianLoginForm extends JFrame{
	LibrarianLoginForm(){
		setTitle("Librarian Login Form");
		
		JLabel email=new JLabel("Enter Email:");
		email.setBounds(100,40,100,30);
		add(email);
		
		JTextField emailTextField=new JTextField();
		emailTextField.setBounds(220, 40, 150, 30);
		add(emailTextField);
		
		JLabel pass=new JLabel("Enter Password:");
		pass.setBounds(100, 80, 100, 30);
		add(pass);
		
		JPasswordField passwordField=new JPasswordField();
		passwordField.setBounds(220, 80, 150, 30);
		add(passwordField);
		
		JButton	login=new JButton("Login");
		login.setBounds(230, 120, 100, 40);
		add(login);
		
		login.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				String username = emailTextField.getText();
				String password = null;
				
				try {
					Class.forName("com.mysql.cj.jdbc.Driver");
				} catch (ClassNotFoundException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
				System.out.println("Class Loaded");
				Connection con=null;
				PreparedStatement ps = null;
				
				try {
					ps = con.prepareStatement("SELECT * FROM Librarians WHERE email = ? AND password=? ");
					ps.setString(1, username);
					ps.setString(2, password);
					
				} catch (SQLException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
				try {
					ResultSet rs= ps.executeQuery();
				} catch (SQLException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
//				if(rs.next()) {
					
//				}
				dispose();
				new LibrarianLogin();
			}
		});
		
		setLayout(null);
		setVisible(true);
		setSize(500,500);
	}
//	public static void main(String[] args) {
//		new LibrarianLoginForm();
//	}
}
