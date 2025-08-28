package com.google.common.hash;

import com.google.common.base.I;
import com.google.common.base.j0;
import com.google.common.primitives.l;
import com.google.common.primitives.u;
import java.io.Serializable;
import java.nio.charset.Charset;

final class Murmur3_32HashFunction extends d implements Serializable {
    private static final int C1 = 0xCC9E2D51;
    private static final int C2 = 461845907;
    private static final int CHUNK_SIZE = 4;
    static final t GOOD_FAST_HASH_32;
    static final t MURMUR3_32;
    static final t MURMUR3_32_FIXED;
    private final int seed;
    private static final long serialVersionUID;
    private final boolean supplementaryPlaneFix;

    static {
        Murmur3_32HashFunction.MURMUR3_32 = new Murmur3_32HashFunction(0, false);
        Murmur3_32HashFunction.MURMUR3_32_FIXED = new Murmur3_32HashFunction(0, true);
        Murmur3_32HashFunction.GOOD_FAST_HASH_32 = new Murmur3_32HashFunction(D.a, true);
    }

    public Murmur3_32HashFunction(int v, boolean z) {
        super();
        this.seed = v;
        this.supplementaryPlaneFix = z;
    }

    public static long access$300(char c) {
        return ((long)(c >>> 6)) | 0xC0L | ((long)((c & 0x3F | 0x80) << 8));
    }

    @Override  // com.google.common.hash.d
    public int bits() {
        return 0x20;
    }

    private static long charToThreeUtf8Bytes(char c) {
        return ((long)(c >>> 12)) | 0xE0L | ((long)((c >>> 6 & 0x3F | 0x80) << 8)) | ((long)((c & 0x3F | 0x80) << 16));
    }

    private static long charToTwoUtf8Bytes(char c) [...] // Inlined contents

    private static long codePointToFourUtf8Bytes(int v) {
        return ((long)(v >>> 18)) | 0xF0L | (((long)(v >>> 12 & 0x3F)) | 0x80L) << 8 | (((long)(v >>> 6 & 0x3F)) | 0x80L) << 16 | (((long)(v & 0x3F)) | 0x80L) << 24;
    }

    @Override
    public boolean equals(Object object0) {
        return object0 instanceof Murmur3_32HashFunction && this.seed == ((Murmur3_32HashFunction)object0).seed && this.supplementaryPlaneFix == ((Murmur3_32HashFunction)object0).supplementaryPlaneFix;
    }

    private static s fmix(int v, int v1) {
        int v2 = (v ^ v1 ^ (v ^ v1) >>> 16) * -2048144789;
        int v3 = (v2 ^ v2 >>> 13) * -1028477387;
        return s.fromInt(v3 ^ v3 >>> 16);
    }

    private static int getIntLittleEndian(byte[] arr_b, int v) {
        return l.fromBytes(arr_b[v + 3], arr_b[v + 2], arr_b[v + 1], arr_b[v]);
    }

    @Override  // com.google.common.hash.d
    public s hashBytes(byte[] arr_b, int v, int v1) {
        j0.checkPositionIndexes(v, v + v1, arr_b.length);
        int v2 = this.seed;
        int v3 = 0;
        int v4;
        for(v4 = 0; v4 + 4 <= v1; v4 += 4) {
            v2 = Murmur3_32HashFunction.mixH1(v2, Murmur3_32HashFunction.mixK1(Murmur3_32HashFunction.getIntLittleEndian(arr_b, v4 + v)));
        }
        int v5 = v4;
        for(int v6 = 0; v5 < v1; v6 += 8) {
            v3 ^= u.toInt(arr_b[v + v5]) << v6;
            ++v5;
        }
        return Murmur3_32HashFunction.fmix(Murmur3_32HashFunction.mixK1(v3) ^ v2, v1);
    }

    @Override
    public int hashCode() {
        return Murmur3_32HashFunction.class.hashCode() ^ this.seed;
    }

    @Override  // com.google.common.hash.d
    public s hashInt(int v) {
        return Murmur3_32HashFunction.fmix(Murmur3_32HashFunction.mixH1(this.seed, Murmur3_32HashFunction.mixK1(v)), 4);
    }

