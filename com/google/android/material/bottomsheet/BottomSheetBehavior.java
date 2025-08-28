package com.google.android.material.bottomsheet;

import O0.m;
import O4.d;
import O4.k;
import O4.l;
import U4.e;
import U4.g;
import U4.i;
import U4.s;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build.VERSION;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.RoundedCorner;
import android.view.VelocityTracker;
import android.view.View.MeasureSpec;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import androidx.compose.animation.j0;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.G0;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.internal.V;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import k5.b;
import k5.j;
import q0.c;
import q0.f;
import q5.p;

public class BottomSheetBehavior extends c implements b {
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator CREATOR;
        public final int c;
        public final int d;
        public final boolean e;
        public final boolean f;
        public final boolean g;

        static {
            SavedState.CREATOR = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
        }

        public SavedState(Parcel parcel0) {
            this(parcel0, null);
        }

        public SavedState(Parcel parcel0, ClassLoader classLoader0) {
            super(parcel0, classLoader0);
            this.c = parcel0.readInt();
            this.d = parcel0.readInt();
            boolean z = false;
            this.e = parcel0.readInt() == 1;
            this.f = parcel0.readInt() == 1;
            if(parcel0.readInt() == 1) {
                z = true;
            }
            this.g = z;
        }

        @Deprecated
        public SavedState(Parcelable parcelable0, int v) {
            super(parcelable0);
            this.c = v;
        }

        public SavedState(Parcelable parcelable0, BottomSheetBehavior bottomSheetBehavior0) {
            super(parcelable0);
            this.c = bottomSheetBehavior0.N;
            this.d = bottomSheetBehavior0.g;
            this.e = bottomSheetBehavior0.c;
            this.f = bottomSheetBehavior0.K;
            this.g = bottomSheetBehavior0.L;
        }

