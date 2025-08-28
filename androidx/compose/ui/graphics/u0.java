package androidx.compose.ui.graphics;

import O.i;
import O.l;
import O.o;
import kotlin.f;

public interface U0 {
    public static final T0 Companion;

    static {
        U0.Companion = T0.a;
    }

    static U0 access$and$jd(U0 u00, U0 u01) {
        return u00.super.and(u01);
    }

    static void access$arcToRad$jd(U0 u00, l l0, float f, float f1, boolean z) {
        u00.super.arcToRad(l0, f, f1, z);
    }

    static Z0 access$iterator$jd(U0 u00) {
        return u00.super.iterator();
    }

    static Z0 access$iterator$jd(U0 u00, PathIterator.ConicEvaluation pathIterator$ConicEvaluation0, float f) {
        return u00.super.iterator(pathIterator$ConicEvaluation0, f);
    }

    static U0 access$minus$jd(U0 u00, U0 u01) {
        return u00.super.minus(u01);
    }

    static U0 access$or$jd(U0 u00, U0 u01) {
        return u00.super.or(u01);
    }

    static U0 access$plus$jd(U0 u00, U0 u01) {
        return u00.super.plus(u01);
    }

    static void access$quadraticTo$jd(U0 u00, float f, float f1, float f2, float f3) {
        u00.super.quadraticTo(f, f1, f2, f3);
    }

    static void access$relativeQuadraticTo$jd(U0 u00, float f, float f1, float f2, float f3) {
        u00.super.relativeQuadraticTo(f, f1, f2, f3);
    }

    static void access$rewind$jd(U0 u00) {
        u00.super.rewind();
    }

    static void access$transform-58bKbWc$jd(U0 u00, float[] arr_f) {
        u00.super.transform-58bKbWc(arr_f);
    }

    static U0 access$xor$jd(U0 u00, U0 u01) {
        return u00.super.xor(u01);
    }

    void addArc(l arg1, float arg2, float arg3);

    void addArcRad(l arg1, float arg2, float arg3);

    @f
    void addOval(l arg1);

    void addOval(l arg1, Path.Direction arg2);

    static void addOval$default(U0 u00, l l0, Path.Direction path$Direction0, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addOval");
        }
        if((v & 2) != 0) {
            path$Direction0 = Path.Direction.CounterClockwise;
        }
        ((r)u00).addOval(l0, path$Direction0);
    }

    void addPath-Uv8p0NA(U0 arg1, long arg2);

    static void addPath-Uv8p0NA$default(U0 u00, U0 u01, long v, int v1, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addPath-Uv8p0NA");
        }
        if((v1 & 2) != 0) {
            v = i.Companion.getZero-F1C5BW0();
        }
        ((r)u00).addPath-Uv8p0NA(u01, v);
    }

    @f
    void addRect(l arg1);

    void addRect(l arg1, Path.Direction arg2);

    static void addRect$default(U0 u00, l l0, Path.Direction path$Direction0, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addRect");
        }
        if((v & 2) != 0) {
            path$Direction0 = Path.Direction.CounterClockwise;
        }
        ((r)u00).addRect(l0, path$Direction0);
    }

    @f
    void addRoundRect(o arg1);

    void addRoundRect(o arg1, Path.Direction arg2);

    static void addRoundRect$default(U0 u00, o o0, Path.Direction path$Direction0, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addRoundRect");
        }
        if((v & 2) != 0) {
            path$Direction0 = Path.Direction.CounterClockwise;
        }
        ((r)u00).addRoundRect(o0, path$Direction0);
    }

    default U0 and(U0 u00) {
        U0 u01 = B.Path();
        ((r)u01).op-N5in7k0(this, u00, c1.Companion.getIntersect-b3I0S0c());
        return (r)u01;
    }

    void arcTo(l arg1, float arg2, float arg3, boolean arg4);

    default void arcToRad(l l0, float f, float f1, boolean z) {
        ((r)this).arcTo(l0, f * 57.29578f, f1 * 57.29578f, z);
    }

    void close();

    void cubicTo(float arg1, float arg2, float arg3, float arg4, float arg5, float arg6);

    l getBounds();

    int getFillType-Rg-k1Os();

    boolean isConvex();

    boolean isEmpty();

    default Z0 iterator() {
        return x.PathIterator$default(this, null, 0.0f, 6, null);
    }

    default Z0 iterator(PathIterator.ConicEvaluation pathIterator$ConicEvaluation0, float f) {
        return x.PathIterator(this, pathIterator$ConicEvaluation0, f);
    }

    static Z0 iterator$default(U0 u00, PathIterator.ConicEvaluation pathIterator$ConicEvaluation0, float f, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: iterator");
        }
        if((v & 2) != 0) {
            f = 0.25f;
        }
        return ((r)u00).iterator(pathIterator$ConicEvaluation0, f);
    }

    void lineTo(float arg1, float arg2);

    default U0 minus(U0 u00) {
        U0 u01 = B.Path();
        ((r)u01).op-N5in7k0(this, u00, c1.Companion.getDifference-b3I0S0c());
        return (r)u01;
    }

    void moveTo(float arg1, float arg2);

    boolean op-N5in7k0(U0 arg1, U0 arg2, int arg3);

    default U0 or(U0 u00) {
        return ((r)this).plus(u00);
    }

    default U0 plus(U0 u00) {
        U0 u01 = B.Path();
        ((r)u01).op-N5in7k0(this, u00, c1.Companion.getUnion-b3I0S0c());
        return (r)u01;
    }

    @f
    void quadraticBezierTo(float arg1, float arg2, float arg3, float arg4);

    default void quadraticTo(float f, float f1, float f2, float f3) {
        ((r)this).quadraticBezierTo(f, f1, f2, f3);
    }

    void relativeCubicTo(float arg1, float arg2, float arg3, float arg4, float arg5, float arg6);

    void relativeLineTo(float arg1, float arg2);

    void relativeMoveTo(float arg1, float arg2);

    @f
    void relativeQuadraticBezierTo(float arg1, float arg2, float arg3, float arg4);

    default void relativeQuadraticTo(float f, float f1, float f2, float f3) {
        ((r)this).relativeQuadraticBezierTo(f, f1, f2, f3);
    }

    void reset();

    default void rewind() {
        ((r)this).reset();
    }

    void setFillType-oQ8Xj4U(int arg1);

    default void transform-58bKbWc(float[] arr_f) {
    }

    void translate-k-4lQ0M(long arg1);

    default U0 xor(U0 u00) {
        U0 u01 = B.Path();
        ((r)u01).op-N5in7k0(this, u00, c1.Companion.getXor-b3I0S0c());
        return (r)u01;
    }
}

