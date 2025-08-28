package com.google.android.material.tabs;

import G0.q;
import G0.u;
import L1.a;
import L1.f;
import O4.b;
import O4.l;
import a6.d;
import android.animation.Animator.AnimatorListener;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff.Mode;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View.MeasureSpec;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout.LayoutParams;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout.LayoutParams;
import android.widget.TextView;
import androidx.core.util.j;
import androidx.core.view.G0;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.internal.K;
import com.google.android.material.internal.V;
import java.util.ArrayList;
import java.util.Iterator;
import k5.o;
import u5.c;
import u5.e;
import u5.g;
import u5.i;
import u5.k;
import u5.m;
import u5.n;

@f
public class TabLayout extends HorizontalScrollView {
    public int A;
    public final int B;
    public int C;
    public int D;
    public boolean E;
    public boolean F;
    public int G;
    public static final int GRAVITY_CENTER = 1;
    public static final int GRAVITY_FILL = 0;
    public static final int GRAVITY_START = 2;
    public int H;
    public boolean I;
    public static final int INDICATOR_ANIMATION_MODE_ELASTIC = 1;
    public static final int INDICATOR_ANIMATION_MODE_FADE = 2;
    public static final int INDICATOR_ANIMATION_MODE_LINEAR = 0;
    public static final int INDICATOR_GRAVITY_BOTTOM = 0;
    public static final int INDICATOR_GRAVITY_CENTER = 1;
    public static final int INDICATOR_GRAVITY_STRETCH = 3;
    public static final int INDICATOR_GRAVITY_TOP = 2;
    public d J;
    public final TimeInterpolator K;
    public e L;
    public final ArrayList M;
    public static final int MODE_AUTO = 2;
    public static final int MODE_FIXED = 1;
    public static final int MODE_SCROLLABLE = 0;
    public n N;
    public ValueAnimator O;
    public ViewPager P;
    public a Q;
    public g R;
    public k S;
    public u5.d T;
    public static final int TAB_LABEL_VISIBILITY_LABELED = 1;
    public static final int TAB_LABEL_VISIBILITY_UNLABELED;
    public boolean U;
    public int V;
    public final j W;
    public static final int a0;
    public int b;
    public static final androidx.core.util.k b0;
    public final ArrayList c;
    public u5.j d;
    public final i e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public final int l;
    public ColorStateList m;
    public ColorStateList n;
    public ColorStateList o;
    public Drawable p;
    public int q;
    public final PorterDuff.Mode r;
    public final float s;
    public final float t;
    public final int u;
    public int v;
    public final int w;
    public final int x;
    public final int y;
    public final int z;

    static {
        TabLayout.a0 = O4.k.Widget_Design_TabLayout;
        TabLayout.b0 = new androidx.core.util.k(16);
    }

    public TabLayout(Context context0) {
        this(context0, null);
    }

