

package com.mycompany.edulms10.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * كلاس الاتصال بقاعدة بيانات EduLMS.
 * أنا أستخدم هذا الكلاس لفتح الاتصال بملف SQLite في كل مكان أحتاج فيه إلى قاعدة البيانات.
 */
public final class DatabaseConnection {

    // أنا أحدد مسار ملف قاعدة البيانات مع بروتوكول JDBC الخاص بـ SQLite
    private static final String URL = "jdbc:sqlite:C:/JavaAA/EduLMS10/edulms.db";

    // أنا أحمّل كلاس تعريف SQLite مرة واحدة عند تحميل الكلاس
    static {
        try {
            Class.forName("org.sqlite.JDBC");
        } catch (ClassNotFoundException e) {
            // أنا أوقف التشغيل برسالة واضحة إذا كانت مكتبة SQLite غير موجودة في المشروع
            throw new ExceptionInInitializerError("مكتبة SQLite غير موجودة في المشروع: " + e.getMessage());
        }
    }

    /**
     * أنا أمنع إنشاء كائن من هذا الكلاس، لأنه يحتوي دوالاً ثابتة فقط.
     */
    private DatabaseConnection() {
        // لا شيء هنا
    }

    /**
     * أنا أفتح اتصالاً جديداً بقاعدة البيانات وأعيده لمن يطلبه.
     * يجب على من يستدعي هذه الدالة أن يغلق الاتصال بعد الانتهاء، ويفضّل استخدام try-with-resources.
     *
     * @return اتصال مفتوح بقاعدة البيانات
     * @throws SQLException إذا تعذّر فتح الاتصال
     */
    public static Connection getConnection() throws SQLException {
        // أنا أطلب من JDBC فتح الاتصال باستخدام المسار المحدد
        return DriverManager.getConnection(URL);
    }
}
