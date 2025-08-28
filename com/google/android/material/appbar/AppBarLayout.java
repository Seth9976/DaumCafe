package com.google.android.material.appbar;

import B0.a;
import G0.m;
import O4.k;
import O4.l;
import Q4.g;
import Q4.h;
import Q4.i;
import Q4.p;
import Q4.q;
import Q4.t;
import android.animation.AnimatorInflater;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View.MeasureSpec;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.animation.Interpolator;
import android.widget.AbsListView;
import android.widget.LinearLayout.LayoutParams;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.G0;
import androidx.core.view.K1;
import androidx.core.view.V;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.internal.K;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import k5.o;
import q0.b;
import q5.j;

public class AppBarLayout extends LinearLayout implements b {
    public static class BaseBehavior extends p {
        public static class SavedState extends AbsSavedState {
            public static final Parcelable.Creator CREATOR;
            public boolean c;
            public boolean d;
            public int e;
            public float f;
            public boolean g;

            static {
                SavedState.CREATOR = new f();  // 初始化器: Ljava/lang/Object;-><init>()V
            }

            public SavedState(Parcel parcel0, ClassLoader classLoader0) {
                super(parcel0, classLoader0);
                boolean z = false;
                this.c = parcel0.readByte() != 0;
                this.d = parcel0.readByte() != 0;
                this.e = parcel0.readInt();
                this.f = parcel0.readFloat();
                if(parcel0.readByte() != 0) {
                    z = true;
                }
                this.g = z;
            }

            public SavedState(Parcelable parcelable0) {
                super(parcelable0);
            }

            @Override  // androidx.customview.view.AbsSavedState
            public void writeToParcel(Parcel parcel0, int v) {
                super.writeToParcel(parcel0, v);
                parcel0.writeByte(((byte)this.c));
                parcel0.writeByte(((byte)this.d));
                parcel0.writeInt(this.e);
                parcel0.writeFloat(this.f);
                parcel0.writeByte(((byte)this.g));
            }
        }

        public int l;
        public int m;
        public ValueAnimator n;
        public SavedState o;
        public WeakReference p;
        public e q;
        public boolean r;

        public BaseBehavior() {
            super();
        }

        public BaseBehavior(Context context0, AttributeSet attributeSet0) {
            super(context0, attributeSet0);
        }

        @Override  // Q4.r
        public final int a() {
            return this.getTopAndBottomOffset() + this.l;
        }

        @Override  // Q4.p
        public final boolean c(View view0) {
            e e0 = this.q;
            if(e0 != null) {
                return e0.canDrag(((AppBarLayout)view0));
            }
            WeakReference weakReference0 = this.p;
            if(weakReference0 != null) {
                View view1 = (View)weakReference0.get();
                return view1 != null && view1.isShown() && !view1.canScrollVertically(-1);
            }
            return true;
        }

        @Override  // Q4.p
        public final int d(View view0) {
            int v = ((AppBarLayout)view0).getDownNestedScrollRange();
            return ((AppBarLayout)view0).getTopInset() - v;
        }

        @Override  // Q4.p
        public final int e(View view0) {
            return ((AppBarLayout)view0).getTotalScrollRange();
        }

        @Override  // Q4.p
        public final void f(CoordinatorLayout coordinatorLayout0, View view0) {
            this.l(coordinatorLayout0, ((AppBarLayout)view0));
            if(((AppBarLayout)view0).isLiftOnScroll()) {
                ((AppBarLayout)view0).d(((AppBarLayout)view0).e(BaseBehavior.j(coordinatorLayout0)), !((AppBarLayout)view0).j);
            }
        }

        @Override  // Q4.p
        public final int g(CoordinatorLayout coordinatorLayout0, View view0, int v, int v1, int v2) {
            int v12;
            int v10;
            int v3 = this.a();
            int v4 = 0;
            if(v1 == 0 || v3 < v1 || v3 > v2) {
                this.l = 0;
            }
            else {
                int v5 = a.clamp(v, v1, v2);
                if(v3 != v5) {
                    if(((AppBarLayout)view0).f) {
                        int v6 = Math.abs(v5);
                        int v7 = ((AppBarLayout)view0).getChildCount();
                        int v8 = 0;
                        while(v8 < v7) {
                            View view1 = ((AppBarLayout)view0).getChildAt(v8);
                            g g0 = (g)view1.getLayoutParams();
                            Interpolator interpolator0 = g0.getScrollInterpolator();
                            if(v6 >= view1.getTop() && v6 <= view1.getBottom()) {
                                if(interpolator0 == null) {
                                    break;
                                }
                                int v9 = g0.getScrollFlags();
                                if((v9 & 1) == 0) {
                                    v10 = 0;
                                }
                                else {
                                    v10 = view1.getHeight() + g0.topMargin + g0.bottomMargin;
                                    if((v9 & 2) != 0) {
                                        v10 -= G0.getMinimumHeight(view1);
                                    }
                                }
                                if(G0.getFitsSystemWindows(view1)) {
                                    v10 -= ((AppBarLayout)view0).getTopInset();
                                }
                                if(v10 <= 0) {
                                    break;
                                }
                                int v11 = Math.round(interpolator0.getInterpolation(((float)(v6 - view1.getTop())) / ((float)v10)) * ((float)v10));
                                v12 = (view1.getTop() + v11) * Integer.signum(v5);
                                goto label_31;
                            }
                            ++v8;
                        }
                    }
                    v12 = v5;
                label_31:
                    boolean z = this.setTopAndBottomOffset(v12);
                    this.l = v5 - v12;
                    int v13 = 1;
                    if(z) {
                        for(int v14 = 0; v14 < ((AppBarLayout)view0).getChildCount(); ++v14) {
                            g g1 = (g)((AppBarLayout)view0).getChildAt(v14).getLayoutParams();
                            Q4.e e0 = g1.getScrollEffect();
                            if(e0 != null && (g1.getScrollFlags() & 1) != 0) {
                                e0.onOffsetChanged(((AppBarLayout)view0), ((AppBarLayout)view0).getChildAt(v14), ((float)this.getTopAndBottomOffset()));
                            }
                        }
                    }
                    if(!z && ((AppBarLayout)view0).f) {
                        coordinatorLayout0.dispatchDependentViewsChanged(((AppBarLayout)view0));
                    }
                    ((AppBarLayout)view0).c(this.getTopAndBottomOffset());
                    if(v5 < v3) {
                        v13 = -1;
                    }
                    BaseBehavior.n(coordinatorLayout0, ((AppBarLayout)view0), v5, v13, false);
                    v4 = v3 - v5;
                }
            }
            this.m(coordinatorLayout0, ((AppBarLayout)view0));
            return v4;
        }

        public final void i(CoordinatorLayout coordinatorLayout0, AppBarLayout appBarLayout0, int v) {
            int v1 = (int)((((float)Math.abs(this.a() - v)) / ((float)appBarLayout0.getHeight()) + 1.0f) * 150.0f);
            int v2 = this.a();
            if(v2 != v) {
                ValueAnimator valueAnimator0 = this.n;
                if(valueAnimator0 == null) {
                    ValueAnimator valueAnimator1 = new ValueAnimator();
                    this.n = valueAnimator1;
                    valueAnimator1.setInterpolator(P4.a.DECELERATE_INTERPOLATOR);
                    this.n.addUpdateListener(new com.google.android.material.appbar.a(this, coordinatorLayout0, appBarLayout0));
                }
                else {
                    valueAnimator0.cancel();
                }
                this.n.setDuration(((long)Math.min(v1, 600)));
                this.n.setIntValues(new int[]{v2, v});
                this.n.start();
            }
            else if(this.n != null && this.n.isRunning()) {
                this.n.cancel();
            }
        }

