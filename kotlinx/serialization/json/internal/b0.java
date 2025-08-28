package kotlinx.serialization.json.internal;

import kotlin.jvm.internal.A;
import kotlin.text.N;

public abstract class b0 {
    public static final String[] a;
    public static final byte[] b;

    static {
        String[] arr_s = new String[93];
        for(int v1 = 0; v1 < 0x20; ++v1) {
            arr_s[v1] = "\\u" + b0.a(v1 >> 12) + b0.a(v1 >> 8) + b0.a(v1 >> 4) + b0.a(v1);
        }
        arr_s[34] = "\\\"";
        arr_s[92] = "\\\\";
        arr_s[9] = "\\t";
        arr_s[8] = "\\b";
        arr_s[10] = "\\n";
        arr_s[13] = "\\r";
        arr_s[12] = "\\f";
        b0.a = arr_s;
        byte[] arr_b = new byte[93];
        for(int v = 0; v < 0x20; ++v) {
            arr_b[v] = 1;
        }
        arr_b[34] = 34;
        arr_b[92] = 92;
        arr_b[9] = 0x74;
        arr_b[8] = 98;
        arr_b[10] = 110;
        arr_b[13] = 0x72;
        arr_b[12] = 102;
        b0.b = arr_b;
    }

    public static final char a(int v) {
        return (v & 15) >= 10 ? ((char)((v & 15) + 87)) : ((char)((v & 15) + 0x30));
    }

    public static final byte[] getESCAPE_MARKERS() {
        return b0.b;
    }

    public static final String[] getESCAPE_STRINGS() {
        return b0.a;
    }

    public static final void printQuoted(StringBuilder stringBuilder0, String s) {
        A.checkNotNullParameter(stringBuilder0, "<this>");
        A.checkNotNullParameter(s, "value");
        stringBuilder0.append('\"');
        int v = s.length();
        int v2 = 0;
        for(int v1 = 0; v1 < v; ++v1) {
            int v3 = s.charAt(v1);
            String[] arr_s = b0.a;
            if(v3 < arr_s.length && arr_s[v3] != null) {
                stringBuilder0.append(s, v2, v1);
                stringBuilder0.append(arr_s[v3]);
                v2 = v1 + 1;
            }
        }
        if(v2 == 0) {
            stringBuilder0.append(s);
        }
        else {
            stringBuilder0.append(s, v2, s.length());
        }
        stringBuilder0.append('\"');
    }

    public static final Boolean toBooleanStrictOrNull(String s) {
        A.checkNotNullParameter(s, "<this>");
        if(N.equals(s, "true", true)) {
            return true;
        }
        return N.equals(s, "false", true) ? false : null;
    }
}

