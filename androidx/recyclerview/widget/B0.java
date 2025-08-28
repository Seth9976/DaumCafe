package androidx.recyclerview.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;

public final class b0 extends g1 {
    public static final int INVALID_SPAN_ID = -1;
    public int e;
    public int f;

    public b0(int v, int v1) {
        super(v, v1);
        this.e = -1;
        this.f = 0;
    }

    public b0(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.e = -1;
        this.f = 0;
    }

    public b0(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        super(viewGroup$LayoutParams0);
        this.e = -1;
        this.f = 0;
    }

    public b0(ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0) {
        super(viewGroup$MarginLayoutParams0);
        this.e = -1;
        this.f = 0;
    }

    public b0(g1 g10) {
        super(g10);
        this.e = -1;
        this.f = 0;
    }

    public int getSpanIndex() {
        return this.e;
    }

    public int getSpanSize() {
        return this.f;
    }
}

