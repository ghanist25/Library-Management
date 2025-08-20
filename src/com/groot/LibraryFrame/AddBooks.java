package com.groot.LibraryFrame;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class AddBooks extends JFrame {
	AddBooks(){
		setTitle("Add Books");
		
		JLabel call=new JLabel("Call No:");
		call.setForeground(Color.BLACK);
		call.setBounds(100,40,100,30);
		add(call);
		
		JTextField tf=new JTextField();
		tf.setBounds(220, 40, 150, 30);
		add(tf);
		
		JLabel name=new JLabel("Name:");
		name.setForeground(Color.BLACK);
		name.setBounds(100,80,100,30);
		add(name);
		
		JTextField tf2=new JTextField();
		tf2.setBounds(220, 80, 150, 30);
		add(tf2);
		
		JLabel auth=new JLabel("Author:");
		auth.setForeground(Color.BLACK);
		auth.setBounds(100,120,100,30);
		add(auth);
		
		JTextField tf3=new JTextField();
		tf3.setBounds(220, 120, 150, 30);
		add(tf3);
		
		JLabel pub=new JLabel("Publisher:");
		pub.setForeground(Color.BLACK);
		pub.setBounds(100,160,100,30);
		add(pub);
		
		JTextField tf4=new JTextField();
		tf4.setBounds(220, 160, 150, 30);
		add(tf4);
		
		JLabel quan=new JLabel("Quantity:");
		quan.setForeground(Color.BLACK);
		quan.setBounds(100,200,100,30);
		add(quan);
		
		JTextField tf5=new JTextField();
		tf5.setBounds(220, 200, 150, 30);
		add(tf5);
		
		JButton addBook=new JButton("Add Books");
		addBook.setBounds(150,250,120,30);
		add(addBook);
		
		
		
		JButton back=new JButton("Back");
		back.setBounds(150,300,120,30);
		add(back);
		
		addBook.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				String Call_No=tf.getText();
				String Name=tf2.getText();
				String Author=tf3.getText();
				String Publisher=tf4.getText();
				String Quantity=tf5.getText();
				
				try {
					Class.forName("com.mysql.cj.jdbc.Driver");
				} catch (ClassNotFoundException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
				
				System.out.println("Class Loaded");
				Connection con=null;
				try {
					con=DriverManager.getConnection("jdbc:mysql://localhost:3366/lbm", "root", "root");
				} catch (SQLException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
				System.out.println("Connection Done");
				PreparedStatement ps=null;
				try {
					ps =con.prepareStatement("insert into addbooks(Call_No,Name,Author,Publisher,Quantity) values(?,?,?,?,?)");
					
					ps.setString(1, Call_No);             
		            ps.setString(2, Name);          
		            ps.setString(3, Author);           
		            ps.setString(4, Publisher);        
		            ps.setString(5,Quantity );       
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
		});;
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
				JOptionPane.showMessageDialog(AddBooks.this, "Books added Successfully");
				
			}
		};
		addBook.addActionListener(al2);
		back.addActionListener(al);
		setLayout(null);
		setVisible(true);
		setSize(500,500);
	}
//	public static void main(String[] args) {
//		new AddBooks();
//	}
}
