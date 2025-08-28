package com.google.android.gms.internal.measurement;

import androidx.compose.ui.contentcapture.a;
import com.google.common.base.z;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import java.util.Map.Entry;
import sun.misc.Unsafe;

public final class v4 implements I4 {
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final r4 e;
    public final boolean f;
    public final boolean g;
    public final int[] h;
    public final int i;
    public final int j;
    public final y4 k;
    public final f4 l;
    public final Z4 m;
    public final D3 n;
    public final o4 o;
    public static final int[] p;
    public static final Unsafe q;

    static {
        v4.p = new int[0];
        v4.q = i5.j();
    }

    public v4(int[] arr_v, Object[] arr_object, int v, int v1, r4 r40, int[] arr_v1, int v2, int v3, y4 y40, f4 f40, Z4 z40, D3 d30, o4 o40) {
        super();
        this.a = arr_v;
        this.b = arr_object;
        this.c = v;
        this.d = v1;
        this.g = r40 instanceof Q3;
        this.f = d30 != null && r40 instanceof N3;
        this.h = arr_v1;
        this.i = v2;
        this.j = v3;
        this.k = y40;
        this.l = f40;
        this.m = z40;
        this.n = d30;
        this.e = r40;
        this.o = o40;
    }

    public static void A(Object object0) {
        if(!v4.B(object0)) {
            throw new IllegalArgumentException("Mutating immutable message: " + object0);
        }
    }

    public static boolean B(Object object0) {
        if(object0 == null) {
            return false;
        }
        return object0 instanceof Q3 ? ((Q3)object0).n() : true;
    }

    public final int a(int v, int v1) {
        int[] arr_v = this.a;
        int v2 = arr_v.length / 3 - 1;
        while(v1 <= v2) {
            int v3 = v2 + v1 >>> 1;
            int v4 = v3 * 3;
            int v5 = arr_v[v4];
            if(v == v5) {
                return v4;
            }
            if(v < v5) {
                v2 = v3 - 1;
            }
            else {
                v1 = v3 + 1;
            }
        }
        return -1;
    }

