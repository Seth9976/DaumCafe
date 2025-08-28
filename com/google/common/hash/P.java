package com.google.common.hash;

import com.google.common.base.j0;

public final class p extends h {
    public static final p b;

    static {
        p.b = new p();  // 初始化器: Lcom/google/common/hash/d;-><init>()V
    }

    public static long a(long v, long v1) {
        long v2 = (v1 ^ v) * 0xC6A4A7935BD1E995L;
        long v3 = (v ^ (v2 ^ v2 >>> 0x2F)) * 0xC6A4A7935BD1E995L;
        return (v3 ^ v3 >>> 0x2F) * 0xC6A4A7935BD1E995L;
    }

    public static long b(long v) [...] // Inlined contents

    @Override  // com.google.common.hash.h
    public int bits() {
        return 0x40;
    }

    public static void c(byte[] arr_b, int v, long v1, long v2, long[] arr_v) {
        long v3 = ((G)I.a).getLongLittleEndian(arr_b, v);
        long v4 = ((G)I.a).getLongLittleEndian(arr_b, v + 8);
        long v5 = ((G)I.a).getLongLittleEndian(arr_b, v + 16);
        long v6 = ((G)I.a).getLongLittleEndian(arr_b, v + 24);
        long v7 = v1 + v3;
        long v8 = v4 + v7 + v5;
        arr_v[0] = v8 + v6;
        arr_v[1] = Long.rotateRight(v8, 23) + Long.rotateRight(v2 + v7 + v6, 51) + v7;
    }

