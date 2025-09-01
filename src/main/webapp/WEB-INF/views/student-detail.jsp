<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="com.nhnacademy.jdbc.student.domain.Student" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8" />
    <title>Student Detail</title>
    <style>
        body { font-family: sans-serif; }
    </style>
</head>
<body>
    <h1>Student Detail</h1>
    <%
        Student student = (Student) request.getAttribute("student");
        if (student == null) {
    %>
        <p>학생을 찾을 수 없습니다.</p>
    <%
        } else {
    %>
        <ul>
            <li>ID: <%= student.getId() %></li>
            <li>Name: <%= student.getName() %></li>
            <li>Gender: <%= student.getGender() %></li>
            <li>Age: <%= student.getAge() %></li>
            <li>Created: <%= student.getCreatedAt() %></li>
        </ul>
    <%
        }
    %>

    <p><a href="<%= request.getContextPath() %>/students">목록으로</a></p>
</body>
</html>


