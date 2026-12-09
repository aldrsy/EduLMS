package com.mycompany.edulms10.model;

/**
 * لغرض تمثيل الطالب، وهو المستخدم الذي يسجّل في الكورسات ويشاهد الدروس.
 * لغرض إعادة استخدام الخصائص المشتركة، فهو يرث من الكلاس المجرد User.
 */
public class Student extends User {

    /**
     * لغرض إنشاء طالب فارغ، مثلاً عند قراءته من قاعدة البيانات خطوة بخطوة.
     */
    public Student() {
        super();
    }

    /**
     * لغرض إنشاء طالب جاهز ببياناته كاملة.
     */
    public Student(int id, String username, String email, String passwordHash) {
        super(id, username, email, passwordHash);
    }

    /**
     * لغرض تحديد دور الطالب، وهو STUDENT دائماً.
     */
    @Override
    public String getRole() {
        return "STUDENT";
    }

    /**
     * لغرض تحديد الصفحة التي تُعرض للطالب بعد الدخول، وهي صفحة كورساته.
     */
    @Override
    public String getDashboardUrl() {
        return "mycourses.jsp";
    }
}