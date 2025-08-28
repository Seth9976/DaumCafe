package androidx.compose.ui.graphics.drawscope;

import B.e;
import androidx.compose.ui.graphics.B1;
import androidx.compose.ui.graphics.D1;
import androidx.compose.ui.graphics.W0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class o extends j {
    public static final n Companion = null;
    public static final float DefaultMiter = 4.0f;
    public static final float HairlineWidth;
    public final float a;
    public final float b;
    public final int c;
    public final int d;
    public final W0 e;
    public static final int f;
    public static final int g;

    static {
        o.Companion = new n(null);
        o.f = B1.Companion.getButt-KaPHkGw();
        o.g = D1.Companion.getMiter-LxFBmk8();
    }

    public o(float f, float f1, int v, int v1, W0 w00, int v2, s s0) {
        if((v2 & 1) != 0) {
            f = 0.0f;
        }
        if((v2 & 2) != 0) {
            f1 = 4.0f;
        }
        if((v2 & 4) != 0) {
            v = o.f;
        }
        if((v2 & 8) != 0) {
            v1 = o.g;
        }
        if((v2 & 16) != 0) {
            w00 = null;
        }
        this(f, f1, v, v1, w00, null);
    }

    public o(float f, float f1, int v, int v1, W0 w00, s s0) {
        super(null);
        this.a = f;
        this.b = f1;
        this.c = v;
        this.d = v1;
        this.e = w00;
    }

    public static final int access$getDefaultCap$cp() {
        return o.f;
    }

    public static final int access$getDefaultJoin$cp() {
        return o.g;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof o)) {
            return false;
        }
        if(this.a != ((o)object0).a || this.b != ((o)object0).b || !B1.equals-impl0(this.c, ((o)object0).c)) {
            return false;
        }
        return D1.equals-impl0(this.d, ((o)object0).d) ? A.areEqual(this.e, ((o)object0).e) : false;
    }

    public final int getCap-KaPHkGw() {
        return this.c;
    }

    public final int getJoin-LxFBmk8() {
        return this.d;
    }

    public final float getMiter() {
        return this.b;
    }

    public final W0 getPathEffect() {
        return this.e;
    }

    public final float getWidth() {
        return this.a;
    }

    @Override
    public int hashCode() {
        int v = e.a(this.b, Float.hashCode(this.a) * 0x1F, 0x1F);
        int v1 = B1.hashCode-impl(this.c);
        int v2 = D1.hashCode-impl(this.d);
        return this.e == null ? (v2 + (v1 + v) * 0x1F) * 0x1F : (v2 + (v1 + v) * 0x1F) * 0x1F + this.e.hashCode();
    }

    @Override
    public String toString() {
        return "Stroke(width=" + this.a + ", miter=" + this.b + ", cap=" + B1.toString-impl(this.c) + ", join=" + D1.toString-impl(this.d) + ", pathEffect=" + this.e + ')';
    }
}