    public TabLayout(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, b.tabStyle);
    }

    public TabLayout(Context context0, AttributeSet attributeSet0, int v) {
        super(x5.a.wrap(context0, attributeSet0, v, TabLayout.a0), attributeSet0, v);
        float f;
        this.b = -1;
        this.c = new ArrayList();
        this.l = -1;
        this.q = 0;
        this.v = 0x7FFFFFFF;
        this.G = -1;
        this.M = new ArrayList();
        this.W = new j(12);
        Context context1 = this.getContext();
        this.setHorizontalScrollBarEnabled(false);
        i i0 = new i(this, context1);
        this.e = i0;
        super.addView(i0, 0, new FrameLayout.LayoutParams(-2, -1));
        TypedArray typedArray0 = K.obtainStyledAttributes(context1, attributeSet0, l.TabLayout, v, TabLayout.a0, new int[]{l.TabLayout_tabTextAppearance});
        ColorStateList colorStateList0 = f5.a.getColorStateListOrNull(this.getBackground());
        if(colorStateList0 != null) {
            q5.j j0 = new q5.j();
            j0.setFillColor(colorStateList0);
            j0.initializeElevationOverlay(context1);
            j0.setElevation(G0.getElevation(this));
            G0.setBackground(this, j0);
        }
        this.setSelectedTabIndicator(m5.d.getDrawable(context1, typedArray0, l.TabLayout_tabIndicator));
        this.setSelectedTabIndicatorColor(typedArray0.getColor(l.TabLayout_tabIndicatorColor, 0));
        i0.b(typedArray0.getDimensionPixelSize(l.TabLayout_tabIndicatorHeight, -1));
        this.setSelectedTabIndicatorGravity(typedArray0.getInt(l.TabLayout_tabIndicatorGravity, 0));
        this.setTabIndicatorAnimationMode(typedArray0.getInt(l.TabLayout_tabIndicatorAnimationMode, 0));
        this.setTabIndicatorFullWidth(typedArray0.getBoolean(l.TabLayout_tabIndicatorFullWidth, true));
        int v1 = typedArray0.getDimensionPixelSize(l.TabLayout_tabPadding, 0);
        this.i = v1;
        this.h = v1;
        this.g = v1;
        this.f = v1;
        this.f = typedArray0.getDimensionPixelSize(l.TabLayout_tabPaddingStart, v1);
        this.g = typedArray0.getDimensionPixelSize(l.TabLayout_tabPaddingTop, v1);
        this.h = typedArray0.getDimensionPixelSize(l.TabLayout_tabPaddingEnd, v1);
        this.i = typedArray0.getDimensionPixelSize(l.TabLayout_tabPaddingBottom, v1);
        this.j = K.isMaterial3Theme(context1) ? b.textAppearanceTitleSmall : b.textAppearanceButton;
        int v2 = typedArray0.getResourceId(l.TabLayout_tabTextAppearance, O4.k.TextAppearance_Design_Tab);
        this.k = v2;
        TypedArray typedArray1 = context1.obtainStyledAttributes(v2, k.j.TextAppearance);
        try {
            f = (float)typedArray1.getDimensionPixelSize(k.j.TextAppearance_android_textSize, 0);
            this.s = f;
            this.m = m5.d.getColorStateList(context1, typedArray1, k.j.TextAppearance_android_textColor);
        }
        catch(Throwable throwable0) {
            typedArray1.recycle();
            throw throwable0;
        }
        typedArray1.recycle();
        if(typedArray0.hasValue(l.TabLayout_tabSelectedTextAppearance)) {
            this.l = typedArray0.getResourceId(l.TabLayout_tabSelectedTextAppearance, v2);
        }
        int v3 = this.l;
        if(v3 != -1) {
            TypedArray typedArray2 = context1.obtainStyledAttributes(v3, k.j.TextAppearance);
            try {
                typedArray2.getDimensionPixelSize(k.j.TextAppearance_android_textSize, ((int)f));
                ColorStateList colorStateList1 = m5.d.getColorStateList(context1, typedArray2, k.j.TextAppearance_android_textColor);
                if(colorStateList1 != null) {
                    int v4 = this.m.getDefaultColor();
                    int v5 = colorStateList1.getDefaultColor();
                    this.m = TabLayout.e(v4, colorStateList1.getColorForState(new int[]{0x10100A1}, v5));
                }
            }
            catch(Throwable throwable1) {
                typedArray2.recycle();
                throw throwable1;
            }
            typedArray2.recycle();
        }
        if(typedArray0.hasValue(l.TabLayout_tabTextColor)) {
            this.m = m5.d.getColorStateList(context1, typedArray0, l.TabLayout_tabTextColor);
        }
        if(typedArray0.hasValue(l.TabLayout_tabSelectedTextColor)) {
            int v6 = typedArray0.getColor(l.TabLayout_tabSelectedTextColor, 0);
            this.m = TabLayout.e(this.m.getDefaultColor(), v6);
        }
        this.n = m5.d.getColorStateList(context1, typedArray0, l.TabLayout_tabIconTint);
        this.r = V.parseTintMode(typedArray0.getInt(l.TabLayout_tabIconTintMode, -1), null);
        this.o = m5.d.getColorStateList(context1, typedArray0, l.TabLayout_tabRippleColor);
        this.B = typedArray0.getInt(l.TabLayout_tabIndicatorAnimationDuration, 300);
        this.K = o.resolveThemeInterpolator(context1, b.motionEasingEmphasizedInterpolator, P4.a.FAST_OUT_SLOW_IN_INTERPOLATOR);
        this.w = typedArray0.getDimensionPixelSize(l.TabLayout_tabMinWidth, -1);
        this.x = typedArray0.getDimensionPixelSize(l.TabLayout_tabMaxWidth, -1);
        this.u = typedArray0.getResourceId(l.TabLayout_tabBackground, 0);
        this.z = typedArray0.getDimensionPixelSize(l.TabLayout_tabContentStart, 0);
        this.D = typedArray0.getInt(l.TabLayout_tabMode, 1);
        this.A = typedArray0.getInt(l.TabLayout_tabGravity, 0);
        this.E = typedArray0.getBoolean(l.TabLayout_tabInlineLabel, false);
        this.I = typedArray0.getBoolean(l.TabLayout_tabUnboundedRipple, false);
        typedArray0.recycle();
        Resources resources0 = this.getResources();
        this.t = (float)resources0.getDimensionPixelSize(O4.d.design_tab_text_size_2line);
        this.y = resources0.getDimensionPixelSize(O4.d.design_tab_scrollable_min_width);
        this.c();
    }

    public final void a(View view0) {
        if(!(view0 instanceof u5.b)) {
            throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
        }
        u5.j j0 = this.newTab();
        CharSequence charSequence0 = ((u5.b)view0).text;
        if(charSequence0 != null) {
            j0.setText(charSequence0);
        }
        Drawable drawable0 = ((u5.b)view0).icon;
        if(drawable0 != null) {
            j0.setIcon(drawable0);
        }
        int v = ((u5.b)view0).customLayout;
        if(v != 0) {
            j0.setCustomView(v);
        }
        if(!TextUtils.isEmpty(((u5.b)view0).getContentDescription())) {
            j0.setContentDescription(((u5.b)view0).getContentDescription());
        }
        this.addTab(j0);
    }

    @Deprecated
    public void addOnTabSelectedListener(e e0) {
        ArrayList arrayList0 = this.M;
        if(!arrayList0.contains(e0)) {
            arrayList0.add(e0);
        }
    }

    public void addOnTabSelectedListener(u5.f f0) {
        this.addOnTabSelectedListener(f0);
    }

    public void addTab(u5.j j0) {
        this.addTab(j0, this.c.isEmpty());
    }

    public void addTab(u5.j j0, int v) {
        this.addTab(j0, v, this.c.isEmpty());
    }

    public void addTab(u5.j j0, int v, boolean z) {
        if(j0.parent != this) {
            throw new IllegalArgumentException("Tab belongs to a different TabLayout.");
        }
        j0.e = v;
        ArrayList arrayList0 = this.c;
        arrayList0.add(v, j0);
        int v1 = arrayList0.size();
        int v2 = v + 1;
        int v3 = -1;
        while(v2 < v1) {
            if(((u5.j)arrayList0.get(v2)).getPosition() == this.b) {
                v3 = v2;
            }
            ((u5.j)arrayList0.get(v2)).e = v2;
            ++v2;
        }
        this.b = v3;
        m m0 = j0.view;
        m0.setSelected(false);
        m0.setActivated(false);
        int v4 = j0.getPosition();
        LinearLayout.LayoutParams linearLayout$LayoutParams0 = new LinearLayout.LayoutParams(-2, -1);
        if(this.D != 1 || this.A != 0) {
            linearLayout$LayoutParams0.width = -2;
            linearLayout$LayoutParams0.weight = 0.0f;
        }
        else {
            linearLayout$LayoutParams0.width = 0;
            linearLayout$LayoutParams0.weight = 1.0f;
        }
        this.e.addView(m0, v4, linearLayout$LayoutParams0);
        if(z) {
            j0.select();
        }
    }

    public void addTab(u5.j j0, boolean z) {
        this.addTab(j0, this.c.size(), z);
    }

    @Override  // android.widget.HorizontalScrollView
    public void addView(View view0) {
        this.a(view0);
    }

    @Override  // android.widget.HorizontalScrollView
    public void addView(View view0, int v) {
        this.a(view0);
    }

    @Override  // android.widget.HorizontalScrollView
    public void addView(View view0, int v, ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        this.a(view0);
    }

    @Override  // android.widget.HorizontalScrollView
    public void addView(View view0, ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        this.a(view0);
    }

    public final void b(int v) {
        if(v == -1) {
            return;
        }
        if(this.getWindowToken() != null && G0.isLaidOut(this)) {
            i i0 = this.e;
            int v1 = i0.getChildCount();
            for(int v2 = 0; v2 < v1; ++v2) {
                if(i0.getChildAt(v2).getWidth() <= 0) {
                    this.setScrollPosition(v, 0.0f, true);
                    return;
                }
            }
            int v3 = this.getScrollX();
            int v4 = this.d(0.0f, v);
            if(v3 != v4) {
                this.f();
                this.O.setIntValues(new int[]{v3, v4});
                this.O.start();
            }
            if(i0.b != null && i0.b.isRunning() && i0.c.b != v) {
                i0.b.cancel();
            }
            i0.d(v, this.B, true);
            return;
        }
        this.setScrollPosition(v, 0.0f, true);
    }

    public final void c() {
        i i0 = this.e;
        G0.setPaddingRelative(i0, (this.D == 0 || this.D == 2 ? Math.max(0, this.z - this.f) : 0), 0, 0, 0);
    alab1:
        switch(this.D) {
            case 0: {
                switch(this.A) {
                    case 0: {
                        Log.w("TabLayout", "MODE_SCROLLABLE + GRAVITY_FILL is not supported, GRAVITY_START will be used instead");
                        break;
                    }
                    case 1: {
                        i0.setGravity(1);
                        break alab1;
                    }
                    case 2: {
                        break;
                    }
                    default: {
                        break alab1;
                    }
                }
                i0.setGravity(0x800003);
                break;
            }
            case 1: 
            case 2: {
                if(this.A == 2) {
                    Log.w("TabLayout", "GRAVITY_START is not supported with the current tab mode, GRAVITY_CENTER will be used instead");
                }
                i0.setGravity(1);
            }
        }
        this.l(true);
    }

    public void clearOnTabSelectedListeners() {
        this.M.clear();
    }

    public final int d(float f, int v) {
        int v1 = 0;
        if(this.D != 0 && this.D != 2) {
            return 0;
        }
        i i0 = this.e;
        View view0 = i0.getChildAt(v);
        if(view0 == null) {
            return 0;
        }
        View view1 = v + 1 >= i0.getChildCount() ? null : i0.getChildAt(v + 1);
        int v2 = view0.getWidth();
        if(view1 != null) {
            v1 = view1.getWidth();
        }
        int v3 = v2 / 2 + view0.getLeft() - this.getWidth() / 2;
        int v4 = (int)(((float)(v2 + v1)) * 0.5f * f);
        return G0.getLayoutDirection(this) == 0 ? v3 + v4 : v3 - v4;
    }

    public static ColorStateList e(int v, int v1) {
        int[][] arr2_v = new int[2][];
        int[] arr_v = new int[2];
        arr2_v[0] = HorizontalScrollView.SELECTED_STATE_SET;
        arr_v[0] = v1;
        arr2_v[1] = HorizontalScrollView.EMPTY_STATE_SET;
        arr_v[1] = v;
        return new ColorStateList(arr2_v, arr_v);
    }

    public final void f() {
        if(this.O == null) {
            ValueAnimator valueAnimator0 = new ValueAnimator();
            this.O = valueAnimator0;
            valueAnimator0.setInterpolator(this.K);
            this.O.setDuration(((long)this.B));
            this.O.addUpdateListener(new c(this));
        }
    }

    public final void g() {
        this.removeAllTabs();
        a a0 = this.Q;
        if(a0 != null) {
            int v = a0.getCount();
            for(int v1 = 0; v1 < v; ++v1) {
                this.addTab(this.newTab().setText(null), false);
            }
            ViewPager viewPager0 = this.P;
            if(viewPager0 != null && v > 0) {
                int v2 = viewPager0.getCurrentItem();
                if(v2 != this.getSelectedTabPosition() && v2 < this.getTabCount()) {
                    this.selectTab(this.getTabAt(v2));
                }
            }
        }
    }

    @Override  // android.widget.FrameLayout
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet0) {
        return this.generateLayoutParams(attributeSet0);
    }

    @Override  // android.widget.FrameLayout
    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet0) {
        return this.generateDefaultLayoutParams();
    }

    private int getDefaultHeight() {
        ArrayList arrayList0 = this.c;
        int v = arrayList0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            u5.j j0 = (u5.j)arrayList0.get(v1);
            if(j0 != null && j0.getIcon() != null && !TextUtils.isEmpty(j0.getText())) {
                return this.E ? 0x30 : 72;
            }
        }
        return 0x30;
    }

    public int getSelectedTabPosition() {
        return this.d == null ? -1 : this.d.getPosition();
    }

    public u5.j getTabAt(int v) {
        return v < 0 || v >= this.getTabCount() ? null : ((u5.j)this.c.get(v));
    }

    public int getTabCount() {
        return this.c.size();
    }

    public int getTabGravity() {
        return this.A;
    }

    public ColorStateList getTabIconTint() {
        return this.n;
    }

    public int getTabIndicatorAnimationMode() {
        return this.H;
    }

    public int getTabIndicatorGravity() {
        return this.C;
    }

    public int getTabMaxWidth() {
        return this.v;
    }

    private int getTabMinWidth() {
        int v = this.w;
        if(v != -1) {
            return v;
        }
        return this.D == 0 || this.D == 2 ? this.y : 0;
    }

    public int getTabMode() {
        return this.D;
    }

    public ColorStateList getTabRippleColor() {
        return this.o;
    }

    private int getTabScrollRange() {
        return Math.max(0, this.e.getWidth() - this.getWidth() - this.getPaddingLeft() - this.getPaddingRight());
    }

    public Drawable getTabSelectedIndicator() {
        return this.p;
    }

    public ColorStateList getTabTextColors() {
        return this.m;
    }

    public final void h(int v) {
        m m0 = (m)this.e.getChildAt(v);
        this.e.removeViewAt(v);
        if(m0 != null) {
            m0.setTab(null);
            m0.setSelected(false);
            this.W.release(m0);
        }
        this.requestLayout();
    }

    public boolean hasUnboundedRipple() {
        return this.I;
    }

    public final void i(a a0, boolean z) {
        a a1 = this.Q;
        if(a1 != null) {
            g g0 = this.R;
            if(g0 != null) {
                a1.unregisterDataSetObserver(g0);
            }
        }
        this.Q = a0;
        if(z && a0 != null) {
            if(this.R == null) {
                this.R = new g(this);
            }
            a0.registerDataSetObserver(this.R);
        }
        this.g();
    }

    public boolean isInlineLabel() {
        return this.E;
    }

    public boolean isTabIndicatorFullWidth() {
        return this.F;
    }

    public final void j(int v, float f, boolean z, boolean z1, boolean z2) {
        float f1 = ((float)v) + f;
        int v1 = Math.round(f1);
        if(v1 >= 0) {
            i i0 = this.e;
            if(v1 < i0.getChildCount()) {
                if(z1) {
                    i0.c.b = Math.round(f1);
                    if(i0.b != null && i0.b.isRunning()) {
                        i0.b.cancel();
                    }
                    i0.c(i0.getChildAt(v), f, i0.getChildAt(v + 1));
                }
                if(this.O != null && this.O.isRunning()) {
                    this.O.cancel();
                }
                int v2 = this.d(f, v);
                int v3 = this.getScrollX();
                boolean z3 = v < this.getSelectedTabPosition() && v2 >= v3 || v > this.getSelectedTabPosition() && v2 <= v3 || v == this.getSelectedTabPosition();
                if(G0.getLayoutDirection(this) == 1) {
                    z3 = v < this.getSelectedTabPosition() && v2 <= v3 || v > this.getSelectedTabPosition() && v2 >= v3 || v == this.getSelectedTabPosition();
                }
                if(z3 || this.V == 1 || z2) {
                    if(v < 0) {
                        v2 = 0;
                    }
                    this.scrollTo(v2, 0);
                }
                if(z) {
                    this.setSelectedTabView(v1);
                }
            }
        }
    }

    public final void k(ViewPager viewPager0, boolean z, boolean z1) {
        ViewPager viewPager1 = this.P;
        if(viewPager1 != null) {
            k k0 = this.S;
            if(k0 != null) {
                viewPager1.removeOnPageChangeListener(k0);
            }
            u5.d d0 = this.T;
            if(d0 != null) {
                this.P.removeOnAdapterChangeListener(d0);
            }
        }
        n n0 = this.N;
        if(n0 != null) {
            this.removeOnTabSelectedListener(n0);
            this.N = null;
        }
        if(viewPager0 == null) {
            this.P = null;
            this.i(null, false);
        }
        else {
            this.P = viewPager0;
            if(this.S == null) {
                this.S = new k(this);
            }
            this.S.d = 0;
            this.S.c = 0;
            viewPager0.addOnPageChangeListener(this.S);
            n n1 = new n(viewPager0);
            this.N = n1;
            this.addOnTabSelectedListener(n1);
            a a0 = viewPager0.getAdapter();
            if(a0 != null) {
                this.i(a0, z);
            }
            if(this.T == null) {
                this.T = new u5.d(this);
            }
            this.T.a = z;
            viewPager0.addOnAdapterChangeListener(this.T);
            this.setScrollPosition(viewPager0.getCurrentItem(), 0.0f, true);
        }
        this.U = z1;
    }

    public final void l(boolean z) {
        for(int v = 0; true; ++v) {
            i i0 = this.e;
            if(v >= i0.getChildCount()) {
                break;
            }
            View view0 = i0.getChildAt(v);
            view0.setMinimumWidth(this.getTabMinWidth());
            LinearLayout.LayoutParams linearLayout$LayoutParams0 = (LinearLayout.LayoutParams)view0.getLayoutParams();
            if(this.D != 1 || this.A != 0) {
                linearLayout$LayoutParams0.width = -2;
                linearLayout$LayoutParams0.weight = 0.0f;
            }
            else {
                linearLayout$LayoutParams0.width = 0;
                linearLayout$LayoutParams0.weight = 1.0f;
            }
            if(z) {
                view0.requestLayout();
            }
        }
    }

    public u5.j newTab() {
        u5.j j0 = (u5.j)TabLayout.b0.acquire();
        if(j0 == null) {
            j0 = new u5.j();
        }
        j0.parent = this;
        m m0 = this.W == null ? null : ((m)this.W.acquire());
        if(m0 == null) {
            m0 = new m(this, this.getContext());
        }
        m0.setTab(j0);
        m0.setFocusable(true);
        m0.setMinimumWidth(this.getTabMinWidth());
        if(TextUtils.isEmpty(j0.d)) {
            m0.setContentDescription(j0.c);
        }
        else {
            m0.setContentDescription(j0.d);
        }
        j0.view = m0;
        int v = j0.h;
        if(v != -1) {
            m0.setId(v);
        }
        return j0;
    }

    @Override  // android.view.ViewGroup
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        q5.k.setParentAbsoluteElevation(this);
        if(this.P == null) {
            ViewParent viewParent0 = this.getParent();
            if(viewParent0 instanceof ViewPager) {
                this.k(((ViewPager)viewParent0), true, true);
            }
        }
    }

    @Override  // android.view.ViewGroup
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if(this.U) {
            this.setupWithViewPager(null);
            this.U = false;
        }
    }

    @Override  // android.view.View
    public final void onDraw(Canvas canvas0) {
        for(int v = 0; true; ++v) {
            i i0 = this.e;
            if(v >= i0.getChildCount()) {
                break;
            }
            View view0 = i0.getChildAt(v);
            if(view0 instanceof m) {
                Drawable drawable0 = ((m)view0).j;
                if(drawable0 != null) {
                    drawable0.setBounds(((m)view0).getLeft(), ((m)view0).getTop(), ((m)view0).getRight(), ((m)view0).getBottom());
                    ((m)view0).j.draw(canvas0);
                }
            }
        }
        super.onDraw(canvas0);
    }

    @Override  // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo0) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo0);
        u.wrap(accessibilityNodeInfo0).setCollectionInfo(q.obtain(1, this.getTabCount(), false, 1));
    }

    @Override  // android.widget.HorizontalScrollView
    public boolean onInterceptTouchEvent(MotionEvent motionEvent0) {
        return (this.getTabMode() == 0 || this.getTabMode() == 2) && super.onInterceptTouchEvent(motionEvent0);
    }

    @Override  // android.widget.HorizontalScrollView
    public final void onMeasure(int v, int v1) {
        int v2 = Math.round(V.dpToPx(this.getContext(), this.getDefaultHeight()));
        switch(View.MeasureSpec.getMode(v1)) {
            case 0x80000000: {
                if(this.getChildCount() == 1 && View.MeasureSpec.getSize(v1) >= v2) {
                    this.getChildAt(0).setMinimumHeight(v2);
                }
                break;
            }
            case 0: {
                int v3 = this.getPaddingTop();
                v1 = View.MeasureSpec.makeMeasureSpec(this.getPaddingBottom() + (v3 + v2), 0x40000000);
            }
        }
        int v4 = View.MeasureSpec.getSize(v);
        if(View.MeasureSpec.getMode(v) != 0) {
            this.v = this.x > 0 ? this.x : ((int)(((float)v4) - V.dpToPx(this.getContext(), 56)));
        }
        super.onMeasure(v, v1);
        if(this.getChildCount() == 1) {
            View view0 = this.getChildAt(0);
            int v5 = this.D;
            switch(v5) {
                case 0: {
                label_18:
                    if(view0.getMeasuredWidth() < this.getMeasuredWidth()) {
                        goto label_21;
                    }
                    break;
                }
                case 1: {
                    if(view0.getMeasuredWidth() != this.getMeasuredWidth()) {
                    label_21:
                        int v6 = this.getPaddingTop();
                        int v7 = ViewGroup.getChildMeasureSpec(v1, this.getPaddingBottom() + v6, view0.getLayoutParams().height);
                        view0.measure(View.MeasureSpec.makeMeasureSpec(this.getMeasuredWidth(), 0x40000000), v7);
                    }
                    break;
                }
                default: {
                    if(v5 != 2) {
                        return;
                    }
                    goto label_18;
                }
            }
        }
    }

    @Override  // android.widget.HorizontalScrollView
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent0) {
        return motionEvent0.getActionMasked() != 8 || (this.getTabMode() == 0 || this.getTabMode() == 2) ? super.onTouchEvent(motionEvent0) : false;
    }

    public void removeAllTabs() {
        for(int v = this.e.getChildCount() - 1; v >= 0; --v) {
            this.h(v);
        }
        Iterator iterator0 = this.c.iterator();
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            iterator0.remove();
            ((u5.j)object0).parent = null;
            ((u5.j)object0).view = null;
            ((u5.j)object0).a = null;
            ((u5.j)object0).b = null;
            ((u5.j)object0).h = -1;
            ((u5.j)object0).c = null;
            ((u5.j)object0).d = null;
            ((u5.j)object0).e = -1;
            ((u5.j)object0).f = null;
            TabLayout.b0.release(((u5.j)object0));
        }
        this.d = null;
    }

    @Deprecated
    public void removeOnTabSelectedListener(e e0) {
        this.M.remove(e0);
    }

    public void removeOnTabSelectedListener(u5.f f0) {
        this.removeOnTabSelectedListener(f0);
    }

    public void removeTab(u5.j j0) {
        if(j0.parent != this) {
            throw new IllegalArgumentException("Tab does not belong to this TabLayout.");
        }
        this.removeTabAt(j0.getPosition());
    }

    public void removeTabAt(int v) {
        int v1 = this.d == null ? 0 : this.d.getPosition();
        this.h(v);
        ArrayList arrayList0 = this.c;
        u5.j j0 = (u5.j)arrayList0.remove(v);
        int v2 = -1;
        u5.j j1 = null;
        if(j0 != null) {
            j0.parent = null;
            j0.view = null;
            j0.a = null;
            j0.b = null;
            j0.h = -1;
            j0.c = null;
            j0.d = null;
            j0.e = -1;
            j0.f = null;
            TabLayout.b0.release(j0);
        }
        int v3 = arrayList0.size();
        for(int v4 = v; v4 < v3; ++v4) {
            if(((u5.j)arrayList0.get(v4)).getPosition() == this.b) {
                v2 = v4;
            }
            ((u5.j)arrayList0.get(v4)).e = v4;
        }
        this.b = v2;
        if(v1 == v) {
            if(!arrayList0.isEmpty()) {
                j1 = (u5.j)arrayList0.get(Math.max(0, v - 1));
            }
            this.selectTab(j1);
        }
    }

    public void selectTab(u5.j j0) {
        this.selectTab(j0, true);
    }

    public void selectTab(u5.j j0, boolean z) {
        u5.j j1 = this.d;
        ArrayList arrayList0 = this.M;
        if(j1 != j0) {
            int v1 = j0 == null ? -1 : j0.getPosition();
            if(z) {
                if(j1 != null && j1.getPosition() != -1 || v1 == -1) {
                    this.b(v1);
                }
                else {
                    this.setScrollPosition(v1, 0.0f, true);
                }
                if(v1 != -1) {
                    this.setSelectedTabView(v1);
                }
            }
            this.d = j0;
            if(j1 != null && j1.parent != null) {
                for(int v2 = arrayList0.size() - 1; v2 >= 0; --v2) {
                    ((e)arrayList0.get(v2)).onTabUnselected(j1);
                }
            }
            if(j0 != null) {
                for(int v3 = arrayList0.size() - 1; v3 >= 0; --v3) {
                    ((e)arrayList0.get(v3)).onTabSelected(j0);
                }
            }
        }
        else if(j1 != null) {
            for(int v = arrayList0.size() - 1; v >= 0; --v) {
                ((e)arrayList0.get(v)).onTabReselected(j0);
            }
            this.b(j0.getPosition());
        }
    }

    @Override  // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        q5.k.setElevation(this, f);
    }

    public void setInlineLabel(boolean z) {
        if(this.E != z) {
            this.E = z;
            for(int v = 0; true; ++v) {
                i i0 = this.e;
                if(v >= i0.getChildCount()) {
                    break;
                }
                View view0 = i0.getChildAt(v);
                if(view0 instanceof m) {
                    ((m)view0).setOrientation(!((m)view0).l.E);
                    TextView textView0 = ((m)view0).h;
                    if(textView0 != null || ((m)view0).i != null) {
                        ((m)view0).i(textView0, ((m)view0).i, false);
                    }
                    else {
                        ((m)view0).i(((m)view0).c, ((m)view0).d, true);
                    }
                }
            }
            this.c();
        }
    }

    public void setInlineLabelResource(int v) {
        this.setInlineLabel(this.getResources().getBoolean(v));
    }

    @Deprecated
    public void setOnTabSelectedListener(e e0) {
        e e1 = this.L;
        if(e1 != null) {
            this.removeOnTabSelectedListener(e1);
        }
        this.L = e0;
        if(e0 != null) {
            this.addOnTabSelectedListener(e0);
        }
    }

    @Deprecated
    public void setOnTabSelectedListener(u5.f f0) {
        this.setOnTabSelectedListener(f0);
    }

    public void setScrollAnimatorListener(Animator.AnimatorListener animator$AnimatorListener0) {
        this.f();
        this.O.addListener(animator$AnimatorListener0);
    }

    public void setScrollPosition(int v, float f, boolean z) {
        this.setScrollPosition(v, f, z, true);
    }

    public void setScrollPosition(int v, float f, boolean z, boolean z1) {
        this.j(v, f, z, z1, true);
    }

    public void setSelectedTabIndicator(int v) {
        if(v != 0) {
            this.setSelectedTabIndicator(m.a.getDrawable(this.getContext(), v));
            return;
        }
        this.setSelectedTabIndicator(null);
    }

    public void setSelectedTabIndicator(Drawable drawable0) {
        if(drawable0 == null) {
            drawable0 = new GradientDrawable();
        }
        Drawable drawable1 = drawable0.mutate();
        this.p = drawable1;
        f5.a.setTint(drawable1, this.q);
        int v = this.G == -1 ? this.p.getIntrinsicHeight() : this.G;
        this.e.b(v);
    }

    public void setSelectedTabIndicatorColor(int v) {
        this.q = v;
        f5.a.setTint(this.p, v);
        this.l(false);
    }

    public void setSelectedTabIndicatorGravity(int v) {
        if(this.C != v) {
            this.C = v;
            G0.postInvalidateOnAnimation(this.e);
        }
    }

    @Deprecated
    public void setSelectedTabIndicatorHeight(int v) {
        this.G = v;
        this.e.b(v);
    }

    private void setSelectedTabView(int v) {
        i i0 = this.e;
        int v1 = i0.getChildCount();
        if(v < v1) {
            for(int v2 = 0; v2 < v1; ++v2) {
                View view0 = i0.getChildAt(v2);
                boolean z = true;
                if((v2 != v || view0.isSelected()) && (v2 == v || !view0.isSelected())) {
                    view0.setSelected(v2 == v);
                    if(v2 != v) {
                        z = false;
                    }
                    view0.setActivated(z);
                }
                else {
                    view0.setSelected(v2 == v);
                    if(v2 != v) {
                        z = false;
                    }
                    view0.setActivated(z);
                    if(view0 instanceof m) {
                        ((m)view0).h();
                    }
                }
            }
        }
    }

    public void setTabGravity(int v) {
        if(this.A != v) {
            this.A = v;
            this.c();
        }
    }

    public void setTabIconTint(ColorStateList colorStateList0) {
        if(this.n != colorStateList0) {
            this.n = colorStateList0;
            ArrayList arrayList0 = this.c;
            int v = arrayList0.size();
            for(int v1 = 0; v1 < v; ++v1) {
                ((u5.j)arrayList0.get(v1)).a();
            }
        }
    }

    public void setTabIconTintResource(int v) {
        this.setTabIconTint(m.a.getColorStateList(this.getContext(), v));
    }

    public void setTabIndicatorAnimationMode(int v) {
        this.H = v;
        switch(v) {
            case 0: {
                this.J = new d();  // 初始化器: Ljava/lang/Object;-><init>()V
                return;
            }
            case 1: {
                this.J = new u5.a(0);
                return;
            }
            case 2: {
                this.J = new u5.a(1);
                return;
            }
            default: {
                throw new IllegalArgumentException(v + " is not a valid TabIndicatorAnimationMode");
            }
        }
    }

    public void setTabIndicatorFullWidth(boolean z) {
        this.F = z;
        int v = this.e.c.getSelectedTabPosition();
        this.e.a(v);
        G0.postInvalidateOnAnimation(this.e);
    }

    public void setTabMode(int v) {
        if(v != this.D) {
            this.D = v;
            this.c();
        }
    }

    public void setTabRippleColor(ColorStateList colorStateList0) {
        if(this.o != colorStateList0) {
            this.o = colorStateList0;
            for(int v = 0; true; ++v) {
                i i0 = this.e;
                if(v >= i0.getChildCount()) {
                    break;
                }
                View view0 = i0.getChildAt(v);
                if(view0 instanceof m) {
                    ((m)view0).g(this.getContext());
                }
            }
        }
    }

    public void setTabRippleColorResource(int v) {
        this.setTabRippleColor(m.a.getColorStateList(this.getContext(), v));
    }

    public void setTabTextColors(int v, int v1) {
        this.setTabTextColors(TabLayout.e(v, v1));
    }

    public void setTabTextColors(ColorStateList colorStateList0) {
        if(this.m != colorStateList0) {
            this.m = colorStateList0;
            ArrayList arrayList0 = this.c;
            int v = arrayList0.size();
            for(int v1 = 0; v1 < v; ++v1) {
                ((u5.j)arrayList0.get(v1)).a();
            }
        }
    }

    @Deprecated
    public void setTabsFromPagerAdapter(a a0) {
        this.i(a0, false);
    }

    public void setUnboundedRipple(boolean z) {
        if(this.I != z) {
            this.I = z;
            for(int v = 0; true; ++v) {
                i i0 = this.e;
                if(v >= i0.getChildCount()) {
                    break;
                }
                View view0 = i0.getChildAt(v);
                if(view0 instanceof m) {
                    ((m)view0).g(this.getContext());
                }
            }
        }
    }

    public void setUnboundedRippleResource(int v) {
        this.setUnboundedRipple(this.getResources().getBoolean(v));
    }

    public void setupWithViewPager(ViewPager viewPager0) {
        this.setupWithViewPager(viewPager0, true);
    }

    public void setupWithViewPager(ViewPager viewPager0, boolean z) {
        this.k(viewPager0, z, false);
    }

    @Override  // android.widget.HorizontalScrollView
    public boolean shouldDelayChildPressedState() {
        return this.getTabScrollRange() > 0;
    }
}