    public final int b(Object object0, byte[] arr_b, int v, int v1, int v2, j3 j30) {
        int v111;
        int v110;
        int v113;
        int v112;
        Unsafe unsafe11;
        int v105;
        int v104;
        Unsafe unsafe10;
        int v102;
        int v99;
        int v98;
        int v97;
        j3 j35;
        int v62;
        int v61;
        int v60;
        Unsafe unsafe5;
        int v59;
        int v88;
        int v70;
        int v69;
        int v68;
        Unsafe unsafe6;
        int v63;
        int v85;
        int v84;
        Unsafe unsafe7;
        int v83;
        int v76;
        int v58;
        int v56;
        int v55;
        int v54;
        j3 j34;
        v4 v42_1;
        int v53;
        Unsafe unsafe3;
        int v52;
        int v31;
        int v30;
        int v29;
        Unsafe unsafe2;
        j3 j33;
        int v36;
        int v35;
        int v34;
        int v47;
        int v42;
        int v41_1;
        int v40_1;
        int v38;
        int v28;
        Object object2;
        v4 v41;
        int v20;
        j3 j32;
        int v19;
        int v18;
        Unsafe unsafe1;
        int v17;
        int v16;
        int v11;
        v4 v40 = this;
        Object object1 = object0;
        int v3 = v2;
        j3 j31 = j30;
        v4.A(object0);
        Unsafe unsafe0 = v4.q;
        int v4 = v;
        int v5 = -1;
        int v6 = 0;
        int v7 = 0;
        int v8 = 0;
        int v9 = 0xFFFFF;
        while(true) {
            if(v4 >= v1) {
                goto label_1079;
            }
            int v10 = arr_b[v4];
            if(v10 < 0) {
                v11 = n0.e(v10, arr_b, v4 + 1, j31);
                v7 = j31.zza;
            }
            else {
                v7 = v10;
                v11 = v4 + 1;
            }
            int v12 = v7 >>> 3;
            int v13 = v7 & 7;
            int v14 = v40.d;
            int v15 = v40.c;
            if(v12 > v5) {
                v16 = v12 < v15 || v12 > v14 ? -1 : v40.a(v12, v6 / 3);
            }
            else {
                v16 = v12 < v15 || v12 > v14 ? -1 : v40.a(v12, 0);
            }
            if(v16 == -1) {
                v17 = v2;
                unsafe1 = unsafe0;
                v18 = v9;
                v6 = 0;
                v19 = v12;
                j32 = j31;
                v20 = v11;
                v41 = v40;
                object2 = object1;
            }
            else {
                int[] arr_v = v40.a;
                int v21 = arr_v[v16 + 1];
                int v22 = (v21 & 0xFF00000) >>> 20;
                int v23 = v21;
                long v24 = (long)(v21 & 0xFFFFF);
                if(v22 <= 17) {
                    int v25 = arr_v[v16 + 2];
                    int v26 = 1 << (v25 >>> 20);
                    int v27 = v25 & 0xFFFFF;
                    if(v27 == v9) {
                        v28 = v8;
                        v18 = v9;
                    }
                    else {
                        if(v9 != 0xFFFFF) {
                            unsafe0.putInt(object1, ((long)v9), v8);
                        }
                        v28 = v27 == 0xFFFFF ? 0 : unsafe0.getInt(object1, ((long)v27));
                        v18 = v27;
                    }
                    switch(v22) {
                        case 0: {
                            j33 = j31;
                            unsafe2 = unsafe0;
                            v29 = v16;
                            v30 = v11;
                            v31 = v7;
                            v19 = v12;
                            if(v13 == 1) {
                                i5.d(object1, v24, n0.a(v30, arr_b));
                                v4 = v30 + 8;
                                goto label_83;
                            }
                            break;
                        }
                        case 1: {
                            j33 = j31;
                            unsafe2 = unsafe0;
                            v29 = v16;
                            v30 = v11;
                            v31 = v7;
                            v19 = v12;
                            if(v13 == 5) {
                                i5.e(object1, v24, n0.n(v30, arr_b));
                                v4 = v30 + 4;
                            label_83:
                                v8 = v28 | v26;
                                v40 = this;
                                v5 = v19;
                                j31 = j33;
                                unsafe0 = unsafe2;
                                v6 = v29;
                                v9 = v18;
                                v7 = v31;
                                goto label_794;
                            }
                            break;
                        }
                        case 2: 
                        case 3: {
                            j33 = j31;
                            unsafe2 = unsafe0;
                            v29 = v16;
                            v30 = v11;
                            if(v13 == 0) {
                                int v32 = n0.r(arr_b, v30, j33);
                                unsafe2.putLong(object0, v24, j33.zzb);
                                v40 = this;
                                v3 = v2;
                                j31 = j33;
                                unsafe0 = unsafe2;
                                v4 = v32;
                                v6 = v29;
                                v9 = v18;
                                v8 = v28 | v26;
                                v5 = v12;
                                continue;
                            }
                            else {
                                v19 = v12;
                                v31 = v7;
                                break;
                            }
                            goto label_112;
                        }
                        case 7: {
                            j33 = j31;
                            unsafe2 = unsafe0;
                            v34 = v16;
                            v30 = v11;
                            v35 = v7;
                            v36 = v12;
                            if(v13 == 0) {
                                int v37 = n0.r(arr_b, v30, j33);
                                i5.n(object1, v24, j33.zzb != 0L);
                                v8 = v28 | v26;
                                v4 = v37;
                                goto label_194;
                            }
                            goto label_205;
                        }
                        case 8: {
                            j33 = j31;
                            v34 = v16;
                            v30 = v11;
                            v35 = v7;
                            v36 = v12;
                            if(v13 == 2) {
                                if((v23 & 0x20000000) == 0) {
                                    v38 = n0.q(arr_b, v30, j33);
                                    int v39 = j33.zza;
                                    if(v39 < 0) {
                                        throw zzjq.zzf();
                                    }
                                    if(v39 == 0) {
                                        j33.zzc = "";
                                    }
                                    else {
                                        j33.zzc = new String(arr_b, v38, v39, S3.a);
                                        v38 += v39;
                                    }
                                label_190:
                                    unsafe2 = unsafe0;
                                    unsafe2.putObject(object1, v24, j33.zzc);
                                    v8 = v28 | v26;
                                    v4 = v38;
                                label_194:
                                    v5 = v36;
                                    v40 = this;
                                    v9 = v18;
                                    v3 = v2;
                                    v7 = v35;
                                    j31 = j33;
                                    v6 = v34;
                                    unsafe0 = unsafe2;
                                    continue;
                                }
                                else {
                                    v38 = n0.o(arr_b, v30, j33);
                                    goto label_190;
                                }
                                goto label_204;
                            }
                            else {
                            label_204:
                                unsafe2 = unsafe0;
                            }
                        label_205:
                            v29 = v34;
                            v19 = v36;
                            v31 = v35;
                            break;
                        }
                        case 9: {
                            j33 = j31;
                            v40_1 = v16;
                            v30 = v11;
                            v41_1 = v12;
                            v42 = v7;
                            if(v13 == 2) {
                                Object object3 = this.d(v40_1, object1);
                                int v43 = n0.i(object3, this.x(v40_1), arr_b, v30, v1, j30);
                                this.j(object1, v40_1, object3);
                                v3 = v2;
                                v4 = v43;
                                j31 = j33;
                                v40 = this;
                                v7 = v42;
                                v9 = v18;
                                v6 = v40_1;
                                v5 = v41_1;
                                v8 = v28 | v26;
                                continue;
                            }
                            goto label_246;
                        }
                        case 10: {
                            v3 = v2;
                            j33 = j31;
                            v40_1 = v16;
                            v30 = v11;
                            v41_1 = v12;
                            v42 = v7;
                            if(v13 == 2) {
                                int v44 = n0.j(arr_b, v30, j33);
                                unsafe0.putObject(object1, v24, j33.zzc);
                                v8 = v28 | v26;
                                v4 = v44;
                                v5 = v41_1;
                                v40 = this;
                                v9 = v18;
                                v7 = v42;
                                v6 = v40_1;
                                j31 = j33;
                                continue;
                            }
                        label_246:
                            v29 = v40_1;
                            unsafe2 = unsafe0;
                            v19 = v41_1;
                            v31 = v42;
                            break;
                        }
                        case 4: 
                        case 11: {
                        label_112:
                            j33 = j31;
                            unsafe2 = unsafe0;
                            v29 = v16;
                            v30 = v11;
                            if(v13 == 0) {
                                int v33 = n0.q(arr_b, v30, j33);
                                unsafe2.putInt(object1, v24, j33.zza);
                                v8 = v28 | v26;
                                v40 = this;
                                v4 = v33;
                                v5 = v12;
                                j31 = j33;
                                unsafe0 = unsafe2;
                                v6 = v29;
                                v9 = v18;
                                goto label_794;
                            }
                            else {
                                v19 = v12;
                                v31 = v7;
                                break;
                            }
                            goto label_131;
                        }
                        case 12: {
                            v3 = v2;
                            j33 = j31;
                            v30 = v11;
                            if(v13 == 0) {
                                int v45 = n0.q(arr_b, v30, j33);
                                int v46 = j33.zza;
                                X3 x30 = this.w(v16);
                                if((v23 & 0x80000000) != 0 && x30 != null && !x30.zza(v46)) {
                                    v47 = v7;
                                    v4.y(object0).b(v47, ((long)v46));
                                    v4 = v45;
                                    v5 = v12;
                                    v8 = v28;
                                }
                                else {
                                    v47 = v7;
                                    unsafe0.putInt(object1, v24, v46);
                                    v8 = v28 | v26;
                                    v4 = v45;
                                    v5 = v12;
                                }
                                v40 = this;
                                v7 = v47;
                                v9 = v18;
                                v6 = v16;
                                j31 = j33;
                                continue;
                            }
                            else {
                                v29 = v16;
                                unsafe2 = unsafe0;
                                v19 = v12;
                                v31 = v7;
                                break;
                            }
                            goto label_281;
                        }
                        case 6: 
                        case 13: {
                            j33 = j31;
                            unsafe2 = unsafe0;
                            v34 = v16;
                            v30 = v11;
                            v35 = v7;
                            v36 = v12;
                            if(v13 == 5) {
                                unsafe2.putInt(object1, v24, n0.p(v30, arr_b));
                                v4 = v30 + 4;
                                v8 = v28 | v26;
                                goto label_194;
                            }
                            goto label_205;
                        }
                        case 5: 
                        case 14: {
                        label_131:
                            j33 = j31;
                            unsafe2 = unsafe0;
                            v34 = v16;
                            v30 = v11;
                            v35 = v7;
                            v36 = v12;
                            if(v13 == 1) {
                                v5 = v36;
                                unsafe2.putLong(object0, v24, n0.s(v30, arr_b));
                                v8 = v28 | v26;
                                v40 = this;
                                v3 = v2;
                                j31 = j33;
                                unsafe0 = unsafe2;
                                v6 = v34;
                                v7 = v35;
                                v9 = v18;
                                v4 = v30 + 8;
                                continue;
                            }
                            goto label_205;
                        }
                        case 15: {
                        label_281:
                            v3 = v2;
                            j33 = j31;
                            v30 = v11;
                            if(v13 == 0) {
                                int v48 = n0.q(arr_b, v30, j33);
                                unsafe0.putInt(object1, v24, -(j33.zza & 1) ^ j33.zza >>> 1);
                                v8 = v28 | v26;
                                v40 = this;
                                v4 = v48;
                                v5 = v12;
                                j31 = j33;
                                v9 = v18;
                                v6 = v16;
                                continue;
                            }
                            else {
                                v19 = v12;
                                unsafe2 = unsafe0;
                                v31 = v7;
                                v29 = v16;
                                break;
                            }
                            goto label_300;
                        }
                        case 16: {
                        label_300:
                            v30 = v11;
                            if(v13 == 0) {
                                int v49 = n0.r(arr_b, v30, j31);
                                unsafe0.putLong(object0, v24, -(j31.zzb & 1L) ^ j31.zzb >>> 1);
                                v8 = v28 | v26;
                                v40 = this;
                                v3 = v2;
                                v5 = v12;
                                v9 = v18;
                                v6 = v16;
                                v4 = v49;
                                continue;
                            }
                            else {
                                j33 = j31;
                                unsafe2 = unsafe0;
                                v29 = v16;
                                v31 = v7;
                                v19 = v12;
                                break;
                            }
                            goto label_318;
                        }
                        case 17: {
                        label_318:
                            if(v13 == 3) {
                                Object object4 = this.d(v16, object1);
                                v4 = n0.h(object4, this.x(v16), arr_b, v11, v1, v12 << 3 | 4, j30);
                                this.j(object1, v16, object4);
                                v8 = v28 | v26;
                                v3 = v2;
                                v40 = this;
                                v5 = v12;
                                v6 = v16;
                                v9 = v18;
                                continue;
                            }
                            else {
                                v30 = v11;
                                j33 = j31;
                                unsafe2 = unsafe0;
                                v29 = v16;
                                v31 = v7;
                                v19 = v12;
                            }
                            break;
                        }
                        default: {
                            j33 = j31;
                            unsafe2 = unsafe0;
                            v29 = v16;
                            v30 = v11;
                            v31 = v7;
                            v19 = v12;
                        }
                    }
                    v17 = v2;
                    unsafe1 = unsafe2;
                    v20 = v30;
                    v7 = v31;
                    v8 = v28;
                    object2 = object1;
                    v41 = this;
                    j32 = j33;
                    v6 = v29;
                }
                else {
                    v18 = v9;
                    int v50 = 10;
                    if(v22 == 27) {
                        if(v13 == 2) {
                            Y3 y30 = (Y3)unsafe0.getObject(object1, v24);
                            if(!y30.zzc()) {
                                int v51 = y30.size();
                                if(v51 != 0) {
                                    v50 = v51 << 1;
                                }
                                y30 = y30.zza(v50);
                                unsafe0.putObject(object1, v24, y30);
                            }
                            v4 = n0.f(v40.x(v16), v7, arr_b, v11, v1, y30, j30);
                            v5 = v12;
                            v6 = v16;
                            v9 = v18;
                            goto label_794;
                        }
                        else {
                            v52 = v8;
                            unsafe3 = unsafe0;
                            v53 = v7;
                            v42_1 = v40;
                            j34 = j31;
                            v54 = v12;
                            v55 = v11;
                            v56 = v16;
                            goto label_819;
                        }
                        goto label_370;
                    }
                    else {
                    label_370:
                        v52 = v8;
                        if(v22 <= 49) {
                            Unsafe unsafe4 = v4.q;
                            Y3 y31 = (Y3)unsafe4.getObject(object1, v24);
                            if(y31.zzc()) {
                                v58 = v11;
                            }
                            else {
                                int v57 = y31.size();
                                if(v57 != 0) {
                                    v50 = v57 << 1;
                                }
                                v58 = v11;
                                Y3 y32 = y31.zza(v50);
                                unsafe4.putObject(object1, v24, y32);
                                y31 = y32;
                            }
                            switch(v22) {
                                case 26: {
                                    unsafe6 = unsafe0;
                                    v60 = v7;
                                    Y3 y33 = y31;
                                    v68 = v58;
                                    v62 = v16;
                                    v69 = v12;
                                    j35 = j31;
                                    v42_1 = v40;
                                    if(v13 == 2) {
                                        if((0x20000000L & ((long)v23)) == 0L) {
                                            v76 = n0.q(arr_b, v68, j35);
                                            int v77 = j35.zza;
                                            if(v77 >= 0) {
                                                if(v77 == 0) {
                                                    y33.add("");
                                                    goto label_576;
                                                }
                                                else {
                                                    y33.add(new String(arr_b, v76, v77, S3.a));
                                                }
                                            alab1:
                                                while(true) {
                                                    v76 += v77;
                                                    while(true) {
                                                    label_576:
                                                        if(v76 >= v1) {
                                                            goto label_614;
                                                        }
                                                        int v78 = n0.q(arr_b, v76, j35);
                                                        if(v60 != j35.zza) {
                                                            goto label_614;
                                                        }
                                                        v76 = n0.q(arr_b, v78, j35);
                                                        v77 = j35.zza;
                                                        if(v77 < 0) {
                                                            break alab1;
                                                        }
                                                        if(v77 != 0) {
                                                            y33.add(new String(arr_b, v76, v77, S3.a));
                                                            break;
                                                        }
                                                        y33.add("");
                                                    }
                                                }
                                                throw zzjq.zzf();
                                            }
                                        }
                                        else {
                                            v76 = n0.q(arr_b, v68, j35);
                                            int v79 = j35.zza;
                                            if(v79 >= 0) {
                                                if(v79 == 0) {
                                                    y33.add("");
                                                    goto label_599;
                                                }
                                                else {
                                                    int v80 = v76 + v79;
                                                    if(!j5.e(arr_b, v76, v80)) {
                                                        throw zzjq.zzd();
                                                    }
                                                    y33.add(new String(arr_b, v76, v79, S3.a));
                                                alab2:
                                                    while(true) {
                                                        v76 = v80;
                                                        while(true) {
                                                        label_599:
                                                            if(v76 >= v1) {
                                                                goto label_614;
                                                            }
                                                            int v81 = n0.q(arr_b, v76, j35);
                                                            if(v60 != j35.zza) {
                                                                goto label_614;
                                                            }
                                                            v76 = n0.q(arr_b, v81, j35);
                                                            int v82 = j35.zza;
                                                            if(v82 < 0) {
                                                                throw zzjq.zzf();
                                                            }
                                                            if(v82 != 0) {
                                                                v80 = v76 + v82;
                                                                if(!j5.e(arr_b, v76, v80)) {
                                                                    break alab2;
                                                                }
                                                                y33.add(new String(arr_b, v76, v82, S3.a));
                                                                break;
                                                            }
                                                            y33.add("");
                                                        }
                                                    }
                                                    throw zzjq.zzd();
                                                label_614:
                                                    v61 = v68;
                                                    unsafe5 = unsafe6;
                                                    v59 = v69;
                                                    v63 = v76;
                                                    break;
                                                }
                                            }
                                        }
                                        throw zzjq.zzf();
                                    }
                                label_621:
                                    v61 = v68;
                                    unsafe5 = unsafe6;
                                    v59 = v69;
                                    goto label_744;
                                }
                                case 28: {
                                    v83 = v12;
                                    unsafe7 = unsafe0;
                                    v60 = v7;
                                    v84 = v58;
                                    v85 = v16;
                                    j35 = j31;
                                    if(v13 == 2) {
                                        v63 = n0.q(arr_b, v84, j35);
                                        int v86 = j35.zza;
                                        if(v86 < 0) {
                                            throw zzjq.zzf();
                                        }
                                        if(v86 > arr_b.length - v63) {
                                            throw zzjq.zzh();
                                        }
                                        if(v86 == 0) {
                                            y31.add(zzhu.zza);
                                            goto label_641;
                                        }
                                        else {
                                            y31.add(zzhu.zza(arr_b, v63, v86));
                                        }
                                    alab3:
                                        while(true) {
                                            v63 += v86;
                                            while(true) {
                                            label_641:
                                                if(v63 >= v1) {
                                                    goto label_655;
                                                }
                                                int v87 = n0.q(arr_b, v63, j35);
                                                if(v60 != j35.zza) {
                                                    goto label_655;
                                                }
                                                v63 = n0.q(arr_b, v87, j35);
                                                v86 = j35.zza;
                                                if(v86 < 0) {
                                                    throw zzjq.zzf();
                                                }
                                                if(v86 > arr_b.length - v63) {
                                                    break alab3;
                                                }
                                                if(v86 != 0) {
                                                    y31.add(zzhu.zza(arr_b, v63, v86));
                                                    break;
                                                }
                                                y31.add(zzhu.zza);
                                            }
                                        }
                                        throw zzjq.zzh();
                                    label_655:
                                        v42_1 = v40;
                                        goto label_721;
                                    }
                                    else {
                                        v42_1 = v40;
                                        goto label_740;
                                    }
                                    goto label_661;
                                }
                                case 18: 
                                case 35: {
                                    v59 = v12;
                                    unsafe5 = unsafe0;
                                    v60 = v7;
                                    v61 = v58;
                                    v62 = v16;
                                    j35 = j31;
                                    v42_1 = v40;
                                    if(v13 == 2) {
                                        a.C(y31);
                                        v63 = n0.q(arr_b, v61, j35);
                                        int v64 = j35.zza + v63;
                                        if(v63 < v64) {
                                            n0.a(v63, arr_b);
                                            throw null;
                                        }
                                        else if(v63 != v64) {
                                            throw zzjq.zzh();
                                        }
                                    }
                                    else {
                                        if(v13 != 1) {
                                            goto label_744;
                                        }
                                        a.C(y31);
                                        n0.a(v61, arr_b);
                                        throw null;
                                    }
                                    break;
                                }
                                case 19: 
                                case 36: {
                                    v59 = v12;
                                    unsafe5 = unsafe0;
                                    v60 = v7;
                                    v61 = v58;
                                    v62 = v16;
                                    j35 = j31;
                                    v42_1 = v40;
                                    if(v13 == 2) {
                                        a.C(y31);
                                        v63 = n0.q(arr_b, v61, j35);
                                        int v65 = j35.zza + v63;
                                        if(v63 < v65) {
                                            n0.n(v63, arr_b);
                                            throw null;
                                        }
                                        else if(v63 != v65) {
                                            throw zzjq.zzh();
                                        }
                                    }
                                    else {
                                        if(v13 != 5) {
                                            goto label_744;
                                        }
                                        a.C(y31);
                                        n0.n(v61, arr_b);
                                        throw null;
                                    }
                                    break;
                                }
                                case 20: 
                                case 21: 
                                case 37: 
                                case 38: {
                                    v59 = v12;
                                    unsafe5 = unsafe0;
                                    v60 = v7;
                                    v61 = v58;
                                    v62 = v16;
                                    j35 = j31;
                                    v42_1 = v40;
                                    if(v13 == 2) {
                                        i4 i40 = (i4)y31;
                                        v63 = n0.q(arr_b, v61, j35);
                                        int v66 = j35.zza + v63;
                                        while(v63 < v66) {
                                            v63 = n0.r(arr_b, v63, j35);
                                            i40.zza(j35.zzb);
                                        }
                                        if(v63 != v66) {
                                            throw zzjq.zzh();
                                        }
                                    }
                                    else {
                                        if(v13 == 0) {
                                            i4 i41 = (i4)y31;
                                            v63 = n0.r(arr_b, v61, j35);
                                            i41.zza(j35.zzb);
                                            while(v63 < v1) {
                                                int v67 = n0.q(arr_b, v63, j35);
                                                if(v60 != j35.zza) {
                                                    break;
                                                }
                                                v63 = n0.r(arr_b, v67, j35);
                                                i41.zza(j35.zzb);
                                            }
                                            break;
                                        }
                                        goto label_744;
                                    }
                                    break;
                                }
                                case 25: 
                                case 42: {
                                    unsafe6 = unsafe0;
                                    v60 = v7;
                                    v68 = v58;
                                    v62 = v16;
                                    v69 = v12;
                                    j35 = j31;
                                    v42_1 = v40;
                                    if(v13 == 2) {
                                        a.C(y31);
                                        v70 = n0.q(arr_b, v68, j35);
                                        int v75 = j35.zza + v70;
                                        if(v70 >= v75) {
                                            if(v70 != v75) {
                                                throw zzjq.zzh();
                                            }
                                        label_546:
                                            v61 = v68;
                                            unsafe5 = unsafe6;
                                            v63 = v70;
                                            v59 = v69;
                                            break;
                                        }
                                        n0.r(arr_b, v70, j35);
                                        throw null;
                                    }
                                    else if(v13 == 0) {
                                        a.C(y31);
                                        n0.r(arr_b, v68, j35);
                                        throw null;
                                    }
                                    goto label_621;
                                }
                                case 22: 
                                case 29: 
                                case 39: 
                                case 43: {
                                    unsafe6 = unsafe0;
                                    v60 = v7;
                                    v68 = v58;
                                    v62 = v16;
                                    v69 = v12;
                                    j35 = j31;
                                    v42_1 = v40;
                                    if(v13 == 2) {
                                        v70 = n0.k(arr_b, v68, y31, j35);
                                        goto label_546;
                                    }
                                    else if(v13 == 0) {
                                        v61 = v68;
                                        unsafe5 = unsafe6;
                                        v59 = v69;
                                        v63 = n0.c(v60, arr_b, v61, v1, y31, j30);
                                        break;
                                    }
                                    goto label_621;
                                }
                                case 30: 
                                case 44: {
                                label_661:
                                    v83 = v12;
                                    unsafe7 = unsafe0;
                                    v60 = v7;
                                    j35 = j31;
                                    v84 = v58;
                                    v85 = v16;
                                    if(v13 == 2) {
                                        v88 = n0.k(arr_b, v84, y31, j35);
                                        goto label_672;
                                    }
                                    else if(v13 == 0) {
                                        v88 = n0.c(v60, arr_b, v84, v1, y31, j30);
                                    label_672:
                                        K4.e(object0, v83, y31, this.w(v85), null, this.m);
                                        v63 = v88;
                                        v42_1 = this;
                                        v62 = v85;
                                        goto label_735;
                                    }
                                    goto label_739;
                                }
                                case 24: 
                                case 0x1F: 
                                case 41: 
                                case 45: {
                                    unsafe6 = unsafe0;
                                    v60 = v7;
                                    v68 = v58;
                                    v62 = v16;
                                    v69 = v12;
                                    j35 = j31;
                                    v42_1 = v40;
                                    if(v13 == 2) {
                                        T3 t30 = (T3)y31;
                                        v70 = n0.q(arr_b, v68, j35);
                                        int v73 = j35.zza + v70;
                                        while(v70 < v73) {
                                            t30.zzd(n0.p(v70, arr_b));
                                            v70 += 4;
                                        }
                                        if(v70 != v73) {
                                            throw zzjq.zzh();
                                        }
                                        goto label_546;
                                    }
                                    else if(v13 == 5) {
                                        T3 t31 = (T3)y31;
                                        t31.zzd(n0.p(v68, arr_b));
                                        for(v70 = v68 + 4; v70 < v1; v70 = v74 + 4) {
                                            int v74 = n0.q(arr_b, v70, j35);
                                            if(v60 != j35.zza) {
                                                break;
                                            }
                                            t31.zzd(n0.p(v74, arr_b));
                                        }
                                        goto label_546;
                                    }
                                    goto label_621;
                                }
                                case 23: 
                                case 0x20: 
                                case 40: 
                                case 46: {
                                    unsafe6 = unsafe0;
                                    v60 = v7;
                                    v68 = v58;
                                    v62 = v16;
                                    v69 = v12;
                                    j35 = j31;
                                    v42_1 = v40;
                                    if(v13 == 2) {
                                        i4 i42 = (i4)y31;
                                        v70 = n0.q(arr_b, v68, j35);
                                        int v71 = j35.zza + v70;
                                        while(v70 < v71) {
                                            i42.zza(n0.s(v70, arr_b));
                                            v70 += 8;
                                        }
                                        if(v70 != v71) {
                                            throw zzjq.zzh();
                                        }
                                        goto label_546;
                                    }
                                    else if(v13 == 1) {
                                        i4 i43 = (i4)y31;
                                        i43.zza(n0.s(v68, arr_b));
                                        for(v70 = v68 + 8; v70 < v1; v70 = v72 + 8) {
                                            int v72 = n0.q(arr_b, v70, j35);
                                            if(v60 != j35.zza) {
                                                break;
                                            }
                                            i43.zza(n0.s(v72, arr_b));
                                        }
                                        goto label_546;
                                    }
                                    goto label_621;
                                }
                                case 33: 
                                case 0x2F: {
                                    v83 = v12;
                                    unsafe7 = unsafe0;
                                    v60 = v7;
                                    j35 = j31;
                                    v84 = v58;
                                    v85 = v16;
                                    if(v13 == 2) {
                                        T3 t32 = (T3)y31;
                                        v63 = n0.q(arr_b, v84, j35);
                                        int v89 = j35.zza + v63;
                                        while(v63 < v89) {
                                            v63 = n0.q(arr_b, v63, j35);
                                            t32.zzd(-(j35.zza & 1) ^ j35.zza >>> 1);
                                        }
                                        if(v63 != v89) {
                                            throw zzjq.zzh();
                                        }
                                        goto label_720;
                                    }
                                    else if(v13 == 0) {
                                        T3 t33 = (T3)y31;
                                        v63 = n0.q(arr_b, v84, j35);
                                        t33.zzd(-(j35.zza & 1) ^ j35.zza >>> 1);
                                        while(v63 < v1) {
                                            int v90 = n0.q(arr_b, v63, j35);
                                            if(v60 != j35.zza) {
                                                break;
                                            }
                                            v63 = n0.q(arr_b, v90, j35);
                                            t33.zzd(-(j35.zza & 1) ^ j35.zza >>> 1);
                                        }
                                        goto label_720;
                                    }
                                    goto label_739;
                                }
                                case 34: 
                                case 0x30: {
                                    v83 = v12;
                                    unsafe7 = unsafe0;
                                    v60 = v7;
                                    j35 = j31;
                                    v84 = v58;
                                    v85 = v16;
                                    if(v13 == 2) {
                                        i4 i44 = (i4)y31;
                                        v63 = n0.q(arr_b, v84, j35);
                                        int v91 = j35.zza + v63;
                                        while(v63 < v91) {
                                            v63 = n0.r(arr_b, v63, j35);
                                            i44.zza(-(j35.zzb & 1L) ^ j35.zzb >>> 1);
                                        }
                                        if(v63 != v91) {
                                            throw zzjq.zzh();
                                        }
                                    label_720:
                                        v42_1 = this;
                                    label_721:
                                        v62 = v85;
                                        goto label_735;
                                    }
                                    else if(v13 == 0) {
                                        i4 i45 = (i4)y31;
                                        v63 = n0.r(arr_b, v84, j35);
                                        i45.zza(-(j35.zzb & 1L) ^ j35.zzb >>> 1);
                                        while(v63 < v1) {
                                            int v92 = n0.q(arr_b, v63, j35);
                                            if(v60 != j35.zza) {
                                                break;
                                            }
                                            v63 = n0.r(arr_b, v92, j35);
                                            i45.zza(-(j35.zzb & 1L) ^ j35.zzb >>> 1);
                                        }
                                        v42_1 = this;
                                        v62 = v85;
                                    label_735:
                                        v61 = v84;
                                        unsafe5 = unsafe7;
                                        v59 = v83;
                                        break;
                                    }
                                label_739:
                                    v42_1 = this;
                                label_740:
                                    v62 = v85;
                                    v61 = v84;
                                    unsafe5 = unsafe7;
                                    v59 = v83;
                                label_744:
                                    v63 = v61;
                                    break;
                                }
                                case 49: {
                                    if(v13 == 3) {
                                        I4 i46 = v40.x(v16);
                                        int v93 = v7 & -8 | 4;
                                        v60 = v7;
                                        j35 = j31;
                                        v63 = n0.g(i46, arr_b, v58, v1, v93, j30);
                                        y31.add(j35.zzc);
                                        while(v63 < v1) {
                                            int v94 = n0.q(arr_b, v63, j35);
                                            if(v60 != j35.zza) {
                                                break;
                                            }
                                            v63 = n0.g(i46, arr_b, v94, v1, v93, j30);
                                            y31.add(j35.zzc);
                                        }
                                        v42_1 = this;
                                        v62 = v16;
                                        v59 = v12;
                                        v61 = v58;
                                        unsafe5 = unsafe0;
                                    }
                                    else {
                                        v60 = v7;
                                        v59 = v12;
                                        unsafe5 = unsafe0;
                                        j35 = j31;
                                        v61 = v58;
                                        v62 = v16;
                                        v42_1 = this;
                                        v63 = v61;
                                    }
                                    break;
                                }
                                default: {
                                    v59 = v12;
                                    unsafe5 = unsafe0;
                                    v60 = v7;
                                    v61 = v58;
                                    v62 = v16;
                                    j35 = j31;
                                    v42_1 = v40;
                                    goto label_744;
                                }
                            }
                            if(v63 == v61) {
                                v17 = v2;
                                v20 = v63;
                                j32 = j35;
                                v6 = v62;
                                v19 = v59;
                                unsafe1 = unsafe5;
                                v8 = v52;
                                object2 = object0;
                                v7 = v60;
                                goto label_828;
                            }
                            else {
                                j31 = j35;
                                v6 = v62;
                                v5 = v59;
                                unsafe0 = unsafe5;
                                v9 = v18;
                                v8 = v52;
                                v4 = v63;
                                v40 = v42_1;
                                v7 = v60;
                                object1 = object0;
                            }
                        label_794:
                            v3 = v2;
                            continue;
                        }
                        else {
                            unsafe3 = unsafe0;
                            v54 = v12;
                            v55 = v11;
                            v56 = v16;
                            j34 = j31;
                            v42_1 = v40;
                            if(v22 == 50) {
                                if(v13 == 2) {
                                    Unsafe unsafe8 = v4.q;
                                    Object object5 = v42_1.z(v56);
                                    Object object6 = unsafe8.getObject(object0, v24);
                                    n4 n40 = (n4)v42_1.o;
                                    if(n40.zzf(object6)) {
                                        Object object7 = n40.zzb(object5);
                                        n40.zza(object7, object6);
                                        unsafe8.putObject(object0, v24, object7);
                                    }
                                    n40.zza(object5);
                                    int v95 = n0.q(arr_b, v55, j34);
                                    if(!(j34.zza >= 0 && j34.zza <= v1 - v95)) {
                                        throw zzjq.zzh();
                                    }
                                    throw null;
                                }
                                object1 = object0;
                                v53 = v7;
                            label_819:
                                v17 = v2;
                                v7 = v53;
                                v6 = v56;
                                v19 = v54;
                                unsafe1 = unsafe3;
                                v20 = v55;
                                v8 = v52;
                                j32 = j34;
                                object2 = object1;
                            label_828:
                                v41 = v42_1;
                            }
                            else {
                                unsafe1 = unsafe3;
                                Unsafe unsafe9 = v4.q;
                                long v96 = (long)(arr_v[v56 + 2] & 0xFFFFF);
                                switch(v22) {
                                    case 51: {
                                        v19 = v54;
                                        v97 = v7;
                                        v98 = v55;
                                        j32 = j30;
                                        object2 = object0;
                                        v41 = v42_1;
                                        if(v13 == 1) {
                                            unsafe9.putObject(object2, v24, n0.a(v98, arr_b));
                                            v4 = v98 + 8;
                                            unsafe9.putInt(object2, v96, v19);
                                            goto label_1041;
                                        }
                                        break;
                                    }
                                    case 52: {
                                        v19 = v54;
                                        v97 = v7;
                                        v98 = v55;
                                        j32 = j30;
                                        object2 = object0;
                                        v41 = v42_1;
                                        if(v13 == 5) {
                                            unsafe9.putObject(object2, v24, n0.n(v98, arr_b));
                                            v4 = v98 + 4;
                                            unsafe9.putInt(object2, v96, v19);
                                            goto label_1041;
                                        }
                                        break;
                                    }
                                    case 53: 
                                    case 54: {
                                        v19 = v54;
                                        v97 = v7;
                                        v98 = v55;
                                        j32 = j30;
                                        object2 = object0;
                                        v41 = v42_1;
                                        if(v13 == 0) {
                                            v99 = n0.r(arr_b, v98, j32);
                                            unsafe9.putObject(object2, v24, j32.zzb);
                                            unsafe9.putInt(object2, v96, v19);
                                            goto label_911;
                                        }
                                        break;
                                    }
                                    case 58: {
                                        v19 = v54;
                                        v97 = v7;
                                        v98 = v55;
                                        j32 = j30;
                                        object2 = object0;
                                        v41 = v42_1;
                                        if(v13 == 0) {
                                            v99 = n0.r(arr_b, v98, j32);
                                            unsafe9.putObject(object2, v24, Boolean.valueOf(j32.zzb != 0L));
                                            unsafe9.putInt(object2, v96, v19);
                                        label_911:
                                            v4 = v99;
                                            goto label_1041;
                                        }
                                        break;
                                    }
                                    case 59: {
                                        v19 = v54;
                                        v97 = v7;
                                        v98 = v55;
                                        j32 = j30;
                                        object2 = object0;
                                        v41 = v42_1;
                                        if(v13 == 2) {
                                            v99 = n0.q(arr_b, v98, j32);
                                            int v100 = j32.zza;
                                            if(v100 == 0) {
                                                unsafe9.putObject(object2, v24, "");
                                            }
                                            else {
                                                if((v23 & 0x20000000) != 0 && !j5.e(arr_b, v99, v99 + v100)) {
                                                    throw zzjq.zzd();
                                                }
                                                unsafe9.putObject(object2, v24, new String(arr_b, v99, v100, S3.a));
                                                v99 += v100;
                                            }
                                            unsafe9.putInt(object2, v96, v19);
                                            v4 = v99;
                                            goto label_1041;
                                        }
                                        break;
                                    }
                                    case 60: {
                                        object2 = object0;
                                        j32 = j30;
                                        if(v13 == 2) {
                                            Object object8 = v42_1.e(object2, v54, v56);
                                            v97 = v7;
                                            v41 = v42_1;
                                            int v101 = n0.i(object8, v42_1.x(v56), arr_b, v55, v1, j30);
                                            v41.g(v54, object2, v56, object8);
                                            v4 = v101;
                                            v19 = v54;
                                            v98 = v55;
                                            goto label_1041;
                                        }
                                        else {
                                            v97 = v7;
                                            v41 = v42_1;
                                            v98 = v55;
                                            v19 = v54;
                                            break;
                                        }
                                        goto label_949;
                                    }
                                    case 61: {
                                    label_949:
                                        v102 = v55;
                                        unsafe10 = unsafe1;
                                        object2 = object0;
                                        j32 = j30;
                                        if(v13 == 2) {
                                            int v103 = n0.j(arr_b, v102, j32);
                                            unsafe9.putObject(object2, v24, j32.zzc);
                                            unsafe9.putInt(object2, v96, v54);
                                            v4 = v103;
                                            v98 = v102;
                                            v97 = v7;
                                            unsafe1 = unsafe10;
                                            goto label_1014;
                                        }
                                        goto label_1017;
                                    }
                                    case 55: 
                                    case 62: {
                                        v19 = v54;
                                        v97 = v7;
                                        v98 = v55;
                                        j32 = j30;
                                        object2 = object0;
                                        v41 = v42_1;
                                        if(v13 == 0) {
                                            v99 = n0.q(arr_b, v98, j32);
                                            unsafe9.putObject(object2, v24, j32.zza);
                                            unsafe9.putInt(object2, v96, v19);
                                            goto label_911;
                                        }
                                        break;
                                    }
                                    case 0x3F: {
                                        v104 = v56;
                                        v105 = v55;
                                        unsafe11 = unsafe1;
                                        object2 = object0;
                                        j32 = j30;
                                        if(v13 == 0) {
                                            int v106 = n0.q(arr_b, v105, j32);
                                            int v107 = j32.zza;
                                            X3 x31 = v42_1.w(v104);
                                            if(x31 == null || x31.zza(v107)) {
                                                unsafe9.putObject(object2, v24, v107);
                                                unsafe9.putInt(object2, v96, v54);
                                            }
                                            else {
                                                v4.y(object0).b(v7, ((long)v107));
                                            }
                                            v4 = v106;
                                            v98 = v105;
                                            v97 = v7;
                                            unsafe1 = unsafe11;
                                            v56 = v104;
                                            goto label_1014;
                                        }
                                        goto label_997;
                                    }
                                    case 57: 
                                    case 0x40: {
                                        v19 = v54;
                                        v97 = v7;
                                        v98 = v55;
                                        j32 = j30;
                                        object2 = object0;
                                        v41 = v42_1;
                                        if(v13 == 5) {
                                            unsafe9.putObject(object2, v24, n0.p(v98, arr_b));
                                            v4 = v98 + 4;
                                            unsafe9.putInt(object2, v96, v19);
                                            goto label_1041;
                                        }
                                        break;
                                    }
                                    case 56: 
                                    case 65: {
                                        v19 = v54;
                                        v97 = v7;
                                        v98 = v55;
                                        j32 = j30;
                                        object2 = object0;
                                        v41 = v42_1;
                                        if(v13 == 1) {
                                            unsafe9.putObject(object2, v24, n0.s(v98, arr_b));
                                            v4 = v98 + 8;
                                            unsafe9.putInt(object2, v96, v19);
                                            goto label_1041;
                                        }
                                        break;
                                    }
                                    case 66: {
                                        v104 = v56;
                                        v105 = v55;
                                        unsafe11 = unsafe1;
                                        object2 = object0;
                                        j32 = j30;
                                        if(v13 == 0) {
                                            int v108 = n0.q(arr_b, v105, j32);
                                            unsafe9.putObject(object2, v24, ((int)(-(j32.zza & 1) ^ j32.zza >>> 1)));
                                            unsafe9.putInt(object2, v96, v54);
                                            v4 = v108;
                                            v98 = v105;
                                            v97 = v7;
                                            unsafe1 = unsafe11;
                                            v56 = v104;
                                            goto label_1014;
                                        }
                                    label_997:
                                        v98 = v105;
                                        v97 = v7;
                                        unsafe1 = unsafe11;
                                        v56 = v104;
                                        goto label_1020;
                                    }
                                    case 67: {
                                        v102 = v55;
                                        unsafe10 = unsafe1;
                                        object2 = object0;
                                        j32 = j30;
                                        if(v13 == 0) {
                                            int v109 = n0.r(arr_b, v102, j32);
                                            unsafe9.putObject(object2, v24, ((long)(-(j32.zzb & 1L) ^ j32.zzb >>> 1)));
                                            unsafe9.putInt(object2, v96, v54);
                                            v98 = v102;
                                            v97 = v7;
                                            unsafe1 = unsafe10;
                                            v4 = v109;
                                        label_1014:
                                            v19 = v54;
                                            v41 = v42_1;
                                            goto label_1041;
                                        }
                                    label_1017:
                                        v98 = v102;
                                        v97 = v7;
                                        unsafe1 = unsafe10;
                                    label_1020:
                                        v19 = v54;
                                        v41 = v42_1;
                                        break;
                                    }
                                    case 68: {
                                        if(v13 == 3) {
                                            object2 = object0;
                                            Object object9 = v42_1.e(object2, v54, v56);
                                            v4 = n0.h(object9, v42_1.x(v56), arr_b, v55, v1, v7 & -8 | 4, j30);
                                            v42_1.g(v54, object2, v56, object9);
                                            j32 = j30;
                                            v98 = v55;
                                            v97 = v7;
                                            v19 = v54;
                                            v41 = v42_1;
                                            goto label_1041;
                                        }
                                    label_1034:
                                        object2 = object0;
                                        v19 = v54;
                                        v97 = v7;
                                        v41 = v42_1;
                                        v98 = v55;
                                        j32 = j30;
                                        break;
                                    }
                                    default: {
                                        goto label_1034;
                                    }
                                }
                                v4 = v98;
                            label_1041:
                                if(v4 == v98) {
                                    v17 = v2;
                                    v6 = v56;
                                    v20 = v4;
                                    v8 = v52;
                                    v7 = v97;
                                }
                                else {
                                    goto label_1068;
                                }
                            }
                        }
                    }
                }
            }
            if(v7 != v17 || v17 == 0) {
                if(v41.f) {
                    B3 b30 = j32.zzd;
                    if(b30 != B3.c) {
                        b30.zza(v41.e, v19);
                        v112 = v19;
                        v113 = n0.d(v7, arr_b, v20, v1, v4.y(object0), j30);
                    }
                }
                else {
                    v112 = v19;
                    v113 = n0.d(v7, arr_b, v20, v1, v4.y(object0), j30);
                }
                v3 = v17;
                j31 = j32;
                v5 = v112;
                v9 = v18;
                unsafe0 = unsafe1;
                v4 = v113;
                goto label_1076;
            label_1068:
                v7 = v97;
                v3 = v2;
                v6 = v56;
                j31 = j32;
                v5 = v19;
                v9 = v18;
                v8 = v52;
                unsafe0 = unsafe1;
            label_1076:
                object1 = object2;
                v40 = v41;
                continue;
            label_1079:
                unsafe1 = unsafe0;
                v17 = v3;
                v111 = v4;
                v41 = v40;
                object2 = object1;
                v110 = v8;
            }
            else {
                v110 = v8;
                v9 = v18;
                v111 = v20;
            }
            break;
        }
        if(v9 != 0xFFFFF) {
            unsafe1.putInt(object2, ((long)v9), v110);
        }
        for(int v114 = v41.i; v114 < v41.j; ++v114) {
            this.k(object0, v41.h[v114], null, v41.m, object0);
        }
        if(v17 == 0) {
            if(v111 != v1) {
                throw zzjq.zzg();
            }
            return v111;
        }
        if(v111 > v1 || v7 != v17) {
            throw zzjq.zzg();
        }
        return v111;
    }