        @Override  // androidx.customview.view.AbsSavedState
        public void writeToParcel(Parcel parcel0, int v) {
            super.writeToParcel(parcel0, v);
            parcel0.writeInt(this.c);
            parcel0.writeInt(this.d);
            parcel0.writeInt(((int)this.e));
            parcel0.writeInt(((int)this.f));
            parcel0.writeInt(((int)this.g));
        }
    }

    public final p A;
    public boolean B;
    public final i C;
    public ValueAnimator D;
    public int E;
    public int F;
    public int G;
    public float H;
    public int I;
    public final float J;
    public boolean K;
    public boolean L;
    public boolean M;
    public int N;
    public int O;
    public m P;
    public static final int PEEK_HEIGHT_AUTO = -1;
    public boolean Q;
    public int R;
    public boolean S;
    public static final int SAVE_ALL = -1;
    public static final int SAVE_FIT_TO_CONTENTS = 2;
    public static final int SAVE_HIDEABLE = 4;
    public static final int SAVE_NONE = 0;
    public static final int SAVE_PEEK_HEIGHT = 1;
    public static final int SAVE_SKIP_COLLAPSED = 8;
    public static final int STATE_COLLAPSED = 4;
    public static final int STATE_DRAGGING = 1;
    public static final int STATE_EXPANDED = 3;
    public static final int STATE_HALF_EXPANDED = 6;
    public static final int STATE_HIDDEN = 5;
    public static final int STATE_SETTLING = 2;
    public float T;
    public int U;
    public int V;
    public int W;
    public WeakReference X;
    public WeakReference Y;
    public final ArrayList Z;
    public VelocityTracker a0;
    public int b;
    public j b0;
    public boolean c;
    public int c0;
    public boolean d;
    public int d0;
    public final float e;
    public boolean e0;
    public int f;
    public HashMap f0;
    public int g;
    public final SparseIntArray g0;
    public boolean h;
    public final e h0;
    public int i;
    public static final int i0;
    public final int j;
    public final q5.j k;
    public final ColorStateList l;
    public int m;
    public int n;
    public int o;
    public boolean p;
    public final boolean q;
    public final boolean r;
    public final boolean s;
    public final boolean t;
    public final boolean u;
    public final boolean v;
    public final boolean w;
    public int x;
    public int y;
    public boolean z;

    static {
        BottomSheetBehavior.i0 = k.Widget_Design_BottomSheet_Modal;
    }

    public BottomSheetBehavior() {
        super();
        this.b = 0;
        this.c = true;
        this.d = false;
        this.m = -1;
        this.n = -1;
        this.C = new i(this);
        this.H = 0.5f;
        this.J = -1.0f;
        this.M = true;
        this.N = 4;
        this.O = 4;
        this.T = 0.1f;
        this.Z = new ArrayList();
        this.d0 = -1;
        this.g0 = new SparseIntArray();
        this.h0 = new e(this);
    }

    public BottomSheetBehavior(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.b = 0;
        this.c = true;
        this.d = false;
        this.m = -1;
        this.n = -1;
        this.C = new i(this);
        this.H = 0.5f;
        this.J = -1.0f;
        this.M = true;
        this.N = 4;
        this.O = 4;
        this.T = 0.1f;
        this.Z = new ArrayList();
        this.d0 = -1;
        this.g0 = new SparseIntArray();
        this.h0 = new e(this);
        this.j = context0.getResources().getDimensionPixelSize(d.mtrl_min_touch_target_size);
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, l.BottomSheetBehavior_Layout);
        if(typedArray0.hasValue(l.BottomSheetBehavior_Layout_backgroundTint)) {
            this.l = m5.d.getColorStateList(context0, typedArray0, l.BottomSheetBehavior_Layout_backgroundTint);
        }
        if(typedArray0.hasValue(l.BottomSheetBehavior_Layout_shapeAppearance)) {
            this.A = p.builder(context0, attributeSet0, O4.b.bottomSheetStyle, BottomSheetBehavior.i0).build();
        }
        p p0 = this.A;
        if(p0 != null) {
            q5.j j0 = new q5.j(p0);
            this.k = j0;
            j0.initializeElevationOverlay(context0);
            ColorStateList colorStateList0 = this.l;
            if(colorStateList0 == null) {
                TypedValue typedValue0 = new TypedValue();
                context0.getTheme().resolveAttribute(0x1010031, typedValue0, true);
                this.k.setTint(typedValue0.data);
            }
            else {
                this.k.setFillColor(colorStateList0);
            }
        }
        ValueAnimator valueAnimator0 = ValueAnimator.ofFloat(new float[]{this.b(), 1.0f});
        this.D = valueAnimator0;
        valueAnimator0.setDuration(500L);
        this.D.addUpdateListener(new U4.c(this));
        this.J = typedArray0.getDimension(l.BottomSheetBehavior_Layout_android_elevation, -1.0f);
        if(typedArray0.hasValue(l.BottomSheetBehavior_Layout_android_maxWidth)) {
            this.setMaxWidth(typedArray0.getDimensionPixelSize(l.BottomSheetBehavior_Layout_android_maxWidth, -1));
        }
        if(typedArray0.hasValue(l.BottomSheetBehavior_Layout_android_maxHeight)) {
            this.setMaxHeight(typedArray0.getDimensionPixelSize(l.BottomSheetBehavior_Layout_android_maxHeight, -1));
        }
        TypedValue typedValue1 = typedArray0.peekValue(l.BottomSheetBehavior_Layout_behavior_peekHeight);
        if(typedValue1 == null || typedValue1.data != -1) {
            this.setPeekHeight(typedArray0.getDimensionPixelSize(l.BottomSheetBehavior_Layout_behavior_peekHeight, -1));
        }
        else {
            this.setPeekHeight(-1);
        }
        this.setHideable(typedArray0.getBoolean(l.BottomSheetBehavior_Layout_behavior_hideable, false));
        this.setGestureInsetBottomIgnored(typedArray0.getBoolean(l.BottomSheetBehavior_Layout_gestureInsetBottomIgnored, false));
        this.setFitToContents(typedArray0.getBoolean(l.BottomSheetBehavior_Layout_behavior_fitToContents, true));
        this.setSkipCollapsed(typedArray0.getBoolean(l.BottomSheetBehavior_Layout_behavior_skipCollapsed, false));
        this.setDraggable(typedArray0.getBoolean(l.BottomSheetBehavior_Layout_behavior_draggable, true));
        this.setSaveFlags(typedArray0.getInt(l.BottomSheetBehavior_Layout_behavior_saveFlags, 0));
        this.setHalfExpandedRatio(typedArray0.getFloat(l.BottomSheetBehavior_Layout_behavior_halfExpandedRatio, 0.5f));
        TypedValue typedValue2 = typedArray0.peekValue(l.BottomSheetBehavior_Layout_behavior_expandedOffset);
        if(typedValue2 == null || typedValue2.type != 16) {
            this.setExpandedOffset(typedArray0.getDimensionPixelOffset(l.BottomSheetBehavior_Layout_behavior_expandedOffset, 0));
        }
        else {
            this.setExpandedOffset(typedValue2.data);
        }
        this.setSignificantVelocityThreshold(typedArray0.getInt(l.BottomSheetBehavior_Layout_behavior_significantVelocityThreshold, 500));
        this.q = typedArray0.getBoolean(l.BottomSheetBehavior_Layout_paddingBottomSystemWindowInsets, false);
        this.r = typedArray0.getBoolean(l.BottomSheetBehavior_Layout_paddingLeftSystemWindowInsets, false);
        this.s = typedArray0.getBoolean(l.BottomSheetBehavior_Layout_paddingRightSystemWindowInsets, false);
        this.t = typedArray0.getBoolean(l.BottomSheetBehavior_Layout_paddingTopSystemWindowInsets, true);
        this.u = typedArray0.getBoolean(l.BottomSheetBehavior_Layout_marginLeftSystemWindowInsets, false);
        this.v = typedArray0.getBoolean(l.BottomSheetBehavior_Layout_marginRightSystemWindowInsets, false);
        this.w = typedArray0.getBoolean(l.BottomSheetBehavior_Layout_marginTopSystemWindowInsets, false);
        this.z = typedArray0.getBoolean(l.BottomSheetBehavior_Layout_shouldRemoveExpandedCorners, true);
        typedArray0.recycle();
        this.e = (float)ViewConfiguration.get(context0).getScaledMaximumFlingVelocity();
    }

    public final void a() {
        int v = this.c();
        if(this.c) {
            this.I = Math.max(this.W - v, this.F);
            return;
        }
        this.I = this.W - v;
    }

    public void addBottomSheetCallback(g g0) {
        ArrayList arrayList0 = this.Z;
        if(!arrayList0.contains(g0)) {
            arrayList0.add(g0);
        }
    }

    public final float b() {
        float f3;
        float f = 0.0f;
        if(this.k != null && (this.X != null && this.X.get() != null && Build.VERSION.SDK_INT >= 0x1F)) {
            View view0 = (View)this.X.get();
            if(this.i()) {
                WindowInsets windowInsets0 = view0.getRootWindowInsets();
                if(windowInsets0 != null) {
                    float f1 = this.k.getTopLeftCornerResolvedSize();
                    RoundedCorner roundedCorner0 = T1.a.i(windowInsets0);
                    if(roundedCorner0 == null) {
                        f3 = 0.0f;
                    }
                    else {
                        float f2 = (float)roundedCorner0.getRadius();
                        f3 = f2 <= 0.0f || f1 <= 0.0f ? 0.0f : f2 / f1;
                    }
                    float f4 = this.k.getTopRightCornerResolvedSize();
                    RoundedCorner roundedCorner1 = T1.a.C(windowInsets0);
                    if(roundedCorner1 != null) {
                        float f5 = (float)roundedCorner1.getRadius();
                        if(f5 > 0.0f && f4 > 0.0f) {
                            f = f5 / f4;
                        }
                    }
                    return Math.max(f3, f);
                }
            }
        }
        return 0.0f;
    }

    public final int c() {
        if(this.h) {
            return Math.min(Math.max(this.i, this.W - this.V * 9 / 16), this.U) + this.x;
        }
        if(!this.p && !this.q) {
            return this.o <= 0 ? this.g + this.x : Math.max(this.g, this.o + this.j);
        }
        return this.g + this.x;
    }

    public float calculateSlideOffset() {
        return this.X == null || this.X.get() == null ? -1.0f : this.d(((View)this.X.get()).getTop());
    }

    @Override  // k5.b
    public void cancelBackProgress() {
        j j0 = this.b0;
        if(j0 == null) {
            return;
        }
        j0.cancelBackProgress();
    }

    public final float d(int v) {
        return v > this.I || this.I == this.getExpandedOffset() ? ((float)(this.I - v)) / ((float)(this.W - this.I)) : ((float)(this.I - v)) / ((float)(this.I - this.getExpandedOffset()));
    }

    public void disableShapeAnimations() {
        this.D = null;
    }

    public final void e(int v) {
        View view0 = (View)this.X.get();
        if(view0 != null) {
            ArrayList arrayList0 = this.Z;
            if(!arrayList0.isEmpty()) {
                float f = this.d(v);
                for(int v1 = 0; v1 < arrayList0.size(); ++v1) {
                    ((g)arrayList0.get(v1)).onSlide(view0, f);
                }
            }
        }
    }

    public static View f(View view0) {
        if(view0.getVisibility() != 0) {
            return null;
        }
        if(G0.isNestedScrollingEnabled(view0)) {
            return view0;
        }
        if(view0 instanceof ViewGroup) {
            int v = ((ViewGroup)view0).getChildCount();
            for(int v1 = 0; v1 < v; ++v1) {
                View view1 = BottomSheetBehavior.f(((ViewGroup)view0).getChildAt(v1));
                if(view1 != null) {
                    return view1;
                }
            }
        }
        return null;
    }

    public static BottomSheetBehavior from(View view0) {
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = view0.getLayoutParams();
        if(!(viewGroup$LayoutParams0 instanceof f)) {
            throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
        }
        c c0 = ((f)viewGroup$LayoutParams0).getBehavior();
        if(!(c0 instanceof BottomSheetBehavior)) {
            throw new IllegalArgumentException("The view is not associated with BottomSheetBehavior");
        }
        return (BottomSheetBehavior)c0;
    }

    public static int g(int v, int v1, int v2, int v3) {
        int v4 = ViewGroup.getChildMeasureSpec(v, v1, v3);
        if(v2 == -1) {
            return v4;
        }
        int v5 = View.MeasureSpec.getMode(v4);
        int v6 = View.MeasureSpec.getSize(v4);
        if(v5 != 0x40000000) {
            if(v6 != 0) {
                v2 = Math.min(v6, v2);
            }
            return View.MeasureSpec.makeMeasureSpec(v2, 0x80000000);
        }
        return View.MeasureSpec.makeMeasureSpec(Math.min(v6, v2), 0x40000000);
    }

    public int getExpandedOffset() {
        if(this.c) {
            return this.F;
        }
        return this.t ? Math.max(this.E, 0) : Math.max(this.E, this.y);
    }

    public float getHalfExpandedRatio() {
        return this.H;
    }

    public float getHideFriction() {
        return this.T;
    }

    public int getLastStableState() {
        return this.O;
    }

    public int getMaxHeight() {
        return this.n;
    }

    public int getMaxWidth() {
        return this.m;
    }

    // 去混淆评级： 低(20)
    public int getPeekHeight() {
        return this.h ? -1 : this.g;
    }

    public int getSaveFlags() {
        return this.b;
    }

    public int getSignificantVelocityThreshold() {
        return this.f;
    }

    public boolean getSkipCollapsed() {
        return this.L;
    }

    public int getState() {
        return this.N;
    }

    public final int h(int v) {
        switch(v) {
            case 3: {
                return this.getExpandedOffset();
            }
            case 4: {
                return this.I;
            }
            case 5: {
                return this.W;
            }
            case 6: {
                return this.G;
            }
            default: {
                throw new IllegalArgumentException("Invalid state to get top offset: " + v);
            }
        }
    }

    @Override  // k5.b
    public void handleBackInvoked() {
        j j0 = this.b0;
        if(j0 == null) {
            return;
        }
        androidx.activity.d d0 = j0.onHandleBackInvoked();
        int v = 4;
        if(d0 != null && Build.VERSION.SDK_INT >= 34) {
            if(this.K) {
                this.b0.finishBackProgressNotPersistent(d0, new U4.b(this));
                return;
            }
            this.b0.finishBackProgressPersistent(d0, null);
            this.setState(4);
            return;
        }
        if(this.K) {
            v = 5;
        }
        this.setState(v);
    }

    public final boolean i() {
        if(this.X != null && this.X.get() != null) {
            int[] arr_v = new int[2];
            ((View)this.X.get()).getLocationOnScreen(arr_v);
            return arr_v[1] == 0;
        }
        return false;
    }

    public boolean isDraggable() {
        return this.M;
    }

    public boolean isFitToContents() {
        return this.c;
    }

    public boolean isGestureInsetBottomIgnored() {
        return this.p;
    }

    public boolean isHideable() {
        return this.K;
    }

    public boolean isHideableWhenDragging() [...] // Inlined contents

    public boolean isNestedScrollingCheckEnabled() [...] // Inlined contents

    public boolean isShouldRemoveExpandedCorners() {
        return this.z;
    }

    public final void j(int v) {
        if(this.N == v) {
            return;
        }
        this.N = v;
        if(v == 3 || v == 4 || v == 6 || this.K && v == 5) {
            this.O = v;
        }
        WeakReference weakReference0 = this.X;
        if(weakReference0 == null) {
            return;
        }
        View view0 = (View)weakReference0.get();
        if(view0 == null) {
            return;
        }
        if(v == 3) {
            this.o(true);
        }
        else if(v == 4 || v == 5 || v == 6) {
            this.o(false);
        }
        this.n(v, true);
        for(int v1 = 0; true; ++v1) {
            ArrayList arrayList0 = this.Z;
            if(v1 >= arrayList0.size()) {
                break;
            }
            ((g)arrayList0.get(v1)).onStateChanged(view0, v);
        }
        this.m();
    }

    public final boolean k(View view0, float f) {
        if(this.L) {
            return true;
        }
        if(view0.getTop() < this.I) {
            return false;
        }
        int v = this.c();
        float f1 = (float)view0.getTop();
        return Math.abs(f * this.T + f1 - ((float)this.I)) / ((float)v) > 0.5f;
    }

    public final void l(View view0, int v, boolean z) {
        int v1 = this.h(v);
        m m0 = this.P;
        if(m0 != null) {
            if(!z) {
                if(m0.smoothSlideViewTo(view0, view0.getLeft(), v1)) {
                    this.j(2);
                    this.n(v, true);
                    this.C.a(v);
                    return;
                }
            }
            else if(m0.settleCapturedViewAt(view0.getLeft(), v1)) {
                this.j(2);
                this.n(v, true);
                this.C.a(v);
                return;
            }
        }
        this.j(v);
    }

    public final void m() {
        WeakReference weakReference0 = this.X;
        if(weakReference0 != null) {
            View view0 = (View)weakReference0.get();
            if(view0 != null) {
                G0.removeAccessibilityAction(view0, 0x80000);
                G0.removeAccessibilityAction(view0, 0x40000);
                G0.removeAccessibilityAction(view0, 0x100000);
                SparseIntArray sparseIntArray0 = this.g0;
                int v = sparseIntArray0.get(0, -1);
                if(v != -1) {
                    G0.removeAccessibilityAction(view0, v);
                    sparseIntArray0.delete(0);
                }
                int v1 = 6;
                if(!this.c && this.N != 6) {
                    int v2 = O4.j.bottomsheet_action_expand_halfway;
                    sparseIntArray0.put(0, G0.addAccessibilityAction(view0, view0.getResources().getString(v2), new U4.f(this, 6)));
                }
                if(this.K && this.N != 5) {
                    U4.f f0 = new U4.f(this, 5);
                    G0.replaceAccessibilityAction(view0, G0.m.ACTION_DISMISS, null, f0);
                }
                switch(this.N) {
                    case 3: {
                        if(this.c) {
                            v1 = 4;
                        }
                        U4.f f4 = new U4.f(this, v1);
                        G0.replaceAccessibilityAction(view0, G0.m.ACTION_COLLAPSE, null, f4);
                        break;
                    }
                    case 4: {
                        if(this.c) {
                            v1 = 3;
                        }
                        U4.f f1 = new U4.f(this, v1);
                        G0.replaceAccessibilityAction(view0, G0.m.ACTION_EXPAND, null, f1);
                        return;
                    }
                    case 6: {
                        U4.f f2 = new U4.f(this, 4);
                        G0.replaceAccessibilityAction(view0, G0.m.ACTION_COLLAPSE, null, f2);
                        U4.f f3 = new U4.f(this, 3);
                        G0.replaceAccessibilityAction(view0, G0.m.ACTION_EXPAND, null, f3);
                    }
                }
            }
        }
    }

    public final void n(int v, boolean z) {
        q5.j j0 = this.k;
        if(v == 2) {
            return;
        }
        boolean z1 = this.N == 3 && (this.z || this.i());
        if(this.B != z1 && j0 != null) {
            this.B = z1;
            float f = 1.0f;
            if(z) {
                ValueAnimator valueAnimator0 = this.D;
                if(valueAnimator0 != null) {
                    if(valueAnimator0.isRunning()) {
                        this.D.reverse();
                        return;
                    }
                    float f1 = j0.getInterpolation();
                    if(z1) {
                        f = this.b();
                    }
                    this.D.setFloatValues(new float[]{f1, f});
                    this.D.start();
                    return;
                }
            }
            if(this.D != null && this.D.isRunning()) {
                this.D.cancel();
            }
            if(this.B) {
                f = this.b();
            }
            j0.setInterpolation(f);
        }
    }

    public final void o(boolean z) {
        WeakReference weakReference0 = this.X;
        if(weakReference0 == null) {
            return;
        }
        ViewParent viewParent0 = ((View)weakReference0.get()).getParent();
        if(!(viewParent0 instanceof CoordinatorLayout)) {
            return;
        }
        int v = ((CoordinatorLayout)viewParent0).getChildCount();
        if(z) {
            if(this.f0 == null) {
                this.f0 = new HashMap(v);
                goto label_12;
            }
            return;
        }
    label_12:
        for(int v1 = 0; v1 < v; ++v1) {
            View view0 = ((CoordinatorLayout)viewParent0).getChildAt(v1);
            if(view0 != this.X.get()) {
                if(z) {
                    this.f0.put(view0, view0.getImportantForAccessibility());
                    if(this.d) {
                        G0.setImportantForAccessibility(view0, 4);
                    }
                }
                else if(this.d && (this.f0 != null && this.f0.containsKey(view0))) {
                    G0.setImportantForAccessibility(view0, ((int)(((Integer)this.f0.get(view0)))));
                }
            }
        }
        if(!z) {
            this.f0 = null;
            return;
        }
        if(this.d) {
            ((View)this.X.get()).sendAccessibilityEvent(8);
        }
    }

    @Override  // q0.c
    public void onAttachedToLayoutParams(f f0) {
        super.onAttachedToLayoutParams(f0);
        this.X = null;
        this.P = null;
        this.b0 = null;
    }

    @Override  // q0.c
    public void onDetachedFromLayoutParams() {
        super.onDetachedFromLayoutParams();
        this.X = null;
        this.P = null;
        this.b0 = null;
    }

    @Override  // q0.c
    public boolean onInterceptTouchEvent(CoordinatorLayout coordinatorLayout0, View view0, MotionEvent motionEvent0) {
        if(view0.isShown() && this.M) {
            int v = motionEvent0.getActionMasked();
            View view1 = null;
            if(v == 0) {
                this.c0 = -1;
                this.d0 = -1;
                VelocityTracker velocityTracker0 = this.a0;
                if(velocityTracker0 != null) {
                    velocityTracker0.recycle();
                    this.a0 = null;
                }
            }
            if(this.a0 == null) {
                this.a0 = VelocityTracker.obtain();
            }
            this.a0.addMovement(motionEvent0);
            switch(v) {
                case 0: {
                    int v1 = (int)motionEvent0.getX();
                    this.d0 = (int)motionEvent0.getY();
                    if(this.N != 2) {
                        View view2 = this.Y == null ? null : ((View)this.Y.get());
                        if(view2 != null && coordinatorLayout0.isPointInChildBounds(view2, v1, this.d0)) {
                            this.c0 = motionEvent0.getPointerId(motionEvent0.getActionIndex());
                            this.e0 = true;
                        }
                    }
                    this.Q = this.c0 == -1 && !coordinatorLayout0.isPointInChildBounds(view0, v1, this.d0);
                    break;
                }
                case 1: {
                label_25:
                    this.e0 = false;
                    this.c0 = -1;
                    if(this.Q) {
                        this.Q = false;
                        return false;
                    }
                    break;
                }
                default: {
                    if(v == 3) {
                        goto label_25;
                    }
                }
            }
            if(!this.Q && (this.P != null && this.P.shouldInterceptTouchEvent(motionEvent0))) {
                return true;
            }
            WeakReference weakReference0 = this.Y;
            if(weakReference0 != null) {
                view1 = (View)weakReference0.get();
            }
            return v == 2 && view1 != null && !this.Q && this.N != 1 && !coordinatorLayout0.isPointInChildBounds(view1, ((int)motionEvent0.getX()), ((int)motionEvent0.getY())) && this.P != null && (this.d0 != -1 && Math.abs(((float)this.d0) - motionEvent0.getY()) > ((float)this.P.getTouchSlop()));
        }
        this.Q = true;
        return false;
    }

    @Override  // q0.c
    public boolean onLayoutChild(CoordinatorLayout coordinatorLayout0, View view0, int v) {
        if(G0.getFitsSystemWindows(coordinatorLayout0) && !G0.getFitsSystemWindows(view0)) {
            view0.setFitsSystemWindows(true);
        }
        if(this.X == null) {
            this.i = coordinatorLayout0.getResources().getDimensionPixelSize(d.design_bottom_sheet_peek_height_min);
            boolean z = Build.VERSION.SDK_INT >= 29 && !this.isGestureInsetBottomIgnored() && !this.h;
            if(this.q || this.r || this.s || this.u || this.v || this.w || z) {
                V.doOnApplyWindowInsets(view0, new U4.d(this, z));
            }
            G0.setWindowInsetsAnimationCallback(view0, new s(view0));
            this.X = new WeakReference(view0);
            this.b0 = new j(view0);
            q5.j j0 = this.k;
            if(j0 == null) {
                ColorStateList colorStateList0 = this.l;
                if(colorStateList0 != null) {
                    G0.setBackgroundTintList(view0, colorStateList0);
                }
            }
            else {
                G0.setBackground(view0, j0);
                float f = this.J == -1.0f ? G0.getElevation(view0) : this.J;
                this.k.setElevation(f);
            }
            this.m();
            if(G0.getImportantForAccessibility(view0) == 0) {
                G0.setImportantForAccessibility(view0, 1);
            }
        }
        if(this.P == null) {
            this.P = m.create(coordinatorLayout0, this.h0);
        }
        int v2 = view0.getTop();
        coordinatorLayout0.onLayoutChild(view0, v);
        this.V = coordinatorLayout0.getWidth();
        this.W = coordinatorLayout0.getHeight();
        int v3 = view0.getHeight();
        this.U = v3;
        int v4 = this.W;
        int v5 = this.y;
        if(v4 - v3 < v5) {
            if(this.t) {
                int v6 = this.n;
                if(v6 != -1) {
                    v4 = Math.min(v4, v6);
                }
                this.U = v4;
            }
            else {
                int v7 = v4 - v5;
                int v8 = this.n;
                if(v8 != -1) {
                    v7 = Math.min(v7, v8);
                }
                this.U = v7;
            }
        }
        this.F = Math.max(0, this.W - this.U);
        this.G = (int)((1.0f - this.H) * ((float)this.W));
        this.a();
        int v9 = this.N;
        if(v9 == 3) {
            G0.offsetTopAndBottom(view0, this.getExpandedOffset());
        }
        else if(v9 == 6) {
            G0.offsetTopAndBottom(view0, this.G);
        }
        else if(!this.K || v9 != 5) {
            switch(v9) {
                case 1: 
                case 2: {
                    G0.offsetTopAndBottom(view0, v2 - view0.getTop());
                    break;
                }
                case 4: {
                    G0.offsetTopAndBottom(view0, this.I);
                }
            }
        }
        else {
            G0.offsetTopAndBottom(view0, this.W);
        }
        this.n(this.N, false);
        this.Y = new WeakReference(BottomSheetBehavior.f(view0));
        for(int v1 = 0; true; ++v1) {
            ArrayList arrayList0 = this.Z;
            if(v1 >= arrayList0.size()) {
                break;
            }
            ((g)arrayList0.get(v1)).a(view0);
        }
        return true;
    }

    @Override  // q0.c
    public boolean onMeasureChild(CoordinatorLayout coordinatorLayout0, View view0, int v, int v1, int v2, int v3) {
        ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0 = (ViewGroup.MarginLayoutParams)view0.getLayoutParams();
        int v4 = coordinatorLayout0.getPaddingLeft();
        int v5 = BottomSheetBehavior.g(v, coordinatorLayout0.getPaddingRight() + v4 + viewGroup$MarginLayoutParams0.leftMargin + viewGroup$MarginLayoutParams0.rightMargin + v1, this.m, viewGroup$MarginLayoutParams0.width);
        int v6 = coordinatorLayout0.getPaddingTop();
        view0.measure(v5, BottomSheetBehavior.g(v2, coordinatorLayout0.getPaddingBottom() + v6 + viewGroup$MarginLayoutParams0.topMargin + viewGroup$MarginLayoutParams0.bottomMargin + v3, this.n, viewGroup$MarginLayoutParams0.height));
        return true;
    }

    // 去混淆评级： 低(20)
    @Override  // q0.c
    public boolean onNestedPreFling(CoordinatorLayout coordinatorLayout0, View view0, View view1, float f, float f1) {
        return this.Y != null && view1 == this.Y.get() && (this.N != 3 || super.onNestedPreFling(coordinatorLayout0, view0, view1, f, f1));
    }

    @Override  // q0.c
    public void onNestedPreScroll(CoordinatorLayout coordinatorLayout0, View view0, View view1, int v, int v1, int[] arr_v, int v2) {
        if(v2 == 1) {
            return;
        }
        if(view1 != (this.Y == null ? null : ((View)this.Y.get()))) {
            return;
        }
        int v3 = view0.getTop();
        int v4 = v3 - v1;
        if(v1 <= 0) {
            if(v1 < 0 && !view1.canScrollVertically(-1)) {
                if(v4 <= this.I || this.isHideable()) {
                    if(!this.M) {
                        return;
                    }
                    arr_v[1] = v1;
                    G0.offsetTopAndBottom(view0, -v1);
                    this.j(1);
                }
                else {
                    int v6 = v3 - this.I;
                    arr_v[1] = v6;
                    G0.offsetTopAndBottom(view0, -v6);
                    this.j(4);
                }
            }
        }
        else if(v4 < this.getExpandedOffset()) {
            int v5 = v3 - this.getExpandedOffset();
            arr_v[1] = v5;
            G0.offsetTopAndBottom(view0, -v5);
            this.j(3);
        }
        else {
            if(!this.M) {
                return;
            }
            arr_v[1] = v1;
            G0.offsetTopAndBottom(view0, -v1);
            this.j(1);
        }
        this.e(view0.getTop());
        this.R = v1;
        this.S = true;
    }

    @Override  // q0.c
    public void onNestedScroll(CoordinatorLayout coordinatorLayout0, View view0, View view1, int v, int v1, int v2, int v3, int v4, int[] arr_v) {
    }

    @Override  // q0.c
    public void onRestoreInstanceState(CoordinatorLayout coordinatorLayout0, View view0, Parcelable parcelable0) {
        super.onRestoreInstanceState(coordinatorLayout0, view0, ((SavedState)parcelable0).getSuperState());
        int v = this.b;
        if(v != 0) {
            if(v == -1 || (v & 1) == 1) {
                this.g = ((SavedState)parcelable0).d;
            }
            if(v == -1 || (v & 2) == 2) {
                this.c = ((SavedState)parcelable0).e;
            }
            if(v == -1 || (v & 4) == 4) {
                this.K = ((SavedState)parcelable0).f;
            }
            if(v == -1 || (v & 8) == 8) {
                this.L = ((SavedState)parcelable0).g;
            }
        }
        int v1 = ((SavedState)parcelable0).c;
        if(v1 != 1 && v1 != 2) {
            this.N = v1;
            this.O = v1;
            return;
        }
        this.N = 4;
        this.O = 4;
    }

    @Override  // q0.c
    public Parcelable onSaveInstanceState(CoordinatorLayout coordinatorLayout0, View view0) {
        return new SavedState(super.onSaveInstanceState(coordinatorLayout0, view0), this);
    }

    @Override  // q0.c
    public boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout0, View view0, View view1, View view2, int v, int v1) {
        this.R = 0;
        this.S = false;
        return (v & 2) != 0;
    }

    @Override  // q0.c
    public void onStopNestedScroll(CoordinatorLayout coordinatorLayout0, View view0, View view1, int v) {
        float f;
        int v1 = 3;
        if(view0.getTop() == this.getExpandedOffset()) {
            this.j(3);
            return;
        }
        if(this.Y == null || view1 != this.Y.get() || !this.S) {
            return;
        }
        if(this.R <= 0) {
            if(this.K) {
                VelocityTracker velocityTracker0 = this.a0;
                if(velocityTracker0 == null) {
                    f = 0.0f;
                }
                else {
                    velocityTracker0.computeCurrentVelocity(1000, this.e);
                    f = this.a0.getYVelocity(this.c0);
                }
                if(this.k(view0, f)) {
                    v1 = 5;
                    this.l(view0, v1, false);
                    this.S = false;
                    return;
                }
                goto label_20;
            }
            else {
            label_20:
                if(this.R == 0) {
                    int v2 = view0.getTop();
                    if(!this.c) {
                        int v3 = this.G;
                        if(v2 >= v3) {
                            v1 = Math.abs(v2 - v3) < Math.abs(v2 - this.I) ? 6 : 4;
                        }
                        else if(v2 >= Math.abs(v2 - this.I)) {
                            v1 = 6;
                        }
                    }
                    else if(Math.abs(v2 - this.F) >= Math.abs(v2 - this.I)) {
                        v1 = 4;
                    }
                }
                else if(this.c) {
                    v1 = 4;
                }
                else {
                    int v4 = view0.getTop();
                    v1 = Math.abs(v4 - this.G) < Math.abs(v4 - this.I) ? 6 : 4;
                }
            }
        }
        else if(!this.c && view0.getTop() > this.G) {
            v1 = 6;
        }
        this.l(view0, v1, false);
        this.S = false;
    }

    @Override  // q0.c
    public boolean onTouchEvent(CoordinatorLayout coordinatorLayout0, View view0, MotionEvent motionEvent0) {
        if(!view0.isShown()) {
            return false;
        }
        int v = motionEvent0.getActionMasked();
        int v1 = this.N;
        if(v1 == 1 && v == 0) {
            return true;
        }
        m m0 = this.P;
        if(m0 != null && (this.M || v1 == 1)) {
            m0.processTouchEvent(motionEvent0);
        }
        if(v == 0) {
            this.c0 = -1;
            this.d0 = -1;
            VelocityTracker velocityTracker0 = this.a0;
            if(velocityTracker0 != null) {
                velocityTracker0.recycle();
                this.a0 = null;
            }
        }
        if(this.a0 == null) {
            this.a0 = VelocityTracker.obtain();
        }
        this.a0.addMovement(motionEvent0);
        if(this.P != null && (this.M || this.N == 1) && v == 2 && !this.Q && Math.abs(((float)this.d0) - motionEvent0.getY()) > ((float)this.P.getTouchSlop())) {
            this.P.captureChildView(view0, motionEvent0.getPointerId(motionEvent0.getActionIndex()));
        }
        return !this.Q;
    }

    public final void p(boolean z) {
        if(this.X != null) {
            this.a();
            if(this.N == 4) {
                View view0 = (View)this.X.get();
                if(view0 != null) {
                    if(z) {
                        this.setState(4);
                        return;
                    }
                    view0.requestLayout();
                }
            }
        }
    }

    public void removeBottomSheetCallback(g g0) {
        this.Z.remove(g0);
    }

    @Deprecated
    public void setBottomSheetCallback(g g0) {
        Log.w("BottomSheetBehavior", "BottomSheetBehavior now supports multiple callbacks. `setBottomSheetCallback()` removes all existing callbacks, including ones set internally by library authors, which may result in unintended behavior. This may change in the future. Please use `addBottomSheetCallback()` and `removeBottomSheetCallback()` instead to set your own callbacks.");
        ArrayList arrayList0 = this.Z;
        arrayList0.clear();
        if(g0 != null) {
            arrayList0.add(g0);
        }
    }

    public void setDraggable(boolean z) {
        this.M = z;
    }

    public void setExpandedOffset(int v) {
        if(v < 0) {
            throw new IllegalArgumentException("offset must be greater than or equal to 0");
        }
        this.E = v;
        this.n(this.N, true);
    }

    public void setFitToContents(boolean z) {
        if(this.c == z) {
            return;
        }
        this.c = z;
        if(this.X != null) {
            this.a();
        }
        this.j((!this.c || this.N != 6 ? this.N : 3));
        this.n(this.N, true);
        this.m();
    }

    public void setGestureInsetBottomIgnored(boolean z) {
        this.p = z;
    }

    public void setHalfExpandedRatio(float f) {
        if(f <= 0.0f || f >= 1.0f) {
            throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
        }
        this.H = f;
        if(this.X != null) {
            this.G = (int)((1.0f - f) * ((float)this.W));
        }
    }

    public void setHideFriction(float f) {
        this.T = f;
    }

    public void setHideable(boolean z) {
        if(this.K != z) {
            this.K = z;
            if(!z && this.N == 5) {
                this.setState(4);
            }
            this.m();
        }
    }

    public void setHideableInternal(boolean z) {
        this.K = z;
    }

    public void setMaxHeight(int v) {
        this.n = v;
    }

    public void setMaxWidth(int v) {
        this.m = v;
    }

    public void setPeekHeight(int v) {
        this.setPeekHeight(v, false);
    }

    public final void setPeekHeight(int v, boolean z) {
        if(v == -1) {
            if(!this.h) {
                this.h = true;
                this.p(z);
            }
        }
        else if(this.h || this.g != v) {
            this.h = false;
            this.g = Math.max(0, v);
            this.p(z);
        }
    }

    public void setSaveFlags(int v) {
        this.b = v;
    }

    public void setShouldRemoveExpandedCorners(boolean z) {
        if(this.z != z) {
            this.z = z;
            this.n(this.getState(), true);
        }
    }

    public void setSignificantVelocityThreshold(int v) {
        this.f = v;
    }

    public void setSkipCollapsed(boolean z) {
        this.L = z;
    }

    public void setState(int v) {
        if(v == 1 || v == 2) {
            throw new IllegalArgumentException(j0.r(new StringBuilder("STATE_"), (v == 1 ? "DRAGGING" : "SETTLING"), " should not be set externally."));
        }
        if(!this.K && v == 5) {
            Log.w("BottomSheetBehavior", "Cannot set state: " + 5);
            return;
        }
        int v1 = v != 6 || !this.c || this.h(6) > this.F ? v : 3;
        if(this.X != null && this.X.get() != null) {
            View view0 = (View)this.X.get();
            U4.a a0 = new U4.a(this, view0, v1);
            ViewParent viewParent0 = view0.getParent();
            if(viewParent0 != null && viewParent0.isLayoutRequested() && G0.isAttachedToWindow(view0)) {
                view0.post(a0);
                return;
            }
            a0.run();
            return;
        }
        this.j(v);
    }

    public void setUpdateImportantForAccessibilityOnSiblings(boolean z) {
        this.d = z;
    }

    public boolean shouldExpandOnUpwardDrag(long v, float f) {
        return false;
    }

    public boolean shouldSkipHalfExpandedStateWhenDragging() [...] // Inlined contents

    public boolean shouldSkipSmoothAnimation() [...] // Inlined contents

    @Override  // k5.b
    public void startBackProgress(androidx.activity.d d0) {
        j j0 = this.b0;
        if(j0 == null) {
            return;
        }
        j0.startBackProgress(d0);
    }

    @Override  // k5.b
    public void updateBackProgress(androidx.activity.d d0) {
        j j0 = this.b0;
        if(j0 == null) {
            return;
        }
        j0.updateBackProgress(d0);
    }
}

