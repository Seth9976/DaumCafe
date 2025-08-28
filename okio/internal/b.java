package okio.internal;

import B.e;
import java.util.Arrays;
import kotlin.collections.G;
import kotlin.jvm.internal.A;
import kotlin.text.N;
import okio.ByteString;
import okio.a;
import okio.l;
import okio.n0;

public abstract class b {
    public static final char[] a;

    static {
        b.a = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    }

    public static final int access$codePointIndexToCharIndex(byte[] arr_b, int v) {
        int v1 = 0;
        int v2 = 0;
        int v3 = 0;
    label_3:
        while(v1 < arr_b.length) {
            int v4 = arr_b[v1];
            if(v4 >= 0) {
                int v5 = v3 + 1;
                if(v3 == v) {
                    break;
                }
                if(v4 != 10 && v4 != 13 && (v4 >= 0 && v4 < 0x20 || 0x7F <= v4 && v4 < 0xA0) || v4 == 0xFFFD) {
                    return -1;
                }
                v2 += (v4 >= 0x10000 ? 2 : 1);
                ++v1;
                while(true) {
                    v3 = v5;
                    if(v1 >= arr_b.length) {
                        continue label_3;
                    }
                    int v6 = arr_b[v1];
                    if(v6 < 0) {
                        continue label_3;
                    }
                    ++v1;
                    v5 = v3 + 1;
                    if(v3 == v) {
                        break label_3;
                    }
                    if(v6 != 10 && v6 != 13 && (v6 >= 0 && v6 < 0x20 || 0x7F <= v6 && v6 < 0xA0) || v6 == 0xFFFD) {
                        return -1;
                    }
                    v2 += (v6 >= 0x10000 ? 2 : 1);
                }
            }
            if(v4 >> 5 == -2) {
                if(arr_b.length <= v1 + 1) {
                    return v3 == v ? v2 : -1;
                }
                int v7 = arr_b[v1 + 1];
                if((v7 & 0xC0) != 0x80) {
                    return v3 == v ? v2 : -1;
                }
                int v8 = v7 ^ 0xF80 ^ v4 << 6;
                if(v8 < 0x80) {
                    return v3 == v ? v2 : -1;
                }
                if(v3 != v) {
                    if(v8 != 10 && v8 != 13 && (v8 >= 0 && v8 < 0x20 || 0x7F <= v8 && v8 < 0xA0) || v8 == 0xFFFD) {
                        return -1;
                    }
                    v2 += (v8 >= 0x10000 ? 2 : 1);
                    v1 += 2;
                    ++v3;
                    continue;
                }
            }
            else if(v4 >> 4 == -2) {
                if(arr_b.length <= v1 + 2) {
                    return v3 == v ? v2 : -1;
                }
                int v9 = arr_b[v1 + 1];
                if((v9 & 0xC0) != 0x80) {
                    return v3 == v ? v2 : -1;
                }
                int v10 = arr_b[v1 + 2];
                if((v10 & 0xC0) != 0x80) {
                    return v3 == v ? v2 : -1;
                }
                int v11 = v9 << 6 ^ (0xFFFE1F80 ^ v10) ^ v4 << 12;
                if(v11 < 0x800) {
                    return v3 == v ? v2 : -1;
                }
                if(0xD800 <= v11 && v11 < 0xE000) {
                    return v3 == v ? v2 : -1;
                }
                if(v3 != v) {
                    if(v11 != 10 && v11 != 13 && (v11 >= 0 && v11 < 0x20 || 0x7F <= v11 && v11 < 0xA0) || v11 == 0xFFFD) {
                        return -1;
                    }
                    v2 += (v11 >= 0x10000 ? 2 : 1);
                    v1 += 3;
                    ++v3;
                    continue;
                }
            }
            else {
                if(v4 >> 3 != -2 || arr_b.length <= v1 + 3) {
                    return v3 == v ? v2 : -1;
                }
                int v12 = arr_b[v1 + 1];
                if((v12 & 0xC0) != 0x80) {
                    return v3 == v ? v2 : -1;
                }
                int v13 = arr_b[v1 + 2];
                if((v13 & 0xC0) != 0x80) {
                    return v3 == v ? v2 : -1;
                }
                int v14 = arr_b[v1 + 3];
                if((v14 & 0xC0) != 0x80) {
                    return v3 == v ? v2 : -1;
                }
                int v15 = v14 ^ 0x381F80 ^ v13 << 6 ^ v12 << 12 ^ v4 << 18;
                if(v15 > 0x10FFFF) {
                    return v3 == v ? v2 : -1;
                }
                if(0xD800 <= v15 && v15 < 0xE000) {
                    return v3 == v ? v2 : -1;
                }
                if(v15 < 0x10000) {
                    return v3 == v ? v2 : -1;
                }
                if(v3 != v) {
                    if((v15 == 10 || v15 == 13 || (v15 < 0 || v15 >= 0x20) && (0x7F > v15 || v15 >= 0xA0)) && v15 != 0xFFFD) {
                        v2 += 2;
                        v1 += 4;
                        ++v3;
                        continue;
                    }
                    return -1;
                }
            }
            break;
        }
        return v2;
    }

