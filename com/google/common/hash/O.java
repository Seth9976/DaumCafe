package com.google.common.hash;

import com.google.common.base.j0;

public final class o extends h {
    public static final o b;

    static {
        o.b = new o();  // 初始化器: Lcom/google/common/hash/d;-><init>()V
    }

    public static long a(long v, long v1, long v2) {
        long v3 = (v ^ v1) * v2;
        long v4 = (v3 ^ v3 >>> 0x2F ^ v1) * v2;
        return (v4 ^ v4 >>> 0x2F) * v2;
    }

    public static void b(byte[] arr_b, int v, long v1, long v2, long[] arr_v) {
        long v3 = ((G)I.a).getLongLittleEndian(arr_b, v);
        long v4 = ((G)I.a).getLongLittleEndian(arr_b, v + 8);
        long v5 = ((G)I.a).getLongLittleEndian(arr_b, v + 16);
        long v6 = ((G)I.a).getLongLittleEndian(arr_b, v + 24);
        long v7 = v1 + v3;
        long v8 = v4 + v7 + v5;
        arr_v[0] = v8 + v6;
        arr_v[1] = Long.rotateRight(v8, 44) + Long.rotateRight(v2 + v7 + v6, 21) + v7;
    }

    @Override  // com.google.common.hash.h
    public int bits() {
        return 0x40;
    }