    @Override  // com.google.common.hash.d
    public s hashLong(long v) {
        return Murmur3_32HashFunction.fmix(Murmur3_32HashFunction.mixH1(Murmur3_32HashFunction.mixH1(this.seed, Murmur3_32HashFunction.mixK1(((int)v))), Murmur3_32HashFunction.mixK1(((int)(v >>> 0x20)))), 8);
    }

    @Override  // com.google.common.hash.d
    public s hashString(CharSequence charSequence0, Charset charset0) {
        if(I.UTF_8.equals(charset0)) {
            int v = charSequence0.length();
            int v1 = this.seed;
            int v2 = 0;
            int v3 = 0;
            int v4 = 0;
            while(v3 + 4 <= v) {
                int v5 = charSequence0.charAt(v3);
                int v6 = charSequence0.charAt(v3 + 1);
                int v7 = charSequence0.charAt(v3 + 2);
                int v8 = charSequence0.charAt(v3 + 3);
                if(v5 >= 0x80 || v6 >= 0x80 || v7 >= 0x80 || v8 >= 0x80) {
                    break;
                }
                v1 = Murmur3_32HashFunction.mixH1(v1, Murmur3_32HashFunction.mixK1(v6 << 8 | v5 | v7 << 16 | v8 << 24));
                v4 += 4;
                v3 += 4;
            }
            long v9 = 0L;
            while(v3 < v) {
                int v10 = charSequence0.charAt(v3);
                if(v10 < 0x80) {
                    v9 |= ((long)v10) << v2;
                    v2 += 8;
                    ++v4;
                }
                else if(v10 < 0x800) {
                    v9 |= (((long)(((char)v10) >>> 6)) | 0xC0L | ((long)((((char)v10) & 0x3F | 0x80) << 8))) << v2;
                    v2 += 16;
                    v4 += 2;
                }
                else if(v10 < 0xD800 || v10 > 0xDFFF) {
                    v9 |= Murmur3_32HashFunction.charToThreeUtf8Bytes(((char)v10)) << v2;
                    v2 += 24;
                    v4 += 3;
                }
                else {
                    int v11 = Character.codePointAt(charSequence0, v3);
                    if(v11 == v10) {
                        return this.hashBytes(charSequence0.toString().getBytes(charset0));
                    }
                    ++v3;
                    v9 |= Murmur3_32HashFunction.codePointToFourUtf8Bytes(v11) << v2;
                    if(this.supplementaryPlaneFix) {
                        v2 += 0x20;
                    }
                    v4 += 4;
                }
                if(v2 >= 0x20) {
                    v1 = Murmur3_32HashFunction.mixH1(v1, Murmur3_32HashFunction.mixK1(((int)v9)));
                    v9 >>>= 0x20;
                    v2 -= 0x20;
                }
                ++v3;
            }
            return Murmur3_32HashFunction.fmix(Murmur3_32HashFunction.mixK1(((int)v9)) ^ v1, v4);
        }
        return this.hashBytes(charSequence0.toString().getBytes(charset0));
    }

    @Override  // com.google.common.hash.d
    public s hashUnencodedChars(CharSequence charSequence0) {
        int v = this.seed;
        for(int v1 = 1; v1 < charSequence0.length(); v1 += 2) {
            v = Murmur3_32HashFunction.mixH1(v, Murmur3_32HashFunction.mixK1(charSequence0.charAt(v1 - 1) | charSequence0.charAt(v1) << 16));
        }
        if((charSequence0.length() & 1) == 1) {
            v ^= Murmur3_32HashFunction.mixK1(charSequence0.charAt(charSequence0.length() - 1));
        }
        return Murmur3_32HashFunction.fmix(v, charSequence0.length() * 2);
    }

    private static int mixH1(int v, int v1) {
        return Integer.rotateLeft(v ^ v1, 13) * 5 - 430675100;
    }

    private static int mixK1(int v) {
        return Integer.rotateLeft(v * 0xCC9E2D51, 15) * 461845907;
    }

    @Override  // com.google.common.hash.d
    public com.google.common.hash.u newHasher() {
        com.google.common.hash.u u0 = new T();  // 初始化器: Ljava/lang/Object;-><init>()V
        u0.a = this.seed;
        u0.d = 0;
        u0.e = false;
        return u0;
    }

    @Override
    public String toString() {
        return "Hashing.murmur3_32(" + this.seed + ")";
    }
}

