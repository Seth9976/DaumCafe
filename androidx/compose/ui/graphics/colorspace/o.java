package androidx.compose.ui.graphics.colorspace;

import androidx.compose.ui.graphics.b0;
import kotlin.jvm.internal.s;

public class o {
    public static final m Companion;
    public final i a;
    public final i b;
    public final i c;
    public final i d;
    public final int e;
    public final float[] f;

    static {
        o.Companion = new m(null);
    }

    // 去混淆评级： 低(20)
    public o(i i0, i i1, int v, s s0) {
        this(i0, i1, (g.equals-impl0(i0.getModel-xdoWZVw(), g.Companion.getRgb-xdoWZVw()) ? j.adapt$default(i0, r.INSTANCE.getD50(), null, 2, null) : i0), (g.equals-impl0(i1.getModel-xdoWZVw(), g.Companion.getRgb-xdoWZVw()) ? j.adapt$default(i1, r.INSTANCE.getD50(), null, 2, null) : i1), v, m.access$computeTransform-YBCOT_4(o.Companion, i0, i1, v), null);
    }

    public o(i i0, i i1, i i2, i i3, int v, float[] arr_f, s s0) {
        super();
        this.a = i0;
        this.b = i1;
        this.c = i2;
        this.d = i3;
        this.e = v;
        this.f = arr_f;
    }

    public final i getDestination() {
        return this.b;
    }

    public final int getRenderIntent-uksYyKA() {
        return this.e;
    }

    public final i getSource() {
        return this.a;
    }

    public final float[] transform(float f, float f1, float f2) {
        return this.transform(new float[]{f, f1, f2});
    }

    public float[] transform(float[] arr_f) {
        float[] arr_f1 = this.c.toXyz(arr_f);
        float[] arr_f2 = this.f;
        if(arr_f2 != null) {
            arr_f1[0] *= arr_f2[0];
            arr_f1[1] *= arr_f2[1];
            arr_f1[2] *= arr_f2[2];
        }
        return this.d.fromXyz(arr_f1);
    }

    public long transformToColor-l2rxGTc$ui_graphics_release(long v) {
        float f = b0.getRed-impl(v);
        float f1 = b0.getGreen-impl(v);
        float f2 = b0.getBlue-impl(v);
        float f3 = b0.getAlpha-impl(v);
        long v1 = this.c.toXy$ui_graphics_release(f, f1, f2);
        float f4 = Float.intBitsToFloat(((int)(v1 >> 0x20)));
        float f5 = Float.intBitsToFloat(((int)(v1 & 0xFFFFFFFFL)));
        float f6 = this.c.toZ$ui_graphics_release(f, f1, f2);
        float[] arr_f = this.f;
        if(arr_f != null) {
            f4 *= arr_f[0];
            f5 *= arr_f[1];
            f6 *= arr_f[2];
        }
        return this.d.xyzaToColor-JlNiLsg$ui_graphics_release(f4, f5, f6, f3, this.b);
    }
}