    public static v4 c(G4 g40, y4 y40, f4 f40, Z4 z40, D3 d30, o4 o40) {
        int v94;
        Field field3;
        int v88;
        int v86;
        Class class1;
        int v85;
        int v84;
        int v83;
        int v82;
        int v81;
        int v80;
        int v79;
        Field field1;
        Field field0;
        int v76;
        int v75;
        int v74;
        int v69;
        int v63;
        int v14;
        int[] arr_v;
        int v13;
        int v12;
        int v11;
        int v10;
        int v9;
        int v8;
        int v2;
        String s = g40.a();
        int v = s.length();
        if(s.charAt(0) >= 0xD800) {
            for(int v1 = 1; true; v1 = v2) {
                v2 = v1 + 1;
                if(s.charAt(v1) < 0xD800) {
                    break;
                }
            }
        }
        else {
            v2 = 1;
        }
        int v3 = v2 + 1;
        int v4 = s.charAt(v2);
        if(v4 >= 0xD800) {
            int v5 = v4 & 0x1FFF;
            int v6 = 13;
            int v7;
            while((v7 = s.charAt(v3)) >= 0xD800) {
                v5 |= (v7 & 0x1FFF) << v6;
                v6 += 13;
                ++v3;
            }
            v4 = v5 | v7 << v6;
            ++v3;
        }
        if(v4 == 0) {
            v8 = 0;
            v9 = 0;
            v10 = 0;
            v11 = 0;
            v12 = 0;
            v13 = 0;
            arr_v = v4.p;
            v14 = 0;
        }
        else {
            int v15 = v3 + 1;
            int v16 = s.charAt(v3);
            if(v16 >= 0xD800) {
                int v17 = v16 & 0x1FFF;
                int v18 = 13;
                int v19;
                while((v19 = s.charAt(v15)) >= 0xD800) {
                    v17 |= (v19 & 0x1FFF) << v18;
                    v18 += 13;
                    ++v15;
                }
                v16 = v17 | v19 << v18;
                ++v15;
            }
            int v20 = v15 + 1;
            int v21 = s.charAt(v15);
            if(v21 >= 0xD800) {
                int v22 = v21 & 0x1FFF;
                int v23 = 13;
                int v24;
                while((v24 = s.charAt(v20)) >= 0xD800) {
                    v22 |= (v24 & 0x1FFF) << v23;
                    v23 += 13;
                    ++v20;
                }
                v21 = v22 | v24 << v23;
                ++v20;
            }
            int v25 = v20 + 1;
            int v26 = s.charAt(v20);
            if(v26 >= 0xD800) {
                int v27 = v26 & 0x1FFF;
                int v28 = 13;
                int v29;
                while((v29 = s.charAt(v25)) >= 0xD800) {
                    v27 |= (v29 & 0x1FFF) << v28;
                    v28 += 13;
                    ++v25;
                }
                v26 = v27 | v29 << v28;
                ++v25;
            }
            int v30 = v25 + 1;
            int v31 = s.charAt(v25);
            if(v31 >= 0xD800) {
                int v32 = v31 & 0x1FFF;
                int v33 = 13;
                int v34;
                while((v34 = s.charAt(v30)) >= 0xD800) {
                    v32 |= (v34 & 0x1FFF) << v33;
                    v33 += 13;
                    ++v30;
                }
                v31 = v32 | v34 << v33;
                ++v30;
            }
            int v35 = v30 + 1;
            v9 = s.charAt(v30);
            if(v9 >= 0xD800) {
                int v36 = v9 & 0x1FFF;
                int v37 = 13;
                int v38;
                while((v38 = s.charAt(v35)) >= 0xD800) {
                    v36 |= (v38 & 0x1FFF) << v37;
                    v37 += 13;
                    ++v35;
                }
                v9 = v36 | v38 << v37;
                ++v35;
            }
            int v39 = v35 + 1;
            v10 = s.charAt(v35);
            if(v10 >= 0xD800) {
                int v40 = v10 & 0x1FFF;
                int v41 = 13;
                int v42;
                while((v42 = s.charAt(v39)) >= 0xD800) {
                    v40 |= (v42 & 0x1FFF) << v41;
                    v41 += 13;
                    ++v39;
                }
                v10 = v40 | v42 << v41;
                ++v39;
            }
            int v43 = v39 + 1;
            int v44 = s.charAt(v39);
            if(v44 >= 0xD800) {
                int v45 = v44 & 0x1FFF;
                int v46 = 13;
                int v47;
                while((v47 = s.charAt(v43)) >= 0xD800) {
                    v45 |= (v47 & 0x1FFF) << v46;
                    v46 += 13;
                    ++v43;
                }
                v44 = v45 | v47 << v46;
                ++v43;
            }
            int v48 = v43 + 1;
            int v49 = s.charAt(v43);
            if(v49 >= 0xD800) {
                int v50 = v49 & 0x1FFF;
                int v51 = 13;
                int v52;
                while((v52 = s.charAt(v48)) >= 0xD800) {
                    v50 |= (v52 & 0x1FFF) << v51;
                    v51 += 13;
                    ++v48;
                }
                v49 = v50 | v52 << v51;
                ++v48;
            }
            v14 = v16;
            v3 = v48;
            arr_v = new int[v49 + v10 + v44];
            v11 = v26;
            v8 = (v16 << 1) + v21;
            v13 = v49;
            v12 = v31;
        }
        Unsafe unsafe0 = v4.q;
        Object[] arr_object = g40.b();
        Class class0 = g40.zza().getClass();
        int[] arr_v1 = new int[v9 * 3];
        Object[] arr_object1 = new Object[v9 << 1];
        int v53 = v13 + v10;
        int v54 = v13;
        int v55 = v53;
        int v56 = 0;
        int v57 = 0;
        while(v3 < v) {
            int v58 = s.charAt(v3);
            if(v58 >= 0xD800) {
                int v59 = v58 & 0x1FFF;
                int v60 = v3 + 1;
                int v61 = 13;
                int v62;
                while((v62 = s.charAt(v60)) >= 0xD800) {
                    v59 |= (v62 & 0x1FFF) << v61;
                    v61 += 13;
                    ++v60;
                }
                v58 = v59 | v62 << v61;
                v63 = v60 + 1;
            }
            else {
                v63 = v3 + 1;
            }
            int v64 = s.charAt(v63);
            if(v64 >= 0xD800) {
                int v65 = v64 & 0x1FFF;
                int v66 = v63 + 1;
                int v67 = 13;
                int v68;
                while((v68 = s.charAt(v66)) >= 0xD800) {
                    v65 |= (v68 & 0x1FFF) << v67;
                    v67 += 13;
                    ++v66;
                }
                v64 = v65 | v68 << v67;
                v69 = v66 + 1;
            }
            else {
                v69 = v63 + 1;
            }
            if((v64 & 0x400) != 0) {
                arr_v[v57] = v56;
                ++v57;
            }
            if((v64 & 0xFF) >= 51) {
                int v70 = s.charAt(v69);
                if(v70 >= 0xD800) {
                    int v71 = v70 & 0x1FFF;
                    int v72 = v69 + 1;
                    int v73 = 13;
                    while(true) {
                        v74 = s.charAt(v72);
                        v75 = v12;
                        if(v74 < 0xD800) {
                            break;
                        }
                        v71 |= (v74 & 0x1FFF) << v73;
                        v73 += 13;
                        ++v72;
                        v12 = v75;
                    }
                    v70 = v71 | v74 << v73;
                    v76 = v72 + 1;
                }
                else {
                    v75 = v12;
                    v76 = v69 + 1;
                }
                switch((v64 & 0xFF) - 51) {
                    case 12: {
                        if(g40.zzb().equals(zzlg.zza) || (v64 & 0x800) != 0) {
                            arr_object1[(v56 / 3 << 1) + 1] = arr_object[v8];
                            ++v8;
                        }
                        break;
                    }
                    case 9: 
                    case 17: {
                        arr_object1[(v56 / 3 << 1) + 1] = arr_object[v8];
                        ++v8;
                    }
                }
                Object object0 = arr_object[v70 << 1];
                if(object0 instanceof Field) {
                    field0 = (Field)object0;
                }
                else {
                    field0 = v4.f(class0, ((String)object0));
                    arr_object[v70 << 1] = field0;
                }
                int v77 = (int)unsafe0.objectFieldOffset(field0);
                int v78 = (v70 << 1) + 1;
                Object object1 = arr_object[v78];
                if(object1 instanceof Field) {
                    field1 = (Field)object1;
                }
                else {
                    field1 = v4.f(class0, ((String)object1));
                    arr_object[v78] = field1;
                }
                v79 = (int)unsafe0.objectFieldOffset(field1);
                v80 = v77;
                v81 = v8;
                v82 = 0;
                v83 = v58;
                v84 = v76;
                v85 = v11;
                class1 = class0;
            }
            else {
                v75 = v12;
                Field field2 = v4.f(class0, ((String)arr_object[v8]));
                v85 = v11;
                switch(v64 & 0xFF) {
                    case 9: 
                    case 17: {
                        v83 = v58;
                        arr_object1[(v56 / 3 << 1) + 1] = field2.getType();
                        v86 = v8 + 1;
                        break;
                    }
                    case 12: 
                    case 30: 
                    case 44: {
                        v83 = v58;
                        if(g40.zzb() == zzlg.zza || (v64 & 0x800) != 0) {
                            arr_object1[(v56 / 3 << 1) + 1] = arr_object[v8 + 1];
                            v86 = v8 + 2;
                            break;
                        }
                        v86 = v8 + 1;
                        break;
                    }
                    case 27: 
                    case 49: {
                        v83 = v58;
                        arr_object1[(v56 / 3 << 1) + 1] = arr_object[v8 + 1];
                        v86 = v8 + 2;
                        break;
                    }
                    case 50: {
                        arr_v[v54] = v56;
                        int v87 = v56 / 3 << 1;
                        arr_object1[v87] = arr_object[v8 + 1];
                        if((v64 & 0x800) == 0) {
                            ++v54;
                            v83 = v58;
                            v86 = v8 + 2;
                        }
                        else {
                            arr_object1[v87 + 1] = arr_object[v8 + 2];
                            v83 = v58;
                            v86 = v8 + 3;
                            ++v54;
                        }
                        break;
                    }
                    default: {
                        v83 = v58;
                        v86 = v8 + 1;
                        break;
                    }
                }
                v80 = (int)unsafe0.objectFieldOffset(field2);
                if((v64 & 0x1000) == 0 || (v64 & 0xFF) > 17) {
                    class1 = class0;
                    v81 = v86;
                    v94 = 0xFFFFF;
                    v88 = v69;
                    v82 = 0;
                }
                else {
                    v88 = v69 + 1;
                    int v89 = s.charAt(v69);
                    if(v89 >= 0xD800) {
                        int v90 = v89 & 0x1FFF;
                        int v91 = 13;
                        int v92;
                        while((v92 = s.charAt(v88)) >= 0xD800) {
                            v90 |= (v92 & 0x1FFF) << v91;
                            v91 += 13;
                            ++v88;
                        }
                        v89 = v90 | v92 << v91;
                        ++v88;
                    }
                    int v93 = v89 / 0x20 + (v14 << 1);
                    Object object2 = arr_object[v93];
                    if(object2 instanceof Field) {
                        field3 = (Field)object2;
                    }
                    else {
                        field3 = v4.f(class0, ((String)object2));
                        arr_object[v93] = field3;
                    }
                    class1 = class0;
                    v81 = v86;
                    v94 = (int)unsafe0.objectFieldOffset(field3);
                    v82 = v89 % 0x20;
                }
                if((v64 & 0xFF) >= 18 && (v64 & 0xFF) <= 49) {
                    arr_v[v55] = v80;
                    ++v55;
                }
                v84 = v88;
                v79 = v94;
            }
            arr_v1[v56] = v83;
            int v95 = v56 + 2;
            arr_v1[v56 + 1] = ((v64 & 0x200) == 0 ? 0 : 0x20000000) | ((v64 & 0x100) == 0 ? 0 : 0x10000000) | ((v64 & 0x800) == 0 ? 0 : 0x80000000) | (v64 & 0xFF) << 20 | v80;
            v56 += 3;
            arr_v1[v95] = v82 << 20 | v79;
            class0 = class1;
            v8 = v81;
            v11 = v85;
            v3 = v84;
            v12 = v75;
        }
        g40.zzb();
        return new v4(arr_v1, arr_object1, v11, v12, g40.zza(), arr_v, v13, v53, y40, f40, z40, d30, o40);
    }

    public final Object d(int v, Object object0) {
        I4 i40 = this.x(v);
        int v1 = this.q(v);
        if(!this.s(v, object0)) {
            return i40.zza();
        }
        Object object1 = v4.q.getObject(object0, ((long)(v1 & 0xFFFFF)));
        if(v4.B(object1)) {
            return object1;
        }
        Object object2 = i40.zza();
        if(object1 != null) {
            i40.zza(object2, object1);
        }
        return object2;
    }

    public final Object e(Object object0, int v, int v1) {
        I4 i40 = this.x(v1);
        if(!this.u(object0, v, v1)) {
            return i40.zza();
        }
        int v2 = this.q(v1);
        Object object1 = v4.q.getObject(object0, ((long)(v2 & 0xFFFFF)));
        if(v4.B(object1)) {
            return object1;
        }
        Object object2 = i40.zza();
        if(object1 != null) {
            i40.zza(object2, object1);
        }
        return object2;
    }

    public static Field f(Class class0, String s) {
        try {
            return class0.getDeclaredField(s);
        }
        catch(NoSuchFieldException unused_ex) {
            Field[] arr_field = class0.getDeclaredFields();
            for(int v = 0; v < arr_field.length; ++v) {
                Field field0 = arr_field[v];
                if(s.equals(field0.getName())) {
                    return field0;
                }
            }
            String s1 = Arrays.toString(arr_field);
            StringBuilder stringBuilder0 = a.w("Field ", s, " for ", class0.getName(), " not found. Known fields are ");
            stringBuilder0.append(s1);
            throw new RuntimeException(stringBuilder0.toString());
        }
    }

