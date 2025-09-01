<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.nhnacademy.jdbc.student.domain.Student" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8" />
    <title>Students</title>
    <style>
        body { font-family: sans-serif; }
        table { border-collapse: collapse; width: 100%; }
        th, td { border: 1px solid #ddd; padding: 8px; }
        th { background: #f5f5f5; }
        .pager a { margin: 0 4px; text-decoration: none; }
        .pager .current { font-weight: bold; }
        form.inline { display: inline; }
    </style>
    <script>
        function deleteStudent(id) {
            if (!confirm('삭제하시겠습니까?')) return;
            fetch(`${window.location.origin}${'${pageContext.request.contextPath}'}/students/` + id, {
                method: 'DELETE'
            }).then(r => {
                if (r.status === 204) {
                    location.reload();
                } else {
                    alert('삭제 실패');
                }
            });
        }
    </script>
</head>
<body>
    <h1>Students</h1>

    <form method="post" action="${pageContext.request.contextPath}/students">
        <input type="text" name="id" placeholder="id" required />
        <input type="text" name="name" placeholder="name" required />
        <select name="gender" required>
            <option value="M">M</option>
            <option value="F">F</option>
        </select>
        <input type="number" name="age" placeholder="age" min="0" required />
        <button type="submit">등록</button>
    </form>

    <table>
        <thead>
        <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Gender</th>
            <th>Age</th>
            <th>Created</th>
            <th>Actions</th>
        </tr>
        </thead>
        <tbody>
        <%
            List<Student> list = (List<Student>) request.getAttribute("students");
            if (list != null) {
                for (Student s : list) {
        %>
            <tr>
                <td><a href="<%= request.getContextPath() %>/students/<%= s.getId() %>"><%= s.getId() %></a></td>
                <td><%= s.getName() %></td>
                <td><%= s.getGender() %></td>
                <td><%= s.getAge() %></td>
                <td><%= s.getCreatedAt() %></td>
                <td>
                    <button type="button" onclick="deleteStudent('<%= s.getId() %>')">삭제</button>
                </td>
            </tr>
        <%
                }
            }
        %>
        </tbody>
    </table>

    <div class="pager">
        <%
            Number pageNum = (Number) request.getAttribute("page");
            Number sizeNum = (Number) request.getAttribute("size");
            Number totalPagesNum = (Number) request.getAttribute("totalPages");
            int pageVal = pageNum != null ? pageNum.intValue() : 1;
            int sizeVal = sizeNum != null ? sizeNum.intValue() : 10;
            long totalPagesVal = totalPagesNum != null ? totalPagesNum.longValue() : 1L;
            for (long p = 1; p <= totalPagesVal; p++) {
                if (p == pageVal) {
        %>
            <span class="current"><%= p %></span>
        <%
                } else {
        %>
            <a href="<%= request.getContextPath() %>/students?page=<%= p %>&size=<%= sizeVal %>"><%= p %></a>
        <%
                }
            }
        %>
    </div>
</body>
</html>


