<%@page import="java.util.List"%>
<%@page import="com.mycompany.edulms10.model.Course"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="ar" dir="rtl">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>الدورات - EduLMS</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body class="page-body">
    <%@ include file="/header.jsp" %>

    <main class="container">
        <form class="search-form" method="get" action="${pageContext.request.contextPath}/courses">
            <input type="text" name="q" value="${requestScope.keyword}" placeholder="ابحث عن دورة...">
            <button type="submit" class="btn-primary">بحث</button>
        </form>

        <% String error = (String) request.getAttribute("error");
           if (error != null) { %>
            <div class="alert-error"><%= error %></div>
        <% } %>

        <div class="course-grid">
        <%
            List<Course> courses = (List<Course>) request.getAttribute("courses");
            if (courses == null || courses.isEmpty()) {
        %>
            <p class="empty-message">لا توجد دورات مطابقة.</p>
        <%
            } else {
                for (Course course : courses) {
        %>
            <div class="course-card">
                <h3><a href="${pageContext.request.contextPath}/course?id=<%= course.getId() %>"><%= course.getTitle() %></a></h3>
                <p class="teacher">المعلم: <%= course.getTeacher() != null ? course.getTeacher().getUsername() : "" %></p>
                <p><%= course.getDescription() != null ? course.getDescription() : "" %></p>
            </div>
        <%
                }
            }
        %>
        </div>
    </main>
</body>
</html>