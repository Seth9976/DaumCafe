package r;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import l.a;

public final class b2 extends a {
    public int a;

    public b2(int v) {
        this(-2, -1, v);
    }

    public b2(int v, int v1) {
        super(v, v1);
        this.a = 0;
        this.gravity = 0x800013;
    }

    public b2(int v, int v1, int v2) {
        super(v, v1);
        this.a = 0;
        this.gravity = v2;
    }

    public b2(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.a = 0;
    }

    public b2(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        super(viewGroup$LayoutParams0);
        this.a = 0;
    }

    public b2(ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0) {
        super(viewGroup$MarginLayoutParams0);
        this.a = 0;
        this.leftMargin = viewGroup$MarginLayoutParams0.leftMargin;
        this.topMargin = viewGroup$MarginLayoutParams0.topMargin;
        this.rightMargin = viewGroup$MarginLayoutParams0.rightMargin;
        this.bottomMargin = viewGroup$MarginLayoutParams0.bottomMargin;
    }

    public b2(a a0) {
        super(a0);
        this.a = 0;
    }

    public b2(b2 b20) {
        super(b20);
        this.a = 0;
        this.a = b20.a;
    }
}

