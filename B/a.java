package B;

import O.r;
import androidx.compose.ui.graphics.O0;
import androidx.compose.ui.graphics.w1;
import androidx.compose.ui.unit.LayoutDirection;
import g0.e;

public abstract class a implements w1 {
    public static final int $stable;
    public final b a;
    public final b b;
    public final b c;
    public final b d;

    public a(b b0, b b1, b b2, b b3) {
        super();
        this.a = b0;
        this.b = b1;
        this.c = b2;
        this.d = b3;
    }

    public final a copy(b b0) {
        return this.copy(b0, b0, b0, b0);
    }

    public abstract a copy(b arg1, b arg2, b arg3, b arg4);

    public static a copy$default(a a0, b b0, b b1, b b2, b b3, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if((v & 1) != 0) {
            b0 = a0.a;
        }
        if((v & 2) != 0) {
            b1 = a0.b;
        }
        if((v & 4) != 0) {
            b2 = a0.c;
        }
        if((v & 8) != 0) {
            b3 = a0.d;
        }
        return a0.copy(b0, b1, b2, b3);
    }

    public abstract O0 createOutline-LjSzlW0(long arg1, float arg2, float arg3, float arg4, float arg5, LayoutDirection arg6);

    @Override  // androidx.compose.ui.graphics.w1
    public final O0 createOutline-Pq9zytI(long v, LayoutDirection layoutDirection0, e e0) {
        float f = this.a.toPx-TmRCtEA(v, e0);
        float f1 = this.b.toPx-TmRCtEA(v, e0);
        float f2 = this.c.toPx-TmRCtEA(v, e0);
        float f3 = this.d.toPx-TmRCtEA(v, e0);
        float f4 = r.getMinDimension-impl(v);
        float f5 = f + f3;
        if(f5 > f4) {
            float f6 = f4 / f5;
            f *= f6;
            f3 *= f6;
        }
        float f7 = f1 + f2;
        if(f7 > f4) {
            float f8 = f4 / f7;
            f1 *= f8;
            f2 *= f8;
        }
        if(f < 0.0f || f1 < 0.0f || f2 < 0.0f || f3 < 0.0f) {
            throw new IllegalArgumentException(("Corner size in Px can\'t be negative(topStart = " + f + ", topEnd = " + f1 + ", bottomEnd = " + f2 + ", bottomStart = " + f3 + ")!").toString());
        }
        return this.createOutline-LjSzlW0(v, f, f1, f2, f3, layoutDirection0);
    }

    public final b getBottomEnd() {
        return this.c;
    }

    public final b getBottomStart() {
        return this.d;
    }

    public final b getTopEnd() {
        return this.b;
    }

    public final b getTopStart() {
        return this.a;
    }
}

