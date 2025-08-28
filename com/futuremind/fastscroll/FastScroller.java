package com.futuremind.fastscroll;

import Z2.a;
import Z2.d;
import Z2.e;
import a3.b;
import a3.c;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.K;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.kphotopicker.R.attr;
import com.kakao.kphotopicker.R.styleable;

public class FastScroller extends LinearLayout {
    public final d b;
    public RecyclerView c;
    public View d;
    public View e;
    public TextView f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public boolean m;
    public c n;
    public float o;
    public float p;
    public float q;
    public float r;
    public int s;
    public int t;
    public int u;
    public static final int v;

    public FastScroller(Context context0) {
        this(context0, null);
    }

    public FastScroller(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public FastScroller(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.b = new d(this);
        this.o = 0.0f;
        this.p = 0.0f;
        this.q = 0.0f;
        this.r = 0.0f;
        this.s = -1;
        this.setClipChildren(false);
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, styleable.fastscroll__fastScroller, attr.fastscroll__style, 0);
        try {
            this.i = typedArray0.getColor(styleable.fastscroll__fastScroller_fastscroll__bubbleColor, -1);
            this.h = typedArray0.getColor(styleable.fastscroll__fastScroller_fastscroll__handleColor, -1);
            this.j = typedArray0.getResourceId(styleable.fastscroll__fastScroller_fastscroll__bubbleTextAppearance, -1);
        }
        catch(Throwable throwable0) {
            typedArray0.recycle();
            throw throwable0;
        }
        typedArray0.recycle();
        this.l = this.getVisibility();
        this.setViewProvider(new b());
    }

    public static void a(FastScroller fastScroller0, float f) {
        fastScroller0.setRecyclerViewPosition(f);
    }

    public void addScrollerListener(Z2.c c0) {
        this.b.addScrollerListener(c0);
    }

    public final void b() {
        if(this.c.getAdapter() != null && this.c.getAdapter().getItemCount() != 0 && this.c.getChildAt(0) != null) {
            if(this.isVertical()) {
                int v = this.c.getChildAt(0).getHeight();
                if(this.c.getAdapter().getItemCount() * v > this.c.getHeight()) {
                    goto label_7;
                }
            }
            else {
                int v1 = this.c.getChildAt(0).getWidth();
                if(this.c.getAdapter().getItemCount() * v1 > this.c.getWidth()) {
                label_7:
                    if(this.l == 0) {
                        super.setVisibility(0);
                        return;
                    }
                }
            }
        }
        super.setVisibility(4);
    }

    public c getViewProvider() {
        return this.n;
    }

    public boolean isVertical() {
        return this.k == 1;
    }

    @Override  // android.widget.LinearLayout
    public final void onLayout(boolean z, int v, int v1, int v2, int v3) {
        super.onLayout(z, v, v1, v2, v3);
        this.e.setOnTouchListener(new Z2.b(this));
        this.g = this.n.getBubbleOffset();
        int v4 = this.i;
        if(v4 != -1) {
            TextView textView0 = this.f;
            Drawable drawable0 = y0.c.wrap(textView0.getBackground());
            if(drawable0 != null) {
                y0.c.setTint(drawable0.mutate(), v4);
                e.setBackground(textView0, drawable0);
            }
        }
        int v5 = this.h;
        if(v5 != -1) {
            View view0 = this.e;
            Drawable drawable1 = y0.c.wrap(view0.getBackground());
            if(drawable1 != null) {
                y0.c.setTint(drawable1.mutate(), v5);
                e.setBackground(view0, drawable1);
            }
        }
        int v6 = this.j;
        if(v6 != -1) {
            K.setTextAppearance(this.f, v6);
        }
        if(!this.isInEditMode()) {
            this.b.a(this.c);
        }
    }

    public void setBubbleColor(int v) {
        this.i = v;
        this.invalidate();
    }

    public void setBubbleTextAppearance(int v) {
        this.j = v;
        this.invalidate();
    }

    public void setHandleColor(int v) {
        this.h = v;
        this.invalidate();
    }

    public void setItemHeightAndColCount(int v, int v1) {
        this.t = v;
        this.u = v1;
    }

    @Override  // android.widget.LinearLayout
    public void setOrientation(int v) {
        this.k = v;
        super.setOrientation((v == 0 ? 1 : 0));
    }

    public void setRecyclerView(RecyclerView recyclerView0) {
        this.c = recyclerView0;
        recyclerView0.getAdapter();
        recyclerView0.addOnScrollListener(this.b);
        this.b();
        recyclerView0.setOnHierarchyChangeListener(new a(this));
    }

    private void setRecyclerViewPosition(float f) {
        if(this.c != null && this.c.getAdapter() != null) {
            int v = this.c.getAdapter().getItemCount();
            int v1 = (int)e.getValueInRange(0.0f, v - 1, ((int)(((float)v) * f)));
            if(this.t <= 0 || this.u <= 0 || !this.isVertical()) {
                this.s = v1;
                this.c.scrollToPosition(v1);
            }
            else if(this.s / this.u != v1 / this.u) {
                this.s = v1;
                int v2 = this.c.computeVerticalScrollRange();
                int v3 = this.c.computeVerticalScrollOffset();
                int v4 = ((int)e.getValueInRange(0.0f, v2, ((int)(f * ((float)(v2 - this.c.getHeight())))))) - v3;
                if(v4 != 0) {
                    if(this.c.getLayoutManager() instanceof LinearLayoutManager) {
                        int v5 = this.s / this.u;
                        int v6 = v5 == 0 ? 0 : v3 + v4 - v5 * this.t;
                        if(v6 > 0) {
                            v6 = Math.min(v6, ((int)(Math.random() * ((double)this.t))));
                        }
                        else if(v6 < 0) {
                            v6 = Math.max(v6, ((int)(Math.random() * ((double)(-this.t)))));
                        }
                        ((LinearLayoutManager)this.c.getLayoutManager()).scrollToPositionWithOffset(this.s, v6);
                        return;
                    }
                    this.c.scrollToPosition(this.s);
                }
            }
        }
    }

    public void setScrollerPosition(float f) {
        if(this.isVertical()) {
            this.d.setY(e.getValueInRange(0.0f, this.getHeight() - this.d.getHeight(), ((float)(this.getHeight() - this.e.getHeight())) * f + ((float)this.g)));
            this.e.setY(e.getValueInRange(0.0f, this.getHeight() - this.e.getHeight(), f * ((float)(this.getHeight() - this.e.getHeight()))));
            return;
        }
        this.d.setX(e.getValueInRange(0.0f, this.getWidth() - this.d.getWidth(), ((float)(this.getWidth() - this.e.getWidth())) * f + ((float)this.g)));
        this.e.setX(e.getValueInRange(0.0f, this.getWidth() - this.e.getWidth(), f * ((float)(this.getWidth() - this.e.getWidth()))));
    }

    public void setViewProvider(c c0) {
        this.removeAllViews();
        this.n = c0;
        c0.setFastScroller(this);
        this.d = c0.provideBubbleView(this);
        this.e = c0.provideHandleView(this);
        this.f = c0.provideBubbleTextView();
        this.addView(this.d);
        this.addView(this.e);
    }

    @Override  // android.view.View
    public void setVisibility(int v) {
        this.l = v;
        this.b();
    }
}

