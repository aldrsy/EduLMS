package com.mycompany.edulms10.model;

/**
 * لغرض تمثيل المعلم، وهو المستخدم الذي ينشئ الكورسات ويديرها.
 * لغرض إعادة استخدام الخصائص المشتركة، فهو يرث من الكلاس المجرد User.
 */
public class Teacher extends User {

    /**
     * لغرض إنشاء معلم فارغ، مثلاً عند قراءته من قاعدة البيانات خطوة بخطوة.
     */
    public Teacher() {
        super();
    }

    /**
     * لغرض إنشاء معلم جاهز ببياناته كاملة.
     */
    public Teacher(int id, String username, String email, String passwordHash) {
        super(id, username, email, passwordHash);
    }

    /**
     * لغرض تحديد دور المعلم، وهو TEACHER دائماً.
     */
    @Override
    public String getRole() {
        return "TEACHER";
    }

    /**
     * لغرض تحديد الصفحة التي تُعرض للمعلم بعد الدخول، وهي لوحة التحكم الخاصة به.
     */
    @Override
    public String getDashboardUrl() {
        return "teacher/dashboard.jsp";
    }
}