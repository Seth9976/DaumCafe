package androidx.compose.ui.graphics;

import B.e;
import O.i;
import O.j;
import O.r;
import android.graphics.Shader;
import java.util.List;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class j1 extends r1 {
    public final List d;
    public final List e;
    public final long f;
    public final float g;
    public final int h;

    public j1(List list0, List list1, long v, float f, int v1, int v2, s s0) {
        this(list0, ((v2 & 2) == 0 ? list1 : null), v, f, ((v2 & 16) == 0 ? v1 : G1.Companion.getClamp-3opZhB0()), null);
    }

    public j1(List list0, List list1, long v, float f, int v1, s s0) {
        super();
        this.d = list0;
        this.e = list1;
        this.f = v;
        this.g = f;
        this.h = v1;
    }

    @Override  // androidx.compose.ui.graphics.r1
    public Shader createShader-uvyYCjk(long v) {
        float f1;
        float f;
        long v1 = this.f;
        if(j.isUnspecified-k-4lQ0M(v1)) {
            long v2 = O.s.getCenter-uvyYCjk(v);
            f = i.getX-impl(v2);
            f1 = i.getY-impl(v2);
        }
        else {
            f = i.getX-impl(v1) == Infinityf ? r.getWidth-impl(v) : i.getX-impl(v1);
            f1 = i.getY-impl(v1) == Infinityf ? r.getHeight-impl(v) : i.getY-impl(v1);
        }
        long v3 = j.Offset(f, f1);
        return this.g == Infinityf ? s1.RadialGradientShader-8uybcMk(v3, r.getMinDimension-impl(v) / 2.0f, this.d, this.e, this.h) : s1.RadialGradientShader-8uybcMk(v3, this.g, this.d, this.e, this.h);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof j1)) {
            return false;
        }
        if(!A.areEqual(this.d, ((j1)object0).d)) {
            return false;
        }
        if(!A.areEqual(this.e, ((j1)object0).e)) {
            return false;
        }
        return i.equals-impl0(this.f, ((j1)object0).f) ? this.g == ((j1)object0).g && G1.equals-impl0(this.h, ((j1)object0).h) : false;
    }

    // 去混淆评级： 低(20)
    @Override  // androidx.compose.ui.graphics.P
    public long getIntrinsicSize-NH-jbRc() {
        return Float.isInfinite(this.g) || Float.isNaN(this.g) ? r.Companion.getUnspecified-NH-jbRc() : O.s.Size(this.g * 2.0f, this.g * 2.0f);
    }

    @Override
    public int hashCode() {
        int v = this.d.hashCode();
        return this.e == null ? G1.hashCode-impl(this.h) + e.a(this.g, (i.hashCode-impl(this.f) + v * 961) * 0x1F, 0x1F) : G1.hashCode-impl(this.h) + e.a(this.g, (i.hashCode-impl(this.f) + (v * 0x1F + this.e.hashCode()) * 0x1F) * 0x1F, 0x1F);
    }

    @Override
    public String toString() {
        String s = "";
        String s1 = j.isSpecified-k-4lQ0M(this.f) ? "center=" + i.toString-impl(this.f) + ", " : "";
        float f = this.g;
        if(!Float.isInfinite(f) && !Float.isNaN(f)) {
            s = "radius=" + f + ", ";
        }
        return "RadialGradient(colors=" + this.d + ", stops=" + this.e + ", " + s1 + s + "tileMode=" + G1.toString-impl(this.h) + ')';
    }
}

