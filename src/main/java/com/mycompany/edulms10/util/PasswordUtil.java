package com.mycompany.edulms10.util;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/**
 * أداة تشفير كلمات المرور.
 * لغرض حماية كلمات المرور، فلا يُخزَّن النص الأصلي في قاعدة البيانات أبداً.
 */
public final class PasswordUtil {

    private PasswordUtil() {
        // لغرض منع إنشاء كائن من هذا الكلاس، لأنه يحتوي دوالاً ثابتة فقط
    }

    /**
     * لغرض تحويل كلمة المرور إلى بصمة SHA-256 ثابتة.
     *
     * @param raw كلمة المرور الأصلية
     * @return البصمة بصيغة نصية سداسية عشرية
     */
    public static String hash(String raw) {
        try {
            // لغرض اختيار خوارزمية التشفير SHA-256
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            // لغرض حساب البصمة من بايتات النص بترميز UTF-8
            byte[] digest = md.digest(raw.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            // لغرض تحويل كل بايت إلى رقمين سداسيين عشريين ليصبح نصاً قابلاً للتخزين
            for (byte b : digest) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            // لغرض الإبلاغ بوضوح إذا كانت الخوارزمية غير متاحة في بيئة التشغيل
            throw new IllegalStateException("خوارزمية SHA-256 غير متاحة", e);
        }
    }
}