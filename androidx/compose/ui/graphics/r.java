package androidx.compose.ui.graphics;

import O.b;
import O.i;
import O.l;
import O.o;
import android.graphics.Matrix;
import android.graphics.Path.FillType;
import android.graphics.Path.Op;
import android.graphics.Path;
import android.graphics.RectF;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class r implements U0 {
    public final Path a;
    public RectF b;
    public float[] c;
    public Matrix d;

    public r() {
        this(null, 1, null);
    }

    public r(Path path0) {
        super();
        this.a = path0;
    }

    public r(Path path0, int v, s s0) {
        if((v & 1) != 0) {
            path0 = new Path();
        }
        this(path0);
    }

    public static void a(l l0) {
        if(Float.isNaN(l0.getLeft()) || Float.isNaN(l0.getTop()) || Float.isNaN(l0.getRight()) || Float.isNaN(l0.getBottom())) {
            B.throwIllegalStateException("Invalid rectangle, make sure no value is NaN");
        }
    }

    @Override  // androidx.compose.ui.graphics.U0
    public void addArc(l l0, float f, float f1) {
        r.a(l0);
        if(this.b == null) {
            this.b = new RectF();
        }
        RectF rectF0 = this.b;
        A.checkNotNull(rectF0);
        rectF0.set(l0.getLeft(), l0.getTop(), l0.getRight(), l0.getBottom());
        RectF rectF1 = this.b;
        A.checkNotNull(rectF1);
        this.a.addArc(rectF1, f, f1);
    }

    @Override  // androidx.compose.ui.graphics.U0
    public void addArcRad(l l0, float f, float f1) {
        this.addArc(l0, f * 57.29578f, f1 * 57.29578f);
    }

    @Override  // androidx.compose.ui.graphics.U0
    public void addOval(l l0) {
        this.addOval(l0, Path.Direction.CounterClockwise);
    }

    @Override  // androidx.compose.ui.graphics.U0
    public void addOval(l l0, Path.Direction path$Direction0) {
        if(this.b == null) {
            this.b = new RectF();
        }
        RectF rectF0 = this.b;
        A.checkNotNull(rectF0);
        rectF0.set(l0.getLeft(), l0.getTop(), l0.getRight(), l0.getBottom());
        RectF rectF1 = this.b;
        A.checkNotNull(rectF1);
        android.graphics.Path.Direction path$Direction1 = B.access$toPlatformPathDirection(path$Direction0);
        this.a.addOval(rectF1, path$Direction1);
    }

    @Override  // androidx.compose.ui.graphics.U0
    public void addPath-Uv8p0NA(U0 u00, long v) {
        if(!(u00 instanceof r)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        Path path0 = ((r)u00).getInternalPath();
        this.a.addPath(path0, i.getX-impl(v), i.getY-impl(v));
    }

    @Override  // androidx.compose.ui.graphics.U0
    public void addRect(l l0) {
        this.addRect(l0, Path.Direction.CounterClockwise);
    }

    @Override  // androidx.compose.ui.graphics.U0
    public void addRect(l l0, Path.Direction path$Direction0) {
        r.a(l0);
        if(this.b == null) {
            this.b = new RectF();
        }
        RectF rectF0 = this.b;
        A.checkNotNull(rectF0);
        rectF0.set(l0.getLeft(), l0.getTop(), l0.getRight(), l0.getBottom());
        RectF rectF1 = this.b;
        A.checkNotNull(rectF1);
        android.graphics.Path.Direction path$Direction1 = B.access$toPlatformPathDirection(path$Direction0);
        this.a.addRect(rectF1, path$Direction1);
    }

    @Override  // androidx.compose.ui.graphics.U0
    public void addRoundRect(o o0) {
        this.addRoundRect(o0, Path.Direction.CounterClockwise);
    }

    @Override  // androidx.compose.ui.graphics.U0
    public void addRoundRect(o o0, Path.Direction path$Direction0) {
        if(this.b == null) {
            this.b = new RectF();
        }
        RectF rectF0 = this.b;
        A.checkNotNull(rectF0);
        rectF0.set(o0.getLeft(), o0.getTop(), o0.getRight(), o0.getBottom());
        if(this.c == null) {
            this.c = new float[8];
        }
        float[] arr_f = this.c;
        A.checkNotNull(arr_f);
        arr_f[0] = b.getX-impl(o0.getTopLeftCornerRadius-kKHJgLs());
        arr_f[1] = b.getY-impl(o0.getTopLeftCornerRadius-kKHJgLs());
        arr_f[2] = b.getX-impl(o0.getTopRightCornerRadius-kKHJgLs());
        arr_f[3] = b.getY-impl(o0.getTopRightCornerRadius-kKHJgLs());
        arr_f[4] = b.getX-impl(o0.getBottomRightCornerRadius-kKHJgLs());
        arr_f[5] = b.getY-impl(o0.getBottomRightCornerRadius-kKHJgLs());
        arr_f[6] = b.getX-impl(o0.getBottomLeftCornerRadius-kKHJgLs());
        arr_f[7] = b.getY-impl(o0.getBottomLeftCornerRadius-kKHJgLs());
        RectF rectF1 = this.b;
        A.checkNotNull(rectF1);
        float[] arr_f1 = this.c;
        A.checkNotNull(arr_f1);
        android.graphics.Path.Direction path$Direction1 = B.access$toPlatformPathDirection(path$Direction0);
        this.a.addRoundRect(rectF1, arr_f1, path$Direction1);
    }

    @Override  // androidx.compose.ui.graphics.U0
    public U0 and(U0 u00) {
        return U0.super.and(u00);
    }

    @Override  // androidx.compose.ui.graphics.U0
    public void arcTo(l l0, float f, float f1, boolean z) {
        float f2 = l0.getLeft();
        float f3 = l0.getTop();
        float f4 = l0.getRight();
        float f5 = l0.getBottom();
        if(this.b == null) {
            this.b = new RectF();
        }
        RectF rectF0 = this.b;
        A.checkNotNull(rectF0);
        rectF0.set(f2, f3, f4, f5);
        RectF rectF1 = this.b;
        A.checkNotNull(rectF1);
        this.a.arcTo(rectF1, f, f1, z);
    }

    @Override  // androidx.compose.ui.graphics.U0
    public void arcToRad(l l0, float f, float f1, boolean z) {
        U0.super.arcToRad(l0, f, f1, z);
    }

    @Override  // androidx.compose.ui.graphics.U0
    public void close() {
        this.a.close();
    }

    @Override  // androidx.compose.ui.graphics.U0
    public void cubicTo(float f, float f1, float f2, float f3, float f4, float f5) {
        this.a.cubicTo(f, f1, f2, f3, f4, f5);
    }

    @Override  // androidx.compose.ui.graphics.U0
    public l getBounds() {
        if(this.b == null) {
            this.b = new RectF();
        }
        RectF rectF0 = this.b;
        A.checkNotNull(rectF0);
        this.a.computeBounds(rectF0, true);
        return new l(rectF0.left, rectF0.top, rectF0.right, rectF0.bottom);
    }

    @Override  // androidx.compose.ui.graphics.U0
    public int getFillType-Rg-k1Os() {
        return this.a.getFillType() == Path.FillType.EVEN_ODD ? Y0.Companion.getEvenOdd-Rg-k1Os() : Y0.Companion.getNonZero-Rg-k1Os();
    }

    public final Path getInternalPath() {
        return this.a;
    }

    @Override  // androidx.compose.ui.graphics.U0
    public boolean isConvex() {
        return this.a.isConvex();
    }

    public static void isConvex$annotations() {
    }

    @Override  // androidx.compose.ui.graphics.U0
    public boolean isEmpty() {
        return this.a.isEmpty();
    }

    @Override  // androidx.compose.ui.graphics.U0
    public Z0 iterator() {
        return U0.super.iterator();
    }

    @Override  // androidx.compose.ui.graphics.U0
    public Z0 iterator(PathIterator.ConicEvaluation pathIterator$ConicEvaluation0, float f) {
        return U0.super.iterator(pathIterator$ConicEvaluation0, f);
    }

    @Override  // androidx.compose.ui.graphics.U0
    public void lineTo(float f, float f1) {
        this.a.lineTo(f, f1);
    }

    @Override  // androidx.compose.ui.graphics.U0
    public U0 minus(U0 u00) {
        return U0.super.minus(u00);
    }

    @Override  // androidx.compose.ui.graphics.U0
    public void moveTo(float f, float f1) {
        this.a.moveTo(f, f1);
    }

    @Override  // androidx.compose.ui.graphics.U0
    public boolean op-N5in7k0(U0 u00, U0 u01, int v) {
        Path.Op path$Op0;
        b1 b10 = c1.Companion;
        if(c1.equals-impl0(v, b10.getDifference-b3I0S0c())) {
            path$Op0 = Path.Op.DIFFERENCE;
        }
        else if(c1.equals-impl0(v, b10.getIntersect-b3I0S0c())) {
            path$Op0 = Path.Op.INTERSECT;
        }
        else if(c1.equals-impl0(v, b10.getReverseDifference-b3I0S0c())) {
            path$Op0 = Path.Op.REVERSE_DIFFERENCE;
        }
        else {
            path$Op0 = c1.equals-impl0(v, b10.getUnion-b3I0S0c()) ? Path.Op.UNION : Path.Op.XOR;
        }
        if(!(u00 instanceof r)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        Path path0 = ((r)u00).getInternalPath();
        if(!(u01 instanceof r)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        Path path1 = ((r)u01).getInternalPath();
        return this.a.op(path0, path1, path$Op0);
    }

    @Override  // androidx.compose.ui.graphics.U0
    public U0 or(U0 u00) {
        return U0.super.or(u00);
    }

    @Override  // androidx.compose.ui.graphics.U0
    public U0 plus(U0 u00) {
        return U0.super.plus(u00);
    }

    @Override  // androidx.compose.ui.graphics.U0
    public void quadraticBezierTo(float f, float f1, float f2, float f3) {
        this.a.quadTo(f, f1, f2, f3);
    }

    @Override  // androidx.compose.ui.graphics.U0
    public void quadraticTo(float f, float f1, float f2, float f3) {
        this.a.quadTo(f, f1, f2, f3);
    }

    @Override  // androidx.compose.ui.graphics.U0
    public void relativeCubicTo(float f, float f1, float f2, float f3, float f4, float f5) {
        this.a.rCubicTo(f, f1, f2, f3, f4, f5);
    }

    @Override  // androidx.compose.ui.graphics.U0
    public void relativeLineTo(float f, float f1) {
        this.a.rLineTo(f, f1);
    }

    @Override  // androidx.compose.ui.graphics.U0
    public void relativeMoveTo(float f, float f1) {
        this.a.rMoveTo(f, f1);
    }

    @Override  // androidx.compose.ui.graphics.U0
    public void relativeQuadraticBezierTo(float f, float f1, float f2, float f3) {
        this.a.rQuadTo(f, f1, f2, f3);
    }

    @Override  // androidx.compose.ui.graphics.U0
    public void relativeQuadraticTo(float f, float f1, float f2, float f3) {
        this.a.rQuadTo(f, f1, f2, f3);
    }

    @Override  // androidx.compose.ui.graphics.U0
    public void reset() {
        this.a.reset();
    }

    @Override  // androidx.compose.ui.graphics.U0
    public void rewind() {
        this.a.rewind();
    }

    @Override  // androidx.compose.ui.graphics.U0
    public void setFillType-oQ8Xj4U(int v) {
        Path.FillType path$FillType0 = Y0.equals-impl0(v, Y0.Companion.getEvenOdd-Rg-k1Os()) ? Path.FillType.EVEN_ODD : Path.FillType.WINDING;
        this.a.setFillType(path$FillType0);
    }

    @Override  // androidx.compose.ui.graphics.U0
    public void transform-58bKbWc(float[] arr_f) {
        if(this.d == null) {
            this.d = new Matrix();
        }
        Matrix matrix0 = this.d;
        A.checkNotNull(matrix0);
        n.setFrom-EL8BTi8(matrix0, arr_f);
        Matrix matrix1 = this.d;
        A.checkNotNull(matrix1);
        this.a.transform(matrix1);
    }

    @Override  // androidx.compose.ui.graphics.U0
    public void translate-k-4lQ0M(long v) {
        Matrix matrix0 = this.d;
        if(matrix0 == null) {
            this.d = new Matrix();
        }
        else {
            A.checkNotNull(matrix0);
            matrix0.reset();
        }
        Matrix matrix1 = this.d;
        A.checkNotNull(matrix1);
        matrix1.setTranslate(i.getX-impl(v), i.getY-impl(v));
        Matrix matrix2 = this.d;
        A.checkNotNull(matrix2);
        this.a.transform(matrix2);
    }

    @Override  // androidx.compose.ui.graphics.U0
    public U0 xor(U0 u00) {
        return U0.super.xor(u00);
    }
}

