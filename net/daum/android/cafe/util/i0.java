package net.daum.android.cafe.util;

public abstract class i0 {
    public static int parseInt(String s) {
        return i0.parseInt(s, 0);
    }

    public static int parseInt(String s, int v) {
        try {
            return Integer.parseInt(s);
        }
        catch(NumberFormatException unused_ex) {
            return v;
        }
    }
}

