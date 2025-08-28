package androidx.compose.ui.graphics.colorspace;

import N5.a;
import U7.l;
import androidx.compose.ui.graphics.e0;
import java.util.Arrays;
import kotlin.collections.G;

public final class Rgb extends i {
    public static final C Companion;
    public final E d;
    public final float e;
    public final float f;
    public final D g;
    public final float[] h;
    public final float[] i;
    public final float[] j;
    public final q k;
    public final l l;
    public final y m;
    public final q n;
    public final l o;
    public final y p;
    public final boolean q;
    public final boolean r;
    public static final a s;

    static {
        Rgb.Companion = new C(null);
        Rgb.s = new a(14);
    }

    public Rgb(Rgb rgb0, float[] arr_f, E e0) {
        this(rgb0.getName(), rgb0.h, e0, arr_f, rgb0.k, rgb0.n, rgb0.e, rgb0.f, rgb0.g, -1);
    }

    public Rgb(String s, float[] arr_f, double f) {
        this(s, Rgb.Companion.computePrimaries$ui_graphics_release(arr_f), C.access$computeWhitePoint(Rgb.Companion, arr_f), f, 0.0f, 1.0f, -1);
    }

    public Rgb(String s, float[] arr_f, l l0, l l1) {
        this(s, Rgb.Companion.computePrimaries$ui_graphics_release(arr_f), C.access$computeWhitePoint(Rgb.Companion, arr_f), null, new A(l0, 0), new A(l1, 1), 0.0f, 1.0f, null, -1);
    }

    public Rgb(String s, float[] arr_f, D d0) {
        this(s, Rgb.Companion.computePrimaries$ui_graphics_release(arr_f), C.access$computeWhitePoint(Rgb.Companion, arr_f), d0, -1);
    }

    public Rgb(String s, float[] arr_f, E e0, double f) {
        this(s, arr_f, e0, f, 0.0f, 1.0f, -1);
    }

    public Rgb(String s, float[] arr_f, E e0, double f, float f1, float f2, int v) {
        int v1 = Double.compare(f, 1.0);
        a a0 = Rgb.s;
        a a1 = v1 == 0 ? a0 : new B(f, 0);
        if(v1 != 0) {
            a0 = new B(f, 1);
        }
        this(s, arr_f, e0, null, a1, a0, f1, f2, new D(f, 1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0x60, null), v);
    }

    public Rgb(String s, float[] arr_f, E e0, l l0, l l1, float f, float f1) {
        this(s, arr_f, e0, null, new A(l0, 2), new A(l1, 3), f, f1, null, -1);
    }

    public Rgb(String s, float[] arr_f, E e0, D d0) {
        this(s, arr_f, e0, d0, -1);
    }

    public Rgb(String s, float[] arr_f, E e0, D d0, int v) {
        this(s, arr_f, e0, null, (d0.getE() != 0.0 || d0.getF() != 0.0 ? new z(d0, 0) : new z(d0, 3)), (d0.getE() != 0.0 || d0.getF() != 0.0 ? new z(d0, 2) : new z(d0, 1)), 0.0f, 1.0f, d0, v);
    }

