<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>List Student</title>
</head>
<body>
<h3>Danh sách sinh viên</h3>
<div>
    <input type="text" name="find" placeholder="Tìm kiếm..." />
    <select name="sort">
        <option value="decrease" selected="${sort == 'DESC'}">Giảm dần</option>
        <option value="increase" selected="${sort == 'ASC'}">Tăng dần</option>
    </select>
    <button type="submit">Lọc</button>
</div>

<table>
    <thead>
    <tr>
        <th>ID</th>
        <th>Tên</th>
        <th>Email</th>
        <th>Ngày Sinh</th>
        <th>Điểm trung bình</th>
        <th>Hành động</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach items="${listStudents}" var="student" varStatus="status">
    <tr>
        <td>${status.index + 1}</td>
        <td>${student.studentName}</td>
        <td>${student.email}</td>
        <td>${student.birthday}</td>
        <td>${student.avgMark}</td>
        <td>
            <a href="<%=request.getContextPath()%>/StudentController/initUpdate?id=${status.index + 1}" >Sửa</a>
            <a href="<%=request.getContextPath()%>/StudentController/delete?id=${student.id}" onclick="return confirm('Bạn chắc chắn muốn xoá thông tin này?')">Xoá</a>
        </td>
    </tr>
    </c:forEach>
    </tbody>
</table>

<a href="<%= request.getContextPath()%>/StudentController/initCreate">Thêm sinh viên</a>
</body>
</html>