    public final void g(int v, Object object0, int v1, Object object1) {
        int v2 = this.q(v1);
        v4.q.putObject(object0, ((long)(v2 & 0xFFFFF)), object1);
        this.p(object0, v, v1);
    }

    public static void h(int v, Object object0, q5 q50) {
        if(object0 instanceof String) {
            ((z3)q50).zza(v, ((String)object0));
            return;
        }
        ((z3)q50).zza(v, ((zzhu)object0));
    }

    public final void i(Object object0, int v, J4 j40) {
        if((0x20000000 & v) != 0) {
            i5.c(v & 0xFFFFF, object0, ((v3)j40).zzr());
            return;
        }
        if(this.g) {
            i5.c(v & 0xFFFFF, object0, ((v3)j40).zzq());
            return;
        }
        i5.c(v & 0xFFFFF, object0, ((v3)j40).zzp());
    }

    public final void j(Object object0, int v, Object object1) {
        int v1 = this.q(v);
        v4.q.putObject(object0, ((long)(v1 & 0xFFFFF)), object1);
        this.n(v, object0);
    }

    public final void k(Object object0, int v, Object object1, Z4 z40, Object object2) {
        int v1 = this.a[v];
        Object object3 = i5.r(object0, ((long)(this.q(v) & 0xFFFFF)));
        if(object3 == null) {
            return;
        }
        X3 x30 = this.w(v);
        if(x30 == null) {
            return;
        }
        Object object4 = this.z(v);
        ((n4)this.o).zza(object4);
        for(Object object5: ((n4)this.o).zze(object3).entrySet()) {
            Map.Entry map$Entry0 = (Map.Entry)object5;
            if(!x30.zza(((int)(((Integer)map$Entry0.getValue()))))) {
                if(object1 == null) {
                    z40.d(object2);
                }
                map$Entry0.getKey();
                map$Entry0.getValue();
                throw null;
            }
            if(false) {
                break;
            }
        }
    }

    public final void l(Object object0, Object object1, int v) {
        if(!this.s(v, object1)) {
            return;
        }
        int v1 = this.q(v);
        Unsafe unsafe0 = v4.q;
        Object object2 = unsafe0.getObject(object1, ((long)(v1 & 0xFFFFF)));
        if(object2 == null) {
            throw new IllegalStateException("Source subfield " + this.a[v] + " is present but null: " + object1);
        }
        I4 i40 = this.x(v);
        if(!this.s(v, object0)) {
            if(v4.B(object2)) {
                Object object3 = i40.zza();
                i40.zza(object3, object2);
                unsafe0.putObject(object0, ((long)(v1 & 0xFFFFF)), object3);
            }
            else {
                unsafe0.putObject(object0, ((long)(v1 & 0xFFFFF)), object2);
            }
            this.n(v, object0);
            return;
        }
        Object object4 = unsafe0.getObject(object0, ((long)(v1 & 0xFFFFF)));
        if(!v4.B(object4)) {
            Object object5 = i40.zza();
            i40.zza(object5, object4);
            unsafe0.putObject(object0, ((long)(v1 & 0xFFFFF)), object5);
            object4 = object5;
        }
        i40.zza(object4, object2);
    }

    public final boolean m(int v, Object object0, int v1, int v2, int v3) {
        return v1 == 0xFFFFF ? this.s(v, object0) : (v2 & v3) != 0;
    }

    public final void n(int v, Object object0) {
        int v1 = this.a[v + 2];
        if(((long)(0xFFFFF & v1)) == 0xFFFFFL) {
            return;
        }
        i5.f(object0, ((long)(0xFFFFF & v1)), 1 << (v1 >>> 20) | i5.c.zzd(object0, ((long)(0xFFFFF & v1))));
    }

    public final void o(int v, Object object0, Object object1) {
        int[] arr_v = this.a;
        int v1 = arr_v[v];
        if(!this.u(object1, v1, v)) {
            return;
        }
        int v2 = this.q(v);
        Unsafe unsafe0 = v4.q;
        Object object2 = unsafe0.getObject(object1, ((long)(v2 & 0xFFFFF)));
        if(object2 == null) {
            throw new IllegalStateException("Source subfield " + arr_v[v] + " is present but null: " + object1);
        }
        I4 i40 = this.x(v);
        if(!this.u(object0, v1, v)) {
            if(v4.B(object2)) {
                Object object3 = i40.zza();
                i40.zza(object3, object2);
                unsafe0.putObject(object0, ((long)(v2 & 0xFFFFF)), object3);
            }
            else {
                unsafe0.putObject(object0, ((long)(v2 & 0xFFFFF)), object2);
            }
            this.p(object0, v1, v);
            return;
        }
        Object object4 = unsafe0.getObject(object0, ((long)(v2 & 0xFFFFF)));
        if(!v4.B(object4)) {
            Object object5 = i40.zza();
            i40.zza(object5, object4);
            unsafe0.putObject(object0, ((long)(v2 & 0xFFFFF)), object5);
            object4 = object5;
        }
        i40.zza(object4, object2);
    }

    public final void p(Object object0, int v, int v1) {
        i5.f(object0, ((long)(this.a[v1 + 2] & 0xFFFFF)), v);
    }

    public final int q(int v) {
        return this.a[v + 1];
    }

    public static int r(Object object0, long v) {
        return (int)(((Integer)i5.r(object0, v)));
    }

    public final boolean s(int v, Object object0) {
        int v1 = this.a[v + 2];
        if(Long.compare(v1 & 0xFFFFF, 0xFFFFFL) == 0) {
            int v2 = this.q(v);
            switch((v2 & 0xFF00000) >>> 20) {
                case 0: {
                    return Double.doubleToRawLongBits(i5.c.zza(object0, ((long)(v2 & 0xFFFFF)))) != 0L;
                }
                case 1: {
                    return Float.floatToRawIntBits(i5.c.zzb(object0, ((long)(v2 & 0xFFFFF)))) != 0;
                }
                case 2: {
                    return i5.c.zze(object0, ((long)(v2 & 0xFFFFF))) != 0L;
                }
                case 3: {
                    return i5.c.zze(object0, ((long)(v2 & 0xFFFFF))) != 0L;
                }
                case 4: {
                    return i5.c.zzd(object0, ((long)(v2 & 0xFFFFF))) != 0;
                }
                case 5: {
                    return i5.c.zze(object0, ((long)(v2 & 0xFFFFF))) != 0L;
                }
                case 6: {
                    return i5.c.zzd(object0, ((long)(v2 & 0xFFFFF))) != 0;
                }
                case 7: {
                    return i5.c.zzc(object0, ((long)(v2 & 0xFFFFF)));
                }
                case 8: {
                    Object object1 = i5.r(object0, ((long)(v2 & 0xFFFFF)));
                    if(object1 instanceof String) {
                        return !((String)object1).isEmpty();
                    }
                    if(!(object1 instanceof zzhu)) {
                        throw new IllegalArgumentException();
                    }
                    return !zzhu.zza.equals(object1);
                }
                case 9: {
                    return i5.r(object0, ((long)(v2 & 0xFFFFF))) != null;
                }
                case 10: {
                    Object object2 = i5.r(object0, ((long)(v2 & 0xFFFFF)));
                    return !zzhu.zza.equals(object2);
                }
                case 11: {
                    return i5.c.zzd(object0, ((long)(v2 & 0xFFFFF))) != 0;
                }
                case 12: {
                    return i5.c.zzd(object0, ((long)(v2 & 0xFFFFF))) != 0;
                }
                case 13: {
                    return i5.c.zzd(object0, ((long)(v2 & 0xFFFFF))) != 0;
                }
                case 14: {
                    return i5.c.zze(object0, ((long)(v2 & 0xFFFFF))) != 0L;
                }
                case 15: {
                    return i5.c.zzd(object0, ((long)(v2 & 0xFFFFF))) != 0;
                }
                case 16: {
                    return i5.c.zze(object0, ((long)(v2 & 0xFFFFF))) != 0L;
                }
                case 17: {
                    return i5.r(object0, ((long)(v2 & 0xFFFFF))) != null;
                }
                default: {
                    throw new IllegalArgumentException();
                }
            }
        }
        return (1 << (v1 >>> 20) & i5.c.zzd(object0, ((long)(v1 & 0xFFFFF)))) != 0;
    }

    public final boolean t(int v, Object object0, Object object1) {
        return this.s(v, object0) == this.s(v, object1);
    }

    public final boolean u(Object object0, int v, int v1) {
        return i5.c.zzd(object0, ((long)(this.a[v1 + 2] & 0xFFFFF))) == v;
    }

    public static long v(Object object0, long v) {
        return (long)(((Long)i5.r(object0, v)));
    }

    public final X3 w(int v) {
        return (X3)this.b[(v / 3 << 1) + 1];
    }

    public final I4 x(int v) {
        int v1 = v / 3 << 1;
        Object[] arr_object = this.b;
        I4 i40 = (I4)arr_object[v1];
        if(i40 != null) {
            return i40;
        }
        I4 i41 = F4.zza().zza(((Class)arr_object[v1 + 1]));
        arr_object[v1] = i41;
        return i41;
    }

    public static Y4 y(Object object0) {
        Y4 y40 = ((Q3)object0).zzb;
        if(y40 == Y4.zzc()) {
            y40 = Y4.d();
            ((Q3)object0).zzb = y40;
        }
        return y40;
    }

    public final Object z(int v) {
        return this.b[v / 3 << 1];
    }

    @Override  // com.google.android.gms.internal.measurement.I4
    public final int zza(Object object0) {
        int v18;
        int v17;
        int v16;
        int v15;
        int v14;
        int v13;
        int v11;
        int v10;
        int v9;
        Unsafe unsafe0 = v4.q;
        int v1 = 0;
        int v2 = 0;
        int v3 = 0xFFFFF;
        for(int v = 0; true; v = v10) {
            int[] arr_v = this.a;
            if(v1 >= arr_v.length) {
                break;
            }
            int v4 = this.q(v1);
            int v5 = (0xFF00000 & v4) >>> 20;
            int v6 = arr_v[v1];
            int v7 = arr_v[v1 + 2];
            int v8 = v7 & 0xFFFFF;
            if(v5 <= 17) {
                if(v8 != v3) {
                    v = v8 == 0xFFFFF ? 0 : unsafe0.getInt(object0, ((long)v8));
                    v3 = v8;
                }
                v9 = v3;
                v10 = v;
                v11 = 1 << (v7 >>> 20);
            }
            else {
                v9 = v3;
                v10 = v;
                v11 = 0;
            }
            long v12 = (long)(v4 & 0xFFFFF);
            if(v5 >= zziz.zza.zza()) {
                zziz.zzb.zza();
            }
            switch(v5) {
                case 0: {
                    if(this.m(v1, object0, v9, v10, v11)) {
                        v13 = x3.zza(v6, 0.0);
                        v2 += v13;
                        break;
                    }
                    break;
                }
                case 1: {
                    if(this.m(v1, object0, v9, v10, v11)) {
                        v13 = x3.zza(v6, 0.0f);
                        v2 += v13;
                        break;
                    }
                    break;
                }
                case 2: {
                    if(this.m(v1, object0, v9, v10, v11)) {
                        v13 = x3.zzd(v6, unsafe0.getLong(object0, v12));
                        v2 += v13;
                        break;
                    }
                    break;
                }
                case 3: {
                    if(this.m(v1, object0, v9, v10, v11)) {
                        v13 = x3.zzg(v6, unsafe0.getLong(object0, v12));
                        v2 += v13;
                        break;
                    }
                    break;
                }
                case 4: {
                    if(this.m(v1, object0, v9, v10, v11)) {
                        v13 = x3.zzg(v6, unsafe0.getInt(object0, v12));
                        v2 += v13;
                        break;
                    }
                    break;
                }
                case 5: {
                    if(this.m(v1, object0, v9, v10, v11)) {
                        v13 = x3.zzc(v6, 0L);
                        v2 += v13;
                    }
                    break;
                }
                case 6: {
                    if(this.m(v1, object0, v9, v10, v11)) {
                        v2 += x3.zzf(v6, 0);
                    }
                    break;
                }
                case 7: {
                    if(this.m(v1, object0, v9, v10, v11)) {
                        v14 = x3.zzb(v6, true);
                        v2 += v14;
                        break;
                    }
                    break;
                }
                case 8: {
                    if(this.m(v1, object0, v9, v10, v11)) {
                        Object object1 = unsafe0.getObject(object0, v12);
                        v14 = object1 instanceof zzhu ? x3.zzc(v6, ((zzhu)object1)) : x3.zzb(v6, ((String)object1));
                        v2 += v14;
                        break;
                    }
                    break;
                }
                case 9: {
                    if(this.m(v1, object0, v9, v10, v11)) {
                        v14 = K4.a(v6, unsafe0.getObject(object0, v12), this.x(v1));
                        v2 += v14;
                        break;
                    }
                    break;
                }
                case 10: {
                    if(this.m(v1, object0, v9, v10, v11)) {
                        v14 = x3.zzc(v6, ((zzhu)unsafe0.getObject(object0, v12)));
                        v2 += v14;
                        break;
                    }
                    break;
                }
                case 11: {
                    if(this.m(v1, object0, v9, v10, v11)) {
                        v14 = x3.zzj(v6, unsafe0.getInt(object0, v12));
                        v2 += v14;
                        break;
                    }
                    break;
                }
                case 12: {
                    if(this.m(v1, object0, v9, v10, v11)) {
                        v14 = x3.zze(v6, unsafe0.getInt(object0, v12));
                        v2 += v14;
                        break;
                    }
                    break;
                }
                case 13: {
                    if(this.m(v1, object0, v9, v10, v11)) {
                        v2 += x3.zzh(v6, 0);
                    }
                    break;
                }
                case 14: {
                    if(this.m(v1, object0, v9, v10, v11)) {
                        v14 = x3.zze(v6, 0L);
                        v2 += v14;
                        break;
                    }
                    break;
                }
                case 15: {
                    if(this.m(v1, object0, v9, v10, v11)) {
                        v14 = x3.zzi(v6, unsafe0.getInt(object0, v12));
                        v2 += v14;
                        break;
                    }
                    break;
                }
                case 16: {
                    if(this.m(v1, object0, v9, v10, v11)) {
                        v14 = x3.zzf(v6, unsafe0.getLong(object0, v12));
                        v2 += v14;
                    }
                    break;
                }
                case 17: {
                    if(this.m(v1, object0, v9, v10, v11)) {
                        v2 += x3.a(v6, ((r4)unsafe0.getObject(object0, v12)), this.x(v1));
                    }
                    break;
                }
                case 18: {
                    v15 = K4.o(v6, ((List)unsafe0.getObject(object0, v12)));
                    v2 += v15;
                    break;
                }
                case 19: {
                    v15 = K4.m(v6, ((List)unsafe0.getObject(object0, v12)));
                    v2 += v15;
                    break;
                }
                case 20: {
                    v15 = K4.s(v6, ((List)unsafe0.getObject(object0, v12)));
                    v2 += v15;
                    break;
                }
                case 21: {
                    v15 = K4.A(v6, ((List)unsafe0.getObject(object0, v12)));
                    v2 += v15;
                    break;
                }
                case 22: {
                    v15 = K4.q(v6, ((List)unsafe0.getObject(object0, v12)));
                    v2 += v15;
                    break;
                }
                case 23: {
                    v15 = K4.o(v6, ((List)unsafe0.getObject(object0, v12)));
                    v2 += v15;
                    break;
                }
                case 24: {
                    v15 = K4.m(v6, ((List)unsafe0.getObject(object0, v12)));
                    v2 += v15;
                    break;
                }
                case 25: {
                    v15 = K4.b(v6, ((List)unsafe0.getObject(object0, v12)));
                    v2 += v15;
                    break;
                }
                case 26: {
                    v15 = K4.l(v6, ((List)unsafe0.getObject(object0, v12)));
                    v2 += v15;
                    break;
                }
                case 27: {
                    v15 = K4.j(v6, ((List)unsafe0.getObject(object0, v12)), this.x(v1));
                    v2 += v15;
                    break;
                }
                case 28: {
                    v15 = K4.h(v6, ((List)unsafe0.getObject(object0, v12)));
                    v2 += v15;
                    break;
                }
                case 29: {
                    v15 = K4.y(v6, ((List)unsafe0.getObject(object0, v12)));
                    v2 += v15;
                    break;
                }
                case 30: {
                    v15 = K4.i(v6, ((List)unsafe0.getObject(object0, v12)));
                    v2 += v15;
                    break;
                }
                case 0x1F: {
                    v15 = K4.m(v6, ((List)unsafe0.getObject(object0, v12)));
                    v2 += v15;
                    break;
                }
                case 0x20: {
                    v15 = K4.o(v6, ((List)unsafe0.getObject(object0, v12)));
                    v2 += v15;
                    break;
                }
                case 33: {
                    v15 = K4.u(v6, ((List)unsafe0.getObject(object0, v12)));
                    v2 += v15;
                    break;
                }
                case 34: {
                    v15 = K4.w(v6, ((List)unsafe0.getObject(object0, v12)));
                    v2 += v15;
                    break;
                }
                case 35: {
                    v16 = K4.p(((List)unsafe0.getObject(object0, v12)));
                    if(v16 > 0) {
                        v17 = x3.zzi(v6);
                        v18 = x3.zzj(v16);
                        v2 += v18 + v17 + v16;
                        break;
                    }
                    break;
                }
                case 36: {
                    v16 = K4.n(((List)unsafe0.getObject(object0, v12)));
                    if(v16 > 0) {
                        v17 = x3.zzi(v6);
                        v18 = x3.zzj(v16);
                        v2 += v18 + v17 + v16;
                        break;
                    }
                    break;
                }
                case 37: {
                    v16 = K4.t(((List)unsafe0.getObject(object0, v12)));
                    if(v16 > 0) {
                        v17 = x3.zzi(v6);
                        v18 = x3.zzj(v16);
                        v2 += v18 + v17 + v16;
                        break;
                    }
                    break;
                }
                case 38: {
                    v16 = K4.B(((List)unsafe0.getObject(object0, v12)));
                    if(v16 > 0) {
                        v17 = x3.zzi(v6);
                        v18 = x3.zzj(v16);
                        v2 += v18 + v17 + v16;
                        break;
                    }
                    break;
                }
                case 39: {
                    v16 = K4.r(((List)unsafe0.getObject(object0, v12)));
                    if(v16 > 0) {
                        v17 = x3.zzi(v6);
                        v18 = x3.zzj(v16);
                        v2 += v18 + v17 + v16;
                        break;
                    }
                    break;
                }
                case 40: {
                    v16 = K4.p(((List)unsafe0.getObject(object0, v12)));
                    if(v16 > 0) {
                        v17 = x3.zzi(v6);
                        v18 = x3.zzj(v16);
                        v2 += v18 + v17 + v16;
                        break;
                    }
                    break;
                }
                case 41: {
                    v16 = K4.n(((List)unsafe0.getObject(object0, v12)));
                    if(v16 > 0) {
                        v17 = x3.zzi(v6);
                        v18 = x3.zzj(v16);
                        v2 += v18 + v17 + v16;
                        break;
                    }
                    break;
                }
                case 42: {
                    v16 = K4.d(((List)unsafe0.getObject(object0, v12)));
                    if(v16 > 0) {
                        v17 = x3.zzi(v6);
                        v18 = x3.zzj(v16);
                        v2 += v18 + v17 + v16;
                        break;
                    }
                    break;
                }
                case 43: {
                    v16 = K4.z(((List)unsafe0.getObject(object0, v12)));
                    if(v16 > 0) {
                        v17 = x3.zzi(v6);
                        v18 = x3.zzj(v16);
                        v2 += v18 + v17 + v16;
                        break;
                    }
                    break;
                }
                case 44: {
                    v16 = K4.k(((List)unsafe0.getObject(object0, v12)));
                    if(v16 > 0) {
                        v17 = x3.zzi(v6);
                        v18 = x3.zzj(v16);
                        v2 += v18 + v17 + v16;
                        break;
                    }
                    break;
                }
                case 45: {
                    v16 = K4.n(((List)unsafe0.getObject(object0, v12)));
                    if(v16 > 0) {
                        v17 = x3.zzi(v6);
                        v18 = x3.zzj(v16);
                        v2 += v18 + v17 + v16;
                        break;
                    }
                    break;
                }
                case 46: {
                    v16 = K4.p(((List)unsafe0.getObject(object0, v12)));
                    if(v16 > 0) {
                        v17 = x3.zzi(v6);
                        v18 = x3.zzj(v16);
                        v2 += v18 + v17 + v16;
                        break;
                    }
                    break;
                }
                case 0x2F: {
                    v16 = K4.v(((List)unsafe0.getObject(object0, v12)));
                    if(v16 > 0) {
                        v17 = x3.zzi(v6);
                        v18 = x3.zzj(v16);
                        v2 += v18 + v17 + v16;
                    }
                    break;
                }
                case 0x30: {
                    v16 = K4.x(((List)unsafe0.getObject(object0, v12)));
                    if(v16 > 0) {
                        v2 += x3.zzj(v16) + x3.zzi(v6) + v16;
                    }
                    break;
                }
                case 49: {
                    v15 = K4.c(v6, ((List)unsafe0.getObject(object0, v12)), this.x(v1));
                    v2 += v15;
                    break;
                }
                case 50: {
                    Object object2 = unsafe0.getObject(object0, v12);
                    Object object3 = this.z(v1);
                    v15 = ((n4)this.o).zza(v6, object2, object3);
                    v2 += v15;
                    break;
                }
                case 51: {
                    if(this.u(object0, v6, v1)) {
                        v15 = x3.zza(v6, 0.0);
                        v2 += v15;
                        break;
                    }
                    break;
                }
                case 52: {
                    if(this.u(object0, v6, v1)) {
                        v15 = x3.zza(v6, 0.0f);
                        v2 += v15;
                        break;
                    }
                    break;
                }
                case 53: {
                    if(this.u(object0, v6, v1)) {
                        v15 = x3.zzd(v6, v4.v(object0, v12));
                        v2 += v15;
                        break;
                    }
                    break;
                }
                case 54: {
                    if(this.u(object0, v6, v1)) {
                        v15 = x3.zzg(v6, v4.v(object0, v12));
                        v2 += v15;
                        break;
                    }
                    break;
                }
                case 55: {
                    if(this.u(object0, v6, v1)) {
                        v15 = x3.zzg(v6, v4.r(object0, v12));
                        v2 += v15;
                        break;
                    }
                    break;
                }
                case 56: {
                    if(this.u(object0, v6, v1)) {
                        v15 = x3.zzc(v6, 0L);
                        v2 += v15;
                        break;
                    }
                    break;
                }
                case 57: {
                    if(this.u(object0, v6, v1)) {
                        v15 = x3.zzf(v6, 0);
                        v2 += v15;
                        break;
                    }
                    break;
                }
                case 58: {
                    if(this.u(object0, v6, v1)) {
                        v15 = x3.zzb(v6, true);
                        v2 += v15;
                        break;
                    }
                    break;
                }
                case 59: {
                    if(this.u(object0, v6, v1)) {
                        Object object4 = unsafe0.getObject(object0, v12);
                        v15 = object4 instanceof zzhu ? x3.zzc(v6, ((zzhu)object4)) : x3.zzb(v6, ((String)object4));
                        v2 += v15;
                        break;
                    }
                    break;
                }
                case 60: {
                    if(this.u(object0, v6, v1)) {
                        v15 = K4.a(v6, unsafe0.getObject(object0, v12), this.x(v1));
                        v2 += v15;
                        break;
                    }
                    break;
                }
                case 61: {
                    if(this.u(object0, v6, v1)) {
                        v15 = x3.zzc(v6, ((zzhu)unsafe0.getObject(object0, v12)));
                        v2 += v15;
                        break;
                    }
                    break;
                }
                case 62: {
                    if(this.u(object0, v6, v1)) {
                        v15 = x3.zzj(v6, v4.r(object0, v12));
                        v2 += v15;
                        break;
                    }
                    break;
                }
                case 0x3F: {
                    if(this.u(object0, v6, v1)) {
                        v15 = x3.zze(v6, v4.r(object0, v12));
                        v2 += v15;
                        break;
                    }
                    break;
                }
                case 0x40: {
                    if(this.u(object0, v6, v1)) {
                        v15 = x3.zzh(v6, 0);
                        v2 += v15;
                        break;
                    }
                    break;
                }
                case 65: {
                    if(this.u(object0, v6, v1)) {
                        v15 = x3.zze(v6, 0L);
                        v2 += v15;
                        break;
                    }
                    break;
                }
                case 66: {
                    if(this.u(object0, v6, v1)) {
                        v15 = x3.zzi(v6, v4.r(object0, v12));
                        v2 += v15;
                        break;
                    }
                    break;
                }
                case 67: {
                    if(this.u(object0, v6, v1)) {
                        v15 = x3.zzf(v6, v4.v(object0, v12));
                        v2 += v15;
                    }
                    break;
                }
                case 68: {
                    if(this.u(object0, v6, v1)) {
                        v2 += x3.a(v6, ((r4)unsafe0.getObject(object0, v12)), this.x(v1));
                    }
                }
            }
            v1 += 3;
            v3 = v9;
        }
        int v19 = 0;
        Y4 y40 = this.m.e(object0);
        int v20 = this.m.a(y40) + v2;
        if(this.f) {
            this.n.getClass();
            F3 f30 = D3.a(object0);
            for(int v21 = 0; true; ++v21) {
                M4 m40 = f30.a;
                if(v21 >= f30.a.zzb()) {
                    break;
                }
                Map.Entry map$Entry0 = m40.zzb(v21);
                z.y(map$Entry0.getKey());
                v19 += F3.zza(null, map$Entry0.getValue());
            }
            for(Object object5: m40.zzc()) {
                z.y(((Map.Entry)object5).getKey());
                v19 += F3.zza(null, ((Map.Entry)object5).getValue());
            }
            return v20 + v19;
        }
        return v20;
    }

