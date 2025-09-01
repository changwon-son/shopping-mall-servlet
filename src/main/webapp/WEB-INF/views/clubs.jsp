<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.nhnacademy.jdbc.club.domain.Club" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8" />
    <title>Clubs</title>
    <style>
        body { font-family: sans-serif; }
        table { border-collapse: collapse; width: 100%; }
        th, td { border: 1px solid #ddd; padding: 8px; }
        th { background: #f5f5f5; }
        form.inline { display: inline; }
    </style>
    <script>
        function deleteClub(id) {
            if (!confirm('삭제하시겠습니까?')) return;
            fetch('<%= request.getContextPath() %>/clubs/' + id, { method: 'DELETE' })
                .then(r => r.status === 204 ? location.reload() : alert('삭제 실패'));
        }
    </script>
</head>
<body>
<h1>Clubs</h1>

<form method="post" action="<%= request.getContextPath() %>/clubs">
    <input type="text" name="id" placeholder="club id" required />
    <input type="text" name="name" placeholder="club name" required />
    <button type="submit">등록</button>
    <a href="<%= request.getContextPath() %>/students">학생 목록</a>
    <a href="<%= request.getContextPath() %>/clubs">동아리 목록</a>
    <a href="<%= request.getContextPath() %>/club-registrations">가입 목록</a>
    
</form>

<table>
    <thead>
    <tr>
        <th>ID</th>
        <th>Name</th>
        <th>Created</th>
        <th>Actions</th>
    </tr>
    </thead>
    <tbody>
    <%
        List<Club> clubs = (List<Club>) request.getAttribute("clubs");
        if (clubs != null) {
            for (Club c : clubs) {
    %>
    <tr>
        <td><a href="<%= request.getContextPath() %>/clubs/<%= c.getId() %>"><%= c.getId() %></a></td>
        <td><%= c.getName() %></td>
        <td><%= c.getCreatedAt() %></td>
        <td>
            <button type="button" onclick="deleteClub('<%= c.getId() %>')">삭제</button>
        </td>
    </tr>
    <%
            }
        }
    %>
    </tbody>
    
</table>
</body>
</html>


