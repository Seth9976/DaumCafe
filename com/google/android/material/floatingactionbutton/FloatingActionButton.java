package com.google.android.material.floatingactionbutton;

import O4.k;
import O4.l;
import P4.h;
import android.animation.Animator.AnimatorListener;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.PorterDuff.Mode;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewTreeObserver;
import android.widget.ImageView.ScaleType;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.G0;
import androidx.core.view.l0;
import androidx.core.widget.P;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.internal.V;
import com.google.android.material.internal.W;
import com.google.android.material.internal.j;
import com.google.android.material.stateful.ExtendableSavedState;
import h5.a;
import i5.C;
import i5.I;
import i5.K;
import i5.e;
import i5.u;
import i5.v;
import i5.w;
import i5.x;
import i5.y;
import i5.z;
import java.util.ArrayList;
import java.util.List;
import m5.d;
import q0.b;
import q0.c;
import q0.f;
import q5.F;
import q5.p;
import r.E;
import r.J;

public class FloatingActionButton extends W implements l0, P, a, b, F {
    public static class BaseBehavior extends c {
        public Rect b;
        public v c;
        public boolean d;

        public BaseBehavior() {
            super();
            this.d = true;
        }

        public BaseBehavior(Context context0, AttributeSet attributeSet0) {
            super(context0, attributeSet0);
            TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, l.FloatingActionButton_Behavior_Layout);
            this.d = typedArray0.getBoolean(l.FloatingActionButton_Behavior_Layout_behavior_autoHide, true);
            typedArray0.recycle();
        }

        public final boolean a(CoordinatorLayout coordinatorLayout0, AppBarLayout appBarLayout0, FloatingActionButton floatingActionButton0) {
            boolean z;
            f f0 = (f)floatingActionButton0.getLayoutParams();
            if(!this.d) {
                z = false;
            }
            else if(f0.getAnchorId() == appBarLayout0.getId() && floatingActionButton0.getUserSetVisibility() == 0) {
                z = true;
            }
            else {
                z = false;
            }
            if(!z) {
                return false;
            }
            if(this.b == null) {
                this.b = new Rect();
            }
            Rect rect0 = this.b;
            j.getDescendantRect(coordinatorLayout0, appBarLayout0, rect0);
            if(rect0.bottom <= appBarLayout0.getMinimumHeightForVisibleOverlappingContent()) {
                floatingActionButton0.c(this.c, false);
                return true;
            }
            floatingActionButton0.f(this.c, false);
            return true;
        }

        public final boolean b(View view0, FloatingActionButton floatingActionButton0) {
            boolean z;
            f f0 = (f)floatingActionButton0.getLayoutParams();
            if(!this.d) {
                z = false;
            }
            else if(f0.getAnchorId() == view0.getId() && floatingActionButton0.getUserSetVisibility() == 0) {
                z = true;
            }
            else {
                z = false;
            }
            if(!z) {
                return false;
            }
            f f1 = (f)floatingActionButton0.getLayoutParams();
            if(view0.getTop() < floatingActionButton0.getHeight() / 2 + f1.topMargin) {
                floatingActionButton0.c(this.c, false);
                return true;
            }
            floatingActionButton0.f(this.c, false);
            return true;
        }

        @Override  // q0.c
        public boolean getInsetDodgeRect(CoordinatorLayout coordinatorLayout0, View view0, Rect rect0) {
            return this.getInsetDodgeRect(coordinatorLayout0, ((FloatingActionButton)view0), rect0);
        }

        public boolean getInsetDodgeRect(CoordinatorLayout coordinatorLayout0, FloatingActionButton floatingActionButton0, Rect rect0) {
            rect0.set(floatingActionButton0.getLeft() + floatingActionButton0.m.left, floatingActionButton0.getTop() + floatingActionButton0.m.top, floatingActionButton0.getRight() - floatingActionButton0.m.right, floatingActionButton0.getBottom() - floatingActionButton0.m.bottom);
            return true;
        }

        public boolean isAutoHideEnabled() {
            return this.d;
        }

        @Override  // q0.c
        public void onAttachedToLayoutParams(f f0) {
            if(f0.dodgeInsetEdges == 0) {
                f0.dodgeInsetEdges = 80;
            }
        }