    @Override  // com.google.android.gms.internal.measurement.I4
    public final Object zza() {
        return ((C4)this.k).zza(this.e);
    }

    @Override  // com.google.android.gms.internal.measurement.I4
    public final void zza(Object object0, J4 j40, B3 b30) {
        Object object6;
        int v7;
        X3 x31;
        List list1;
        v3 v31;
        f4 f40;
        int v4;
        Object object2;
        int v3;
        int v2;
        v3 v30;
        int[] arr_v = this.h;
        int v = this.j;
        int v1 = this.i;
        b30.getClass();
        v4.A(object0);
        Z4 z40 = this.m;
        D3 d30 = this.n;
        Object object1 = null;
        while(true) {
            try {
            label_8:
                v30 = (v3)j40;
                v2 = v30.zzc();
                v3 = v2 < this.c || v2 > this.d ? -1 : this.a(v2, 0);
            }
            catch(Throwable throwable0) {
                object2 = object1;
                goto label_361;
            }
            if(v3 < 0) {
                if(v2 == 0x7FFFFFFF) {
                    while(v1 < v) {
                        this.k(object0, arr_v[v1], object1, z40, object0);
                        ++v1;
                    }
                    if(object1 != null) {
                        z40.c(object0, object1);
                    }
                    return;
                }
                try {
                    object2 = object1;
                    if(this.f) {
                        d30.getClass();
                        D3.b(b30, this.e, v2);
                    }
                    z40.getClass();
                    object1 = object2 == null ? z40.d(object0) : object2;
                }
                catch(Throwable throwable0) {
                    goto label_361;
                }
                try {
                    if(!z40.b(object1, v30)) {
                        goto label_37;
                    }
                    goto label_8;
                }
                catch(Throwable throwable0) {
                    object2 = object1;
                    goto label_361;
                }
            label_37:
                while(v1 < v) {
                    this.k(object0, arr_v[v1], object1, z40, object0);
                    ++v1;
                }
                if(object1 != null) {
                    z40.c(object0, object1);
                }
                return;
            }
            try {
                object2 = object1;
                v4 = this.q(v3);
                f40 = this.l;
                switch((0xFF00000 & v4) >>> 20) {
                    case 0: {
                        goto label_66;
                    }
                    case 1: {
                        goto label_70;
                    }
                    case 2: {
                        goto label_74;
                    }
                    case 3: {
                        goto label_78;
                    }
                    case 4: {
                        goto label_82;
                    }
                    case 5: {
                        goto label_86;
                    }
                    case 6: {
                        goto label_90;
                    }
                    case 7: {
                        goto label_94;
                    }
                    case 8: {
                        goto label_98;
                    }
                    case 9: {
                        goto label_102;
                    }
                    case 10: {
                        goto label_107;
                    }
                    case 11: {
                        goto label_111;
                    }
                    case 12: {
                        goto label_115;
                    }
                    case 13: {
                        goto label_129;
                    }
                    case 14: {
                        goto label_133;
                    }
                    case 15: {
                        goto label_137;
                    }
                    case 16: {
                        goto label_141;
                    }
                    case 17: {
                        goto label_145;
                    }
                    case 18: {
                        goto label_150;
                    }
                    case 19: {
                        goto label_153;
                    }
                    case 20: {
                        goto label_156;
                    }
                    case 21: {
                        goto label_159;
                    }
                    case 22: {
                        goto label_162;
                    }
                    case 23: {
                        goto label_165;
                    }
                    case 24: {
                        goto label_168;
                    }
                    case 25: {
                        goto label_171;
                    }
                    case 26: {
                        goto label_174;
                    }
                    case 27: {
                        goto label_180;
                    }
                    case 28: {
                        goto label_184;
                    }
                    case 29: {
                        goto label_187;
                    }
                    case 30: {
                        goto label_190;
                    }
                    case 0x1F: {
                        goto label_195;
                    }
                    case 0x20: {
                        goto label_198;
                    }
                    case 33: {
                        goto label_201;
                    }
                    case 34: {
                        goto label_204;
                    }
                    case 35: {
                        goto label_207;
                    }
                    case 36: {
                        goto label_210;
                    }
                    case 37: {
                        goto label_213;
                    }
                    case 38: {
                        goto label_216;
                    }
                    case 39: {
                        goto label_219;
                    }
                    case 40: {
                        goto label_222;
                    }
                    case 41: {
                        goto label_225;
                    }
                    case 42: {
                        goto label_228;
                    }
                    case 43: {
                        goto label_231;
                    }
                    case 44: {
                        goto label_234;
                    }
                    case 45: {
                        goto label_240;
                    }
                    case 46: {
                        goto label_242;
                    }
                    case 0x2F: {
                        goto label_244;
                    }
                    case 0x30: {
                        goto label_246;
                    }
                    case 49: {
                        goto label_248;
                    }
                    case 50: {
                        goto label_251;
                    }
                    case 51: {
                        goto label_267;
                    }
                    case 52: {
                        goto label_270;
                    }
                    case 53: {
                        goto label_273;
                    }
                    case 54: {
                        goto label_276;
                    }
                    case 55: {
                        goto label_279;
                    }
                    case 56: {
                        goto label_282;
                    }
                    case 57: {
                        goto label_285;
                    }
                    case 58: {
                        goto label_288;
                    }
                    case 59: {
                        goto label_291;
                    }
                    case 60: {
                        goto label_294;
                    }
                    case 61: {
                        goto label_298;
                    }
                    case 62: {
                        goto label_301;
                    }
                    case 0x3F: {
                        goto label_304;
                    }
                    case 0x40: {
                        goto label_320;
                    }
                    case 65: {
                        goto label_323;
                    }
                    case 66: {
                        goto label_326;
                    }
                    case 67: {
                        goto label_329;
                    }
                    case 68: {
                        goto label_332;
                    }
                }
            }
            catch(Throwable throwable0) {
                goto label_361;
            }
            if(object2 == null) {
                try {
                    object1 = z40.d(object0);
                }
                catch(zzjp unused_ex) {
                    goto label_336;
                }
                catch(Throwable throwable0) {
                    goto label_361;
                }
            }
            else {
                object1 = object2;
            }
            try {
                if(z40.b(object1, v30)) {
                    goto label_8;
                }
            }
            catch(zzjp unused_ex) {
                v31 = v30;
                goto label_338;
            }
            catch(Throwable throwable0) {
                object2 = object1;
                goto label_361;
            }
            while(v1 < v) {
                this.k(object0, arr_v[v1], object1, z40, object0);
                ++v1;
            }
            if(object1 != null) {
                z40.c(object0, object1);
            }
            return;
            try {
                try {
                label_66:
                    v31 = v30;
                    i5.d(object0, ((long)(v4 & 0xFFFFF)), v31.zza());
                    this.n(v3, object0);
                    goto label_369;
                label_70:
                    v31 = v30;
                    i5.e(object0, ((long)(v4 & 0xFFFFF)), v31.zzb());
                    this.n(v3, object0);
                    goto label_369;
                label_74:
                    v31 = v30;
                    i5.g(object0, ((long)(v4 & 0xFFFFF)), v31.zzl());
                    this.n(v3, object0);
                    goto label_369;
                label_78:
                    v31 = v30;
                    i5.g(object0, ((long)(v4 & 0xFFFFF)), v31.zzo());
                    this.n(v3, object0);
                    goto label_369;
                label_82:
                    v31 = v30;
                    i5.f(object0, ((long)(v4 & 0xFFFFF)), v31.zzg());
                    this.n(v3, object0);
                    goto label_369;
                label_86:
                    v31 = v30;
                    i5.g(object0, ((long)(v4 & 0xFFFFF)), v31.zzk());
                    this.n(v3, object0);
                    goto label_369;
                label_90:
                    v31 = v30;
                    i5.f(object0, ((long)(v4 & 0xFFFFF)), v31.zzf());
                    this.n(v3, object0);
                    goto label_369;
                label_94:
                    v31 = v30;
                    i5.n(object0, ((long)(v4 & 0xFFFFF)), v31.zzs());
                    this.n(v3, object0);
                    goto label_369;
                label_98:
                    v31 = v30;
                    this.i(object0, v4, v31);
                    this.n(v3, object0);
                    goto label_369;
                label_102:
                    v31 = v30;
                    r4 r40 = (r4)this.d(v3, object0);
                    v31.zzb(r40, this.x(v3), b30);
                    this.j(object0, v3, r40);
                    goto label_369;
                label_107:
                    v31 = v30;
                    i5.c(v4 & 0xFFFFF, object0, v31.zzp());
                    this.n(v3, object0);
                    goto label_369;
                label_111:
                    v31 = v30;
                    i5.f(object0, ((long)(v4 & 0xFFFFF)), v31.zzj());
                    this.n(v3, object0);
                    goto label_369;
                label_115:
                    v31 = v30;
                    int v5 = v31.zze();
                    X3 x30 = this.w(v3);
                    if(x30 == null || x30.zza(v5)) {
                        i5.f(object0, ((long)(v4 & 0xFFFFF)), v5);
                        this.n(v3, object0);
                        goto label_369;
                    }
                    else {
                        object1 = object2 == null ? z40.d(object0) : object2;
                        ((b5)z40).getClass();
                        ((Y4)object1).b(v2 << 3, ((long)v5));
                        goto label_8;
                    }
                label_129:
                    v31 = v30;
                    i5.f(object0, ((long)(v4 & 0xFFFFF)), v31.zzh());
                    this.n(v3, object0);
                    goto label_369;
                label_133:
                    v31 = v30;
                    i5.g(object0, ((long)(v4 & 0xFFFFF)), v31.zzm());
                    this.n(v3, object0);
                    goto label_369;
                label_137:
                    v31 = v30;
                    i5.f(object0, ((long)(v4 & 0xFFFFF)), v31.zzi());
                    this.n(v3, object0);
                    goto label_369;
                label_141:
                    v31 = v30;
                    i5.g(object0, ((long)(v4 & 0xFFFFF)), v31.zzn());
                    this.n(v3, object0);
                    goto label_369;
                label_145:
                    v31 = v30;
                    r4 r41 = (r4)this.d(v3, object0);
                    v31.zza(r41, this.x(v3), b30);
                    this.j(object0, v3, r41);
                    goto label_369;
                label_150:
                    v31 = v30;
                    v31.zzc(f40.a(object0, ((long)(v4 & 0xFFFFF))));
                    goto label_369;
                label_153:
                    v31 = v30;
                    v31.zzg(f40.a(object0, ((long)(v4 & 0xFFFFF))));
                    goto label_369;
                label_156:
                    v31 = v30;
                    v31.zzi(f40.a(object0, ((long)(v4 & 0xFFFFF))));
                    goto label_369;
                label_159:
                    v31 = v30;
                    v31.zzq(f40.a(object0, ((long)(v4 & 0xFFFFF))));
                    goto label_369;
                label_162:
                    v31 = v30;
                    v31.zzh(f40.a(object0, ((long)(v4 & 0xFFFFF))));
                    goto label_369;
                label_165:
                    v31 = v30;
                    v31.zzf(f40.a(object0, ((long)(v4 & 0xFFFFF))));
                    goto label_369;
                label_168:
                    v31 = v30;
                    v31.zze(f40.a(object0, ((long)(v4 & 0xFFFFF))));
                    goto label_369;
                label_171:
                    v31 = v30;
                    v31.zza(f40.a(object0, ((long)(v4 & 0xFFFFF))));
                    goto label_369;
                label_174:
                    v31 = v30;
                    if((0x20000000 & v4) == 0) {
                        v31.zzn(f40.a(object0, ((long)(v4 & 0xFFFFF))));
                    }
                    else {
                        v31.zzo(f40.a(object0, ((long)(v4 & 0xFFFFF))));
                    }
                    goto label_369;
                label_180:
                    v31 = v30;
                    I4 i40 = this.x(v3);
                    v31.zzb(f40.a(object0, ((long)(v4 & 0xFFFFF))), i40, b30);
                    goto label_369;
                label_184:
                    v31 = v30;
                    v31.zzb(f40.a(object0, ((long)(v4 & 0xFFFFF))));
                    goto label_369;
                label_187:
                    v31 = v30;
                    v31.zzp(f40.a(object0, ((long)(v4 & 0xFFFFF))));
                    goto label_369;
                label_190:
                    v31 = v30;
                    List list0 = f40.a(object0, ((long)(v4 & 0xFFFFF)));
                    v31.zzd(list0);
                    object1 = K4.e(object0, v2, list0, this.w(v3), object2, z40);
                    goto label_8;
                label_195:
                    v31 = v30;
                    v31.zzj(f40.a(object0, ((long)(v4 & 0xFFFFF))));
                    goto label_369;
                label_198:
                    v31 = v30;
                    v31.zzk(f40.a(object0, ((long)(v4 & 0xFFFFF))));
                    goto label_369;
                label_201:
                    v31 = v30;
                    v31.zzl(f40.a(object0, ((long)(v4 & 0xFFFFF))));
                    goto label_369;
                label_204:
                    v31 = v30;
                    v31.zzm(f40.a(object0, ((long)(v4 & 0xFFFFF))));
                    goto label_369;
                label_207:
                    v31 = v30;
                    v31.zzc(f40.a(object0, ((long)(v4 & 0xFFFFF))));
                    goto label_369;
                label_210:
                    v31 = v30;
                    v31.zzg(f40.a(object0, ((long)(v4 & 0xFFFFF))));
                    goto label_369;
                label_213:
                    v31 = v30;
                    v31.zzi(f40.a(object0, ((long)(v4 & 0xFFFFF))));
                    goto label_369;
                label_216:
                    v31 = v30;
                    v31.zzq(f40.a(object0, ((long)(v4 & 0xFFFFF))));
                    goto label_369;
                label_219:
                    v31 = v30;
                    v31.zzh(f40.a(object0, ((long)(v4 & 0xFFFFF))));
                    goto label_369;
                label_222:
                    v31 = v30;
                    v31.zzf(f40.a(object0, ((long)(v4 & 0xFFFFF))));
                    goto label_369;
                label_225:
                    v31 = v30;
                    v31.zze(f40.a(object0, ((long)(v4 & 0xFFFFF))));
                    goto label_369;
                label_228:
                    v31 = v30;
                    v31.zza(f40.a(object0, ((long)(v4 & 0xFFFFF))));
                    goto label_369;
                label_231:
                    v31 = v30;
                    v31.zzp(f40.a(object0, ((long)(v4 & 0xFFFFF))));
                    goto label_369;
                }
                catch(zzjp unused_ex) {
                    goto label_337;
                }
                try {
                label_234:
                    list1 = f40.a(object0, ((long)(v4 & 0xFFFFF)));
                    v30.zzd(list1);
                    x31 = this.w(v3);
                    v31 = v30;
                }
                catch(zzjp unused_ex) {
                    v31 = v30;
                    goto label_337;
                }
                try {
                    object1 = K4.e(object0, v2, list1, x31, object2, z40);
                    goto label_8;
                }
                catch(zzjp unused_ex) {
                    goto label_337;
                }
                try {
                label_240:
                    v30.zzj(f40.a(object0, ((long)(v4 & 0xFFFFF))));
                    goto label_369;
                label_242:
                    v30.zzk(f40.a(object0, ((long)(v4 & 0xFFFFF))));
                    goto label_369;
                label_244:
                    v30.zzl(f40.a(object0, ((long)(v4 & 0xFFFFF))));
                    goto label_369;
                label_246:
                    v30.zzm(f40.a(object0, ((long)(v4 & 0xFFFFF))));
                    goto label_369;
                label_248:
                    I4 i41 = this.x(v3);
                    v30.zza(f40.a(object0, ((long)(v4 & 0xFFFFF))), i41, b30);
                    goto label_369;
                label_251:
                    Object object3 = this.z(v3);
                    long v6 = (long)(this.q(v3) & 0xFFFFF);
                    Object object4 = i5.r(object0, v6);
                    o4 o40 = this.o;
                    if(object4 == null) {
                        object4 = ((n4)o40).zzb(object3);
                        i5.c(v6, object0, object4);
                    }
                    else if(((n4)o40).zzf(object4)) {
                        Object object5 = ((n4)o40).zzb(object3);
                        ((n4)o40).zza(object5, object4);
                        i5.c(v6, object0, object5);
                        object4 = object5;
                    }
                    ((n4)o40).zza(object3);
                    v30.zza(((n4)o40).zze(object4), null, b30);
                    goto label_369;
                label_267:
                    i5.c(v4 & 0xFFFFF, object0, v30.zza());
                    this.p(object0, v2, v3);
                    goto label_369;
                label_270:
                    i5.c(v4 & 0xFFFFF, object0, v30.zzb());
                    this.p(object0, v2, v3);
                    goto label_369;
                label_273:
                    i5.c(v4 & 0xFFFFF, object0, v30.zzl());
                    this.p(object0, v2, v3);
                    goto label_369;
                label_276:
                    i5.c(v4 & 0xFFFFF, object0, v30.zzo());
                    this.p(object0, v2, v3);
                    goto label_369;
                label_279:
                    i5.c(v4 & 0xFFFFF, object0, v30.zzg());
                    this.p(object0, v2, v3);
                    goto label_369;
                label_282:
                    i5.c(v4 & 0xFFFFF, object0, v30.zzk());
                    this.p(object0, v2, v3);
                    goto label_369;
                label_285:
                    i5.c(v4 & 0xFFFFF, object0, v30.zzf());
                    this.p(object0, v2, v3);
                    goto label_369;
                label_288:
                    i5.c(v4 & 0xFFFFF, object0, Boolean.valueOf(v30.zzs()));
                    this.p(object0, v2, v3);
                    goto label_369;
                label_291:
                    this.i(object0, v4, v30);
                    this.p(object0, v2, v3);
                    goto label_369;
                label_294:
                    r4 r42 = (r4)this.e(object0, v2, v3);
                    v30.zzb(r42, this.x(v3), b30);
                    this.g(v2, object0, v3, r42);
                    goto label_369;
                label_298:
                    i5.c(v4 & 0xFFFFF, object0, v30.zzp());
                    this.p(object0, v2, v3);
                    goto label_369;
                label_301:
                    i5.c(v4 & 0xFFFFF, object0, v30.zzj());
                    this.p(object0, v2, v3);
                    goto label_369;
                label_304:
                    v7 = v30.zze();
                    X3 x32 = this.w(v3);
                    if(x32 != null) {
                        goto label_307;
                    }
                    goto label_315;
                }
                catch(zzjp unused_ex) {
                    v31 = v30;
                    goto label_337;
                }
                try {
                label_307:
                    if(!x32.zza(v7)) {
                        object1 = object2 == null ? z40.d(object0) : object2;
                        ((b5)z40).getClass();
                        ((Y4)object1).b(v2 << 3, ((long)v7));
                        goto label_8;
                    }
                }
                catch(zzjp unused_ex) {
                    goto label_336;
                }
                try {
                label_315:
                    i5.c(v4 & 0xFFFFF, object0, v7);
                    this.p(object0, v2, v3);
                    goto label_369;
                }
                catch(zzjp unused_ex) {
                }
                v31 = v30;
                goto label_337;
                try {
                label_320:
                    i5.c(v4 & 0xFFFFF, object0, v30.zzh());
                    this.p(object0, v2, v3);
                    goto label_369;
                label_323:
                    i5.c(v4 & 0xFFFFF, object0, v30.zzm());
                    this.p(object0, v2, v3);
                    goto label_369;
                label_326:
                    i5.c(v4 & 0xFFFFF, object0, v30.zzi());
                    this.p(object0, v2, v3);
                    goto label_369;
                label_329:
                    i5.c(v4 & 0xFFFFF, object0, v30.zzn());
                    this.p(object0, v2, v3);
                    goto label_369;
                label_332:
                    r4 r43 = (r4)this.e(object0, v2, v3);
                    v30.zza(r43, this.x(v3), b30);
                    this.g(v2, object0, v3, r43);
                    goto label_369;
                }
                catch(zzjp unused_ex) {
                }
            }
            catch(Throwable throwable0) {
                goto label_361;
            }
        label_336:
            v31 = v30;
        label_337:
            object1 = object2;
            try {
            label_338:
                z40.getClass();
                object6 = object1 == null ? z40.d(object0) : object1;
            }
            catch(Throwable throwable0) {
                object6 = object1;
                goto label_362;
            }
            try {
                if(!z40.b(object6, v31)) {
                    goto label_351;
                }
                object1 = object6;
                goto label_8;
            }
            catch(Throwable throwable0) {
                goto label_362;
            }
        label_351:
            while(v1 < v) {
                this.k(object0, arr_v[v1], object6, z40, object0);
                ++v1;
            }
            if(object6 != null) {
                z40.c(object0, object6);
            }
            return;
        label_361:
            object6 = object2;
        label_362:
            while(v1 < v) {
                this.k(object0, arr_v[v1], object6, z40, object0);
                ++v1;
            }
            if(object6 != null) {
                z40.c(object0, object6);
            }
            throw throwable0;
        label_369:
            object1 = object2;
        }
    }

