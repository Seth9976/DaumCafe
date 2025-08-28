package androidx.recyclerview.widget;

import android.view.View;

public final class c1 implements V1 {
    public final f1 a;

    public c1(f1 f10) {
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
        return this.a.getDecoratedBottom(view0) + g10.bottomMargin;
    }

    @Override  // androidx.recyclerview.widget.V1
    public int getChildStart(View view0) {
        g1 g10 = (g1)view0.getLayoutParams();
        return this.a.getDecoratedTop(view0) - g10.topMargin;
    }

    @Override  // androidx.recyclerview.widget.V1
    public int getParentEnd() {
        int v = this.a.getPaddingBottom();
        return this.a.getHeight() - v;
    }

    @Override  // androidx.recyclerview.widget.V1
    public int getParentStart() {
        return this.a.getPaddingTop();
    }
}

