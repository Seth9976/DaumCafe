package androidx.compose.ui.graphics;

public abstract class t0 {
    public static final short a;
    public static final short b;
    public static final float c;

    static {
        t0.a = s0.constructor-impl(1.0f);
        t0.b = s0.constructor-impl(-1.0f);
        t0.c = 0.5f;
    }

    public static final short access$getNegativeOne$p() {
        return t0.b;
    }

    public static final short access$getOne$p() {
        return t0.a;
    }

    public static final short floatToHalf(float f) {
        int v = Float.floatToRawIntBits(f);
        int v1 = v >>> 23 & 0xFF;
        if(v1 == 0xFF) {
            return (0x7FFFFF & v) == 0 ? ((short)(v >>> 0x1F << 15 | 0x7C00)) : ((short)(v >>> 0x1F << 15 | 0x7E00));
        }
        if(v1 - 0x70 >= 0x1F) {
            return (short)(v >>> 0x1F << 15 | 0xC400);
        }
        if(v1 - 0x70 <= 0) {
            if(v1 - 0x70 >= -10) {
                int v2 = (0x800000 | 0x7FFFFF & v) >> 0x71 - v1;
                return (short)(v >>> 0x1F << 15 | ((v2 & 0x1000) == 0 ? (0x800000 | 0x7FFFFF & v) >> 0x71 - v1 : v2 + 0x2000) >> 13);
            }
            return (short)(v >>> 0x1F << 15);
        }
        int v3 = (0x7FFFFF & v) >> 13;
        return (v & 0x1000) == 0 ? ((short)(v >>> 0x1F << 15 | v1 - 0x70 << 10 | v3)) : ((short)((v1 - 0x70 << 10 | v3) + 1 | v >>> 0x1F << 15));
    }

    public static final float halfToFloat(short v) {
        int v1 = (0xFFFF & v) >>> 10 & 0x1F;
        if(v1 == 0) {
            if((v & 0x3FF) != 0) {
                float f = Float.intBitsToFloat((v & 0x3FF) + 0x3F000000) - t0.c;
                return (0x8000 & v) == 0 ? f : -f;
            }
            return Float.intBitsToFloat((0x8000 & v) << 16);
        }
        int v2 = (v & 0x3FF) << 13;
        if(v1 == 0x1F) {
            if(v2 != 0) {
                v2 |= 0x400000;
            }
            return Float.intBitsToFloat(0x7F800000 | (0x8000 & v) << 16 | v2);
        }
        return Float.intBitsToFloat(v1 + 0x70 << 23 | (0x8000 & v) << 16 | v2);
    }

    public static final short max-AoSsdG0(short v, short v1) {
        if(!s0.isNaN-impl(v) && !s0.isNaN-impl(v1)) {
            return s0.compareTo-41bOqos(v, v1) >= 0 ? v : v1;
        }
        return s0.Companion.getNaN-slo4al4();
    }

    public static final short min-AoSsdG0(short v, short v1) {
        if(!s0.isNaN-impl(v) && !s0.isNaN-impl(v1)) {
            return s0.compareTo-41bOqos(v, v1) <= 0 ? v : v1;
        }
        return s0.Companion.getNaN-slo4al4();
    }
}

