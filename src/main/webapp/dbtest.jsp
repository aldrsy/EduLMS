<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="com.mycompany.edulms10.dao.DatabaseConnection"%>
<%@page import="java.sql.*"%>
<!DOCTYPE html>
<html lang="ar" dir="rtl">
<head><meta charset="UTF-8"><title>اختبار قاعدة البيانات</title></head>
<body>
<%
    // أنا أفتح الاتصال وأقرأ عدد المستخدمين من جدول users
    try (Connection con = DatabaseConnection.getConnection();
         Statement st = con.createStatement();
         ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM users")) {
        rs.next();
        out.println("<h2>تم الاتصال بقاعدة البيانات بنجاح</h2>");
        out.println("<p>عدد المستخدمين: " + rs.getInt(1) + "</p>");
    } catch (SQLException e) {
        out.println("<h2>فشل الاتصال</h2><p>" + e.getMessage() + "</p>");
    }
%>
</body>
</html>