        public static View j(CoordinatorLayout coordinatorLayout0) {
            int v = coordinatorLayout0.getChildCount();
            int v1 = 0;
            while(v1 < v) {
                View view0 = coordinatorLayout0.getChildAt(v1);
                if(!(view0 instanceof V) && !(view0 instanceof AbsListView) && !(view0 instanceof ScrollView)) {
                    ++v1;
                    continue;
                }
                return view0;
            }
            return null;
        }

        public final SavedState k(Parcelable parcelable0, AppBarLayout appBarLayout0) {
            int v = this.getTopAndBottomOffset();
            int v1 = appBarLayout0.getChildCount();
            boolean z = false;
            for(int v2 = 0; v2 < v1; ++v2) {
                View view0 = appBarLayout0.getChildAt(v2);
                int v3 = view0.getBottom() + v;
                if(view0.getTop() + v <= 0 && v3 >= 0) {
                    if(parcelable0 == null) {
                        parcelable0 = AbsSavedState.EMPTY_STATE;
                    }
                    SavedState appBarLayout$BaseBehavior$SavedState0 = new SavedState(parcelable0);
                    appBarLayout$BaseBehavior$SavedState0.d = v == 0;
                    appBarLayout$BaseBehavior$SavedState0.c = v != 0 && -v >= appBarLayout0.getTotalScrollRange();
                    appBarLayout$BaseBehavior$SavedState0.e = v2;
                    int v4 = G0.getMinimumHeight(view0);
                    if(v3 == appBarLayout0.getTopInset() + v4) {
                        z = true;
                    }
                    appBarLayout$BaseBehavior$SavedState0.g = z;
                    appBarLayout$BaseBehavior$SavedState0.f = ((float)v3) / ((float)view0.getHeight());
                    return appBarLayout$BaseBehavior$SavedState0;
                }
            }
            return null;
        }

        public final void l(CoordinatorLayout coordinatorLayout0, AppBarLayout appBarLayout0) {
            int v = appBarLayout0.getTopInset();
            int v1 = appBarLayout0.getPaddingTop() + v;
            int v2 = this.a() - v1;
            int v3 = appBarLayout0.getChildCount();
            int v4;
            for(v4 = 0; true; ++v4) {
                if(v4 >= v3) {
                    v4 = -1;
                    break;
                }
                View view0 = appBarLayout0.getChildAt(v4);
                int v5 = view0.getTop();
                int v6 = view0.getBottom();
                g g0 = (g)view0.getLayoutParams();
                if((g0.getScrollFlags() & 0x20) == 0x20) {
                    v5 -= g0.topMargin;
                    v6 += g0.bottomMargin;
                }
                if(v5 <= -v2 && v6 >= -v2) {
                    break;
                }
            }
            if(v4 >= 0) {
                View view1 = appBarLayout0.getChildAt(v4);
                g g1 = (g)view1.getLayoutParams();
                int v7 = g1.getScrollFlags();
                if((v7 & 17) == 17) {
                    int v8 = -view1.getTop();
                    int v9 = -view1.getBottom();
                    if(v4 == 0 && G0.getFitsSystemWindows(appBarLayout0) && G0.getFitsSystemWindows(view1)) {
                        v8 -= appBarLayout0.getTopInset();
                    }
                    if((v7 & 2) == 2) {
                        v9 += G0.getMinimumHeight(view1);
                    }
                    else if((v7 & 5) == 5) {
                        int v10 = G0.getMinimumHeight(view1) + v9;
                        if(v2 < v10) {
                            v8 = v10;
                        }
                        else {
                            v9 = v10;
                        }
                    }
                    if((v7 & 0x20) == 0x20) {
                        v8 += g1.topMargin;
                        v9 -= g1.bottomMargin;
                    }
                    if(v2 < (v9 + v8) / 2) {
                        v8 = v9;
                    }
                    this.i(coordinatorLayout0, appBarLayout0, a.clamp(v8 + v1, -appBarLayout0.getTotalScrollRange(), 0));
                }
            }
        }

        public final void m(CoordinatorLayout coordinatorLayout0, AppBarLayout appBarLayout0) {
            View view0;
            G0.removeAccessibilityAction(coordinatorLayout0, m.ACTION_SCROLL_FORWARD.getId());
            G0.removeAccessibilityAction(coordinatorLayout0, m.ACTION_SCROLL_BACKWARD.getId());
            if(appBarLayout0.getTotalScrollRange() == 0) {
                return;
            }
            int v = coordinatorLayout0.getChildCount();
            boolean z = false;
            for(int v1 = 0; true; ++v1) {
                view0 = null;
                if(v1 >= v) {
                    break;
                }
                View view1 = coordinatorLayout0.getChildAt(v1);
                if(((q0.f)view1.getLayoutParams()).getBehavior() instanceof ScrollingViewBehavior) {
                    view0 = view1;
                    break;
                }
            }
            if(view0 == null) {
                return;
            }
            int v2 = appBarLayout0.getChildCount();
            for(int v3 = 0; v3 < v2; ++v3) {
                if(((g)appBarLayout0.getChildAt(v3).getLayoutParams()).a != 0) {
                    if(!G0.hasAccessibilityDelegate(coordinatorLayout0)) {
                        G0.setAccessibilityDelegate(coordinatorLayout0, new com.google.android.material.appbar.b(this));
                    }
                    boolean z1 = true;
                    if(this.a() != -appBarLayout0.getTotalScrollRange()) {
                        d d0 = new d(appBarLayout0, false);
                        G0.replaceAccessibilityAction(coordinatorLayout0, m.ACTION_SCROLL_FORWARD, null, d0);
                        z = true;
                    }
                    if(this.a() == 0) {
                        z1 = z;
                    }
                    else if(view0.canScrollVertically(-1)) {
                        int v4 = appBarLayout0.getDownNestedPreScrollRange();
                        if(-v4 == 0) {
                            z1 = z;
                        }
                        else {
                            c c0 = new c(this, coordinatorLayout0, appBarLayout0, view0, -v4);
                            G0.replaceAccessibilityAction(coordinatorLayout0, m.ACTION_SCROLL_BACKWARD, null, c0);
                        }
                    }
                    else {
                        d d1 = new d(appBarLayout0, true);
                        G0.replaceAccessibilityAction(coordinatorLayout0, m.ACTION_SCROLL_BACKWARD, null, d1);
                    }
                    this.r = z1;
                    return;
                }
            }
        }

