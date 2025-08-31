
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Sửa thông tin học sinh</title>
</head>
<body>
<h2>Cập nhật thông tin</h2>
<form action="<%=request.getContextPath()%>/StudentController/updateStudent" method="post">
  <label for="studentId">Id: </label><br />
  <input type="text" name="id" id="studentId" value="${student.id}" readonly /> <br/>
  <label for="name">Tên: </label><br />
  <input type="text" name="studentName" id="name" value="${student.studentName}" /> <br/>
  <label for="email">Email: </label><br />
  <input type="text" name="email" id="email" value="${student.email}" /> <br/>
  <label for="birth">Ngày Sinh: </label><br />
  <input type="date" name="birthday" id="birth" value="${student.birthday}" /> <br/>
  <label for="avg">Điểm trung bình: </label><br />
  <input type="number" step="0.01" name="avgMark" id="avg" value="${student.avgMark}" /> <br/>

  <input type="submit" value="Cập nhật" />
</form>
</body>
</html>
