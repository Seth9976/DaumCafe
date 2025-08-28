package com.kakao.emoticon.ui.widget;

import B6.d;
import B6.f;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View.MeasureSpec;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.ProgressBar;
import androidx.core.view.G0;
import androidx.core.view.S;
import androidx.core.view.V;
import androidx.core.view.W;
import androidx.core.view.Z;
import androidx.core.view.a0;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import u0.h;

public class EmoticonPullToRefreshLayout extends ViewGroup implements V, Z {
    // 部分失败：枚举糖化
    // 枚举按原样呈现，而不是糖化为Java 5枚举。
    public static final class LoadingDrawbleType extends Enum {
        private static final LoadingDrawbleType[] $VALUES;
        public static final enum LoadingDrawbleType APEACH;
        public static final enum LoadingDrawbleType CON;
        private static final Random RANDOM;
        private static final int SIZE;
        public static final enum LoadingDrawbleType TUBE;
        private static final List VALUES;
        final int resId;

        static {
            LoadingDrawbleType.CON = new LoadingDrawbleType("CON", 0, d.loading_store_con_anim);
            LoadingDrawbleType.APEACH = new LoadingDrawbleType("APEACH", 1, d.loading_store_apeach_anim);
            LoadingDrawbleType.TUBE = new LoadingDrawbleType("TUBE", 2, d.loading_store_tube_anim);
            LoadingDrawbleType.$VALUES = new LoadingDrawbleType[]{LoadingDrawbleType.CON, LoadingDrawbleType.APEACH, LoadingDrawbleType.TUBE};
            List list0 = Collections.unmodifiableList(Arrays.asList(((LoadingDrawbleType[])LoadingDrawbleType.$VALUES.clone())));
            LoadingDrawbleType.VALUES = list0;
            LoadingDrawbleType.SIZE = list0.size();
            LoadingDrawbleType.RANDOM = new Random();
        }

        private LoadingDrawbleType(String s, int v, int v1) {
            super(s, v);
            this.resId = v1;
        }

        public static LoadingDrawbleType getRandomType() {
            int v = LoadingDrawbleType.RANDOM.nextInt(LoadingDrawbleType.SIZE);
            return (LoadingDrawbleType)LoadingDrawbleType.VALUES.get(v);
        }

        public int getResId() {
            return this.resId;
        }

        public static LoadingDrawbleType valueOf(String s) {
            return (LoadingDrawbleType)Enum.valueOf(LoadingDrawbleType.class, s);
        }

        public static LoadingDrawbleType[] values() [...] // Inlined contents
    }

    public final int A;
    public final int B;
    public boolean C;
    public final k D;
    public static final int DIRECTION_ALL = 3;
    public static final int DIRECTION_BOTTOM = 2;
    public static final int DIRECTION_NONE = 0;
    public static final int DIRECTION_TOP = 1;
    public final m E;
    public final n F;
    public static final int[] G;
    public static LoadingDrawbleType H;
    public int b;
    public int c;
    public View d;
    public o e;
    public boolean f;
    public final int g;
    public float h;
    public float i;
    public final a0 j;
    public final W k;
    public final int[] l;
    public int m;
    public float n;
    public float o;
    public float p;
    public boolean q;
    public int r;
    public boolean s;
    public final DecelerateInterpolator t;
    public final ProgressBar u;
    public int v;
    public int w;
    public int x;
    public final float y;
    public boolean z;

    static {
        EmoticonPullToRefreshLayout.G = new int[]{0x101000E};
        EmoticonPullToRefreshLayout.H = LoadingDrawbleType.CON;
    }

    public EmoticonPullToRefreshLayout(Context context0) {
        this(context0, null);
    }

