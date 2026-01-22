package Com.Person;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/DbConnect")
public class DbConnection extends HttpServlet {
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String url = "jdbc:mysql://localhost:3306/college1";
		String user = "root";
		String pass = "root";
		PrintWriter pw = resp.getWriter();

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection cn = DriverManager.getConnection(url, user, pass);
			if (cn != null) {
				pw.println("Database Connected SuccesFully");

			} else {
				pw.println("Database Connection Fail");
			}
		} catch (SQLException e) {
			pw.println("Driver Not Found Db Conection Class Miss:");
		} catch (ClassNotFoundException e) {
			pw.println("Class Missed From This Project");
		}
	}
}