    @Override  // com.google.common.hash.h
    public s hashBytes(byte[] arr_b, int v, int v1) {
        long v35;
        long v34;
        long v33;
        long v9;
        int v2 = v + v1;
        j0.checkPositionIndexes(v, v2, arr_b.length);
        long v3 = -6505348102511208375L;
        if(v1 <= 0x20) {
            long v4 = 0xEC9B9EE68CF8F8DDL ^ ((long)v1) * 0xC6A4A7935BD1E995L;
            for(int v5 = 0; v5 < (v1 & -8); v5 += 8) {
                v4 = (v4 ^ p.b(((G)I.a).getLongLittleEndian(arr_b, v + v5) * 0xC6A4A7935BD1E995L) * 0xC6A4A7935BD1E995L) * 0xC6A4A7935BD1E995L;
            }
            if((7 & v1) != 0) {
                int v6 = Math.min(7 & v1, 8);
                long v8 = 0L;
                for(int v7 = 0; v7 < v6; ++v7) {
                    v8 |= (((long)arr_b[(v1 & -8) + v + v7]) & 0xFFL) << v7 * 8;
                }
                v4 = (v4 ^ v8) * 0xC6A4A7935BD1E995L;
            }
            v9 = (v4 ^ v4 >>> 0x2F) * 0xC6A4A7935BD1E995L ^ (v4 ^ v4 >>> 0x2F) * 0xC6A4A7935BD1E995L >>> 0x2F;
        }
        else if(v1 <= 0x40) {
            long v10 = ((G)I.a).getLongLittleEndian(arr_b, v + 24);
            long v11 = ((G)I.a).getLongLittleEndian(arr_b, v);
            long v12 = (((G)I.a).getLongLittleEndian(arr_b, v2 - 16) + ((long)v1)) * -6505348102511208375L + v11;
            long v13 = ((G)I.a).getLongLittleEndian(arr_b, v + 8) + v12;
            long v14 = ((G)I.a).getLongLittleEndian(arr_b, v + 16) + v13;
            long v15 = Long.rotateRight(v14, 0x1F) + Long.rotateRight(v12 + v10, 52) + (Long.rotateRight(v13, 7) + Long.rotateRight(v12, 37));
            long v16 = ((G)I.a).getLongLittleEndian(arr_b, v + 16);
            long v17 = ((G)I.a).getLongLittleEndian(arr_b, v2 - 0x20) + v16;
            long v18 = ((G)I.a).getLongLittleEndian(arr_b, v2 - 8);
            long v19 = ((G)I.a).getLongLittleEndian(arr_b, v2 - 24) + v17;
            long v20 = ((G)I.a).getLongLittleEndian(arr_b, v2 - 16) + v19;
            v9 = (((v20 + v18 + v15) * -6505348102511208375L + (Long.rotateRight(v20, 0x1F) + Long.rotateRight(v17 + v18, 52) + (Long.rotateRight(v19, 7) + Long.rotateRight(v17, 37)) + (v10 + v14)) * 0xC47B6E9E3A970ED3L ^ (v20 + v18 + v15) * -6505348102511208375L + (Long.rotateRight(v20, 0x1F) + Long.rotateRight(v17 + v18, 52) + (Long.rotateRight(v19, 7) + Long.rotateRight(v17, 37)) + (v10 + v14)) * 0xC47B6E9E3A970ED3L >>> 0x2F) * -6505348102511208375L + v15 ^ ((v20 + v18 + v15) * -6505348102511208375L + (Long.rotateRight(v20, 0x1F) + Long.rotateRight(v17 + v18, 52) + (Long.rotateRight(v19, 7) + Long.rotateRight(v17, 37)) + (v10 + v14)) * 0xC47B6E9E3A970ED3L ^ (v20 + v18 + v15) * -6505348102511208375L + (Long.rotateRight(v20, 0x1F) + Long.rotateRight(v17 + v18, 52) + (Long.rotateRight(v19, 7) + Long.rotateRight(v17, 37)) + (v10 + v14)) * 0xC47B6E9E3A970ED3L >>> 0x2F) * -6505348102511208375L + v15 >>> 0x2F) * 0xC47B6E9E3A970ED3L;
        }
        else {
            long v21 = ((G)I.a).getLongLittleEndian(arr_b, v);
            long v22 = ((G)I.a).getLongLittleEndian(arr_b, v2 - 16);
            long v23 = ((G)I.a).getLongLittleEndian(arr_b, v2 - 56);
            long[] arr_v = new long[2];
            long[] arr_v1 = new long[2];
            p.c(arr_b, v2 - 0x40, ((long)v1), v22 ^ 0x8D58AC26AFE12E47L, arr_v);
            p.c(arr_b, v2 - 0x20, ((long)v1) * 0x8D58AC26AFE12E47L, -6505348102511208375L, arr_v1);
            long v24 = (arr_v[1] ^ arr_v[1] >>> 0x2F) * 0x8D58AC26AFE12E47L + (v23 ^ -6505348102511208375L);
            long v25 = Long.rotateRight(v21 + v24, 39) * 0x8D58AC26AFE12E47L;
            long v26 = Long.rotateRight(v22 ^ 0x8D58AC26AFE12E47L, 33) * 0x8D58AC26AFE12E47L;
            int v27 = v1 - 1 & 0xFFFFFFC0;
            int v28 = v;
            while(true) {
                long v29 = v25 + v26 + arr_v[0];
                long v30 = Long.rotateRight(((G)I.a).getLongLittleEndian(arr_b, v28 + 16) + v29, 37);
                long v31 = v26 + arr_v[1];
                long v32 = Long.rotateRight(((G)I.a).getLongLittleEndian(arr_b, v28 + 0x30) + v31, 42);
                v33 = v30 * 0x8D58AC26AFE12E47L ^ arr_v1[1];
                v34 = v32 * 0x8D58AC26AFE12E47L ^ arr_v[0];
                v35 = Long.rotateRight(v24 ^ arr_v1[0], 33);
                p.c(arr_b, v28, arr_v[1] * 0x8D58AC26AFE12E47L, v33 + arr_v1[0], arr_v);
                p.c(arr_b, v28 + 0x20, v35 + arr_v1[1], v34, arr_v1);
                v28 += 0x40;
                v27 -= 0x40;
                if(v27 == 0) {
                    break;
                }
                v24 = v33;
                v26 = v34;
                v25 = v35;
            }
            v9 = p.a((v34 ^ v34 >>> 0x2F) * 0x8D58AC26AFE12E47L + p.a(arr_v[0], arr_v1[0]) + v33, p.a(arr_v[1], arr_v1[1]) + v35);
        }
        long v36 = v1 < 8 ? -6505348102511208375L : ((G)I.a).getLongLittleEndian(arr_b, v);
        if(v1 >= 9) {
            v3 = ((G)I.a).getLongLittleEndian(arr_b, v2 - 8);
        }
        long v37 = p.a(v9 + v3, v36);
        return s.fromLong((v37 != 0L && v37 != 1L ? p.a(v9 + v3, v36) : v37 - 2L));
    }

    @Override
    public String toString() {
        return "Hashing.fingerprint2011()";
    }
}

