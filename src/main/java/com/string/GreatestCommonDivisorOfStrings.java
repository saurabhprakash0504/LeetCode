package com.string;

public class GreatestCommonDivisorOfStrings {

    public static void main(String[] args) {
        System.out.println(gcdOfStrings("ABCABC", "ABC"));
    }

    public static String gcdOfStrings(String str1, String str2) {
        for (int len = Integer.min(str1.length(), str2.length()); len >= 1; len--) {
            if (str1.length() % len == 0 && str2.length() % len == 0) {
                int div1 = str1.length() / len;
                int div2 = str2.length() / len;
                String sub1 = str1.substring(0, len);
                StringBuffer sb1 = new StringBuffer();
                StringBuffer sb2 = new StringBuffer();
                for (int j = 1; j <= div1; j++) {
                    sb1.append(sub1);
                }
                for (int j = 1; j <= div2; j++) {
                    sb2.append(sub1);
                }

                if (sb1.toString().equals(str1) && sb2.toString().equals(str2)) {
                    return sub1;
                }
            }
        }
        return "";
    }
}
