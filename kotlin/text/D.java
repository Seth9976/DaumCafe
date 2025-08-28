package kotlin.text;

public class d extends c {
    public d() {
        super();
    }

    public static final char digitToChar(int v) {
        if(v < 0 || v >= 10) {
            throw new IllegalArgumentException("Int " + v + " is not a decimal digit");
        }
        return (char)(v + 0x30);
    }

    public static final char digitToChar(int v, int v1) {
        if(2 > v1 || v1 >= 37) {
            throw new IllegalArgumentException("Invalid radix: " + v1 + ". Valid radix values are in range 2..36");
        }
        if(v < 0 || v >= v1) {
            throw new IllegalArgumentException("Digit " + v + " does not represent a valid digit in radix " + v1);
        }
        return v >= 10 ? ((char)(((char)(v + 65)) - 10)) : ((char)(v + 0x30));
    }

    public static int digitToInt(char c) {
        int v = c.digitOf(c, 10);
        if(v < 0) {
            throw new IllegalArgumentException("Char " + c + " is not a decimal digit");
        }
        return v;
    }

    public static final int digitToInt(char c, int v) {
        Integer integer0 = d.digitToIntOrNull(c, v);
        if(integer0 == null) {
            throw new IllegalArgumentException("Char " + c + " is not a digit in the given radix=" + v);
        }
        return (int)integer0;
    }

    public static final Integer digitToIntOrNull(char c) {
        Integer integer0 = c.digitOf(c, 10);
        return integer0.intValue() >= 0 ? integer0 : null;
    }

    public static final Integer digitToIntOrNull(char c, int v) {
        c.checkRadix(v);
        Integer integer0 = c.digitOf(c, v);
        return integer0.intValue() >= 0 ? integer0 : null;
    }

    public static final boolean equals(char c, char c1, boolean z) {
        if(c == c1) {
            return true;
        }
        if(!z) {
            return false;
        }
        int v = Character.toUpperCase(c);
        int v1 = Character.toUpperCase(c1);
        return v == v1 || Character.toLowerCase(((char)v)) == Character.toLowerCase(((char)v1));
    }

    public static boolean equals$default(char c, char c1, boolean z, int v, Object object0) {
        if((v & 2) != 0) {
            z = false;
        }
        return d.equals(c, c1, z);
    }

    public static final boolean isSurrogate(char c) {
        return 0xD800 <= c && c < 0xE000;
    }

    public static String titlecase(char c) {
        return b0.titlecaseImpl(c);
    }
}

