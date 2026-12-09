package com.mycompany.edulms10.model;

/**
 * لغرض تمثيل الكورس، وهو المادة التي ينشئها المعلم ويسجّل فيها الطلاب.
 */
public class Course {

    // لغرض تخزين رقم الكورس كما هو في قاعدة البيانات
    private int id;
    // لغرض تخزين عنوان الكورس الذي يظهر للطلاب
    private String title;
    // لغرض تخزين وصف يوضح محتوى الكورس
    private String description;
    // لغرض تخزين مسار صورة الكورس
    private String imagePath;
    // لغرض ربط الكورس بالمعلم الذي أنشأه
    private Teacher teacher;

    /**
     * لغرض إنشاء كورس فارغ، مثلاً عند قراءته من قاعدة البيانات خطوة بخطوة.
     */
    public Course() {
    }

    /**
     * لغرض إنشاء كورس جاهز ببياناته كاملة.
     */
    public Course(int id, String title, String description, String imagePath, Teacher teacher) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.imagePath = imagePath;
        this.teacher = teacher;
    }

    /** لغرض قراءة رقم الكورس. */
    public int getId() { return id; }
    /** لغرض تعديل رقم الكورس. */
    public void setId(int id) { this.id = id; }

    /** لغرض قراءة عنوان الكورس. */
    public String getTitle() { return title; }
    /** لغرض تعديل عنوان الكورس. */
    public void setTitle(String title) { this.title = title; }

    /** لغرض قراءة وصف الكورس. */
    public String getDescription() { return description; }
    /** لغرض تعديل وصف الكورس. */
    public void setDescription(String description) { this.description = description; }

    /** لغرض قراءة مسار صورة الكورس. */
    public String getImagePath() { return imagePath; }
    /** لغرض تعديل مسار صورة الكورس. */
    public void setImagePath(String imagePath) { this.imagePath = imagePath; }

    /** لغرض قراءة المعلم الذي أنشأ الكورس. */
    public Teacher getTeacher() { return teacher; }
    /** لغرض تعديل المعلم المرتبط بالكورس. */
    public void setTeacher(Teacher teacher) { this.teacher = teacher; }
}