        public static void n(CoordinatorLayout coordinatorLayout0, AppBarLayout appBarLayout0, int v, int v1, boolean z) {
            boolean z1;
            View view0;
            int v2 = Math.abs(v);
            int v3 = appBarLayout0.getChildCount();
            int v4 = 0;
            for(int v5 = 0; true; ++v5) {
                view0 = null;
                if(v5 >= v3) {
                    break;
                }
                View view1 = appBarLayout0.getChildAt(v5);
                if(v2 >= view1.getTop() && v2 <= view1.getBottom()) {
                    view0 = view1;
                    break;
                }
            }
            if(view0 == null) {
                z1 = false;
            }
            else {
                int v6 = ((g)view0.getLayoutParams()).getScrollFlags();
                if((v6 & 1) == 0) {
                    z1 = false;
                }
                else {
                    int v7 = G0.getMinimumHeight(view0);
                    if(v1 <= 0 || (v6 & 12) == 0) {
                        z1 = (v6 & 2) == 0 || -v < view0.getBottom() - v7 - appBarLayout0.getTopInset() ? false : true;
                    }
                    else if(-v >= view0.getBottom() - v7 - appBarLayout0.getTopInset()) {
                        z1 = true;
                    }
                    else {
                        z1 = false;
                    }
                }
            }
            if(appBarLayout0.isLiftOnScroll()) {
                z1 = appBarLayout0.e(BaseBehavior.j(coordinatorLayout0));
            }
            boolean z2 = appBarLayout0.d(z1, !appBarLayout0.j);
            if(z) {
            label_46:
                if(appBarLayout0.getBackground() != null) {
                    appBarLayout0.getBackground().jumpToCurrentState();
                }
                if(appBarLayout0.getForeground() != null) {
                    appBarLayout0.getForeground().jumpToCurrentState();
                }
                if(appBarLayout0.getStateListAnimator() != null) {
                    appBarLayout0.getStateListAnimator().jumpToCurrentState();
                }
            }
            else if(z2) {
                List list0 = coordinatorLayout0.getDependents(appBarLayout0);
                int v8 = list0.size();
                while(v4 < v8) {
                    q0.c c0 = ((q0.f)((View)list0.get(v4)).getLayoutParams()).getBehavior();
                    if(c0 instanceof ScrollingViewBehavior) {
                        if(((ScrollingViewBehavior)c0).getOverlayTop() == 0) {
                            return;
                        }
                        goto label_46;
                    }
                    ++v4;
                }
            }
        }

        @Override  // Q4.r
        public boolean onLayoutChild(CoordinatorLayout coordinatorLayout0, View view0, int v) {
            return this.onLayoutChild(coordinatorLayout0, ((AppBarLayout)view0), v);
        }

        public boolean onLayoutChild(CoordinatorLayout coordinatorLayout0, AppBarLayout appBarLayout0, int v) {
            int v4;
            boolean z = super.onLayoutChild(coordinatorLayout0, appBarLayout0, v);
            int v1 = appBarLayout0.getPendingAction();
            SavedState appBarLayout$BaseBehavior$SavedState0 = this.o;
            if(appBarLayout$BaseBehavior$SavedState0 == null || (v1 & 8) != 0) {
                if(v1 != 0) {
                    boolean z1 = (v1 & 4) != 0;
                    if((v1 & 2) != 0) {
                        int v5 = appBarLayout0.getUpNestedPreScrollRange();
                        if(z1) {
                            this.i(coordinatorLayout0, appBarLayout0, -v5);
                        }
                        else {
                            this.h(coordinatorLayout0, appBarLayout0, -v5);
                        }
                    }
                    else if((v1 & 1) != 0) {
                        if(z1) {
                            this.i(coordinatorLayout0, appBarLayout0, 0);
                        }
                        else {
                            this.h(coordinatorLayout0, appBarLayout0, 0);
                        }
                    }
                }
            }
            else if(appBarLayout$BaseBehavior$SavedState0.c) {
                this.h(coordinatorLayout0, appBarLayout0, -appBarLayout0.getTotalScrollRange());
            }
            else if(appBarLayout$BaseBehavior$SavedState0.d) {
                this.h(coordinatorLayout0, appBarLayout0, 0);
            }
            else {
                View view0 = appBarLayout0.getChildAt(appBarLayout$BaseBehavior$SavedState0.e);
                int v2 = view0.getBottom();
                if(this.o.g) {
                    int v3 = G0.getMinimumHeight(view0);
                    v4 = appBarLayout0.getTopInset() + v3 - v2;
                }
                else {
                    v4 = Math.round(((float)view0.getHeight()) * this.o.f) - v2;
                }
                this.h(coordinatorLayout0, appBarLayout0, v4);
            }
            appBarLayout0.g = 0;
            this.o = null;
            this.setTopAndBottomOffset(a.clamp(this.getTopAndBottomOffset(), -appBarLayout0.getTotalScrollRange(), 0));
            BaseBehavior.n(coordinatorLayout0, appBarLayout0, this.getTopAndBottomOffset(), 0, true);
            appBarLayout0.c(this.getTopAndBottomOffset());
            this.m(coordinatorLayout0, appBarLayout0);
            return z;
        }

        @Override  // q0.c
        public boolean onMeasureChild(CoordinatorLayout coordinatorLayout0, View view0, int v, int v1, int v2, int v3) {
            return this.onMeasureChild(coordinatorLayout0, ((AppBarLayout)view0), v, v1, v2, v3);
        }

        public boolean onMeasureChild(CoordinatorLayout coordinatorLayout0, AppBarLayout appBarLayout0, int v, int v1, int v2, int v3) {
            if(((q0.f)appBarLayout0.getLayoutParams()).height == -2) {
                coordinatorLayout0.onMeasureChild(appBarLayout0, v, v1, 0, v3);
                return true;
            }
            return super.onMeasureChild(coordinatorLayout0, appBarLayout0, v, v1, v2, v3);
        }

        @Override  // q0.c
        public void onNestedPreScroll(CoordinatorLayout coordinatorLayout0, View view0, View view1, int v, int v1, int[] arr_v, int v2) {
            this.onNestedPreScroll(coordinatorLayout0, ((AppBarLayout)view0), view1, v, v1, arr_v, v2);
        }

        public void onNestedPreScroll(CoordinatorLayout coordinatorLayout0, AppBarLayout appBarLayout0, View view0, int v, int v1, int[] arr_v, int v2) {
            int v4;
            int v3;
            if(v1 != 0) {
                if(v1 < 0) {
                    v3 = -appBarLayout0.getTotalScrollRange();
                    v4 = appBarLayout0.getDownNestedPreScrollRange() + v3;
                }
                else {
                    v3 = -appBarLayout0.getUpNestedPreScrollRange();
                    v4 = 0;
                }
                if(v3 != v4) {
                    arr_v[1] = this.g(coordinatorLayout0, appBarLayout0, this.a() - v1, v3, v4);
                }
            }
            if(appBarLayout0.isLiftOnScroll()) {
                appBarLayout0.d(appBarLayout0.e(view0), !appBarLayout0.j);
            }
        }

        @Override  // q0.c
        public void onNestedScroll(CoordinatorLayout coordinatorLayout0, View view0, View view1, int v, int v1, int v2, int v3, int v4, int[] arr_v) {
            this.onNestedScroll(coordinatorLayout0, ((AppBarLayout)view0), view1, v, v1, v2, v3, v4, arr_v);
        }

        public void onNestedScroll(CoordinatorLayout coordinatorLayout0, AppBarLayout appBarLayout0, View view0, int v, int v1, int v2, int v3, int v4, int[] arr_v) {
            if(v3 < 0) {
                int v5 = appBarLayout0.getDownNestedScrollRange();
                arr_v[1] = this.g(coordinatorLayout0, appBarLayout0, this.a() - v3, -v5, 0);
            }
            if(v3 == 0) {
                this.m(coordinatorLayout0, appBarLayout0);
            }
        }

