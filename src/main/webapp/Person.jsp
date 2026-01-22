<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
	
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<style>
#head {
	text-align: center;
	font-size: 22px;
	background-color: navy;
	color: white;
}

#frm1 {
	text-align: center;
	margin: 0px auto;
}

#table1 {
	height: 480px;
	width: 330px;
	margin: 0px auto;
	text-align: center;
}
</style>

<body>
	<h3 id="head">Person Information</h3>

	<form action="PersonServlet" method="post">
		<table id="table1">
			<tr>
				<th style="float: left;">Enter Person Name</th>
				<td style="float: right;"><input type="text" maxlength="50"
					placeholder="EnterName" name="pname" required="required"></td>
			</tr>
			<tr>
				<th style="float: left;">Enter Person Email</th>
				<td style="float: right;"><input type="email" maxlength="50"
					placeholder="Enter Email" name="pemail" required="required"></td>
			</tr>
			<tr>
				<th style="float: left;">Person Contact</th>
				<td style="float: right;"><input type="text" maxlength="10"
					placeholder="Enter Contact" name="pcontact" required="required"></td>
			</tr>

			<tr>
				<th style="float: left;">Person Dob</th>
				<td style="float: right;"><input type="date" name="pdob"></td>
			</tr>
			<tr>
				<th style="float: left;">favorite Color</th>
				<td style="float: right;"><input type="color"  name="pcolor">
				
				</td>
			</tr>
			<tr>
				<th style="float: left;">Enter Password</th>
				<td style="float: right;"><input type="password"
					name="ppassword"></td>
			</tr>
			<tr>
				<th style="float: left;">Favorite Subjects</th>
				<td style="float: right;"><input type="checkbox" value="Java"
					name="psubject"> Java <input type="checkbox" value="CPP"
					name="psubject"> CPP <input type="checkbox" value="Python"
					name="psubject"> Python</td>
			</tr>
			<tr>
				<th style="float: left;">Person Gender</th>
				<td style="float: right;"><input type="radio" value="Male"
					name="pgender"> Male <input type="radio" value="Female"
					name="pgender">Female</td>
			</tr>
			<tr>
				<th style="float: left;">Person Age Range</th>
				<td style="float: right;"><input type="range"   min="0" max="100"
					name="page">  </td>
			</tr>
			<tr>

				<td><input type="submit" value="SendPersonData"></td>
			</tr>
		</table>
	</form>
</body>
</html>