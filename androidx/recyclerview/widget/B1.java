package androidx.recyclerview.widget;

import android.view.View;

public final class b1 implements V1 {
    public final f1 a;

    public b1(f1 f10) {
        super();
        this.a = f10;
    }

    @Override  // androidx.recyclerview.widget.V1
    public View getChildAt(int v) {
        return this.a.getChildAt(v);
    }

    @Override  // androidx.recyclerview.widget.V1
    public int getChildEnd(View view0) {
        g1 g10 = (g1)view0.getLayoutParams();
        return this.a.getDecoratedRight(view0) + g10.rightMargin;
    }

    @Override  // androidx.recyclerview.widget.V1
    public int getChildStart(View view0) {
        g1 g10 = (g1)view0.getLayoutParams();
        return this.a.getDecoratedLeft(view0) - g10.leftMargin;
    }

    @Override  // androidx.recyclerview.widget.V1
    public int getParentEnd() {
        int v = this.a.getPaddingRight();
        return this.a.getWidth() - v;
    }

    @Override  // androidx.recyclerview.widget.V1
    public int getParentStart() {
        return this.a.getPaddingLeft();
    }
}

