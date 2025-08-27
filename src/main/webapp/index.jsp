<!DOCTYPE html>
<html>
<head>
  <title>Student App</title>
  <link rel="stylesheet" type="text/css" href="<%= request.getContextPath() %>/css/style.css">
</head>
<body>
  <div class="container">
    <h2 class="title">Student Management</h2>
    <form action="addStudent" method="post">
      <h3 class="subtitle">Add Student</h3>
      <label>Name:</label>
      <input type="text" name="name" required>
      <label>Class:</label>
      <input type="text" name="studentClass" required>
      <button type="submit" class="btn">Add</button>
      <a href="students" class="btn view-btn">View Students</a>
    </form>
  </div>
</body>
</html>