    public static final int access$decodeHexDigit(char c) {
        if(0x30 <= c && c < 58) {
            return c - 0x30;
        }
        if(97 <= c && c < 103) {
            return c - 87;
        }
        if(65 > c || c >= 71) {
            throw new IllegalArgumentException("Unexpected hex digit: " + c);
        }
        return c - 55;
    }

    public static final String commonBase64(ByteString byteString0) {
        A.checkNotNullParameter(byteString0, "<this>");
        return a.encodeBase64$default(byteString0.getData$okio(), null, 1, null);
    }

    public static final String commonBase64Url(ByteString byteString0) {
        A.checkNotNullParameter(byteString0, "<this>");
        return a.encodeBase64(byteString0.getData$okio(), a.getBASE64_URL_SAFE());
    }

    public static final int commonCompareTo(ByteString byteString0, ByteString byteString1) {
        A.checkNotNullParameter(byteString0, "<this>");
        A.checkNotNullParameter(byteString1, "other");
        int v = byteString0.size();
        int v1 = byteString1.size();
        int v2 = Math.min(v, v1);
        int v3 = 0;
        while(v3 < v2) {
            int v4 = byteString0.getByte(v3) & 0xFF;
            int v5 = byteString1.getByte(v3) & 0xFF;
            if(v4 == v5) {
                ++v3;
                continue;
            }
            return v4 < v5 ? -1 : 1;
        }
        if(v == v1) {
            return 0;
        }
        return v < v1 ? -1 : 1;
    }

    public static final void commonCopyInto(ByteString byteString0, int v, byte[] arr_b, int v1, int v2) {
        A.checkNotNullParameter(byteString0, "<this>");
        A.checkNotNullParameter(arr_b, "target");
        G.copyInto(byteString0.getData$okio(), arr_b, v1, v, v2 + v);
    }

    public static final ByteString commonDecodeBase64(String s) {
        A.checkNotNullParameter(s, "<this>");
        byte[] arr_b = a.decodeBase64ToArray(s);
        return arr_b == null ? null : new ByteString(arr_b);
    }

    public static final ByteString commonDecodeHex(String s) {
        A.checkNotNullParameter(s, "<this>");
        if(s.length() % 2 != 0) {
            throw new IllegalArgumentException(("Unexpected hex string: " + s).toString());
        }
        int v = s.length();
        byte[] arr_b = new byte[v / 2];
        for(int v1 = 0; v1 < v / 2; ++v1) {
            int v2 = b.access$decodeHexDigit(s.charAt(v1 * 2));
            arr_b[v1] = (byte)(b.access$decodeHexDigit(s.charAt(v1 * 2 + 1)) + (v2 << 4));
        }
        return new ByteString(arr_b);
    }

    public static final ByteString commonEncodeUtf8(String s) {
        A.checkNotNullParameter(s, "<this>");
        ByteString byteString0 = new ByteString(n0.asUtf8ToByteArray(s));
        byteString0.setUtf8$okio(s);
        return byteString0;
    }

