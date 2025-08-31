
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Add Student</title>
</head>
<body>
<div>
    <form action="<%=request.getContextPath()%>/StudentController/create" method="post">
        <label for="name">Tên: </label><br />
        <input type="text" name="studentName" id="name" /> <br/>
        <label for="email">Email: </label><br />
        <input type="text" name="email" id="email" /> <br/>
        <label for="birth">Ngày Sinh: </label><br />
        <input type="date" name="birthday" id="birth" /> <br/>
        <label for="avg">Điểm trung bình: </label><br />
        <input type="number" step="0.01" name="avgMark" id="avg" /> <br/>

        <input type="submit" value="Thêm">
    </form>
</div>
</body>
</html>