    @Override  // com.google.common.hash.h
    public s hashBytes(byte[] arr_b, int v, int v1) {
        Enum enum0;
        long v34;
        long v33;
        long v31;
        int v2 = v + v1;
        j0.checkPositionIndexes(v, v2, arr_b.length);
        long v3 = 0x9AE16A3B2F90404FL;
        if(v1 <= 0x20) {
            if(v1 > 16) {
                goto label_15;
            }
            if(v1 >= 8) {
                long v4 = ((long)(v1 * 2)) - 0x651E95C4D06FBFB1L;
                long v5 = ((G)I.a).getLongLittleEndian(arr_b, v);
                long v6 = ((G)I.a).getLongLittleEndian(arr_b, v2 - 8);
                return s.fromLong(o.a(Long.rotateRight(v6, 37) * v4 + (v5 - 0x651E95C4D06FBFB1L), (Long.rotateRight(v5 - 0x651E95C4D06FBFB1L, 25) + v6) * v4, v4));
            }
            if(v1 >= 4) {
                return s.fromLong(o.a(((long)v1) + ((((long)I.a(v, arr_b)) & 0xFFFFFFFFL) << 3), ((long)I.a(v2 - 4, arr_b)) & 0xFFFFFFFFL, ((long)(v1 * 2)) - 0x651E95C4D06FBFB1L));
            }
            if(v1 > 0) {
                long v7 = ((long)((arr_b[v] & 0xFF) + ((arr_b[(v1 >> 1) + v] & 0xFF) << 8))) * 0x9AE16A3B2F90404FL ^ ((long)(((arr_b[v1 - 1 + v] & 0xFF) << 2) + v1)) * 0xC3A5C85C97CB3127L;
                return s.fromLong(0x9AE16A3B2F90404FL * (v7 ^ v7 >>> 0x2F));
            label_15:
                long v8 = ((long)(v1 * 2)) - 0x651E95C4D06FBFB1L;
                long v9 = ((G)I.a).getLongLittleEndian(arr_b, v);
                long v10 = ((G)I.a).getLongLittleEndian(arr_b, v + 8);
                long v11 = ((G)I.a).getLongLittleEndian(arr_b, v2 - 8) * v8;
                return s.fromLong(o.a(Long.rotateRight(v11, 30) + Long.rotateRight(v9 * 0xB492B66FBE98F273L + v10, 43) + ((G)I.a).getLongLittleEndian(arr_b, v2 - 16) * 0x9AE16A3B2F90404FL, Long.rotateRight(v10 - 0x651E95C4D06FBFB1L, 18) + v9 * 0xB492B66FBE98F273L + v11, v8));
            }
        }
        else {
            if(v1 <= 0x40) {
                long v12 = ((long)(v1 * 2)) - 0x651E95C4D06FBFB1L;
                long v13 = ((G)I.a).getLongLittleEndian(arr_b, v);
                long v14 = ((G)I.a).getLongLittleEndian(arr_b, v + 8);
                long v15 = ((G)I.a).getLongLittleEndian(arr_b, v2 - 8) * v12;
                long v16 = Long.rotateRight(v15, 30) + Long.rotateRight(v13 * 0x9AE16A3B2F90404FL + v14, 43) + ((G)I.a).getLongLittleEndian(arr_b, v2 - 16) * 0x9AE16A3B2F90404FL;
                long v17 = ((G)I.a).getLongLittleEndian(arr_b, v + 16) * v12;
                long v18 = ((G)I.a).getLongLittleEndian(arr_b, v + 24);
                long v19 = (((G)I.a).getLongLittleEndian(arr_b, v2 - 0x20) + v16) * v12;
                return s.fromLong(o.a((((G)I.a).getLongLittleEndian(arr_b, v2 - 24) + o.a(v16, v15 + (Long.rotateRight(v14 - 0x651E95C4D06FBFB1L, 18) + v13 * 0x9AE16A3B2F90404FL), v12)) * v12 + (Long.rotateRight(v19, 30) + Long.rotateRight(v17 + v18, 43)), Long.rotateRight(v18 + v13 * 0x9AE16A3B2F90404FL, 18) + v17 + v19, v12));
            }
            long v21 = 1390051526045402406L;
            long[] arr_v = new long[2];
            long[] arr_v1 = new long[2];
            int v22 = (v1 - 1) / 0x40 * 0x40 + v;
            int v23 = v1 - 1 & 0x3F;
            int v24 = v22 + v23;
            int v25 = v;
            long v26 = ((G)I.a).getLongLittleEndian(arr_b, v) + 0x1529CBA0CA458FFL;
            for(long v20 = 2480279821605975764L; true; v20 = v33) {
                long v27 = v26 + v20 + arr_v[0];
                long v28 = Long.rotateRight(((G)I.a).getLongLittleEndian(arr_b, v25 + 8) + v27, 37);
                long v29 = v20 + arr_v[1];
                long v30 = Long.rotateRight(((G)I.a).getLongLittleEndian(arr_b, v25 + 0x30) + v29, 42);
                v31 = v28 * 0xB492B66FBE98F273L ^ arr_v1[1];
                long v32 = arr_v[0];
                v33 = ((G)I.a).getLongLittleEndian(arr_b, v25 + 40) + v32 + v30 * 0xB492B66FBE98F273L;
                v34 = Long.rotateRight(v21 + arr_v1[0], 33) * 0xB492B66FBE98F273L;
                enum0 = I.a;
                o.b(arr_b, v25, arr_v[1] * 0xB492B66FBE98F273L, v31 + arr_v1[0], arr_v);
                o.b(arr_b, v25 + 0x20, v34 + arr_v1[1], ((G)enum0).getLongLittleEndian(arr_b, v25 + 16) + v33, arr_v1);
                v25 += 0x40;
                if(v25 == v22) {
                    break;
                }
                v26 = v34;
                v21 = v31;
            }
            long v35 = ((v31 & 0xFFL) << 1) - 0x4B6D499041670D8DL;
            long v36 = arr_v1[0] + ((long)v23);
            arr_v1[0] = v36;
            long v37 = arr_v[0] + v36;
            arr_v[0] = v37;
            arr_v1[0] += v37;
            long v38 = v34 + v33 + arr_v[0];
            long v39 = Long.rotateRight(((G)enum0).getLongLittleEndian(arr_b, v24 - 55) + v38, 37);
            long v40 = v33 + arr_v[1];
            long v41 = Long.rotateRight(((G)enum0).getLongLittleEndian(arr_b, v24 - 15) + v40, 42);
            long v42 = v39 * v35 ^ arr_v1[1] * 9L;
            long v43 = arr_v[0] * 9L;
            long v44 = ((G)enum0).getLongLittleEndian(arr_b, v24 - 23) + v43 + v41 * v35;
            long v45 = Long.rotateRight(v31 + arr_v1[0], 33) * v35;
            o.b(arr_b, v24 - 0x3F, arr_v[1] * v35, v42 + arr_v1[0], arr_v);
            o.b(arr_b, v24 - 0x1F, v45 + arr_v1[1], ((G)enum0).getLongLittleEndian(arr_b, v24 - 0x2F) + v44, arr_v1);
            v3 = o.a((v44 >>> 0x2F ^ v44) * 0xC3A5C85C97CB3127L + o.a(arr_v[0], arr_v1[0], v35) + v42, o.a(arr_v[1], arr_v1[1], v35) + v45, v35);
        }
        return s.fromLong(v3);
    }

    @Override
    public String toString() {
        return "Hashing.farmHashFingerprint64()";
    }
}

