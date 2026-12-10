<%@page import="java.util.List"%>
<%@page import="com.mycompany.edulms10.model.Course"%>
<%@page import="com.mycompany.edulms10.model.Lesson"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="ar" dir="rtl">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>دروس الدورة - EduLMS</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body class="page-body">
    <%
        Course course = (Course) request.getAttribute("course");
        List<Lesson> lessons = (List<Lesson>) request.getAttribute("lessons");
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
            <h2>دروس: <%= course.getTitle() %></h2>

            <% String error = (String) request.getAttribute("error");
               if (error != null) { %>
                <div class="alert-error"><%= error %></div>
            <% } %>

            <h3 class="section-title">إضافة درس جديد</h3>
            <form method="post" action="${pageContext.request.contextPath}/teacher/lessons" class="form-stack">
                <input type="hidden" name="action" value="add">
                <input type="hidden" name="courseId" value="<%= course.getId() %>">

                <label for="title">عنوان الدرس</label>
                <input type="text" id="title" name="title" required>

                <label for="videoUrl">رابط الفيديو (رابط embed)</label>
                <input type="url" id="videoUrl" name="videoUrl" required>

                <button type="submit" class="btn-primary enroll-btn">إضافة الدرس</button>
            </form>

            <h3 class="section-title">الدروس الحالية</h3>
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
                    <form method="post" action="${pageContext.request.contextPath}/teacher/lessons"
                          onsubmit="return confirm('هل تريد حذف هذا الدرس؟');">
                        <input type="hidden" name="action" value="delete">
                        <input type="hidden" name="courseId" value="<%= course.getId() %>">
                        <input type="hidden" name="lessonId" value="<%= lesson.getId() %>">
                        <button type="submit" class="btn-danger">حذف</button>
                    </form>
                </div>
            <%
                    }
                }
            %>

            <p><a href="${pageContext.request.contextPath}/teacher/dashboard">العودة إلى لوحة المعلم</a></p>
        </div>
    </main>
</body>
</html>