    public Rgb(String s, float[] arr_f, E e0, float[] arr_f1, q q0, q q1, float f, float f1, D d0, int v) {
        super(s, g.Companion.getRgb-xdoWZVw(), v, null);
        this.d = e0;
        this.e = f;
        this.f = f1;
        this.g = d0;
        this.k = q0;
        this.l = new l() {
            {
                Rgb.this = rgb0;
                super(1);
            }

            public final Double invoke(double f) {
                return Z7.B.coerceIn(Rgb.this.getOetfOrig$ui_graphics_release().invoke(f), Rgb.access$getMin$p(Rgb.this), Rgb.access$getMax$p(Rgb.this));
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Number)object0).doubleValue());
            }
        };
        this.m = new y(this, 0);
        this.n = q1;
        this.o = new l() {
            {
                Rgb.this = rgb0;
                super(1);
            }

            public final Double invoke(double f) {
                double f1 = Z7.B.coerceIn(f, Rgb.access$getMin$p(Rgb.this), Rgb.access$getMax$p(Rgb.this));
                return Rgb.this.getEotfOrig$ui_graphics_release().invoke(f1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Number)object0).doubleValue());
            }
        };
        this.p = new y(this, 1);
        if(arr_f.length != 6 && arr_f.length != 9) {
            throw new IllegalArgumentException("The color space\'s primaries must be defined as an array of 6 floats in xyY or 9 floats in XYZ");
        }
        if(f >= f1) {
            throw new IllegalArgumentException("Invalid range: min=" + f + ", max=" + f1 + "; min must be strictly < max");
        }
        C c0 = Rgb.Companion;
        float[] arr_f2 = C.access$xyPrimaries(c0, arr_f);
        this.h = arr_f2;
        if(arr_f1 == null) {
            this.i = C.access$computeXYZMatrix(c0, arr_f2, e0);
        }
        else if(arr_f1.length == 9) {
            this.i = arr_f1;
        }
        else {
            throw new IllegalArgumentException("Transform must have 9 entries! Has " + arr_f1.length);
        }
        this.j = j.inverse3x3(this.i);
        this.q = C.access$isWideGamut(c0, arr_f2, f, f1);
        this.r = C.access$isSrgb(c0, arr_f2, e0, q0, q1, f, f1, v);
    }

    public static final float access$getMax$p(Rgb rgb0) {
        return rgb0.f;
    }

    public static final float access$getMin$p(Rgb rgb0) {
        return rgb0.e;
    }

    @Override  // androidx.compose.ui.graphics.colorspace.i
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null) {
            Class class0 = object0.getClass();
            if(Rgb.class != class0 || !super.equals(object0)) {
                return false;
            }
            if(Float.compare(((Rgb)object0).e, this.e) != 0) {
                return false;
            }
            if(Float.compare(((Rgb)object0).f, this.f) != 0) {
                return false;
            }
            if(!kotlin.jvm.internal.A.areEqual(this.d, ((Rgb)object0).d)) {
                return false;
            }
            if(!Arrays.equals(this.h, ((Rgb)object0).h)) {
                return false;
            }
            D d0 = ((Rgb)object0).g;
            D d1 = this.g;
            if(d1 != null) {
                return kotlin.jvm.internal.A.areEqual(d1, d0);
            }
            if(d0 == null) {
                return true;
            }
            return kotlin.jvm.internal.A.areEqual(this.k, ((Rgb)object0).k) ? kotlin.jvm.internal.A.areEqual(this.n, ((Rgb)object0).n) : false;
        }
        return false;
    }

    public final float[] fromLinear(float f, float f1, float f2) {
        return this.fromLinear(new float[]{f, f1, f2});
    }

    public final float[] fromLinear(float[] arr_f) {
        arr_f[0] = (float)this.m.invoke(((double)arr_f[0]));
        arr_f[1] = (float)this.m.invoke(((double)arr_f[1]));
        arr_f[2] = (float)this.m.invoke(((double)arr_f[2]));
        return arr_f;
    }

    @Override  // androidx.compose.ui.graphics.colorspace.i
    public float[] fromXyz(float[] arr_f) {
        j.mul3x3Float3(this.j, arr_f);
        arr_f[0] = (float)this.m.invoke(((double)arr_f[0]));
        arr_f[1] = (float)this.m.invoke(((double)arr_f[1]));
        arr_f[2] = (float)this.m.invoke(((double)arr_f[2]));
        return arr_f;
    }

    public final l getEotf() {
        return this.o;
    }

    public final q getEotfFunc$ui_graphics_release() {
        return this.p;
    }

    public final q getEotfOrig$ui_graphics_release() {
        return this.n;
    }

    public final float[] getInverseTransform() {
        float[] arr_f = Arrays.copyOf(this.j, this.j.length);
        kotlin.jvm.internal.A.checkNotNullExpressionValue(arr_f, "copyOf(this, size)");
        return arr_f;
    }

    public final float[] getInverseTransform(float[] arr_f) {
        return G.copyInto$default(this.j, arr_f, 0, 0, 0, 14, null);
    }

    public final float[] getInverseTransform$ui_graphics_release() {
        return this.j;
    }

    @Override  // androidx.compose.ui.graphics.colorspace.i
    public float getMaxValue(int v) {
        return this.f;
    }

    @Override  // androidx.compose.ui.graphics.colorspace.i
    public float getMinValue(int v) {
        return this.e;
    }

    public final l getOetf() {
        return this.l;
    }

    public final q getOetfFunc$ui_graphics_release() {
        return this.m;
    }

    public final q getOetfOrig$ui_graphics_release() {
        return this.k;
    }

    public final float[] getPrimaries() {
        float[] arr_f = Arrays.copyOf(this.h, this.h.length);
        kotlin.jvm.internal.A.checkNotNullExpressionValue(arr_f, "copyOf(this, size)");
        return arr_f;
    }

    public final float[] getPrimaries(float[] arr_f) {
        return G.copyInto$default(this.h, arr_f, 0, 0, 0, 14, null);
    }

    public final float[] getPrimaries$ui_graphics_release() {
        return this.h;
    }

    public final D getTransferParameters() {
        return this.g;
    }

    public final float[] getTransform() {
        float[] arr_f = Arrays.copyOf(this.i, this.i.length);
        kotlin.jvm.internal.A.checkNotNullExpressionValue(arr_f, "copyOf(this, size)");
        return arr_f;
    }

    public final float[] getTransform(float[] arr_f) {
        return G.copyInto$default(this.i, arr_f, 0, 0, 0, 14, null);
    }

    public final float[] getTransform$ui_graphics_release() {
        return this.i;
    }

    public final E getWhitePoint() {
        return this.d;
    }

    @Override  // androidx.compose.ui.graphics.colorspace.i
    public int hashCode() {
        int v = super.hashCode();
        int v1 = this.d.hashCode();
        int v2 = Arrays.hashCode(this.h);
        int v3 = 0;
        int v4 = Float.compare(this.e, 0.0f) == 0 ? 0 : Float.floatToIntBits(this.e);
        int v5 = this.f == 0.0f ? 0 : Float.floatToIntBits(this.f);
        D d0 = this.g;
        if(d0 != null) {
            v3 = d0.hashCode();
        }
        int v6 = (((v2 + (v1 + v * 0x1F) * 0x1F) * 0x1F + v4) * 0x1F + v5) * 0x1F + v3;
        return d0 == null ? this.n.hashCode() + (this.k.hashCode() + v6 * 0x1F) * 0x1F : v6;
    }

    @Override  // androidx.compose.ui.graphics.colorspace.i
    public boolean isSrgb() {
        return this.r;
    }

    @Override  // androidx.compose.ui.graphics.colorspace.i
    public boolean isWideGamut() {
        return this.q;
    }

    public final float[] toLinear(float f, float f1, float f2) {
        return this.toLinear(new float[]{f, f1, f2});
    }

    public final float[] toLinear(float[] arr_f) {
        arr_f[0] = (float)this.p.invoke(((double)arr_f[0]));
        arr_f[1] = (float)this.p.invoke(((double)arr_f[1]));
        arr_f[2] = (float)this.p.invoke(((double)arr_f[2]));
        return arr_f;
    }

    @Override  // androidx.compose.ui.graphics.colorspace.i
    public long toXy$ui_graphics_release(float f, float f1, float f2) {
        float f3 = (float)this.p.invoke(((double)f));
        float f4 = (float)this.p.invoke(((double)f1));
        float f5 = (float)this.p.invoke(((double)f2));
        return ((long)Float.floatToRawIntBits(this.i[7] * f5 + (this.i[4] * f4 + this.i[1] * f3))) & 0xFFFFFFFFL | ((long)Float.floatToRawIntBits(this.i[6] * f5 + (this.i[3] * f4 + this.i[0] * f3))) << 0x20;
    }

    @Override  // androidx.compose.ui.graphics.colorspace.i
    public float[] toXyz(float[] arr_f) {
        arr_f[0] = (float)this.p.invoke(((double)arr_f[0]));
        arr_f[1] = (float)this.p.invoke(((double)arr_f[1]));
        arr_f[2] = (float)this.p.invoke(((double)arr_f[2]));
        return j.mul3x3Float3(this.i, arr_f);
    }

    @Override  // androidx.compose.ui.graphics.colorspace.i
    public float toZ$ui_graphics_release(float f, float f1, float f2) {
        float f3 = (float)this.p.invoke(((double)f));
        float f4 = (float)this.p.invoke(((double)f1));
        float f5 = (float)this.p.invoke(((double)f2));
        return this.i[8] * f5 + (this.i[5] * f4 + this.i[2] * f3);
    }

    @Override  // androidx.compose.ui.graphics.colorspace.i
    public long xyzaToColor-JlNiLsg$ui_graphics_release(float f, float f1, float f2, float f3, i i0) {
        float f4 = this.j[6] * f2 + (this.j[3] * f1 + this.j[0] * f);
        float f5 = this.j[7] * f2 + (this.j[4] * f1 + this.j[1] * f);
        float f6 = this.j[8] * f2 + (this.j[5] * f1 + this.j[2] * f);
        return e0.Color(((float)this.m.invoke(((double)f4))), ((float)this.m.invoke(((double)f5))), ((float)this.m.invoke(((double)f6))), f3, i0);
    }
}

