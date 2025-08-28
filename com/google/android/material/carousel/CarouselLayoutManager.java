package com.google.android.material.carousel;

import O4.l;
import P4.a;
import Y4.b;
import Y4.c;
import Y4.d;
import Y4.e;
import Y4.f;
import Y4.g;
import Y4.h;
import Y4.i;
import Y4.j;
import Y4.k;
import Y4.m;
import Y4.n;
import Y4.o;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View.OnLayoutChangeListener;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.compose.animation.j0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.f1;
import androidx.recyclerview.widget.g1;
import androidx.recyclerview.widget.n1;
import androidx.recyclerview.widget.t1;
import androidx.recyclerview.widget.v1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

public class CarouselLayoutManager extends f1 implements b, t1 {
    public static final int ALIGNMENT_CENTER = 1;
    public static final int ALIGNMENT_START = 0;
    public static final int HORIZONTAL = 0;
    public static final int VERTICAL = 1;
    public int a;
    public int b;
    public int c;
    public boolean d;
    public final f e;
    public j f;
    public n g;
    public m h;
    public int i;
    public HashMap j;
    public i k;
    public final View.OnLayoutChangeListener l;
    public int m;
    public int n;
    public int o;

    public CarouselLayoutManager() {
        this(new o());
    }

    public CarouselLayoutManager(j j0) {
        this(j0, 0);
    }

    public CarouselLayoutManager(j j0, int v) {
        super();
        this.d = false;
        this.e = new f();
        this.i = 0;
        this.l = new c(this, 0);
        this.n = -1;
        this.o = 0;
        this.setCarouselStrategy(j0);
        this.setOrientation(v);
    }

