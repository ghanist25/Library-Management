package com.groot.LibraryFrame;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class IssueBooks extends JFrame{
	IssueBooks(){
		setTitle("Issue Books");
		
		JLabel bcall=new JLabel("Book Call No:");
		bcall.setForeground(Color.BLACK);
		bcall.setBounds(100,40,100,30);
		add(bcall);
		
		JTextField tf=new JTextField();
		tf.setBounds(220, 40, 150, 30);
		add(tf);
		
		JLabel name=new JLabel("Student ID:");
		name.setForeground(Color.BLACK);
		name.setBounds(100,80,100,30);
		add(name);
		
		JTextField tf2=new JTextField();
		tf2.setBounds(220, 80, 150, 30);
		add(tf2);
		
		JLabel stname=new JLabel("Student Name:");
		stname.setForeground(Color.BLACK);
		stname.setBounds(100,120,100,30);
		add(stname);
		
		JTextField tf3=new JTextField();
		tf3.setBounds(220, 120, 150, 30);
		add(tf3);
		
		JLabel stcon=new JLabel("Student Contact no:");
		stcon.setForeground(Color.BLACK);
		stcon.setBounds(100,160,100,30);
		add(stcon);
		
		JTextField tf4=new JTextField();
		tf4.setBounds(220, 160, 150, 30);
		add(tf4);
		
		JButton issueBook=new JButton("Issue Books");
		issueBook.setBounds(150,250,120,30);
		add(issueBook);
		
		
		JButton back=new JButton("Back");
		back.setBounds(150,300,120,30);
		add(back);
		
		ActionListener al=new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				dispose();
				new LibrarianLogin();
			}
		};
		ActionListener al2=new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				JOptionPane.showMessageDialog(IssueBooks.this, "Books issued Successfully");
				
			}
		};
		issueBook.addActionListener(al2);
		back.addActionListener(al);
		setLayout(null);
		setVisible(true);
		setSize(500,500);
	}
}
