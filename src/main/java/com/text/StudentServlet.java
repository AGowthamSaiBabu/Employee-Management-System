package com.text;

import jakarta.servlet.GenericServlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebServlet;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 * Servlet implementation class StudentServlet
 */
@WebServlet("/StudentServlet")
public class StudentServlet extends GenericServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see GenericServlet#GenericServlet()
     */
    public StudentServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see Servlet#service(ServletRequest request, ServletResponse response)
	 */
	public void service(ServletRequest request, ServletResponse response) throws ServletException, IOException {
		
		response.setContentType("text/html");
		PrintWriter written = response.getWriter();
		
		int id =Integer.parseInt(request.getParameter("sid"));
		String name =request.getParameter("sname");
		String Mname =request.getParameter("mname");
		String Fname =request.getParameter("fname");
		int age =Integer.parseInt(request.getParameter("age"));
		String Email =request.getParameter("gemail");
		String Phone =request.getParameter("phonenumber");
		String Location =request.getParameter("location");
		
		
		String url ="jdbc:mysql://localhost:3306/43r";
		String user = "root";
		String password ="Gowtham@80";
		String query ="insert into student_db values (?,?,?,?,?,?,?,?)";
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection connection = DriverManager.getConnection(url, user, password);
			
			PreparedStatement preparedStatement = connection.prepareStatement(query);
			
			//accen values
			preparedStatement.setInt(1, id);
			preparedStatement.setString(2, name);
			preparedStatement.setString(3, Mname);
			preparedStatement.setString(4, Fname);
			preparedStatement.setInt(5, age );
			preparedStatement.setString(6,Phone );
			preparedStatement.setString(7, Email);
			preparedStatement.setString(8, Location);
			
			int row =preparedStatement.executeUpdate();
			System.out.println("1 row inserted successfully");
			
			if(row>0) {
				written.println(" <h1 style=\"color: green;\"> student registered successfully</h1>");
			}else {
				
				written.println(" <h1 style=\"color: red;\"> student not registered successfully</h1>");
			}
			
			
			
			written.println("<center><a href=\"index.html \">Go To</a></center>");
			preparedStatement.close();
			connection.close();
			
			
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} 
		
		
		
		
		
		
	}

}
