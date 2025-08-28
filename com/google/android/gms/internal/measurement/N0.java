package com.google.android.gms.internal.measurement;

public abstract class n0 {
    public static final m0 a;
    public static final Q4 b;
    public static final S4 c;

    static {
        n0.a = new m0();  // 初始化器: Ljava/lang/Object;-><init>()V
        n0.b = new Q4();  // 初始化器: Ljava/lang/Object;-><init>()V
        n0.c = new S4();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static double a(int v, byte[] arr_b) {
        return Double.longBitsToDouble(n0.s(v, arr_b));
    }

    public static int b(int v, byte[] arr_b, int v1, int v2, j3 j30) {
        if(v >>> 3 != 0) {
            switch(v & 7) {
                case 0: {
                    return n0.r(arr_b, v1, j30);
                }
                case 1: {
                    return v1 + 8;
                }
                case 2: {
                    return n0.q(arr_b, v1, j30) + j30.zza;
                }
                case 3: {
                    int v3 = v & -8 | 4;
                    int v4 = 0;
                    while(v1 < v2) {
                        v1 = n0.q(arr_b, v1, j30);
                        v4 = j30.zza;
                        if(v4 == v3) {
                            break;
                        }
                        v1 = n0.b(v4, arr_b, v1, v2, j30);
                    }
                    if(v1 > v2 || v4 != v3) {
                        throw zzjq.zzg();
                    }
                    return v1;
                }
                case 5: {
                    return v1 + 4;
                }
                default: {
                    throw zzjq.zzc();
                }
            }
        }
        throw zzjq.zzc();
    }

    public static int c(int v, byte[] arr_b, int v1, int v2, Y3 y30, j3 j30) {
        int v3 = n0.q(arr_b, v1, j30);
        ((T3)y30).zzd(j30.zza);
        while(v3 < v2) {
            int v4 = n0.q(arr_b, v3, j30);
            if(v != j30.zza) {
                break;
            }
            v3 = n0.q(arr_b, v4, j30);
            ((T3)y30).zzd(j30.zza);
        }
        return v3;
    }

    public static int d(int v, byte[] arr_b, int v1, int v2, Y4 y40, j3 j30) {
        if(v >>> 3 != 0) {
            switch(v & 7) {
                case 0: {
                    int v3 = n0.r(arr_b, v1, j30);
                    y40.b(v, j30.zzb);
                    return v3;
                }
                case 1: {
                    y40.b(v, n0.s(v1, arr_b));
                    return v1 + 8;
                }
                case 2: {
                    int v4 = n0.q(arr_b, v1, j30);
                    int v5 = j30.zza;
                    if(v5 < 0) {
                        throw zzjq.zzf();
                    }
                    if(v5 > arr_b.length - v4) {
                        throw zzjq.zzh();
                    }
                    if(v5 == 0) {
                        y40.b(v, zzhu.zza);
                        return v4;
                    }
                    y40.b(v, zzhu.zza(arr_b, v4, v5));
                    return v4 + v5;
                }
                case 3: {
                    Y4 y41 = Y4.d();
                    int v6 = v & -8 | 4;
                    int v7 = 0;
                    while(v1 < v2) {
                        int v8 = n0.q(arr_b, v1, j30);
                        int v9 = j30.zza;
                        v7 = v9;
                        if(v9 == v6) {
                            v1 = v8;
                            if(true) {
                                break;
                            }
                        }
                        else {
                            int v10 = n0.d(v7, arr_b, v8, v2, y41, j30);
                            v7 = v9;
                            v1 = v10;
                        }
                    }
                    if(v1 > v2 || v7 != v6) {
                        throw zzjq.zzg();
                    }
                    y40.b(v, y41);
                    return v1;
                }
                case 5: {
                    y40.b(v, n0.p(v1, arr_b));
                    return v1 + 4;
                }
                default: {
                    throw zzjq.zzc();
                }
            }
        }
        throw zzjq.zzc();
    }

    public static int e(int v, byte[] arr_b, int v1, j3 j30) {
        int v2 = arr_b[v1];
        if(v2 >= 0) {
            j30.zza = v & 0x7F | v2 << 7;
            return v1 + 1;
        }
        int v3 = v & 0x7F | (v2 & 0x7F) << 7;
        int v4 = arr_b[v1 + 1];
        if(v4 >= 0) {
            j30.zza = v3 | v4 << 14;
            return v1 + 2;
        }
        int v5 = v3 | (v4 & 0x7F) << 14;
        int v6 = arr_b[v1 + 2];
        if(v6 >= 0) {
            j30.zza = v5 | v6 << 21;
            return v1 + 3;
        }
        int v7 = v5 | (v6 & 0x7F) << 21;
        int v8 = v1 + 4;
        int v9 = arr_b[v1 + 3];
        if(v9 >= 0) {
            j30.zza = v7 | v9 << 28;
            return v8;
        }
        while(arr_b[v8] < 0) {
            ++v8;
        }
        j30.zza = v7 | (v9 & 0x7F) << 28;
        return v8 + 1;
    }

    public static int f(I4 i40, int v, byte[] arr_b, int v1, int v2, Y3 y30, j3 j30) {
        Object object0 = i40.zza();
        int v3 = n0.i(object0, i40, arr_b, v1, v2, j30);
        i40.zzc(object0);
        j30.zzc = object0;
        y30.add(object0);
        while(v3 < v2) {
            int v4 = n0.q(arr_b, v3, j30);
            if(v != j30.zza) {
                break;
            }
            Object object1 = i40.zza();
            int v5 = n0.i(object1, i40, arr_b, v4, v2, j30);
            i40.zzc(object1);
            j30.zzc = object1;
            y30.add(object1);
            v3 = v5;
        }
        return v3;
    }

    public static int g(I4 i40, byte[] arr_b, int v, int v1, int v2, j3 j30) {
        Object object0 = i40.zza();
        int v3 = n0.h(object0, i40, arr_b, v, v1, v2, j30);
        i40.zzc(object0);
        j30.zzc = object0;
        return v3;
    }

    public static int h(Object object0, I4 i40, byte[] arr_b, int v, int v1, int v2, j3 j30) {
        int v3 = ((v4)i40).b(object0, arr_b, v, v1, v2, j30);
        j30.zzc = object0;
        return v3;
    }

    public static int i(Object object0, I4 i40, byte[] arr_b, int v, int v1, j3 j30) {
        int v2 = v + 1;
        int v3 = arr_b[v];
        if(v3 < 0) {
            v2 = n0.e(v3, arr_b, v2, j30);
            v3 = j30.zza;
        }
        if(v3 < 0 || v3 > v1 - v2) {
            throw zzjq.zzh();
        }
        int v4 = v3 + v2;
        i40.zza(object0, arr_b, v2, v4, j30);
        j30.zzc = object0;
        return v4;
    }

    public static int j(byte[] arr_b, int v, j3 j30) {
        int v1 = n0.q(arr_b, v, j30);
        int v2 = j30.zza;
        if(v2 < 0) {
            throw zzjq.zzf();
        }
        if(v2 > arr_b.length - v1) {
            throw zzjq.zzh();
        }
        if(v2 == 0) {
            j30.zzc = zzhu.zza;
            return v1;
        }
        j30.zzc = zzhu.zza(arr_b, v1, v2);
        return v1 + v2;
    }

    public static int k(byte[] arr_b, int v, Y3 y30, j3 j30) {
        int v1 = n0.q(arr_b, v, j30);
        int v2 = j30.zza + v1;
        while(v1 < v2) {
            v1 = n0.q(arr_b, v1, j30);
            ((T3)y30).zzd(j30.zza);
        }
        if(v1 != v2) {
            throw zzjq.zzh();
        }
        return v1;
    }

    public static String l(zzhu zzhu0) {
        W4 w40 = new W4(zzhu0);
        StringBuilder stringBuilder0 = new StringBuilder(w40.zza());
        for(int v = 0; v < w40.zza(); ++v) {
            int v1 = w40.zza(v);
            switch(v1) {
                case 7: {
                    stringBuilder0.append("\\a");
                    break;
                }
                case 8: {
                    stringBuilder0.append("\\b");
                    break;
                }
                case 9: {
                    stringBuilder0.append("\\t");
                    break;
                }
                case 10: {
                    stringBuilder0.append("\\n");
                    break;
                }
                case 11: {
                    stringBuilder0.append("\\v");
                    break;
                }
                case 12: {
                    stringBuilder0.append("\\f");
                    break;
                }
                case 13: {
                    stringBuilder0.append("\\r");
                    break;
                }
                case 34: {
                    stringBuilder0.append("\\\"");
                    break;
                }
                case 39: {
                    stringBuilder0.append("\\\'");
                    break;
                }
                case 92: {
                    stringBuilder0.append("\\\\");
                    break;
                }
                default: {
                    if(v1 < 0x20 || v1 > 0x7E) {
                        stringBuilder0.append('\\');
                        stringBuilder0.append(((char)((v1 >>> 6 & 3) + 0x30)));
                        stringBuilder0.append(((char)((v1 >>> 3 & 7) + 0x30)));
                        stringBuilder0.append(((char)((v1 & 7) + 0x30)));
                    }
                    else {
                        stringBuilder0.append(((char)v1));
                    }
                }
            }
        }
        return stringBuilder0.toString();
    }

    public static boolean m(byte b) {
        return b > -65;
    }

    public static float n(int v, byte[] arr_b) {
        return Float.intBitsToFloat(n0.p(v, arr_b));
    }

    public static int o(byte[] arr_b, int v, j3 j30) {
        int v1 = n0.q(arr_b, v, j30);
        int v2 = j30.zza;
        if(v2 < 0) {
            throw zzjq.zzf();
        }
        if(v2 == 0) {
            j30.zzc = "";
            return v1;
        }
        j30.zzc = j5.d(arr_b, v1, v2);
        return v1 + v2;
    }

    public static int p(int v, byte[] arr_b) {
        return (arr_b[v + 3] & 0xFF) << 24 | (arr_b[v] & 0xFF | (arr_b[v + 1] & 0xFF) << 8 | (arr_b[v + 2] & 0xFF) << 16);
    }

    public static int q(byte[] arr_b, int v, j3 j30) {
        int v1 = arr_b[v];
        if(v1 >= 0) {
            j30.zza = v1;
            return v + 1;
        }
        return n0.e(v1, arr_b, v + 1, j30);
    }

    public static int r(byte[] arr_b, int v, j3 j30) {
        long v1 = (long)arr_b[v];
        if(v1 >= 0L) {
            j30.zzb = v1;
            return v + 1;
        }
        int v2 = v + 2;
        int v3 = arr_b[v + 1];
        long v4 = v1 & 0x7FL | ((long)(v3 & 0x7F)) << 7;
        int v5 = 7;
        while(v3 < 0) {
            int v6 = arr_b[v2];
            v5 += 7;
            v4 |= ((long)(v6 & 0x7F)) << v5;
            v3 = v6;
            ++v2;
        }
        j30.zzb = v4;
        return v2;
    }

    public static long s(int v, byte[] arr_b) {
        return (((long)arr_b[v + 7]) & 0xFFL) << 56 | (((long)arr_b[v]) & 0xFFL | (((long)arr_b[v + 1]) & 0xFFL) << 8 | (((long)arr_b[v + 2]) & 0xFFL) << 16 | (((long)arr_b[v + 3]) & 0xFFL) << 24 | (((long)arr_b[v + 4]) & 0xFFL) << 0x20 | (((long)arr_b[v + 5]) & 0xFFL) << 40 | (((long)arr_b[v + 6]) & 0xFFL) << 0x30);
    }
}

