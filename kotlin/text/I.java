package kotlin.text;

import Z7.B;
import androidx.compose.ui.contentcapture.a;
import java.util.Arrays;
import kotlin.D;
import kotlin.collections.G;
import kotlin.collections.g;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.widget.errorlayout.d;

public abstract class i {
    public static final int[] a;
    public static final int[] b;
    public static final int[] c;
    public static final long[] d;

    static {
        int[] arr_v = new int[0x100];
        int v = 0;
        for(int v1 = 0; v1 < 0x100; ++v1) {
            arr_v[v1] = "0123456789abcdef".charAt(v1 & 15) | "0123456789abcdef".charAt(v1 >> 4) << 8;
        }
        i.a = arr_v;
        int[] arr_v1 = new int[0x100];
        for(int v2 = 0; v2 < 0x100; ++v2) {
            arr_v1[v2] = "0123456789ABCDEF".charAt(v2 & 15) | "0123456789ABCDEF".charAt(v2 >> 4) << 8;
        }
        i.b = arr_v1;
        int[] arr_v2 = new int[0x100];
        for(int v3 = 0; v3 < 0x100; ++v3) {
            arr_v2[v3] = -1;
        }
        int v5 = 0;
        for(int v4 = 0; v5 < 16; ++v4) {
            arr_v2["0123456789abcdef".charAt(v5)] = v4;
            ++v5;
        }
        int v7 = 0;
        for(int v6 = 0; v7 < 16; ++v6) {
            arr_v2["0123456789ABCDEF".charAt(v7)] = v6;
            ++v7;
        }
        i.c = arr_v2;
        long[] arr_v3 = new long[0x100];
        for(int v8 = 0; v8 < 0x100; ++v8) {
            arr_v3[v8] = -1L;
        }
        int v10 = 0;
        for(int v9 = 0; v10 < 16; ++v9) {
            arr_v3["0123456789abcdef".charAt(v10)] = (long)v9;
            ++v10;
        }
        for(int v11 = 0; v < 16; ++v11) {
            arr_v3["0123456789ABCDEF".charAt(v)] = (long)v11;
            ++v;
        }
        i.d = arr_v3;
    }

