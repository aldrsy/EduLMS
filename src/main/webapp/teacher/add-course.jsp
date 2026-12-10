<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="ar" dir="rtl">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>إضافة دورة - EduLMS</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body class="page-body">
    <header class="site-header">
        <h1>EduLMS</h1>
        <nav>
            <a href="${pageContext.request.contextPath}/courses">الدورات</a>
            <a href="${pageContext.request.contextPath}/teacher/dashboard">لوحة المعلم</a>
        </nav>
    </header>

    <main class="container">
        <div class="course-detail">
            <h2>إضافة دورة جديدة</h2>

            <% String error = (String) request.getAttribute("error");
               if (error != null) { %>
                <div class="alert-error"><%= error %></div>
            <% } %>

            <form method="post" action="${pageContext.request.contextPath}/teacher/add-course" class="form-stack">
                <label for="title">عنوان الدورة</label>
                <input type="text" id="title" name="title" required>

                <label for="description">وصف الدورة</label>
                <textarea id="description" name="description" rows="4"></textarea>

                <button type="submit" class="btn-primary enroll-btn">حفظ الدورة</button>
            </form>

            <p><a href="${pageContext.request.contextPath}/teacher/dashboard">العودة إلى لوحة المعلم</a></p>
        </div>
    </main>
</body>
</html>