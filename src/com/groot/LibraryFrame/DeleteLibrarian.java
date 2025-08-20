package com.groot.LibraryFrame;

import java.awt.Color;
import java.awt.Label;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

public class DeleteLibrarian extends JFrame{
	DeleteLibrarian(){
		setTitle("Delete Librarian");
		
		JLabel enterId=new JLabel("Enter Id");
		enterId.setForeground(Color.BLACK);
		enterId.setBounds(100, 60, 100, 30);
		add(enterId);
		
		JTextField id=new JTextField();
		id.setBounds(220, 60, 150, 30);
		add(id);
		
		JButton dlt=new JButton("Delete");
		dlt.setBounds(280, 120, 120, 40);
		add(dlt);
		
		JButton back=new JButton("Back");
		back.setBounds(280, 170, 120, 40);
		add(back);
		
		ActionListener al=new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				dispose();
				new AdminLogin();
			}
		};
		back.addActionListener(al);
		setLayout(null);
		setVisible(true);
		setSize(500,500);
	}
}