    @Override  // com.google.android.gms.internal.measurement.I4
    public final void zza(Object object0, q5 q50) {
        Unsafe unsafe1;
        int v17;
        int v15;
        int v14;
        int v13;
        int v11;
        Map.Entry map$Entry1;
        Map.Entry map$Entry0;
        z3 z30 = (z3)q50;
        int[] arr_v = this.a;
        o4 o40 = this.o;
        boolean z = this.f;
        Z4 z40 = this.m;
        D3 d30 = this.n;
        if(z30.zza() == s5.zzb) {
            ((b5)z40).getClass();
            ((Q3)object0).zzb.zzb(z30);
            if(z) {
                d30.getClass();
                F3 f30 = D3.a(object0);
                if(f30.a.isEmpty()) {
                    map$Entry0 = null;
                }
                else {
                    Object object1 = f30.b().next();
                    map$Entry0 = (Map.Entry)object1;
                }
            }
            else {
                map$Entry0 = null;
            }
            int v = arr_v.length - 3;
            while(v >= 0) {
                int v1 = this.q(v);
                int v2 = arr_v[v];
                if(map$Entry0 == null) {
                    switch((v1 & 0xFF00000) >>> 20) {
                        case 0: {
                            if(this.s(v, object0)) {
                                z30.zza(v2, i5.a(object0, ((long)(v1 & 0xFFFFF))));
                            }
                            break;
                        }
                        case 1: {
                            if(this.s(v, object0)) {
                                z30.zza(v2, i5.h(object0, ((long)(v1 & 0xFFFFF))));
                            }
                            break;
                        }
                        case 2: {
                            if(this.s(v, object0)) {
                                z30.zzb(v2, i5.o(object0, ((long)(v1 & 0xFFFFF))));
                            }
                            break;
                        }
                        case 3: {
                            if(this.s(v, object0)) {
                                z30.zze(v2, i5.o(object0, ((long)(v1 & 0xFFFFF))));
                            }
                            break;
                        }
                        case 4: {
                            if(this.s(v, object0)) {
                                z30.zzc(v2, i5.k(object0, ((long)(v1 & 0xFFFFF))));
                            }
                            break;
                        }
                        case 5: {
                            if(this.s(v, object0)) {
                                z30.zza(v2, i5.o(object0, ((long)(v1 & 0xFFFFF))));
                            }
                            break;
                        }
                        case 6: {
                            if(this.s(v, object0)) {
                                z30.zzb(v2, i5.k(object0, ((long)(v1 & 0xFFFFF))));
                            }
                            break;
                        }
                        case 7: {
                            if(this.s(v, object0)) {
                                z30.zza(v2, i5.s(object0, ((long)(v1 & 0xFFFFF))));
                            }
                            break;
                        }
                        case 8: {
                            if(this.s(v, object0)) {
                                v4.h(v2, i5.r(object0, ((long)(v1 & 0xFFFFF))), z30);
                            }
                            break;
                        }
                        case 9: {
                            if(this.s(v, object0)) {
                                z30.zzb(v2, i5.r(object0, ((long)(v1 & 0xFFFFF))), this.x(v));
                            }
                            break;
                        }
                        case 10: {
                            if(this.s(v, object0)) {
                                z30.zza(v2, ((zzhu)i5.r(object0, ((long)(v1 & 0xFFFFF)))));
                            }
                            break;
                        }
                        case 11: {
                            if(this.s(v, object0)) {
                                z30.zzf(v2, i5.k(object0, ((long)(v1 & 0xFFFFF))));
                            }
                            break;
                        }
                        case 12: {
                            if(this.s(v, object0)) {
                                z30.zza(v2, i5.k(object0, ((long)(v1 & 0xFFFFF))));
                            }
                            break;
                        }
                        case 13: {
                            if(this.s(v, object0)) {
                                z30.zzd(v2, i5.k(object0, ((long)(v1 & 0xFFFFF))));
                            }
                            break;
                        }
                        case 14: {
                            if(this.s(v, object0)) {
                                z30.zzc(v2, i5.o(object0, ((long)(v1 & 0xFFFFF))));
                            }
                            break;
                        }
                        case 15: {
                            if(this.s(v, object0)) {
                                z30.zze(v2, i5.k(object0, ((long)(v1 & 0xFFFFF))));
                            }
                            break;
                        }
                        case 16: {
                            if(this.s(v, object0)) {
                                z30.zzd(v2, i5.o(object0, ((long)(v1 & 0xFFFFF))));
                            }
                            break;
                        }
                        case 17: {
                            if(this.s(v, object0)) {
                                z30.zza(v2, i5.r(object0, ((long)(v1 & 0xFFFFF))), this.x(v));
                            }
                            break;
                        }
                        case 18: {
                            K4.zzb(v2, ((List)i5.r(object0, ((long)(v1 & 0xFFFFF)))), z30, false);
                            break;
                        }
                        case 19: {
                            K4.zzf(v2, ((List)i5.r(object0, ((long)(v1 & 0xFFFFF)))), z30, false);
                            break;
                        }
                        case 20: {
                            K4.zzh(v2, ((List)i5.r(object0, ((long)(v1 & 0xFFFFF)))), z30, false);
                            break;
                        }
                        case 21: {
                            K4.zzn(v2, ((List)i5.r(object0, ((long)(v1 & 0xFFFFF)))), z30, false);
                            break;
                        }
                        case 22: {
                            K4.zzg(v2, ((List)i5.r(object0, ((long)(v1 & 0xFFFFF)))), z30, false);
                            break;
                        }
                        case 23: {
                            K4.zze(v2, ((List)i5.r(object0, ((long)(v1 & 0xFFFFF)))), z30, false);
                            break;
                        }
                        case 24: {
                            K4.zzd(v2, ((List)i5.r(object0, ((long)(v1 & 0xFFFFF)))), z30, false);
                            break;
                        }
                        case 25: {
                            K4.zza(v2, ((List)i5.r(object0, ((long)(v1 & 0xFFFFF)))), z30, false);
                            break;
                        }
                        case 26: {
                            K4.zzb(v2, ((List)i5.r(object0, ((long)(v1 & 0xFFFFF)))), z30);
                            break;
                        }
                        case 27: {
                            K4.zzb(v2, ((List)i5.r(object0, ((long)(v1 & 0xFFFFF)))), z30, this.x(v));
                            break;
                        }
                        case 28: {
                            K4.zza(v2, ((List)i5.r(object0, ((long)(v1 & 0xFFFFF)))), z30);
                            break;
                        }
                        case 29: {
                            K4.zzm(v2, ((List)i5.r(object0, ((long)(v1 & 0xFFFFF)))), z30, false);
                            break;
                        }
                        case 30: {
                            K4.zzc(v2, ((List)i5.r(object0, ((long)(v1 & 0xFFFFF)))), z30, false);
                            break;
                        }
                        case 0x1F: {
                            K4.zzi(v2, ((List)i5.r(object0, ((long)(v1 & 0xFFFFF)))), z30, false);
                            break;
                        }
                        case 0x20: {
                            K4.zzj(v2, ((List)i5.r(object0, ((long)(v1 & 0xFFFFF)))), z30, false);
                            break;
                        }
                        case 33: {
                            K4.zzk(v2, ((List)i5.r(object0, ((long)(v1 & 0xFFFFF)))), z30, false);
                            break;
                        }
                        case 34: {
                            K4.zzl(v2, ((List)i5.r(object0, ((long)(v1 & 0xFFFFF)))), z30, false);
                            break;
                        }
                        case 35: {
                            K4.zzb(v2, ((List)i5.r(object0, ((long)(v1 & 0xFFFFF)))), z30, true);
                            break;
                        }
                        case 36: {
                            K4.zzf(v2, ((List)i5.r(object0, ((long)(v1 & 0xFFFFF)))), z30, true);
                            break;
                        }
                        case 37: {
                            K4.zzh(v2, ((List)i5.r(object0, ((long)(v1 & 0xFFFFF)))), z30, true);
                            break;
                        }
                        case 38: {
                            K4.zzn(v2, ((List)i5.r(object0, ((long)(v1 & 0xFFFFF)))), z30, true);
                            break;
                        }
                        case 39: {
                            K4.zzg(v2, ((List)i5.r(object0, ((long)(v1 & 0xFFFFF)))), z30, true);
                            break;
                        }
                        case 40: {
                            K4.zze(v2, ((List)i5.r(object0, ((long)(v1 & 0xFFFFF)))), z30, true);
                            break;
                        }
                        case 41: {
                            K4.zzd(v2, ((List)i5.r(object0, ((long)(v1 & 0xFFFFF)))), z30, true);
                            break;
                        }
                        case 42: {
                            K4.zza(v2, ((List)i5.r(object0, ((long)(v1 & 0xFFFFF)))), z30, true);
                            break;
                        }
                        case 43: {
                            K4.zzm(v2, ((List)i5.r(object0, ((long)(v1 & 0xFFFFF)))), z30, true);
                            break;
                        }
                        case 44: {
                            K4.zzc(v2, ((List)i5.r(object0, ((long)(v1 & 0xFFFFF)))), z30, true);
                            break;
                        }
                        case 45: {
                            K4.zzi(v2, ((List)i5.r(object0, ((long)(v1 & 0xFFFFF)))), z30, true);
                            break;
                        }
                        case 46: {
                            K4.zzj(v2, ((List)i5.r(object0, ((long)(v1 & 0xFFFFF)))), z30, true);
                            break;
                        }
                        case 0x2F: {
                            K4.zzk(v2, ((List)i5.r(object0, ((long)(v1 & 0xFFFFF)))), z30, true);
                            break;
                        }
                        case 0x30: {
                            K4.zzl(v2, ((List)i5.r(object0, ((long)(v1 & 0xFFFFF)))), z30, true);
                            break;
                        }
                        case 49: {
                            K4.zza(v2, ((List)i5.r(object0, ((long)(v1 & 0xFFFFF)))), z30, this.x(v));
                            break;
                        }
                        case 50: {
                            Object object2 = i5.r(object0, ((long)(v1 & 0xFFFFF)));
                            if(object2 != null) {
                                ((n4)o40).zza(this.z(v));
                                z30.zza(v2, null, ((n4)o40).zzd(object2));
                            }
                            break;
                        }
                        case 51: {
                            if(this.u(object0, v2, v)) {
                                z30.zza(v2, ((double)(((Double)i5.r(object0, ((long)(v1 & 0xFFFFF)))))));
                            }
                            break;
                        }
                        case 52: {
                            if(this.u(object0, v2, v)) {
                                z30.zza(v2, ((float)(((Float)i5.r(object0, ((long)(v1 & 0xFFFFF)))))));
                            }
                            break;
                        }
                        case 53: {
                            if(this.u(object0, v2, v)) {
                                z30.zzb(v2, v4.v(object0, ((long)(v1 & 0xFFFFF))));
                            }
                            break;
                        }
                        case 54: {
                            if(this.u(object0, v2, v)) {
                                z30.zze(v2, v4.v(object0, ((long)(v1 & 0xFFFFF))));
                            }
                            break;
                        }
                        case 55: {
                            if(this.u(object0, v2, v)) {
                                z30.zzc(v2, v4.r(object0, ((long)(v1 & 0xFFFFF))));
                            }
                            break;
                        }
                        case 56: {
                            if(this.u(object0, v2, v)) {
                                z30.zza(v2, v4.v(object0, ((long)(v1 & 0xFFFFF))));
                            }
                            break;
                        }
                        case 57: {
                            if(this.u(object0, v2, v)) {
                                z30.zzb(v2, v4.r(object0, ((long)(v1 & 0xFFFFF))));
                            }
                            break;
                        }
                        case 58: {
                            if(this.u(object0, v2, v)) {
                                z30.zza(v2, ((Boolean)i5.r(object0, ((long)(v1 & 0xFFFFF)))).booleanValue());
                            }
                            break;
                        }
                        case 59: {
                            if(this.u(object0, v2, v)) {
                                v4.h(v2, i5.r(object0, ((long)(v1 & 0xFFFFF))), z30);
                            }
                            break;
                        }
                        case 60: {
                            if(this.u(object0, v2, v)) {
                                z30.zzb(v2, i5.r(object0, ((long)(v1 & 0xFFFFF))), this.x(v));
                            }
                            break;
                        }
                        case 61: {
                            if(this.u(object0, v2, v)) {
                                z30.zza(v2, ((zzhu)i5.r(object0, ((long)(v1 & 0xFFFFF)))));
                            }
                            break;
                        }
                        case 62: {
                            if(this.u(object0, v2, v)) {
                                z30.zzf(v2, v4.r(object0, ((long)(v1 & 0xFFFFF))));
                            }
                            break;
                        }
                        case 0x3F: {
                            if(this.u(object0, v2, v)) {
                                z30.zza(v2, v4.r(object0, ((long)(v1 & 0xFFFFF))));
                            }
                            break;
                        }
                        case 0x40: {
                            if(this.u(object0, v2, v)) {
                                z30.zzd(v2, v4.r(object0, ((long)(v1 & 0xFFFFF))));
                            }
                            break;
                        }
                        case 65: {
                            if(this.u(object0, v2, v)) {
                                z30.zzc(v2, v4.v(object0, ((long)(v1 & 0xFFFFF))));
                            }
                            break;
                        }
                        case 66: {
                            if(this.u(object0, v2, v)) {
                                z30.zze(v2, v4.r(object0, ((long)(v1 & 0xFFFFF))));
                            }
                            break;
                        }
                        case 67: {
                            if(this.u(object0, v2, v)) {
                                z30.zzd(v2, v4.v(object0, ((long)(v1 & 0xFFFFF))));
                            }
                            break;
                        }
                        case 68: {
                            if(this.u(object0, v2, v)) {
                                z30.zza(v2, i5.r(object0, ((long)(v1 & 0xFFFFF))), this.x(v));
                            }
                        }
                    }
                    v -= 3;
                    continue;
                }
                d30.getClass();
                D3.c(map$Entry0);
                throw null;
            }
            if(map$Entry0 == null) {
                return;
            }
            d30.getClass();
            D3.d(map$Entry0);
            throw null;
        }
        if(z) {
            d30.getClass();
            F3 f31 = D3.a(object0);
            if(f31.a.isEmpty()) {
                map$Entry1 = null;
            }
            else {
                Object object3 = f31.zzd().next();
                map$Entry1 = (Map.Entry)object3;
            }
        }
        else {
            map$Entry1 = null;
        }
        int v3 = arr_v.length;
        Unsafe unsafe0 = v4.q;
        int v4 = 0xFFFFF;
        int v5 = 0;
        int v6 = 0;
        while(v5 < v3) {
            int v7 = this.q(v5);
            int v8 = arr_v[v5];
            int v9 = (v7 & 0xFF00000) >>> 20;
            if(v9 <= 17) {
                int v10 = arr_v[v5 + 2];
                v11 = v3;
                int v12 = v10 & 0xFFFFF;
                if(v12 == v4) {
                    v13 = v8;
                }
                else {
                    if(v12 == 0xFFFFF) {
                        v13 = v8;
                        v6 = 0;
                    }
                    else {
                        v13 = v8;
                        v6 = unsafe0.getInt(object0, ((long)v12));
                    }
                    v4 = v12;
                }
                v14 = v4;
                v15 = 1 << (v10 >>> 20);
            }
            else {
                v11 = v3;
                v13 = v8;
                v14 = v4;
                v15 = 0;
            }
            if(map$Entry1 == null) {
                long v16 = (long)(v7 & 0xFFFFF);
                switch(v9) {
                    case 0: {
                        v17 = v5;
                        unsafe1 = unsafe0;
                        if(this.m(v5, object0, v14, v6, v15)) {
                            z30.zza(v13, i5.a(object0, v16));
                        }
                        break;
                    }
                    case 1: {
                        v17 = v5;
                        unsafe1 = unsafe0;
                        if(this.m(v5, object0, v14, v6, v15)) {
                            z30.zza(v13, i5.h(object0, v16));
                        }
                        break;
                    }
                    case 2: {
                        v17 = v5;
                        unsafe1 = unsafe0;
                        if(this.m(v5, object0, v14, v6, v15)) {
                            z30.zzb(v13, unsafe1.getLong(object0, v16));
                        }
                        break;
                    }
                    case 3: {
                        v17 = v5;
                        unsafe1 = unsafe0;
                        if(this.m(v5, object0, v14, v6, v15)) {
                            z30.zze(v13, unsafe1.getLong(object0, v16));
                        }
                        break;
                    }
                    case 4: {
                        v17 = v5;
                        unsafe1 = unsafe0;
                        if(this.m(v5, object0, v14, v6, v15)) {
                            z30.zzc(v13, unsafe1.getInt(object0, v16));
                        }
                        break;
                    }
                    case 5: {
                        v17 = v5;
                        unsafe1 = unsafe0;
                        if(this.m(v5, object0, v14, v6, v15)) {
                            z30.zza(v13, unsafe1.getLong(object0, v16));
                        }
                        break;
                    }
                    case 6: {
                        v17 = v5;
                        unsafe1 = unsafe0;
                        if(this.m(v5, object0, v14, v6, v15)) {
                            z30.zzb(v13, unsafe1.getInt(object0, v16));
                        }
                        break;
                    }
                    case 7: {
                        v17 = v5;
                        unsafe1 = unsafe0;
                        if(this.m(v5, object0, v14, v6, v15)) {
                            z30.zza(v13, i5.s(object0, v16));
                        }
                        break;
                    }
                    case 8: {
                        v17 = v5;
                        unsafe1 = unsafe0;
                        if(this.m(v5, object0, v14, v6, v15)) {
                            v4.h(v13, unsafe1.getObject(object0, v16), z30);
                        }
                        break;
                    }
                    case 9: {
                        v17 = v5;
                        unsafe1 = unsafe0;
                        if(this.m(v5, object0, v14, v6, v15)) {
                            z30.zzb(v13, unsafe1.getObject(object0, v16), this.x(v17));
                        }
                        break;
                    }
                    case 10: {
                        v17 = v5;
                        unsafe1 = unsafe0;
                        if(this.m(v5, object0, v14, v6, v15)) {
                            z30.zza(v13, ((zzhu)unsafe1.getObject(object0, v16)));
                        }
                        break;
                    }
                    case 11: {
                        v17 = v5;
                        unsafe1 = unsafe0;
                        if(this.m(v5, object0, v14, v6, v15)) {
                            z30.zzf(v13, unsafe1.getInt(object0, v16));
                        }
                        break;
                    }
                    case 12: {
                        v17 = v5;
                        unsafe1 = unsafe0;
                        if(this.m(v5, object0, v14, v6, v15)) {
                            z30.zza(v13, unsafe1.getInt(object0, v16));
                        }
                        break;
                    }
                    case 13: {
                        v17 = v5;
                        unsafe1 = unsafe0;
                        if(this.m(v5, object0, v14, v6, v15)) {
                            z30.zzd(v13, unsafe1.getInt(object0, v16));
                        }
                        break;
                    }
                    case 14: {
                        v17 = v5;
                        unsafe1 = unsafe0;
                        if(this.m(v5, object0, v14, v6, v15)) {
                            z30.zzc(v13, unsafe1.getLong(object0, v16));
                        }
                        break;
                    }
                    case 15: {
                        v17 = v5;
                        unsafe1 = unsafe0;
                        if(this.m(v5, object0, v14, v6, v15)) {
                            z30.zze(v13, unsafe1.getInt(object0, v16));
                        }
                        break;
                    }
                    case 16: {
                        v17 = v5;
                        unsafe1 = unsafe0;
                        if(this.m(v5, object0, v14, v6, v15)) {
                            z30.zzd(v13, unsafe1.getLong(object0, v16));
                        }
                        break;
                    }
                    case 17: {
                        unsafe1 = unsafe0;
                        v17 = v5;
                        if(this.m(v5, object0, v14, v6, v15)) {
                            z30.zza(v13, unsafe1.getObject(object0, v16), this.x(v17));
                        }
                        break;
                    }
                    case 18: {
                        K4.zzb(arr_v[v5], ((List)unsafe0.getObject(object0, v16)), z30, false);
                        v17 = v5;
                        unsafe1 = unsafe0;
                        break;
                    }
                    case 19: {
                        K4.zzf(arr_v[v5], ((List)unsafe0.getObject(object0, v16)), z30, false);
                        v17 = v5;
                        unsafe1 = unsafe0;
                        break;
                    }
                    case 20: {
                        K4.zzh(arr_v[v5], ((List)unsafe0.getObject(object0, v16)), z30, false);
                        v17 = v5;
                        unsafe1 = unsafe0;
                        break;
                    }
                    case 21: {
                        K4.zzn(arr_v[v5], ((List)unsafe0.getObject(object0, v16)), z30, false);
                        v17 = v5;
                        unsafe1 = unsafe0;
                        break;
                    }
                    case 22: {
                        K4.zzg(arr_v[v5], ((List)unsafe0.getObject(object0, v16)), z30, false);
                        v17 = v5;
                        unsafe1 = unsafe0;
                        break;
                    }
                    case 23: {
                        K4.zze(arr_v[v5], ((List)unsafe0.getObject(object0, v16)), z30, false);
                        v17 = v5;
                        unsafe1 = unsafe0;
                        break;
                    }
                    case 24: {
                        K4.zzd(arr_v[v5], ((List)unsafe0.getObject(object0, v16)), z30, false);
                        v17 = v5;
                        unsafe1 = unsafe0;
                        break;
                    }
                    case 25: {
                        K4.zza(arr_v[v5], ((List)unsafe0.getObject(object0, v16)), z30, false);
                        v17 = v5;
                        unsafe1 = unsafe0;
                        break;
                    }
                    case 26: {
                        K4.zzb(arr_v[v5], ((List)unsafe0.getObject(object0, v16)), z30);
                        v17 = v5;
                        unsafe1 = unsafe0;
                        break;
                    }
                    case 27: {
                        K4.zzb(arr_v[v5], ((List)unsafe0.getObject(object0, v16)), z30, this.x(v5));
                        v17 = v5;
                        unsafe1 = unsafe0;
                        break;
                    }
                    case 28: {
                        K4.zza(arr_v[v5], ((List)unsafe0.getObject(object0, v16)), z30);
                        v17 = v5;
                        unsafe1 = unsafe0;
                        break;
                    }
                    case 29: {
                        K4.zzm(arr_v[v5], ((List)unsafe0.getObject(object0, v16)), z30, false);
                        v17 = v5;
                        unsafe1 = unsafe0;
                        break;
                    }
                    case 30: {
                        K4.zzc(arr_v[v5], ((List)unsafe0.getObject(object0, v16)), z30, false);
                        v17 = v5;
                        unsafe1 = unsafe0;
                        break;
                    }
                    case 0x1F: {
                        K4.zzi(arr_v[v5], ((List)unsafe0.getObject(object0, v16)), z30, false);
                        v17 = v5;
                        unsafe1 = unsafe0;
                        break;
                    }
                    case 0x20: {
                        K4.zzj(arr_v[v5], ((List)unsafe0.getObject(object0, v16)), z30, false);
                        v17 = v5;
                        unsafe1 = unsafe0;
                        break;
                    }
                    case 33: {
                        K4.zzk(arr_v[v5], ((List)unsafe0.getObject(object0, v16)), z30, false);
                        v17 = v5;
                        unsafe1 = unsafe0;
                        break;
                    }
                    case 34: {
                        K4.zzl(arr_v[v5], ((List)unsafe0.getObject(object0, v16)), z30, false);
                        v17 = v5;
                        unsafe1 = unsafe0;
                        break;
                    }
                    case 35: {
                        K4.zzb(arr_v[v5], ((List)unsafe0.getObject(object0, v16)), z30, true);
                        v17 = v5;
                        unsafe1 = unsafe0;
                        break;
                    }
                    case 36: {
                        K4.zzf(arr_v[v5], ((List)unsafe0.getObject(object0, v16)), z30, true);
                        v17 = v5;
                        unsafe1 = unsafe0;
                        break;
                    }
                    case 37: {
                        K4.zzh(arr_v[v5], ((List)unsafe0.getObject(object0, v16)), z30, true);
                        v17 = v5;
                        unsafe1 = unsafe0;
                        break;
                    }
                    case 38: {
                        K4.zzn(arr_v[v5], ((List)unsafe0.getObject(object0, v16)), z30, true);
                        v17 = v5;
                        unsafe1 = unsafe0;
                        break;
                    }
                    case 39: {
                        K4.zzg(arr_v[v5], ((List)unsafe0.getObject(object0, v16)), z30, true);
                        v17 = v5;
                        unsafe1 = unsafe0;
                        break;
                    }
                    case 40: {
                        K4.zze(arr_v[v5], ((List)unsafe0.getObject(object0, v16)), z30, true);
                        v17 = v5;
                        unsafe1 = unsafe0;
                        break;
                    }
                    case 41: {
                        K4.zzd(arr_v[v5], ((List)unsafe0.getObject(object0, v16)), z30, true);
                        v17 = v5;
                        unsafe1 = unsafe0;
                        break;
                    }
                    case 42: {
                        K4.zza(arr_v[v5], ((List)unsafe0.getObject(object0, v16)), z30, true);
                        v17 = v5;
                        unsafe1 = unsafe0;
                        break;
                    }
                    case 43: {
                        K4.zzm(arr_v[v5], ((List)unsafe0.getObject(object0, v16)), z30, true);
                        v17 = v5;
                        unsafe1 = unsafe0;
                        break;
                    }
                    case 44: {
                        K4.zzc(arr_v[v5], ((List)unsafe0.getObject(object0, v16)), z30, true);
                        v17 = v5;
                        unsafe1 = unsafe0;
                        break;
                    }
                    case 45: {
                        K4.zzi(arr_v[v5], ((List)unsafe0.getObject(object0, v16)), z30, true);
                        v17 = v5;
                        unsafe1 = unsafe0;
                        break;
                    }
                    case 46: {
                        K4.zzj(arr_v[v5], ((List)unsafe0.getObject(object0, v16)), z30, true);
                        v17 = v5;
                        unsafe1 = unsafe0;
                        break;
                    }
                    case 0x2F: {
                        K4.zzk(arr_v[v5], ((List)unsafe0.getObject(object0, v16)), z30, true);
                        v17 = v5;
                        unsafe1 = unsafe0;
                        break;
                    }
                    case 0x30: {
                        K4.zzl(arr_v[v5], ((List)unsafe0.getObject(object0, v16)), z30, true);
                        v17 = v5;
                        unsafe1 = unsafe0;
                        break;
                    }
                    case 49: {
                        K4.zza(arr_v[v5], ((List)unsafe0.getObject(object0, v16)), z30, this.x(v5));
                        v17 = v5;
                        unsafe1 = unsafe0;
                        break;
                    }
                    case 50: {
                        Object object4 = unsafe0.getObject(object0, v16);
                        if(object4 != null) {
                            ((n4)o40).zza(this.z(v5));
                            z30.zza(v13, null, ((n4)o40).zzd(object4));
                        }
                        v17 = v5;
                        unsafe1 = unsafe0;
                        break;
                    }
                    case 51: {
                        if(this.u(object0, v13, v5)) {
                            z30.zza(v13, ((double)(((Double)i5.r(object0, v16)))));
                        }
                        v17 = v5;
                        unsafe1 = unsafe0;
                        break;
                    }
                    case 52: {
                        if(this.u(object0, v13, v5)) {
                            z30.zza(v13, ((float)(((Float)i5.r(object0, v16)))));
                        }
                        v17 = v5;
                        unsafe1 = unsafe0;
                        break;
                    }
                    case 53: {
                        if(this.u(object0, v13, v5)) {
                            z30.zzb(v13, v4.v(object0, v16));
                        }
                        v17 = v5;
                        unsafe1 = unsafe0;
                        break;
                    }
                    case 54: {
                        if(this.u(object0, v13, v5)) {
                            z30.zze(v13, v4.v(object0, v16));
                        }
                        v17 = v5;
                        unsafe1 = unsafe0;
                        break;
                    }
                    case 55: {
                        if(this.u(object0, v13, v5)) {
                            z30.zzc(v13, v4.r(object0, v16));
                        }
                        v17 = v5;
                        unsafe1 = unsafe0;
                        break;
                    }
                    case 56: {
                        if(this.u(object0, v13, v5)) {
                            z30.zza(v13, v4.v(object0, v16));
                        }
                        v17 = v5;
                        unsafe1 = unsafe0;
                        break;
                    }
                    case 57: {
                        if(this.u(object0, v13, v5)) {
                            z30.zzb(v13, v4.r(object0, v16));
                        }
                        v17 = v5;
                        unsafe1 = unsafe0;
                        break;
                    }
                    case 58: {
                        if(this.u(object0, v13, v5)) {
                            z30.zza(v13, ((Boolean)i5.r(object0, v16)).booleanValue());
                        }
                        v17 = v5;
                        unsafe1 = unsafe0;
                        break;
                    }
                    case 59: {
                        if(this.u(object0, v13, v5)) {
                            v4.h(v13, unsafe0.getObject(object0, v16), z30);
                        }
                        v17 = v5;
                        unsafe1 = unsafe0;
                        break;
                    }
                    case 60: {
                        if(this.u(object0, v13, v5)) {
                            z30.zzb(v13, unsafe0.getObject(object0, v16), this.x(v5));
                        }
                        v17 = v5;
                        unsafe1 = unsafe0;
                        break;
                    }
                    case 61: {
                        if(this.u(object0, v13, v5)) {
                            z30.zza(v13, ((zzhu)unsafe0.getObject(object0, v16)));
                        }
                        v17 = v5;
                        unsafe1 = unsafe0;
                        break;
                    }
                    case 62: {
                        if(this.u(object0, v13, v5)) {
                            z30.zzf(v13, v4.r(object0, v16));
                        }
                        v17 = v5;
                        unsafe1 = unsafe0;
                        break;
                    }
                    case 0x3F: {
                        if(this.u(object0, v13, v5)) {
                            z30.zza(v13, v4.r(object0, v16));
                        }
                        v17 = v5;
                        unsafe1 = unsafe0;
                        break;
                    }
                    case 0x40: {
                        if(this.u(object0, v13, v5)) {
                            z30.zzd(v13, v4.r(object0, v16));
                        }
                        v17 = v5;
                        unsafe1 = unsafe0;
                        break;
                    }
                    case 65: {
                        if(this.u(object0, v13, v5)) {
                            z30.zzc(v13, v4.v(object0, v16));
                        }
                        v17 = v5;
                        unsafe1 = unsafe0;
                        break;
                    }
                    case 66: {
                        if(this.u(object0, v13, v5)) {
                            z30.zze(v13, v4.r(object0, v16));
                        }
                        v17 = v5;
                        unsafe1 = unsafe0;
                        break;
                    }
                    case 67: {
                        if(this.u(object0, v13, v5)) {
                            z30.zzd(v13, v4.v(object0, v16));
                        }
                        v17 = v5;
                        unsafe1 = unsafe0;
                        break;
                    }
                    case 68: {
                        if(this.u(object0, v13, v5)) {
                            z30.zza(v13, unsafe0.getObject(object0, v16), this.x(v5));
                        }
                        v17 = v5;
                        unsafe1 = unsafe0;
                        break;
                    }
                    default: {
                        v17 = v5;
                        unsafe1 = unsafe0;
                        break;
                    }
                }
                v5 = v17 + 3;
                unsafe0 = unsafe1;
                v4 = v14;
                v3 = v11;
                continue;
            }
            d30.getClass();
            D3.c(map$Entry1);
            throw null;
        }
        if(map$Entry1 == null) {
            ((b5)z40).getClass();
            ((Q3)object0).zzb.zzb(z30);
            return;
        }
        d30.getClass();
        D3.d(map$Entry1);
        throw null;
    }

