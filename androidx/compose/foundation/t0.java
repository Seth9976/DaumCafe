package androidx.compose.foundation;

import O.r;
import W7.d;
import android.view.View;
import android.widget.Magnifier.Builder;
import android.widget.Magnifier;
import g0.e;

public final class t0 implements p0 {
    public static final int $stable;
    public static final t0 INSTANCE;

    static {
        t0.INSTANCE = new t0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // androidx.compose.foundation.p0
    public n0 create-nHHXs2Y(View view0, boolean z, long v, float f, float f1, boolean z1, e e0, float f2) {
        return this.create-nHHXs2Y(view0, z, v, f, f1, z1, e0, f2);
    }

    public s0 create-nHHXs2Y(View view0, boolean z, long v, float f, float f1, boolean z1, e e0, float f2) {
        if(z) {
            return new s0(new Magnifier(view0));
        }
        long v1 = e0.toSize-XkaWNTQ(v);
        float f3 = e0.toPx-0680j_4(f);
        float f4 = e0.toPx-0680j_4(f1);
        Magnifier.Builder magnifier$Builder0 = new Magnifier.Builder(view0);
        if(v1 != 0x7FC000007FC00000L) {
            magnifier$Builder0.setSize(d.roundToInt(r.getWidth-impl(v1)), d.roundToInt(r.getHeight-impl(v1)));
        }
        if(!Float.isNaN(f3)) {
            magnifier$Builder0.setCornerRadius(f3);
        }
        if(!Float.isNaN(f4)) {
            magnifier$Builder0.setElevation(f4);
        }
        if(!Float.isNaN(f2)) {
            magnifier$Builder0.setInitialZoom(f2);
        }
        magnifier$Builder0.setClippingEnabled(z1);
        return new s0(magnifier$Builder0.build());
    }

    @Override  // androidx.compose.foundation.p0
    public boolean getCanUpdateZoom() {
        return true;
    }
}