    public static final long a(int v, int v1, long v2) {
        if(v <= 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        return (((long)v) - 1L) * ((long)v1) + v2 * ((long)v);
    }

    public static final int b(long v) {
        if(0L > v || v > 0x7FFFFFFFL) {
            throw new IllegalArgumentException("The resulting string length is too big: " + D.toString-impl(v));
        }
        return (int)v;
    }

    public static final void c(int v, int v1, int v2, String s) {
        int v3 = v1 - v;
        if(v3 >= 1) {
            if(v3 > v2) {
                int v4 = v3 + v - v2;
                while(v < v4) {
                    if(s.charAt(v) == 0x30) {
                        ++v;
                        continue;
                    }
                    StringBuilder stringBuilder0 = d.f(v, "Expected the hexadecimal digit \'0\' at index ", ", but was \'");
                    stringBuilder0.append(s.charAt(v));
                    stringBuilder0.append("\'.\nThe result won\'t fit the type being parsed.");
                    throw new NumberFormatException(stringBuilder0.toString());
                }
            }
            return;
        }
        i.k(s, v, "at least", v1, 1);
        throw null;
    }

    public static final void d(String s, int v, int v1, String s1, String s2, boolean z, int v2) {
        int v3 = 0;
        if(v1 - v - s1.length() > s2.length()) {
            if(s1.length() != 0) {
                int v4 = s1.length();
                int v5 = 0;
                while(v5 < v4) {
                    if(kotlin.text.d.equals(s1.charAt(v5), s.charAt(v + v5), z)) {
                        ++v5;
                        continue;
                    }
                    i.l(v, v1, s, s1, "prefix");
                    throw null;
                }
                v += s1.length();
            }
            int v6 = v1 - s2.length();
            if(s2.length() != 0) {
                int v7 = s2.length();
                while(v3 < v7) {
                    if(kotlin.text.d.equals(s2.charAt(v3), s.charAt(v6 + v3), z)) {
                        ++v3;
                        continue;
                    }
                    i.l(v6, v1, s, s2, "suffix");
                    throw null;
                }
            }
            i.c(v, v6, v2, s);
            return;
        }
        A.checkNotNull(s, "null cannot be cast to non-null type java.lang.String");
        String s3 = s.substring(v, v1);
        A.checkNotNullExpressionValue(s3, "substring(...)");
        StringBuilder stringBuilder0 = a.w("Expected a hexadecimal number with prefix \"", s1, "\" and suffix \"", s2, "\", but was ");
        stringBuilder0.append(s3);
        throw new NumberFormatException(stringBuilder0.toString());
    }

    public static final int e(byte[] arr_b, int v, int[] arr_v, char[] arr_c, int v1) {
        int v2 = arr_v[arr_b[v] & 0xFF];
        arr_c[v1] = (char)(v2 >> 8);
        arr_c[v1 + 1] = (char)(v2 & 0xFF);
        return v1 + 2;
    }

    public static final int f(String s, int v, int v1, o o0, int v2) {
        g.Companion.checkBoundsIndexes$kotlin_stdlib(v, v1, s.length());
        n n0 = o0.getNumber();
        if(n0.isDigitsOnly$kotlin_stdlib()) {
            i.c(v, v1, v2, s);
            return i.h(v, v1, s);
        }
        String s1 = n0.getPrefix();
        String s2 = n0.getSuffix();
        i.d(s, v, v1, s1, s2, n0.getIgnoreCase$kotlin_stdlib(), v2);
        return i.h(s1.length() + v, v1 - s2.length(), s);
    }

    public static final int formattedStringLength(int v, int v1, int v2, int v3, int v4, int v5, int v6) {
        if(v <= 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        int v7 = (v - 1) / v1;
        int v8 = (v1 - 1) / v2;
        int v9 = v % v1;
        if(v9 != 0) {
            v1 = v9;
        }
        int v10 = v8 * v7 + (v1 - 1) / v2;
        return i.b((((long)v5) + 2L + ((long)v6)) * ((long)v) + (((long)(v - 1 - v7 - v10)) * ((long)v4) + (((long)v10) * ((long)v3) + ((long)v7))));
    }

    public static final byte g(int v, String s) {
        int v1 = s.charAt(v);
        if(v1 >>> 8 == 0) {
            int[] arr_v = i.c;
            int v2 = arr_v[v1];
            if(v2 >= 0) {
                int v3 = s.charAt(v + 1);
                if(v3 >>> 8 == 0) {
                    int v4 = arr_v[v3];
                    if(v4 >= 0) {
                        return (byte)(v2 << 4 | v4);
                    }
                }
                i.j(v + 1, s);
                throw null;
            }
        }
        i.j(v, s);
        throw null;
    }

    public static final int[] getBYTE_TO_LOWER_CASE_HEX_DIGITS() {
        return i.a;
    }

    public static final int h(int v, int v1, String s) {
        int v2 = 0;
        while(v < v1) {
            int v3 = s.charAt(v);
            if(v3 >>> 8 == 0) {
                int v4 = i.c[v3];
                if(v4 < 0) {
                    i.j(v, s);
                    throw null;
                }
                v2 = v2 << 4 | v4;
                ++v;
                continue;
            }
            i.j(v, s);
            throw null;
        }
        return v2;
    }

    public static final byte hexToByte(String s, o o0) {
        A.checkNotNullParameter(s, "<this>");
        A.checkNotNullParameter(o0, "format");
        return (byte)i.f(s, 0, s.length(), o0, 2);
    }

    public static byte hexToByte$default(String s, o o0, int v, Object object0) {
        if((v & 1) != 0) {
            o0 = o.Companion.getDefault();
        }
        return i.hexToByte(s, o0);
    }

    public static final byte[] hexToByteArray(String s, o o0) {
        int v35;
        int v32;
        String s15;
        int v29;
        String s14;
        int v28;
        byte[] arr_b1;
        int v13;
        String s6;
        String s5;
        byte[] arr_b;
        A.checkNotNullParameter(s, "<this>");
        A.checkNotNullParameter(o0, "format");
        int v = s.length();
        int v1 = 0;
        g.Companion.checkBoundsIndexes$kotlin_stdlib(0, v, s.length());
        if(v == 0) {
            return new byte[0];
        }
        k k0 = o0.getBytes();
        if(k0.getNoLineAndGroupSeparator$kotlin_stdlib()) {
            if(k0.getShortByteSeparatorNoPrefixAndSuffix$kotlin_stdlib()) {
                int v2 = k0.getByteSeparator().length();
                if(v2 > 1) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                if(v2 != 0) {
                    if(v % 3 == 2) {
                        int v5 = v / 3 + 1;
                        arr_b = new byte[v5];
                        int v6 = k0.getByteSeparator().charAt(0);
                        arr_b[0] = i.g(0, s);
                        int v7 = 2;
                        int v8 = 1;
                        while(v8 < v5) {
                            if(s.charAt(v7) != v6) {
                                String s1 = k0.getByteSeparator();
                                boolean z = k0.getIgnoreCase$kotlin_stdlib();
                                if(s1.length() != 0) {
                                    int v9 = s1.length();
                                    while(v1 < v9) {
                                        if(kotlin.text.d.equals(s1.charAt(v1), s.charAt(v7 + v1), z)) {
                                            ++v1;
                                            continue;
                                        }
                                        i.l(v7, v, s, s1, "byte separator");
                                        throw null;
                                    }
                                }
                            }
                            arr_b[v8] = i.g(v7 + 1, s);
                            v7 += 3;
                            ++v8;
                            v1 = 0;
                        }
                    }
                    else {
                        arr_b = null;
                    }
                }
                else if((v & 1) == 0) {
                    arr_b = new byte[v >> 1];
                    int v4 = 0;
                    for(int v3 = 0; v3 < v >> 1; ++v3) {
                        arr_b[v3] = i.g(v4, s);
                        v4 += 2;
                    }
                }
                else {
                    arr_b = null;
                }
            }
            else {
                String s2 = k0.getBytePrefix();
                String s3 = k0.getByteSuffix();
                String s4 = k0.getByteSeparator();
                long v10 = (long)s4.length();
                long v11 = ((long)s2.length()) + 2L + ((long)s3.length()) + v10;
                int v12 = (int)((((long)v) + v10) / v11);
                if(((long)v12) * v11 - v10 == ((long)v)) {
                    boolean z1 = k0.getIgnoreCase$kotlin_stdlib();
                    arr_b1 = new byte[v12];
                    if(s2.length() == 0) {
                        s5 = s3;
                        s6 = s4;
                        v13 = 0;
                    }
                    else {
                        int v14 = s2.length();
                        int v15 = 0;
                        while(v15 < v14) {
                            if(kotlin.text.d.equals(s2.charAt(v15), s.charAt(v15), z1)) {
                                ++v15;
                                continue;
                            }
                            i.l(0, v, s, s2, "byte prefix");
                            throw null;
                        }
                        v13 = s2.length();
                        s5 = s3;
                        s6 = s4;
                    }
                    String s7 = s5 + s6 + s2;
                    int v16 = 0;
                    while(v16 < v12 - 1) {
                        arr_b1[v16] = i.g(v13, s);
                        v13 += 2;
                        if(s7.length() != 0) {
                            int v17 = s7.length();
                            int v18 = 0;
                            while(v18 < v17) {
                                if(kotlin.text.d.equals(s7.charAt(v18), s.charAt(v13 + v18), z1)) {
                                    ++v18;
                                    continue;
                                }
                                i.l(v13, v, s, s7, "byte suffix + byte separator + byte prefix");
                                throw null;
                            }
                            v13 = s7.length() + v13;
                        }
                        ++v16;
                    }
                    arr_b1[v12 - 1] = i.g(v13, s);
                    if(s5.length() != 0) {
                        int v19 = s5.length();
                        int v20 = 0;
                        while(v20 < v19) {
                            if(kotlin.text.d.equals(s5.charAt(v20), s.charAt(v13 + 2 + v20), z1)) {
                                ++v20;
                                continue;
                            }
                            i.l(v13 + 2, v, s, s5, "byte suffix");
                            throw null;
                        }
                    }
                }
                else {
                    arr_b1 = null;
                }
                arr_b = arr_b1;
            }
            if(arr_b != null) {
                return arr_b;
            }
        }
        int v21 = k0.getBytesPerLine();
        int v22 = k0.getBytesPerGroup();
        String s8 = k0.getBytePrefix();
        String s9 = k0.getByteSuffix();
        String s10 = k0.getByteSeparator();
        String s11 = k0.getGroupSeparator();
        boolean z2 = k0.getIgnoreCase$kotlin_stdlib();
        String s12 = s11;
        String s13 = s10;
        int v23 = i.parsedByteArrayMaxSize(v, v21, v22, s11.length(), s10.length(), s8.length(), s9.length());
        byte[] arr_b2 = new byte[v23];
        int v24 = 0;
        int v25 = 0;
        int v26 = 0;
        int v27 = 0;
        while(v24 < v) {
            if(v26 == v21) {
                switch(s.charAt(v24)) {
                    case 10: {
                        ++v24;
                        break;
                    }
                    case 13: {
                        v24 = v24 + 1 >= v || s.charAt(v24 + 1) != 10 ? v24 + 1 : v24 + 2;
                        break;
                    }
                    default: {
                        StringBuilder stringBuilder0 = d.f(v24, "Expected a new line at index ", ", but was ");
                        stringBuilder0.append(s.charAt(v24));
                        throw new NumberFormatException(stringBuilder0.toString());
                    }
                }
                v28 = v21;
                s14 = s13;
                v27 = 0;
                v29 = 0;
            }
            else if(v27 == v22) {
                if(s12.length() == 0) {
                    v29 = v26;
                    v28 = v21;
                    s15 = s12;
                }
                else {
                    int v30 = s12.length();
                    int v31 = 0;
                    while(v31 < v30) {
                        if(kotlin.text.d.equals(s12.charAt(v31), s.charAt(v24 + v31), z2)) {
                            ++v31;
                            continue;
                        }
                        i.l(v24, v, s, s12, "group separator");
                        throw null;
                    }
                    v29 = v26;
                    v28 = v21;
                    s15 = s12;
                    v24 += s15.length();
                }
                s12 = s15;
                s14 = s13;
                v27 = 0;
            }
            else {
                v29 = v26;
                v28 = v21;
                if(v27 == 0) {
                    s14 = s13;
                }
                else {
                    if(s13.length() == 0) {
                        s14 = s13;
                        v32 = v27;
                    }
                    else {
                        int v33 = s13.length();
                        int v34 = 0;
                        while(v34 < v33) {
                            if(kotlin.text.d.equals(s13.charAt(v34), s.charAt(v24 + v34), z2)) {
                                ++v34;
                                continue;
                            }
                            i.l(v24, v, s, s13, "byte separator");
                            throw null;
                        }
                        s14 = s13;
                        v32 = v27;
                        v24 += s14.length();
                    }
                    v27 = v32;
                }
            }
            if(s8.length() == 0) {
                s13 = s14;
                v35 = v27 + 1;
            }
            else {
                int v36 = s8.length();
                s13 = s14;
                int v37 = 0;
                while(v37 < v36) {
                    if(kotlin.text.d.equals(s8.charAt(v37), s.charAt(v24 + v37), z2)) {
                        ++v37;
                        continue;
                    }
                    i.l(v24, v, s, s8, "byte prefix");
                    throw null;
                }
                v35 = v27 + 1;
                v24 += s8.length();
            }
            if(v - 2 >= v24) {
                arr_b2[v25] = i.g(v24, s);
                v24 += 2;
                if(s9.length() != 0) {
                    int v38 = s9.length();
                    int v39 = 0;
                    while(v39 < v38) {
                        if(kotlin.text.d.equals(s9.charAt(v39), s.charAt(v24 + v39), z2)) {
                            ++v39;
                            continue;
                        }
                        i.l(v24, v, s, s9, "byte suffix");
                        throw null;
                    }
                    v24 = s9.length() + v24;
                }
                ++v25;
                v26 = v29 + 1;
                v27 = v35;
                v21 = v28;
                continue;
            }
            i.k(s, v24, "exactly", v, 2);
            throw null;
        }
        if(v25 == v23) {
            return arr_b2;
        }
        byte[] arr_b3 = Arrays.copyOf(arr_b2, v25);
        A.checkNotNullExpressionValue(arr_b3, "copyOf(...)");
        return arr_b3;
    }

    public static byte[] hexToByteArray$default(String s, o o0, int v, Object object0) {
        if((v & 1) != 0) {
            o0 = o.Companion.getDefault();
        }
        return i.hexToByteArray(s, o0);
    }

    public static final int hexToInt(String s, int v, int v1, o o0) {
        A.checkNotNullParameter(s, "<this>");
        A.checkNotNullParameter(o0, "format");
        return i.f(s, v, v1, o0, 8);
    }

    public static final int hexToInt(String s, o o0) {
        A.checkNotNullParameter(s, "<this>");
        A.checkNotNullParameter(o0, "format");
        return i.hexToInt(s, 0, s.length(), o0);
    }

    public static int hexToInt$default(String s, int v, int v1, o o0, int v2, Object object0) {
        if((v2 & 1) != 0) {
            v = 0;
        }
        if((v2 & 2) != 0) {
            v1 = s.length();
        }
        if((v2 & 4) != 0) {
            o0 = o.Companion.getDefault();
        }
        return i.hexToInt(s, v, v1, o0);
    }

    public static int hexToInt$default(String s, o o0, int v, Object object0) {
        if((v & 1) != 0) {
            o0 = o.Companion.getDefault();
        }
        return i.hexToInt(s, o0);
    }

    public static final long hexToLong(String s, int v, int v1, o o0) {
        A.checkNotNullParameter(s, "<this>");
        A.checkNotNullParameter(o0, "format");
        g.Companion.checkBoundsIndexes$kotlin_stdlib(v, v1, s.length());
        n n0 = o0.getNumber();
        if(n0.isDigitsOnly$kotlin_stdlib()) {
            i.c(v, v1, 16, s);
            return i.i(v, v1, s);
        }
        String s1 = n0.getPrefix();
        String s2 = n0.getSuffix();
        i.d(s, v, v1, s1, s2, n0.getIgnoreCase$kotlin_stdlib(), 16);
        return i.i(s1.length() + v, v1 - s2.length(), s);
    }

    public static final long hexToLong(String s, o o0) {
        A.checkNotNullParameter(s, "<this>");
        A.checkNotNullParameter(o0, "format");
        return i.hexToLong(s, 0, s.length(), o0);
    }

    public static long hexToLong$default(String s, int v, int v1, o o0, int v2, Object object0) {
        if((v2 & 1) != 0) {
            v = 0;
        }
        if((v2 & 2) != 0) {
            v1 = s.length();
        }
        if((v2 & 4) != 0) {
            o0 = o.Companion.getDefault();
        }
        return i.hexToLong(s, v, v1, o0);
    }

    public static long hexToLong$default(String s, o o0, int v, Object object0) {
        if((v & 1) != 0) {
            o0 = o.Companion.getDefault();
        }
        return i.hexToLong(s, o0);
    }

    public static final short hexToShort(String s, o o0) {
        A.checkNotNullParameter(s, "<this>");
        A.checkNotNullParameter(o0, "format");
        return (short)i.f(s, 0, s.length(), o0, 4);
    }

    public static short hexToShort$default(String s, o o0, int v, Object object0) {
        if((v & 1) != 0) {
            o0 = o.Companion.getDefault();
        }
        return i.hexToShort(s, o0);
    }

    public static final long i(int v, int v1, String s) {
        long v2 = 0L;
        while(v < v1) {
            int v3 = s.charAt(v);
            if(v3 >>> 8 == 0) {
                long v4 = i.d[v3];
                if(v4 < 0L) {
                    i.j(v, s);
                    throw null;
                }
                v2 = v2 << 4 | v4;
                ++v;
                continue;
            }
            i.j(v, s);
            throw null;
        }
        return v2;
    }

    public static final void j(int v, String s) {
        StringBuilder stringBuilder0 = d.f(v, "Expected a hexadecimal digit at index ", ", but was ");
        stringBuilder0.append(s.charAt(v));
        throw new NumberFormatException(stringBuilder0.toString());
    }

    public static final void k(String s, int v, String s1, int v1, int v2) {
        A.checkNotNull(s, "null cannot be cast to non-null type java.lang.String");
        String s2 = s.substring(v, v1);
        A.checkNotNullExpressionValue(s2, "substring(...)");
        throw new NumberFormatException("Expected " + s1 + ' ' + v2 + " hexadecimal digits at index " + v + ", but was \"" + s2 + "\" of length " + (v1 - v));
    }

    public static final void l(int v, int v1, String s, String s1, String s2) {
        A.checkNotNull(s, "null cannot be cast to non-null type java.lang.String");
        String s3 = s.substring(v, B.coerceAtMost(s1.length() + v, v1));
        A.checkNotNullExpressionValue(s3, "substring(...)");
        StringBuilder stringBuilder0 = a.w("Expected ", s2, " \"", s1, "\" at index ");
        stringBuilder0.append(v);
        stringBuilder0.append(", but was ");
        stringBuilder0.append(s3);
        throw new NumberFormatException(stringBuilder0.toString());
    }

    public static final int m(String s, char[] arr_c, int v) {
        int v1 = s.length();
        if(v1 != 0) {
            if(v1 != 1) {
                A.checkNotNull(s, "null cannot be cast to non-null type java.lang.String");
                return s.length() + v;
            }
            arr_c[v] = s.charAt(0);
        }
        return s.length() + v;
    }

    public static final String n(long v, n n0, String s, int v1) {
        int v2 = n0.getMinLength();
        int v3 = B.coerceAtLeast(v2 - (v1 >> 2), 0);
        String s1 = n0.getPrefix();
        String s2 = n0.getSuffix();
        boolean z = n0.getRemoveLeadingZeros();
        int v4 = i.b(((long)s1.length()) + ((long)v3) + ((long)(v1 >> 2)) + ((long)s2.length()));
        char[] arr_c = new char[v4];
        int v5 = i.m(s1, arr_c, 0);
        if(v3 > 0) {
            int v6 = v3 + v5;
            G.fill(arr_c, s.charAt(0), v5, v6);
            v5 = v6;
        }
        int v7 = v1;
        for(int v8 = 0; v8 < v1 >> 2; ++v8) {
            v7 -= 4;
            int v9 = (int)(v >> v7 & 15L);
            z = z && v9 == 0 && v7 >> 2 >= v2;
            if(!z) {
                arr_c[v5] = s.charAt(v9);
                ++v5;
            }
        }
        int v10 = i.m(s2, arr_c, v5);
        return v10 == v4 ? N.concatToString(arr_c) : N.concatToString$default(arr_c, 0, v10, 1, null);
    }

    public static final long o(int v, long v1, long v2) {
        return v1 <= 0L || v2 <= 0L ? 0L : (v1 + ((long)v)) / (v2 + ((long)v));
    }

    public static final int parsedByteArrayMaxSize(int v, int v1, int v2, int v3, int v4, int v5, int v6) {
        long v9;
        if(v <= 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        long v7 = ((long)v5) + 2L + ((long)v6);
        long v8 = i.a(v2, v4, v7);
        if(v1 <= v2) {
            v9 = i.a(v1, v4, v7);
        }
        else {
            v9 = i.a(v1 / v2, v3, v8);
            int v10 = v1 % v2;
            if(v10 != 0) {
                v9 = i.a(v10, v4, v7) + (v9 + ((long)v3));
            }
        }
        long v11 = i.o(1, ((long)v), v9);
        long v12 = ((long)v) - (v9 + 1L) * v11;
        long v13 = i.o(v3, v12, v8);
        long v14 = v12 - (v8 + ((long)v3)) * v13;
        long v15 = i.o(v4, v14, v7);
        return v14 - (v7 + ((long)v4)) * v15 <= 0L ? ((int)(v13 * ((long)v2) + v11 * ((long)v1) + v15)) : ((int)(v13 * ((long)v2) + v11 * ((long)v1) + v15 + 1L));
    }

    public static final String toHexString(byte b, o o0) {
        A.checkNotNullParameter(o0, "format");
        String s = o0.getUpperCase() ? "0123456789ABCDEF" : "0123456789abcdef";
        n n0 = o0.getNumber();
        if(n0.isDigitsOnlyAndNoPadding$kotlin_stdlib()) {
            char[] arr_c = {s.charAt(b >> 4 & 15), s.charAt(b & 15)};
            return n0.getRemoveLeadingZeros() ? N.concatToString$default(arr_c, B.coerceAtMost(Integer.numberOfLeadingZeros(b & 0xFF) - 24 >> 2, 1), 0, 2, null) : N.concatToString(arr_c);
        }
        return i.n(b, n0, s, 8);
    }

    public static final String toHexString(int v, o o0) {
        A.checkNotNullParameter(o0, "format");
        String s = o0.getUpperCase() ? "0123456789ABCDEF" : "0123456789abcdef";
        n n0 = o0.getNumber();
        if(n0.isDigitsOnlyAndNoPadding$kotlin_stdlib()) {
            char[] arr_c = {s.charAt(v >> 28 & 15), s.charAt(v >> 24 & 15), s.charAt(v >> 20 & 15), s.charAt(v >> 16 & 15), s.charAt(v >> 12 & 15), s.charAt(v >> 8 & 15), s.charAt(v >> 4 & 15), s.charAt(v & 15)};
            return n0.getRemoveLeadingZeros() ? N.concatToString$default(arr_c, B.coerceAtMost(Integer.numberOfLeadingZeros(v) >> 2, 7), 0, 2, null) : N.concatToString(arr_c);
        }
        return i.n(v, n0, s, 0x20);
    }

    public static final String toHexString(long v, o o0) {
        A.checkNotNullParameter(o0, "format");
        String s = o0.getUpperCase() ? "0123456789ABCDEF" : "0123456789abcdef";
        n n0 = o0.getNumber();
        if(n0.isDigitsOnlyAndNoPadding$kotlin_stdlib()) {
            char[] arr_c = {s.charAt(((int)(v >> 60 & 15L))), s.charAt(((int)(v >> 56 & 15L))), s.charAt(((int)(v >> 52 & 15L))), s.charAt(((int)(v >> 0x30 & 15L))), s.charAt(((int)(v >> 44 & 15L))), s.charAt(((int)(v >> 40 & 15L))), s.charAt(((int)(v >> 36 & 15L))), s.charAt(((int)(v >> 0x20 & 15L))), s.charAt(((int)(v >> 28 & 15L))), s.charAt(((int)(v >> 24 & 15L))), s.charAt(((int)(v >> 20 & 15L))), s.charAt(((int)(v >> 16 & 15L))), s.charAt(((int)(v >> 12 & 15L))), s.charAt(((int)(v >> 8 & 15L))), s.charAt(((int)(v >> 4 & 15L))), s.charAt(((int)(15L & v)))};
            return n0.getRemoveLeadingZeros() ? N.concatToString$default(arr_c, B.coerceAtMost(Long.numberOfLeadingZeros(v) >> 2, 15), 0, 2, null) : N.concatToString(arr_c);
        }
        return i.n(v, n0, s, 0x40);
    }

    public static final String toHexString(short v, o o0) {
        A.checkNotNullParameter(o0, "format");
        String s = o0.getUpperCase() ? "0123456789ABCDEF" : "0123456789abcdef";
        n n0 = o0.getNumber();
        if(n0.isDigitsOnlyAndNoPadding$kotlin_stdlib()) {
            char[] arr_c = {s.charAt(v >> 12 & 15), s.charAt(v >> 8 & 15), s.charAt(v >> 4 & 15), s.charAt(v & 15)};
            return n0.getRemoveLeadingZeros() ? N.concatToString$default(arr_c, B.coerceAtMost(Integer.numberOfLeadingZeros(v & 0xFFFF) - 16 >> 2, 3), 0, 2, null) : N.concatToString(arr_c);
        }
        return i.n(v, n0, s, 16);
    }

    public static final String toHexString(byte[] arr_b, int v, int v1, o o0) {
        int v2 = v;
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(o0, "format");
        g.Companion.checkBoundsIndexes$kotlin_stdlib(v2, v1, arr_b.length);
        if(v2 == v1) {
            return "";
        }
        int[] arr_v = o0.getUpperCase() ? i.b : i.a;
        k k0 = o0.getBytes();
        int v3 = 0;
        if(k0.getNoLineAndGroupSeparator$kotlin_stdlib()) {
            if(k0.getShortByteSeparatorNoPrefixAndSuffix$kotlin_stdlib()) {
                int v4 = k0.getByteSeparator().length();
                if(v4 > 1) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                int v5 = v1 - v2;
                if(v4 == 0) {
                    char[] arr_c = new char[i.b(((long)v5) * 2L)];
                    while(v2 < v1) {
                        v3 = i.e(arr_b, v2, arr_v, arr_c, v3);
                        ++v2;
                    }
                    return N.concatToString(arr_c);
                }
                char[] arr_c1 = new char[i.b(((long)v5) * 3L - 1L)];
                char c = k0.getByteSeparator().charAt(0);
                int v6 = i.e(arr_b, v2, arr_v, arr_c1, 0);
                for(int v7 = v2 + 1; v7 < v1; ++v7) {
                    arr_c1[v6] = c;
                    v6 = i.e(arr_b, v7, arr_v, arr_c1, v6 + 1);
                }
                return N.concatToString(arr_c1);
            }
            String s = k0.getBytePrefix();
            String s1 = k0.getByteSuffix();
            String s2 = k0.getByteSeparator();
            int v8 = v1 - v2;
            int v9 = s2.length();
            int v10 = s.length();
            int v11 = s1.length();
            if(v8 <= 0) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            char[] arr_c2 = new char[i.b(((long)v8) * (((long)v10) + 2L + ((long)v11) + ((long)v9)) - ((long)v9))];
            int v12 = i.m(s1, arr_c2, i.e(arr_b, v2, arr_v, arr_c2, i.m(s, arr_c2, 0)));
            for(int v13 = v2 + 1; v13 < v1; ++v13) {
                v12 = i.m(s1, arr_c2, i.e(arr_b, v13, arr_v, arr_c2, i.m(s, arr_c2, i.m(s2, arr_c2, v12))));
            }
            return N.concatToString(arr_c2);
        }
        int v14 = k0.getBytesPerLine();
        int v15 = k0.getBytesPerGroup();
        String s3 = k0.getBytePrefix();
        String s4 = k0.getByteSuffix();
        String s5 = k0.getByteSeparator();
        String s6 = k0.getGroupSeparator();
        int v16 = i.formattedStringLength(v1 - v2, v14, v15, s6.length(), s5.length(), s3.length(), s4.length());
        char[] arr_c3 = new char[v16];
        int v17 = v;
        int v18 = 0;
        int v19 = 0;
        int v20 = 0;
        while(v17 < v1) {
            if(v19 == v14) {
                arr_c3[v18] = '\n';
                ++v18;
                v19 = 0;
                v20 = 0;
            }
            else if(v20 == v15) {
                v18 = i.m(s6, arr_c3, v18);
                v20 = 0;
            }
            if(v20 != 0) {
                v18 = i.m(s5, arr_c3, v18);
            }
            v18 = i.m(s4, arr_c3, i.e(arr_b, v17, arr_v, arr_c3, i.m(s3, arr_c3, v18)));
            ++v20;
            ++v19;
            ++v17;
        }
        if(v18 != v16) {
            throw new IllegalStateException("Check failed.");
        }
        return N.concatToString(arr_c3);
    }

    public static final String toHexString(byte[] arr_b, o o0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(o0, "format");
        return i.toHexString(arr_b, 0, arr_b.length, o0);
    }

    public static String toHexString$default(byte b, o o0, int v, Object object0) {
        if((v & 1) != 0) {
            o0 = o.Companion.getDefault();
        }
        return i.toHexString(b, o0);
    }

    public static String toHexString$default(int v, o o0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            o0 = o.Companion.getDefault();
        }
        return i.toHexString(v, o0);
    }

    public static String toHexString$default(long v, o o0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            o0 = o.Companion.getDefault();
        }
        return i.toHexString(v, o0);
    }

    public static String toHexString$default(short v, o o0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            o0 = o.Companion.getDefault();
        }
        return i.toHexString(v, o0);
    }

    public static String toHexString$default(byte[] arr_b, int v, int v1, o o0, int v2, Object object0) {
        if((v2 & 1) != 0) {
            v = 0;
        }
        if((v2 & 2) != 0) {
            v1 = arr_b.length;
        }
        if((v2 & 4) != 0) {
            o0 = o.Companion.getDefault();
        }
        return i.toHexString(arr_b, v, v1, o0);
    }

    public static String toHexString$default(byte[] arr_b, o o0, int v, Object object0) {
        if((v & 1) != 0) {
            o0 = o.Companion.getDefault();
        }
        return i.toHexString(arr_b, o0);
    }
}

