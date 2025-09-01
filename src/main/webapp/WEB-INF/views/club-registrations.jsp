<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.nhnacademy.jdbc.club.domain.ClubRegistration" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8" />
    <title>Club Registrations</title>
    <style>
        body { font-family: sans-serif; }
        table { border-collapse: collapse; width: 100%; }
        th, td { border: 1px solid #ddd; padding: 8px; }
        th { background: #f5f5f5; }
        form.inline { display: inline; }
    </style>
    <script>
        function unregister(studentId, clubId) {
            if (!confirm('탈퇴하시겠습니까?')) return;
            fetch('<%= request.getContextPath() %>/club-registrations?studentId=' + encodeURIComponent(studentId) + '&clubId=' + encodeURIComponent(clubId), {
                method: 'DELETE'
            }).then(r => r.status === 204 ? location.reload() : alert('탈퇴 실패'));
        }
    </script>
</head>
<body>
<h1>Club Registrations</h1>
<% String error = (String) request.getAttribute("error"); if (error != null) { %>
<div style="color:#b00020; font-weight:bold; margin:8px 0"><%= error %></div>
<% } %>

<form method="post" action="<%= request.getContextPath() %>/club-registrations">
    <input type="text" name="studentId" placeholder="student id" required />
    <input type="text" name="clubId" placeholder="club id" required />
    <button type="submit">가입</button>
    <a href="<%= request.getContextPath() %>/students">학생 목록</a>
    <a href="<%= request.getContextPath() %>/clubs">동아리 목록</a>
</form>

<table>
    <thead>
    <tr>
        <th>Student</th>
        <th>Club</th>
        <th>Actions</th>
    </tr>
    </thead>
    <tbody>
    <%
        List<ClubRegistration> regs = (List<ClubRegistration>) request.getAttribute("registrations");
        if (regs != null) {
            for (ClubRegistration r : regs) {
    %>
    <tr>
        <td><%= r.getStudentId() %></td>
        <td><%= r.getClubId() %></td>
        <td>
            <button type="button" onclick="unregister('<%= r.getStudentId() %>', '<%= r.getClubId() %>')">탈퇴</button>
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