    public static final boolean commonEndsWith(ByteString byteString0, ByteString byteString1) {
        A.checkNotNullParameter(byteString0, "<this>");
        A.checkNotNullParameter(byteString1, "suffix");
        return byteString0.rangeEquals(byteString0.size() - byteString1.size(), byteString1, 0, byteString1.size());
    }

    public static final boolean commonEndsWith(ByteString byteString0, byte[] arr_b) {
        A.checkNotNullParameter(byteString0, "<this>");
        A.checkNotNullParameter(arr_b, "suffix");
        return byteString0.rangeEquals(byteString0.size() - arr_b.length, arr_b, 0, arr_b.length);
    }

    public static final boolean commonEquals(ByteString byteString0, Object object0) {
        A.checkNotNullParameter(byteString0, "<this>");
        return object0 == byteString0 || object0 instanceof ByteString && ((ByteString)object0).size() == byteString0.getData$okio().length && ((ByteString)object0).rangeEquals(0, byteString0.getData$okio(), 0, byteString0.getData$okio().length);
    }

    public static final byte commonGetByte(ByteString byteString0, int v) {
        A.checkNotNullParameter(byteString0, "<this>");
        return byteString0.getData$okio()[v];
    }

    public static final int commonGetSize(ByteString byteString0) {
        A.checkNotNullParameter(byteString0, "<this>");
        return byteString0.getData$okio().length;
    }

    public static final int commonHashCode(ByteString byteString0) {
        A.checkNotNullParameter(byteString0, "<this>");
        int v = byteString0.getHashCode$okio();
        if(v != 0) {
            return v;
        }
        int v1 = Arrays.hashCode(byteString0.getData$okio());
        byteString0.setHashCode$okio(v1);
        return v1;
    }

    public static final String commonHex(ByteString byteString0) {
        A.checkNotNullParameter(byteString0, "<this>");
        char[] arr_c = new char[byteString0.getData$okio().length * 2];
        byte[] arr_b = byteString0.getData$okio();
        int v1 = 0;
        for(int v = 0; v < arr_b.length; ++v) {
            int v2 = arr_b[v];
            int v3 = v1 + 1;
            arr_c[v1] = b.getHEX_DIGIT_CHARS()[v2 >> 4 & 15];
            v1 += 2;
            arr_c[v3] = b.getHEX_DIGIT_CHARS()[v2 & 15];
        }
        return N.concatToString(arr_c);
    }

    public static final int commonIndexOf(ByteString byteString0, byte[] arr_b, int v) {
        A.checkNotNullParameter(byteString0, "<this>");
        A.checkNotNullParameter(arr_b, "other");
        int v1 = byteString0.getData$okio().length - arr_b.length;
        int v2 = Math.max(v, 0);
        if(v2 <= v1) {
            while(true) {
                if(okio.b.arrayRangeEquals(byteString0.getData$okio(), v2, arr_b, 0, arr_b.length)) {
                    return v2;
                }
                if(v2 == v1) {
                    break;
                }
                ++v2;
            }
        }
        return -1;
    }

    public static final byte[] commonInternalArray(ByteString byteString0) {
        A.checkNotNullParameter(byteString0, "<this>");
        return byteString0.getData$okio();
    }

    public static final int commonLastIndexOf(ByteString byteString0, ByteString byteString1, int v) {
        A.checkNotNullParameter(byteString0, "<this>");
        A.checkNotNullParameter(byteString1, "other");
        return byteString0.lastIndexOf(byteString1.internalArray$okio(), v);
    }

    public static final int commonLastIndexOf(ByteString byteString0, byte[] arr_b, int v) {
        A.checkNotNullParameter(byteString0, "<this>");
        A.checkNotNullParameter(arr_b, "other");
        for(int v1 = Math.min(okio.b.resolveDefaultParameter(byteString0, v), byteString0.getData$okio().length - arr_b.length); -1 < v1; --v1) {
            if(okio.b.arrayRangeEquals(byteString0.getData$okio(), v1, arr_b, 0, arr_b.length)) {
                return v1;
            }
        }
        return -1;
    }

