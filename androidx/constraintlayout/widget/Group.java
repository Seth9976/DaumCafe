package androidx.constraintlayout.widget;

import android.content.Context;
import android.util.AttributeSet;

public class Group extends b {
    public Group(Context context0) {
        super(context0);
    }

    public Group(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
    }

    public Group(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
    }

    @Override  // androidx.constraintlayout.widget.b
    public final void f(ConstraintLayout constraintLayout0) {
        this.e(constraintLayout0);
    }

    @Override  // androidx.constraintlayout.widget.b
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.d();
    }

    @Override  // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        this.d();
    }

    @Override  // android.view.View
    public void setVisibility(int v) {
        super.setVisibility(v);
        this.d();
    }

    @Override  // androidx.constraintlayout.widget.b
    public void updatePostLayout(ConstraintLayout constraintLayout0) {
        e e0 = (e)this.getLayoutParams();
        e0.mWidget.setWidth(0);
        e0.mWidget.setHeight(0);
    }
}

