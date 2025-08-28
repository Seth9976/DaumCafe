package kotlin.uuid;

import kotlin.collections.b0;
import kotlin.jvm.internal.A;
import kotlin.text.i;

public class d extends c {
    public d() {
        super();
    }

    public static final String access$truncateForErrorMessage(String s, int v) {
        if(s.length() > v) {
            A.checkNotNull(s, "null cannot be cast to non-null type java.lang.String");
            String s1 = s.substring(0, v);
            A.checkNotNullExpressionValue(s1, "substring(...)");
            return s1 + "...";
        }
        return s;
    }

    public static final String access$truncateForErrorMessage(byte[] arr_b, int v) {
        return b0.joinToString$default(arr_b, null, "[", "]", v, null, null, 49, null);
    }

    public static final void checkHyphenAt(String s, int v) {
        A.checkNotNullParameter(s, "<this>");
        if(s.charAt(v) == 45) {
            return;
        }
        StringBuilder stringBuilder0 = net.daum.android.cafe.widget.errorlayout.d.f(v, "Expected \'-\' (hyphen) at index ", ", but was \'");
        stringBuilder0.append(s.charAt(v));
        stringBuilder0.append('\'');
        throw new IllegalArgumentException(stringBuilder0.toString().toString());
    }

    public static final void formatBytesIntoCommonImpl(long v, byte[] arr_b, int v1, int v2, int v3) {
        A.checkNotNullParameter(arr_b, "dst");
        int v4 = 7 - v2;
        if(8 - v3 <= v4) {
            while(true) {
                int v5 = i.getBYTE_TO_LOWER_CASE_HEX_DIGITS()[((int)(v >> (v4 << 3) & 0xFFL))];
                int v6 = v1 + 1;
                arr_b[v1] = (byte)(v5 >> 8);
                v1 += 2;
                arr_b[v6] = (byte)v5;
                if(v4 == 8 - v3) {
                    break;
                }
                --v4;
            }
        }
    }

    public static final long getLongAtCommonImpl(byte[] arr_b, int v) {
        A.checkNotNullParameter(arr_b, "<this>");
        return ((long)arr_b[v + 7]) & 0xFFL | ((((long)arr_b[v]) & 0xFFL) << 56 | (((long)arr_b[v + 1]) & 0xFFL) << 0x30 | (((long)arr_b[v + 2]) & 0xFFL) << 40 | (((long)arr_b[v + 3]) & 0xFFL) << 0x20 | (((long)arr_b[v + 4]) & 0xFFL) << 24 | (((long)arr_b[v + 5]) & 0xFFL) << 16 | (((long)arr_b[v + 6]) & 0xFFL) << 8);
    }

    public static final void setLongAtCommonImpl(byte[] arr_b, int v, long v1) {
        A.checkNotNullParameter(arr_b, "<this>");
        int v2 = 7;
        while(-1 < v2) {
            arr_b[v] = (byte)(((int)(v1 >> (v2 << 3))));
            --v2;
            ++v;
        }
    }

    public static final Uuid uuidFromRandomBytes(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "randomBytes");
        byte b = (byte)(arr_b[6] & 15);
        arr_b[6] = b;
        arr_b[6] = (byte)(b | 0x40);
        byte b1 = (byte)(arr_b[8] & 0x3F);
        arr_b[8] = b1;
        arr_b[8] = (byte)(b1 | 0x80);
        return Uuid.Companion.fromByteArray(arr_b);
    }

    public static final Uuid uuidParseHexCommonImpl(String s) {
        A.checkNotNullParameter(s, "hexString");
        long v = i.hexToLong$default(s, 0, 16, null, 4, null);
        long v1 = i.hexToLong$default(s, 16, 0x20, null, 4, null);
        return Uuid.Companion.fromLongs(v, v1);
    }

    public static final Uuid uuidParseHexDashCommonImpl(String s) {
        A.checkNotNullParameter(s, "hexDashString");
        long v = i.hexToLong$default(s, 0, 8, null, 4, null);
        d.checkHyphenAt(s, 8);
        long v1 = i.hexToLong$default(s, 9, 13, null, 4, null);
        d.checkHyphenAt(s, 13);
        long v2 = i.hexToLong$default(s, 14, 18, null, 4, null);
        d.checkHyphenAt(s, 18);
        long v3 = i.hexToLong$default(s, 19, 23, null, 4, null);
        d.checkHyphenAt(s, 23);
        long v4 = i.hexToLong$default(s, 24, 36, null, 4, null);
        return Uuid.Companion.fromLongs(v << 0x20 | v1 << 16 | v2, v3 << 0x30 | v4);
    }
}

