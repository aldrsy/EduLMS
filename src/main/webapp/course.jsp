<%@page import="java.util.List"%>
<%@page import="com.mycompany.edulms10.model.Course"%>
<%@page import="com.mycompany.edulms10.model.Lesson"%>
<%@page import="com.mycompany.edulms10.model.User"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="ar" dir="rtl">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>تفاصيل الدورة - EduLMS</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body class="page-body">
    <%
        Course course = (Course) request.getAttribute("course");
        User currentUser = (User) session.getAttribute("currentUser");
        List<Lesson> lessons = (List<Lesson>) request.getAttribute("lessons");
    %>

    <header class="site-header">
        <h1>EduLMS</h1>
        <nav>
            <a href="${pageContext.request.contextPath}/courses">الدورات</a>
            <% if (currentUser != null) { %>
                <a href="${pageContext.request.contextPath}/mycourses">دوراتي</a>
            <% } else { %>
                <a href="${pageContext.request.contextPath}/login">تسجيل الدخول</a>
            <% } %>
        </nav>
    </header>

    <main class="container">
        <div class="course-detail">
            <h2><%= course.getTitle() %></h2>
            <p class="teacher">المعلم: <%= course.getTeacher() != null ? course.getTeacher().getUsername() : "" %></p>
            <p><%= course.getDescription() != null ? course.getDescription() : "" %></p>

            <% if (currentUser == null) { %>
                <p><a href="${pageContext.request.contextPath}/login">سجّل الدخول</a> للتسجيل في هذه الدورة.</p>
            <% } else if (Boolean.TRUE.equals(request.getAttribute("canEnroll"))) { %>
                <form method="post" action="${pageContext.request.contextPath}/enroll">
                    <input type="hidden" name="courseId" value="<%= course.getId() %>">
                    <button type="submit" class="btn-primary enroll-btn">سجّل الآن</button>
                </form>
            <% } else if (Boolean.TRUE.equals(request.getAttribute("enrolled"))) { %>
                <p class="status-ok">أنت مسجل في هذه الدورة.</p>
            <% } %>

            <% if (Boolean.TRUE.equals(request.getAttribute("enrolled"))) { %>
                <h3 class="section-title">الدروس</h3>
                <%
                    if (lessons == null || lessons.isEmpty()) {
                %>
                    <p>لا توجد دروس بعد.</p>
                <%
                    } else {
                        for (Lesson lesson : lessons) {
                %>
                    <div class="lesson-item">
                        <span><%= lesson.getTitle() %></span>
                        <a href="${pageContext.request.contextPath}/lesson?id=<%= lesson.getId() %>">مشاهدة</a>
                    </div>
                <%
                        }
                    }
                %>
            <% } %>
        </div>
    </main>
</body>
</html>