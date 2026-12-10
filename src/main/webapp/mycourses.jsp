<%@page import="java.util.List"%>
<%@page import="java.time.format.DateTimeFormatter"%>
<%@page import="com.mycompany.edulms10.model.Enrollment"%>
<%@page import="com.mycompany.edulms10.model.User"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="ar" dir="rtl">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>دوراتي - EduLMS</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body class="page-body">
    <%
        User currentUser = (User) session.getAttribute("currentUser");
        List<Enrollment> enrollments = (List<Enrollment>) request.getAttribute("enrollments");
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    %>

    <header class="site-header">
        <h1>EduLMS</h1>
        <nav>
            <a href="${pageContext.request.contextPath}/courses">الدورات</a>
            <a href="${pageContext.request.contextPath}/mycourses">دوراتي</a>
        </nav>
    </header>

    <main class="container">
        <h2>مرحبًا <%= currentUser.getUsername() %></h2>

        <% String error = (String) request.getAttribute("error");
           if (error != null) { %>
            <div class="alert-error"><%= error %></div>
        <% } %>

        <div class="course-grid">
        <%
            if (enrollments == null || enrollments.isEmpty()) {
        %>
            <p class="empty-message">لم تسجل في أي دورة بعد.</p>
        <%
            } else {
                for (Enrollment enrollment : enrollments) {
        %>
            <div class="course-card">
<h3><a href="${pageContext.request.contextPath}/course?id=<%= enrollment.getCourse().getId() %>"><%= enrollment.getCourse().getTitle() %></a></h3>                <p><%= enrollment.getCourse().getDescription() != null ? enrollment.getCourse().getDescription() : "" %></p>
                <p class="date">تاريخ التسجيل: <%= enrollment.getEnrolledAt() != null ? enrollment.getEnrolledAt().format(formatter) : "" %></p>
            </div>
        <%
                }
            }
        %>
        </div>
    </main>
</body>
</html>