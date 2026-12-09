<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="ar" dir="rtl">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>إنشاء حساب - EduLMS</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body class="auth-page">
    <div class="auth-card">
        <h1>EduLMS</h1>
        <h2>إنشاء حساب جديد</h2>

        <% String error = (String) request.getAttribute("error");
           if (error != null) { %>
            <div class="alert-error"><%= error %></div>
        <% } %>

        <form method="post" action="${pageContext.request.contextPath}/register">
            <label for="username">الاسم</label>
            <input type="text" id="username" name="username" required>

            <label for="email">البريد الإلكتروني</label>
            <input type="email" id="email" name="email" required>

            <label for="password">كلمة المرور</label>
            <input type="password" id="password" name="password" required>

            <label for="role">نوع الحساب</label>
            <select id="role" name="role">
                <option value="STUDENT">طالب</option>
                <option value="TEACHER">معلم</option>
            </select>

            <button type="submit" class="btn-primary">إنشاء الحساب</button>
        </form>

        <p class="auth-link">لديك حساب بالفعل؟ <a href="${pageContext.request.contextPath}/login">تسجيل الدخول</a></p>
    </div>
</body>
</html>