package okio;

import U7.l;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.widget.errorlayout.d;

public abstract class k0 {
    public static final int HIGH_SURROGATE_HEADER = 0xD7C0;
    public static final int LOG_SURROGATE_HEADER = 0xDC00;
    public static final int MASK_2BYTES = 0xF80;
    public static final int MASK_3BYTES = 0xFFFE1F80;
    public static final int MASK_4BYTES = 0x381F80;
    public static final byte REPLACEMENT_BYTE = 0x3F;
    public static final char REPLACEMENT_CHARACTER = '\uFFFD';
    public static final int REPLACEMENT_CODE_POINT = 0xFFFD;

    // 去混淆评级： 低(20)
    public static final boolean isIsoControl(int v) {
        return v >= 0 && v < 0x20 || 0x7F <= v && v < 0xA0;
    }

    public static final boolean isUtf8Continuation(byte b) {
        return (b & 0xC0) == 0x80;
    }

    public static final int process2Utf8Bytes(byte[] arr_b, int v, int v1, l l0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(l0, "yield");
        if(v1 <= v + 1) {
            l0.invoke(0xFFFD);
            return 1;
        }
        int v2 = arr_b[v];
        int v3 = arr_b[v + 1];
        if((v3 & 0xC0) == 0x80) {
            int v4 = v3 ^ 0xF80 ^ v2 << 6;
            if(v4 < 0x80) {
                l0.invoke(0xFFFD);
                return 2;
            }
            l0.invoke(v4);
            return 2;
        }
        l0.invoke(0xFFFD);
        return 1;
    }

    public static final int process3Utf8Bytes(byte[] arr_b, int v, int v1, l l0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(l0, "yield");
        if(v1 <= v + 2) {
            l0.invoke(0xFFFD);
            return v1 <= v + 1 || (arr_b[v + 1] & 0xC0) != 0x80 ? 1 : 2;
        }
        int v2 = arr_b[v];
        int v3 = arr_b[v + 1];
        if((v3 & 0xC0) == 0x80) {
            int v4 = arr_b[v + 2];
            if((v4 & 0xC0) == 0x80) {
                int v5 = v4 ^ 0xFFFE1F80 ^ v3 << 6 ^ v2 << 12;
                if(v5 < 0x800) {
                    l0.invoke(0xFFFD);
                    return 3;
                }
                if(0xD800 <= v5 && v5 < 0xE000) {
                    l0.invoke(0xFFFD);
                    return 3;
                }
                l0.invoke(v5);
                return 3;
            }
            l0.invoke(0xFFFD);
            return 2;
        }
        l0.invoke(0xFFFD);
        return 1;
    }

    public static final int process4Utf8Bytes(byte[] arr_b, int v, int v1, l l0) {
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(l0, "yield");
        if(v1 <= v + 3) {
            l0.invoke(0xFFFD);
            if(v1 > v + 1 && (arr_b[v + 1] & 0xC0) == 0x80) {
                return v1 <= v + 2 || (arr_b[v + 2] & 0xC0) != 0x80 ? 2 : 3;
            }
            return 1;
        }
        int v2 = arr_b[v];
        int v3 = arr_b[v + 1];
        if((v3 & 0xC0) == 0x80) {
            int v4 = arr_b[v + 2];
            if((v4 & 0xC0) == 0x80) {
                int v5 = arr_b[v + 3];
                if((v5 & 0xC0) == 0x80) {
                    int v6 = v5 ^ 0x381F80 ^ v4 << 6 ^ v3 << 12 ^ v2 << 18;
                    if(v6 > 0x10FFFF) {
                        l0.invoke(0xFFFD);
                        return 4;
                    }
                    if(0xD800 <= v6 && v6 < 0xE000) {
                        l0.invoke(0xFFFD);
                        return 4;
                    }
                    if(v6 < 0x10000) {
                        l0.invoke(0xFFFD);
                        return 4;
                    }
                    l0.invoke(v6);
                    return 4;
                }
                l0.invoke(0xFFFD);
                return 3;
            }
            l0.invoke(0xFFFD);
            return 2;
        }
        l0.invoke(0xFFFD);
        return 1;
    }

