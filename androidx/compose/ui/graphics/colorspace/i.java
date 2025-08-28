package androidx.compose.ui.graphics.colorspace;

import androidx.compose.ui.graphics.e0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public abstract class i {
    public static final h Companion = null;
    public static final int MaxId = 0x3F;
    public static final int MinId = -1;
    public final String a;
    public final long b;
    public final int c;

    static {
        i.Companion = new h(null);
    }

    public i(String s, long v, int v1, s s1) {
        super();
        this.a = s;
        this.b = v;
        this.c = v1;
        if(s.length() == 0) {
            throw new IllegalArgumentException("The name of a color space cannot be null and must contain at least 1 character");
        }
        if(v1 < -1 || v1 > 0x3F) {
            throw new IllegalArgumentException("The id must be between -1 and 63");
        }
    }

    public i(String s, long v, s s1) {
        this(s, v, -1, null);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 == null || this.getClass() != object0.getClass() || this.c != ((i)object0).c) {
            return false;
        }
        return A.areEqual(this.a, ((i)object0).a) ? g.equals-impl0(this.b, ((i)object0).b) : false;
    }

    public final float[] fromXyz(float f, float f1, float f2) {
        float[] arr_f = new float[g.getComponentCount-impl(this.b)];
        arr_f[0] = f;
        arr_f[1] = f1;
        arr_f[2] = f2;
        return this.fromXyz(arr_f);
    }

    public abstract float[] fromXyz(float[] arg1);

    public final int getComponentCount() {
        return g.getComponentCount-impl(this.b);
    }

    public final int getId$ui_graphics_release() {
        return this.c;
    }

    public abstract float getMaxValue(int arg1);

    public abstract float getMinValue(int arg1);

    public final long getModel-xdoWZVw() {
        return this.b;
    }

    public final String getName() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return (g.hashCode-impl(this.b) + this.a.hashCode() * 0x1F) * 0x1F + this.c;
    }

    public boolean isSrgb() {
        return false;
    }

    public abstract boolean isWideGamut();

    @Override
    public String toString() {
        return this.a + " (id=" + this.c + ", model=" + g.toString-impl(this.b) + ')';
    }

    public long toXy$ui_graphics_release(float f, float f1, float f2) {
        float[] arr_f = this.toXyz(f, f1, f2);
        return ((long)Float.floatToRawIntBits(arr_f[0])) << 0x20 | ((long)Float.floatToRawIntBits(arr_f[1])) & 0xFFFFFFFFL;
    }

    public final float[] toXyz(float f, float f1, float f2) {
        return this.toXyz(new float[]{f, f1, f2});
    }

    public abstract float[] toXyz(float[] arg1);

    public float toZ$ui_graphics_release(float f, float f1, float f2) {
        return this.toXyz(f, f1, f2)[2];
    }

    public long xyzaToColor-JlNiLsg$ui_graphics_release(float f, float f1, float f2, float f3, i i0) {
        float[] arr_f = this.fromXyz(f, f1, f2);
        return e0.Color(arr_f[0], arr_f[1], arr_f[2], f3, i0);
    }
}

