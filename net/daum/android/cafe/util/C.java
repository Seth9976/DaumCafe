package net.daum.android.cafe.util;

public abstract class c {
    public static final char[] a;

    static {
        c.a = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    }

    public static int a(char c, int v) {
        int v1 = Character.digit(c, 16);
        if(v1 == -1) {
            throw new IllegalArgumentException("Illegal hexadecimal character " + c + " at index " + v);
        }
        return v1;
    }
}

