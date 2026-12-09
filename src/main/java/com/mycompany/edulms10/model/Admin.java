package com.mycompany.edulms10.model;

/**
 * لغرض تمثيل المدير، وهو المستخدم الذي يدير حسابات الطلاب والمعلمين.
 * لغرض إعادة استخدام الخصائص المشتركة، فهو يرث من الكلاس المجرد User.
 */
public class Admin extends User {

    /**
     * لغرض إنشاء مدير فارغ، مثلاً عند قراءته من قاعدة البيانات خطوة بخطوة.
     */
    public Admin() {
        super();
    }

    /**
     * لغرض إنشاء مدير جاهز ببياناته كاملة.
     */
    public Admin(int id, String username, String email, String passwordHash) {
        super(id, username, email, passwordHash);
    }

    /**
     * لغرض تحديد دور المدير، وهو ADMIN دائماً.
     */
    @Override
    public String getRole() {
        return "ADMIN";
    }

    /**
     * لغرض تحديد الصفحة التي تُعرض للمدير بعد الدخول، وهي صفحة إدارة المستخدمين.
     */
    @Override
    public String getDashboardUrl() {
        return "admin/users.jsp";
    }
}