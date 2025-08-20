package com.groot.LibraryFrame;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class ReturnBooks extends JFrame{
	ReturnBooks(){
setTitle("Return Books");
		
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
		
		
		JButton returnBook=new JButton("Return Books");
		returnBook.setBounds(150,250,120,30);
		add(returnBook);
		
		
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
				JOptionPane.showMessageDialog(ReturnBooks.this, "Books returned Successfully");
				
			}
		};
		returnBook.addActionListener(al2);
		back.addActionListener(al);
		setLayout(null);
		setVisible(true);
		setSize(500,500);
	}
}
