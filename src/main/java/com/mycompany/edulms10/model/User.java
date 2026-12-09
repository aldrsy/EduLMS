package com.mycompany.edulms10.model;

import com.mycompany.edulms10.util.PasswordUtil;

/**
 * الكلاس المجرد الذي يمثل أي مستخدم في النظام.
 * لغرض وضع الخصائص المشتركة بين الطالب والمعلم والمدير في مكان واحد، وتجنب تكرارها.
 */
public abstract class User implements Authenticatable {

    // لغرض تخزين رقم المستخدم كما هو في قاعدة البيانات
    private int id;
    // لغرض تخزين اسم المستخدم الذي يظهر في الواجهة
    private String username;
    // لغرض تخزين البريد الإلكتروني الذي يُستخدم لتسجيل الدخول
    private String email;
    // لغرض تخزين بصمة كلمة المرور بدلاً من النص الأصلي
    private String passwordHash;

    /**
     * لغرض إنشاء مستخدم فارغ، مثلاً عند قراءة البيانات من قاعدة البيانات خطوة بخطوة.
     */
    public User() {
    }

    /**
     * لغرض إنشاء مستخدم جاهز ببياناته كاملة.
     */
    public User(int id, String username, String email, String passwordHash) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.passwordHash = passwordHash;
    }

    /** لغرض قراءة رقم المستخدم. */
    public int getId() { return id; }
    /** لغرض تعديل رقم المستخدم. */
    public void setId(int id) { this.id = id; }

    /** لغرض قراءة اسم المستخدم. */
    public String getUsername() { return username; }
    /** لغرض تعديل اسم المستخدم. */
    public void setUsername(String username) { this.username = username; }

    /** لغرض قراءة البريد الإلكتروني. */
    public String getEmail() { return email; }
    /** لغرض تعديل البريد الإلكتروني. */
    public void setEmail(String email) { this.email = email; }

    /** لغرض قراءة بصمة كلمة المرور. */
    public String getPasswordHash() { return passwordHash; }
    /** لغرض تعديل بصمة كلمة المرور. */
    public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }

    /**
     * لغرض تحديد دور المستخدم، وتعرّفه كل فئة فرعية بطريقتها الخاصة.
     *
     * @return اسم الدور مثل STUDENT أو TEACHER أو ADMIN
     */
    public abstract String getRole();

    /**
     * لغرض تحديد الصفحة الرئيسية التي تُعرض بعد الدخول، وتختلف لكل دور.
     *
     * @return مسار الصفحة الرئيسية للمستخدم
     */
    public abstract String getDashboardUrl();

    /**
     * لغرض التحقق من كلمة المرور، بمقارنة بصمتها بالبصمة المخزنة.
     */
    @Override
    public boolean verifyPassword(String rawPassword) {
        // لغرض رفض التحقق إذا لم تكن البصمة المخزنة موجودة
        if (passwordHash == null) {
            return false;
        }
        // لغرض مقارنة البصمة المخزنة ببصمة كلمة المرور المدخلة
        return passwordHash.equals(PasswordUtil.hash(rawPassword));
    }
}