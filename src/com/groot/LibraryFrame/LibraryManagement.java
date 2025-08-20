package com.groot.LibraryFrame;

import java.awt.Button;
import java.awt.Desktop.Action;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;

public class LibraryManagement extends JFrame{
	LibraryManagement(){
		setTitle("Login Option");
		
		JButton adminLoginButton=new JButton("Admin Login");
		adminLoginButton.setBounds(100, 100, 150, 30);
		add(adminLoginButton);
		
		JButton LibLoginButton=new JButton("Librarian Login");
		LibLoginButton.setBounds(100, 150, 150, 30);
		add(LibLoginButton);
		
		ActionListener al=new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				dispose();
				new AdminLoginForm();
			}
		};
		
		ActionListener al2=new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				dispose();
				new LibrarianLoginForm();
			}
		};
		adminLoginButton.addActionListener(al);
		LibLoginButton.addActionListener(al2);
		setLayout(null);
		setVisible(true);
		setSize(500, 500);
	}
}
