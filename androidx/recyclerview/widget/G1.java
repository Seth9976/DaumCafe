package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;

public class g1 extends ViewGroup.MarginLayoutParams {
    public z1 a;
    public final Rect b;
    public boolean c;
    public boolean d;

    public g1(int v, int v1) {
        super(v, v1);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public g1(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public g1(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        super(viewGroup$LayoutParams0);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public g1(ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0) {
        super(viewGroup$MarginLayoutParams0);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public g1(g1 g10) {
        super(g10);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public int getAbsoluteAdapterPosition() {
        return this.a.getAbsoluteAdapterPosition();
    }

    public int getBindingAdapterPosition() {
        return this.a.getBindingAdapterPosition();
    }

    @Deprecated
    public int getViewAdapterPosition() {
        return this.a.getBindingAdapterPosition();
    }

    public int getViewLayoutPosition() {
        return this.a.getLayoutPosition();
    }

    @Deprecated
    public int getViewPosition() {
        return this.a.getPosition();
    }

    public boolean isItemChanged() {
        return this.a.isUpdated();
    }

    public boolean isItemRemoved() {
        return this.a.isRemoved();
    }

    public boolean isViewInvalid() {
        return this.a.isInvalid();
    }

    public boolean viewNeedsUpdate() {
        return this.a.needsUpdate();
    }
}