        @Override  // q0.c
        public boolean onDependentViewChanged(CoordinatorLayout coordinatorLayout0, View view0, View view1) {
            return this.onDependentViewChanged(coordinatorLayout0, ((FloatingActionButton)view0), view1);
        }

        public boolean onDependentViewChanged(CoordinatorLayout coordinatorLayout0, FloatingActionButton floatingActionButton0, View view0) {
            if(view0 instanceof AppBarLayout) {
                this.a(coordinatorLayout0, ((AppBarLayout)view0), floatingActionButton0);
                return false;
            }
            ViewGroup.LayoutParams viewGroup$LayoutParams0 = view0.getLayoutParams();
            if((viewGroup$LayoutParams0 instanceof f ? ((f)viewGroup$LayoutParams0).getBehavior() instanceof BottomSheetBehavior : false)) {
                this.b(view0, floatingActionButton0);
            }
            return false;
        }

        @Override  // q0.c
        public boolean onLayoutChild(CoordinatorLayout coordinatorLayout0, View view0, int v) {
            return this.onLayoutChild(coordinatorLayout0, ((FloatingActionButton)view0), v);
        }

        public boolean onLayoutChild(CoordinatorLayout coordinatorLayout0, FloatingActionButton floatingActionButton0, int v) {
            int v4;
            List list0 = coordinatorLayout0.getDependencies(floatingActionButton0);
            int v1 = list0.size();
            int v2 = 0;
            for(int v3 = 0; v3 < v1; ++v3) {
                View view0 = (View)list0.get(v3);
                if(!(view0 instanceof AppBarLayout)) {
                    ViewGroup.LayoutParams viewGroup$LayoutParams0 = view0.getLayoutParams();
                    if(!(viewGroup$LayoutParams0 instanceof f ? ((f)viewGroup$LayoutParams0).getBehavior() instanceof BottomSheetBehavior : false) || !this.b(view0, floatingActionButton0)) {
                        continue;
                    }
                    break;
                }
                else if(this.a(coordinatorLayout0, ((AppBarLayout)view0), floatingActionButton0)) {
                    break;
                }
            }
            coordinatorLayout0.onLayoutChild(floatingActionButton0, v);
            Rect rect0 = floatingActionButton0.m;
            if(rect0 != null && rect0.centerX() > 0 && rect0.centerY() > 0) {
                f f0 = (f)floatingActionButton0.getLayoutParams();
                if(floatingActionButton0.getRight() >= coordinatorLayout0.getWidth() - f0.rightMargin) {
                    v4 = rect0.right;
                }
                else {
                    v4 = floatingActionButton0.getLeft() > f0.leftMargin ? 0 : -rect0.left;
                }
                if(floatingActionButton0.getBottom() >= coordinatorLayout0.getHeight() - f0.bottomMargin) {
                    v2 = rect0.bottom;
                }
                else if(floatingActionButton0.getTop() <= f0.topMargin) {
                    v2 = -rect0.top;
                }
                if(v2 != 0) {
                    G0.offsetTopAndBottom(floatingActionButton0, v2);
                }
                if(v4 != 0) {
                    G0.offsetLeftAndRight(floatingActionButton0, v4);
                }
            }
            return true;
        }

        public void setAutoHideEnabled(boolean z) {
            this.d = z;
        }

