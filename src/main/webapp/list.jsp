<%@ page import="java.util.*, com.student.bean.Student" %>
<!DOCTYPE html>
<html>
<head>
  <title>Student List</title>
  <link rel="stylesheet" type="text/css" href="<%= request.getContextPath() %>/css/style.css">
</head>
<body>
  <div class="container">
    <h2 class="title">All Students</h2>
    
    <%
      List<Student> students = (List<Student>) request.getAttribute("students");
      if (students == null || students.isEmpty()) {
    %>
        <p class="no-data">No students found.</p>
    <%
      } else {
    %>
        <table class="student-table">
          <thead>
            <tr>
              <th>Roll No</th>
              <th>Name</th>
              <th>Class</th>
              <th colspan="2">Actions</th>
            </tr>
          </thead>
          <tbody>
            <%
              for (Student s : students) {
            %>
              <tr>
                <td><%= s.getRollNo() %></td>
                <td><%= s.getName() %></td>
                <td><%= s.getStudentClass() %></td>
                <td class="actions">
                  <a href="editStudent?rollNo=<%= s.getRollNo() %>" class="btn">Edit</a>
                </td>
                <td class="actions">
                  <a href="deleteStudent?rollNo=<%= s.getRollNo() %>" class="btn danger">Delete</a>
                </td>
              </tr>
            <%
              }
            %>
          </tbody>
        </table>
    <%
      }
    %>
    
    <a class="btn back-btn" href="index.jsp">Back</a>
  </div>
</body>
</html>
