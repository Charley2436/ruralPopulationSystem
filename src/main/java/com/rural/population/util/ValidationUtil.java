// ValidationUtil.java
package com.rural.population.util;

import java.util.regex.Pattern;

public class ValidationUtil {

    // 验证手机号
    public static boolean isValidPhone(String phone) {
        if (phone == null || phone.trim().isEmpty()) {
            return false;
        }
        String regex = "^1[3-9]\\d{9}$";
        return Pattern.matches(regex, phone.trim());
    }

    // 验证身份证号（简单验证）
    public static boolean isValidIdCard(String idCard) {
        if (idCard == null || idCard.trim().isEmpty()) {
            return false;
        }
        String regex = "^[1-9]\\d{5}(18|19|20)\\d{2}((0[1-9])|(1[0-2]))(([0-2][1-9])|10|20|30|31)\\d{3}[0-9Xx]$";
        return Pattern.matches(regex, idCard.trim());
    }

    // 验证姓名（中文姓名，2-10个汉字）
    public static boolean isValidName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return false;
        }
        String regex = "^[\u4e00-\u9fa5]{2,10}$";
        return Pattern.matches(regex, name.trim());
    }

    // 验证性别
    public static boolean isValidGender(String gender) {
        return "男".equals(gender) || "女".equals(gender);
    }

    // 验证数字是否为正数
    public static boolean isValidPositiveNumber(String numStr) {
        if (numStr == null || numStr.trim().isEmpty()) {
            return false;
        }
        try {
            double num = Double.parseDouble(numStr.trim());
            return num > 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    // 验证整数是否在范围内
    public static boolean isValidIntegerInRange(String intStr, int min, int max) {
        if (intStr == null || intStr.trim().isEmpty()) {
            return false;
        }
        try {
            int num = Integer.parseInt(intStr.trim());
            return num >= min && num <= max;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    // 验证非空字符串
    public static boolean isNotEmpty(String str) {
        return str != null && !str.trim().isEmpty();
    }

    // 验证邮箱
    public static boolean isValidEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            return false;
        }
        String regex = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";
        return Pattern.matches(regex, email.trim());
    }
}