        public void setInternalAutoHideListener(v v0) {
            this.c = v0;
        }
    }

    public static class Behavior extends BaseBehavior {
        public Behavior() {
            super();
        }

        public Behavior(Context context0, AttributeSet attributeSet0) {
            super(context0, attributeSet0);
        }

        @Override  // com.google.android.material.floatingactionbutton.FloatingActionButton$BaseBehavior
        public boolean getInsetDodgeRect(CoordinatorLayout coordinatorLayout0, FloatingActionButton floatingActionButton0, Rect rect0) {
            return super.getInsetDodgeRect(coordinatorLayout0, floatingActionButton0, rect0);
        }

        @Override  // com.google.android.material.floatingactionbutton.FloatingActionButton$BaseBehavior
        public boolean isAutoHideEnabled() {
            return super.isAutoHideEnabled();
        }

        @Override  // com.google.android.material.floatingactionbutton.FloatingActionButton$BaseBehavior
        public void onAttachedToLayoutParams(f f0) {
            super.onAttachedToLayoutParams(f0);
        }

        @Override  // com.google.android.material.floatingactionbutton.FloatingActionButton$BaseBehavior
        public boolean onDependentViewChanged(CoordinatorLayout coordinatorLayout0, FloatingActionButton floatingActionButton0, View view0) {
            return super.onDependentViewChanged(coordinatorLayout0, floatingActionButton0, view0);
        }

        @Override  // com.google.android.material.floatingactionbutton.FloatingActionButton$BaseBehavior
        public boolean onLayoutChild(CoordinatorLayout coordinatorLayout0, FloatingActionButton floatingActionButton0, int v) {
            return super.onLayoutChild(coordinatorLayout0, floatingActionButton0, v);
        }

        @Override  // com.google.android.material.floatingactionbutton.FloatingActionButton$BaseBehavior
        public void setAutoHideEnabled(boolean z) {
            super.setAutoHideEnabled(z);
        }

        @Override  // com.google.android.material.floatingactionbutton.FloatingActionButton$BaseBehavior
        public void setInternalAutoHideListener(v v0) {
            super.setInternalAutoHideListener(v0);
        }
    }

    public static final int NO_CUSTOM_SIZE = 0;
    public static final int SIZE_AUTO = -1;
    public static final int SIZE_MINI = 1;
    public static final int SIZE_NORMAL;
    public ColorStateList c;
    public PorterDuff.Mode d;
    public ColorStateList e;
    public PorterDuff.Mode f;
    public ColorStateList g;
    public int h;
    public int i;
    public int j;
    public int k;
    public boolean l;
    public final Rect m;
    public final Rect n;
    public final J o;
    public final h5.c p;
    public K q;
    public static final int r;

    static {
        FloatingActionButton.r = k.Widget_Design_FloatingActionButton;
    }

    public FloatingActionButton(Context context0) {
        this(context0, null);
    }

    public FloatingActionButton(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, O4.b.floatingActionButtonStyle);
    }

    public FloatingActionButton(Context context0, AttributeSet attributeSet0, int v) {
        super(x5.a.wrap(context0, attributeSet0, v, FloatingActionButton.r), attributeSet0, v);
        this.m = new Rect();
        this.n = new Rect();
        Context context1 = this.getContext();
        TypedArray typedArray0 = com.google.android.material.internal.K.obtainStyledAttributes(context1, attributeSet0, l.FloatingActionButton, v, FloatingActionButton.r, new int[0]);
        this.c = d.getColorStateList(context1, typedArray0, l.FloatingActionButton_backgroundTint);
        this.d = V.parseTintMode(typedArray0.getInt(l.FloatingActionButton_backgroundTintMode, -1), null);
        this.g = d.getColorStateList(context1, typedArray0, l.FloatingActionButton_rippleColor);
        this.h = typedArray0.getInt(l.FloatingActionButton_fabSize, -1);
        this.i = typedArray0.getDimensionPixelSize(l.FloatingActionButton_fabCustomSize, 0);
        int v1 = typedArray0.getDimensionPixelSize(l.FloatingActionButton_borderWidth, 0);
        float f = typedArray0.getDimension(l.FloatingActionButton_elevation, 0.0f);
        float f1 = typedArray0.getDimension(l.FloatingActionButton_hoveredFocusedTranslationZ, 0.0f);
        float f2 = typedArray0.getDimension(l.FloatingActionButton_pressedTranslationZ, 0.0f);
        this.l = typedArray0.getBoolean(l.FloatingActionButton_useCompatPadding, false);
        int v2 = this.getResources().getDimensionPixelSize(O4.d.mtrl_fab_min_touch_target);
        this.setMaxImageSize(typedArray0.getDimensionPixelSize(l.FloatingActionButton_maxImageSize, 0));
        h h0 = h.createFromAttribute(context1, typedArray0, l.FloatingActionButton_showMotionSpec);
        h h1 = h.createFromAttribute(context1, typedArray0, l.FloatingActionButton_hideMotionSpec);
        p p0 = p.builder(context1, attributeSet0, v, FloatingActionButton.r, p.PILL).build();
        boolean z = typedArray0.getBoolean(l.FloatingActionButton_ensureMinTouchTargetSize, false);
        this.setEnabled(typedArray0.getBoolean(l.FloatingActionButton_android_enabled, true));
        typedArray0.recycle();
        J j0 = new J(this);
        this.o = j0;
        j0.loadFromAttributes(attributeSet0, v);
        this.p = new h5.c(this);
        this.getImpl().m(p0);
        this.getImpl().f(this.c, this.d, this.g, v1);
        this.getImpl().k = v2;
        I i0 = this.getImpl();
        if(i0.h != f) {
            i0.h = f;
            i0.j(f, i0.i, i0.j);
        }
        I i1 = this.getImpl();
        if(i1.i != f1) {
            i1.i = f1;
            i1.j(i1.h, f1, i1.j);
        }
        I i2 = this.getImpl();
        if(i2.j != f2) {
            i2.j = f2;
            i2.j(i2.h, i2.i, f2);
        }
        this.getImpl().m = h0;
        this.getImpl().n = h1;
        this.getImpl().f = z;
        this.setScaleType(ImageView.ScaleType.MATRIX);
    }

    public void addOnHideAnimationListener(Animator.AnimatorListener animator$AnimatorListener0) {
        this.getImpl().addOnHideAnimationListener(animator$AnimatorListener0);
    }

    public void addOnShowAnimationListener(Animator.AnimatorListener animator$AnimatorListener0) {
        I i0 = this.getImpl();
        if(i0.s == null) {
            i0.s = new ArrayList();
        }
        i0.s.add(animator$AnimatorListener0);
    }

    public void addTransformationCallback(P4.k k0) {
        I i0 = this.getImpl();
        x x0 = new x(this, k0);
        if(i0.u == null) {
            i0.u = new ArrayList();
        }
        i0.u.add(x0);
    }

    public final int b(int v) {
        int v1 = this.i;
        if(v1 != 0) {
            return v1;
        }
        Resources resources0 = this.getResources();
        switch(v) {
            case -1: {
                return Math.max(resources0.getConfiguration().screenWidthDp, resources0.getConfiguration().screenHeightDp) >= 470 ? this.b(0) : this.b(1);
            }
            case 1: {
                return resources0.getDimensionPixelSize(O4.d.design_fab_size_mini);
            }
            default: {
                return resources0.getDimensionPixelSize(O4.d.design_fab_size_normal);
            }
        }
    }

    public final void c(v v0, boolean z) {
        I i0 = this.getImpl();
        u u0 = v0 == null ? null : new u(this, v0);
        if(i0.v.getVisibility() == 0) {
            if(i0.r != 1) {
                goto label_6;
            }
        }
        else if(i0.r == 2) {
        label_6:
            Animator animator0 = i0.l;
            if(animator0 != null) {
                animator0.cancel();
            }
            FloatingActionButton floatingActionButton0 = i0.v;
            if(G0.isLaidOut(floatingActionButton0) && !floatingActionButton0.isInEditMode()) {
                h h0 = i0.n;
                AnimatorSet animatorSet0 = h0 == null ? i0.c(0.0f, I.F, I.G, 0.4f, 0.4f) : i0.b(h0, 0.0f, 0.0f, 0.0f);
                animatorSet0.addListener(new y(i0, z, u0));
                ArrayList arrayList0 = i0.t;
                if(arrayList0 != null) {
                    for(Object object0: arrayList0) {
                        animatorSet0.addListener(((Animator.AnimatorListener)object0));
                    }
                }
                animatorSet0.start();
                return;
            }
            floatingActionButton0.internalSetVisibility((z ? 8 : 4), z);
            if(u0 != null) {
                u0.onHidden();
            }
        }
    }

    public void clearCustomSize() {
        this.setCustomSize(0);
    }

    public final void d(Rect rect0) {
        rect0.left += this.m.left;
        rect0.top += this.m.top;
        rect0.right -= this.m.right;
        rect0.bottom -= this.m.bottom;
    }

    @Override  // android.widget.ImageView
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        this.getImpl().i(this.getDrawableState());
    }

    public final void e() {
        Drawable drawable0 = this.getDrawable();
        if(drawable0 == null) {
            return;
        }
        ColorStateList colorStateList0 = this.e;
        if(colorStateList0 == null) {
            y0.c.clearColorFilter(drawable0);
            return;
        }
        int v = colorStateList0.getColorForState(this.getDrawableState(), 0);
        PorterDuff.Mode porterDuff$Mode0 = this.f == null ? PorterDuff.Mode.SRC_IN : this.f;
        drawable0.mutate().setColorFilter(E.getPorterDuffColorFilter(v, porterDuff$Mode0));
    }

    public final void f(v v0, boolean z) {
        I i0 = this.getImpl();
        u u0 = v0 == null ? null : new u(this, v0);
        boolean z1 = true;
        if(i0.v.getVisibility() != 0) {
            if(i0.r != 2) {
                goto label_7;
            }
        }
        else if(i0.r == 1) {
        label_7:
            Animator animator0 = i0.l;
            if(animator0 != null) {
                animator0.cancel();
            }
            boolean z2 = i0.m == null;
            FloatingActionButton floatingActionButton0 = i0.v;
            if(!G0.isLaidOut(floatingActionButton0) || floatingActionButton0.isInEditMode()) {
                z1 = false;
            }
            Matrix matrix0 = i0.A;
            if(z1) {
                if(floatingActionButton0.getVisibility() != 0) {
                    float f = 0.0f;
                    floatingActionButton0.setAlpha(0.0f);
                    floatingActionButton0.setScaleY((z2 ? 0.4f : 0.0f));
                    floatingActionButton0.setScaleX((z2 ? 0.4f : 0.0f));
                    if(z2) {
                        f = 0.4f;
                    }
                    i0.p = f;
                    i0.a(matrix0, f);
                    floatingActionButton0.setImageMatrix(matrix0);
                }
                h h0 = i0.m;
                AnimatorSet animatorSet0 = h0 == null ? i0.c(1.0f, I.D, I.E, 1.0f, 1.0f) : i0.b(h0, 1.0f, 1.0f, 1.0f);
                animatorSet0.addListener(new z(i0, z, u0));
                ArrayList arrayList0 = i0.s;
                if(arrayList0 != null) {
                    for(Object object0: arrayList0) {
                        animatorSet0.addListener(((Animator.AnimatorListener)object0));
                    }
                }
                animatorSet0.start();
                return;
            }
            floatingActionButton0.internalSetVisibility(0, z);
            floatingActionButton0.setAlpha(1.0f);
            floatingActionButton0.setScaleY(1.0f);
            floatingActionButton0.setScaleX(1.0f);
            i0.p = 1.0f;
            i0.a(matrix0, 1.0f);
            floatingActionButton0.setImageMatrix(matrix0);
            if(u0 != null) {
                u0.onShown();
            }
        }
    }

    @Override  // android.view.View
    public ColorStateList getBackgroundTintList() {
        return this.c;
    }

    @Override  // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return this.d;
    }

    @Override  // q0.b
    public c getBehavior() {
        return new Behavior();
    }

    public float getCompatElevation() {
        return this.getImpl().getElevation();
    }

    public float getCompatHoveredFocusedTranslationZ() {
        return this.getImpl().i;
    }

    public float getCompatPressedTranslationZ() {
        return this.getImpl().j;
    }

    public Drawable getContentBackground() {
        return this.getImpl().e;
    }

    @Deprecated
    public boolean getContentRect(Rect rect0) {
        if(G0.isLaidOut(this)) {
            rect0.set(0, 0, this.getWidth(), this.getHeight());
            this.d(rect0);
            return true;
        }
        return false;
    }

    public int getCustomSize() {
        return this.i;
    }

    @Override  // h5.a
    public int getExpandedComponentIdHint() {
        return this.p.getExpandedComponentIdHint();
    }

    public h getHideMotionSpec() {
        return this.getImpl().n;
    }

    private I getImpl() {
        if(this.q == null) {
            this.q = new K(this, new w(this));  // 初始化器: Li5/I;-><init>(Lcom/google/android/material/floatingactionbutton/FloatingActionButton;Li5/w;)V
        }
        return this.q;
    }

    public void getMeasuredContentRect(Rect rect0) {
        rect0.set(0, 0, this.getMeasuredWidth(), this.getMeasuredHeight());
        this.d(rect0);
    }

    @Deprecated
    public int getRippleColor() {
        return this.g == null ? 0 : this.g.getDefaultColor();
    }

    public ColorStateList getRippleColorStateList() {
        return this.g;
    }

    @Override  // q5.F
    public p getShapeAppearanceModel() {
        return (p)androidx.core.util.l.checkNotNull(this.getImpl().a);
    }

    public h getShowMotionSpec() {
        return this.getImpl().m;
    }

    public int getSize() {
        return this.h;
    }

    public int getSizeDimension() {
        return this.b(this.h);
    }

    @Override  // androidx.core.view.l0
    public ColorStateList getSupportBackgroundTintList() {
        return this.getBackgroundTintList();
    }

    @Override  // androidx.core.view.l0
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return this.getBackgroundTintMode();
    }

    @Override  // androidx.core.widget.P
    public ColorStateList getSupportImageTintList() {
        return this.e;
    }

    @Override  // androidx.core.widget.P
    public PorterDuff.Mode getSupportImageTintMode() {
        return this.f;
    }

    public boolean getUseCompatPadding() {
        return this.l;
    }

    public void hide() {
        this.hide(null);
    }

    public void hide(v v0) {
        this.c(v0, true);
    }

    @Override  // h5.a
    public boolean isExpanded() {
        return this.p.isExpanded();
    }

    public boolean isOrWillBeHidden() {
        I i0 = this.getImpl();
        return i0.v.getVisibility() == 0 ? i0.r == 1 : i0.r != 2;
    }

    public boolean isOrWillBeShown() {
        I i0 = this.getImpl();
        return i0.v.getVisibility() == 0 ? i0.r != 1 : i0.r == 2;
    }

    @Override  // android.widget.ImageView
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        this.getImpl().g();
    }

    @Override  // android.widget.ImageView
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        I i0 = this.getImpl();
        q5.j j0 = i0.b;
        FloatingActionButton floatingActionButton0 = i0.v;
        if(j0 != null) {
            q5.k.setParentAbsoluteElevation(floatingActionButton0, j0);
        }
        if(!(i0 instanceof K)) {
            ViewTreeObserver viewTreeObserver0 = floatingActionButton0.getViewTreeObserver();
            if(i0.B == null) {
                i0.B = new C(i0);
            }
            viewTreeObserver0.addOnPreDrawListener(i0.B);
        }
    }

    @Override  // android.widget.ImageView
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        I i0 = this.getImpl();
        ViewTreeObserver viewTreeObserver0 = i0.v.getViewTreeObserver();
        C c0 = i0.B;
        if(c0 != null) {
            viewTreeObserver0.removeOnPreDrawListener(c0);
            i0.B = null;
        }
    }

    @Override  // android.widget.ImageView
    public final void onMeasure(int v, int v1) {
        int v2 = this.getSizeDimension();
        this.j = (v2 - this.k) / 2;
        this.getImpl().p();
        int v3 = Math.min(View.resolveSize(v2, v), View.resolveSize(v2, v1));
        this.setMeasuredDimension(this.m.left + v3 + this.m.right, v3 + this.m.top + this.m.bottom);
    }

    @Override  // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable0) {
        if(!(parcelable0 instanceof ExtendableSavedState)) {
            super.onRestoreInstanceState(parcelable0);
            return;
        }
        super.onRestoreInstanceState(((ExtendableSavedState)parcelable0).getSuperState());
        Bundle bundle0 = (Bundle)androidx.core.util.l.checkNotNull(((Bundle)((ExtendableSavedState)parcelable0).extendableStates.get("expandableWidgetHelper")));
        this.p.onRestoreInstanceState(bundle0);
    }

    @Override  // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable parcelable0 = super.onSaveInstanceState();
        if(parcelable0 == null) {
            parcelable0 = new Bundle();
        }
        Parcelable parcelable1 = new ExtendableSavedState(parcelable0);
        Bundle bundle0 = this.p.onSaveInstanceState();
        parcelable1.extendableStates.put("expandableWidgetHelper", bundle0);
        return parcelable1;
    }

    @Override  // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent0) {
        if(motionEvent0.getAction() == 0) {
            this.getMeasuredContentRect(this.n);
            int v = this.q.f ? Math.max((this.q.k - this.q.v.getSizeDimension()) / 2, 0) : 0;
            this.n.inset(-v, -v);
            return this.n.contains(((int)motionEvent0.getX()), ((int)motionEvent0.getY())) ? super.onTouchEvent(motionEvent0) : false;
        }
        return super.onTouchEvent(motionEvent0);
    }

    public void removeOnHideAnimationListener(Animator.AnimatorListener animator$AnimatorListener0) {
        this.getImpl().removeOnHideAnimationListener(animator$AnimatorListener0);
    }

    public void removeOnShowAnimationListener(Animator.AnimatorListener animator$AnimatorListener0) {
        ArrayList arrayList0 = this.getImpl().s;
        if(arrayList0 != null) {
            arrayList0.remove(animator$AnimatorListener0);
        }
    }

    public void removeTransformationCallback(P4.k k0) {
        I i0 = this.getImpl();
        x x0 = new x(this, k0);
        ArrayList arrayList0 = i0.u;
        if(arrayList0 != null) {
            arrayList0.remove(x0);
        }
    }

    @Override  // android.view.View
    public void setBackgroundColor(int v) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override  // android.view.View
    public void setBackgroundDrawable(Drawable drawable0) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override  // android.view.View
    public void setBackgroundResource(int v) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override  // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList0) {
        if(this.c != colorStateList0) {
            this.c = colorStateList0;
            I i0 = this.getImpl();
            q5.j j0 = i0.b;
            if(j0 != null) {
                j0.setTintList(colorStateList0);
            }
            e e0 = i0.d;
            if(e0 != null) {
                if(colorStateList0 != null) {
                    e0.m = colorStateList0.getColorForState(e0.getState(), e0.m);
                }
                e0.p = colorStateList0;
                e0.n = true;
                e0.invalidateSelf();
            }
        }
    }

    @Override  // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode porterDuff$Mode0) {
        if(this.d != porterDuff$Mode0) {
            this.d = porterDuff$Mode0;
            q5.j j0 = this.getImpl().b;
            if(j0 != null) {
                j0.setTintMode(porterDuff$Mode0);
            }
        }
    }

    public void setCompatElevation(float f) {
        I i0 = this.getImpl();
        if(i0.h != f) {
            i0.h = f;
            i0.j(f, i0.i, i0.j);
        }
    }

    public void setCompatElevationResource(int v) {
        this.setCompatElevation(this.getResources().getDimension(v));
    }

    public void setCompatHoveredFocusedTranslationZ(float f) {
        I i0 = this.getImpl();
        if(i0.i != f) {
            i0.i = f;
            i0.j(i0.h, f, i0.j);
        }
    }

    public void setCompatHoveredFocusedTranslationZResource(int v) {
        this.setCompatHoveredFocusedTranslationZ(this.getResources().getDimension(v));
    }

    public void setCompatPressedTranslationZ(float f) {
        I i0 = this.getImpl();
        if(i0.j != f) {
            i0.j = f;
            i0.j(i0.h, i0.i, f);
        }
    }

    public void setCompatPressedTranslationZResource(int v) {
        this.setCompatPressedTranslationZ(this.getResources().getDimension(v));
    }

    public void setCustomSize(int v) {
        if(v < 0) {
            throw new IllegalArgumentException("Custom size must be non-negative");
        }
        if(v != this.i) {
            this.i = v;
            this.requestLayout();
        }
    }

    @Override  // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        q5.j j0 = this.getImpl().b;
        if(j0 != null) {
            j0.setElevation(f);
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z) {
        if(z != this.getImpl().f) {
            this.getImpl().f = z;
            this.requestLayout();
        }
    }

    @Override  // h5.a
    public boolean setExpanded(boolean z) {
        return this.p.setExpanded(z);
    }

    @Override  // h5.a
    public void setExpandedComponentIdHint(int v) {
        this.p.setExpandedComponentIdHint(v);
    }

    public void setHideMotionSpec(h h0) {
        this.getImpl().n = h0;
    }

    public void setHideMotionSpecResource(int v) {
        this.setHideMotionSpec(h.createFromResource(this.getContext(), v));
    }

    @Override  // android.widget.ImageView
    public void setImageDrawable(Drawable drawable0) {
        if(this.getDrawable() != drawable0) {
            super.setImageDrawable(drawable0);
            I i0 = this.getImpl();
            float f = i0.p;
            i0.p = f;
            i0.a(i0.A, f);
            i0.v.setImageMatrix(i0.A);
            if(this.e != null) {
                this.e();
            }
        }
    }

    @Override  // android.widget.ImageView
    public void setImageResource(int v) {
        this.o.setImageResource(v);
        this.e();
    }

    public void setMaxImageSize(int v) {
        this.k = v;
        I i0 = this.getImpl();
        if(i0.q != v) {
            i0.q = v;
            float f = i0.p;
            i0.p = f;
            i0.a(i0.A, f);
            i0.v.setImageMatrix(i0.A);
        }
    }

    public void setRippleColor(int v) {
        this.setRippleColor(ColorStateList.valueOf(v));
    }

    public void setRippleColor(ColorStateList colorStateList0) {
        if(this.g != colorStateList0) {
            this.g = colorStateList0;
            this.getImpl().l(this.g);
        }
    }

    @Override  // android.view.View
    public void setScaleX(float f) {
        super.setScaleX(f);
        ArrayList arrayList0 = this.getImpl().u;
        if(arrayList0 != null) {
            for(Object object0: arrayList0) {
                ((x)(((i5.F)object0))).onScaleChanged();
            }
        }
    }

    @Override  // android.view.View
    public void setScaleY(float f) {
        super.setScaleY(f);
        ArrayList arrayList0 = this.getImpl().u;
        if(arrayList0 != null) {
            for(Object object0: arrayList0) {
                ((x)(((i5.F)object0))).onScaleChanged();
            }
        }
    }

    public void setShadowPaddingEnabled(boolean z) {
        I i0 = this.getImpl();
        i0.g = z;
        i0.p();
    }

    @Override  // q5.F
    public void setShapeAppearanceModel(p p0) {
        this.getImpl().m(p0);
    }

    public void setShowMotionSpec(h h0) {
        this.getImpl().m = h0;
    }

    public void setShowMotionSpecResource(int v) {
        this.setShowMotionSpec(h.createFromResource(this.getContext(), v));
    }

    public void setSize(int v) {
        this.i = 0;
        if(v != this.h) {
            this.h = v;
            this.requestLayout();
        }
    }

    @Override  // androidx.core.view.l0
    public void setSupportBackgroundTintList(ColorStateList colorStateList0) {
        this.setBackgroundTintList(colorStateList0);
    }

    @Override  // androidx.core.view.l0
    public void setSupportBackgroundTintMode(PorterDuff.Mode porterDuff$Mode0) {
        this.setBackgroundTintMode(porterDuff$Mode0);
    }

    @Override  // androidx.core.widget.P
    public void setSupportImageTintList(ColorStateList colorStateList0) {
        if(this.e != colorStateList0) {
            this.e = colorStateList0;
            this.e();
        }
    }

    @Override  // androidx.core.widget.P
    public void setSupportImageTintMode(PorterDuff.Mode porterDuff$Mode0) {
        if(this.f != porterDuff$Mode0) {
            this.f = porterDuff$Mode0;
            this.e();
        }
    }

    @Override  // android.view.View
    public void setTranslationX(float f) {
        super.setTranslationX(f);
        this.getImpl().k();
    }

    @Override  // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.getImpl().k();
    }

    @Override  // android.view.View
    public void setTranslationZ(float f) {
        super.setTranslationZ(f);
        this.getImpl().k();
    }

    public void setUseCompatPadding(boolean z) {
        if(this.l != z) {
            this.l = z;
            this.getImpl().h();
        }
    }

    @Override  // com.google.android.material.internal.W
    public void setVisibility(int v) {
        super.setVisibility(v);
    }

    public boolean shouldEnsureMinTouchTargetSize() {
        return this.getImpl().f;
    }

    public void show() {
        this.show(null);
    }

    public void show(v v0) {
        this.f(v0, true);
    }
}

