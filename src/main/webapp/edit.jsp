<%@ page import="com.student.bean.Student" %>
<!DOCTYPE html>
<html>
<head>
  <title>Edit Student</title>
  <link rel="stylesheet" type="text/css" href="<%= request.getContextPath() %>/css/style.css">
</head>
<body>
  <div class="container">
    <h2 class="title">Edit Student</h2>
    <%
      Student s = (Student) request.getAttribute("student");
      if (s == null) {
    %>
      <p class="no-data">Student not found.</p>
      <a class="btn view-btn" href="students">Back to List</a>
    <%
      } else {
    %>
    <form action="editStudent" method="post">
      <input type="hidden" name="rollNo" value="<%= s.getRollNo() %>">
      <label>Name:</label>
      <input type="text" name="name" value="<%= s.getName() %>" required>
      <label>Class:</label>
      <input type="text" name="studentClass" value="<%= s.getStudentClass() %>" required>
      <button type="submit" class="btn">Update</button>
      <a href="students" class="btn view-btn">Cancel</a>
    </form>
    <% } %>
  </div>
</body>
</html>
