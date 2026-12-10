<%@page import="com.mycompany.edulms10.model.Course"%>
<%@page import="com.mycompany.edulms10.model.Lesson"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="ar" dir="rtl">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>الدرس - EduLMS</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body class="page-body">
    <%
        Lesson lesson = (Lesson) request.getAttribute("lesson");
        Course course = (Course) request.getAttribute("course");
    %>

    <header class="site-header">
        <h1>EduLMS</h1>
        <nav>
            <a href="${pageContext.request.contextPath}/courses">الدورات</a>
            <a href="${pageContext.request.contextPath}/mycourses">دوراتي</a>
        </nav>
    </header>

    <main class="container">
        <div class="course-detail">
            <p><a href="${pageContext.request.contextPath}/course?id=<%= course.getId() %>">العودة إلى الدورة</a></p>
            <h2><%= lesson.getTitle() %></h2>
            <iframe class="video-frame" src="<%= lesson.getVideoUrl() %>"
                    title="<%= lesson.getTitle() %>" allowfullscreen></iframe>
        </div>
    </main>
</body>
</html>