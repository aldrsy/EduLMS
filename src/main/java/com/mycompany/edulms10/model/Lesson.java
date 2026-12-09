package com.mycompany.edulms10.model;

/**
 * لغرض تمثيل الدرس، وهو فيديو تعليمي ينتمي إلى كورس معين.
 */
public class Lesson {

    // لغرض تخزين رقم الدرس كما هو في قاعدة البياناتb
    private int id;
    // لغرض تخزين عنوان الدرس الذي يظهر للطالب
    private String title;
    // لغرض تخزين رابط فيديو الدرس
    private String videoUrl;
    // لغرض ربط الدرس بالكورس الذي ينتمي إليه
    private Course course;

    /**
     * لغرض إنشاء درس فارغ، مثلاً عند قراءته من قاعدة البيانات خطوة بخطوة.
     */
    public Lesson() {
    }

    /**
     * لغرض إنشاء درس جاهز ببياناته كاملة.
     */
    public Lesson(int id, String title, String videoUrl, Course course) {
        this.id = id;
        this.title = title;
        this.videoUrl = videoUrl;
        this.course = course;
    }

    /** لغرض قراءة رقم الدرس. */
    public int getId() { return id; }
    /** لغرض تعديل رقم الدرس. */
    public void setId(int id) { this.id = id; }

    /** لغرض قراءة عنوان الدرس. */
    public String getTitle() { return title; }
    /** لغرض تعديل عنوان الدرس. */
    public void setTitle(String title) { this.title = title; }

    /** لغرض قراءة رابط فيديو الدرس. */
    public String getVideoUrl() { return videoUrl; }
    /** لغرض تعديل رابط فيديو الدرس. */
    public void setVideoUrl(String videoUrl) { this.videoUrl = videoUrl; }

    /** لغرض قراءة الكورس الذي ينتمي إليه الدرس. */
    public Course getCourse() { return course; }
    /** لغرض تعديل الكورس المرتبط بالدرس. */
    public void setCourse(Course course) { this.course = course; }
}