package okhttp3;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class a0 {
    public a0(s s0) {
        super();
    }

    public static final int access$parsePort(a0 a00, String s, int v, int v1) {
        a00.getClass();
        try {
            int v2 = Integer.parseInt(c0.canonicalize$okhttp$default(d0.Companion, s, v, v1, "", false, false, false, false, null, 0xF8, null));
            if(1 <= v2 && v2 < 0x10000) {
                return v2;
            }
        }
        catch(NumberFormatException unused_ex) {
        }
        return -1;
    }

    public static final int access$portColonOffset(a0 a00, String s, int v, int v1) {
        a00.getClass();
        while(v < v1) {
            int v2 = s.charAt(v);
            if(v2 == 91) {
                do {
                    ++v;
                }
                while(v < v1 && s.charAt(v) != 93);
            }
            else if(v2 == 58) {
                return v;
            }
            ++v;
        }
        return v1;
    }

    public static final int access$schemeDelimiterOffset(a0 a00, String s, int v, int v1) {
        a00.getClass();
        if(v1 - v >= 2) {
            int v2 = s.charAt(v);
            if(A.compare(v2, 97) >= 0 && A.compare(v2, 0x7A) <= 0 || A.compare(v2, 65) >= 0 && A.compare(v2, 90) <= 0) {
                while(true) {
                    ++v;
                    if(v >= v1) {
                        break;
                    }
                    int v3 = s.charAt(v);
                    if((97 > v3 || v3 >= 0x7B) && (65 > v3 || v3 >= 91) && (0x30 > v3 || v3 >= 58)) {
                        switch(v3) {
                            case 43: 
                            case 45: 
                            case 46: {
                                break;
                            }
                            case 58: {
                                return v;
                            }
                            default: {
                                return -1;
                            }
                        }
                    }
                }
            }
        }
        return -1;
    }

    public static final int access$slashCount(a0 a00, String s, int v, int v1) {
        a00.getClass();
        int v2 = 0;
        while(v < v1) {
            switch(s.charAt(v)) {
                case 0x2F: 
                case 92: {
                    ++v2;
                    ++v;
                    continue;
                }
                default: {
                    return v2;
                }
            }
        }
        return v2;
    }
}

