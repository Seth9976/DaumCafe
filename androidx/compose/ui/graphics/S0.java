package androidx.compose.ui.graphics;

import kotlin.jvm.internal.A;
import kotlin.text.Regex;

public final class s0 implements Comparable {
    public static final r0 Companion = null;
    public static final int MaxExponent = 15;
    public static final int MinExponent = -14;
    public static final int Size = 16;
    public final short b;
    public static final short c;
    public static final short d;
    public static final short e;
    public static final short f;
    public static final short g;
    public static final short h;
    public static final short i;
    public static final short j;
    public static final short k;
    public static final short l;

    static {
        s0.Companion = new r0(null);
        s0.c = 0x1400;
        s0.d = (short)0xFBFF;
        s0.e = 0x7BFF;
        s0.f = 0x400;
        s0.g = 1;
        s0.h = 0x7E00;
        s0.i = (short)0xFC00;
        s0.j = (short)0x8000;
        s0.k = 0x7C00;
        s0.l = 0;
    }

    public s0(short v) {
        super();
        this.b = v;
    }

    public static final short absoluteValue-slo4al4(short v) {
        return (short)(v & 0x7FFF);
    }

    public static final short access$getEpsilon$cp() {
        return s0.c;
    }

    public static final short access$getLowestValue$cp() {
        return s0.d;
    }

    public static final short access$getMaxValue$cp() {
        return s0.e;
    }

    public static final short access$getMinNormal$cp() {
        return s0.f;
    }

    public static final short access$getMinValue$cp() {
        return s0.g;
    }

    public static final short access$getNaN$cp() {
        return s0.h;
    }

    public static final short access$getNegativeInfinity$cp() {
        return s0.i;
    }

    public static final short access$getNegativeZero$cp() {
        return s0.j;
    }

    public static final short access$getPositiveInfinity$cp() {
        return s0.k;
    }

    public static final short access$getPositiveZero$cp() {
        return s0.l;
    }

    public static final s0 box-impl(short v) {
        return new s0(v);
    }

    public static final short ceil-slo4al4(short v) {
        int v1 = 0xFFFF & v;
        int v2 = 1;
        if((v & 0x7FFF) < 0x3C00) {
            if((v & 0x7FFF) == 0) {
                v2 = 0;
            }
            return (short)(-(~(v1 >> 15) & v2) & 0x3C00 | v & 0x8000);
        }
        if((v & 0x7FFF) < 0x6400) {
            int v3 = (1 << 25 - ((v & 0x7FFF) >> 10)) - 1;
            v1 = v1 + ((v1 >> 15) - 1 & v3) & ~v3;
        }
        return (short)v1;
    }

    @Override
    public int compareTo(Object object0) {
        return this.compareTo-41bOqos(((s0)object0).unbox-impl());
    }

    public static int compareTo-41bOqos(short v, short v1) {
        if(s0.isNaN-impl(v)) {
            return !s0.isNaN-impl(v1);
        }
        if(s0.isNaN-impl(v1)) {
            return -1;
        }
        int v2 = (v & 0x8000) == 0 ? v & 0xFFFF : 0x8000 - (v & 0xFFFF);
        return (v1 & 0x8000) == 0 ? A.compare(v2, v1 & 0xFFFF) : A.compare(v2, 0x8000 - (v1 & 0xFFFF));
    }

    public int compareTo-41bOqos(short v) {
        return s0.compareTo-41bOqos(this.b, v);
    }

    public static short constructor-impl(double f) {
        return s0.constructor-impl(((float)f));
    }

