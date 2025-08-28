package androidx.compose.foundation;

import O.i;
import android.widget.Magnifier;
import g0.B;

public class q0 implements n0 {
    public static final int $stable = 8;
    public final Magnifier a;

    public q0(Magnifier magnifier0) {
        super();
        this.a = magnifier0;
    }

    @Override  // androidx.compose.foundation.n0
    public void dismiss() {
        this.a.dismiss();
    }

    public final Magnifier getMagnifier() {
        return this.a;
    }

    @Override  // androidx.compose.foundation.n0
    public long getSize-YbymL2g() {
        return B.IntSize(this.a.getWidth(), this.a.getHeight());
    }

    @Override  // androidx.compose.foundation.n0
    public void update-Wko1d7g(long v, long v1, float f) {
        this.a.show(i.getX-impl(v), i.getY-impl(v));
    }

    @Override  // androidx.compose.foundation.n0
    public void updateContent() {
        this.a.update();
    }
}

