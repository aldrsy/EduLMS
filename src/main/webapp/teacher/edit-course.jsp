<%@page import="com.mycompany.edulms10.model.Course"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="ar" dir="rtl">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>تعديل الدورة - EduLMS</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body class="page-body">
    <%
        Course course = (Course) request.getAttribute("course");
    %>

    <header class="site-header">
        <h1>EduLMS</h1>
        <nav>
            <a href="${pageContext.request.contextPath}/courses">الدورات</a>
            <a href="${pageContext.request.contextPath}/teacher/dashboard">لوحة المعلم</a>
        </nav>
    </header>

    <main class="container">
        <div class="course-detail">
            <h2>تعديل الدورة</h2>

            <% String error = (String) request.getAttribute("error");
               if (error != null) { %>
                <div class="alert-error"><%= error %></div>
            <% } %>

            <form method="post" action="${pageContext.request.contextPath}/teacher/edit-course" class="form-stack">
                <input type="hidden" name="id" value="<%= course.getId() %>">

                <label for="title">عنوان الدورة</label>
                <input type="text" id="title" name="title" value="<%= course.getTitle() %>" required>

                <label for="description">وصف الدورة</label>
                <textarea id="description" name="description" rows="4"><%= course.getDescription() != null ? course.getDescription() : "" %></textarea>

                <button type="submit" class="btn-primary enroll-btn">حفظ التعديلات</button>
            </form>

            <p><a href="${pageContext.request.contextPath}/teacher/dashboard">العودة إلى لوحة المعلم</a></p>
        </div>
    </main>
</body>
</html>