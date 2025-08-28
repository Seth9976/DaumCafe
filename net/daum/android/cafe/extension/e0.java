package net.daum.android.cafe.extension;

import android.view.View;
import androidx.core.view.K1;
import androidx.core.view.b0;
import kotlin.jvm.internal.A;
import r3.O;
import r3.h;
import x0.f;

public final class e0 implements b0, h {
    public final boolean b;

    public e0(boolean z) {
        this.b = z;
        super();
    }

    @Override  // r3.h
    public void invokeListener(O o0) {
        o0.onShuffleModeEnabledChanged(this.b);
    }

    @Override  // androidx.core.view.b0
    public K1 onApplyWindowInsets(View view0, K1 k10) {
        A.checkNotNullParameter(view0, "view");
        A.checkNotNullParameter(k10, "windowInsets");
        f f0 = k10.getInsets(15);
        A.checkNotNullExpressionValue(f0, "getInsets(...)");
        view0.setPadding(view0.getPaddingLeft(), (this.b ? 0 : f0.top), view0.getPaddingRight(), f0.bottom);
        return k10;
    }
}