    public static short constructor-impl(float f) {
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

    public static short constructor-impl(short v) [...] // Inlined contents

    @Override
    public boolean equals(Object object0) {
        return s0.equals-impl(this.b, object0);
    }

    public static boolean equals-impl(short v, Object object0) {
        return object0 instanceof s0 ? v == ((s0)object0).unbox-impl() : false;
    }

    public static final boolean equals-impl0(short v, short v1) {
        return v == v1;
    }

    public static final short floor-slo4al4(short v) {
        int v1 = 0xFFFF;
        int v2 = v & 0xFFFF;
        if((v & 0x7FFF) < 0x3C00) {
            if(v2 <= 0x8000) {
                v1 = 0;
            }
            return (short)(v & 0x8000 | v1 & 0x3C00);
        }
        if((v & 0x7FFF) < 0x6400) {
            int v3 = (1 << 25 - ((v & 0x7FFF) >> 10)) - 1;
            v2 = v2 + (-(v2 >> 15) & v3) & ~v3;
        }
        return (short)v2;
    }

    public static final int getExponent-impl(short v) {
        return (v >>> 10 & 0x1F) - 15;
    }

    public final short getHalfValue() {
        return this.b;
    }

    public static final short getSign-slo4al4(short v) {
        if(s0.isNaN-impl(v)) {
            return s0.h;
        }
        if(s0.compareTo-41bOqos(v, s0.j) < 0) {
            return t0.access$getNegativeOne$p();
        }
        return s0.compareTo-41bOqos(v, s0.l) <= 0 ? v : t0.access$getOne$p();
    }

    public static final int getSignificand-impl(short v) {
        return v & 0x3FF;
    }

    @Override
    public int hashCode() {
        return s0.hashCode-impl(this.b);
    }

    public static int hashCode-impl(short v) {
        return Short.hashCode(v);
    }

    public static final boolean isFinite-impl(short v) {
        return (v & 0x7FFF) != 0x7C00;
    }

    public static final boolean isInfinite-impl(short v) {
        return (v & 0x7FFF) == 0x7C00;
    }

    public static final boolean isNaN-impl(short v) {
        return (v & 0x7FFF) > 0x7C00;
    }

    public static final boolean isNormalized-impl(short v) {
        return (v & 0x7C00) != 0 && (v & 0x7C00) != 0x7C00;
    }

    public static final short round-slo4al4(short v) {
        int v1 = 0xFFFF;
        int v2 = v & 0xFFFF;
        if((v & 0x7FFF) < 0x3C00) {
            if((v & 0x7FFF) < 0x3800) {
                v1 = 0;
            }
            return (short)(v & 0x8000 | v1 & 0x3C00);
        }
        if((v & 0x7FFF) < 0x6400) {
            int v3 = (v & 0x7FFF) >> 10;
            v2 = v2 + (1 << 24 - v3) & ~((1 << 25 - v3) - 1);
        }
        return (short)v2;
    }

    public static final int toBits-impl(short v) {
        return s0.isNaN-impl(v) ? s0.h : v & 0xFFFF;
    }

    public static final byte toByte-impl(short v) {
        return (byte)(((int)s0.toFloat-impl(v)));
    }

    public static final double toDouble-impl(short v) {
        return (double)s0.toFloat-impl(v);
    }

    public static final float toFloat-impl(short v) {
        int v1 = (0xFFFF & v) >>> 10 & 0x1F;
        if(v1 == 0) {
            if((v & 0x3FF) != 0) {
                float f = Float.intBitsToFloat((v & 0x3FF) + 0x3F000000) - t0.access$getFp32DenormalFloat$p();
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

    public static final String toHexString-impl(short v) {
        StringBuilder stringBuilder0 = new StringBuilder();
        int v1 = (0xFFFF & v) >>> 15;
        int v2 = (0xFFFF & v) >>> 10 & 0x1F;
        if(v2 == 0x1F) {
            if((v & 0x3FF) == 0) {
                if(v1 != 0) {
                    stringBuilder0.append('-');
                }
                stringBuilder0.append("Infinity");
                return stringBuilder0.toString();
            }
            stringBuilder0.append("NaN");
            return stringBuilder0.toString();
        }
        if(v1 == 1) {
            stringBuilder0.append('-');
        }
        if(v2 == 0) {
            if((v & 0x3FF) == 0) {
                stringBuilder0.append("0x0.0p0");
                return stringBuilder0.toString();
            }
            stringBuilder0.append("0x0.");
            String s = Integer.toString(v & 0x3FF, 16);
            A.checkNotNullExpressionValue(s, "toString(this, checkRadix(radix))");
            stringBuilder0.append(new Regex("0{2,}$").replaceFirst(s, ""));
            stringBuilder0.append("p-14");
            return stringBuilder0.toString();
        }
        stringBuilder0.append("0x1.");
        String s1 = Integer.toString(v & 0x3FF, 16);
        A.checkNotNullExpressionValue(s1, "toString(this, checkRadix(radix))");
        stringBuilder0.append(new Regex("0{2,}$").replaceFirst(s1, ""));
        stringBuilder0.append('p');
        stringBuilder0.append(String.valueOf(v2 - 15));
        return stringBuilder0.toString();
    }

    public static final int toInt-impl(short v) {
        return (int)s0.toFloat-impl(v);
    }

    public static final long toLong-impl(short v) {
        return (long)s0.toFloat-impl(v);
    }

    public static final int toRawBits-impl(short v) {
        return v & 0xFFFF;
    }

    public static final short toShort-impl(short v) {
        return (short)(((int)s0.toFloat-impl(v)));
    }

    @Override
    public String toString() {
        return s0.toString-impl(this.b);
    }

    public static String toString-impl(short v) {
        return String.valueOf(s0.toFloat-impl(v));
    }

    public static final short trunc-slo4al4(short v) {
        int v1 = 0xFFFF & v;
        if((v & 0x7FFF) < 0x3C00) {
            return (short)(0x8000 & v);
        }
        if((v & 0x7FFF) < 0x6400) {
            v1 &= ~((1 << 25 - ((v & 0x7FFF) >> 10)) - 1);
        }
        return (short)v1;
    }

    public final short unbox-impl() {
        return this.b;
    }

    public static final short withSign-qCeQghg(short v, short v1) {
        return (short)(v & 0x7FFF | v1 & 0x8000);
    }
}

