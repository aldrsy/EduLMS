<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="com.mycompany.edulms10.model.Admin"%>
<%@page import="com.mycompany.edulms10.model.Student"%>
<%@page import="com.mycompany.edulms10.model.Teacher"%>
<%@page import="com.mycompany.edulms10.model.User"%>
<%
    User headerUser = (User) session.getAttribute("currentUser");
%>
<header class="site-header">
    <h1>EduLMS</h1>
    <nav>
        <a href="${pageContext.request.contextPath}/courses">الدورات</a>
        <% if (headerUser == null) { %>
            <a href="${pageContext.request.contextPath}/login">تسجيل الدخول</a>
            <a href="${pageContext.request.contextPath}/register">إنشاء حساب</a>
        <% } else if (headerUser instanceof Student) { %>
            <a href="${pageContext.request.contextPath}/mycourses">دوراتي</a>
        <% } else if (headerUser instanceof Teacher) { %>
            <a href="${pageContext.request.contextPath}/teacher/dashboard">لوحة المعلم</a>
        <% } else if (headerUser instanceof Admin) { %>
            <a href="${pageContext.request.contextPath}/admin/users">المستخدمون</a>
        <% } %>
        <% if (headerUser != null) { %>
            <a href="${pageContext.request.contextPath}/logout">تسجيل الخروج</a>
        <% } %>
    </nav>
</header>