    public EmoticonPullToRefreshLayout(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.b = 1;
        this.c = 0;
        this.h = -1.0f;
        this.l = new int[2];
        this.r = -1;
        this.v = -1;
        this.C = true;
        this.D = new k(this);
        this.E = new m(this);
        this.F = new n(this);
        this.g = ViewConfiguration.get(context0).getScaledTouchSlop();
        this.setWillNotDraw(false);
        this.t = new DecelerateInterpolator(2.0f);
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, EmoticonPullToRefreshLayout.G);
        this.setEnabled(typedArray0.getBoolean(0, true));
        typedArray0.recycle();
        this.u = (ProgressBar)View.inflate(this.getContext(), f.emoticon_circle_progress, null);
        EmoticonPullToRefreshLayout.H = LoadingDrawbleType.getRandomType();
        Drawable drawable0 = h.getDrawable(this.getContext(), EmoticonPullToRefreshLayout.H.getResId());
        this.u.setIndeterminateDrawable(drawable0);
        this.u.setIndeterminate(false);
        this.u.setVisibility(8);
        DisplayMetrics displayMetrics0 = this.getResources().getDisplayMetrics();
        this.A = drawable0.getIntrinsicWidth();
        this.B = drawable0.getIntrinsicHeight();
        this.y = displayMetrics0.density * 62.0f;
        this.h = displayMetrics0.density * 62.0f;
        this.addView(this.u);
        G0.setChildrenDrawingOrderEnabled(this, true);
        this.j = new a0(this);
        this.k = new W(this);
        this.setNestedScrollingEnabled(true);
    }

    public final void a(int v, k k0) {
        this.w = v;
        this.F.reset();
        this.F.setDuration(200L);
        this.F.setInterpolator(this.t);
        l l0 = new l(this, k0);
        this.F.setAnimationListener(l0);
        this.clearAnimation();
        this.startAnimation(this.F);
    }

    public final void b() {
        if(this.d == null) {
            for(int v = 0; v < this.getChildCount(); ++v) {
                View view0 = this.getChildAt(v);
                if(!view0.equals(this.u)) {
                    this.d = view0;
                    return;
                }
            }
        }
    }

    public final void c(float f) {
        if(this.C && Math.abs(f) > Math.abs(this.h)) {
            this.e(true, true);
            return;
        }
        this.f = false;
        this.u.setProgress(0);
        this.u.setTag(0);
        this.a(this.m, null);
        this.setCurrentDirection(0);
    }

    public boolean canChildScrollDown() {
        return G0.canScrollVertically(this.d, 1);
    }

    public boolean canChildScrollUp() {
        return G0.canScrollVertically(this.d, -1);
    }

    public final void d(float f) {
        int v1;
        float f1 = Math.min(1.0f, Math.abs(f / this.h));
        float f2 = this.y;
        float f3 = Math.max(0.0f, Math.min(Math.abs(f) - this.h, f2 * 2.0f) / f2);
        float f4 = ((float)(((double)(f3 / 4.0f)) - Math.pow(f3 / 4.0f, 2.0))) * 2.0f * f2 * 2.0f;
        int v = this.c;
        if(v == 1) {
            v1 = this.x + ((int)(f2 * f1 + f4));
            goto label_10;
        }
        else if(v == 2) {
            v1 = this.x - ((int)(f2 * f1 + f4));
        label_10:
            if(this.u.getVisibility() != 0) {
                this.u.setVisibility(0);
            }
            if(!this.u.isIndeterminate()) {
                this.u.setIndeterminate(true);
            }
            this.u.setTag(((int)(f1 * 100.0f)));
            this.invalidate();
            this.f(v1 - this.m);
        }
    }

    @Override  // androidx.core.view.V, android.view.View
    public boolean dispatchNestedFling(float f, float f1, boolean z) {
        return this.k.dispatchNestedFling(f, f1, z);
    }

    @Override  // androidx.core.view.V, android.view.View
    public boolean dispatchNestedPreFling(float f, float f1) {
        return this.k.dispatchNestedPreFling(f, f1);
    }

    @Override  // androidx.core.view.V, android.view.View
    public boolean dispatchNestedPreScroll(int v, int v1, int[] arr_v, int[] arr_v1) {
        return this.k.dispatchNestedPreScroll(v, v1, arr_v, arr_v1);
    }

    @Override  // androidx.core.view.V, android.view.View
    public boolean dispatchNestedScroll(int v, int v1, int v2, int v3, int[] arr_v) {
        return this.k.dispatchNestedScroll(v, v1, v2, v3, arr_v);
    }

    public final void e(boolean z, boolean z1) {
        if(this.f != z) {
            this.z = z1;
            this.b();
            this.f = z;
            k k0 = this.D;
            if(z) {
                this.w = this.m;
                m m0 = this.E;
                m0.reset();
                m0.setDuration(200L);
                m0.setInterpolator(this.t);
                if(k0 != null) {
                    m0.setAnimationListener(k0);
                }
                this.clearAnimation();
                this.startAnimation(m0);
                return;
            }
            this.a(this.m, k0);
        }
    }

    public final void f(int v) {
        this.u.bringToFront();
        this.u.offsetTopAndBottom(v);
        this.m = this.u.getTop();
        this.d.offsetTopAndBottom(v);
    }

    @Override  // android.view.ViewGroup
    public final int getChildDrawingOrder(int v, int v1) {
        int v2 = this.v;
        if(v2 < 0) {
            return v1;
        }
        if(v1 == v - 1) {
            return v2;
        }
        return v1 < v2 ? v1 : v1 + 1;
    }

    public int getDirection() {
        return this.b;
    }

    public LoadingDrawbleType getLoadingDrawbleType() {
        return EmoticonPullToRefreshLayout.H;
    }

    @Override  // android.view.ViewGroup, androidx.core.view.Z
    public int getNestedScrollAxes() {
        return this.j.getNestedScrollAxes();
    }

    public int getProgressCircleDiameter() {
        return this.u == null ? 0 : this.u.getMeasuredHeight();
    }

    @Override  // androidx.core.view.V, android.view.View
    public boolean hasNestedScrollingParent() {
        return this.k.hasNestedScrollingParent();
    }

    @Override  // androidx.core.view.V, android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.k.isNestedScrollingEnabled();
    }

    public boolean isRefreshing(int v) {
        return this.f;
    }

    @Override  // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent0) {
        this.b();
        int v = 1;
        if(!this.f && !this.s) {
            if(this.isEnabled() && (!this.canChildScrollUp() || !this.canChildScrollDown()) && (this.b != 1 || !this.canChildScrollUp()) && (this.b != 2 || !this.canChildScrollDown())) {
                int v1 = S.getActionMasked(motionEvent0);
                switch(v1) {
                    case 0: {
                        int v2 = S.getPointerId(motionEvent0, 0);
                        this.r = v2;
                        this.q = false;
                        int v3 = S.findPointerIndex(motionEvent0, v2);
                        float f = v3 >= 0 ? S.getY(motionEvent0, v3) : -1.0f;
                        int v4 = S.findPointerIndex(motionEvent0, this.r);
                        this.o = v4 >= 0 ? S.getX(motionEvent0, v4) : -1.0f;
                        if(f == -1.0f) {
                            return false;
                        }
                        this.p = f;
                        return this.q;
                    }
                    case 2: {
                        int v6 = this.r;
                        if(v6 == -1) {
                            return false;
                        }
                        int v7 = S.findPointerIndex(motionEvent0, v6);
                        float f1 = v7 >= 0 ? S.getX(motionEvent0, v7) : -1.0f;
                        int v8 = S.findPointerIndex(motionEvent0, this.r);
                        float f2 = v8 >= 0 ? S.getY(motionEvent0, v8) : -1.0f;
                        if(f2 == -1.0f) {
                            return false;
                        }
                        float f3 = f2 - this.p;
                        if(Math.abs(f3) < Math.abs(f1 - this.o)) {
                            return false;
                        }
                        float f4 = (float)this.g;
                        if(Math.abs(f3) > f4 && !this.q) {
                            if(f3 > 0.0f) {
                                int v9 = this.b;
                                if(v9 == 2) {
                                    return false;
                                }
                                if(v9 == 3 && this.canChildScrollUp()) {
                                    return false;
                                }
                                this.setCurrentDirection(1);
                                this.n = this.p + f4;
                            }
                            else {
                                int v10 = this.b;
                                if(v10 == 1) {
                                    return false;
                                }
                                if(v10 == 3 && this.canChildScrollDown()) {
                                    return false;
                                }
                                this.setCurrentDirection(2);
                                this.n = this.p - f4;
                            }
                            this.q = true;
                            return this.q;
                        }
                        break;
                    }
                    case 1: 
                    case 3: {
                        this.q = false;
                        this.r = -1;
                        return this.q;
                    label_21:
                        if(v1 == 6) {
                            int v5 = S.getActionIndex(motionEvent0);
                            if(S.getPointerId(motionEvent0, v5) == this.r) {
                                if(v5 != 0) {
                                    v = 0;
                                }
                                this.r = S.getPointerId(motionEvent0, v);
                                return this.q;
                            }
                        }
                        break;
                    }
                    default: {
                        goto label_21;
                    }
                }
                return this.q;
            }
            return false;
        }
        return true;
    }

    @Override  // android.view.ViewGroup
    public final void onLayout(boolean z, int v, int v1, int v2, int v3) {
        int v4 = this.getMeasuredWidth();
        int v5 = this.getMeasuredHeight();
        if(this.getChildCount() == 0) {
            return;
        }
        if(this.d == null) {
            this.b();
        }
        View view0 = this.d;
        if(view0 == null) {
            return;
        }
        int v6 = this.getPaddingLeft();
        int v7 = this.getPaddingTop() + this.m - this.x;
        view0.layout(v6, v7, v4 - this.getPaddingLeft() - this.getPaddingRight() + v6, v5 - this.getPaddingTop() - this.getPaddingBottom() + v7);
        int v8 = this.u.getMeasuredWidth();
        int v9 = this.u.getMeasuredHeight();
        if(this.getLoadingDrawbleType() != LoadingDrawbleType.APEACH && !this.f) {
            if(this.u.getTag() == null) {
                return;
            }
            float f = (float)(v4 - v8);
            int v10 = (int)(f - (f - ((float)(v4 / 2 - v8 / 2))) / 100.0f * ((float)(((int)(((Integer)this.u.getTag()))))));
            this.u.layout(v10, this.m, v8 + v10, v9 + this.m);
            return;
        }
        this.u.layout(v4 / 2 - v8 / 2, this.m, v4 / 2 + v8 / 2, v9 + this.m);
    }

    @Override  // android.view.View
    public void onMeasure(int v, int v1) {
        super.onMeasure(v, v1);
        if(this.d == null) {
            this.b();
        }
        View view0 = this.d;
        if(view0 == null) {
            return;
        }
        view0.measure(View.MeasureSpec.makeMeasureSpec(this.getMeasuredWidth() - this.getPaddingLeft() - this.getPaddingRight(), 0x40000000), View.MeasureSpec.makeMeasureSpec(this.getMeasuredHeight() - this.getPaddingTop() - this.getPaddingBottom(), 0x40000000));
        int v2 = View.MeasureSpec.makeMeasureSpec(this.A, 0x40000000);
        int v3 = View.MeasureSpec.makeMeasureSpec(this.B, 0x40000000);
        this.u.measure(v2, v3);
        this.v = -1;
        for(int v4 = 0; v4 < this.getChildCount(); ++v4) {
            if(this.getChildAt(v4) == this.u) {
                this.v = v4;
                return;
            }
        }
    }

    @Override  // android.view.ViewGroup, androidx.core.view.Z
    public boolean onNestedFling(View view0, float f, float f1, boolean z) {
        return false;
    }

    @Override  // android.view.ViewGroup, androidx.core.view.Z
    public boolean onNestedPreFling(View view0, float f, float f1) {
        return false;
    }

    @Override  // android.view.ViewGroup, androidx.core.view.Z
    public void onNestedPreScroll(View view0, int v, int v1, int[] arr_v) {
        if(v1 > 0) {
            float f = this.i;
            if(f <= 0.0f) {
                goto label_10;
            }
            else if(((float)v1) > f) {
                arr_v[1] = v1 - ((int)f);
                this.i = 0.0f;
                this.d(this.i);
            }
            else {
                this.i = f - ((float)v1);
                arr_v[1] = v1;
                this.d(this.i);
            }
        }
        else {
        label_10:
            if(v1 < 0) {
                float f1 = this.i;
                if(f1 < 0.0f) {
                    if(((float)v1) < f1) {
                        arr_v[1] = v1 - ((int)f1);
                        this.i = 0.0f;
                    }
                    else {
                        this.i = f1 - ((float)v1);
                        arr_v[1] = v1;
                    }
                    this.d(this.i);
                }
            }
        }
        int[] arr_v1 = this.l;
        if(this.dispatchNestedPreScroll(v - arr_v[0], v1 - arr_v[1], arr_v1, null)) {
            arr_v[0] += arr_v1[0];
            arr_v[1] += arr_v1[1];
        }
    }

    @Override  // android.view.ViewGroup, androidx.core.view.Z
    public void onNestedScroll(View view0, int v, int v1, int v2, int v3) {
        if(v3 < 0 && this.b != 2) {
            this.i += (float)Math.abs(v3);
            this.setCurrentDirection(1);
            this.d(this.i);
        }
        else if(v3 > 0 && this.b != 1) {
            this.i -= (float)v3;
            this.setCurrentDirection(2);
            this.d(this.i);
        }
        this.dispatchNestedScroll(v, v1, v2, v, null);
    }

    @Override  // android.view.ViewGroup, androidx.core.view.Z
    public void onNestedScrollAccepted(View view0, View view1, int v) {
        this.j.onNestedScrollAccepted(view0, view1, v);
        this.i = 0.0f;
    }

    @Override  // android.view.ViewGroup, androidx.core.view.Z
    public boolean onStartNestedScroll(View view0, View view1, int v) {
        if(this.isEnabled() && (v & 2) != 0) {
            this.startNestedScroll(v & 2);
            return true;
        }
        return false;
    }

    @Override  // android.view.ViewGroup, androidx.core.view.Z
    public void onStopNestedScroll(View view0) {
        this.j.onStopNestedScroll(view0);
        if(Math.abs(this.i) > 0.0f) {
            this.c(this.i);
            this.i = 0.0f;
        }
        this.stopNestedScroll();
    }

    @Override  // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent0) {
        int v = 0;
        if(!this.f && !this.s && this.isEnabled() && (this.b != 1 || !this.canChildScrollUp()) && (this.b != 2 || !this.canChildScrollDown())) {
            int v1 = S.getActionMasked(motionEvent0);
            if(v1 == 0) {
                this.r = S.getPointerId(motionEvent0, 0);
                this.q = false;
            }
            else {
                switch(v1) {
                    case 2: {
                        int v3 = S.findPointerIndex(motionEvent0, this.r);
                        if(v3 < 0) {
                            return false;
                        }
                        float f1 = (S.getY(motionEvent0, v3) - this.n) * 0.5f;
                        if(this.q) {
                            if(this.c == 1 && f1 > 0.0f || this.c == 2 && f1 < 0.0f) {
                                this.d(f1);
                                return true;
                            }
                            return false;
                        }
                        break;
                    }
                    case 1: 
                    case 3: {
                        int v2 = this.r;
                        if(v2 == -1) {
                            return false;
                        }
                        float f = S.getY(motionEvent0, S.findPointerIndex(motionEvent0, v2));
                        this.q = false;
                        this.c((f - this.n) * 0.5f);
                        this.r = -1;
                        return false;
                    }
                    case 5: {
                        this.r = S.getPointerId(motionEvent0, S.getActionIndex(motionEvent0));
                        return true;
                    }
                    case 6: {
                        int v4 = S.getActionIndex(motionEvent0);
                        if(S.getPointerId(motionEvent0, v4) == this.r) {
                            if(v4 == 0) {
                                v = 1;
                            }
                            this.r = S.getPointerId(motionEvent0, v);
                            return true;
                        }
                        break;
                    }
                    default: {
                        return true;
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override  // android.view.ViewGroup
    public void requestDisallowInterceptTouchEvent(boolean z) {
        if(this.d == null || G0.isNestedScrollingEnabled(this.d)) {
            super.requestDisallowInterceptTouchEvent(z);
        }
    }

    private void setCurrentDirection(int v) {
        if(this.c == v) {
            return;
        }
        this.c = v;
        if(v != 1 && v != 2) {
            return;
        }
        float f = (float)this.u.getMeasuredHeight();
        int v1 = (int)((this.y - f) / 2.0f);
        if(v == 1) {
            int v2 = -this.u.getMeasuredHeight() - v1;
            this.x = v2;
            this.m = v2;
            this.u.bringToFront();
            int v3 = this.x;
            int v4 = this.u.getTop();
            this.u.offsetTopAndBottom(v3 - v4);
            this.m = this.u.getTop();
            this.invalidate();
            return;
        }
        int v5 = this.getMeasuredHeight() + v1;
        this.x = v5;
        this.m = v5;
        this.u.bringToFront();
        int v6 = this.x;
        int v7 = this.u.getTop();
        this.u.offsetTopAndBottom(v6 - v7);
        this.m = this.u.getTop();
        this.invalidate();
    }

    public void setDirection(int v) {
        this.b = v;
    }

    public void setDistanceToTriggerSync(int v) {
        this.h = (float)v;
    }

    public void setDragRefresh(boolean z) {
        this.C = z;
    }

    @Override  // androidx.core.view.V, android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        this.k.setNestedScrollingEnabled(z);
    }

    public void setOnRefreshListener(o o0) {
        this.e = o0;
    }

    @Override  // androidx.core.view.V, android.view.View
    public boolean startNestedScroll(int v) {
        return this.k.startNestedScroll(v);
    }

    public void startRefreshing(int v) {
        if(!this.f) {
            this.f = true;
            this.setCurrentDirection(v);
            this.f(((int)(this.y + ((float)this.x))) - this.m);
            this.z = false;
            this.u.setVisibility(0);
            this.D.onAnimationEnd(null);
        }
    }

    @Override  // androidx.core.view.V, android.view.View
    public void stopNestedScroll() {
        this.k.stopNestedScroll();
    }

    public void stopRefreshing() {
        if(this.f) {
            this.e(false, false);
        }
    }
}

