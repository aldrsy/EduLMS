<%@page import="java.util.List"%>
<%@page import="com.mycompany.edulms10.model.Course"%>
<%@page import="com.mycompany.edulms10.model.User"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="ar" dir="rtl">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>لوحة المعلم - EduLMS</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body class="page-body">
    <%
        User currentUser = (User) session.getAttribute("currentUser");
        List<Course> courses = (List<Course>) request.getAttribute("courses");
    %>

    <header class="site-header">
        <h1>EduLMS</h1>
        <nav>
            <a href="${pageContext.request.contextPath}/courses">الدورات</a>
            <a href="${pageContext.request.contextPath}/teacher/dashboard">لوحة المعلم</a>
        </nav>
    </header>

    <main class="container">
        <div class="page-header">
            <h2>مرحبًا <%= currentUser.getUsername() %></h2>
            <a class="btn-primary inline-btn" href="${pageContext.request.contextPath}/teacher/add-course">إضافة دورة جديدة</a>
        </div>

        <% String error = (String) request.getAttribute("error");
           if (error != null) { %>
            <div class="alert-error"><%= error %></div>
        <% } %>

        <div class="course-grid">
        <%
            if (courses == null || courses.isEmpty()) {
        %>
            <p class="empty-message">لم تضف أي دورة بعد.</p>
        <%
            } else {
                for (Course course : courses) {
        %>
            <div class="course-card">
                <h3><a href="${pageContext.request.contextPath}/course?id=<%= course.getId() %>"><%= course.getTitle() %></a></h3>
                <p><%= course.getDescription() != null ? course.getDescription() : "" %></p>
                <div class="card-actions">
                    <a class="btn-edit" href="${pageContext.request.contextPath}/teacher/lessons?courseId=<%= course.getId() %>">الدروس</a>
                    <a class="btn-edit" href="${pageContext.request.contextPath}/teacher/edit-course?id=<%= course.getId() %>">تعديل</a>
                    <form method="post" action="${pageContext.request.contextPath}/teacher/delete-course" onsubmit="return confirm('هل تريد حذف هذه الدورة؟');">
                        <input type="hidden" name="id" value="<%= course.getId() %>">
                        <button type="submit" class="btn-danger">حذف</button>
                    </form>
                </div>
            </div>
        <%
                }
            }
        %>
        </div>
    </main>
</body>
</html>