    @Override  // com.google.android.gms.internal.measurement.I4
    public final void zza(Object object0, Object object1) {
        v4.A(object0);
        object1.getClass();
        for(int v = 0; true; v += 3) {
            int[] arr_v = this.a;
            if(v >= arr_v.length) {
                break;
            }
            int v1 = this.q(v);
            long v2 = (long)(0xFFFFF & v1);
            int v3 = arr_v[v];
            switch((v1 & 0xFF00000) >>> 20) {
                case 0: {
                    if(this.s(v, object1)) {
                        i5.d(object0, v2, i5.c.zza(object1, v2));
                        this.n(v, object0);
                    }
                    break;
                }
                case 1: {
                    if(this.s(v, object1)) {
                        i5.e(object0, v2, i5.c.zzb(object1, v2));
                        this.n(v, object0);
                    }
                    break;
                }
                case 2: {
                    if(this.s(v, object1)) {
                        i5.g(object0, v2, i5.c.zze(object1, v2));
                        this.n(v, object0);
                    }
                    break;
                }
                case 3: {
                    if(this.s(v, object1)) {
                        i5.g(object0, v2, i5.c.zze(object1, v2));
                        this.n(v, object0);
                    }
                    break;
                }
                case 4: {
                    if(this.s(v, object1)) {
                        i5.f(object0, v2, i5.c.zzd(object1, v2));
                        this.n(v, object0);
                    }
                    break;
                }
                case 5: {
                    if(this.s(v, object1)) {
                        i5.g(object0, v2, i5.c.zze(object1, v2));
                        this.n(v, object0);
                    }
                    break;
                }
                case 6: {
                    if(this.s(v, object1)) {
                        i5.f(object0, v2, i5.c.zzd(object1, v2));
                        this.n(v, object0);
                    }
                    break;
                }
                case 7: {
                    if(this.s(v, object1)) {
                        i5.n(object0, v2, i5.c.zzc(object1, v2));
                        this.n(v, object0);
                    }
                    break;
                }
                case 8: {
                    if(this.s(v, object1)) {
                        i5.c(v2, object0, i5.r(object1, v2));
                        this.n(v, object0);
                    }
                    break;
                }
                case 9: {
                    this.l(object0, object1, v);
                    break;
                }
                case 10: {
                    if(this.s(v, object1)) {
                        i5.c(v2, object0, i5.r(object1, v2));
                        this.n(v, object0);
                    }
                    break;
                }
                case 11: {
                    if(this.s(v, object1)) {
                        i5.f(object0, v2, i5.c.zzd(object1, v2));
                        this.n(v, object0);
                    }
                    break;
                }
                case 12: {
                    if(this.s(v, object1)) {
                        i5.f(object0, v2, i5.c.zzd(object1, v2));
                        this.n(v, object0);
                    }
                    break;
                }
                case 13: {
                    if(this.s(v, object1)) {
                        i5.f(object0, v2, i5.c.zzd(object1, v2));
                        this.n(v, object0);
                    }
                    break;
                }
                case 14: {
                    if(this.s(v, object1)) {
                        i5.g(object0, v2, i5.c.zze(object1, v2));
                        this.n(v, object0);
                    }
                    break;
                }
                case 15: {
                    if(this.s(v, object1)) {
                        i5.f(object0, v2, i5.c.zzd(object1, v2));
                        this.n(v, object0);
                    }
                    break;
                }
                case 16: {
                    if(this.s(v, object1)) {
                        i5.g(object0, v2, i5.c.zze(object1, v2));
                        this.n(v, object0);
                    }
                    break;
                }
                case 17: {
                    this.l(object0, object1, v);
                    break;
                }
                case 18: 
                case 19: 
                case 20: 
                case 21: 
                case 22: 
                case 23: 
                case 24: 
                case 25: 
                case 26: 
                case 27: 
                case 28: 
                case 29: 
                case 30: 
                case 0x1F: 
                case 0x20: 
                case 33: 
                case 34: 
                case 35: 
                case 36: 
                case 37: 
                case 38: 
                case 39: 
                case 40: 
                case 41: 
                case 42: 
                case 43: 
                case 44: 
                case 45: 
                case 46: 
                case 0x2F: 
                case 0x30: 
                case 49: {
                    this.l.b(v2, object0, object1);
                    break;
                }
                case 50: {
                    Object object2 = i5.r(object0, v2);
                    Object object3 = i5.r(object1, v2);
                    i5.c(v2, object0, ((n4)this.o).zza(object2, object3));
                    break;
                }
                case 51: 
                case 52: 
                case 53: 
                case 54: 
                case 55: 
                case 56: 
                case 57: 
                case 58: 
                case 59: {
                    if(this.u(object1, v3, v)) {
                        i5.c(v2, object0, i5.r(object1, v2));
                        this.p(object0, v3, v);
                    }
                    break;
                }
                case 60: {
                    this.o(v, object0, object1);
                    break;
                }
                case 61: 
                case 62: 
                case 0x3F: 
                case 0x40: 
                case 65: 
                case 66: 
                case 67: {
                    if(this.u(object1, v3, v)) {
                        i5.c(v2, object0, i5.r(object1, v2));
                        this.p(object0, v3, v);
                    }
                    break;
                }
                case 68: {
                    this.o(v, object0, object1);
                }
            }
        }
        K4.f(this.m, object0, object1);
        if(this.f) {
            this.n.getClass();
            F3 f30 = ((N3)object1).zzc;
            if(!f30.a.isEmpty()) {
                ((N3)object0).o().zza(f30);
            }
        }
    }