    public static final void processUtf16Chars(byte[] arr_b, int v, int v1, l l0) {
        int v11;
        int v7;
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(l0, "yield");
        int v2 = v;
        while(v2 < v1) {
            int v3 = arr_b[v2];
            if(v3 >= 0) {
                l0.invoke(Character.valueOf(((char)v3)));
                ++v2;
                while(v2 < v1) {
                    int v4 = arr_b[v2];
                    if(v4 < 0) {
                        break;
                    }
                    ++v2;
                    l0.invoke(Character.valueOf(((char)v4)));
                }
            }
            else {
                if(v3 >> 5 == -2) {
                    if(v1 > v2 + 1) {
                        int v5 = arr_b[v2 + 1];
                        if((v5 & 0xC0) == 0x80) {
                            int v6 = v3 << 6 ^ (v5 ^ 0xF80);
                            l0.invoke(Character.valueOf((v6 >= 0x80 ? ((char)v6) : '\uFFFD')));
                            v7 = 2;
                            goto label_44;
                        }
                    }
                    l0.invoke(Character.valueOf('\uFFFD'));
                }
                else if(v3 >> 4 != -2) {
                    goto label_46;
                }
                else if(v1 <= v2 + 2) {
                    l0.invoke(Character.valueOf('\uFFFD'));
                    if(v1 > v2 + 1 && (arr_b[v2 + 1] & 0xC0) == 0x80) {
                        v7 = 2;
                        goto label_44;
                    }
                }
                else {
                    int v8 = arr_b[v2 + 1];
                    if((v8 & 0xC0) == 0x80) {
                        int v9 = arr_b[v2 + 2];
                        if((v9 & 0xC0) == 0x80) {
                            int v10 = v3 << 12 ^ (v9 ^ 0xFFFE1F80 ^ v8 << 6);
                            l0.invoke(Character.valueOf((v10 < 0x800 || 0xD800 <= v10 && v10 < 0xE000 ? '\uFFFD' : ((char)v10))));
                            v7 = 3;
                        }
                        else {
                            l0.invoke(Character.valueOf('\uFFFD'));
                            v7 = 2;
                        }
                        goto label_44;
                    }
                    else {
                        l0.invoke(Character.valueOf('\uFFFD'));
                    }
                }
                v7 = 1;
            label_44:
                v2 += v7;
                continue;
            label_46:
                if(v3 >> 3 == -2) {
                    if(v1 <= v2 + 3) {
                        l0.invoke(Character.valueOf('\uFFFD'));
                        if(v1 > v2 + 1 && (arr_b[v2 + 1] & 0xC0) == 0x80) {
                            v11 = v1 <= v2 + 2 || (arr_b[v2 + 2] & 0xC0) != 0x80 ? 2 : 3;
                            goto label_77;
                        }
                    }
                    else {
                        int v12 = arr_b[v2 + 1];
                        if((v12 & 0xC0) == 0x80) {
                            int v13 = arr_b[v2 + 2];
                            if((v13 & 0xC0) == 0x80) {
                                int v14 = arr_b[v2 + 3];
                                if((v14 & 0xC0) == 0x80) {
                                    int v15 = v14 ^ 0x381F80 ^ v13 << 6 ^ v12 << 12 ^ v3 << 18;
                                    if(v15 > 0x10FFFF || (0xD800 <= v15 && v15 < 0xE000 || v15 < 0x10000 || v15 == 0xFFFD)) {
                                        l0.invoke(Character.valueOf('\uFFFD'));
                                    }
                                    else {
                                        l0.invoke(Character.valueOf(((char)((v15 >>> 10) + 0xD7C0))));
                                        l0.invoke(Character.valueOf(((char)((v15 & 0x3FF) + 0xDC00))));
                                    }
                                    v11 = 4;
                                }
                                else {
                                    l0.invoke(Character.valueOf('\uFFFD'));
                                    v11 = 3;
                                }
                            }
                            else {
                                l0.invoke(Character.valueOf('\uFFFD'));
                                v11 = 2;
                            }
                            goto label_77;
                        }
                        else {
                            l0.invoke(Character.valueOf('\uFFFD'));
                        }
                    }
                    v11 = 1;
                label_77:
                    v2 += v11;
                }
                else {
                    l0.invoke(Character.valueOf('\uFFFD'));
                    ++v2;
                }
            }
        }
    }

