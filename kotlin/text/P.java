package kotlin.text;

import kotlin.jvm.internal.A;

public abstract class p {
    public static final boolean access$isCaseSensitive(String s) {
        int v = 0;
        while(v < s.length()) {
            int v1 = s.charAt(v);
            if(A.compare(v1, 0x80) < 0 && !Character.isLetter(((char)v1))) {
                ++v;
                continue;
            }
            return true;
        }
        return false;
    }
}

