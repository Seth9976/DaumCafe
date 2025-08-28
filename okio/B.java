package okio;

import kotlin.jvm.internal.A;
import kotlin.text.N;

public abstract class b {
    public static final i a;
    public static final int b;

    static {
        b.a = new i();
        b.b = 0xB669FD2E;
    }

    public static final int and(byte b, int v) {
        return b & v;
    }

    public static final long and(byte b, long v) {
        return ((long)b) & v;
    }

    public static final long and(int v, long v1) {
        return ((long)v) & v1;
    }

    public static final boolean arrayRangeEquals(byte[] arr_b, int v, byte[] arr_b1, int v1, int v2) {
        A.checkNotNullParameter(arr_b, "a");
        A.checkNotNullParameter(arr_b1, "b");
        for(int v3 = 0; v3 < v2; ++v3) {
            if(arr_b[v3 + v] != arr_b1[v3 + v1]) {
                return false;
            }
        }
        return true;
    }

    public static final void checkOffsetAndCount(long v, long v1, long v2) {
        if((v1 | v2) < 0L || v1 > v || v - v1 < v2) {
            throw new ArrayIndexOutOfBoundsException("size=" + v + " offset=" + v1 + " byteCount=" + v2);
        }
    }

    public static final int getDEFAULT__ByteString_size() {
        return b.b;
    }

    public static final i getDEFAULT__new_UnsafeCursor() {
        return b.a;
    }

    public static void getDEFAULT__new_UnsafeCursor$annotations() {
    }

    public static final int leftRotate(int v, int v1) {
        return v >>> 0x20 - v1 | v << v1;
    }

    public static final long minOf(int v, long v1) {
        return Math.min(v, v1);
    }

    public static final long minOf(long v, int v1) {
        return Math.min(v, v1);
    }

    public static final int resolveDefaultParameter(ByteString byteString0, int v) {
        A.checkNotNullParameter(byteString0, "<this>");
        return v == b.b ? byteString0.size() : v;
    }

    public static final int resolveDefaultParameter(byte[] arr_b, int v) {
        A.checkNotNullParameter(arr_b, "<this>");
        return v == b.b ? arr_b.length : v;
    }

    public static final i resolveDefaultParameter(i i0) {
        A.checkNotNullParameter(i0, "unsafeCursor");
        return i0 == b.a ? new i() : i0;
    }

    public static final int reverseBytes(int v) [...] // Inlined contents

    public static final long reverseBytes(long v) {
        return (v & 0xFFL) << 56 | ((0xFF00000000000000L & v) >>> 56 | (0xFF000000000000L & v) >>> 40 | (0xFF0000000000L & v) >>> 24 | (0xFF00000000L & v) >>> 8 | (0xFF000000L & v) << 8 | (0xFF0000L & v) << 24 | (0xFF00L & v) << 40);
    }

    public static final short reverseBytes(short v) [...] // Inlined contents

    public static final long rightRotate(long v, int v1) {
        return v << 0x40 - v1 | v >>> v1;
    }

    public static final int shl(byte b, int v) {
        return b << v;
    }

    public static final int shr(byte b, int v) {
        return b >> v;
    }

    public static final String toHexString(byte b) {
        return N.concatToString(new char[]{okio.internal.b.getHEX_DIGIT_CHARS()[b >> 4 & 15], okio.internal.b.getHEX_DIGIT_CHARS()[b & 15]});
    }

    public static final String toHexString(int v) {
        int v1 = 0;
        if(v == 0) {
            return "0";
        }
        char[] arr_c = {okio.internal.b.getHEX_DIGIT_CHARS()[v >> 28 & 15], okio.internal.b.getHEX_DIGIT_CHARS()[v >> 24 & 15], okio.internal.b.getHEX_DIGIT_CHARS()[v >> 20 & 15], okio.internal.b.getHEX_DIGIT_CHARS()[v >> 16 & 15], okio.internal.b.getHEX_DIGIT_CHARS()[v >> 12 & 15], okio.internal.b.getHEX_DIGIT_CHARS()[v >> 8 & 15], okio.internal.b.getHEX_DIGIT_CHARS()[v >> 4 & 15], okio.internal.b.getHEX_DIGIT_CHARS()[v & 15]};
        while(v1 < 8 && arr_c[v1] == 0x30) {
            ++v1;
        }
        return N.concatToString(arr_c, v1, 8);
    }

    public static final String toHexString(long v) {
        if(v == 0L) {
            return "0";
        }
        char[] arr_c = {okio.internal.b.getHEX_DIGIT_CHARS()[((int)(v >> 60 & 15L))], okio.internal.b.getHEX_DIGIT_CHARS()[((int)(v >> 56 & 15L))], okio.internal.b.getHEX_DIGIT_CHARS()[((int)(v >> 52 & 15L))], okio.internal.b.getHEX_DIGIT_CHARS()[((int)(v >> 0x30 & 15L))], okio.internal.b.getHEX_DIGIT_CHARS()[((int)(v >> 44 & 15L))], okio.internal.b.getHEX_DIGIT_CHARS()[((int)(v >> 40 & 15L))], okio.internal.b.getHEX_DIGIT_CHARS()[((int)(v >> 36 & 15L))], okio.internal.b.getHEX_DIGIT_CHARS()[((int)(v >> 0x20 & 15L))], okio.internal.b.getHEX_DIGIT_CHARS()[((int)(v >> 28 & 15L))], okio.internal.b.getHEX_DIGIT_CHARS()[((int)(v >> 24 & 15L))], okio.internal.b.getHEX_DIGIT_CHARS()[((int)(v >> 20 & 15L))], okio.internal.b.getHEX_DIGIT_CHARS()[((int)(v >> 16 & 15L))], okio.internal.b.getHEX_DIGIT_CHARS()[((int)(v >> 12 & 15L))], okio.internal.b.getHEX_DIGIT_CHARS()[((int)(v >> 8 & 15L))], okio.internal.b.getHEX_DIGIT_CHARS()[((int)(v >> 4 & 15L))], okio.internal.b.getHEX_DIGIT_CHARS()[((int)(v & 15L))]};
        int v1;
        for(v1 = 0; v1 < 16 && arr_c[v1] == 0x30; ++v1) {
        }
        return N.concatToString(arr_c, v1, 16);
    }

    public static final byte xor(byte b, byte b1) {
        return (byte)(b ^ b1);
    }
}

