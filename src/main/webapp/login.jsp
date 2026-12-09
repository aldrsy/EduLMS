<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="ar" dir="rtl">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>تسجيل الدخول - EduLMS</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body class="auth-page">
    <div class="auth-card">
        <h1>EduLMS</h1>
        <h2>تسجيل الدخول</h2>

        <% String error = (String) request.getAttribute("error");
           if (error != null) { %>
            <div class="alert-error"><%= error %></div>
        <% } %>

        <form method="post" action="${pageContext.request.contextPath}/login">
            <label for="email">البريد الإلكتروني</label>
            <input type="email" id="email" name="email" required>

            <label for="password">كلمة المرور</label>
            <input type="password" id="password" name="password" required>

            <button type="submit" class="btn-primary">دخول</button>
        </form>

        <p class="auth-link">ليس لديك حساب؟ <a href="${pageContext.request.contextPath}/register">إنشاء حساب</a></p>
    </div>
</body>
</html>