    @SuppressLint({"UnknownNullness"})
    public CarouselLayoutManager(Context context0, AttributeSet attributeSet0, int v, int v1) {
        super();
        this.d = false;
        this.e = new f();
        this.i = 0;
        this.l = new c(this, 0);
        this.n = -1;
        this.o = 0;
        this.setCarouselStrategy(new o());
        if(attributeSet0 != null) {
            TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, l.Carousel);
            this.setCarouselAlignment(typedArray0.getInt(l.Carousel_carousel_alignment, 0));
            this.setOrientation(typedArray0.getInt(l.RecyclerView_android_orientation, 0));
            typedArray0.recycle();
        }
    }

    @Override  // androidx.recyclerview.widget.f1
    public boolean canScrollHorizontally() {
        return this.isHorizontal();
    }

    @Override  // androidx.recyclerview.widget.f1
    public boolean canScrollVertically() {
        return !this.isHorizontal();
    }

    @Override  // androidx.recyclerview.widget.f1
    public int computeHorizontalScrollExtent(v1 v10) {
        return this.getChildCount() == 0 || this.g == null || this.getItemCount() <= 1 ? 0 : ((int)(((float)this.getWidth()) * (this.g.a.a / ((float)this.computeHorizontalScrollRange(v10)))));
    }

    @Override  // androidx.recyclerview.widget.f1
    public int computeHorizontalScrollOffset(v1 v10) {
        return this.a;
    }

    @Override  // androidx.recyclerview.widget.f1
    public int computeHorizontalScrollRange(v1 v10) {
        return this.c - this.b;
    }

    @Override  // androidx.recyclerview.widget.t1
    public PointF computeScrollVectorForPosition(int v) {
        if(this.g == null) {
            return null;
        }
        int v1 = this.n(v, this.m(v)) - this.a;
        return this.isHorizontal() ? new PointF(((float)v1), 0.0f) : new PointF(0.0f, ((float)v1));
    }

    @Override  // androidx.recyclerview.widget.f1
    public int computeVerticalScrollExtent(v1 v10) {
        return this.getChildCount() == 0 || this.g == null || this.getItemCount() <= 1 ? 0 : ((int)(((float)this.getHeight()) * (this.g.a.a / ((float)this.computeVerticalScrollRange(v10)))));
    }

    @Override  // androidx.recyclerview.widget.f1
    public int computeVerticalScrollOffset(v1 v10) {
        return this.a;
    }

    @Override  // androidx.recyclerview.widget.f1
    public int computeVerticalScrollRange(v1 v10) {
        return this.c - this.b;
    }

    public final void d(View view0, int v, e e0) {
        float f = this.h.a / 2.0f;
        this.addView(view0, v);
        this.k.layoutDecoratedWithMargins(view0, ((int)(e0.b - f)), ((int)(e0.b + f)));
    }

    // 去混淆评级： 低(20)
    public final float e(float f, float f1) {
        return this.q() ? f - f1 : f + f1;
    }

    public final void f(int v, n1 n10, v1 v10) {
        float f = this.i(v);
        while(v < v10.getItemCount()) {
            e e0 = this.t(n10, f, v);
            float f1 = e0.b;
            D0.c c0 = e0.c;
            if(this.r(f1, c0)) {
                break;
            }
            f = this.e(f, this.h.a);
            if(!this.s(f1, c0)) {
                this.d(e0.a, -1, e0);
            }
            ++v;
        }
    }

    public final void g(int v, n1 n10) {
        float f = this.i(v);
        while(v >= 0) {
            e e0 = this.t(n10, f, v);
            D0.c c0 = e0.c;
            float f1 = e0.b;
            if(this.s(f1, c0)) {
                break;
            }
            float f2 = this.h.a;
            f = this.q() ? f + f2 : f - f2;
            if(!this.r(f1, c0)) {
                this.d(e0.a, 0, e0);
            }
            --v;
        }
    }

    @Override  // androidx.recyclerview.widget.f1
    public g1 generateDefaultLayoutParams() {
        return new g1(-2, -2);
    }

    @Override  // Y4.b
    public int getCarouselAlignment() {
        return this.o;
    }

    @Override  // Y4.b
    public int getContainerHeight() {
        return this.getHeight();
    }

    @Override  // Y4.b
    public int getContainerWidth() {
        return this.getWidth();
    }

    @Override  // androidx.recyclerview.widget.f1
    public void getDecoratedBoundsWithMargins(View view0, Rect rect0) {
        super.getDecoratedBoundsWithMargins(view0, rect0);
        float f = (float)rect0.centerY();
        if(this.isHorizontal()) {
            f = (float)rect0.centerX();
        }
        D0.c c0 = CarouselLayoutManager.p(f, this.h.b, true);
        Y4.l l0 = (Y4.l)c0.a;
        float f1 = a.lerp(l0.d, ((Y4.l)c0.b).d, l0.b, ((Y4.l)c0.b).b, f);
        float f2 = 0.0f;
        float f3 = this.isHorizontal() ? (((float)rect0.width()) - f1) / 2.0f : 0.0f;
        if(!this.isHorizontal()) {
            f2 = (((float)rect0.height()) - f1) / 2.0f;
        }
        rect0.set(((int)(((float)rect0.left) + f3)), ((int)(((float)rect0.top) + f2)), ((int)(((float)rect0.right) - f3)), ((int)(((float)rect0.bottom) - f2)));
    }

    public int getOrientation() {
        return this.k.a;
    }

    public final float h(View view0, float f, D0.c c0) {
        Y4.l l0 = (Y4.l)c0.a;
        Y4.l l1 = (Y4.l)c0.b;
        float f1 = l1.a;
        float f2 = a.lerp(l0.b, l1.b, l0.a, f1, f);
        if(l1 == this.h.b() || l0 == this.h.d()) {
            g1 g10 = (g1)view0.getLayoutParams();
            float f3 = this.k.getMaskMargins(g10);
            return f2 + (1.0f - l1.c + f3 / this.h.a) * (f - f1);
        }
        return f2;
    }

    public final float i(int v) {
        return this.e(((float)(this.k.e() - this.a)), this.h.a * ((float)v));
    }

    @Override  // Y4.b
    public boolean isHorizontal() {
        return this.k.a == 0;
    }

    public final void j(n1 n10, v1 v10) {
        while(this.getChildCount() > 0) {
            View view0 = this.getChildAt(0);
            float f = this.l(view0);
            if(!this.s(f, CarouselLayoutManager.p(f, this.h.b, true))) {
                break;
            }
            this.removeAndRecycleView(view0, n10);
        }
        while(this.getChildCount() - 1 >= 0) {
            View view1 = this.getChildAt(this.getChildCount() - 1);
            float f1 = this.l(view1);
            if(!this.r(f1, CarouselLayoutManager.p(f1, this.h.b, true))) {
                break;
            }
            this.removeAndRecycleView(view1, n10);
        }
        if(this.getChildCount() == 0) {
            this.g(this.i - 1, n10);
            this.f(this.i, n10, v10);
        }
        else {
            int v = this.getPosition(this.getChildAt(0));
            int v1 = this.getPosition(this.getChildAt(this.getChildCount() - 1));
            this.g(v - 1, n10);
            this.f(v1 + 1, n10, v10);
        }
        this.y();
    }

    // 去混淆评级： 低(20)
    public final int k() {
        return this.isHorizontal() ? this.getContainerWidth() : this.getContainerHeight();
    }

    public final float l(View view0) {
        Rect rect0 = new Rect();
        super.getDecoratedBoundsWithMargins(view0, rect0);
        return this.isHorizontal() ? ((float)rect0.centerX()) : ((float)rect0.centerY());
    }

    public final m m(int v) {
        HashMap hashMap0 = this.j;
        if(hashMap0 != null) {
            m m0 = (m)hashMap0.get(B0.a.clamp(v, 0, Math.max(0, this.getItemCount() - 1)));
            return m0 == null ? this.g.a : m0;
        }
        return this.g.a;
    }

    @Override  // androidx.recyclerview.widget.f1
    public void measureChildWithMargins(View view0, int v, int v1) {
        throw new IllegalStateException("All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup.");
    }

    public final int n(int v, m m0) {
        if(this.q()) {
            return (int)(((float)this.k()) - m0.c().a - ((float)v) * m0.a - m0.a / 2.0f);
        }
        Y4.l l0 = m0.a();
        return (int)(m0.a / 2.0f + (((float)v) * m0.a - l0.a));
    }

    public final int o(int v, m m0) {
        int v1 = 0x7FFFFFFF;
        for(Object object0: m0.b.subList(m0.c, m0.d + 1)) {
            Y4.l l0 = (Y4.l)object0;
            float f = m0.a / 2.0f + ((float)v) * m0.a;
            int v2 = (this.q() ? ((int)(((float)this.k()) - l0.a - f)) : ((int)(f - l0.a))) - this.a;
            if(Math.abs(v1) > Math.abs(v2)) {
                v1 = v2;
            }
        }
        return v1;
    }

    @Override  // androidx.recyclerview.widget.f1
    public void onAttachedToWindow(RecyclerView recyclerView0) {
        super.onAttachedToWindow(recyclerView0);
        this.v();
        recyclerView0.addOnLayoutChangeListener(this.l);
    }

    @Override  // androidx.recyclerview.widget.f1
    public void onDetachedFromWindow(RecyclerView recyclerView0, n1 n10) {
        super.onDetachedFromWindow(recyclerView0, n10);
        recyclerView0.removeOnLayoutChangeListener(this.l);
    }

    @Override  // androidx.recyclerview.widget.f1
    public View onFocusSearchFailed(View view0, int v, n1 n10, v1 v10) {
        int v2;
        if(this.getChildCount() == 0) {
            return null;
        }
        int v1 = this.getOrientation();
        switch(v) {
            case 1: {
                v2 = -1;
                break;
            }
            case 2: {
                v2 = 1;
                break;
            }
            case 17: {
                if(v1 != 0) {
                    v2 = 0x80000000;
                }
                else if(this.q()) {
                    v2 = 1;
                }
                else {
                    v2 = -1;
                }
                break;
            }
            case 33: {
                v2 = v1 == 1 ? -1 : 0x80000000;
                break;
            }
            case 66: {
                if(v1 != 0) {
                    v2 = 0x80000000;
                }
                else if(!this.q()) {
                    v2 = 1;
                }
                else {
                    v2 = -1;
                }
                break;
            }
            case 130: {
                v2 = v1 == 1 ? 1 : 0x80000000;
                break;
            }
            default: {
                Log.d("CarouselLayoutManager", "Unknown focus request:" + v);
                v2 = 0x80000000;
            }
        }
        int v3 = 0;
        if(v2 == 0x80000000) {
            return null;
        }
        if(v2 == -1) {
            if(this.getPosition(view0) == 0) {
                return null;
            }
            int v4 = this.getPosition(this.getChildAt(0));
            if(v4 - 1 >= 0 && v4 - 1 < this.getItemCount()) {
                e e0 = this.t(n10, this.i(v4 - 1), v4 - 1);
                this.d(e0.a, 0, e0);
            }
            if(this.q()) {
                v3 = this.getChildCount() - 1;
            }
            return this.getChildAt(v3);
        }
        if(this.getPosition(view0) == this.getItemCount() - 1) {
            return null;
        }
        int v5 = this.getPosition(this.getChildAt(this.getChildCount() - 1));
        if(v5 + 1 >= 0 && v5 + 1 < this.getItemCount()) {
            e e1 = this.t(n10, this.i(v5 + 1), v5 + 1);
            this.d(e1.a, -1, e1);
        }
        if(!this.q()) {
            v3 = this.getChildCount() - 1;
        }
        return this.getChildAt(v3);
    }

    @Override  // androidx.recyclerview.widget.f1
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent0) {
        super.onInitializeAccessibilityEvent(accessibilityEvent0);
        if(this.getChildCount() > 0) {
            accessibilityEvent0.setFromIndex(this.getPosition(this.getChildAt(0)));
            accessibilityEvent0.setToIndex(this.getPosition(this.getChildAt(this.getChildCount() - 1)));
        }
    }

    @Override  // androidx.recyclerview.widget.f1
    public void onItemsAdded(RecyclerView recyclerView0, int v, int v1) {
        super.onItemsAdded(recyclerView0, v, v1);
        int v2 = this.getItemCount();
        int v3 = this.m;
        if(v2 != v3 && this.g != null) {
            if(this.f.c(this, v3)) {
                this.v();
            }
            this.m = v2;
        }
    }

    @Override  // androidx.recyclerview.widget.f1
    public void onItemsRemoved(RecyclerView recyclerView0, int v, int v1) {
        super.onItemsRemoved(recyclerView0, v, v1);
        int v2 = this.getItemCount();
        int v3 = this.m;
        if(v2 != v3 && this.g != null) {
            if(this.f.c(this, v3)) {
                this.v();
            }
            this.m = v2;
        }
    }

    @Override  // androidx.recyclerview.widget.f1
    public void onLayoutChildren(n1 n10, v1 v10) {
        int v18;
        if(v10.getItemCount() > 0 && ((float)this.k()) > 0.0f) {
            boolean z = this.q();
            boolean z1 = this.g == null;
            if(z1) {
                this.u(n10);
            }
            n n0 = this.g;
            boolean z2 = this.q();
            m m0 = z2 ? ((m)j0.l(1, n0.c)) : ((m)j0.l(1, n0.b));
            Y4.l l0 = z2 ? m0.c() : m0.a();
            int v = this.getPaddingStart();
            float f = m0.a / 2.0f;
            float f1 = this.q() ? l0.a + f : l0.a - f;
            int v1 = (int)(((float)(v * (z2 ? 1 : -1))) + ((float)this.k.e()) - f1);
            n n1 = this.g;
            boolean z3 = this.q();
            m m1 = z3 ? ((m)j0.l(1, n1.b)) : ((m)j0.l(1, n1.c));
            Y4.l l1 = z3 ? m1.a() : m1.c();
            int v2 = v10.getItemCount();
            float f2 = (float)this.getPaddingEnd();
            float f3 = (float)this.k.e();
            float f4 = (float)this.k.b();
            int v3 = (int)((((float)(v2 - 1)) * m1.a + f2) * (z3 ? -1.0f : 1.0f) - (l1.a - f3) + (f4 - l1.a));
            int v4 = z3 ? Math.min(0, v3) : Math.max(0, v3);
            this.b = z ? v4 : v1;
            if(z) {
                v4 = v1;
            }
            this.c = v4;
            if(z1) {
                this.a = v1;
                n n2 = this.g;
                int v5 = this.getItemCount();
                int v6 = this.b;
                int v7 = this.c;
                boolean z4 = this.q();
                m m2 = n2.a;
                HashMap hashMap0 = new HashMap();
                int v9 = 0;
                for(int v8 = 0; true; ++v8) {
                    float f5 = m2.a;
                    if(v8 >= v5) {
                        break;
                    }
                    int v10_1 = z4 ? v5 - v8 - 1 : v8;
                    List list0 = n2.c;
                    if(Float.compare(((float)v10_1) * f5 * ((float)(z4 ? -1 : 1)), ((float)v7) - n2.g) > 0 || v8 >= v5 - list0.size()) {
                        hashMap0.put(v10_1, ((m)list0.get(B0.a.clamp(v9, 0, list0.size() - 1))));
                        ++v9;
                    }
                }
                int v11 = v5 - 1;
                int v12 = 0;
                while(v11 >= 0) {
                    int v13 = z4 ? v5 - v11 - 1 : v11;
                    List list1 = n2.b;
                    if(Float.compare(((float)v13) * f5 * ((float)(z4 ? -1 : 1)), ((float)v6) + n2.f) < 0 || v11 < list1.size()) {
                        hashMap0.put(v13, ((m)list1.get(B0.a.clamp(v12, 0, list1.size() - 1))));
                        ++v12;
                    }
                    --v11;
                }
                this.j = hashMap0;
                int v14 = this.n;
                if(v14 != -1) {
                    this.a = this.n(v14, this.m(v14));
                }
            }
            int v15 = this.a;
            int v16 = this.b;
            int v17 = this.c;
            if(v15 < v16) {
                v18 = v16 - v15;
            }
            else {
                v18 = v15 <= v17 ? 0 : v17 - v15;
            }
            this.a = v18 + v15;
            this.i = B0.a.clamp(this.i, 0, v10.getItemCount());
            this.x(this.g);
            this.detachAndScrapAttachedViews(n10);
            this.j(n10, v10);
            this.m = this.getItemCount();
            return;
        }
        this.removeAndRecycleAllViews(n10);
        this.i = 0;
    }

    @Override  // androidx.recyclerview.widget.f1
    public void onLayoutCompleted(v1 v10) {
        super.onLayoutCompleted(v10);
        this.i = this.getChildCount() == 0 ? 0 : this.getPosition(this.getChildAt(0));
        this.y();
    }

    public static D0.c p(float f, List list0, boolean z) {
        float f1 = 3.402823E+38f;
        int v = -1;
        int v1 = -1;
        int v2 = -1;
        int v3 = -1;
        float f2 = -3.402823E+38f;
        float f3 = 3.402823E+38f;
        float f4 = 3.402823E+38f;
        for(int v4 = 0; v4 < list0.size(); ++v4) {
            Y4.l l0 = (Y4.l)list0.get(v4);
            float f5 = z ? l0.b : l0.a;
            float f6 = Math.abs(f5 - f);
            if(f5 <= f && f6 <= f1) {
                v = v4;
                f1 = f6;
            }
            if(f5 > f && f6 <= f3) {
                v2 = v4;
                f3 = f6;
            }
            if(f5 <= f4) {
                v1 = v4;
                f4 = f5;
            }
            if(f5 > f2) {
                v3 = v4;
                f2 = f5;
            }
        }
        if(v == -1) {
            v = v1;
        }
        if(v2 == -1) {
            v2 = v3;
        }
        Y4.l l1 = (Y4.l)list0.get(v);
        Y4.l l2 = (Y4.l)list0.get(v2);
        D0.c c0 = new D0.c();  // 初始化器: Ljava/lang/Object;-><init>()V
        androidx.core.util.l.checkArgument(l1.a <= l2.a);
        c0.a = l1;
        c0.b = l2;
        return c0;
    }

    public final boolean q() {
        return this.isHorizontal() && this.getLayoutDirection() == 1;
    }

    public final boolean r(float f, D0.c c0) {
        Y4.l l0 = (Y4.l)c0.a;
        float f1 = a.lerp(l0.d, ((Y4.l)c0.b).d, l0.b, ((Y4.l)c0.b).b, f);
        float f2 = this.q() ? f + f1 / 2.0f : f - f1 / 2.0f;
        return this.q() ? f2 < 0.0f : f2 > ((float)this.k());
    }

    @Override  // androidx.recyclerview.widget.f1
    public boolean requestChildRectangleOnScreen(RecyclerView recyclerView0, View view0, Rect rect0, boolean z, boolean z1) {
        if(this.g == null) {
            return false;
        }
        int v = this.o(this.getPosition(view0), this.m(this.getPosition(view0)));
        if(v == 0) {
            return false;
        }
        int v1 = this.a;
        int v2 = this.b;
        int v3 = this.c;
        int v4 = v1 + v;
        if(v4 < v2) {
            v = v2 - v1;
        }
        else if(v4 > v3) {
            v = v3 - v1;
        }
        m m0 = this.g.getShiftedState(((float)(v1 + v)), ((float)v2), ((float)v3));
        int v5 = this.o(this.getPosition(view0), m0);
        if(this.isHorizontal()) {
            recyclerView0.scrollBy(v5, 0);
            return true;
        }
        recyclerView0.scrollBy(0, v5);
        return true;
    }

    public final boolean s(float f, D0.c c0) {
        Y4.l l0 = (Y4.l)c0.a;
        float f1 = this.e(f, a.lerp(l0.d, ((Y4.l)c0.b).d, l0.b, ((Y4.l)c0.b).b, f) / 2.0f);
        return this.q() ? f1 > ((float)this.k()) : f1 < 0.0f;
    }

    // 去混淆评级： 低(20)
    @Override  // androidx.recyclerview.widget.f1
    public int scrollHorizontallyBy(int v, n1 n10, v1 v10) {
        return this.canScrollHorizontally() ? this.w(v, n10, v10) : 0;
    }

    @Override  // androidx.recyclerview.widget.f1
    public void scrollToPosition(int v) {
        this.n = v;
        if(this.g == null) {
            return;
        }
        this.a = this.n(v, this.m(v));
        this.i = B0.a.clamp(v, 0, Math.max(0, this.getItemCount() - 1));
        this.x(this.g);
        this.requestLayout();
    }

    // 去混淆评级： 低(20)
    @Override  // androidx.recyclerview.widget.f1
    public int scrollVerticallyBy(int v, n1 n10, v1 v10) {
        return this.canScrollVertically() ? this.w(v, n10, v10) : 0;
    }

    public void setCarouselAlignment(int v) {
        this.o = v;
        this.v();
    }

    public void setCarouselStrategy(j j0) {
        this.f = j0;
        this.v();
    }

    public void setDebuggingEnabled(RecyclerView recyclerView0, boolean z) {
        this.d = z;
        f f0 = this.e;
        recyclerView0.removeItemDecoration(f0);
        if(z) {
            recyclerView0.addItemDecoration(f0);
        }
        recyclerView0.invalidateItemDecorations();
    }

    public void setOrientation(int v) {
        h h0;
        if(v != 0 && v != 1) {
            throw new IllegalArgumentException("invalid orientation:" + v);
        }
        this.assertNotInLayoutOrScroll(null);
        if(this.k == null || v != this.k.a) {
            switch(v) {
                case 0: {
                    h0 = new h(this);
                    break;
                }
                case 1: {
                    h0 = new g(this);
                    break;
                }
                default: {
                    throw new IllegalArgumentException("invalid orientation");
                }
            }
            this.k = h0;
            this.v();
        }
    }

    @Override  // androidx.recyclerview.widget.f1
    public void smoothScrollToPosition(RecyclerView recyclerView0, v1 v10, int v) {
        d d0 = new d(this, recyclerView0.getContext());
        d0.setTargetPosition(v);
        this.startSmoothScroll(d0);
    }

    public final e t(n1 n10, float f, int v) {
        View view0 = n10.getViewForPosition(v);
        this.measureChildWithMargins(view0, 0, 0);
        float f1 = this.e(f, this.h.a / 2.0f);
        D0.c c0 = CarouselLayoutManager.p(f1, this.h.b, false);
        return new e(view0, f1, this.h(view0, f1, c0), c0);
    }

    public final void u(n1 n10) {
        int v24;
        int v14;
        int v6;
        int v5;
        List list1;
        View view0 = n10.getViewForPosition(0);
        this.measureChildWithMargins(view0, 0, 0);
        m m0 = this.f.b(this, view0);
        if(this.q()) {
            float f = (float)this.k();
            k k0 = new k(m0.a, f);
            Y4.l l0 = m0.d();
            Y4.l l1 = m0.d();
            float f1 = f - l0.b - l1.d / 2.0f;
            List list0 = m0.b;
            for(int v = list0.size() - 1; v >= 0; --v) {
                Object object0 = list0.get(v);
                float f2 = ((Y4.l)object0).d;
                k0.a(f2 / 2.0f + f1, ((Y4.l)object0).c, f2, v >= m0.c && v <= m0.d, ((Y4.l)object0).e);
                f1 += ((Y4.l)object0).d;
            }
            m0 = k0.d();
        }
        ArrayList arrayList0 = new ArrayList();
        arrayList0.add(m0);
        int v1;
        for(v1 = 0; true; ++v1) {
            list1 = m0.b;
            if(v1 >= list1.size()) {
                v1 = -1;
                break;
            }
            if(!((Y4.l)list1.get(v1)).e) {
                break;
            }
        }
        Y4.l l2 = m0.a();
        Y4.l l3 = m0.a();
        float f3 = 0.0f;
        int v2 = m0.d;
        int v3 = m0.c;
        if(Float.compare(l2.b - l3.d / 2.0f, 0.0f) >= 0) {
            Y4.l l4 = m0.a();
            for(int v4 = 0; true; ++v4) {
                Y4.l l5 = null;
                if(v4 >= list1.size()) {
                    break;
                }
                Y4.l l6 = (Y4.l)list1.get(v4);
                if(!l6.e) {
                    l5 = l6;
                    break;
                }
            }
            if(l4 == l5) {
                v5 = v3;
                v6 = v2;
                goto label_90;
            }
            goto label_50;
        }
        else {
        label_50:
            if(v1 == -1) {
                v5 = v3;
                v6 = v2;
            }
            else {
                int v7 = v3 - v1;
                int v8 = this.isHorizontal() ? this.getContainerWidth() : this.getContainerHeight();
                Y4.l l7 = m0.b();
                Y4.l l8 = m0.b();
                float f4 = l7.b - l8.d / 2.0f;
                if(v7 > 0 || m0.a().f <= 0.0f) {
                    v5 = v3;
                    v6 = v2;
                    int v9 = 0;
                    float f5 = 0.0f;
                    while(v9 < v7) {
                        m m1 = (m)net.daum.android.cafe.widget.errorlayout.d.b(arrayList0, 1);
                        int v10 = v1 + v9;
                        int v11 = list1.size() - 1;
                        f5 += ((Y4.l)list1.get(v10)).f;
                        int v12 = v10 - 1;
                        if(v12 >= 0) {
                            float f6 = ((Y4.l)list1.get(v12)).c;
                            int v13 = m1.d;
                            while(true) {
                                List list2 = m1.b;
                                if(v13 < list2.size()) {
                                    if(f6 == ((Y4.l)list2.get(v13)).c) {
                                        break;
                                    }
                                    else {
                                        ++v13;
                                        continue;
                                    }
                                }
                                v13 = list2.size() - 1;
                                break;
                            }
                            v14 = v13 - 1;
                        }
                        else {
                            v14 = v11;
                        }
                        arrayList0.add(n.b(m1, v1, v14, f4 + f5, v5 - v9 - 1, v6 - v9 - 1, ((float)v8)));
                        ++v9;
                    }
                }
                else {
                    v5 = v3;
                    v6 = v2;
                    arrayList0.add(n.b(m0, 0, 0, f4 + m0.a().f, m0.c, m0.d, ((float)v8)));
                }
            }
        }
    label_90:
        ArrayList arrayList1 = new ArrayList();
        arrayList1.add(m0);
        int v15;
        for(v15 = list1.size() - 1; true; --v15) {
            if(v15 < 0) {
                v15 = -1;
                break;
            }
            if(!((Y4.l)list1.get(v15)).e) {
                break;
            }
        }
        int v16 = this.getContainerHeight();
        if(this.isHorizontal()) {
            v16 = this.getContainerWidth();
        }
        Y4.l l9 = m0.c();
        if(m0.c().d / 2.0f + l9.b <= ((float)v16)) {
            Y4.l l10 = m0.c();
            for(int v17 = list1.size() - 1; true; --v17) {
                Y4.l l11 = null;
                if(v17 < 0) {
                    break;
                }
                Y4.l l12 = (Y4.l)list1.get(v17);
                if(!l12.e) {
                    l11 = l12;
                    break;
                }
            }
            if(l10 != l11) {
                goto label_116;
            }
        }
        else {
        label_116:
            if(v15 != -1) {
                int v18 = v15 - v6;
                int v19 = this.isHorizontal() ? this.getContainerWidth() : this.getContainerHeight();
                Y4.l l13 = m0.b();
                Y4.l l14 = m0.b();
                float f7 = l13.b - l14.d / 2.0f;
                if(v18 > 0 || m0.c().f <= 0.0f) {
                    int v20 = 0;
                    while(v20 < v18) {
                        m m2 = (m)net.daum.android.cafe.widget.errorlayout.d.b(arrayList1, 1);
                        int v21 = v15 - v20;
                        f3 += ((Y4.l)list1.get(v21)).f;
                        int v22 = v21 + 1;
                        if(v22 < list1.size()) {
                            float f8 = ((Y4.l)list1.get(v22)).c;
                            int v23 = m2.c - 1;
                            while(true) {
                                if(v23 >= 0) {
                                    if(f8 == ((Y4.l)m2.b.get(v23)).c) {
                                        break;
                                    }
                                    else {
                                        --v23;
                                        continue;
                                    }
                                }
                                v23 = 0;
                                break;
                            }
                            v24 = v23 + 1;
                        }
                        else {
                            v24 = 0;
                        }
                        arrayList1.add(n.b(m2, v15, v24, f7 - f3, v5 + v20 + 1, v6 + v20 + 1, ((float)v19)));
                        ++v20;
                    }
                }
                else {
                    arrayList1.add(n.b(m0, 0, 0, f7 - m0.c().f, m0.c, m0.d, ((float)v19)));
                }
            }
        }
        this.g = new n(m0, arrayList0, arrayList1);
    }

    public final void v() {
        this.g = null;
        this.requestLayout();
    }

    public final int w(int v, n1 n10, v1 v10) {
        if(this.getChildCount() != 0 && v != 0) {
            if(this.g == null) {
                this.u(n10);
            }
            int v1 = this.a;
            int v2 = this.b;
            int v3 = this.c;
            int v4 = v1 + v;
            if(v4 < v2) {
                v = v2 - v1;
            }
            else if(v4 > v3) {
                v = v3 - v1;
            }
            this.a = v1 + v;
            this.x(this.g);
            float f = this.h.a / 2.0f;
            float f1 = this.i(this.getPosition(this.getChildAt(0)));
            Rect rect0 = new Rect();
            float f2 = this.q() ? this.h.c().b : this.h.a().b;
            float f3 = 3.402823E+38f;
            for(int v5 = 0; v5 < this.getChildCount(); ++v5) {
                View view0 = this.getChildAt(v5);
                float f4 = this.e(f1, f);
                float f5 = this.h(view0, f4, CarouselLayoutManager.p(f4, this.h.b, false));
                super.getDecoratedBoundsWithMargins(view0, rect0);
                this.k.offsetChild(view0, rect0, f, f5);
                float f6 = Math.abs(f2 - f5);
                if(view0 != null && f6 < f3) {
                    this.n = this.getPosition(view0);
                    f3 = f6;
                }
                f1 = this.e(f1, this.h.a);
            }
            this.j(n10, v10);
            return v;
        }
        return 0;
    }

    public final void x(n n0) {
        int v = this.c;
        int v1 = this.b;
        if(v <= v1) {
            this.h = this.q() ? ((m)j0.l(1, n0.c)) : ((m)j0.l(1, n0.b));
        }
        else {
            this.h = n0.getShiftedState(((float)this.a), ((float)v1), ((float)v));
        }
        List list0 = this.h.b;
        this.e.getClass();
        this.e.b = Collections.unmodifiableList(list0);
    }

    public final void y() {
        if(this.d && this.getChildCount() >= 1) {
            for(int v1 = 0; v1 < this.getChildCount() - 1; ++v1) {
                int v2 = this.getPosition(this.getChildAt(v1));
                int v3 = this.getPosition(this.getChildAt(v1 + 1));
                if(v2 > v3) {
                    if(this.d && Log.isLoggable("CarouselLayoutManager", 3)) {
                        Log.d("CarouselLayoutManager", "internal representation of views on the screen");
                        for(int v = 0; v < this.getChildCount(); ++v) {
                            View view0 = this.getChildAt(v);
                            float f = this.l(view0);
                            Log.d("CarouselLayoutManager", "item position " + this.getPosition(view0) + ", center:" + f + ", child index:" + v);
                        }
                        Log.d("CarouselLayoutManager", "==============");
                    }
                    StringBuilder stringBuilder0 = B.e.t(v1, v2, "Detected invalid child order. Child at index [", "] had adapter position [", "] and child at index [");
                    stringBuilder0.append(v1 + 1);
                    stringBuilder0.append("] had adapter position [");
                    stringBuilder0.append(v3);
                    stringBuilder0.append("].");
                    throw new IllegalStateException(stringBuilder0.toString());
                }
            }
        }
    }
}

