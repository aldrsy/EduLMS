package com.mycompany.edulms10.model;

/**
 * واجهة تحدد عقد التحقق من كلمة المرور.
 * لغرض فصل طريقة التحقق عن الكلاس الذي يطبّقها، لتتمكن كلاسات مختلفة من تطبيقها.
 */
public interface Authenticatable {

    /**
     * لغرض التحقق من أن كلمة المرور المدخلة تطابق كلمة المرور المخزنة.
     *
     * @param rawPassword كلمة المرور كما كتبها المستخدم
     * @return true إذا تطابقت
     */
    boolean verifyPassword(String rawPassword);
}