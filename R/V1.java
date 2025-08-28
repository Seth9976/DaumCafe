package r;

import android.content.Context;
import android.content.res.Configuration;
import android.view.View.MeasureSpec;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewPropertyAnimator;
import android.view.animation.DecelerateInterpolator;
import android.widget.AbsListView.LayoutParams;
import android.widget.AdapterView.OnItemSelectedListener;
import android.widget.AdapterView;
import android.widget.HorizontalScrollView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.appcompat.widget.d;
import p.a;

public final class v1 extends HorizontalScrollView implements AdapterView.OnItemSelectedListener {
    public q1 b;
    public s1 c;
    public final LinearLayoutCompat d;
    public d e;
    public boolean f;
    public int g;
    public int h;
    public int i;
    public int j;
    public ViewPropertyAnimator k;
    public final u1 l;
    public static final DecelerateInterpolator m;

    static {
        v1.m = new DecelerateInterpolator();
    }

    public v1(Context context0) {
        super(context0);
        this.l = new u1(this);
        this.setHorizontalScrollBarEnabled(false);
        a a0 = a.get(context0);
        this.setContentHeight(a0.getTabContainerHeight());
        this.h = a0.getStackedTabMaxWidth();
        LinearLayoutCompat linearLayoutCompat0 = new LinearLayoutCompat(this.getContext(), null, k.a.actionBarTabBarStyle);
        linearLayoutCompat0.setMeasureWithLargestChildEnabled(true);
        linearLayoutCompat0.setGravity(17);
        linearLayoutCompat0.setLayoutParams(new O0(-2, -1));
        this.d = linearLayoutCompat0;
        this.addView(linearLayoutCompat0, new ViewGroup.LayoutParams(-2, -1));
    }

    public final t1 a(l.d d0, boolean z) {
        t1 t10 = new t1(this, this.getContext(), d0, z);
        if(z) {
            t10.setBackgroundDrawable(null);
            t10.setLayoutParams(new AbsListView.LayoutParams(-1, this.i));
            return t10;
        }
        t10.setFocusable(true);
        if(this.c == null) {
            this.c = new s1(this);
        }
        t10.setOnClickListener(this.c);
        return t10;
    }

    public void addTab(l.d d0, int v, boolean z) {
        t1 t10 = this.a(d0, false);
        O0 o00 = new O0(0, -1, 1.0f);
        this.d.addView(t10, v, o00);
        d d1 = this.e;
        if(d1 != null) {
            ((r1)d1.getAdapter()).notifyDataSetChanged();
        }
        if(z) {
            t10.setSelected(true);
        }
        if(this.f) {
            this.requestLayout();
        }
    }

    public void addTab(l.d d0, boolean z) {
        t1 t10 = this.a(d0, false);
        O0 o00 = new O0(0, -1, 1.0f);
        this.d.addView(t10, o00);
        d d1 = this.e;
        if(d1 != null) {
            ((r1)d1.getAdapter()).notifyDataSetChanged();
        }
        if(z) {
            t10.setSelected(true);
        }
        if(this.f) {
            this.requestLayout();
        }
    }

    public void animateToTab(int v) {
        View view0 = this.d.getChildAt(v);
        q1 q10 = this.b;
        if(q10 != null) {
            this.removeCallbacks(q10);
        }
        q1 q11 = new q1(this, view0);
        this.b = q11;
        this.post(q11);
    }

    public void animateToVisibility(int v) {
        ViewPropertyAnimator viewPropertyAnimator0 = this.k;
        if(viewPropertyAnimator0 != null) {
            viewPropertyAnimator0.cancel();
        }
        DecelerateInterpolator decelerateInterpolator0 = v1.m;
        u1 u10 = this.l;
        if(v == 0) {
            if(this.getVisibility() != 0) {
                this.setAlpha(0.0f);
            }
            ViewPropertyAnimator viewPropertyAnimator1 = this.animate().alpha(1.0f);
            viewPropertyAnimator1.setDuration(200L);
            viewPropertyAnimator1.setInterpolator(decelerateInterpolator0);
            viewPropertyAnimator1.setListener(u10.withFinalVisibility(viewPropertyAnimator1, 0));
            viewPropertyAnimator1.start();
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator2 = this.animate().alpha(0.0f);
        viewPropertyAnimator2.setDuration(200L);
        viewPropertyAnimator2.setInterpolator(decelerateInterpolator0);
        viewPropertyAnimator2.setListener(u10.withFinalVisibility(viewPropertyAnimator2, v));
        viewPropertyAnimator2.start();
    }

    public final void b() {
        if(this.e == null || this.e.getParent() != this) {
            return;
        }
        this.removeView(this.e);
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = new ViewGroup.LayoutParams(-2, -1);
        this.addView(this.d, viewGroup$LayoutParams0);
        this.setTabSelected(this.e.getSelectedItemPosition());
    }

    @Override  // android.view.ViewGroup
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        q1 q10 = this.b;
        if(q10 != null) {
            this.post(q10);
        }
    }

