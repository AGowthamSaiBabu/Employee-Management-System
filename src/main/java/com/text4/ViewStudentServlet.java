package com.text4;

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
import java.sql.ResultSet;

/**
 * Servlet implementation class ViewStudentServlet
 */
@WebServlet("/ViewStudentServlet")
public class ViewStudentServlet extends GenericServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see GenericServlet#GenericServlet()
     */
    public ViewStudentServlet() {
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

		
		
		String url ="jdbc:mysql://localhost:3306/43r";
		String user = "root";
		String password ="Gowtham@80";
		String query ="select *  from student_db  where id=?";
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection connection = DriverManager.getConnection(url, user, password);
			
			PreparedStatement preparedStatement = connection.prepareStatement(query);
			
			//accen values

			preparedStatement.setInt(1 , id);

			
			ResultSet resultSet =preparedStatement.executeQuery();
			
			
					written.println("<table border='1'>");

					// heading
					written.println("<tr>");
					written.println("<th>Id</th>");
					written.println("<th>Name</th>");
					written.println("<th>Mname</th>");
					written.println("<th>Fname</th>");
					written.println("<th>Age</th>");
					written.println("<th>Phone</th>");
					written.println("<th>Email</th>");
					written.println("<th>Location</th>");
					written.println("</tr>");

					// data
					while(resultSet.next()) {

					    written.println("<tr>");

					    written.println("<td>" + resultSet.getInt(1) + "</td>");
					    written.println("<td>" + resultSet.getString(2) + "</td>");
					    written.println("<td>" + resultSet.getString(3) + "</td>");
					    written.println("<td>" + resultSet.getString(4) + "</td>");
					    written.println("<td>" + resultSet.getInt(5) + "</td>");
					    written.println("<td>" + resultSet.getString(6) + "</td>");
					    written.println("<td>" + resultSet.getString(7) + "</td>");
					    written.println("<td>" + resultSet.getString(8) + "</td>");

					    written.println("</tr>");
					}

					written.println("</table>");
			
		
			
			
			written.println("<center><a href=\"index.html \">Go To</a></center>");
			preparedStatement.close();
			connection.close();
			
			
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
