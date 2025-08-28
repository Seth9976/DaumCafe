package com.google.android.material.appbar;

import O4.b;
import O4.f;
import O4.k;
import O4.l;
import Q4.j;
import Q4.m;
import Q4.n;
import Q4.s;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Region.Op;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils.TruncateAt;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View.MeasureSpec;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout.LayoutParams;
import android.widget.FrameLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.G0;
import androidx.core.view.K1;
import com.google.android.material.internal.K;
import com.google.android.material.internal.h;
import g5.a;
import k.i;
import k5.o;
import m5.d;
import y0.c;

public class CollapsingToolbarLayout extends FrameLayout {
    public int A;
    public K1 B;
    public int C;
    public boolean D;
    public int E;
    public boolean F;
    public static final int G = 0;
    public static final int TITLE_COLLAPSE_MODE_FADE = 1;
    public static final int TITLE_COLLAPSE_MODE_SCALE;
    public boolean b;
    public final int c;
    public ViewGroup d;
    public View e;
    public View f;
    public int g;
    public int h;
    public int i;
    public int j;
    public final Rect k;
    public final h l;
    public final a m;
    public boolean n;
    public boolean o;
    public Drawable p;
    public Drawable q;
    public int r;
    public boolean s;
    public ValueAnimator t;
    public long u;
    public final TimeInterpolator v;
    public final TimeInterpolator w;
    public int x;
    public m y;
    public int z;

    static {
        CollapsingToolbarLayout.G = k.Widget_Design_CollapsingToolbar;
    }

    public CollapsingToolbarLayout(Context context0) {
        this(context0, null);
    }

