package com.test;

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

/**
 * Servlet implementation class UpdateStudentServlet
 */
@WebServlet("/UpdateStudentServlet")
public class UpdateStudentServlet extends GenericServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see GenericServlet#GenericServlet()
     */
    public UpdateStudentServlet() {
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
		
		
		String url ="jdbc:mysql://localhost:3306/43r";
		String user = "root";
		String password ="Gowtham@80";
		String query ="update student_db set name=? where id=?";
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection connection = DriverManager.getConnection(url, user, password);
			
			PreparedStatement preparedStatement = connection.prepareStatement(query);
			
			//accen values
			preparedStatement.setString(1, name);
			preparedStatement.setInt(2, id);

			
			int row =preparedStatement.executeUpdate();
			System.out.println("1 row updated successfully");
			
			if(row>0) {
				written.println(" <h1 style=\"color: green;\"> student updated successfully</h1>");
			}else {
				
				written.println(" <h1 style=\"color: red;\"> student id not found successfully</h1>");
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