    public static final void processUtf8Bytes(String s, int v, int v1, l l0) {
        A.checkNotNullParameter(s, "<this>");
        A.checkNotNullParameter(l0, "yield");
        while(v < v1) {
            int v2 = s.charAt(v);
            if(A.compare(v2, 0x80) < 0) {
                l0.invoke(((byte)v2));
                ++v;
                while(v < v1 && A.compare(s.charAt(v), 0x80) < 0) {
                    l0.invoke(((byte)s.charAt(v)));
                    ++v;
                }
            }
            else {
                if(A.compare(v2, 0x800) < 0) {
                    l0.invoke(((byte)(v2 >> 6 | 0xC0)));
                    l0.invoke(((byte)(v2 & 0x3F | 0x80)));
                }
                else if(0xD800 > v2 || v2 >= 0xE000) {
                    l0.invoke(((byte)(v2 >> 12 | 0xE0)));
                    l0.invoke(((byte)(v2 >> 6 & 0x3F | 0x80)));
                    l0.invoke(((byte)(v2 & 0x3F | 0x80)));
                }
                else {
                    if(A.compare(v2, 0xDBFF) <= 0 && v1 > v + 1) {
                        int v3 = s.charAt(v + 1);
                        if(0xDC00 <= v3 && v3 < 0xE000) {
                            int v4 = s.charAt(v + 1) + (v2 << 10) - 0x35FDC00;
                            l0.invoke(((byte)(v4 >> 18 | 0xF0)));
                            l0.invoke(((byte)(v4 >> 12 & 0x3F | 0x80)));
                            l0.invoke(((byte)(v4 >> 6 & 0x3F | 0x80)));
                            l0.invoke(((byte)(v4 & 0x3F | 0x80)));
                            v += 2;
                            continue;
                        }
                    }
                    l0.invoke(((byte)0x3F));
                }
                ++v;
            }
        }
    }

