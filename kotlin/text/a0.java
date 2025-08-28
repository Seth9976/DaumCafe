package kotlin.text;

import kotlin.D;
import kotlin.I;
import kotlin.KotlinNothingValueException;
import kotlin.M;
import kotlin.jvm.internal.A;
import kotlin.v;
import kotlin.z;

public abstract class a0 {
    public static final String toString-JSWoG40(long v, int v1) {
        return M.ulongToString(v, c.checkRadix(v1));
    }

    public static final String toString-LxnNnR4(byte b, int v) {
        String s = Integer.toString(b & 0xFF, c.checkRadix(v));
        A.checkNotNullExpressionValue(s, "toString(...)");
        return s;
    }

    public static final String toString-V7xB4Y4(int v, int v1) {
        return M.ulongToString(((long)v) & 0xFFFFFFFFL, c.checkRadix(v1));
    }

    public static final String toString-olVBNx4(short v, int v1) {
        String s = Integer.toString(v & 0xFFFF, c.checkRadix(v1));
        A.checkNotNullExpressionValue(s, "toString(...)");
        return s;
    }

    public static final byte toUByte(String s) {
        A.checkNotNullParameter(s, "<this>");
        v v0 = a0.toUByteOrNull(s);
        if(v0 != null) {
            return v0.unbox-impl();
        }
        kotlin.text.M.numberFormatError(s);
        throw new KotlinNothingValueException();
    }

    public static final byte toUByte(String s, int v) {
        A.checkNotNullParameter(s, "<this>");
        v v1 = a0.toUByteOrNull(s, v);
        if(v1 != null) {
            return v1.unbox-impl();
        }
        kotlin.text.M.numberFormatError(s);
        throw new KotlinNothingValueException();
    }

    public static final v toUByteOrNull(String s) {
        A.checkNotNullParameter(s, "<this>");
        return a0.toUByteOrNull(s, 10);
    }

    public static final v toUByteOrNull(String s, int v) {
        A.checkNotNullParameter(s, "<this>");
        z z0 = a0.toUIntOrNull(s, v);
        if(z0 != null) {
            int v1 = z0.unbox-impl();
            return Integer.compareUnsigned(v1, 0xFF) <= 0 ? v.box-impl(((byte)v1)) : null;
        }
        return null;
    }

    public static final int toUInt(String s) {
        A.checkNotNullParameter(s, "<this>");
        z z0 = a0.toUIntOrNull(s);
        if(z0 != null) {
            return z0.unbox-impl();
        }
        kotlin.text.M.numberFormatError(s);
        throw new KotlinNothingValueException();
    }

    public static final int toUInt(String s, int v) {
        A.checkNotNullParameter(s, "<this>");
        z z0 = a0.toUIntOrNull(s, v);
        if(z0 != null) {
            return z0.unbox-impl();
        }
        kotlin.text.M.numberFormatError(s);
        throw new KotlinNothingValueException();
    }

    public static final z toUIntOrNull(String s) {
        A.checkNotNullParameter(s, "<this>");
        return a0.toUIntOrNull(s, 10);
    }

    public static final z toUIntOrNull(String s, int v) {
        A.checkNotNullParameter(s, "<this>");
        c.checkRadix(v);
        int v1 = s.length();
        if(v1 == 0) {
            return null;
        }
        int v2 = 1;
        int v3 = 0;
        int v4 = s.charAt(0);
        if(A.compare(v4, 0x30) >= 0) {
            v2 = 0;
        }
        else if(v1 == 1 || v4 != 43) {
            return null;
        }
        int v5 = 119304647;
        while(v2 < v1) {
            int v6 = c.digitOf(s.charAt(v2), v);
            if(v6 < 0) {
                return null;
            }
            if(Integer.compareUnsigned(v3, v5) > 0) {
                if(v5 == 119304647) {
                    v5 = Integer.divideUnsigned(-1, v);
                    if(Integer.compareUnsigned(v3, v5) > 0) {
                        return null;
                    }
                    goto label_22;
                }
                return null;
            }
        label_22:
            int v7 = v3 * v;
            int v8 = v6 + v7;
            if(Integer.compareUnsigned(v8, v7) < 0) {
                return null;
            }
            ++v2;
            v3 = v8;
        }
        return z.box-impl(v3);
    }

    public static final long toULong(String s) {
        A.checkNotNullParameter(s, "<this>");
        D d0 = a0.toULongOrNull(s);
        if(d0 != null) {
            return d0.unbox-impl();
        }
        kotlin.text.M.numberFormatError(s);
        throw new KotlinNothingValueException();
    }

    public static final long toULong(String s, int v) {
        A.checkNotNullParameter(s, "<this>");
        D d0 = a0.toULongOrNull(s, v);
        if(d0 != null) {
            return d0.unbox-impl();
        }
        kotlin.text.M.numberFormatError(s);
        throw new KotlinNothingValueException();
    }

    public static final D toULongOrNull(String s) {
        A.checkNotNullParameter(s, "<this>");
        return a0.toULongOrNull(s, 10);
    }

    public static final D toULongOrNull(String s, int v) {
        A.checkNotNullParameter(s, "<this>");
        c.checkRadix(v);
        int v1 = s.length();
        if(v1 == 0) {
            return null;
        }
        int v2 = 0;
        int v3 = s.charAt(0);
        if(A.compare(v3, 0x30) < 0 && (v1 == 1 || v3 != 43)) {
            return null;
        }
        long v4 = 0L;
        long v5 = 512409557603043100L;
        while(v2 < v1) {
            int v6 = c.digitOf(s.charAt(v2), v);
            if(v6 < 0) {
                return null;
            }
            if(Long.compareUnsigned(v4, v5) > 0) {
                if(v5 == 512409557603043100L) {
                    v5 = Long.divideUnsigned(-1L, v);
                    if(Long.compareUnsigned(v4, v5) > 0) {
                        return null;
                    }
                    goto label_20;
                }
                return null;
            }
        label_20:
            long v7 = v4 * ((long)v);
            long v8 = (((long)v6) & 0xFFFFFFFFL) + v7;
            if(Long.compareUnsigned(v8, v7) < 0) {
                return null;
            }
            ++v2;
            v4 = v8;
        }
        return D.box-impl(v4);
    }

    public static final short toUShort(String s) {
        A.checkNotNullParameter(s, "<this>");
        I i0 = a0.toUShortOrNull(s);
        if(i0 != null) {
            return i0.unbox-impl();
        }
        kotlin.text.M.numberFormatError(s);
        throw new KotlinNothingValueException();
    }

    public static final short toUShort(String s, int v) {
        A.checkNotNullParameter(s, "<this>");
        I i0 = a0.toUShortOrNull(s, v);
        if(i0 != null) {
            return i0.unbox-impl();
        }
        kotlin.text.M.numberFormatError(s);
        throw new KotlinNothingValueException();
    }

    public static final I toUShortOrNull(String s) {
        A.checkNotNullParameter(s, "<this>");
        return a0.toUShortOrNull(s, 10);
    }

    public static final I toUShortOrNull(String s, int v) {
        A.checkNotNullParameter(s, "<this>");
        z z0 = a0.toUIntOrNull(s, v);
        if(z0 != null) {
            int v1 = z0.unbox-impl();
            return Integer.compareUnsigned(v1, 0xFFFF) <= 0 ? I.box-impl(((short)v1)) : null;
        }
        return null;
    }
}

