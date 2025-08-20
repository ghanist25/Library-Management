package com.groot.LibraryFrame;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Vector;

import javax.swing.JFrame;

import com.mysql.cj.jdbc.result.ResultSetMetaData;
import com.mysql.cj.protocol.Resultset;
import com.mysql.cj.xdevapi.Statement;

public class ViewLibrarian extends JFrame{
	ViewLibrarian() throws ClassNotFoundException{
		setTitle("View Librarians");
		
		
			Class.forName("com.mysql.cj.jdbc.Driver");
		
		System.out.println("Class Loaded");
		
		Connection con=null;
		try {
			con = DriverManager.getConnection("jdbc:mysql://localhost:3366/lbm", "root", "root");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("Connection Done");
		
		PreparedStatement ps = null;
		try {
			ps = con.prepareStatement("SELECT * FROM Librarians");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		int j=0;
		 try {
			j =ps.executeUpdate();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("Query executed" +j);
		
		ResultSetMetaData metadata = ResultSetMetaData.
		
		Vector<String> columnNames = new Vector<>();
		for(int i = 1; i <= columnCount;  )
	}
}