    public static final void processUtf8CodePoints(byte[] arr_b, int v, int v1, l l0) {
        int v11;
        int v7;
        A.checkNotNullParameter(arr_b, "<this>");
        A.checkNotNullParameter(l0, "yield");
        int v2 = v;
        while(v2 < v1) {
            int v3 = arr_b[v2];
            if(v3 >= 0) {
                l0.invoke(v3);
                ++v2;
                while(v2 < v1) {
                    int v4 = arr_b[v2];
                    if(v4 < 0) {
                        break;
                    }
                    ++v2;
                    l0.invoke(v4);
                }
            }
            else {
                if(v3 >> 5 == -2) {
                    if(v1 > v2 + 1) {
                        int v5 = arr_b[v2 + 1];
                        if((v5 & 0xC0) == 0x80) {
                            int v6 = v3 << 6 ^ (v5 ^ 0xF80);
                            l0.invoke((v6 >= 0x80 ? v6 : 0xFFFD));
                            v7 = 2;
                            goto label_44;
                        }
                    }
                    l0.invoke(0xFFFD);
                }
                else if(v3 >> 4 != -2) {
                    goto label_46;
                }
                else if(v1 <= v2 + 2) {
                    l0.invoke(0xFFFD);
                    if(v1 > v2 + 1 && (arr_b[v2 + 1] & 0xC0) == 0x80) {
                        v7 = 2;
                        goto label_44;
                    }
                }
                else {
                    int v8 = arr_b[v2 + 1];
                    if((v8 & 0xC0) == 0x80) {
                        int v9 = arr_b[v2 + 2];
                        if((v9 & 0xC0) == 0x80) {
                            int v10 = v3 << 12 ^ (v9 ^ 0xFFFE1F80 ^ v8 << 6);
                            l0.invoke((v10 < 0x800 || 0xD800 <= v10 && v10 < 0xE000 ? 0xFFFD : v10));
                            v7 = 3;
                        }
                        else {
                            l0.invoke(0xFFFD);
                            v7 = 2;
                        }
                        goto label_44;
                    }
                    else {
                        l0.invoke(0xFFFD);
                    }
                }
                v7 = 1;
            label_44:
                v2 += v7;
                continue;
            label_46:
                if(v3 >> 3 == -2) {
                    if(v1 <= v2 + 3) {
                        l0.invoke(0xFFFD);
                        if(v1 > v2 + 1 && (arr_b[v2 + 1] & 0xC0) == 0x80) {
                            v11 = v1 <= v2 + 2 || (arr_b[v2 + 2] & 0xC0) != 0x80 ? 2 : 3;
                            goto label_73;
                        }
                    }
                    else {
                        int v12 = arr_b[v2 + 1];
                        if((v12 & 0xC0) == 0x80) {
                            int v13 = arr_b[v2 + 2];
                            if((v13 & 0xC0) == 0x80) {
                                int v14 = arr_b[v2 + 3];
                                if((v14 & 0xC0) == 0x80) {
                                    int v15 = v14 ^ 0x381F80 ^ v13 << 6 ^ v12 << 12 ^ v3 << 18;
                                    l0.invoke((v15 > 0x10FFFF || (0xD800 <= v15 && v15 < 0xE000 || v15 < 0x10000) ? 0xFFFD : v15));
                                    v11 = 4;
                                }
                                else {
                                    l0.invoke(0xFFFD);
                                    v11 = 3;
                                }
                            }
                            else {
                                l0.invoke(0xFFFD);
                                v11 = 2;
                            }
                            goto label_73;
                        }
                        else {
                            l0.invoke(0xFFFD);
                        }
                    }
                    v11 = 1;
                label_73:
                    v2 += v11;
                }
                else {
                    l0.invoke(0xFFFD);
                    ++v2;
                }
            }
        }
    }

    public static final long size(String s) {
        A.checkNotNullParameter(s, "<this>");
        return k0.size$default(s, 0, 0, 3, null);
    }

    public static final long size(String s, int v) {
        A.checkNotNullParameter(s, "<this>");
        return k0.size$default(s, v, 0, 2, null);
    }

    public static final long size(String s, int v, int v1) {
        int v4;
        A.checkNotNullParameter(s, "<this>");
        if(v < 0) {
            throw new IllegalArgumentException(("beginIndex < 0: " + v).toString());
        }
        if(v1 < v) {
            throw new IllegalArgumentException(("endIndex < beginIndex: " + v1 + " < " + v).toString());
        }
        if(v1 <= s.length()) {
            long v2 = 0L;
            while(v < v1) {
                int v3 = s.charAt(v);
                if(v3 < 0x80) {
                    ++v2;
                }
                else {
                    if(v3 < 0x800) {
                        v4 = 2;
                    }
                    else if(v3 < 0xD800 || v3 > 0xDFFF) {
                        v4 = 3;
                    }
                    else {
                        int v5 = v + 1 >= v1 ? 0 : s.charAt(v + 1);
                        if(v3 > 0xDBFF || v5 < 0xDC00 || v5 > 0xDFFF) {
                            ++v2;
                            ++v;
                        }
                        else {
                            v2 += 4L;
                            v += 2;
                        }
                        continue;
                    }
                    v2 += (long)v4;
                }
                ++v;
            }
            return v2;
        }
        StringBuilder stringBuilder0 = d.f(v1, "endIndex > string.length: ", " > ");
        stringBuilder0.append(s.length());
        throw new IllegalArgumentException(stringBuilder0.toString().toString());
    }

    public static long size$default(String s, int v, int v1, int v2, Object object0) {
        if((v2 & 1) != 0) {
            v = 0;
        }
        if((v2 & 2) != 0) {
            v1 = s.length();
        }
        return k0.size(s, v, v1);
    }
}

