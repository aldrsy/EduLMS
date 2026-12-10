<%@page import="java.util.List"%>
<%@page import="com.mycompany.edulms10.model.User"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="ar" dir="rtl">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>إدارة المستخدمين - EduLMS</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body class="page-body">
    <%
        User currentUser = (User) session.getAttribute("currentUser");
        List<User> users = (List<User>) request.getAttribute("users");
    %>

    <%@ include file="/header.jsp" %>

    <main class="container">
        <h2>إدارة المستخدمين</h2>

        <% String error = (String) request.getAttribute("error");
           if (error != null) { %>
            <div class="alert-error"><%= error %></div>
        <% } %>

        <table class="users-table">
            <thead>
                <tr>
                    <th>الاسم</th>
                    <th>البريد الإلكتروني</th>
                    <th>نوع الحساب</th>
                    <th>إجراء</th>
                </tr>
            </thead>
            <tbody>
            <%
                if (users != null) {
                    for (User u : users) {
                        String roleLabel = "ADMIN".equals(u.getRole()) ? "مدير"
                                : ("TEACHER".equals(u.getRole()) ? "معلم" : "طالب");
            %>
                <tr>
                    <td><%= u.getUsername() %></td>
                    <td><%= u.getEmail() %></td>
                    <td><%= roleLabel %></td>
                    <td>
                        <% if (u.getId() == currentUser.getId()) { %>
                            حسابك
                        <% } else { %>
                            <form method="post" action="${pageContext.request.contextPath}/admin/users"
                                  onsubmit="return confirm('هل تريد حذف هذا المستخدم؟');">
                                <input type="hidden" name="id" value="<%= u.getId() %>">
                                <button type="submit" class="btn-danger">حذف</button>
                            </form>
                        <% } %>
                    </td>
                </tr>
            <%
                    }
                }
            %>
            </tbody>
        </table>
    </main>
</body>
</html>