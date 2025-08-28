package com.google.android.material.sidesheet;

import O0.m;
import O4.k;
import O4.l;
import U4.i;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build.VERSION;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.animation.j0;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.G0;
import androidx.core.view.z;
import androidx.customview.view.AbsSavedState;
import com.bumptech.glide.h;
import java.lang.ref.WeakReference;
import java.util.LinkedHashSet;
import k5.n;
import m5.d;
import q0.c;
import q0.f;
import q5.j;
import q5.p;
import r5.b;
import r5.e;
import r5.g;

public class SideSheetBehavior extends c implements r5.c {
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator CREATOR;
        public final int c;

        static {
            SavedState.CREATOR = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
        }

        public SavedState(Parcel parcel0) {
            this(parcel0, null);
        }

        public SavedState(Parcel parcel0, ClassLoader classLoader0) {
            super(parcel0, classLoader0);
            this.c = parcel0.readInt();
        }

        public SavedState(Parcelable parcelable0, SideSheetBehavior sideSheetBehavior0) {
            super(parcelable0);
            this.c = sideSheetBehavior0.i;
        }

        @Override  // androidx.customview.view.AbsSavedState
        public void writeToParcel(Parcel parcel0, int v) {
            super.writeToParcel(parcel0, v);
            parcel0.writeInt(this.c);
        }
    }

    public static final int A;
    public h b;
    public final j c;
    public final ColorStateList d;
    public final p e;
    public final i f;
    public final float g;
    public boolean h;
    public int i;
    public int j;
    public m k;
    public boolean l;
    public float m;
    public int n;
    public int o;
    public int p;
    public int q;
    public WeakReference r;
    public WeakReference s;
    public int t;
    public VelocityTracker u;
    public n v;
    public int w;
    public final LinkedHashSet x;
    public final g y;
    public static final int z;

    static {
        SideSheetBehavior.z = O4.j.side_sheet_accessibility_pane_title;
        SideSheetBehavior.A = k.Widget_Material3_SideSheet;
    }

    public SideSheetBehavior() {
        super();
        this.f = new i(this);
        this.h = true;
        this.i = 5;
        this.j = 5;
        this.m = 0.1f;
        this.t = -1;
        this.x = new LinkedHashSet();
        this.y = new g(this);
    }

    public SideSheetBehavior(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.f = new i(this);
        this.h = true;
        this.i = 5;
        this.j = 5;
        this.m = 0.1f;
        this.t = -1;
        this.x = new LinkedHashSet();
        this.y = new g(this);
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, l.SideSheetBehavior_Layout);
        if(typedArray0.hasValue(l.SideSheetBehavior_Layout_backgroundTint)) {
            this.d = d.getColorStateList(context0, typedArray0, l.SideSheetBehavior_Layout_backgroundTint);
        }
        if(typedArray0.hasValue(l.SideSheetBehavior_Layout_shapeAppearance)) {
            this.e = p.builder(context0, attributeSet0, 0, SideSheetBehavior.A).build();
        }
        if(typedArray0.hasValue(l.SideSheetBehavior_Layout_coplanarSiblingViewId)) {
            this.setCoplanarSiblingViewId(typedArray0.getResourceId(l.SideSheetBehavior_Layout_coplanarSiblingViewId, -1));
        }
        p p0 = this.e;
        if(p0 != null) {
            j j0 = new j(p0);
            this.c = j0;
            j0.initializeElevationOverlay(context0);
            ColorStateList colorStateList0 = this.d;
            if(colorStateList0 == null) {
                TypedValue typedValue0 = new TypedValue();
                context0.getTheme().resolveAttribute(0x1010031, typedValue0, true);
                this.c.setTint(typedValue0.data);
            }
            else {
                this.c.setFillColor(colorStateList0);
            }
        }
        this.g = typedArray0.getDimension(l.SideSheetBehavior_Layout_android_elevation, -1.0f);
        this.setDraggable(typedArray0.getBoolean(l.SideSheetBehavior_Layout_behavior_draggable, true));
        typedArray0.recycle();
        ViewConfiguration.get(context0).getScaledMaximumFlingVelocity();
    }

    public final void a(int v) {
        if(this.i == v) {
            return;
        }
        this.i = v;
        if(v == 3 || v == 5) {
            this.j = v;
        }
        WeakReference weakReference0 = this.r;
        if(weakReference0 == null) {
            return;
        }
        View view0 = (View)weakReference0.get();
        if(view0 == null) {
            return;
        }
        int v1 = this.i == 5 ? 4 : 0;
        if(view0.getVisibility() != v1) {
            view0.setVisibility(v1);
        }
        for(Object object0: this.x) {
            ((r5.d)object0).onStateChanged(view0, v);
        }
        this.d();
    }

    @Override  // r5.c
    public void addCallback(r5.d d0) {
        this.addCallback(((r5.i)d0));
    }

    public void addCallback(r5.i i0) {
        this.x.add(i0);
    }

    // 去混淆评级： 低(20)
    public final boolean b() {
        return this.k != null && (this.h || this.i == 1);
    }

    public final void c(View view0, int v, boolean z) {
        int v1;
        switch(v) {
            case 3: {
                v1 = this.getExpandedOffset();
                break;
            }
            case 5: {
                v1 = this.b.D();
                break;
            }
            default: {
                throw new IllegalArgumentException("Invalid state to get outer edge offset: " + v);
            }
        }
        m m0 = this.k;
        if(m0 != null) {
            if(!z) {
                if(m0.smoothSlideViewTo(view0, v1, view0.getTop())) {
                    this.a(2);
                    this.f.a(v);
                    return;
                }
            }
            else if(m0.settleCapturedViewAt(v1, view0.getTop())) {
                this.a(2);
                this.f.a(v);
                return;
            }
        }
        this.a(v);
    }

    @Override  // r5.c
    public void cancelBackProgress() {
        n n0 = this.v;
        if(n0 == null) {
            return;
        }
        n0.cancelBackProgress();
    }

    public final void d() {
        WeakReference weakReference0 = this.r;
        if(weakReference0 == null) {
            return;
        }
        View view0 = (View)weakReference0.get();
        if(view0 == null) {
            return;
        }
        G0.removeAccessibilityAction(view0, 0x40000);
        G0.removeAccessibilityAction(view0, 0x100000);
        if(this.i != 5) {
            e e0 = new e(this, 5);
            G0.replaceAccessibilityAction(view0, G0.m.ACTION_DISMISS, null, e0);
        }
        if(this.i != 3) {
            e e1 = new e(this, 3);
            G0.replaceAccessibilityAction(view0, G0.m.ACTION_EXPAND, null, e1);
        }
    }

    public void expand() {
        this.setState(3);
    }

    public static SideSheetBehavior from(View view0) {
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = view0.getLayoutParams();
        if(!(viewGroup$LayoutParams0 instanceof f)) {
            throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
        }
        c c0 = ((f)viewGroup$LayoutParams0).getBehavior();
        if(!(c0 instanceof SideSheetBehavior)) {
            throw new IllegalArgumentException("The view is not associated with SideSheetBehavior");
        }
        return (SideSheetBehavior)c0;
    }

    public View getCoplanarSiblingView() {
        return this.s == null ? null : ((View)this.s.get());
    }

    public int getExpandedOffset() {
        return this.b.B();
    }

    public float getHideFriction() {
        return this.m;
    }

    public int getLastStableState() {
        return this.j;
    }

    @Override  // r5.c
    public int getState() {
        return this.i;
    }

    @Override  // r5.c
    public void handleBackInvoked() {
        n n0 = this.v;
        if(n0 == null) {
            return;
        }
        androidx.activity.d d0 = n0.onHandleBackInvoked();
        int v = 5;
        if(d0 != null && Build.VERSION.SDK_INT >= 34) {
            n n1 = this.v;
            if(this.b != null && this.b.I() != 0) {
                v = 3;
            }
            r5.h h0 = new r5.h(this);
            View view0 = this.getCoplanarSiblingView();
            ValueAnimator.AnimatorUpdateListener valueAnimator$AnimatorUpdateListener0 = null;
            if(view0 != null) {
                ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0 = (ViewGroup.MarginLayoutParams)view0.getLayoutParams();
                if(viewGroup$MarginLayoutParams0 != null) {
                    valueAnimator$AnimatorUpdateListener0 = new r5.f(this, viewGroup$MarginLayoutParams0, this.b.A(viewGroup$MarginLayoutParams0), view0);
                }
            }
            n1.finishBackProgress(d0, v, h0, valueAnimator$AnimatorUpdateListener0);
            return;
        }
        this.setState(5);
    }

    public void hide() {
        this.setState(5);
    }

    public boolean isDraggable() {
        return this.h;
    }

    @Override  // q0.c
    public void onAttachedToLayoutParams(f f0) {
        super.onAttachedToLayoutParams(f0);
        this.r = null;
        this.k = null;
        this.v = null;
    }

    @Override  // q0.c
    public void onDetachedFromLayoutParams() {
        super.onDetachedFromLayoutParams();
        this.r = null;
        this.k = null;
        this.v = null;
    }

    @Override  // q0.c
    public boolean onInterceptTouchEvent(CoordinatorLayout coordinatorLayout0, View view0, MotionEvent motionEvent0) {
        if((view0.isShown() || G0.getAccessibilityPaneTitle(view0) != null) && this.h) {
            int v = motionEvent0.getActionMasked();
            if(v == 0) {
                VelocityTracker velocityTracker0 = this.u;
                if(velocityTracker0 != null) {
                    velocityTracker0.recycle();
                    this.u = null;
                }
            }
            if(this.u == null) {
                this.u = VelocityTracker.obtain();
            }
            this.u.addMovement(motionEvent0);
            switch(v) {
                case 0: {
                    this.w = (int)motionEvent0.getX();
                    return !this.l && (this.k != null && this.k.shouldInterceptTouchEvent(motionEvent0));
                label_14:
                    if(v == 3) {
                        goto label_15;
                    }
                    break;
                }
                case 1: {
                label_15:
                    if(this.l) {
                        this.l = false;
                        return false;
                    }
                    break;
                }
                default: {
                    goto label_14;
                }
            }
            return !this.l && (this.k != null && this.k.shouldInterceptTouchEvent(motionEvent0));
        }
        this.l = true;
        return false;
    }

    @Override  // q0.c
    public boolean onLayoutChild(CoordinatorLayout coordinatorLayout0, View view0, int v) {
        if(G0.getFitsSystemWindows(coordinatorLayout0) && !G0.getFitsSystemWindows(view0)) {
            view0.setFitsSystemWindows(true);
        }
        int v1 = 0;
        if(this.r == null) {
            this.r = new WeakReference(view0);
            this.v = new n(view0);
            j j0 = this.c;
            if(j0 == null) {
                ColorStateList colorStateList0 = this.d;
                if(colorStateList0 != null) {
                    G0.setBackgroundTintList(view0, colorStateList0);
                }
            }
            else {
                G0.setBackground(view0, j0);
                float f = this.g == -1.0f ? G0.getElevation(view0) : this.g;
                this.c.setElevation(f);
            }
            int v2 = this.i == 5 ? 4 : 0;
            if(view0.getVisibility() != v2) {
                view0.setVisibility(v2);
            }
            this.d();
            if(G0.getImportantForAccessibility(view0) == 0) {
                G0.setImportantForAccessibility(view0, 1);
            }
            if(G0.getAccessibilityPaneTitle(view0) == null) {
                G0.setAccessibilityPaneTitle(view0, view0.getResources().getString(SideSheetBehavior.z));
            }
        }
        int v3 = z.getAbsoluteGravity(((f)view0.getLayoutParams()).gravity, v) == 3 ? 1 : 0;
        if(this.b == null || this.b.I() != v3) {
            p p0 = this.e;
            f f1 = null;
            if(v3 == 0) {
                this.b = new b(this);
                if(p0 != null) {
                    WeakReference weakReference0 = this.r;
                    if(weakReference0 != null) {
                        View view1 = (View)weakReference0.get();
                        if(view1 != null && view1.getLayoutParams() instanceof f) {
                            f1 = (f)view1.getLayoutParams();
                        }
                    }
                    if(f1 == null || f1.rightMargin <= 0) {
                        q5.n n0 = p0.toBuilder();
                        n0.setTopRightCornerSize(0.0f).setBottomRightCornerSize(0.0f);
                        p p1 = n0.build();
                        j j1 = this.c;
                        if(j1 != null) {
                            j1.setShapeAppearanceModel(p1);
                        }
                    }
                }
            }
            else {
                this.b = new r5.a(this);
                if(p0 != null) {
                    WeakReference weakReference1 = this.r;
                    if(weakReference1 != null) {
                        View view2 = (View)weakReference1.get();
                        if(view2 != null && view2.getLayoutParams() instanceof f) {
                            f1 = (f)view2.getLayoutParams();
                        }
                    }
                    if(f1 == null || f1.leftMargin <= 0) {
                        q5.n n1 = p0.toBuilder();
                        n1.setTopLeftCornerSize(0.0f).setBottomLeftCornerSize(0.0f);
                        p p2 = n1.build();
                        j j2 = this.c;
                        if(j2 != null) {
                            j2.setShapeAppearanceModel(p2);
                        }
                    }
                }
            }
        }
        if(this.k == null) {
            this.k = m.create(coordinatorLayout0, this.y);
        }
        int v4 = this.b.G(view0);
        coordinatorLayout0.onLayoutChild(view0, v);
        this.o = coordinatorLayout0.getWidth();
        this.p = this.b.getParentInnerEdge(coordinatorLayout0);
        this.n = view0.getWidth();
        ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0 = (ViewGroup.MarginLayoutParams)view0.getLayoutParams();
        this.q = viewGroup$MarginLayoutParams0 == null ? 0 : this.b.e(viewGroup$MarginLayoutParams0);
        int v5 = this.i;
        if(v5 == 1) {
            v1 = v4 - this.b.G(view0);
        }
        else {
            switch(v5) {
                case 2: {
                    v1 = v4 - this.b.G(view0);
                    break;
                }
                case 3: {
                    break;
                }
                case 5: {
                    v1 = this.b.D();
                    break;
                }
                default: {
                    throw new IllegalStateException("Unexpected value: " + this.i);
                }
            }
        }
        G0.offsetLeftAndRight(view0, v1);
        if(this.s == null) {
            int v6 = this.t;
            if(v6 != -1) {
                View view3 = coordinatorLayout0.findViewById(v6);
                if(view3 != null) {
                    this.s = new WeakReference(view3);
                }
            }
        }
        for(Object object0: this.x) {
            r5.d d0 = (r5.d)object0;
            if(d0 instanceof r5.i) {
                ((r5.i)d0).getClass();
            }
        }
        return true;
    }

    @Override  // q0.c
    public boolean onMeasureChild(CoordinatorLayout coordinatorLayout0, View view0, int v, int v1, int v2, int v3) {
        ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0 = (ViewGroup.MarginLayoutParams)view0.getLayoutParams();
        int v4 = coordinatorLayout0.getPaddingLeft();
        int v5 = ViewGroup.getChildMeasureSpec(v, coordinatorLayout0.getPaddingRight() + v4 + viewGroup$MarginLayoutParams0.leftMargin + viewGroup$MarginLayoutParams0.rightMargin + v1, viewGroup$MarginLayoutParams0.width);
        int v6 = coordinatorLayout0.getPaddingTop();
        view0.measure(v5, ViewGroup.getChildMeasureSpec(v2, coordinatorLayout0.getPaddingBottom() + v6 + viewGroup$MarginLayoutParams0.topMargin + viewGroup$MarginLayoutParams0.bottomMargin + v3, viewGroup$MarginLayoutParams0.height));
        return true;
    }

    @Override  // q0.c
    public void onRestoreInstanceState(CoordinatorLayout coordinatorLayout0, View view0, Parcelable parcelable0) {
        if(((SavedState)parcelable0).getSuperState() != null) {
            super.onRestoreInstanceState(coordinatorLayout0, view0, ((SavedState)parcelable0).getSuperState());
        }
        int v = ((SavedState)parcelable0).c;
        if(v == 1 || v == 2) {
            v = 5;
        }
        this.i = v;
        this.j = v;
    }

    @Override  // q0.c
    public Parcelable onSaveInstanceState(CoordinatorLayout coordinatorLayout0, View view0) {
        return new SavedState(super.onSaveInstanceState(coordinatorLayout0, view0), this);
    }

    @Override  // q0.c
    public boolean onTouchEvent(CoordinatorLayout coordinatorLayout0, View view0, MotionEvent motionEvent0) {
        if(!view0.isShown()) {
            return false;
        }
        int v = motionEvent0.getActionMasked();
        if(this.i == 1 && v == 0) {
            return true;
        }
        if(this.b()) {
            this.k.processTouchEvent(motionEvent0);
        }
        if(v == 0) {
            VelocityTracker velocityTracker0 = this.u;
            if(velocityTracker0 != null) {
                velocityTracker0.recycle();
                this.u = null;
            }
        }
        if(this.u == null) {
            this.u = VelocityTracker.obtain();
        }
        this.u.addMovement(motionEvent0);
        if(this.b() && v == 2 && !this.l && this.b() && Math.abs(((float)this.w) - motionEvent0.getX()) > ((float)this.k.getTouchSlop())) {
            this.k.captureChildView(view0, motionEvent0.getPointerId(motionEvent0.getActionIndex()));
        }
        return !this.l;
    }

    @Override  // r5.c
    public void removeCallback(r5.d d0) {
        this.removeCallback(((r5.i)d0));
    }

    public void removeCallback(r5.i i0) {
        this.x.remove(i0);
    }

    public void setCoplanarSiblingView(View view0) {
        this.t = -1;
        if(view0 == null) {
            WeakReference weakReference0 = this.s;
            if(weakReference0 != null) {
                weakReference0.clear();
            }
            this.s = null;
            return;
        }
        this.s = new WeakReference(view0);
        WeakReference weakReference1 = this.r;
        if(weakReference1 != null) {
            View view1 = (View)weakReference1.get();
            if(G0.isLaidOut(view1)) {
                view1.requestLayout();
            }
        }
    }

    public void setCoplanarSiblingViewId(int v) {
        this.t = v;
        WeakReference weakReference0 = this.s;
        if(weakReference0 != null) {
            weakReference0.clear();
        }
        this.s = null;
        WeakReference weakReference1 = this.r;
        if(weakReference1 != null) {
            View view0 = (View)weakReference1.get();
            if(v != -1 && G0.isLaidOut(view0)) {
                view0.requestLayout();
            }
        }
    }

    public void setDraggable(boolean z) {
        this.h = z;
    }

    public void setHideFriction(float f) {
        this.m = f;
    }

    @Override  // r5.c
    public void setState(int v) {
        if(v == 1 || v == 2) {
            throw new IllegalArgumentException(j0.r(new StringBuilder("STATE_"), (v == 1 ? "DRAGGING" : "SETTLING"), " should not be set externally."));
        }
        if(this.r != null && this.r.get() != null) {
            View view0 = (View)this.r.get();
            Bd.f f0 = new Bd.f(this, v, 6);
            ViewParent viewParent0 = view0.getParent();
            if(viewParent0 != null && viewParent0.isLayoutRequested() && G0.isAttachedToWindow(view0)) {
                view0.post(f0);
                return;
            }
            f0.run();
            return;
        }
        this.a(v);
    }

    public boolean shouldSkipSmoothAnimation() [...] // Inlined contents

    @Override  // r5.c
    public void startBackProgress(androidx.activity.d d0) {
        n n0 = this.v;
        if(n0 == null) {
            return;
        }
        n0.startBackProgress(d0);
    }

    @Override  // r5.c
    public void updateBackProgress(androidx.activity.d d0) {
        int v = 5;
        n n0 = this.v;
        if(n0 == null) {
            return;
        }
        if(this.b != null && this.b.I() != 0) {
            v = 3;
        }
        n0.updateBackProgress(d0, v);
        if(this.r != null && this.r.get() != null) {
            View view0 = (View)this.r.get();
            View view1 = this.getCoplanarSiblingView();
            if(view1 != null) {
                ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0 = (ViewGroup.MarginLayoutParams)view1.getLayoutParams();
                if(viewGroup$MarginLayoutParams0 != null) {
                    float f = (float)this.n;
                    float f1 = view0.getScaleX();
                    this.b.g0(viewGroup$MarginLayoutParams0, ((int)(f1 * f + ((float)this.q))));
                    view1.requestLayout();
                }
            }
        }
    }
}

