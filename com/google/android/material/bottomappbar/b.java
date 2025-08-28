package com.google.android.material.bottomappbar;

import O4.k;
import O4.l;
import T4.c;
import T4.e;
import T4.g;
import T4.h;
import T4.i;
import T4.m;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint.Style;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.G0;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.internal.K;
import com.google.android.material.internal.V;
import i5.t;
import java.util.ArrayList;
import k5.o;
import m5.d;
import q0.f;
import q5.j;
import q5.p;
import r.b2;
import x5.a;

public final class b extends Toolbar implements q0.b {
    public static final int FAB_ALIGNMENT_MODE_CENTER = 0;
    public static final int FAB_ALIGNMENT_MODE_END = 1;
    public static final int FAB_ANCHOR_MODE_CRADLE = 1;
    public static final int FAB_ANCHOR_MODE_EMBED = 0;
    public static final int FAB_ANIMATION_MODE_SCALE = 0;
    public static final int FAB_ANIMATION_MODE_SLIDE = 1;
    public static final int MENU_ALIGNMENT_MODE_AUTO = 0;
    public static final int MENU_ALIGNMENT_MODE_START = 1;
    public Integer V;
    public final j W;
    public AnimatorSet a0;
    public AnimatorSet b0;
    public int c0;
    public int d0;
    public int e0;
    public final int f0;
    public int g0;
    public int h0;
    public final boolean i0;
    public boolean j0;
    public final boolean k0;
    public final boolean l0;
    public final boolean m0;
    public int n0;
    public boolean o0;
    public boolean p0;
    public BottomAppBar.Behavior q0;
    public int r0;
    public int s0;
    public int t0;
    public final T4.b u0;
    public final c v0;
    public static final int w0;
    public static final int x0;
    public static final int y0;

    static {
        b.w0 = k.Widget_MaterialComponents_BottomAppBar;
        b.x0 = O4.b.motionDurationLong2;
        b.y0 = O4.b.motionEasingEmphasizedInterpolator;
    }

    public b(Context context0) {
        this(context0, null);
    }

