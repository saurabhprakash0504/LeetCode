package com.string;

public class ReverseWordsInAString {

    public static void main(String[] args) {
        System.out.println(reverseWords("the sky is blue"));
    }

    public static String reverseWords(String s) {
        s = s.trim();
        StringBuffer sb = new StringBuffer();
        StringBuffer temp = new StringBuffer();
        for (int i = s.length() - 1; i >= 0; ) {
            char c = s.charAt(i);

            if (c == ' ') {
                i--;
                while (s.charAt(i) == ' ') {
                    i--;
                }
                sb.append(temp);
                sb.append(' ');
                temp = new StringBuffer();
            } else {
                temp.insert(0, c);
                i--;
            }
        }
        sb.append(temp);
        return sb.toString();
    }
}