    public static final ByteString commonOf(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "data");
        byte[] arr_b1 = Arrays.copyOf(arr_b, arr_b.length);
        A.checkNotNullExpressionValue(arr_b1, "copyOf(this, size)");
        return new ByteString(arr_b1);
    }

    public static final boolean commonRangeEquals(ByteString byteString0, int v, ByteString byteString1, int v1, int v2) {
        A.checkNotNullParameter(byteString0, "<this>");
        A.checkNotNullParameter(byteString1, "other");
        return byteString1.rangeEquals(v1, byteString0.getData$okio(), v, v2);
    }

    public static final boolean commonRangeEquals(ByteString byteString0, int v, byte[] arr_b, int v1, int v2) {
        A.checkNotNullParameter(byteString0, "<this>");
        A.checkNotNullParameter(arr_b, "other");
        return v >= 0 && v <= byteString0.getData$okio().length - v2 && v1 >= 0 && v1 <= arr_b.length - v2 && okio.b.arrayRangeEquals(byteString0.getData$okio(), v, arr_b, v1, v2);
    }

    public static final boolean commonStartsWith(ByteString byteString0, ByteString byteString1) {
        A.checkNotNullParameter(byteString0, "<this>");
        A.checkNotNullParameter(byteString1, "prefix");
        return byteString0.rangeEquals(0, byteString1, 0, byteString1.size());
    }

    public static final boolean commonStartsWith(ByteString byteString0, byte[] arr_b) {
        A.checkNotNullParameter(byteString0, "<this>");
        A.checkNotNullParameter(arr_b, "prefix");
        return byteString0.rangeEquals(0, arr_b, 0, arr_b.length);
    }

    public static final ByteString commonSubstring(ByteString byteString0, int v, int v1) {
        A.checkNotNullParameter(byteString0, "<this>");
        int v2 = okio.b.resolveDefaultParameter(byteString0, v1);
        if(v < 0) {
            throw new IllegalArgumentException("beginIndex < 0");
        }
        if(v2 > byteString0.getData$okio().length) {
            throw new IllegalArgumentException(e.r(new StringBuilder("endIndex > length("), byteString0.getData$okio().length, ')').toString());
        }
        if(v2 - v < 0) {
            throw new IllegalArgumentException("endIndex < beginIndex");
        }
        return v != 0 || v2 != byteString0.getData$okio().length ? new ByteString(G.copyOfRange(byteString0.getData$okio(), v, v2)) : byteString0;
    }

    public static final ByteString commonToAsciiLowercase(ByteString byteString0) {
        A.checkNotNullParameter(byteString0, "<this>");
        for(int v = 0; v < byteString0.getData$okio().length; ++v) {
            int v1 = byteString0.getData$okio()[v];
            if(v1 >= 65 && v1 <= 90) {
                byte[] arr_b = byteString0.getData$okio();
                byte[] arr_b1 = Arrays.copyOf(arr_b, arr_b.length);
                A.checkNotNullExpressionValue(arr_b1, "copyOf(this, size)");
                int v2 = v + 1;
                arr_b1[v] = (byte)(v1 + 0x20);
                while(v2 < arr_b1.length) {
                    int v3 = arr_b1[v2];
                    if(v3 >= 65 && v3 <= 90) {
                        arr_b1[v2] = (byte)(v3 + 0x20);
                    }
                    ++v2;
                }
                return new ByteString(arr_b1);
            }
        }
        return byteString0;
    }

    public static final ByteString commonToAsciiUppercase(ByteString byteString0) {
        A.checkNotNullParameter(byteString0, "<this>");
        for(int v = 0; v < byteString0.getData$okio().length; ++v) {
            int v1 = byteString0.getData$okio()[v];
            if(v1 >= 97 && v1 <= 0x7A) {
                byte[] arr_b = byteString0.getData$okio();
                byte[] arr_b1 = Arrays.copyOf(arr_b, arr_b.length);
                A.checkNotNullExpressionValue(arr_b1, "copyOf(this, size)");
                int v2 = v + 1;
                arr_b1[v] = (byte)(v1 - 0x20);
                while(v2 < arr_b1.length) {
                    int v3 = arr_b1[v2];
                    if(v3 >= 97 && v3 <= 0x7A) {
                        arr_b1[v2] = (byte)(v3 - 0x20);
                    }
                    ++v2;
                }
                return new ByteString(arr_b1);
            }
        }
        return byteString0;
    }

    public static final byte[] commonToByteArray(ByteString byteString0) {
        A.checkNotNullParameter(byteString0, "<this>");
        byte[] arr_b = byteString0.getData$okio();
        byte[] arr_b1 = Arrays.copyOf(arr_b, arr_b.length);
        A.checkNotNullExpressionValue(arr_b1, "copyOf(this, size)");
        return arr_b1;
    }

    public static final ByteString commonToByteString(byte[] arr_b, int v, int v1) {
        A.checkNotNullParameter(arr_b, "<this>");
        int v2 = okio.b.resolveDefaultParameter(arr_b, v1);
        okio.b.checkOffsetAndCount(arr_b.length, v, v2);
        return new ByteString(G.copyOfRange(arr_b, v, v2 + v));
    }

    public static final String commonToString(ByteString byteString0) {
        ByteString byteString1 = byteString0;
        A.checkNotNullParameter(byteString1, "<this>");
        if(byteString0.getData$okio().length == 0) {
            return "[size=0]";
        }
        int v = b.access$codePointIndexToCharIndex(byteString0.getData$okio(), 0x40);
        if(v == -1) {
            if(byteString0.getData$okio().length <= 0x40) {
                return "[hex=" + byteString0.hex() + ']';
            }
            StringBuilder stringBuilder0 = new StringBuilder("[size=");
            stringBuilder0.append(byteString0.getData$okio().length);
            stringBuilder0.append(" hex=");
            int v1 = okio.b.resolveDefaultParameter(byteString1, 0x40);
            if(v1 > byteString0.getData$okio().length) {
                throw new IllegalArgumentException(e.r(new StringBuilder("endIndex > length("), byteString0.getData$okio().length, ')').toString());
            }
            if(v1 < 0) {
                throw new IllegalArgumentException("endIndex < beginIndex");
            }
            if(v1 != byteString0.getData$okio().length) {
                byteString1 = new ByteString(G.copyOfRange(byteString0.getData$okio(), 0, v1));
            }
            stringBuilder0.append(byteString1.hex());
            stringBuilder0.append("…]");
            return stringBuilder0.toString();
        }
        String s = byteString0.utf8();
        String s1 = s.substring(0, v);
        A.checkNotNullExpressionValue(s1, "this as java.lang.String…ing(startIndex, endIndex)");
        String s2 = N.replace$default(N.replace$default(N.replace$default(s1, "\\", "\\\\", false, 4, null), "\n", "\\n", false, 4, null), "\r", "\\r", false, 4, null);
        return v >= s.length() ? "[text=" + s2 + ']' : "[size=" + byteString0.getData$okio().length + " text=" + s2 + "…]";
    }

    public static final String commonUtf8(ByteString byteString0) {
        A.checkNotNullParameter(byteString0, "<this>");
        String s = byteString0.getUtf8$okio();
        if(s == null) {
            s = n0.toUtf8String(byteString0.internalArray$okio());
            byteString0.setUtf8$okio(s);
        }
        return s;
    }

    public static final void commonWrite(ByteString byteString0, l l0, int v, int v1) {
        A.checkNotNullParameter(byteString0, "<this>");
        A.checkNotNullParameter(l0, "buffer");
        l0.write(byteString0.getData$okio(), v, v1);
    }

    public static final char[] getHEX_DIGIT_CHARS() {
        return b.a;
    }

    public static void getHEX_DIGIT_CHARS$annotations() {
    }
}

