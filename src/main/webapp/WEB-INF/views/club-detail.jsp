<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="com.nhnacademy.jdbc.club.domain.Club" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8" />
    <title>Club Detail</title>
</head>
<body>
<h1>Club Detail</h1>
<%
    Club club = (Club) request.getAttribute("club");
    if (club == null) {
%>
<p>동아리를 찾을 수 없습니다.</p>
<%
    } else {
%>
<ul>
    <li>ID: <%= club.getId() %></li>
    <li>Name: <%= club.getName() %></li>
    <li>Created: <%= club.getCreatedAt() %></li>
</ul>
<%
    }
%>
<p><a href="<%= request.getContextPath() %>/clubs">목록으로</a></p>
</body>
</html>


