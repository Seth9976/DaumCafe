package h0;

import java.util.Arrays;
import kotlin.jvm.internal.A;

public final class d implements a {
    public static final int $stable;
    public static final c Companion;
    public final float[] a;
    public final float[] b;

    static {
        d.Companion = new c(null);
        d.$stable = 8;
    }

    public d(float[] arr_f, float[] arr_f1) {
        super();
        if(arr_f.length != arr_f1.length || arr_f.length == 0) {
            throw new IllegalArgumentException("Array lengths must match and be nonzero");
        }
        this.a = arr_f;
        this.b = arr_f1;
    }

    @Override  // h0.a
    public float convertDpToSp(float f) {
        return c.access$lookupAndInterpolate(d.Companion, f, this.b, this.a);
    }

    @Override  // h0.a
    public float convertSpToDp(float f) {
        return c.access$lookupAndInterpolate(d.Companion, f, this.a, this.b);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof d ? Arrays.equals(this.a, ((d)object0).a) && Arrays.equals(this.b, ((d)object0).b) : false;
    }

    public final float[] getMFromSpValues() {
        return this.a;
    }

    public static void getMFromSpValues$annotations() {
    }

    public final float[] getMToDpValues() {
        return this.b;
    }

    public static void getMToDpValues$annotations() {
    }

    @Override
    public int hashCode() {
        int v = Arrays.hashCode(this.a);
        return Arrays.hashCode(this.b) + v * 0x1F;
    }

    @Override
    public String toString() {
        String s = Arrays.toString(this.a);
        A.checkNotNullExpressionValue(s, "toString(this)");
        String s1 = Arrays.toString(this.b);
        A.checkNotNullExpressionValue(s1, "toString(this)");
        return "FontScaleConverter{fromSpValues=" + s + ", toDpValues=" + s1 + '}';
    }
}

