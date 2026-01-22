<%@page import="Com.Person.Person"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<style>
#nav{
 text-decoration: none; 
 text-align: center;
 margin: 0px auto;
 }
 

</style>
<body>
<%
List<Person> plist=(List<Person>)request.getAttribute("PersonData");
%>
<h3 style="background-color: purple; color: red;font-size: 22px;text-align: center;"> Person Details </h3>
<div style="">
<table border="1" style="border-style: solid; text-align: center; margin: 0px auto; margin-top: 3%;">
<tr>
<th> Person Name </th>
<th> Person Email </th>
<th> Person Contact </th>
<th> Person DOB </th>
<th> Person f Color </th>
<th> Person Password </th>
<th> Person F Subject </th>
<th> Person Gender</th>
<th> Person Age </th>
</tr>
<%
if(plist.isEmpty()){
%>
<h3> Person Details list Are Empty </h3>
<%
}
else{
for(Person p:plist){
	%>
<tr>
<td> <%=p.getName() %> </td>
<td> <%=p.getEmail() %> </td>
<td> <%=p.getContact() %> </td>
<td> <%=p.getDob() %> </td>
<td> <%=p.getFcolor() %> </td>
<td> <%=p.getPass() %> </td>
<td> <%=p.getSub() %> </td>
<td> <%=p.getGender() %> </td>
<td> <%=p.getAge() %> </td>
</tr>
	<%
}
}
%>

</table>
<hr>
</div>

<p id="nav"> <a href="Person.jsp" > Go to Person Reister Page </a> </p>

</body>
</html>