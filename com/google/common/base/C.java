package com.google.common.base;

public abstract class c {
    public static final byte ACK = 6;
    public static final byte BEL = 7;
    public static final byte BS = 8;
    public static final byte CAN = 24;
    public static final byte CR = 13;
    public static final byte DC1 = 17;
    public static final byte DC2 = 18;
    public static final byte DC3 = 19;
    public static final byte DC4 = 20;
    public static final byte DEL = 0x7F;
    public static final byte DLE = 16;
    public static final byte EM = 25;
    public static final byte ENQ = 5;
    public static final byte EOT = 4;
    public static final byte ESC = 27;
    public static final byte ETB = 23;
    public static final byte ETX = 3;
    public static final byte FF = 12;
    public static final byte FS = 28;
    public static final byte GS = 29;
    public static final byte HT = 9;
    public static final byte LF = 10;
    public static final char MAX = '\u007F';
    public static final char MIN = '\u0000';
    public static final byte NAK = 21;
    public static final byte NL = 10;
    public static final byte NUL = 0;
    public static final byte RS = 30;
    public static final byte SI = 15;
    public static final byte SO = 14;
    public static final byte SOH = 1;
    public static final byte SP = 0x20;
    public static final byte SPACE = 0x20;
    public static final byte STX = 2;
    public static final byte SUB = 26;
    public static final byte SYN = 22;
    public static final byte US = 0x1F;
    public static final byte VT = 11;
    public static final byte XOFF = 19;
    public static final byte XON = 17;

    public static boolean equalsIgnoreCase(CharSequence charSequence0, CharSequence charSequence1) {
        int v = charSequence0.length();
        if(charSequence0 == charSequence1) {
            return true;
        }
        if(v != charSequence1.length()) {
            return false;
        }
        for(int v1 = 0; v1 < v; ++v1) {
            int v2 = charSequence0.charAt(v1);
            int v3 = charSequence1.charAt(v1);
            if(v2 != v3) {
                int v4 = (char)((v2 | 0x20) - 97);
                if(v4 >= 26 || v4 != ((char)((v3 | 0x20) - 97))) {
                    return false;
                }
            }
        }
        return true;
    }

    public static boolean isLowerCase(char c) {
        return c >= 97 && c <= 0x7A;
    }

    public static boolean isUpperCase(char c) {
        return c >= 65 && c <= 90;
    }

    // 去混淆评级： 低(20)
    public static char toLowerCase(char c) {
        return c.isUpperCase(c) ? ((char)(c ^ 0x20)) : c;
    }

    public static String toLowerCase(CharSequence charSequence0) {
        if(charSequence0 instanceof String) {
            return c.toLowerCase(((String)charSequence0));
        }
        int v = charSequence0.length();
        char[] arr_c = new char[v];
        for(int v1 = 0; v1 < v; ++v1) {
            arr_c[v1] = c.toLowerCase(charSequence0.charAt(v1));
        }
        return String.valueOf(arr_c);
    }

    public static String toLowerCase(String s) {
        int v = s.length();
        for(int v1 = 0; v1 < v; ++v1) {
            if(c.isUpperCase(s.charAt(v1))) {
                char[] arr_c = s.toCharArray();
                while(v1 < v) {
                    int v2 = arr_c[v1];
                    if(c.isUpperCase(((char)v2))) {
                        arr_c[v1] = (char)(v2 ^ 0x20);
                    }
                    ++v1;
                }
                return String.valueOf(arr_c);
            }
        }
        return s;
    }

    // 去混淆评级： 低(20)
    public static char toUpperCase(char c) {
        return c.isLowerCase(c) ? ((char)(c ^ 0x20)) : c;
    }

    public static String toUpperCase(CharSequence charSequence0) {
        if(charSequence0 instanceof String) {
            return c.toUpperCase(((String)charSequence0));
        }
        int v = charSequence0.length();
        char[] arr_c = new char[v];
        for(int v1 = 0; v1 < v; ++v1) {
            arr_c[v1] = c.toUpperCase(charSequence0.charAt(v1));
        }
        return String.valueOf(arr_c);
    }

    public static String toUpperCase(String s) {
        int v = s.length();
        for(int v1 = 0; v1 < v; ++v1) {
            if(c.isLowerCase(s.charAt(v1))) {
                char[] arr_c = s.toCharArray();
                while(v1 < v) {
                    int v2 = arr_c[v1];
                    if(c.isLowerCase(((char)v2))) {
                        arr_c[v1] = (char)(v2 ^ 0x20);
                    }
                    ++v1;
                }
                return String.valueOf(arr_c);
            }
        }
        return s;
    }

    public static String truncate(CharSequence charSequence0, int v, String s) {
        j0.checkNotNull(charSequence0);
        int v1 = v - s.length();
        j0.checkArgument(v1 >= 0, "maxLength (%s) must be >= length of the truncation indicator (%s)", v, s.length());
        if(charSequence0.length() <= v) {
            charSequence0 = charSequence0.toString();
            if(((String)charSequence0).length() <= v) {
                return charSequence0;
            }
        }
        StringBuilder stringBuilder0 = new StringBuilder(v);
        stringBuilder0.append(charSequence0, 0, v1);
        stringBuilder0.append(s);
        return stringBuilder0.toString();
    }
}