        @Override  // q0.c
        public void onRestoreInstanceState(CoordinatorLayout coordinatorLayout0, View view0, Parcelable parcelable0) {
            this.onRestoreInstanceState(coordinatorLayout0, ((AppBarLayout)view0), parcelable0);
        }

        public void onRestoreInstanceState(CoordinatorLayout coordinatorLayout0, AppBarLayout appBarLayout0, Parcelable parcelable0) {
            if(parcelable0 instanceof SavedState) {
                this.o = (SavedState)parcelable0;
                super.onRestoreInstanceState(coordinatorLayout0, appBarLayout0, ((SavedState)parcelable0).getSuperState());
                return;
            }
            super.onRestoreInstanceState(coordinatorLayout0, appBarLayout0, parcelable0);
            this.o = null;
        }

        @Override  // q0.c
        public Parcelable onSaveInstanceState(CoordinatorLayout coordinatorLayout0, View view0) {
            return this.onSaveInstanceState(coordinatorLayout0, ((AppBarLayout)view0));
        }

        public Parcelable onSaveInstanceState(CoordinatorLayout coordinatorLayout0, AppBarLayout appBarLayout0) {
            Parcelable parcelable0 = super.onSaveInstanceState(coordinatorLayout0, appBarLayout0);
            SavedState appBarLayout$BaseBehavior$SavedState0 = this.k(parcelable0, appBarLayout0);
            return appBarLayout$BaseBehavior$SavedState0 != null ? appBarLayout$BaseBehavior$SavedState0 : parcelable0;
        }

        @Override  // q0.c
        public boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout0, View view0, View view1, View view2, int v, int v1) {
            return this.onStartNestedScroll(coordinatorLayout0, ((AppBarLayout)view0), view1, view2, v, v1);
        }

