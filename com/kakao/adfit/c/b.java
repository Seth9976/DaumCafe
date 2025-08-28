package com.kakao.adfit.c;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.kakao.adfit.n.g0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class b extends FrameLayout {
    private final g0 a;

    public b(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        this.a = new g0(this, 0.0f, 0, 0, 14, null);
    }

    public b(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
        if((v1 & 2) != 0) {
            attributeSet0 = null;
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        this(context0, attributeSet0, v);
    }

    public final float getAspectRatio() {
        return this.a.a();
    }

    @Override  // android.widget.FrameLayout
    public void onMeasure(int v, int v1) {
        this.a.a(v, v1);
        super.onMeasure(this.a.e(), this.a.b());
    }

    public final void setAspectRatio(float f) {
        this.a.a(f);
    }
}

