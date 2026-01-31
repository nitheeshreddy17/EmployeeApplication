<%@ page contentType="text/html; charset=UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Edit Employee</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet">

</head>
<body>
	<div class="container mt-5">
		<h2 class="text-center mb-4">Update Employee</h2>
		<form
			action="${pageContext.request.contextPath }/employees/${employee.id}"
			method="post">
			<div class="d-flex justify-content-center">
				<div class="col-md-5 col-lg-4">
					<div class="mb-2">
						<label class="form-label">First Name</label> 
						<input class="form-control" type="text" name="firstName"
							placeholder="Enter First Name" value="${employee.firstName }" />
					</div>

					<div class="mb-2">
						<label class="form-label">Last Name</label> 
						<input class="form-control" type="text" name="lastName"
							placeholder="Enter Last Name" value="${employee.lastName }" />
					</div>

					<div class="mb-2">
						<label class="form-label">Email</label> 
						<input class="form-control" type="email" name="email"
							placeholder="Enter Email" value="${employee.email }" />
					</div>
					
					<!-- DEpartment Dropdown -->
					<div class="mb-3">
						<label class="form-label">Department</label>
						<select class="form-select" name="deptId" required>
							<option value="">Select Department</option>
							
							<c:forEach var="dept" items="${departments}">
								<option value="${dept.deptId}"
									<c:if test="${employee.dept != null && employee.dept.deptId == dept.deptId }">
										selected
									</c:if>
								>
									${dept.deptName} - ${dept.deptLocation}
								</option>
							</c:forEach>
						</select>
					</div>
					
					<div class="mb-2 d-flex gap-2">
						<input class="btn btn-primary" type="submit" value="Update" />
						<a class="btn btn-secondary" href="${pageContext.request.contextPath }/employees">Cancel</a>
					</div>
					

				</div>
			</div>


		</form>
	</div>
</body>
</html>