        public boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout0, AppBarLayout appBarLayout0, View view0, View view1, int v, int v1) {
            boolean z = (v & 2) != 0 && (appBarLayout0.isLiftOnScroll() || appBarLayout0.getTotalScrollRange() != 0 && coordinatorLayout0.getHeight() - view0.getHeight() <= appBarLayout0.getHeight());
            if(z) {
                ValueAnimator valueAnimator0 = this.n;
                if(valueAnimator0 != null) {
                    valueAnimator0.cancel();
                }
            }
            this.p = null;
            this.m = v1;
            return z;
        }

        @Override  // q0.c
        public void onStopNestedScroll(CoordinatorLayout coordinatorLayout0, View view0, View view1, int v) {
            this.onStopNestedScroll(coordinatorLayout0, ((AppBarLayout)view0), view1, v);
        }

        public void onStopNestedScroll(CoordinatorLayout coordinatorLayout0, AppBarLayout appBarLayout0, View view0, int v) {
            if(this.m == 0 || v == 1) {
                this.l(coordinatorLayout0, appBarLayout0);
                if(appBarLayout0.isLiftOnScroll()) {
                    appBarLayout0.d(appBarLayout0.e(view0), !appBarLayout0.j);
                }
            }
            this.p = new WeakReference(view0);
        }

        public void setDragCallback(e e0) {
            this.q = e0;
        }
    }

    public static class Behavior extends BaseBehavior {
        public Behavior() {
            super();
        }

        public Behavior(Context context0, AttributeSet attributeSet0) {
            super(context0, attributeSet0);
        }

        @Override  // Q4.r
        public int getLeftAndRightOffset() {
            return super.getLeftAndRightOffset();
        }

        @Override  // Q4.r
        public int getTopAndBottomOffset() {
            return super.getTopAndBottomOffset();
        }

        @Override  // Q4.r
        public boolean isHorizontalOffsetEnabled() {
            return super.isHorizontalOffsetEnabled();
        }

        @Override  // Q4.r
        public boolean isVerticalOffsetEnabled() {
            return super.isVerticalOffsetEnabled();
        }

        @Override  // Q4.p
        public boolean onInterceptTouchEvent(CoordinatorLayout coordinatorLayout0, View view0, MotionEvent motionEvent0) {
            return super.onInterceptTouchEvent(coordinatorLayout0, view0, motionEvent0);
        }

        @Override  // com.google.android.material.appbar.AppBarLayout$BaseBehavior
        public boolean onLayoutChild(CoordinatorLayout coordinatorLayout0, AppBarLayout appBarLayout0, int v) {
            return super.onLayoutChild(coordinatorLayout0, appBarLayout0, v);
        }

        @Override  // com.google.android.material.appbar.AppBarLayout$BaseBehavior
        public boolean onMeasureChild(CoordinatorLayout coordinatorLayout0, AppBarLayout appBarLayout0, int v, int v1, int v2, int v3) {
            return super.onMeasureChild(coordinatorLayout0, appBarLayout0, v, v1, v2, v3);
        }

        @Override  // com.google.android.material.appbar.AppBarLayout$BaseBehavior
        public void onNestedPreScroll(CoordinatorLayout coordinatorLayout0, AppBarLayout appBarLayout0, View view0, int v, int v1, int[] arr_v, int v2) {
            super.onNestedPreScroll(coordinatorLayout0, appBarLayout0, view0, v, v1, arr_v, v2);
        }

        @Override  // com.google.android.material.appbar.AppBarLayout$BaseBehavior
        public void onNestedScroll(CoordinatorLayout coordinatorLayout0, AppBarLayout appBarLayout0, View view0, int v, int v1, int v2, int v3, int v4, int[] arr_v) {
            super.onNestedScroll(coordinatorLayout0, appBarLayout0, view0, v, v1, v2, v3, v4, arr_v);
        }

        @Override  // com.google.android.material.appbar.AppBarLayout$BaseBehavior
        public void onRestoreInstanceState(CoordinatorLayout coordinatorLayout0, AppBarLayout appBarLayout0, Parcelable parcelable0) {
            super.onRestoreInstanceState(coordinatorLayout0, appBarLayout0, parcelable0);
        }

        @Override  // com.google.android.material.appbar.AppBarLayout$BaseBehavior
        public Parcelable onSaveInstanceState(CoordinatorLayout coordinatorLayout0, AppBarLayout appBarLayout0) {
            return super.onSaveInstanceState(coordinatorLayout0, appBarLayout0);
        }

        @Override  // com.google.android.material.appbar.AppBarLayout$BaseBehavior
        public boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout0, AppBarLayout appBarLayout0, View view0, View view1, int v, int v1) {
            return super.onStartNestedScroll(coordinatorLayout0, appBarLayout0, view0, view1, v, v1);
        }

        @Override  // com.google.android.material.appbar.AppBarLayout$BaseBehavior
        public void onStopNestedScroll(CoordinatorLayout coordinatorLayout0, AppBarLayout appBarLayout0, View view0, int v) {
            super.onStopNestedScroll(coordinatorLayout0, appBarLayout0, view0, v);
        }

        @Override  // Q4.p
        public boolean onTouchEvent(CoordinatorLayout coordinatorLayout0, View view0, MotionEvent motionEvent0) {
            return super.onTouchEvent(coordinatorLayout0, view0, motionEvent0);
        }

        @Override  // com.google.android.material.appbar.AppBarLayout$BaseBehavior
        public void setDragCallback(e e0) {
            super.setDragCallback(e0);
        }

        @Override  // Q4.r
        public void setHorizontalOffsetEnabled(boolean z) {
            super.setHorizontalOffsetEnabled(z);
        }

        @Override  // Q4.r
        public boolean setLeftAndRightOffset(int v) {
            return super.setLeftAndRightOffset(v);
        }

        @Override  // Q4.r
        public boolean setTopAndBottomOffset(int v) {
            return super.setTopAndBottomOffset(v);
        }

        @Override  // Q4.r
        public void setVerticalOffsetEnabled(boolean z) {
            super.setVerticalOffsetEnabled(z);
        }
    }

    public static class ScrollingViewBehavior extends q {
        public ScrollingViewBehavior() {
            super();
        }

        public ScrollingViewBehavior(Context context0, AttributeSet attributeSet0) {
            super(context0, attributeSet0);
            TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, l.ScrollingViewBehavior_Layout);
            this.setOverlayTop(typedArray0.getDimensionPixelSize(l.ScrollingViewBehavior_Layout_behavior_overlapTop, 0));
            typedArray0.recycle();
        }

        @Override  // Q4.q
        public final AppBarLayout c(List list0) {
            int v = list0.size();
            for(int v1 = 0; v1 < v; ++v1) {
                View view0 = (View)list0.get(v1);
                if(view0 instanceof AppBarLayout) {
                    return (AppBarLayout)view0;
                }
            }
            return null;
        }

        @Override  // Q4.q
        public final float d(View view0) {
            if(view0 instanceof AppBarLayout) {
                int v = ((AppBarLayout)view0).getTotalScrollRange();
                int v1 = ((AppBarLayout)view0).getDownNestedPreScrollRange();
                q0.c c0 = ((q0.f)((AppBarLayout)view0).getLayoutParams()).getBehavior();
                int v2 = c0 instanceof BaseBehavior ? ((BaseBehavior)c0).a() : 0;
                if(v1 != 0 && v + v2 <= v1) {
                    return 0.0f;
                }
                int v3 = v - v1;
                return v3 == 0 ? 0.0f : ((float)v2) / ((float)v3) + 1.0f;
            }
            return 0.0f;
        }

        // 去混淆评级： 低(20)
        @Override  // Q4.q
        public final int e(View view0) {
            return view0 instanceof AppBarLayout ? ((AppBarLayout)view0).getTotalScrollRange() : view0.getMeasuredHeight();
        }

        @Override  // Q4.r
        public int getLeftAndRightOffset() {
            return super.getLeftAndRightOffset();
        }

        @Override  // Q4.r
        public int getTopAndBottomOffset() {
            return super.getTopAndBottomOffset();
        }

        @Override  // Q4.r
        public boolean isHorizontalOffsetEnabled() {
            return super.isHorizontalOffsetEnabled();
        }

        @Override  // Q4.r
        public boolean isVerticalOffsetEnabled() {
            return super.isVerticalOffsetEnabled();
        }

        @Override  // q0.c
        public boolean layoutDependsOn(CoordinatorLayout coordinatorLayout0, View view0, View view1) {
            return view1 instanceof AppBarLayout;
        }

        @Override  // q0.c
        public boolean onDependentViewChanged(CoordinatorLayout coordinatorLayout0, View view0, View view1) {
            q0.c c0 = ((q0.f)view1.getLayoutParams()).getBehavior();
            if(c0 instanceof BaseBehavior) {
                G0.offsetTopAndBottom(view0, view1.getBottom() - view0.getTop() + ((BaseBehavior)c0).l + this.g - (this.h == 0 ? 0 : a.clamp(((int)(this.d(view1) * ((float)this.h))), 0, this.h)));
            }
            if(view1 instanceof AppBarLayout && ((AppBarLayout)view1).isLiftOnScroll()) {
                ((AppBarLayout)view1).d(((AppBarLayout)view1).e(view0), !((AppBarLayout)view1).j);
            }
            return false;
        }

        @Override  // q0.c
        public void onDependentViewRemoved(CoordinatorLayout coordinatorLayout0, View view0, View view1) {
            if(view1 instanceof AppBarLayout) {
                G0.removeAccessibilityAction(coordinatorLayout0, m.ACTION_SCROLL_FORWARD.getId());
                G0.removeAccessibilityAction(coordinatorLayout0, m.ACTION_SCROLL_BACKWARD.getId());
                G0.setAccessibilityDelegate(coordinatorLayout0, null);
            }
        }

        @Override  // Q4.r
        public boolean onLayoutChild(CoordinatorLayout coordinatorLayout0, View view0, int v) {
            return super.onLayoutChild(coordinatorLayout0, view0, v);
        }

        @Override  // Q4.q
        public boolean onMeasureChild(CoordinatorLayout coordinatorLayout0, View view0, int v, int v1, int v2, int v3) {
            return super.onMeasureChild(coordinatorLayout0, view0, v, v1, v2, v3);
        }

        @Override  // q0.c
        public boolean onRequestChildRectangleOnScreen(CoordinatorLayout coordinatorLayout0, View view0, Rect rect0, boolean z) {
            AppBarLayout appBarLayout0;
            List list0 = coordinatorLayout0.getDependencies(view0);
            int v = list0.size();
            for(int v1 = 0; true; ++v1) {
                appBarLayout0 = null;
                if(v1 >= v) {
                    break;
                }
                View view1 = (View)list0.get(v1);
                if(view1 instanceof AppBarLayout) {
                    appBarLayout0 = (AppBarLayout)view1;
                    break;
                }
            }
            if(appBarLayout0 != null) {
                Rect rect1 = new Rect(rect0);
                rect1.offset(view0.getLeft(), view0.getTop());
                int v2 = coordinatorLayout0.getWidth();
                int v3 = coordinatorLayout0.getHeight();
                this.e.set(0, 0, v2, v3);
                if(!this.e.contains(rect1)) {
                    appBarLayout0.setExpanded(false, !z);
                    return true;
                }
            }
            return false;
        }

        @Override  // Q4.r
        public void setHorizontalOffsetEnabled(boolean z) {
            super.setHorizontalOffsetEnabled(z);
        }

        @Override  // Q4.r
        public boolean setLeftAndRightOffset(int v) {
            return super.setLeftAndRightOffset(v);
        }

        @Override  // Q4.r
        public boolean setTopAndBottomOffset(int v) {
            return super.setTopAndBottomOffset(v);
        }

        @Override  // Q4.r
        public void setVerticalOffsetEnabled(boolean z) {
            super.setVerticalOffsetEnabled(z);
        }
    }

    public static final int A;
    public int b;
    public int c;
    public int d;
    public int e;
    public boolean f;
    public int g;
    public K1 h;
    public ArrayList i;
    public boolean j;
    public boolean k;
    public boolean l;
    public boolean m;
    public int n;
    public WeakReference o;
    public final boolean p;
    public ValueAnimator q;
    public final ValueAnimator.AnimatorUpdateListener r;
    public final ArrayList s;
    public final long t;
    public final TimeInterpolator u;
    public int[] v;
    public Drawable w;
    public Integer x;
    public final float y;
    public Behavior z;

    static {
        AppBarLayout.A = k.Widget_Design_AppBarLayout;
    }

    public AppBarLayout(Context context0) {
        this(context0, null);
    }

    public AppBarLayout(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, O4.b.appBarLayoutStyle);
    }

    public AppBarLayout(Context context0, AttributeSet attributeSet0, int v) {
        int v1 = AppBarLayout.A;
        super(x5.a.wrap(context0, attributeSet0, v, v1), attributeSet0, v);
        this.c = -1;
        this.d = -1;
        this.e = -1;
        this.g = 0;
        this.s = new ArrayList();
        Context context1 = this.getContext();
        int v2 = 1;
        this.setOrientation(1);
        if(this.getOutlineProvider() == ViewOutlineProvider.BACKGROUND) {
            this.setOutlineProvider(ViewOutlineProvider.BOUNDS);
        }
        Context context2 = this.getContext();
        TypedArray typedArray0 = K.obtainStyledAttributes(context2, attributeSet0, t.a, v, v1, new int[0]);
        try {
            if(typedArray0.hasValue(0)) {
                this.setStateListAnimator(AnimatorInflater.loadStateListAnimator(context2, typedArray0.getResourceId(0, 0)));
            }
        }
        catch(Throwable throwable0) {
            typedArray0.recycle();
            throw throwable0;
        }
        typedArray0.recycle();
        TypedArray typedArray1 = K.obtainStyledAttributes(context1, attributeSet0, l.AppBarLayout, v, v1, new int[0]);
        G0.setBackground(this, typedArray1.getDrawable(l.AppBarLayout_android_background));
        ColorStateList colorStateList0 = m5.d.getColorStateList(context1, typedArray1, l.AppBarLayout_liftOnScrollColor);
        this.p = colorStateList0 != null;
        ColorStateList colorStateList1 = f5.a.getColorStateListOrNull(this.getBackground());
        if(colorStateList1 != null) {
            j j0 = new j();
            j0.setFillColor(colorStateList1);
            if(colorStateList0 == null) {
                j0.initializeElevationOverlay(context1);
                this.r = new Q4.b(0, this, j0);
            }
            else {
                this.r = new Q4.a(this, colorStateList1, colorStateList0, j0, d5.b.getColorOrNull(this.getContext(), O4.b.colorSurface));
            }
            G0.setBackground(this, j0);
        }
        this.t = (long)o.resolveThemeDuration(context1, O4.b.motionDurationMedium2, this.getResources().getInteger(O4.g.app_bar_elevation_anim_duration));
        this.u = o.resolveThemeInterpolator(context1, O4.b.motionEasingStandardInterpolator, P4.a.LINEAR_INTERPOLATOR);
        if(typedArray1.hasValue(l.AppBarLayout_expanded)) {
            if(!typedArray1.getBoolean(l.AppBarLayout_expanded, false)) {
                v2 = 2;
            }
            this.g = v2;
            this.requestLayout();
        }
        if(typedArray1.hasValue(l.AppBarLayout_elevation)) {
            t.a(this, ((float)typedArray1.getDimensionPixelSize(l.AppBarLayout_elevation, 0)));
        }
        if(typedArray1.hasValue(l.AppBarLayout_android_keyboardNavigationCluster)) {
            this.setKeyboardNavigationCluster(typedArray1.getBoolean(l.AppBarLayout_android_keyboardNavigationCluster, false));
        }
        if(typedArray1.hasValue(l.AppBarLayout_android_touchscreenBlocksFocus)) {
            this.setTouchscreenBlocksFocus(typedArray1.getBoolean(l.AppBarLayout_android_touchscreenBlocksFocus, false));
        }
        this.y = this.getResources().getDimension(O4.d.design_appbar_elevation);
        this.m = typedArray1.getBoolean(l.AppBarLayout_liftOnScroll, false);
        this.n = typedArray1.getResourceId(l.AppBarLayout_liftOnScrollTargetViewId, -1);
        this.setStatusBarForeground(typedArray1.getDrawable(l.AppBarLayout_statusBarForeground));
        typedArray1.recycle();
        G0.setOnApplyWindowInsetsListener(this, new Q4.c(this));
    }

    public static g a(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        if(viewGroup$LayoutParams0 instanceof LinearLayout.LayoutParams) {
            return new g(((LinearLayout.LayoutParams)viewGroup$LayoutParams0));
        }
        return viewGroup$LayoutParams0 instanceof ViewGroup.MarginLayoutParams ? new g(((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0)) : new g(viewGroup$LayoutParams0);
    }

    public void addLiftOnScrollListener(h h0) {
        this.s.add(h0);
    }

    public void addOnOffsetChangedListener(Q4.d d0) {
        if(this.i == null) {
            this.i = new ArrayList();
        }
        if(d0 != null && !this.i.contains(d0)) {
            this.i.add(d0);
        }
    }

    public void addOnOffsetChangedListener(i i0) {
        this.addOnOffsetChangedListener(i0);
    }

    public final void b() {
        SavedState appBarLayout$BaseBehavior$SavedState0 = this.z == null || this.c == -1 || this.g != 0 ? null : this.z.k(AbsSavedState.EMPTY_STATE, this);
        this.c = -1;
        this.d = -1;
        this.e = -1;
        if(appBarLayout$BaseBehavior$SavedState0 != null) {
            Behavior appBarLayout$Behavior0 = this.z;
            if(appBarLayout$Behavior0.o == null) {
                appBarLayout$Behavior0.o = appBarLayout$BaseBehavior$SavedState0;
            }
        }
    }

    public final void c(int v) {
        this.b = v;
        if(!this.willNotDraw()) {
            G0.postInvalidateOnAnimation(this);
        }
        ArrayList arrayList0 = this.i;
        if(arrayList0 != null) {
            int v1 = arrayList0.size();
            for(int v2 = 0; v2 < v1; ++v2) {
                Q4.d d0 = (Q4.d)this.i.get(v2);
                if(d0 != null) {
                    d0.onOffsetChanged(this, v);
                }
            }
        }
    }

    @Override  // android.widget.LinearLayout
    public final boolean checkLayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        return viewGroup$LayoutParams0 instanceof g;
    }

    public void clearLiftOnScrollListener() {
        this.s.clear();
    }

    public final boolean d(boolean z, boolean z1) {
        if(z1 && this.l != z) {
            float f = 0.0f;
            this.l = z;
            this.refreshDrawableState();
            if(this.getBackground() instanceof j) {
                if(this.p) {
                    if(z) {
                        f = 1.0f;
                    }
                    this.f((z ? 0.0f : 1.0f), f);
                    return true;
                }
                if(this.m) {
                    float f1 = this.y;
                    if(z) {
                        f = f1;
                    }
                    this.f((z ? 0.0f : f1), f);
                }
            }
            return true;
        }
        return false;
    }

    @Override  // android.view.View
    public void draw(Canvas canvas0) {
        super.draw(canvas0);
        if(this.w != null && this.getTopInset() > 0) {
            int v = canvas0.save();
            canvas0.translate(0.0f, ((float)(-this.b)));
            this.w.draw(canvas0);
            canvas0.restoreToCount(v);
        }
    }

    @Override  // android.view.ViewGroup
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] arr_v = this.getDrawableState();
        Drawable drawable0 = this.w;
        if(drawable0 != null && drawable0.isStateful() && drawable0.setState(arr_v)) {
            this.invalidateDrawable(drawable0);
        }
    }

    public final boolean e(View view0) {
        View view1 = null;
        if(this.o == null) {
            int v = this.n;
            if(v != -1) {
                View view2 = view0 == null ? null : view0.findViewById(v);
                if(view2 == null && this.getParent() instanceof ViewGroup) {
                    view2 = ((ViewGroup)this.getParent()).findViewById(this.n);
                }
                if(view2 != null) {
                    this.o = new WeakReference(view2);
                }
            }
        }
        WeakReference weakReference0 = this.o;
        if(weakReference0 != null) {
            view1 = (View)weakReference0.get();
        }
        if(view1 != null) {
            view0 = view1;
        }
        return view0 != null && (view0.canScrollVertically(-1) || view0.getScrollY() > 0);
    }

    public final void f(float f, float f1) {
        ValueAnimator valueAnimator0 = this.q;
        if(valueAnimator0 != null) {
            valueAnimator0.cancel();
        }
        ValueAnimator valueAnimator1 = ValueAnimator.ofFloat(new float[]{f, f1});
        this.q = valueAnimator1;
        valueAnimator1.setDuration(this.t);
        this.q.setInterpolator(this.u);
        ValueAnimator.AnimatorUpdateListener valueAnimator$AnimatorUpdateListener0 = this.r;
        if(valueAnimator$AnimatorUpdateListener0 != null) {
            this.q.addUpdateListener(valueAnimator$AnimatorUpdateListener0);
        }
        this.q.start();
    }

    @Override  // android.widget.LinearLayout
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new g(-1, -2);
    }

    @Override  // android.widget.LinearLayout
    public final LinearLayout.LayoutParams generateDefaultLayoutParams() {
        return new g(-1, -2);
    }

    public g generateLayoutParams(AttributeSet attributeSet0) {
        return new g(this.getContext(), attributeSet0);
    }

    @Override  // android.widget.LinearLayout
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet0) {
        return this.generateLayoutParams(attributeSet0);
    }

    @Override  // android.widget.LinearLayout
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        return AppBarLayout.a(viewGroup$LayoutParams0);
    }

    @Override  // android.widget.LinearLayout
    public LinearLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet0) {
        return this.generateLayoutParams(attributeSet0);
    }

    @Override  // android.widget.LinearLayout
    public final LinearLayout.LayoutParams generateLayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        return AppBarLayout.a(viewGroup$LayoutParams0);
    }

    @Override  // q0.b
    public q0.c getBehavior() {
        Behavior appBarLayout$Behavior0 = new Behavior();
        this.z = appBarLayout$Behavior0;
        return appBarLayout$Behavior0;
    }

    public int getDownNestedPreScrollRange() {
        int v6;
        int v = this.d;
        if(v != -1) {
            return v;
        }
        int v1 = this.getChildCount() - 1;
        int v2 = 0;
        while(v1 >= 0) {
            View view0 = this.getChildAt(v1);
            if(view0.getVisibility() != 8) {
                g g0 = (g)view0.getLayoutParams();
                int v3 = view0.getMeasuredHeight();
                int v4 = g0.a;
                if((v4 & 5) == 5) {
                    int v5 = g0.topMargin + g0.bottomMargin;
                    if((v4 & 8) == 0) {
                        v6 = (v4 & 2) == 0 ? v5 + v3 : v3 - G0.getMinimumHeight(view0) + v5;
                    }
                    else {
                        v6 = G0.getMinimumHeight(view0) + v5;
                    }
                    if(v1 == 0 && G0.getFitsSystemWindows(view0)) {
                        v6 = Math.min(v6, v3 - this.getTopInset());
                    }
                    v2 += v6;
                }
                else {
                    if(v2 <= 0) {
                        goto label_22;
                    }
                    break;
                }
            }
        label_22:
            --v1;
        }
        int v7 = Math.max(0, v2);
        this.d = v7;
        return v7;
    }

    public int getDownNestedScrollRange() {
        int v = this.e;
        if(v != -1) {
            return v;
        }
        int v1 = this.getChildCount();
        int v3 = 0;
        for(int v2 = 0; v2 < v1; ++v2) {
            View view0 = this.getChildAt(v2);
            if(view0.getVisibility() != 8) {
                g g0 = (g)view0.getLayoutParams();
                int v4 = view0.getMeasuredHeight();
                int v5 = g0.topMargin + g0.bottomMargin + v4;
                int v6 = g0.a;
                if((v6 & 1) == 0) {
                    break;
                }
                v3 += v5;
                if((v6 & 2) != 0) {
                    v3 -= G0.getMinimumHeight(view0);
                    break;
                }
            }
        }
        int v7 = Math.max(0, v3);
        this.e = v7;
        return v7;
    }

    public int getLiftOnScrollTargetViewId() {
        return this.n;
    }

    public j getMaterialShapeBackground() {
        Drawable drawable0 = this.getBackground();
        return drawable0 instanceof j ? ((j)drawable0) : null;
    }

    public final int getMinimumHeightForVisibleOverlappingContent() {
        int v = this.getTopInset();
        int v1 = G0.getMinimumHeight(this);
        if(v1 != 0) {
            return v1 * 2 + v;
        }
        int v2 = this.getChildCount();
        v1 = v2 < 1 ? 0 : G0.getMinimumHeight(this.getChildAt(v2 - 1));
        return v1 == 0 ? this.getHeight() / 3 : v1 * 2 + v;
    }

    public int getPendingAction() {
        return this.g;
    }

    public Drawable getStatusBarForeground() {
        return this.w;
    }

    @Deprecated
    public float getTargetElevation() {
        return 0.0f;
    }

    public final int getTopInset() {
        return this.h == null ? 0 : this.h.getSystemWindowInsetTop();
    }

    public final int getTotalScrollRange() {
        int v = this.c;
        if(v != -1) {
            return v;
        }
        int v1 = this.getChildCount();
        int v3 = 0;
        for(int v2 = 0; v2 < v1; ++v2) {
            View view0 = this.getChildAt(v2);
            if(view0.getVisibility() != 8) {
                g g0 = (g)view0.getLayoutParams();
                int v4 = view0.getMeasuredHeight();
                int v5 = g0.a;
                if((v5 & 1) == 0) {
                    break;
                }
                int v6 = v4 + g0.topMargin + g0.bottomMargin + v3;
                v3 = v2 != 0 || !G0.getFitsSystemWindows(view0) ? v4 + g0.topMargin + g0.bottomMargin + v3 : v6 - this.getTopInset();
                if((v5 & 2) != 0) {
                    v3 -= G0.getMinimumHeight(view0);
                    break;
                }
            }
        }
        int v7 = Math.max(0, v3);
        this.c = v7;
        return v7;
    }

    public int getUpNestedPreScrollRange() {
        return this.getTotalScrollRange();
    }

    public boolean isLiftOnScroll() {
        return this.m;
    }

    public boolean isLifted() {
        return this.l;
    }

    @Override  // android.view.ViewGroup
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        q5.k.setParentAbsoluteElevation(this);
    }

    @Override  // android.view.ViewGroup
    public final int[] onCreateDrawableState(int v) {
        if(this.v == null) {
            this.v = new int[4];
        }
        int[] arr_v = this.v;
        int[] arr_v1 = super.onCreateDrawableState(v + arr_v.length);
        boolean z = this.k;
        arr_v[0] = z ? O4.b.state_liftable : -O4.b.state_liftable;
        arr_v[1] = !z || !this.l ? -O4.b.state_lifted : O4.b.state_lifted;
        arr_v[2] = z ? O4.b.state_collapsible : -O4.b.state_collapsible;
        arr_v[3] = !z || !this.l ? -O4.b.state_collapsed : O4.b.state_collapsed;
        return View.mergeDrawableStates(arr_v1, arr_v);
    }

    @Override  // android.view.ViewGroup
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        WeakReference weakReference0 = this.o;
        if(weakReference0 != null) {
            weakReference0.clear();
        }
        this.o = null;
    }

    @Override  // android.widget.LinearLayout
    public final void onLayout(boolean z, int v, int v1, int v2, int v3) {
        super.onLayout(z, v, v1, v2, v3);
        boolean z1 = false;
        if(G0.getFitsSystemWindows(this) && this.getChildCount() > 0) {
            View view0 = this.getChildAt(0);
            if(view0.getVisibility() != 8 && !G0.getFitsSystemWindows(view0)) {
                int v4 = this.getTopInset();
                for(int v5 = this.getChildCount() - 1; v5 >= 0; --v5) {
                    G0.offsetTopAndBottom(this.getChildAt(v5), v4);
                }
            }
        }
        this.b();
        this.f = false;
        int v6 = this.getChildCount();
        for(int v7 = 0; v7 < v6; ++v7) {
            if(((g)this.getChildAt(v7).getLayoutParams()).getScrollInterpolator() != null) {
                this.f = true;
                break;
            }
        }
        Drawable drawable0 = this.w;
        if(drawable0 != null) {
            drawable0.setBounds(0, 0, this.getWidth(), this.getTopInset());
        }
        if(!this.j) {
            if(this.m) {
            label_34:
                z1 = true;
            }
            else {
                int v8 = this.getChildCount();
                int v9 = 0;
                while(v9 < v8) {
                    int v10 = ((g)this.getChildAt(v9).getLayoutParams()).a;
                    if((v10 & 1) == 1 && (v10 & 10) != 0) {
                        goto label_34;
                    }
                    ++v9;
                }
            }
            if(this.k != z1) {
                this.k = z1;
                this.refreshDrawableState();
            }
        }
    }

    @Override  // android.widget.LinearLayout
    public final void onMeasure(int v, int v1) {
        super.onMeasure(v, v1);
        int v2 = View.MeasureSpec.getMode(v1);
        if(v2 != 0x40000000 && G0.getFitsSystemWindows(this) && this.getChildCount() > 0) {
            View view0 = this.getChildAt(0);
            if(view0.getVisibility() != 8 && !G0.getFitsSystemWindows(view0)) {
                int v3 = this.getMeasuredHeight();
                switch(v2) {
                    case 0x80000000: {
                        int v4 = this.getMeasuredHeight();
                        v3 = a.clamp(this.getTopInset() + v4, 0, View.MeasureSpec.getSize(v1));
                        break;
                    }
                    case 0: {
                        v3 += this.getTopInset();
                    }
                }
                this.setMeasuredDimension(this.getMeasuredWidth(), v3);
            }
        }
        this.b();
    }

    public boolean removeLiftOnScrollListener(h h0) {
        return this.s.remove(h0);
    }

    public void removeOnOffsetChangedListener(Q4.d d0) {
        ArrayList arrayList0 = this.i;
        if(arrayList0 != null && d0 != null) {
            arrayList0.remove(d0);
        }
    }

    public void removeOnOffsetChangedListener(i i0) {
        this.removeOnOffsetChangedListener(i0);
    }

    @Override  // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        q5.k.setElevation(this, f);
    }

    public void setExpanded(boolean z) {
        this.setExpanded(z, G0.isLaidOut(this));
    }

    public void setExpanded(boolean z, boolean z1) {
        this.g = (z ? 1 : 2) | (z1 ? 4 : 0) | 8;
        this.requestLayout();
    }

    public void setLiftOnScroll(boolean z) {
        this.m = z;
    }

    public void setLiftOnScrollTargetView(View view0) {
        this.n = -1;
        if(view0 == null) {
            WeakReference weakReference0 = this.o;
            if(weakReference0 != null) {
                weakReference0.clear();
            }
            this.o = null;
            return;
        }
        this.o = new WeakReference(view0);
    }

    public void setLiftOnScrollTargetViewId(int v) {
        this.n = v;
        WeakReference weakReference0 = this.o;
        if(weakReference0 != null) {
            weakReference0.clear();
        }
        this.o = null;
    }

    public boolean setLiftable(boolean z) {
        this.j = true;
        if(this.k != z) {
            this.k = z;
            this.refreshDrawableState();
            return true;
        }
        return false;
    }

    public void setLiftableOverrideEnabled(boolean z) {
        this.j = z;
    }

    public boolean setLifted(boolean z) {
        return this.d(z, true);
    }

    @Override  // android.widget.LinearLayout
    public void setOrientation(int v) {
        if(v != 1) {
            throw new IllegalArgumentException("AppBarLayout is always vertical and does not support horizontal orientation");
        }
        super.setOrientation(1);
    }

    public void setStatusBarForeground(Drawable drawable0) {
        Integer integer0 = null;
        Drawable drawable1 = this.w;
        if(drawable1 != drawable0) {
            if(drawable1 != null) {
                drawable1.setCallback(null);
            }
            Drawable drawable2 = drawable0 == null ? null : drawable0.mutate();
            this.w = drawable2;
            if(drawable2 instanceof j) {
                integer0 = ((j)drawable2).getResolvedTintColor();
            }
            else {
                ColorStateList colorStateList0 = f5.a.getColorStateListOrNull(drawable2);
                if(colorStateList0 != null) {
                    integer0 = colorStateList0.getDefaultColor();
                }
            }
            this.x = integer0;
            Drawable drawable3 = this.w;
            int v = 0;
            if(drawable3 != null) {
                if(drawable3.isStateful()) {
                    this.w.setState(this.getDrawableState());
                }
                y0.c.setLayoutDirection(this.w, G0.getLayoutDirection(this));
                this.w.setVisible(this.getVisibility() == 0, false);
                this.w.setCallback(this);
            }
            if(this.w != null && this.getTopInset() > 0) {
                v = 1;
            }
            this.setWillNotDraw(((boolean)(v ^ 1)));
            G0.postInvalidateOnAnimation(this);
        }
    }

    public void setStatusBarForegroundColor(int v) {
        this.setStatusBarForeground(new ColorDrawable(v));
    }

    public void setStatusBarForegroundResource(int v) {
        this.setStatusBarForeground(m.a.getDrawable(this.getContext(), v));
    }

    @Deprecated
    public void setTargetElevation(float f) {
        t.a(this, f);
    }

    @Override  // android.view.View
    public void setVisibility(int v) {
        super.setVisibility(v);
        Drawable drawable0 = this.w;
        if(drawable0 != null) {
            drawable0.setVisible(v == 0, false);
        }
    }

    @Override  // android.view.View
    public final boolean verifyDrawable(Drawable drawable0) {
        return super.verifyDrawable(drawable0) || drawable0 == this.w;
    }
}