    public b(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, O4.b.bottomAppBarStyle);
    }

    public b(Context context0, AttributeSet attributeSet0, int v) {
        int v1 = b.w0;
        super(a.wrap(context0, attributeSet0, v, v1), attributeSet0, v);
        j j0 = new j();
        this.W = j0;
        this.n0 = 0;
        this.o0 = false;
        this.p0 = true;
        this.u0 = new T4.b(this);
        this.v0 = new c(this);
        Context context1 = this.getContext();
        TypedArray typedArray0 = K.obtainStyledAttributes(context1, attributeSet0, l.BottomAppBar, v, v1, new int[0]);
        ColorStateList colorStateList0 = d.getColorStateList(context1, typedArray0, l.BottomAppBar_backgroundTint);
        if(typedArray0.hasValue(l.BottomAppBar_navigationIconTint)) {
            this.setNavigationIconTint(typedArray0.getColor(l.BottomAppBar_navigationIconTint, -1));
        }
        int v2 = typedArray0.getDimensionPixelSize(l.BottomAppBar_elevation, 0);
        float f = (float)typedArray0.getDimensionPixelOffset(l.BottomAppBar_fabCradleMargin, 0);
        float f1 = (float)typedArray0.getDimensionPixelOffset(l.BottomAppBar_fabCradleRoundedCornerRadius, 0);
        float f2 = (float)typedArray0.getDimensionPixelOffset(l.BottomAppBar_fabCradleVerticalOffset, 0);
        this.c0 = typedArray0.getInt(l.BottomAppBar_fabAlignmentMode, 0);
        this.d0 = typedArray0.getInt(l.BottomAppBar_fabAnimationMode, 0);
        this.e0 = typedArray0.getInt(l.BottomAppBar_fabAnchorMode, 1);
        this.i0 = typedArray0.getBoolean(l.BottomAppBar_removeEmbeddedFabElevation, true);
        this.h0 = typedArray0.getInt(l.BottomAppBar_menuAlignmentMode, 0);
        this.j0 = typedArray0.getBoolean(l.BottomAppBar_hideOnScroll, false);
        this.k0 = typedArray0.getBoolean(l.BottomAppBar_paddingBottomSystemWindowInsets, false);
        this.l0 = typedArray0.getBoolean(l.BottomAppBar_paddingLeftSystemWindowInsets, false);
        this.m0 = typedArray0.getBoolean(l.BottomAppBar_paddingRightSystemWindowInsets, false);
        this.g0 = typedArray0.getDimensionPixelOffset(l.BottomAppBar_fabAlignmentModeEndMargin, -1);
        boolean z = typedArray0.getBoolean(l.BottomAppBar_addElevationShadow, true);
        typedArray0.recycle();
        this.f0 = this.getResources().getDimensionPixelOffset(O4.d.mtrl_bottomappbar_fabOffsetEndMode);
        m m0 = new m(f, f1, f2);
        j0.setShapeAppearanceModel(p.builder().setTopEdge(m0).build());
        if(z) {
            j0.setShadowCompatibilityMode(2);
        }
        else {
            j0.setShadowCompatibilityMode(1);
            this.setOutlineAmbientShadowColor(0);
            this.setOutlineSpotShadowColor(0);
        }
        j0.setPaintStyle(Paint.Style.FILL);
        j0.initializeElevationOverlay(context1);
        this.setElevation(((float)v2));
        y0.c.setTintList(j0, colorStateList0);
        G0.setBackground(this, j0);
        V.doOnApplyWindowInsets(this, attributeSet0, v, v1, new T4.d(this));
    }

    public final int A(ActionMenuView actionMenuView0, int v, boolean z) {
        int v1 = 0;
        if(this.h0 != 1 && (v != 1 || !z)) {
            return 0;
        }
        boolean z1 = V.isLayoutRtl(this);
        int v2 = z1 ? this.getMeasuredWidth() : 0;
        for(int v3 = 0; v3 < this.getChildCount(); ++v3) {
            View view0 = this.getChildAt(v3);
            if(view0.getLayoutParams() instanceof b2 && (((b2)view0.getLayoutParams()).gravity & 0x800007) == 0x800003) {
                v2 = z1 ? Math.min(v2, view0.getLeft()) : Math.max(v2, view0.getRight());
            }
        }
        int v4 = z1 ? actionMenuView0.getRight() : actionMenuView0.getLeft();
        int v5 = z1 ? this.s0 : -this.t0;
        if(this.getNavigationIcon() == null) {
            v1 = this.getResources().getDimensionPixelOffset(O4.d.m3_bottomappbar_horizontal_padding);
            if(!z1) {
                v1 = -v1;
            }
        }
        return v2 - (v4 + v5 + v1);
    }

    public final float B(int v) {
        boolean z = V.isLayoutRtl(this);
        int v1 = 1;
        if(v == 1) {
            View view0 = this.z();
            int v2 = z ? this.t0 : this.s0;
            int v3 = this.g0 == -1 || view0 == null ? this.f0 + v2 : view0.getMeasuredWidth() / 2 + this.g0 + v2;
            int v4 = this.getMeasuredWidth();
            if(z) {
                v1 = -1;
            }
            return (float)((v4 / 2 - v3) * v1);
        }
        return 0.0f;
    }

    public final boolean C() {
        FloatingActionButton floatingActionButton0 = this.y();
        return floatingActionButton0 != null && floatingActionButton0.isOrWillBeShown();
    }

    public final void D(int v, boolean z) {
        if(!G0.isLaidOut(this)) {
            this.o0 = false;
            this.replaceMenu(this.n0);
            return;
        }
        AnimatorSet animatorSet0 = this.b0;
        if(animatorSet0 != null) {
            animatorSet0.cancel();
        }
        ArrayList arrayList0 = new ArrayList();
        if(!this.C()) {
            v = 0;
            z = false;
        }
        ActionMenuView actionMenuView0 = this.getActionMenuView();
        if(actionMenuView0 != null) {
            float f = (float)this.getFabAlignmentAnimationDuration();
            ObjectAnimator objectAnimator0 = ObjectAnimator.ofFloat(actionMenuView0, "alpha", new float[]{1.0f});
            objectAnimator0.setDuration(((long)(0.8f * f)));
            if(Math.abs(actionMenuView0.getTranslationX() - ((float)this.A(actionMenuView0, v, z))) > 1.0f) {
                ObjectAnimator objectAnimator1 = ObjectAnimator.ofFloat(actionMenuView0, "alpha", new float[]{0.0f});
                objectAnimator1.setDuration(((long)(f * 0.2f)));
                objectAnimator1.addListener(new i(this, actionMenuView0, v, z));
                AnimatorSet animatorSet1 = new AnimatorSet();
                animatorSet1.playSequentially(new Animator[]{objectAnimator1, objectAnimator0});
                arrayList0.add(animatorSet1);
            }
            else if(actionMenuView0.getAlpha() < 1.0f) {
                arrayList0.add(objectAnimator0);
            }
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(arrayList0);
        this.b0 = animatorSet2;
        animatorSet2.addListener(new h(this));
        this.b0.start();
    }

    public final void E() {
        ActionMenuView actionMenuView0 = this.getActionMenuView();
        if(actionMenuView0 != null && this.b0 == null) {
            actionMenuView0.setAlpha(1.0f);
            if(!this.C()) {
                this.H(actionMenuView0, 0, false, false);
                return;
            }
            this.H(actionMenuView0, this.c0, this.p0, false);
        }
    }

    public final void F() {
        m m0 = this.getTopEdgeTreatment();
        m0.f = this.getFabTranslationX();
        float f = !this.p0 || !this.C() || this.e0 != 1 ? 0.0f : 1.0f;
        this.W.setInterpolation(f);
        View view0 = this.z();
        if(view0 != null) {
            view0.setTranslationY(this.getFabTranslationY());
            view0.setTranslationX(this.getFabTranslationX());
        }
    }

    public final void G(int v) {
        if(((float)v) != this.getTopEdgeTreatment().getFabDiameter()) {
            this.getTopEdgeTreatment().setFabDiameter(((float)v));
            this.W.invalidateSelf();
        }
    }

    public final void H(ActionMenuView actionMenuView0, int v, boolean z, boolean z1) {
        T4.j j0 = new T4.j(this, actionMenuView0, v, z);
        if(z1) {
            actionMenuView0.post(j0);
            return;
        }
        j0.run();
    }

    public static void I(b b0, View view0) {
        f f0 = (f)view0.getLayoutParams();
        f0.anchorGravity = 17;
        int v = b0.e0;
        if(v == 1) {
            f0.anchorGravity = 49;
        }
        if(v == 0) {
            f0.anchorGravity |= 80;
        }
    }

    public void addOnScrollStateChangedListener(S4.b b0) {
        this.getBehavior().addOnScrollStateChangedListener(b0);
    }

    public void clearOnScrollStateChangedListeners() {
        this.getBehavior().clearOnScrollStateChangedListeners();
    }

    private ActionMenuView getActionMenuView() {
        for(int v = 0; v < this.getChildCount(); ++v) {
            View view0 = this.getChildAt(v);
            if(view0 instanceof ActionMenuView) {
                return (ActionMenuView)view0;
            }
        }
        return null;
    }

    public ColorStateList getBackgroundTint() {
        return this.W.getTintList();
    }

    public BottomAppBar.Behavior getBehavior() {
        if(this.q0 == null) {
            this.q0 = new BottomAppBar.Behavior();
        }
        return this.q0;
    }

    @Override  // q0.b
    public q0.c getBehavior() {
        return this.getBehavior();
    }

    private int getBottomInset() {
        return this.r0;
    }

    public float getCradleVerticalOffset() {
        return this.getTopEdgeTreatment().e;
    }

    private int getFabAlignmentAnimationDuration() {
        return o.resolveThemeDuration(this.getContext(), b.x0, 300);
    }

    public int getFabAlignmentMode() {
        return this.c0;
    }

    public int getFabAlignmentModeEndMargin() {
        return this.g0;
    }

    public int getFabAnchorMode() {
        return this.e0;
    }

    public int getFabAnimationMode() {
        return this.d0;
    }

    public float getFabCradleMargin() {
        return this.getTopEdgeTreatment().c;
    }

    public float getFabCradleRoundedCornerRadius() {
        return this.getTopEdgeTreatment().b;
    }

    private float getFabTranslationX() {
        return this.B(this.c0);
    }

    private float getFabTranslationY() {
        if(this.e0 == 1) {
            return -this.getTopEdgeTreatment().e;
        }
        View view0 = this.z();
        return view0 == null ? 0.0f : ((float)(-(this.getMeasuredHeight() + this.getBottomInset() - view0.getMeasuredHeight()) / 2));
    }

    public boolean getHideOnScroll() {
        return this.j0;
    }

    private int getLeftInset() {
        return this.t0;
    }

    public int getMenuAlignmentMode() {
        return this.h0;
    }

    private int getRightInset() {
        return this.s0;
    }

    private m getTopEdgeTreatment() {
        return (m)this.W.getShapeAppearanceModel().getTopEdge();
    }

    public boolean isScrolledDown() {
        return this.getBehavior().isScrolledDown();
    }

    public boolean isScrolledUp() {
        return this.getBehavior().isScrolledUp();
    }

    @Override  // androidx.appcompat.widget.Toolbar
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        q5.k.setParentAbsoluteElevation(this, this.W);
        if(this.getParent() instanceof ViewGroup) {
            ((ViewGroup)this.getParent()).setClipChildren(false);
        }
    }

    @Override  // androidx.appcompat.widget.Toolbar
    public final void onLayout(boolean z, int v, int v1, int v2, int v3) {
        super.onLayout(z, v, v1, v2, v3);
        if(z) {
            AnimatorSet animatorSet0 = this.b0;
            if(animatorSet0 != null) {
                animatorSet0.cancel();
            }
            AnimatorSet animatorSet1 = this.a0;
            if(animatorSet1 != null) {
                animatorSet1.cancel();
            }
            this.F();
            View view0 = this.z();
            if(view0 != null && G0.isLaidOut(view0)) {
                view0.post(new T4.a(view0, 0));
            }
        }
        this.E();
    }

    @Override  // androidx.appcompat.widget.Toolbar
    public final void onRestoreInstanceState(Parcelable parcelable0) {
        if(!(parcelable0 instanceof BottomAppBar.SavedState)) {
            super.onRestoreInstanceState(parcelable0);
            return;
        }
        super.onRestoreInstanceState(((BottomAppBar.SavedState)parcelable0).getSuperState());
        this.c0 = ((BottomAppBar.SavedState)parcelable0).c;
        this.p0 = ((BottomAppBar.SavedState)parcelable0).d;
    }

    @Override  // androidx.appcompat.widget.Toolbar
    public final Parcelable onSaveInstanceState() {
        Parcelable parcelable0 = new BottomAppBar.SavedState(super.onSaveInstanceState());
        parcelable0.c = this.c0;
        parcelable0.d = this.p0;
        return parcelable0;
    }

    public void performHide() {
        this.performHide(true);
    }

    public void performHide(boolean z) {
        this.getBehavior().slideDown(this, z);
    }

    public void performShow() {
        this.performShow(true);
    }

    public void performShow(boolean z) {
        this.getBehavior().slideUp(this, z);
    }

    public void removeOnScrollStateChangedListener(S4.b b0) {
        this.getBehavior().removeOnScrollStateChangedListener(b0);
    }

    public void replaceMenu(int v) {
        if(v != 0) {
            this.n0 = 0;
            this.getMenu().clear();
            this.inflateMenu(v);
        }
    }

    public void setBackgroundTint(ColorStateList colorStateList0) {
        y0.c.setTintList(this.W, colorStateList0);
    }

    public void setCradleVerticalOffset(float f) {
        if(f != this.getCradleVerticalOffset()) {
            this.getTopEdgeTreatment().a(f);
            this.W.invalidateSelf();
            this.F();
        }
    }

    @Override  // android.view.View
    public void setElevation(float f) {
        this.W.setElevation(f);
        this.getBehavior().setAdditionalHiddenOffsetY(this, this.W.getShadowRadius() - this.W.getShadowOffsetY());
    }

    public void setFabAlignmentMode(int v) {
        this.setFabAlignmentModeAndReplaceMenu(v, 0);
    }

    public void setFabAlignmentModeAndReplaceMenu(int v, int v1) {
        this.n0 = v1;
        this.o0 = true;
        this.D(v, this.p0);
        if(this.c0 != v && G0.isLaidOut(this)) {
            AnimatorSet animatorSet0 = this.a0;
            if(animatorSet0 != null) {
                animatorSet0.cancel();
            }
            ArrayList arrayList0 = new ArrayList();
            if(this.d0 == 1) {
                ObjectAnimator objectAnimator0 = ObjectAnimator.ofFloat(this.y(), "translationX", new float[]{this.B(v)});
                objectAnimator0.setDuration(((long)this.getFabAlignmentAnimationDuration()));
                arrayList0.add(objectAnimator0);
            }
            else {
                FloatingActionButton floatingActionButton0 = this.y();
                if(floatingActionButton0 != null && !floatingActionButton0.isOrWillBeHidden()) {
                    floatingActionButton0.hide(new g(this, v));
                }
            }
            AnimatorSet animatorSet1 = new AnimatorSet();
            animatorSet1.playTogether(arrayList0);
            animatorSet1.setInterpolator(o.resolveThemeInterpolator(this.getContext(), b.y0, P4.a.LINEAR_INTERPOLATOR));
            this.a0 = animatorSet1;
            animatorSet1.addListener(new e(this));
            this.a0.start();
        }
        this.c0 = v;
    }

    public void setFabAlignmentModeEndMargin(int v) {
        if(this.g0 != v) {
            this.g0 = v;
            this.F();
        }
    }

    public void setFabAnchorMode(int v) {
        this.e0 = v;
        this.F();
        View view0 = this.z();
        if(view0 != null) {
            b.I(this, view0);
            view0.requestLayout();
            this.W.invalidateSelf();
        }
    }

    public void setFabAnimationMode(int v) {
        this.d0 = v;
    }

    public void setFabCornerSize(float f) {
        if(f != this.getTopEdgeTreatment().getFabCornerRadius()) {
            this.getTopEdgeTreatment().setFabCornerSize(f);
            this.W.invalidateSelf();
        }
    }

    public void setFabCradleMargin(float f) {
        if(f != this.getFabCradleMargin()) {
            this.getTopEdgeTreatment().c = f;
            this.W.invalidateSelf();
        }
    }

    public void setFabCradleRoundedCornerRadius(float f) {
        if(f != this.getFabCradleRoundedCornerRadius()) {
            this.getTopEdgeTreatment().b = f;
            this.W.invalidateSelf();
        }
    }

    public void setHideOnScroll(boolean z) {
        this.j0 = z;
    }

    public void setMenuAlignmentMode(int v) {
        if(this.h0 != v) {
            this.h0 = v;
            ActionMenuView actionMenuView0 = this.getActionMenuView();
            if(actionMenuView0 != null) {
                this.H(actionMenuView0, this.c0, this.C(), false);
            }
        }
    }

    @Override  // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable0) {
        if(drawable0 != null && this.V != null) {
            drawable0 = y0.c.wrap(drawable0.mutate());
            y0.c.setTint(drawable0, ((int)this.V));
        }
        super.setNavigationIcon(drawable0);
    }

    public void setNavigationIconTint(int v) {
        this.V = v;
        Drawable drawable0 = this.getNavigationIcon();
        if(drawable0 != null) {
            this.setNavigationIcon(drawable0);
        }
    }

    @Override  // androidx.appcompat.widget.Toolbar
    public void setSubtitle(CharSequence charSequence0) {
    }

    @Override  // androidx.appcompat.widget.Toolbar
    public void setTitle(CharSequence charSequence0) {
    }

    public static float t(b b0) {
        return b0.getFabTranslationX();
    }

    public static int u(b b0) {
        return b0.getBottomInset();
    }

    public static int v(b b0) {
        return b0.getLeftInset();
    }

    public static int w(b b0) {
        return b0.getRightInset();
    }

    public static m x(b b0) {
        return b0.getTopEdgeTreatment();
    }

    public final FloatingActionButton y() {
        View view0 = this.z();
        return view0 instanceof FloatingActionButton ? ((FloatingActionButton)view0) : null;
    }

    public final View z() {
        if(!(this.getParent() instanceof CoordinatorLayout)) {
            return null;
        }
        for(Object object0: ((CoordinatorLayout)this.getParent()).getDependents(this)) {
            View view0 = (View)object0;
            if(view0 instanceof FloatingActionButton || view0 instanceof t) {
                return view0;
            }
            if(false) {
                break;
            }
        }
        return null;
    }
}