    @Override  // android.view.View
    public final void onConfigurationChanged(Configuration configuration0) {
        super.onConfigurationChanged(configuration0);
        a a0 = a.get(this.getContext());
        this.setContentHeight(a0.getTabContainerHeight());
        this.h = a0.getStackedTabMaxWidth();
    }

    @Override  // android.view.ViewGroup
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        q1 q10 = this.b;
        if(q10 != null) {
            this.removeCallbacks(q10);
        }
    }

    @Override  // android.widget.AdapterView$OnItemSelectedListener
    public void onItemSelected(AdapterView adapterView0, View view0, int v, long v1) {
        ((t1)view0).getTab().select();
    }

    @Override  // android.widget.HorizontalScrollView
    public void onMeasure(int v, int v1) {
        int v2 = View.MeasureSpec.getMode(v);
        this.setFillViewport(v2 == 0x40000000);
        LinearLayoutCompat linearLayoutCompat0 = this.d;
        int v3 = linearLayoutCompat0.getChildCount();
        if(v3 <= 1 || v2 != 0x80000000 && v2 != 0x40000000) {
            this.g = -1;
        }
        else {
            this.g = v3 > 2 ? ((int)(((float)View.MeasureSpec.getSize(v)) * 0.4f)) : View.MeasureSpec.getSize(v) / 2;
            this.g = Math.min(this.g, this.h);
        }
        int v4 = View.MeasureSpec.makeMeasureSpec(this.i, 0x40000000);
        if(v2 == 0x40000000 || !this.f) {
            this.b();
        }
        else {
            linearLayoutCompat0.measure(0, v4);
            if(linearLayoutCompat0.getMeasuredWidth() <= View.MeasureSpec.getSize(v)) {
                this.b();
            }
            else if(this.e == null || this.e.getParent() != this) {
                if(this.e == null) {
                    d d0 = new d(this.getContext(), null, k.a.actionDropDownStyle);
                    d0.setLayoutParams(new O0(-2, -1));
                    d0.setOnItemSelectedListener(this);
                    this.e = d0;
                }
                this.removeView(linearLayoutCompat0);
                this.addView(this.e, new ViewGroup.LayoutParams(-2, -1));
                if(this.e.getAdapter() == null) {
                    this.e.setAdapter(new r1(this));
                }
                q1 q10 = this.b;
                if(q10 != null) {
                    this.removeCallbacks(q10);
                    this.b = null;
                }
                this.e.setSelection(this.j);
            }
        }
        int v5 = this.getMeasuredWidth();
        super.onMeasure(v, v4);
        if(v2 == 0x40000000 && v5 != this.getMeasuredWidth()) {
            this.setTabSelected(this.j);
        }
    }

    @Override  // android.widget.AdapterView$OnItemSelectedListener
    public void onNothingSelected(AdapterView adapterView0) {
    }

    public void removeAllTabs() {
        this.d.removeAllViews();
        d d0 = this.e;
        if(d0 != null) {
            ((r1)d0.getAdapter()).notifyDataSetChanged();
        }
        if(this.f) {
            this.requestLayout();
        }
    }

    public void removeTabAt(int v) {
        this.d.removeViewAt(v);
        d d0 = this.e;
        if(d0 != null) {
            ((r1)d0.getAdapter()).notifyDataSetChanged();
        }
        if(this.f) {
            this.requestLayout();
        }
    }

    public void setAllowCollapse(boolean z) {
        this.f = z;
    }

    public void setContentHeight(int v) {
        this.i = v;
        this.requestLayout();
    }

    public void setTabSelected(int v) {
        this.j = v;
        LinearLayoutCompat linearLayoutCompat0 = this.d;
        int v1 = linearLayoutCompat0.getChildCount();
        for(int v2 = 0; v2 < v1; ++v2) {
            boolean z = v2 == v;
            linearLayoutCompat0.getChildAt(v2).setSelected(z);
            if(z) {
                this.animateToTab(v);
            }
        }
        d d0 = this.e;
        if(d0 != null && v >= 0) {
            d0.setSelection(v);
        }
    }

    public void updateTab(int v) {
        ((t1)this.d.getChildAt(v)).update();
        d d0 = this.e;
        if(d0 != null) {
            ((r1)d0.getAdapter()).notifyDataSetChanged();
        }
        if(this.f) {
            this.requestLayout();
        }
    }
}

