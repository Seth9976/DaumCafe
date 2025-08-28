package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import n0.a;
import n0.f;
import n0.g;
import n0.m;

public class Barrier extends b {
    public static final int BOTTOM = 3;
    public static final int END = 6;
    public static final int LEFT = 0;
    public static final int RIGHT = 1;
    public static final int START = 5;
    public static final int TOP = 2;
    public int j;
    public int k;
    public a l;

    public Barrier(Context context0) {
        super(context0);
        super.setVisibility(8);
    }

    public Barrier(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        super.setVisibility(8);
    }

    public Barrier(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        super.setVisibility(8);
    }

    @Deprecated
    public boolean allowsGoneWidget() {
        return this.l.getAllowsGoneWidget();
    }

    public boolean getAllowsGoneWidget() {
        return this.l.getAllowsGoneWidget();
    }

    public int getMargin() {
        return this.l.getMargin();
    }

    public int getType() {
        return this.j;
    }

    @Override  // androidx.constraintlayout.widget.b
    public final void i(AttributeSet attributeSet0) {
        super.i(attributeSet0);
        this.l = new a();
        if(attributeSet0 != null) {
            TypedArray typedArray0 = this.getContext().obtainStyledAttributes(attributeSet0, x.ConstraintLayout_Layout);
            int v = typedArray0.getIndexCount();
            for(int v1 = 0; v1 < v; ++v1) {
                int v2 = typedArray0.getIndex(v1);
                if(v2 == x.ConstraintLayout_Layout_barrierDirection) {
                    this.setType(typedArray0.getInt(v2, 0));
                }
                else if(v2 == x.ConstraintLayout_Layout_barrierAllowsGoneWidgets) {
                    this.l.setAllowsGoneWidget(typedArray0.getBoolean(v2, true));
                }
                else if(v2 == x.ConstraintLayout_Layout_barrierMargin) {
                    int v3 = typedArray0.getDimensionPixelSize(v2, 0);
                    this.l.setMargin(v3);
                }
            }
            typedArray0.recycle();
        }
        this.e = this.l;
        this.validateParams();
    }

    public final void j(f f0, int v, boolean z) {
        this.k = v;
        if(z) {
            int v1 = this.j;
            if(v1 == 5) {
                this.k = 1;
            }
            else if(v1 == 6) {
                this.k = 0;
            }
        }
        else {
            int v2 = this.j;
            if(v2 == 5) {
                this.k = 0;
            }
            else if(v2 == 6) {
                this.k = 1;
            }
        }
        if(f0 instanceof a) {
            ((a)f0).setBarrierType(this.k);
        }
    }

    @Override  // androidx.constraintlayout.widget.b
    public void loadParameters(l l0, m m0, e e0, SparseArray sparseArray0) {
        super.loadParameters(l0, m0, e0, sparseArray0);
        if(m0 instanceof a) {
            this.j(((a)m0), l0.layout.mBarrierDirection, ((g)m0.getParent()).isRtl());
            ((a)m0).setAllowsGoneWidget(l0.layout.mBarrierAllowsGoneWidgets);
            ((a)m0).setMargin(l0.layout.mBarrierMargin);
        }
    }

    @Override  // androidx.constraintlayout.widget.b
    public void resolveRtl(f f0, boolean z) {
        this.j(f0, this.j, z);
    }

    public void setAllowsGoneWidget(boolean z) {
        this.l.setAllowsGoneWidget(z);
    }

    public void setDpMargin(int v) {
        DisplayMetrics displayMetrics0 = this.getResources().getDisplayMetrics();
        this.l.setMargin(((int)(((float)v) * displayMetrics0.density + 0.5f)));
    }

    public void setMargin(int v) {
        this.l.setMargin(v);
    }

    public void setType(int v) {
        this.j = v;
    }
}

