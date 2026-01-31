<%@ page contentType="text/html; charset=UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Employees</title>

<!-- Bootstrap css -->
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css"
	rel="stylesheet">
</head>
<body>
	<div class="container mt-5">
		<h2 class="text-center mb-4">Employee Application Management</h2>

		<div class="text-end mb-3">
			<a class="btn btn-success"
				href="${pageContex.request.contextPath}/employees/new">Add
				Employee</a>
		</div>

		<div class="d-flex justify-content-center">
			<table class="table table-bordered table-striped table-hover "
				border="1" style="width: 80%">

				<tr class="table-dark">
					<th>First Name</th>
					<th>Last Name</th>
					<th>Email</th>
					<th>Department</th>
					<th>Actions</th>
				</tr>

				<c:forEach var="employee" items="${employees}">
					<tr>
						<td>${employee.firstName}</td>
						<td>${employee.lastName}</td>
						<td>${employee.email}</td>

						<!-- DEpartment Name -->
						<td><c:choose>
								<c:when test="${employee.dept != null}">
									${employee.dept.deptName }
								</c:when>
								<c:otherwise>
									<span class="text-danger">Not Assigned</span>
								</c:otherwise>
							</c:choose></td>


						<td><a class="btn btn-warning btn-sm"
							href="${pageContext.request.contextPath}/employees/edit/${employee.id}">Update</a>
							<a class="btn btn-danger btn-sm"
							href="${pageContext.request.contextPath}/employees/delete/${employee.id}">Delete</a>
						</td>
					</tr>
				</c:forEach>

			</table>
		</div>
	</div>
	<!--Bootstrap js  -->
	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>