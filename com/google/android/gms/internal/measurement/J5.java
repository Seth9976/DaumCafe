package com.google.android.gms.internal.measurement;

import B.e;
import a6.d;

public abstract class j5 {
    public static final d a;

    static {
        j5.a = new d();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static int a(String s) {
        int v = s.length();
        int v1 = 0;
        int v2;
        for(v2 = 0; v2 < v && s.charAt(v2) < 0x80; ++v2) {
        }
        int v3 = v;
        while(v2 < v) {
            int v4 = s.charAt(v2);
            if(v4 < 0x800) {
                v3 += 0x7F - v4 >>> 0x1F;
                ++v2;
            }
            else {
                int v5 = s.length();
                while(v2 < v5) {
                    int v6 = s.charAt(v2);
                    if(v6 < 0x800) {
                        v1 += 0x7F - v6 >>> 0x1F;
                    }
                    else {
                        v1 += 2;
                        if(0xD800 <= v6 && v6 <= 0xDFFF) {
                            if(Character.codePointAt(s, v2) < 0x10000) {
                                throw new zzms(v2, v5);
                            }
                            ++v2;
                        }
                    }
                    ++v2;
                }
                v3 += v1;
                if(true) {
                    break;
                }
            }
        }
        if(v3 < v) {
            throw new IllegalArgumentException(e.m(((long)v3) + 0x100000000L, "UTF-8 length does not fit in int: "));
        }
        return v3;
    }

    public static int b(String s, byte[] arr_b, int v, int v1) {
        j5.a.getClass();
        int v2 = s.length();
        int v3 = v1 + v;
        int v4;
        for(v4 = 0; v4 < v2; ++v4) {
            int v5 = v4 + v;
            if(v5 >= v3) {
                break;
            }
            int v6 = s.charAt(v4);
            if(v6 >= 0x80) {
                break;
            }
            arr_b[v5] = (byte)v6;
        }
        if(v4 == v2) {
            return v + v2;
        }
        int v7 = v + v4;
        while(v4 < v2) {
            int v8 = s.charAt(v4);
            if(v8 < 0x80 && v7 < v3) {
                arr_b[v7] = (byte)v8;
                ++v7;
            }
            else if(v8 < 0x800 && v7 <= v3 - 2) {
                int v9 = v7 + 1;
                arr_b[v7] = (byte)(v8 >>> 6 | 960);
                v7 += 2;
                arr_b[v9] = (byte)(v8 & 0x3F | 0x80);
            }
            else if(v8 >= 0xD800 && 0xDFFF >= v8 || v7 > v3 - 3) {
                if(v7 > v3 - 4) {
                    goto label_50;
                }
                if(v4 + 1 == s.length()) {
                    throw new zzms(v4 - 1, v2);
                }
                int v11 = s.charAt(v4 + 1);
                if(!Character.isSurrogatePair(((char)v8), ((char)v11))) {
                    goto label_48;
                }
                int v12 = Character.toCodePoint(((char)v8), ((char)v11));
                arr_b[v7] = (byte)(v12 >>> 18 | 0xF0);
                arr_b[v7 + 1] = (byte)(v12 >>> 12 & 0x3F | 0x80);
                int v13 = v7 + 3;
                arr_b[v7 + 2] = (byte)(v12 >>> 6 & 0x3F | 0x80);
                v7 += 4;
                arr_b[v13] = (byte)(v12 & 0x3F | 0x80);
                ++v4;
            }
            else {
                arr_b[v7] = (byte)(v8 >>> 12 | 480);
                int v10 = v7 + 2;
                arr_b[v7 + 1] = (byte)(v8 >>> 6 & 0x3F | 0x80);
                v7 += 3;
                arr_b[v10] = (byte)(v8 & 0x3F | 0x80);
            }
            ++v4;
            continue;
        label_48:
            ++v4;
            throw new zzms(v4 - 1, v2);
        label_50:
            if(!(0xD800 <= v8 && v8 <= 0xDFFF && (v4 + 1 == s.length() || !Character.isSurrogatePair(((char)v8), s.charAt(v4 + 1))))) {
                throw new ArrayIndexOutOfBoundsException("Failed writing " + ((char)v8) + " at index " + v7);
            }
            throw new zzms(v4, v2);
        }
        return v7;
    }

    public static int c(byte[] arr_b, int v, int v1) {
        int v2 = arr_b[v - 1];
        switch(v1 - v) {
            case 0: {
                return v2 <= -12 ? v2 : -1;
            }
            case 1: {
                int v3 = arr_b[v];
                return v2 > -12 || v3 > -65 ? -1 : v3 << 8 ^ v2;
            }
            case 2: {
                int v4 = arr_b[v];
                int v5 = arr_b[v + 1];
                return v2 > -12 || v4 > -65 || v5 > -65 ? -1 : v5 << 16 ^ (v4 << 8 ^ v2);
            }
            default: {
                throw new AssertionError();
            }
        }
    }

    public static String d(byte[] arr_b, int v, int v1) {
        j5.a.getClass();
        if((v | v1 | arr_b.length - v - v1) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", ((int)arr_b.length), v, v1));
        }
        int v2 = v + v1;
        char[] arr_c = new char[v1];
        int v3;
        for(v3 = 0; v < v2; ++v3) {
            int v4 = arr_b[v];
            if(v4 < 0) {
                break;
            }
            ++v;
            arr_c[v3] = (char)v4;
        }
        while(v < v2) {
            int v5 = v + 1;
            int v6 = arr_b[v];
            if(v6 >= 0) {
                int v7 = v3 + 1;
                arr_c[v3] = (char)v6;
                while(v5 < v2) {
                    int v8 = arr_b[v5];
                    if(v8 < 0) {
                        break;
                    }
                    ++v5;
                    arr_c[v7] = (char)v8;
                    ++v7;
                }
                v3 = v7;
                v = v5;
                continue;
            }
            if(v6 < 0xFFFFFFE0) {
                if(v5 < v2) {
                    v += 2;
                    int v9 = arr_b[v5];
                    if(v6 < -62 || n0.m(((byte)v9))) {
                        throw zzjq.zzd();
                    }
                    arr_c[v3] = (char)(v9 & 0x3F | (v6 & 0x1F) << 6);
                    ++v3;
                    continue;
                }
            }
            else if(v6 < -16) {
                if(v5 < v2 - 1) {
                    int v10 = v + 2;
                    int v11 = arr_b[v5];
                    v += 3;
                    int v12 = arr_b[v10];
                    if(n0.m(((byte)v11)) || v6 == 0xFFFFFFE0 && v11 < 0xFFFFFFA0 || v6 == -19 && v11 >= 0xFFFFFFA0 || n0.m(((byte)v12))) {
                        throw zzjq.zzd();
                    }
                    arr_c[v3] = (char)((v11 & 0x3F) << 6 | (v6 & 15) << 12 | v12 & 0x3F);
                    ++v3;
                    continue;
                }
            }
            else if(v5 < v2 - 2) {
                int v13 = arr_b[v5];
                int v14 = v + 3;
                int v15 = arr_b[v + 2];
                v += 4;
                int v16 = arr_b[v14];
                if(n0.m(((byte)v13)) || v13 + 0x70 + (v6 << 28) >> 30 != 0 || n0.m(((byte)v15)) || n0.m(((byte)v16))) {
                    throw zzjq.zzd();
                }
                int v17 = (v13 & 0x3F) << 12 | (v6 & 7) << 18 | (v15 & 0x3F) << 6 | v16 & 0x3F;
                arr_c[v3] = (char)((v17 >>> 10) + 0xD7C0);
                arr_c[v3 + 1] = (char)((v17 & 0x3FF) + 0xDC00);
                v3 += 2;
                continue;
            }
            throw zzjq.zzd();
        }
        return new String(arr_c, 0, v3);
    }

    public static boolean e(byte[] arr_b, int v, int v1) {
        j5.a.getClass();
        return d.c(arr_b, v, v1);
    }
}

