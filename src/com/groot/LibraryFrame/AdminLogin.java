package com.groot.LibraryFrame;

import java.awt.Button;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.plaf.basic.BasicOptionPaneUI.ButtonActionListener;

public class AdminLogin extends JFrame {
	AdminLogin() {
		setTitle("Admin Login");
		
		JButton AdLib=new JButton("Add Librarian");
		AdLib.setBounds(100,50,150,30);
		add(AdLib);
		
		JButton DltLib=new JButton("Delete Librarian");
		DltLib.setBounds(100,100,150,30);
		add(DltLib);
		
		JButton ViewLib=new JButton("View Librarian");
		ViewLib.setBounds(100,150,150,30);
		add(ViewLib);
		
		JButton backButton = new JButton("Logout");
		backButton.setBounds(100, 200, 150, 30);
		add(backButton);
		ActionListener al = new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				dispose();
				new LibraryManagement();
			}
		};
		ActionListener al2 = new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				dispose();
				new AddLibrarian();
			}
		};
		ActionListener al3=new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				dispose();
				new DeleteLibrarian();
			}
		};
		backButton.addActionListener(al);
		AdLib.addActionListener(al2);
		DltLib.addActionListener(al3);
		setLayout(null);
		setVisible(true);
		setSize(500, 500);
	}
}
