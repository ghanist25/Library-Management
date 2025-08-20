package com.groot.LibraryFrame;

import java.awt.Button;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;

public class LibrarianLogin extends JFrame{
	LibrarianLogin() {
		setTitle("Librarian Login");
		
		JButton addBooks=new JButton("Add Books");
		addBooks.setBounds(100,50,150,30);
		add(addBooks);
		
		JButton viewBooks=new JButton("View Books");
		viewBooks.setBounds(100,100,150,30);
		add(viewBooks);
		
		JButton IssueBooks=new JButton("Issue Books");
		IssueBooks.setBounds(100,150,150,30);
		add(IssueBooks);
		
		JButton VIBooks=new JButton("View Issue Books");
		VIBooks.setBounds(100,200,150,30);
		add(VIBooks);
		
		JButton ReturnBooks=new JButton("Return Books");
		ReturnBooks.setBounds(100,250,150,30);
		add(ReturnBooks);
		
		JButton backButton = new JButton("Logout");
		backButton.setBounds(100, 300, 150, 30);
		add(backButton);
		ActionListener al = new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				dispose();
				new LibraryManagement();
			}
		};
		ActionListener al2=new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				dispose();
				new AddBooks();
			}
		};
		ActionListener al3=new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				dispose();
				new IssueBooks();
			}
		};
		ActionListener al4=new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				dispose();
				new ReturnBooks();
			}
		};
		backButton.addActionListener(al);
		addBooks.addActionListener(al2);
		IssueBooks.addActionListener(al3);
		ReturnBooks.addActionListener(al4);
		setLayout(null);
		setVisible(true);
		setSize(500, 500);
	}
}


