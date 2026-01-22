 package Com.Person;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/PersonServlet")
public class PersonServlet extends HttpServlet {

@Override
protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	String name=req.getParameter("pname");
	String Email=req.getParameter("pemail");
	String Conatact=req.getParameter("pcontact");
	String Dob=req.getParameter("pdob");
	String Fcolor=req.getParameter("pcolor");
	String password=req.getParameter("ppassword");
	String[] Subjects=req.getParameterValues("psubject");
	String gender=req.getParameter("pgender");
	String Page= req.getParameter("page");
	
	
	int page=Integer.parseInt(Page);
	String subjectsdata=" ";
	
	subjectsdata=String.join(",", Subjects);
	
	Person p1=new  Person(name, Email, Conatact, Dob, Fcolor, password, subjectsdata, gender, page);
	PersonDao pd=new PersonDao();
	pd.AddPerson(p1);
		
	req.setAttribute("PersonData",pd.GetAllPresonDetails());
	
	RequestDispatcher rd=req.getRequestDispatcher("PersonDataDetails.jsp");
	rd.forward(req, resp);
	}
}