    public CollapsingToolbarLayout(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, b.collapsingToolbarLayoutStyle);
    }

    public CollapsingToolbarLayout(Context context0, AttributeSet attributeSet0, int v) {
        super(x5.a.wrap(context0, attributeSet0, v, CollapsingToolbarLayout.G), attributeSet0, v);
        TextUtils.TruncateAt textUtils$TruncateAt0;
        this.b = true;
        this.k = new Rect();
        this.x = -1;
        this.C = 0;
        this.E = 0;
        Context context1 = this.getContext();
        h h0 = new h(this);
        this.l = h0;
        h0.setTextSizeInterpolator(P4.a.DECELERATE_INTERPOLATOR);
        h0.setRtlTextDirectionHeuristicsEnabled(false);
        this.m = new a(context1);
        TypedArray typedArray0 = K.obtainStyledAttributes(context1, attributeSet0, l.CollapsingToolbarLayout, v, CollapsingToolbarLayout.G, new int[0]);
        h0.setExpandedTextGravity(typedArray0.getInt(l.CollapsingToolbarLayout_expandedTitleGravity, 0x800053));
        h0.setCollapsedTextGravity(typedArray0.getInt(l.CollapsingToolbarLayout_collapsedTitleGravity, 0x800013));
        int v1 = typedArray0.getDimensionPixelSize(l.CollapsingToolbarLayout_expandedTitleMargin, 0);
        this.j = v1;
        this.i = v1;
        this.h = v1;
        this.g = v1;
        if(typedArray0.hasValue(l.CollapsingToolbarLayout_expandedTitleMarginStart)) {
            this.g = typedArray0.getDimensionPixelSize(l.CollapsingToolbarLayout_expandedTitleMarginStart, 0);
        }
        if(typedArray0.hasValue(l.CollapsingToolbarLayout_expandedTitleMarginEnd)) {
            this.i = typedArray0.getDimensionPixelSize(l.CollapsingToolbarLayout_expandedTitleMarginEnd, 0);
        }
        if(typedArray0.hasValue(l.CollapsingToolbarLayout_expandedTitleMarginTop)) {
            this.h = typedArray0.getDimensionPixelSize(l.CollapsingToolbarLayout_expandedTitleMarginTop, 0);
        }
        if(typedArray0.hasValue(l.CollapsingToolbarLayout_expandedTitleMarginBottom)) {
            this.j = typedArray0.getDimensionPixelSize(l.CollapsingToolbarLayout_expandedTitleMarginBottom, 0);
        }
        this.n = typedArray0.getBoolean(l.CollapsingToolbarLayout_titleEnabled, true);
        this.setTitle(typedArray0.getText(l.CollapsingToolbarLayout_title));
        h0.setExpandedTextAppearance(k.TextAppearance_Design_CollapsingToolbar_Expanded);
        h0.setCollapsedTextAppearance(i.TextAppearance_AppCompat_Widget_ActionBar_Title);
        if(typedArray0.hasValue(l.CollapsingToolbarLayout_expandedTitleTextAppearance)) {
            h0.setExpandedTextAppearance(typedArray0.getResourceId(l.CollapsingToolbarLayout_expandedTitleTextAppearance, 0));
        }
        if(typedArray0.hasValue(l.CollapsingToolbarLayout_collapsedTitleTextAppearance)) {
            h0.setCollapsedTextAppearance(typedArray0.getResourceId(l.CollapsingToolbarLayout_collapsedTitleTextAppearance, 0));
        }
        if(typedArray0.hasValue(l.CollapsingToolbarLayout_titleTextEllipsize)) {
            int v2 = typedArray0.getInt(l.CollapsingToolbarLayout_titleTextEllipsize, -1);
            switch(v2) {
                case 0: {
                    textUtils$TruncateAt0 = TextUtils.TruncateAt.START;
                    break;
                }
                case 1: {
                    textUtils$TruncateAt0 = TextUtils.TruncateAt.MIDDLE;
                    break;
                }
                default: {
                    textUtils$TruncateAt0 = v2 == 3 ? TextUtils.TruncateAt.MARQUEE : TextUtils.TruncateAt.END;
                }
            }
            this.setTitleEllipsize(textUtils$TruncateAt0);
        }
        if(typedArray0.hasValue(l.CollapsingToolbarLayout_expandedTitleTextColor)) {
            h0.setExpandedTextColor(d.getColorStateList(context1, typedArray0, l.CollapsingToolbarLayout_expandedTitleTextColor));
        }
        if(typedArray0.hasValue(l.CollapsingToolbarLayout_collapsedTitleTextColor)) {
            h0.setCollapsedTextColor(d.getColorStateList(context1, typedArray0, l.CollapsingToolbarLayout_collapsedTitleTextColor));
        }
        this.x = typedArray0.getDimensionPixelSize(l.CollapsingToolbarLayout_scrimVisibleHeightTrigger, -1);
        if(typedArray0.hasValue(l.CollapsingToolbarLayout_maxLines)) {
            h0.setMaxLines(typedArray0.getInt(l.CollapsingToolbarLayout_maxLines, 1));
        }
        if(typedArray0.hasValue(l.CollapsingToolbarLayout_titlePositionInterpolator)) {
            h0.setPositionInterpolator(AnimationUtils.loadInterpolator(context1, typedArray0.getResourceId(l.CollapsingToolbarLayout_titlePositionInterpolator, 0)));
        }
        this.u = (long)typedArray0.getInt(l.CollapsingToolbarLayout_scrimAnimationDuration, 600);
        this.v = o.resolveThemeInterpolator(context1, b.motionEasingStandardInterpolator, P4.a.FAST_OUT_LINEAR_IN_INTERPOLATOR);
        this.w = o.resolveThemeInterpolator(context1, b.motionEasingStandardInterpolator, P4.a.LINEAR_OUT_SLOW_IN_INTERPOLATOR);
        this.setContentScrim(typedArray0.getDrawable(l.CollapsingToolbarLayout_contentScrim));
        this.setStatusBarScrim(typedArray0.getDrawable(l.CollapsingToolbarLayout_statusBarScrim));
        this.setTitleCollapseMode(typedArray0.getInt(l.CollapsingToolbarLayout_titleCollapseMode, 0));
        this.c = typedArray0.getResourceId(l.CollapsingToolbarLayout_toolbarId, -1);
        this.D = typedArray0.getBoolean(l.CollapsingToolbarLayout_forceApplySystemWindowInsetTop, false);
        this.F = typedArray0.getBoolean(l.CollapsingToolbarLayout_extraMultilineHeightEnabled, false);
        typedArray0.recycle();
        this.setWillNotDraw(false);
        G0.setOnApplyWindowInsetsListener(this, new j(this));
    }

    public final void a() {
        if(!this.b) {
            return;
        }
        ViewGroup viewGroup0 = null;
        this.d = null;
        this.e = null;
        int v = this.c;
        if(v != -1) {
            View view0 = (ViewGroup)this.findViewById(v);
            this.d = view0;
            if(view0 != null) {
                for(ViewParent viewParent0 = view0.getParent(); viewParent0 != this && viewParent0 != null; viewParent0 = viewParent0.getParent()) {
                    if(viewParent0 instanceof View) {
                        view0 = (View)viewParent0;
                    }
                }
                this.e = view0;
            }
        }
        if(this.d == null) {
            int v1 = this.getChildCount();
            int v2 = 0;
            while(v2 < v1) {
                View view1 = this.getChildAt(v2);
                if(!(view1 instanceof Toolbar) && !(view1 instanceof android.widget.Toolbar)) {
                    ++v2;
                }
                else {
                    viewGroup0 = (ViewGroup)view1;
                    if(true) {
                        break;
                    }
                }
            }
            this.d = viewGroup0;
        }
        this.c();
        this.b = false;
    }

    public static s b(View view0) {
        s s0 = (s)view0.getTag(f.view_offset_helper);
        if(s0 == null) {
            s0 = new s(view0);
            view0.setTag(f.view_offset_helper, s0);
        }
        return s0;
    }

    public final void c() {
        if(!this.n) {
            View view0 = this.f;
            if(view0 != null) {
                ViewParent viewParent0 = view0.getParent();
                if(viewParent0 instanceof ViewGroup) {
                    ((ViewGroup)viewParent0).removeView(this.f);
                }
            }
        }
        if(this.n && this.d != null) {
            if(this.f == null) {
                this.f = new View(this.getContext());
            }
            if(this.f.getParent() == null) {
                this.d.addView(this.f, -1, -1);
            }
        }
    }

    @Override  // android.widget.FrameLayout
    public final boolean checkLayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        return viewGroup$LayoutParams0 instanceof Q4.l;
    }

    public final void d() {
        if(this.p != null || this.q != null) {
            this.setScrimsShown(this.getHeight() + this.z < this.getScrimVisibleHeightTrigger());
        }
    }

    @Override  // android.view.View
    public void draw(Canvas canvas0) {
        super.draw(canvas0);
        this.a();
        if(this.d == null) {
            Drawable drawable0 = this.p;
            if(drawable0 != null && this.r > 0) {
                drawable0.mutate().setAlpha(this.r);
                this.p.draw(canvas0);
            }
        }
        if(this.n && this.o) {
            h h0 = this.l;
            if(this.d == null || this.p == null || this.r <= 0 || this.A != 1 || h0.getExpansionFraction() >= h0.getFadeModeThresholdFraction()) {
                h0.draw(canvas0);
            }
            else {
                int v = canvas0.save();
                canvas0.clipRect(this.p.getBounds(), Region.Op.DIFFERENCE);
                h0.draw(canvas0);
                canvas0.restoreToCount(v);
            }
        }
        if(this.q != null && this.r > 0) {
            int v1 = this.B == null ? 0 : this.B.getSystemWindowInsetTop();
            if(v1 > 0) {
                this.q.setBounds(0, -this.z, this.getWidth(), v1 - this.z);
                this.q.mutate().setAlpha(this.r);
                this.q.draw(canvas0);
            }
        }
    }

    @Override  // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas0, View view0, long v) {
        Drawable drawable0 = this.p;
        if(drawable0 != null && this.r > 0) {
            View view1 = this.e;
            if(view1 == null || view1 == this) {
                if(view0 == this.d) {
                label_7:
                    int v1 = this.getWidth();
                    int v2 = this.getHeight();
                    if(this.A == 1 && view0 != null && this.n) {
                        v2 = view0.getBottom();
                    }
                    drawable0.setBounds(0, 0, v1, v2);
                    this.p.mutate().setAlpha(this.r);
                    this.p.draw(canvas0);
                    return super.drawChild(canvas0, view0, v) || true;
                }
            }
            else if(view0 == view1) {
                goto label_7;
            }
        }
        return super.drawChild(canvas0, view0, v);
    }

    @Override  // android.view.ViewGroup
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] arr_v = this.getDrawableState();
        Drawable drawable0 = this.q;
        boolean z = drawable0 == null || !drawable0.isStateful() ? false : drawable0.setState(arr_v);
        Drawable drawable1 = this.p;
        if(drawable1 != null && drawable1.isStateful()) {
            z |= drawable1.setState(arr_v);
        }
        h h0 = this.l;
        if(h0 != null) {
            z |= h0.setState(arr_v);
        }
        if(z) {
            this.invalidate();
        }
    }

    public final void e(int v, int v1, int v2, int v3, boolean z) {
        int v8;
        int v7;
        int v6;
        if(this.n) {
            View view0 = this.f;
            if(view0 != null) {
                int v4 = 0;
                boolean z1 = true;
                boolean z2 = G0.isAttachedToWindow(view0) && this.f.getVisibility() == 0;
                this.o = z2;
                if(z2 || z) {
                    if(G0.getLayoutDirection(this) != 1) {
                        z1 = false;
                    }
                    View view1 = this.e;
                    if(view1 == null) {
                        view1 = this.d;
                    }
                    s s0 = CollapsingToolbarLayout.b(view1);
                    Q4.l l0 = (Q4.l)view1.getLayoutParams();
                    int v5 = this.getHeight() - s0.getLayoutTop() - view1.getHeight() - l0.bottomMargin;
                    Rect rect0 = this.k;
                    com.google.android.material.internal.j.getDescendantRect(this, this.f, rect0);
                    ViewGroup viewGroup0 = this.d;
                    if(viewGroup0 instanceof Toolbar) {
                        v4 = ((Toolbar)viewGroup0).getTitleMarginStart();
                        v6 = ((Toolbar)viewGroup0).getTitleMarginEnd();
                        v7 = ((Toolbar)viewGroup0).getTitleMarginTop();
                        v8 = ((Toolbar)viewGroup0).getTitleMarginBottom();
                    }
                    else if(viewGroup0 instanceof android.widget.Toolbar) {
                        v4 = ((android.widget.Toolbar)viewGroup0).getTitleMarginStart();
                        v6 = ((android.widget.Toolbar)viewGroup0).getTitleMarginEnd();
                        v7 = ((android.widget.Toolbar)viewGroup0).getTitleMarginTop();
                        v8 = ((android.widget.Toolbar)viewGroup0).getTitleMarginBottom();
                    }
                    else {
                        v8 = 0;
                        v6 = 0;
                        v7 = 0;
                    }
                    int v9 = rect0.left;
                    int v10 = z1 ? v6 : v4;
                    int v11 = rect0.top + v5 + v7;
                    int v12 = rect0.right;
                    if(!z1) {
                        v4 = v6;
                    }
                    this.l.setCollapsedBounds(v9 + v10, v11, v12 - v4, rect0.bottom + v5 - v8);
                    this.l.setExpandedBounds((z1 ? this.i : this.g), rect0.top + this.h, v2 - v - (z1 ? this.g : this.i), v3 - v1 - this.j);
                    this.l.recalculate(z);
                }
            }
        }
    }

    public final void f() {
        CharSequence charSequence0;
        if(this.d != null && this.n && TextUtils.isEmpty(this.l.getText())) {
            ViewGroup viewGroup0 = this.d;
            if(viewGroup0 instanceof Toolbar) {
                charSequence0 = ((Toolbar)viewGroup0).getTitle();
            }
            else {
                charSequence0 = viewGroup0 instanceof android.widget.Toolbar ? ((android.widget.Toolbar)viewGroup0).getTitle() : null;
            }
            this.setTitle(charSequence0);
        }
    }

    @Override  // android.widget.FrameLayout
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new Q4.l(-1, -1);
    }

    @Override  // android.widget.FrameLayout
    public final FrameLayout.LayoutParams generateDefaultLayoutParams() {
        return new Q4.l(-1, -1);
    }

    @Override  // android.widget.FrameLayout
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet0) {
        return this.generateLayoutParams(attributeSet0);
    }

    @Override  // android.widget.FrameLayout
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        return new Q4.l(viewGroup$LayoutParams0);
    }

    @Override  // android.widget.FrameLayout
    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet0) {
        return new Q4.l(this.getContext(), attributeSet0);
    }

    public int getCollapsedTitleGravity() {
        return this.l.getCollapsedTextGravity();
    }

    public float getCollapsedTitleTextSize() {
        return this.l.getCollapsedTextSize();
    }

    public Typeface getCollapsedTitleTypeface() {
        return this.l.getCollapsedTypeface();
    }

    public Drawable getContentScrim() {
        return this.p;
    }

    private int getDefaultContentScrimColorForTitleCollapseFadeMode() {
        ColorStateList colorStateList0 = d5.b.getColorStateListOrNull(this.getContext(), b.colorSurfaceContainer);
        if(colorStateList0 != null) {
            return colorStateList0.getDefaultColor();
        }
        float f = this.getResources().getDimension(O4.d.design_appbar_elevation);
        return this.m.compositeOverlayWithThemeSurfaceColorIfNeeded(f);
    }

    public int getExpandedTitleGravity() {
        return this.l.getExpandedTextGravity();
    }

    public int getExpandedTitleMarginBottom() {
        return this.j;
    }

    public int getExpandedTitleMarginEnd() {
        return this.i;
    }

    public int getExpandedTitleMarginStart() {
        return this.g;
    }

    public int getExpandedTitleMarginTop() {
        return this.h;
    }

    public float getExpandedTitleTextSize() {
        return this.l.getExpandedTextSize();
    }

    public Typeface getExpandedTitleTypeface() {
        return this.l.getExpandedTypeface();
    }

    public int getHyphenationFrequency() {
        return this.l.getHyphenationFrequency();
    }

    public int getLineCount() {
        return this.l.getLineCount();
    }

    public float getLineSpacingAdd() {
        return this.l.getLineSpacingAdd();
    }

    public float getLineSpacingMultiplier() {
        return this.l.getLineSpacingMultiplier();
    }

    public int getMaxLines() {
        return this.l.getMaxLines();
    }

    public int getScrimAlpha() {
        return this.r;
    }

    public long getScrimAnimationDuration() {
        return this.u;
    }

    public int getScrimVisibleHeightTrigger() {
        int v = this.x;
        if(v >= 0) {
            return v + this.C + this.E;
        }
        int v1 = this.B == null ? 0 : this.B.getSystemWindowInsetTop();
        int v2 = G0.getMinimumHeight(this);
        return v2 <= 0 ? this.getHeight() / 3 : Math.min(v2 * 2 + v1, this.getHeight());
    }

    public Drawable getStatusBarScrim() {
        return this.q;
    }

    // 去混淆评级： 低(20)
    public CharSequence getTitle() {
        return this.n ? this.l.getText() : null;
    }

    public int getTitleCollapseMode() {
        return this.A;
    }

    public TimeInterpolator getTitlePositionInterpolator() {
        return this.l.getPositionInterpolator();
    }

    public TextUtils.TruncateAt getTitleTextEllipsize() {
        return this.l.getTitleTextEllipsize();
    }

    public boolean isExtraMultilineHeightEnabled() {
        return this.F;
    }

    public boolean isForceApplySystemWindowInsetTop() {
        return this.D;
    }

    public boolean isRtlTextDirectionHeuristicsEnabled() {
        return this.l.isRtlTextDirectionHeuristicsEnabled();
    }

    public boolean isTitleEnabled() {
        return this.n;
    }

    @Override  // android.view.ViewGroup
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent viewParent0 = this.getParent();
        if(viewParent0 instanceof AppBarLayout) {
            if(this.A == 1) {
                ((AppBarLayout)viewParent0).setLiftOnScroll(false);
            }
            G0.setFitsSystemWindows(this, G0.getFitsSystemWindows(((AppBarLayout)viewParent0)));
            if(this.y == null) {
                this.y = new m(this);
            }
            ((AppBarLayout)viewParent0).addOnOffsetChangedListener(this.y);
            G0.requestApplyInsets(this);
        }
    }

    @Override  // android.view.View
    public final void onConfigurationChanged(Configuration configuration0) {
        super.onConfigurationChanged(configuration0);
        this.l.maybeUpdateFontWeightAdjustment(configuration0);
    }

    @Override  // android.view.ViewGroup
    public final void onDetachedFromWindow() {
        ViewParent viewParent0 = this.getParent();
        m m0 = this.y;
        if(m0 != null && viewParent0 instanceof AppBarLayout) {
            ((AppBarLayout)viewParent0).removeOnOffsetChangedListener(m0);
        }
        super.onDetachedFromWindow();
    }

    @Override  // android.widget.FrameLayout
    public final void onLayout(boolean z, int v, int v1, int v2, int v3) {
        super.onLayout(z, v, v1, v2, v3);
        K1 k10 = this.B;
        if(k10 != null) {
            int v5 = k10.getSystemWindowInsetTop();
            int v6 = this.getChildCount();
            for(int v7 = 0; v7 < v6; ++v7) {
                View view0 = this.getChildAt(v7);
                if(!G0.getFitsSystemWindows(view0) && view0.getTop() < v5) {
                    G0.offsetTopAndBottom(view0, v5);
                }
            }
        }
        int v8 = this.getChildCount();
        for(int v9 = 0; v9 < v8; ++v9) {
            s s0 = CollapsingToolbarLayout.b(this.getChildAt(v9));
            s0.b = s0.a.getTop();
            s0.c = s0.a.getLeft();
        }
        this.e(v, v1, v2, v3, false);
        this.f();
        this.d();
        int v10 = this.getChildCount();
        for(int v4 = 0; v4 < v10; ++v4) {
            CollapsingToolbarLayout.b(this.getChildAt(v4)).a();
        }
    }

    @Override  // android.widget.FrameLayout
    public final void onMeasure(int v, int v1) {
        this.a();
        super.onMeasure(v, v1);
        int v2 = View.MeasureSpec.getMode(v1);
        int v3 = this.B == null ? 0 : this.B.getSystemWindowInsetTop();
        if((v2 == 0 || this.D) && v3 > 0) {
            this.C = v3;
            super.onMeasure(v, View.MeasureSpec.makeMeasureSpec(this.getMeasuredHeight() + v3, 0x40000000));
        }
        if(this.F) {
            h h0 = this.l;
            if(h0.getMaxLines() > 1) {
                this.f();
                this.e(0, 0, this.getMeasuredWidth(), this.getMeasuredHeight(), true);
                int v4 = h0.getExpandedLineCount();
                if(v4 > 1) {
                    this.E = (v4 - 1) * Math.round(h0.getExpandedTextFullHeight());
                    super.onMeasure(v, View.MeasureSpec.makeMeasureSpec(this.getMeasuredHeight() + this.E, 0x40000000));
                }
            }
        }
        ViewGroup viewGroup0 = this.d;
        if(viewGroup0 != null) {
            View view0 = this.e;
            if(view0 != null && view0 != this) {
                ViewGroup.LayoutParams viewGroup$LayoutParams0 = view0.getLayoutParams();
                this.setMinimumHeight((viewGroup$LayoutParams0 instanceof ViewGroup.MarginLayoutParams ? view0.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0).topMargin + ((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0).bottomMargin : view0.getMeasuredHeight()));
                return;
            }
            ViewGroup.LayoutParams viewGroup$LayoutParams1 = viewGroup0.getLayoutParams();
            this.setMinimumHeight((viewGroup$LayoutParams1 instanceof ViewGroup.MarginLayoutParams ? viewGroup0.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams1).topMargin + ((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams1).bottomMargin : viewGroup0.getMeasuredHeight()));
        }
    }

    @Override  // android.view.View
    public final void onSizeChanged(int v, int v1, int v2, int v3) {
        super.onSizeChanged(v, v1, v2, v3);
        Drawable drawable0 = this.p;
        if(drawable0 != null) {
            ViewGroup viewGroup0 = this.d;
            if(this.A == 1 && viewGroup0 != null && this.n) {
                v1 = viewGroup0.getBottom();
            }
            drawable0.setBounds(0, 0, v, v1);
        }
    }

    public void setCollapsedTitleGravity(int v) {
        this.l.setCollapsedTextGravity(v);
    }

    public void setCollapsedTitleTextAppearance(int v) {
        this.l.setCollapsedTextAppearance(v);
    }

    public void setCollapsedTitleTextColor(int v) {
        this.setCollapsedTitleTextColor(ColorStateList.valueOf(v));
    }

    public void setCollapsedTitleTextColor(ColorStateList colorStateList0) {
        this.l.setCollapsedTextColor(colorStateList0);
    }

    public void setCollapsedTitleTextSize(float f) {
        this.l.setCollapsedTextSize(f);
    }

    public void setCollapsedTitleTypeface(Typeface typeface0) {
        this.l.setCollapsedTypeface(typeface0);
    }

    public void setContentScrim(Drawable drawable0) {
        Drawable drawable1 = null;
        Drawable drawable2 = this.p;
        if(drawable2 != drawable0) {
            if(drawable2 != null) {
                drawable2.setCallback(null);
            }
            if(drawable0 != null) {
                drawable1 = drawable0.mutate();
            }
            this.p = drawable1;
            if(drawable1 != null) {
                int v = this.getWidth();
                int v1 = this.getHeight();
                ViewGroup viewGroup0 = this.d;
                if(this.A == 1 && viewGroup0 != null && this.n) {
                    v1 = viewGroup0.getBottom();
                }
                drawable1.setBounds(0, 0, v, v1);
                this.p.setCallback(this);
                this.p.setAlpha(this.r);
            }
            G0.postInvalidateOnAnimation(this);
        }
    }

    public void setContentScrimColor(int v) {
        this.setContentScrim(new ColorDrawable(v));
    }

    public void setContentScrimResource(int v) {
        this.setContentScrim(u0.h.getDrawable(this.getContext(), v));
    }

    public void setExpandedTitleColor(int v) {
        this.setExpandedTitleTextColor(ColorStateList.valueOf(v));
    }

    public void setExpandedTitleGravity(int v) {
        this.l.setExpandedTextGravity(v);
    }

    public void setExpandedTitleMargin(int v, int v1, int v2, int v3) {
        this.g = v;
        this.h = v1;
        this.i = v2;
        this.j = v3;
        this.requestLayout();
    }

    public void setExpandedTitleMarginBottom(int v) {
        this.j = v;
        this.requestLayout();
    }

    public void setExpandedTitleMarginEnd(int v) {
        this.i = v;
        this.requestLayout();
    }

    public void setExpandedTitleMarginStart(int v) {
        this.g = v;
        this.requestLayout();
    }

    public void setExpandedTitleMarginTop(int v) {
        this.h = v;
        this.requestLayout();
    }

    public void setExpandedTitleTextAppearance(int v) {
        this.l.setExpandedTextAppearance(v);
    }

    public void setExpandedTitleTextColor(ColorStateList colorStateList0) {
        this.l.setExpandedTextColor(colorStateList0);
    }

    public void setExpandedTitleTextSize(float f) {
        this.l.setExpandedTextSize(f);
    }

    public void setExpandedTitleTypeface(Typeface typeface0) {
        this.l.setExpandedTypeface(typeface0);
    }

    public void setExtraMultilineHeightEnabled(boolean z) {
        this.F = z;
    }

    public void setForceApplySystemWindowInsetTop(boolean z) {
        this.D = z;
    }

    public void setHyphenationFrequency(int v) {
        this.l.setHyphenationFrequency(v);
    }

    public void setLineSpacingAdd(float f) {
        this.l.setLineSpacingAdd(f);
    }

    public void setLineSpacingMultiplier(float f) {
        this.l.setLineSpacingMultiplier(f);
    }

    public void setMaxLines(int v) {
        this.l.setMaxLines(v);
    }

    public void setRtlTextDirectionHeuristicsEnabled(boolean z) {
        this.l.setRtlTextDirectionHeuristicsEnabled(z);
    }

    public void setScrimAlpha(int v) {
        if(v != this.r) {
            if(this.p != null) {
                ViewGroup viewGroup0 = this.d;
                if(viewGroup0 != null) {
                    G0.postInvalidateOnAnimation(viewGroup0);
                }
            }
            this.r = v;
            G0.postInvalidateOnAnimation(this);
        }
    }

    public void setScrimAnimationDuration(long v) {
        this.u = v;
    }

    public void setScrimVisibleHeightTrigger(int v) {
        if(this.x != v) {
            this.x = v;
            this.d();
        }
    }

    public void setScrimsShown(boolean z) {
        this.setScrimsShown(z, G0.isLaidOut(this) && !this.isInEditMode());
    }

    public void setScrimsShown(boolean z, boolean z1) {
        int v = 0;
        if(this.s != z) {
            if(z1) {
                if(z) {
                    v = 0xFF;
                }
                this.a();
                ValueAnimator valueAnimator0 = this.t;
                if(valueAnimator0 == null) {
                    ValueAnimator valueAnimator1 = new ValueAnimator();
                    this.t = valueAnimator1;
                    valueAnimator1.setInterpolator((v <= this.r ? this.w : this.v));
                    this.t.addUpdateListener(new Q4.k(this));
                }
                else if(valueAnimator0.isRunning()) {
                    this.t.cancel();
                }
                this.t.setDuration(this.u);
                this.t.setIntValues(new int[]{this.r, v});
                this.t.start();
            }
            else {
                if(z) {
                    v = 0xFF;
                }
                this.setScrimAlpha(v);
            }
            this.s = z;
        }
    }

    public void setStaticLayoutBuilderConfigurer(n n0) {
        this.l.setStaticLayoutBuilderConfigurer(n0);
    }

    public void setStatusBarScrim(Drawable drawable0) {
        Drawable drawable1 = null;
        Drawable drawable2 = this.q;
        if(drawable2 != drawable0) {
            if(drawable2 != null) {
                drawable2.setCallback(null);
            }
            if(drawable0 != null) {
                drawable1 = drawable0.mutate();
            }
            this.q = drawable1;
            if(drawable1 != null) {
                if(drawable1.isStateful()) {
                    this.q.setState(this.getDrawableState());
                }
                c.setLayoutDirection(this.q, G0.getLayoutDirection(this));
                this.q.setVisible(this.getVisibility() == 0, false);
                this.q.setCallback(this);
                this.q.setAlpha(this.r);
            }
            G0.postInvalidateOnAnimation(this);
        }
    }

    public void setStatusBarScrimColor(int v) {
        this.setStatusBarScrim(new ColorDrawable(v));
    }

    public void setStatusBarScrimResource(int v) {
        this.setStatusBarScrim(u0.h.getDrawable(this.getContext(), v));
    }

    public void setTitle(CharSequence charSequence0) {
        this.l.setText(charSequence0);
        this.setContentDescription(this.getTitle());
    }

    public void setTitleCollapseMode(int v) {
        this.A = v;
        this.l.setFadeModeEnabled(v == 1);
        ViewParent viewParent0 = this.getParent();
        if(viewParent0 instanceof AppBarLayout && this.A == 1) {
            ((AppBarLayout)viewParent0).setLiftOnScroll(false);
        }
        if(v == 1 && this.p == null) {
            this.setContentScrimColor(this.getDefaultContentScrimColorForTitleCollapseFadeMode());
        }
    }

    public void setTitleEllipsize(TextUtils.TruncateAt textUtils$TruncateAt0) {
        this.l.setTitleTextEllipsize(textUtils$TruncateAt0);
    }

    public void setTitleEnabled(boolean z) {
        if(z != this.n) {
            this.n = z;
            this.setContentDescription(this.getTitle());
            this.c();
            this.requestLayout();
        }
    }

    public void setTitlePositionInterpolator(TimeInterpolator timeInterpolator0) {
        this.l.setPositionInterpolator(timeInterpolator0);
    }

    @Override  // android.view.View
    public void setVisibility(int v) {
        super.setVisibility(v);
        if(this.q != null && this.q.isVisible() != (v == 0)) {
            this.q.setVisible(v == 0, false);
        }
        if(this.p != null && this.p.isVisible() != (v == 0)) {
            this.p.setVisible(v == 0, false);
        }
    }

    @Override  // android.view.View
    public final boolean verifyDrawable(Drawable drawable0) {
        return super.verifyDrawable(drawable0) || drawable0 == this.p || drawable0 == this.q;
    }
}

