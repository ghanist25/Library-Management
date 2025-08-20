package com.groot.LibraryFrame;

import java.awt.Color;
import java.awt.TextField;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.Icon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class AdminLoginForm extends JFrame{
	AdminLoginForm(){
		setTitle("Admin Login Form");
		
		JLabel name=new JLabel("Enter Name:");
		name.setBounds(100,40,100,30);
		add(name);
		
		JTextField tf=new JTextField();
		tf.setBounds(220, 40, 150, 30);
		add(tf);
		
		JLabel pass=new JLabel("Enter Password:");
		pass.setBounds(100, 80, 100, 30);
		add(pass);
		
		JPasswordField tf2=new JPasswordField();
		tf2.setBounds(220, 80, 150, 30);
		add(tf2);
		
		JButton	login=new JButton("Login");
		login.setBounds(230, 120, 100, 40);
		add(login);
		
		login.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				String username= tf.getText();
				String password= new String(tf2.getText());
				
				//Simple validation (replace with your own logic)
				if(username.equals("Ghanist") && password.equals("12345678")) {
					JOptionPane.showMessageDialog(null, "Login Successful");
					dispose();
					new AdminLogin();
				}else {
					JOptionPane.showMessageDialog(null, "Invalid Credentials");
				}
			}
		});
		
		setLayout(null);
		setVisible(true);
		setSize(500,500);
	}
}
