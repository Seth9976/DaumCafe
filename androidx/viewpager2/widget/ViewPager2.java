package androidx.viewpager2.widget;

import N1.n;
import N1.p;
import O1.c;
import O1.d;
import O1.e;
import O1.f;
import O1.g;
import O1.h;
import O1.i;
import O1.j;
import O1.k;
import O1.m;
import O1.r;
import O1.s;
import O1.t;
import O1.u;
import O1.v;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View.BaseSavedState;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.core.view.G0;
import androidx.recyclerview.widget.Q0;
import androidx.recyclerview.widget.Y0;
import androidx.recyclerview.widget.a1;

public final class ViewPager2 extends ViewGroup {
    static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator CREATOR;
        public int b;
        public int c;
        public Parcelable d;

        static {
            SavedState.CREATOR = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
        }

        @Override  // android.view.View$BaseSavedState
        public void writeToParcel(Parcel parcel0, int v) {
            super.writeToParcel(parcel0, v);
            parcel0.writeInt(this.b);
            parcel0.writeInt(this.c);
            parcel0.writeParcelable(this.d, v);
        }
    }

    public static final int OFFSCREEN_PAGE_LIMIT_DEFAULT = -1;
    public static final int ORIENTATION_HORIZONTAL = 0;
    public static final int ORIENTATION_VERTICAL = 1;
    public static final int SCROLL_STATE_DRAGGING = 1;
    public static final int SCROLL_STATE_IDLE = 0;
    public static final int SCROLL_STATE_SETTLING = 2;
    public final Rect b;
    public final Rect c;
    public final c d;
    public int e;
    public boolean f;
    public final h g;
    public m h;
    public int i;
    public Parcelable j;
    public u k;
    public t l;
    public g m;
    public c n;
    public d o;
    public e p;
    public Y0 q;
    public boolean r;
    public boolean s;
    public int t;
    public r u;

    public ViewPager2(Context context0) {
        super(context0);
        this.b = new Rect();
        this.c = new Rect();
        this.d = new c();
        this.f = false;
        this.g = new h(this);
        this.i = -1;
        this.q = null;
        this.r = false;
        this.s = true;
        this.t = -1;
        this.a(context0, null);
    }

    public ViewPager2(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.b = new Rect();
        this.c = new Rect();
        this.d = new c();
        this.f = false;
        this.g = new h(this);
        this.i = -1;
        this.q = null;
        this.r = false;
        this.s = true;
        this.t = -1;
        this.a(context0, attributeSet0);
    }

    public ViewPager2(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.b = new Rect();
        this.c = new Rect();
        this.d = new c();
        this.f = false;
        this.g = new h(this);
        this.i = -1;
        this.q = null;
        this.r = false;
        this.s = true;
        this.t = -1;
        this.a(context0, attributeSet0);
    }

    @SuppressLint({"ClassVerificationFailure"})
    public ViewPager2(Context context0, AttributeSet attributeSet0, int v, int v1) {
        super(context0, attributeSet0, v, v1);
        this.b = new Rect();
        this.c = new Rect();
        this.d = new c();
        this.f = false;
        this.g = new h(this);
        this.i = -1;
        this.q = null;
        this.r = false;
        this.s = true;
        this.t = -1;
        this.a(context0, attributeSet0);
    }

    public final void a(Context context0, AttributeSet attributeSet0) {
        this.u = new r(this);
        u u0 = new u(this, context0);
        this.k = u0;
        u0.setId(View.generateViewId());
        this.k.setDescendantFocusability(0x20000);
        m m0 = new m(this, context0);
        this.h = m0;
        this.k.setLayoutManager(m0);
        this.k.setScrollingTouchSlop(1);
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, M1.a.ViewPager2);
        G0.saveAttributeDataForStyleable(this, context0, M1.a.ViewPager2, attributeSet0, typedArray0, 0, 0);
        try {
            this.setOrientation(typedArray0.getInt(M1.a.ViewPager2_android_orientation, 0));
        }
        catch(Throwable throwable0) {
            typedArray0.recycle();
            throw throwable0;
        }
        typedArray0.recycle();
        this.k.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.k.addOnChildAttachStateChangeListener(new k());  // 初始化器: Ljava/lang/Object;-><init>()V
        g g0 = new g(this);
        this.m = g0;
        this.o = new d(this, g0, this.k);
        t t0 = new t(this);
        this.l = t0;
        t0.attachToRecyclerView(this.k);
        this.k.addOnScrollListener(this.m);
        c c0 = new c();
        this.n = c0;
        this.m.a = c0;
        i i0 = new i(this);
        j j0 = new j(this);
        this.n.a.add(i0);
        this.n.a.add(j0);
        this.u.onInitialize(this.n, this.k);
        this.n.a.add(this.d);
        e e0 = new e();  // 初始化器: LO1/n;-><init>()V
        this.p = e0;
        this.n.a.add(e0);
        this.attachViewToParent(this.k, 0, this.k.getLayoutParams());
    }

    public void addItemDecoration(a1 a10) {
        this.k.addItemDecoration(a10);
    }

    public void addItemDecoration(a1 a10, int v) {
        this.k.addItemDecoration(a10, v);
    }

    public final void b() {
        if(this.i == -1) {
            return;
        }
        Q0 q00 = this.getAdapter();
        if(q00 == null) {
            return;
        }
        Parcelable parcelable0 = this.j;
        if(parcelable0 != null) {
            if(q00 instanceof p) {
                ((n)(((p)q00))).restoreState(parcelable0);
            }
            this.j = null;
        }
        int v = Math.max(0, Math.min(this.i, q00.getItemCount() - 1));
        this.e = v;
        this.i = -1;
        this.k.scrollToPosition(v);
        this.u.onRestorePendingState();
    }

    public boolean beginFakeDrag() {
        d d0 = this.o;
        g g0 = d0.b;
        if(g0.f != 1) {
            d0.g = 0;
            d0.f = 0.0f;
            d0.h = SystemClock.uptimeMillis();
            VelocityTracker velocityTracker0 = d0.d;
            if(velocityTracker0 == null) {
                d0.d = VelocityTracker.obtain();
                d0.e = ViewConfiguration.get(d0.a.getContext()).getScaledMaximumFlingVelocity();
            }
            else {
                velocityTracker0.clear();
            }
            g0.e = 4;
            g0.d(true);
            if(g0.f != 0) {
                d0.c.stopScroll();
            }
            MotionEvent motionEvent0 = MotionEvent.obtain(d0.h, d0.h, 0, 0.0f, 0.0f, 0);
            d0.d.addMovement(motionEvent0);
            motionEvent0.recycle();
            return true;
        }
        return false;
    }

    public final void c(int v, boolean z) {
        Q0 q00 = this.getAdapter();
        boolean z1 = false;
        if(q00 == null) {
            if(this.i != -1) {
                this.i = Math.max(v, 0);
            }
            return;
        }
        if(q00.getItemCount() <= 0) {
            return;
        }
        int v1 = Math.min(Math.max(v, 0), q00.getItemCount() - 1);
        int v2 = this.e;
        if(v1 == v2 && this.m.f == 0) {
            return;
        }
        if(v1 == v2 && z) {
            return;
        }
        double f = (double)v2;
        this.e = v1;
        this.u.onSetNewCurrentItem();
        g g0 = this.m;
        if(g0.f != 0) {
            g0.e();
            f = ((double)g0.g.b) + ((double)g0.g.a);
        }
        g g1 = this.m;
        g1.getClass();
        g1.e = z ? 2 : 3;
        g1.m = false;
        if(g1.i != v1) {
            z1 = true;
        }
        g1.i = v1;
        g1.b(2);
        if(z1) {
            g1.a(v1);
        }
        if(!z) {
            this.k.scrollToPosition(v1);
            return;
        }
        if(Math.abs(((double)v1) - f) > 3.0) {
            this.k.scrollToPosition((((double)v1) > f ? v1 - 3 : v1 + 3));
            this.k.post(new v(v1, this.k));
            return;
        }
        this.k.smoothScrollToPosition(v1);
    }

    @Override  // android.view.View
    public boolean canScrollHorizontally(int v) {
        return this.k.canScrollHorizontally(v);
    }

    @Override  // android.view.View
    public boolean canScrollVertically(int v) {
        return this.k.canScrollVertically(v);
    }

    public final void d() {
        t t0 = this.l;
        if(t0 == null) {
            throw new IllegalStateException("Design assumption violated.");
        }
        View view0 = t0.findSnapView(this.h);
        if(view0 == null) {
            return;
        }
        int v = this.h.getPosition(view0);
        if(v != this.e && this.getScrollState() == 0) {
            this.n.onPageSelected(v);
        }
        this.f = false;
    }

    @Override  // android.view.ViewGroup
    public final void dispatchRestoreInstanceState(SparseArray sparseArray0) {
        Parcelable parcelable0 = (Parcelable)sparseArray0.get(this.getId());
        if(parcelable0 instanceof SavedState) {
            int v = ((SavedState)parcelable0).b;
            sparseArray0.put(this.k.getId(), ((Parcelable)sparseArray0.get(v)));
            sparseArray0.remove(v);
        }
        super.dispatchRestoreInstanceState(sparseArray0);
        this.b();
    }

    public boolean endFakeDrag() {
        d d0 = this.o;
        g g0 = d0.b;
        if(g0.m) {
            g0.m = false;
            g0.e();
            f f0 = g0.g;
            if(f0.c == 0) {
                int v = f0.b;
                if(v != g0.h) {
                    g0.a(v);
                }
                g0.b(0);
                g0.c();
            }
            else {
                g0.b(2);
            }
            VelocityTracker velocityTracker0 = d0.d;
            velocityTracker0.computeCurrentVelocity(1000, ((float)d0.e));
            int v1 = (int)velocityTracker0.getXVelocity();
            int v2 = (int)velocityTracker0.getYVelocity();
            if(!d0.c.fling(v1, v2)) {
                ViewPager2 viewPager20 = d0.a;
                View view0 = viewPager20.l.findSnapView(viewPager20.h);
                if(view0 != null) {
                    int[] arr_v = viewPager20.l.calculateDistanceToFinalSnap(viewPager20.h, view0);
                    int v3 = arr_v[0];
                    if(v3 != 0 || arr_v[1] != 0) {
                        viewPager20.k.smoothScrollBy(v3, arr_v[1]);
                    }
                }
            }
            return true;
        }
        return false;
    }

    public boolean fakeDragBy(@SuppressLint({"SupportAnnotationUsage"}) float f) {
        d d0 = this.o;
        boolean z = false;
        if(d0.b.m) {
            float f1 = d0.f - f;
            d0.f = f1;
            int v = Math.round(f1 - ((float)d0.g));
            d0.g += v;
            long v1 = SystemClock.uptimeMillis();
            boolean z1 = d0.a.getOrientation() == 0;
            if(!z1) {
                z = v;
            }
            float f2 = 0.0f;
            float f3 = z1 ? d0.f : 0.0f;
            if(!z1) {
                f2 = d0.f;
            }
            d0.c.scrollBy((z1 ? v : 0), ((int)z));
            MotionEvent motionEvent0 = MotionEvent.obtain(d0.h, v1, 2, f3, f2, 0);
            d0.d.addMovement(motionEvent0);
            motionEvent0.recycle();
            return true;
        }
        return false;
    }

    @Override  // android.view.ViewGroup
    public CharSequence getAccessibilityClassName() {
        return this.u.onGetAccessibilityClassName();
    }

    public Q0 getAdapter() {
        return this.k.getAdapter();
    }

    public int getCurrentItem() {
        return this.e;
    }

    public a1 getItemDecorationAt(int v) {
        return this.k.getItemDecorationAt(v);
    }

    public int getItemDecorationCount() {
        return this.k.getItemDecorationCount();
    }

    public int getOffscreenPageLimit() {
        return this.t;
    }

    public int getOrientation() {
        return this.h.getOrientation() == 1 ? 1 : 0;
    }

    public int getPageSize() {
        u u0 = this.k;
        return this.getOrientation() == 0 ? u0.getWidth() - u0.getPaddingLeft() - u0.getPaddingRight() : u0.getHeight() - u0.getPaddingTop() - u0.getPaddingBottom();
    }

    public int getScrollState() {
        return this.m.f;
    }

    public void invalidateItemDecorations() {
        this.k.invalidateItemDecorations();
    }

    public boolean isFakeDragging() {
        return this.o.b.m;
    }

    public boolean isUserInputEnabled() {
        return this.s;
    }

    @Override  // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo0) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo0);
        this.u.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo0);
    }

    @Override  // android.view.ViewGroup
    public final void onLayout(boolean z, int v, int v1, int v2, int v3) {
        int v4 = this.k.getMeasuredWidth();
        int v5 = this.k.getMeasuredHeight();
        this.b.left = this.getPaddingLeft();
        this.b.right = v2 - v - this.getPaddingRight();
        this.b.top = this.getPaddingTop();
        this.b.bottom = v3 - v1 - this.getPaddingBottom();
        Gravity.apply(0x800033, v4, v5, this.b, this.c);
        this.k.layout(this.c.left, this.c.top, this.c.right, this.c.bottom);
        if(this.f) {
            this.d();
        }
    }

    @Override  // android.view.View
    public final void onMeasure(int v, int v1) {
        this.measureChild(this.k, v, v1);
        int v2 = this.k.getMeasuredWidth();
        int v3 = this.k.getMeasuredHeight();
        int v4 = this.k.getMeasuredState();
        int v5 = this.getPaddingLeft();
        int v6 = this.getPaddingRight();
        int v7 = this.getPaddingTop();
        int v8 = this.getPaddingBottom();
        int v9 = Math.max(v6 + v5 + v2, this.getSuggestedMinimumWidth());
        int v10 = Math.max(v8 + v7 + v3, this.getSuggestedMinimumHeight());
        this.setMeasuredDimension(View.resolveSizeAndState(v9, v, v4), View.resolveSizeAndState(v10, v1, v4 << 16));
    }

    @Override  // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable0) {
        if(!(parcelable0 instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable0);
            return;
        }
        super.onRestoreInstanceState(((SavedState)parcelable0).getSuperState());
        this.i = ((SavedState)parcelable0).c;
        this.j = ((SavedState)parcelable0).d;
    }

    @Override  // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable parcelable0 = new SavedState(super.onSaveInstanceState());  // 初始化器: Landroid/view/View$BaseSavedState;-><init>(Landroid/os/Parcelable;)V
        parcelable0.b = this.k.getId();
        parcelable0.c = this.i == -1 ? this.e : this.i;
        Parcelable parcelable1 = this.j;
        if(parcelable1 != null) {
            parcelable0.d = parcelable1;
            return parcelable0;
        }
        Q0 q00 = this.k.getAdapter();
        if(q00 instanceof p) {
            parcelable0.d = ((n)(((p)q00))).saveState();
        }
        return parcelable0;
    }

    @Override  // android.view.ViewGroup
    public void onViewAdded(View view0) {
        throw new IllegalStateException("ViewPager2 does not support direct child views");
    }

    // 去混淆评级： 低(20)
    @Override  // android.view.View
    public boolean performAccessibilityAction(int v, Bundle bundle0) {
        return this.u.handlesPerformAccessibilityAction(v, bundle0) ? this.u.onPerformAccessibilityAction(v, bundle0) : super.performAccessibilityAction(v, bundle0);
    }

    public void registerOnPageChangeCallback(O1.n n0) {
        this.d.a.add(n0);
    }

    public void removeItemDecoration(a1 a10) {
        this.k.removeItemDecoration(a10);
    }

    public void removeItemDecorationAt(int v) {
        this.k.removeItemDecorationAt(v);
    }

    public void requestTransform() {
        this.p.getClass();
    }

    public void setAdapter(Q0 q00) {
        Q0 q01 = this.k.getAdapter();
        this.u.onDetachAdapter(q01);
        h h0 = this.g;
        if(q01 != null) {
            q01.unregisterAdapterDataObserver(h0);
        }
        this.k.setAdapter(q00);
        this.e = 0;
        this.b();
        this.u.onAttachAdapter(q00);
        if(q00 != null) {
            q00.registerAdapterDataObserver(h0);
        }
    }

    public void setCurrentItem(int v) {
        this.setCurrentItem(v, true);
    }

    public void setCurrentItem(int v, boolean z) {
        if(this.isFakeDragging()) {
            throw new IllegalStateException("Cannot change current item when ViewPager2 is fake dragging");
        }
        this.c(v, z);
    }

    @Override  // android.view.View
    public void setLayoutDirection(int v) {
        super.setLayoutDirection(v);
        this.u.onSetLayoutDirection();
    }

    public void setOffscreenPageLimit(int v) {
        if(v < 1 && v != -1) {
            throw new IllegalArgumentException("Offscreen page limit must be OFFSCREEN_PAGE_LIMIT_DEFAULT or a number > 0");
        }
        this.t = v;
        this.k.requestLayout();
    }

    public void setOrientation(int v) {
        this.h.setOrientation(v);
        this.u.onSetOrientation();
    }

    public void setPageTransformer(s s0) {
        if(s0 != null) {
            if(!this.r) {
                this.q = this.k.getItemAnimator();
                this.r = true;
            }
            this.k.setItemAnimator(null);
        }
        else if(this.r) {
            this.k.setItemAnimator(this.q);
            this.q = null;
            this.r = false;
        }
        this.p.getClass();
        if(s0 == null) {
            return;
        }
        this.p.getClass();
        this.requestTransform();
    }

    public void setUserInputEnabled(boolean z) {
        this.s = z;
        this.u.onSetUserInputEnabled();
    }

    public void unregisterOnPageChangeCallback(O1.n n0) {
        this.d.a.remove(n0);
    }
}