    @Override  // com.google.android.gms.internal.measurement.I4
    public final void zza(Object object0, byte[] arr_b, int v, int v1, j3 j30) {
        this.b(object0, arr_b, v, v1, 0, j30);
    }

    @Override  // com.google.android.gms.internal.measurement.I4
    public final int zzb(Object object0) {
        int v7;
        int v6;
        int[] arr_v = this.a;
        int v1 = 0;
        for(int v = 0; v < arr_v.length; v += 3) {
            int v2 = this.q(v);
            int v3 = arr_v[v];
            long v4 = (long)(0xFFFFF & v2);
            int v5 = 37;
            switch((v2 & 0xFF00000) >>> 20) {
                case 0: {
                    v6 = v1 * 53;
                    v7 = S3.zza(Double.doubleToLongBits(i5.c.zza(object0, v4)));
                    v1 = v7 + v6;
                    break;
                }
                case 1: {
                    v6 = v1 * 53;
                    v7 = Float.floatToIntBits(i5.c.zzb(object0, v4));
                    v1 = v7 + v6;
                    break;
                }
                case 2: {
                    v6 = v1 * 53;
                    v7 = S3.zza(i5.c.zze(object0, v4));
                    v1 = v7 + v6;
                    break;
                }
                case 3: {
                    v6 = v1 * 53;
                    v7 = S3.zza(i5.c.zze(object0, v4));
                    v1 = v7 + v6;
                    break;
                }
                case 4: {
                    v1 = i5.c.zzd(object0, v4) + v1 * 53;
                    break;
                }
                case 5: {
                    v1 = S3.zza(i5.c.zze(object0, v4)) + v1 * 53;
                    break;
                }
                case 6: {
                    v1 = i5.c.zzd(object0, v4) + v1 * 53;
                    break;
                }
                case 7: {
                    v1 = S3.zza(i5.c.zzc(object0, v4)) + v1 * 53;
                    break;
                }
                case 8: {
                    v1 = ((String)i5.r(object0, v4)).hashCode() + v1 * 53;
                    break;
                }
                case 9: {
                    Object object1 = i5.r(object0, v4);
                    if(object1 != null) {
                        v5 = object1.hashCode();
                    }
                    v1 = v1 * 53 + v5;
                    break;
                }
                case 10: {
                    v1 = i5.r(object0, v4).hashCode() + v1 * 53;
                    break;
                }
                case 11: {
                    v1 = i5.c.zzd(object0, v4) + v1 * 53;
                    break;
                }
                case 12: {
                    v1 = i5.c.zzd(object0, v4) + v1 * 53;
                    break;
                }
                case 13: {
                    v1 = i5.c.zzd(object0, v4) + v1 * 53;
                    break;
                }
                case 14: {
                    v1 = S3.zza(i5.c.zze(object0, v4)) + v1 * 53;
                    break;
                }
                case 15: {
                    v1 = i5.c.zzd(object0, v4) + v1 * 53;
                    break;
                }
                case 16: {
                    v1 = S3.zza(i5.c.zze(object0, v4)) + v1 * 53;
                    break;
                }
                case 17: {
                    Object object2 = i5.r(object0, v4);
                    if(object2 != null) {
                        v5 = object2.hashCode();
                    }
                    v1 = v1 * 53 + v5;
                    break;
                }
                case 18: 
                case 19: 
                case 20: 
                case 21: 
                case 22: 
                case 23: 
                case 24: 
                case 25: 
                case 26: 
                case 27: 
                case 28: 
                case 29: 
                case 30: 
                case 0x1F: 
                case 0x20: 
                case 33: 
                case 34: 
                case 35: 
                case 36: 
                case 37: 
                case 38: 
                case 39: 
                case 40: 
                case 41: 
                case 42: 
                case 43: 
                case 44: 
                case 45: 
                case 46: 
                case 0x2F: 
                case 0x30: 
                case 49: {
                    v1 = i5.r(object0, v4).hashCode() + v1 * 53;
                    break;
                }
                case 50: {
                    v1 = i5.r(object0, v4).hashCode() + v1 * 53;
                    break;
                }
                case 51: {
                    if(this.u(object0, v3, v)) {
                        v1 = S3.zza(Double.doubleToLongBits(((double)(((Double)i5.r(object0, v4)))))) + v1 * 53;
                    }
                    break;
                }
                case 52: {
                    if(this.u(object0, v3, v)) {
                        v1 = Float.floatToIntBits(((float)(((Float)i5.r(object0, v4))))) + v1 * 53;
                    }
                    break;
                }
                case 53: {
                    if(this.u(object0, v3, v)) {
                        v1 = S3.zza(v4.v(object0, v4)) + v1 * 53;
                    }
                    break;
                }
                case 54: {
                    if(this.u(object0, v3, v)) {
                        v1 = S3.zza(v4.v(object0, v4)) + v1 * 53;
                    }
                    break;
                }
                case 55: {
                    if(this.u(object0, v3, v)) {
                        v1 = v4.r(object0, v4) + v1 * 53;
                    }
                    break;
                }
                case 56: {
                    if(this.u(object0, v3, v)) {
                        v1 = S3.zza(v4.v(object0, v4)) + v1 * 53;
                    }
                    break;
                }
                case 57: {
                    if(this.u(object0, v3, v)) {
                        v1 = v4.r(object0, v4) + v1 * 53;
                    }
                    break;
                }
                case 58: {
                    if(this.u(object0, v3, v)) {
                        v1 = S3.zza(((Boolean)i5.r(object0, v4)).booleanValue()) + v1 * 53;
                    }
                    break;
                }
                case 59: {
                    if(this.u(object0, v3, v)) {
                        v1 = ((String)i5.r(object0, v4)).hashCode() + v1 * 53;
                    }
                    break;
                }
                case 60: {
                    if(this.u(object0, v3, v)) {
                        v1 = i5.r(object0, v4).hashCode() + v1 * 53;
                    }
                    break;
                }
                case 61: {
                    if(this.u(object0, v3, v)) {
                        v1 = i5.r(object0, v4).hashCode() + v1 * 53;
                    }
                    break;
                }
                case 62: {
                    if(this.u(object0, v3, v)) {
                        v1 = v4.r(object0, v4) + v1 * 53;
                    }
                    break;
                }
                case 0x3F: {
                    if(this.u(object0, v3, v)) {
                        v1 = v4.r(object0, v4) + v1 * 53;
                    }
                    break;
                }
                case 0x40: {
                    if(this.u(object0, v3, v)) {
                        v1 = v4.r(object0, v4) + v1 * 53;
                    }
                    break;
                }
                case 65: {
                    if(this.u(object0, v3, v)) {
                        v1 = S3.zza(v4.v(object0, v4)) + v1 * 53;
                    }
                    break;
                }
                case 66: {
                    if(this.u(object0, v3, v)) {
                        v1 = v4.r(object0, v4) + v1 * 53;
                    }
                    break;
                }
                case 67: {
                    if(this.u(object0, v3, v)) {
                        v1 = S3.zza(v4.v(object0, v4)) + v1 * 53;
                    }
                    break;
                }
                case 68: {
                    if(this.u(object0, v3, v)) {
                        v1 = i5.r(object0, v4).hashCode() + v1 * 53;
                    }
                }
            }
        }
        ((b5)this.m).getClass();
        int v8 = ((Q3)object0).zzb.hashCode() + v1 * 53;
        if(this.f) {
            this.n.getClass();
            return v8 * 53 + ((N3)object0).zzc.hashCode();
        }
        return v8;
    }

    @Override  // com.google.android.gms.internal.measurement.I4
    public final boolean zzb(Object object0, Object object1) {
        int[] arr_v = this.a;
        for(int v = 0; true; v += 3) {
            boolean z = true;
            if(v >= arr_v.length) {
                break;
            }
            int v1 = this.q(v);
            long v2 = (long)(v1 & 0xFFFFF);
            switch((v1 & 0xFF00000) >>> 20) {
                case 0: {
                    if(!this.t(v, object0, object1) || Double.doubleToLongBits(i5.c.zza(object0, v2)) != Double.doubleToLongBits(i5.c.zza(object1, v2))) {
                        z = false;
                    }
                    break;
                }
                case 1: {
                    if(!this.t(v, object0, object1) || Float.floatToIntBits(i5.c.zzb(object0, v2)) != Float.floatToIntBits(i5.c.zzb(object1, v2))) {
                        z = false;
                    }
                    break;
                }
                case 2: {
                    if(!this.t(v, object0, object1) || i5.c.zze(object0, v2) != i5.c.zze(object1, v2)) {
                        z = false;
                    }
                    break;
                }
                case 3: {
                    if(!this.t(v, object0, object1) || i5.c.zze(object0, v2) != i5.c.zze(object1, v2)) {
                        z = false;
                    }
                    break;
                }
                case 4: {
                    if(!this.t(v, object0, object1) || i5.c.zzd(object0, v2) != i5.c.zzd(object1, v2)) {
                        z = false;
                    }
                    break;
                }
                case 5: {
                    if(!this.t(v, object0, object1) || i5.c.zze(object0, v2) != i5.c.zze(object1, v2)) {
                        z = false;
                    }
                    break;
                }
                case 6: {
                    if(!this.t(v, object0, object1) || i5.c.zzd(object0, v2) != i5.c.zzd(object1, v2)) {
                        z = false;
                    }
                    break;
                }
                case 7: {
                    if(!this.t(v, object0, object1) || i5.c.zzc(object0, v2) != i5.c.zzc(object1, v2)) {
                        z = false;
                    }
                    break;
                }
                case 8: {
                    if(!this.t(v, object0, object1) || !K4.g(i5.r(object0, v2), i5.r(object1, v2))) {
                        z = false;
                    }
                    break;
                }
                case 9: {
                    if(!this.t(v, object0, object1) || !K4.g(i5.r(object0, v2), i5.r(object1, v2))) {
                        z = false;
                    }
                    break;
                }
                case 10: {
                    if(!this.t(v, object0, object1) || !K4.g(i5.r(object0, v2), i5.r(object1, v2))) {
                        z = false;
                    }
                    break;
                }
                case 11: {
                    if(!this.t(v, object0, object1) || i5.c.zzd(object0, v2) != i5.c.zzd(object1, v2)) {
                        z = false;
                    }
                    break;
                }
                case 12: {
                    if(!this.t(v, object0, object1) || i5.c.zzd(object0, v2) != i5.c.zzd(object1, v2)) {
                        z = false;
                    }
                    break;
                }
                case 13: {
                    if(!this.t(v, object0, object1) || i5.c.zzd(object0, v2) != i5.c.zzd(object1, v2)) {
                        z = false;
                    }
                    break;
                }
                case 14: {
                    if(!this.t(v, object0, object1) || i5.c.zze(object0, v2) != i5.c.zze(object1, v2)) {
                        z = false;
                    }
                    break;
                }
                case 15: {
                    if(!this.t(v, object0, object1) || i5.c.zzd(object0, v2) != i5.c.zzd(object1, v2)) {
                        z = false;
                    }
                    break;
                }
                case 16: {
                    if(!this.t(v, object0, object1) || i5.c.zze(object0, v2) != i5.c.zze(object1, v2)) {
                        z = false;
                    }
                    break;
                }
                case 17: {
                    if(!this.t(v, object0, object1) || !K4.g(i5.r(object0, v2), i5.r(object1, v2))) {
                        z = false;
                    }
                    break;
                }
                case 18: 
                case 19: 
                case 20: 
                case 21: 
                case 22: 
                case 23: 
                case 24: 
                case 25: 
                case 26: 
                case 27: 
                case 28: 
                case 29: 
                case 30: 
                case 0x1F: 
                case 0x20: 
                case 33: 
                case 34: 
                case 35: 
                case 36: 
                case 37: 
                case 38: 
                case 39: 
                case 40: 
                case 41: 
                case 42: 
                case 43: 
                case 44: 
                case 45: 
                case 46: 
                case 0x2F: 
                case 0x30: 
                case 49: {
                    z = K4.g(i5.r(object0, v2), i5.r(object1, v2));
                    break;
                }
                case 50: {
                    z = K4.g(i5.r(object0, v2), i5.r(object1, v2));
                    break;
                }
                case 51: 
                case 52: 
                case 53: 
                case 54: 
                case 55: 
                case 56: 
                case 57: 
                case 58: 
                case 59: 
                case 60: 
                case 61: 
                case 62: 
                case 0x3F: 
                case 0x40: 
                case 65: 
                case 66: 
                case 67: 
                case 68: {
                    long v3 = (long)(arr_v[v + 2] & 0xFFFFF);
                    if(i5.c.zzd(object0, v3) != i5.c.zzd(object1, v3) || !K4.g(i5.r(object0, v2), i5.r(object1, v2))) {
                        z = false;
                    }
                }
            }
            if(!z) {
                return false;
            }
        }
        ((b5)this.m).getClass();
        Y4 y40 = ((Q3)object0).zzb;
        ((b5)this.m).getClass();
        if(!y40.equals(((Q3)object1).zzb)) {
            return false;
        }
        if(this.f) {
            this.n.getClass();
            return ((N3)object0).zzc.equals(((N3)object1).zzc);
        }
        return true;
    }

    @Override  // com.google.android.gms.internal.measurement.I4
    public final void zzc(Object object0) {
        if(!v4.B(object0)) {
            return;
        }
        if(object0 instanceof Q3) {
            ((Q3)object0).d(0x7FFFFFFF);
            ((Q3)object0).zza = 0;
            ((Q3)object0).m();
        }
        int[] arr_v = this.a;
        for(int v = 0; v < arr_v.length; v += 3) {
            int v1 = this.q(v);
            long v2 = (long)(0xFFFFF & v1);
            switch((v1 & 0xFF00000) >>> 20) {
                case 9: 
                case 17: {
                    if(this.s(v, object0)) {
                        this.x(v).zzc(v4.q.getObject(object0, v2));
                    }
                    break;
                }
                case 18: 
                case 19: 
                case 20: 
                case 21: 
                case 22: 
                case 23: 
                case 24: 
                case 25: 
                case 26: 
                case 27: 
                case 28: 
                case 29: 
                case 30: 
                case 0x1F: 
                case 0x20: 
                case 33: 
                case 34: 
                case 35: 
                case 36: 
                case 37: 
                case 38: 
                case 39: 
                case 40: 
                case 41: 
                case 42: 
                case 43: 
                case 44: 
                case 45: 
                case 46: 
                case 0x2F: 
                case 0x30: 
                case 49: {
                    this.l.c(object0, v2);
                    break;
                }
                case 50: {
                    Unsafe unsafe0 = v4.q;
                    Object object1 = unsafe0.getObject(object0, v2);
                    if(object1 != null) {
                        unsafe0.putObject(object0, v2, ((n4)this.o).zzc(object1));
                    }
                    break;
                }
                case 60: 
                case 68: {
                    if(this.u(object0, arr_v[v], v)) {
                        this.x(v).zzc(v4.q.getObject(object0, v2));
                    }
                }
            }
        }
        this.m.f(object0);
        if(this.f) {
            this.n.getClass();
            D3.e(object0);
        }
    }

    @Override  // com.google.android.gms.internal.measurement.I4
    public final boolean zzd(Object object0) {
        int v10;
        int v9;
        int v = 0xFFFFF;
        int v2 = 0;
        for(int v1 = 0; v2 < this.i; v1 = v9) {
            int v3 = this.h[v2];
            int v4 = this.a[v3];
            int v5 = this.q(v3);
            int v6 = this.a[v3 + 2];
            int v7 = v6 & 0xFFFFF;
            int v8 = 1 << (v6 >>> 20);
            if(v7 == v) {
                v10 = v;
                v9 = v1;
            }
            else {
                if(v7 != 0xFFFFF) {
                    v1 = v4.q.getInt(object0, ((long)v7));
                }
                v9 = v1;
                v10 = v7;
            }
            if((0x10000000 & v5) != 0 && !this.m(v3, object0, v10, v9, v8)) {
                return false;
            }
            switch((0xFF00000 & v5) >>> 20) {
                case 9: 
                case 17: {
                    if(this.m(v3, object0, v10, v9, v8) && !this.x(v3).zzd(i5.r(object0, ((long)(v5 & 0xFFFFF))))) {
                        return false;
                    }
                    break;
                }
                case 27: 
                case 49: {
                    List list0 = (List)i5.r(object0, ((long)(v5 & 0xFFFFF)));
                    if(!list0.isEmpty()) {
                        I4 i40 = this.x(v3);
                        for(int v11 = 0; v11 < list0.size(); ++v11) {
                            if(!i40.zzd(list0.get(v11))) {
                                return false;
                            }
                        }
                    }
                    break;
                }
                case 50: {
                    Object object1 = i5.r(object0, ((long)(v5 & 0xFFFFF)));
                    n4 n40 = (n4)this.o;
                    if(!((zzkl)object1).isEmpty()) {
                        n40.zza(this.z(v3));
                        throw null;
                    }
                    break;
                }
                case 60: 
                case 68: {
                    if(this.u(object0, v4, v3) && !this.x(v3).zzd(i5.r(object0, ((long)(v5 & 0xFFFFF))))) {
                        return false;
                    }
                }
            }
            ++v2;
            v = v10;
        }
        if(this.f) {
            this.n.getClass();
            return D3.a(object0).zzg();
        }
        return true;
    }
}

