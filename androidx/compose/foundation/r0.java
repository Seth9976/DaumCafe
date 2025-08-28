package androidx.compose.foundation;

import android.view.View;
import android.widget.Magnifier;
import g0.e;

public final class r0 implements p0 {
    public static final int $stable;
    public static final r0 INSTANCE;

    static {
        r0.INSTANCE = new r0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // androidx.compose.foundation.p0
    public n0 create-nHHXs2Y(View view0, boolean z, long v, float f, float f1, boolean z1, e e0, float f2) {
        return this.create-nHHXs2Y(view0, z, v, f, f1, z1, e0, f2);
    }

    public q0 create-nHHXs2Y(View view0, boolean z, long v, float f, float f1, boolean z1, e e0, float f2) {
        return new q0(new Magnifier(view0));
    }

    @Override  // androidx.compose.foundation.p0
    public boolean getCanUpdateZoom() {
        return false;
    }
}

