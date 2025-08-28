package androidx.constraintlayout.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup;

public final class t extends ViewGroup {
    public static final String TAG = "Constraints";
    public r b;

    public t(Context context0) {
        super(context0);
        this.setVisibility(8);
    }

    public t(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        Log.v("Constraints", " ################# init");
        this.setVisibility(8);
    }

    public t(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        Log.v("Constraints", " ################# init");
        this.setVisibility(8);
    }

    @Override  // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new s(-2, -2);
    }

    @Override  // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet0) {
        return this.generateLayoutParams(attributeSet0);
    }

    @Override  // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        return new e(viewGroup$LayoutParams0);
    }

    public s generateLayoutParams(AttributeSet attributeSet0) {
        return new s(this.getContext(), attributeSet0);
    }

    public r getConstraintSet() {
        if(this.b == null) {
            this.b = new r();
        }
        this.b.clone(this);
        return this.b;
    }

    @Override  // android.view.ViewGroup
    public final void onLayout(boolean z, int v, int v1, int v2, int v3) {
    }
}

