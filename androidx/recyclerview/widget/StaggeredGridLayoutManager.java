package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View.MeasureSpec;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import android.view.accessibility.AccessibilityEvent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import kotlin.jvm.internal.z;
import net.daum.android.cafe.widget.errorlayout.d;

public class StaggeredGridLayoutManager extends f1 implements t1 {
    @SuppressLint({"BanParcelableUsage"})
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator CREATOR;
        public int b;
        public int c;
        public int d;
        public int[] e;
        public int f;
        public int[] g;
        public ArrayList h;
        public boolean i;
        public boolean j;
        public boolean k;

        static {
            SavedState.CREATOR = new S1();  // 初始化器: Ljava/lang/Object;-><init>()V
        }

        public SavedState() {
            super();
        }

        public SavedState(SavedState staggeredGridLayoutManager$SavedState0) {
            super();
            this.d = staggeredGridLayoutManager$SavedState0.d;
            this.b = staggeredGridLayoutManager$SavedState0.b;
            this.c = staggeredGridLayoutManager$SavedState0.c;
            this.e = staggeredGridLayoutManager$SavedState0.e;
            this.f = staggeredGridLayoutManager$SavedState0.f;
            this.g = staggeredGridLayoutManager$SavedState0.g;
            this.i = staggeredGridLayoutManager$SavedState0.i;
            this.j = staggeredGridLayoutManager$SavedState0.j;
            this.k = staggeredGridLayoutManager$SavedState0.k;
            this.h = staggeredGridLayoutManager$SavedState0.h;
        }

        @Override  // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override  // android.os.Parcelable
        public void writeToParcel(Parcel parcel0, int v) {
            parcel0.writeInt(this.b);
            parcel0.writeInt(this.c);
            parcel0.writeInt(this.d);
            if(this.d > 0) {
                parcel0.writeIntArray(this.e);
            }
            parcel0.writeInt(this.f);
            if(this.f > 0) {
                parcel0.writeIntArray(this.g);
            }
            parcel0.writeInt(((int)this.i));
            parcel0.writeInt(((int)this.j));
            parcel0.writeInt(((int)this.k));
            parcel0.writeList(this.h);
        }
    }

    @Deprecated
    public static final int GAP_HANDLING_LAZY = 1;
    public static final int GAP_HANDLING_MOVE_ITEMS_BETWEEN_SPANS = 2;
    public static final int GAP_HANDLING_NONE = 0;
    public static final int HORIZONTAL = 0;
    public static final int VERTICAL = 1;
    public int a;
    public T1[] b;
    public G0 c;
    public G0 d;
    public int e;
    public int f;
    public final r0 g;
    public boolean h;
    public boolean i;
    public BitSet j;
    public int k;
    public int l;
    public final R1 m;
    public int n;
    public boolean o;
    public boolean p;
    public SavedState q;
    public int r;
    public final Rect s;
    public final O1 t;
    public boolean u;
    public final boolean v;
    public int[] w;
    public final N1 x;

    public StaggeredGridLayoutManager(int v, int v1) {
        super();
        this.a = -1;
        this.h = false;
        this.i = false;
        this.k = -1;
        this.l = 0x80000000;
        this.m = new R1();  // 初始化器: Ljava/lang/Object;-><init>()V
        this.n = 2;
        this.s = new Rect();
        this.t = new O1(this);
        this.u = false;
        this.v = true;
        this.x = new N1(this);
        this.e = v1;
        this.setSpanCount(v);
        this.g = new r0();
        this.c = G0.createOrientationHelper(this, this.e);
        this.d = G0.createOrientationHelper(this, 1 - this.e);
    }

    public StaggeredGridLayoutManager(Context context0, AttributeSet attributeSet0, int v, int v1) {
        super();
        this.a = -1;
        this.h = false;
        this.i = false;
        this.k = -1;
        this.l = 0x80000000;
        this.m = new R1();  // 初始化器: Ljava/lang/Object;-><init>()V
        this.n = 2;
        this.s = new Rect();
        this.t = new O1(this);
        this.u = false;
        this.v = true;
        this.x = new N1(this);
        e1 e10 = f1.getProperties(context0, attributeSet0, v, v1);
        this.setOrientation(e10.orientation);
        this.setSpanCount(e10.spanCount);
        this.setReverseLayout(e10.reverseLayout);
        this.g = new r0();
        this.c = G0.createOrientationHelper(this, this.e);
        this.d = G0.createOrientationHelper(this, 1 - this.e);
    }

    public final void A() {
        if(this.e != 1 && this.isLayoutRTL()) {
            this.i = !this.h;
            return;
        }
        this.i = this.h;
    }

    public final void B(int v) {
        this.g.e = v;
        this.g.d = this.i == (v == -1) ? 1 : -1;
    }

    public final void C(int v, int v1) {
        for(int v2 = 0; v2 < this.a; ++v2) {
            if(!this.b[v2].a.isEmpty()) {
                this.E(this.b[v2], v, v1);
            }
        }
    }

    public final void D(int v, v1 v10) {
        int v3;
        int v2;
        r0 r00 = this.g;
        boolean z = false;
        r00.b = 0;
        r00.c = v;
        if(this.isSmoothScrolling()) {
            int v1 = v10.getTargetScrollPosition();
            if(v1 == -1) {
                v2 = 0;
                v3 = 0;
            }
            else if(this.i == v1 < v) {
                v2 = this.c.getTotalSpace();
                v3 = 0;
            }
            else {
                v3 = this.c.getTotalSpace();
                v2 = 0;
            }
        }
        else {
            v2 = 0;
            v3 = 0;
        }
        if(this.getClipToPadding()) {
            r00.f = this.c.getStartAfterPadding() - v3;
            r00.g = this.c.getEndAfterPadding() + v2;
        }
        else {
            r00.g = this.c.getEnd() + v2;
            r00.f = -v3;
        }
        r00.h = false;
        r00.a = true;
        if(this.c.getMode() == 0 && this.c.getEnd() == 0) {
            z = true;
        }
        r00.i = z;
    }

    public final void E(T1 t10, int v, int v1) {
        int v2 = t10.getDeletedSize();
        int v3 = t10.e;
        if(v == -1) {
            int v4 = t10.b;
            if(v4 == 0x80000000) {
                t10.c();
                v4 = t10.b;
            }
            if(v4 + v2 <= v1) {
                this.j.set(v3, false);
            }
        }
        else {
            int v5 = t10.c;
            if(v5 == 0x80000000) {
                t10.b();
                v5 = t10.c;
            }
            if(v5 - v2 >= v1) {
                this.j.set(v3, false);
            }
        }
    }

    public static int F(int v, int v1, int v2) {
        if(v1 == 0 && v2 == 0) {
            return v;
        }
        int v3 = View.MeasureSpec.getMode(v);
        return v3 == 0x80000000 || v3 == 0x40000000 ? View.MeasureSpec.makeMeasureSpec(Math.max(0, View.MeasureSpec.getSize(v) - v1 - v2), v3) : v;
    }

    @Override  // androidx.recyclerview.widget.f1
    public void assertNotInLayoutOrScroll(String s) {
        if(this.q == null) {
            super.assertNotInLayoutOrScroll(s);
        }
    }

    @Override  // androidx.recyclerview.widget.f1
    public boolean canScrollHorizontally() {
        return this.e == 0;
    }

    @Override  // androidx.recyclerview.widget.f1
    public boolean canScrollVertically() {
        return this.e == 1;
    }

    @Override  // androidx.recyclerview.widget.f1
    public boolean checkLayoutParams(g1 g10) {
        return g10 instanceof P1;
    }

    @Override  // androidx.recyclerview.widget.f1
    public void collectAdjacentPrefetchPositions(int v, int v1, v1 v10, d1 d10) {
        int v6;
        int v5;
        r0 r00;
        if(this.e != 0) {
            v = v1;
        }
        if(this.getChildCount() != 0 && v != 0) {
            this.w(v, v10);
            if(this.w == null || this.w.length < this.a) {
                this.w = new int[this.a];
            }
            int v4 = 0;
            for(int v3 = 0; true; ++v3) {
                r00 = this.g;
                if(v3 >= this.a) {
                    break;
                }
                if(r00.d == -1) {
                    v5 = r00.f;
                    v6 = this.b[v3].g(v5);
                }
                else {
                    v5 = this.b[v3].f(r00.g);
                    v6 = r00.g;
                }
                int v7 = v5 - v6;
                if(v7 >= 0) {
                    this.w[v4] = v7;
                    ++v4;
                }
            }
            Arrays.sort(this.w, 0, v4);
            for(int v2 = 0; v2 < v4 && (r00.c >= 0 && r00.c < v10.getItemCount()); ++v2) {
                ((X)d10).addPosition(r00.c, this.w[v2]);
                r00.c += r00.d;
            }
        }
    }

    @Override  // androidx.recyclerview.widget.f1
    public int computeHorizontalScrollExtent(v1 v10) {
        return this.f(v10);
    }

    @Override  // androidx.recyclerview.widget.f1
    public int computeHorizontalScrollOffset(v1 v10) {
        return this.g(v10);
    }

    @Override  // androidx.recyclerview.widget.f1
    public int computeHorizontalScrollRange(v1 v10) {
        return this.h(v10);
    }

    @Override  // androidx.recyclerview.widget.t1
    public PointF computeScrollVectorForPosition(int v) {
        int v1 = this.d(v);
        PointF pointF0 = new PointF();
        if(v1 == 0) {
            return null;
        }
        if(this.e == 0) {
            pointF0.x = (float)v1;
            pointF0.y = 0.0f;
            return pointF0;
        }
        pointF0.x = 0.0f;
        pointF0.y = (float)v1;
        return pointF0;
    }

    @Override  // androidx.recyclerview.widget.f1
    public int computeVerticalScrollExtent(v1 v10) {
        return this.f(v10);
    }

    @Override  // androidx.recyclerview.widget.f1
    public int computeVerticalScrollOffset(v1 v10) {
        return this.g(v10);
    }

    @Override  // androidx.recyclerview.widget.f1
    public int computeVerticalScrollRange(v1 v10) {
        return this.h(v10);
    }

    public final int d(int v) {
        if(this.getChildCount() == 0) {
            return this.i ? 1 : -1;
        }
        return v < this.n() == this.i ? 1 : -1;
    }

    public final boolean e() {
        int v1;
        int v;
        if(this.getChildCount() != 0 && this.n != 0 && this.isAttachedToWindow()) {
            if(this.i) {
                v = this.o();
                v1 = this.n();
            }
            else {
                v = this.n();
                v1 = this.o();
            }
            R1 r10 = this.m;
            if(v == 0 && this.s() != null) {
                r10.a();
                this.requestSimpleAnimationsInNextLayout();
                this.requestLayout();
                return true;
            }
            if(!this.u) {
                return false;
            }
            int v2 = this.i ? -1 : 1;
            StaggeredGridLayoutManager.LazySpanLookup.FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItem0 = r10.getFirstFullSpanItemInRange(v, v1 + 1, v2, true);
            if(staggeredGridLayoutManager$LazySpanLookup$FullSpanItem0 == null) {
                this.u = false;
                r10.c(v1 + 1);
                return false;
            }
            StaggeredGridLayoutManager.LazySpanLookup.FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItem1 = r10.getFirstFullSpanItemInRange(v, staggeredGridLayoutManager$LazySpanLookup$FullSpanItem0.b, -v2, true);
            if(staggeredGridLayoutManager$LazySpanLookup$FullSpanItem1 == null) {
                r10.c(staggeredGridLayoutManager$LazySpanLookup$FullSpanItem0.b);
            }
            else {
                r10.c(staggeredGridLayoutManager$LazySpanLookup$FullSpanItem1.b + 1);
            }
            this.requestSimpleAnimationsInNextLayout();
            this.requestLayout();
            return true;
        }
        return false;
    }

    public final int f(v1 v10) {
        return this.getChildCount() == 0 ? 0 : z.h(v10, this.c, this.k(!this.v), this.j(!this.v), this, this.v);
    }

    public int[] findFirstCompletelyVisibleItemPositions(int[] arr_v) {
        if(arr_v == null) {
            arr_v = new int[this.a];
        }
        else if(arr_v.length >= this.a) {
        }
        else {
            throw new IllegalArgumentException("Provided int[]\'s size must be more than or equal to span count. Expected:" + this.a + ", array size:" + arr_v.length);
        }
        for(int v = 0; v < this.a; ++v) {
            arr_v[v] = this.b[v].findFirstCompletelyVisibleItemPosition();
        }
        return arr_v;
    }

    public int[] findFirstVisibleItemPositions(int[] arr_v) {
        if(arr_v == null) {
            arr_v = new int[this.a];
        }
        else if(arr_v.length >= this.a) {
        }
        else {
            throw new IllegalArgumentException("Provided int[]\'s size must be more than or equal to span count. Expected:" + this.a + ", array size:" + arr_v.length);
        }
        for(int v = 0; v < this.a; ++v) {
            arr_v[v] = this.b[v].findFirstVisibleItemPosition();
        }
        return arr_v;
    }

    public int[] findLastCompletelyVisibleItemPositions(int[] arr_v) {
        if(arr_v == null) {
            arr_v = new int[this.a];
        }
        else if(arr_v.length >= this.a) {
        }
        else {
            throw new IllegalArgumentException("Provided int[]\'s size must be more than or equal to span count. Expected:" + this.a + ", array size:" + arr_v.length);
        }
        for(int v = 0; v < this.a; ++v) {
            arr_v[v] = this.b[v].findLastCompletelyVisibleItemPosition();
        }
        return arr_v;
    }

    public int[] findLastVisibleItemPositions(int[] arr_v) {
        if(arr_v == null) {
            arr_v = new int[this.a];
        }
        else if(arr_v.length >= this.a) {
        }
        else {
            throw new IllegalArgumentException("Provided int[]\'s size must be more than or equal to span count. Expected:" + this.a + ", array size:" + arr_v.length);
        }
        for(int v = 0; v < this.a; ++v) {
            arr_v[v] = this.b[v].findLastVisibleItemPosition();
        }
        return arr_v;
    }

    public final int g(v1 v10) {
        return this.getChildCount() == 0 ? 0 : z.i(v10, this.c, this.k(!this.v), this.j(!this.v), this, this.v, this.i);
    }

    @Override  // androidx.recyclerview.widget.f1
    public g1 generateDefaultLayoutParams() {
        return this.e == 0 ? new P1(-2, -1) : new P1(-1, -2);
    }

    @Override  // androidx.recyclerview.widget.f1
    public g1 generateLayoutParams(Context context0, AttributeSet attributeSet0) {
        return new P1(context0, attributeSet0);
    }

    // 去混淆评级： 低(20)
    @Override  // androidx.recyclerview.widget.f1
    public g1 generateLayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        return viewGroup$LayoutParams0 instanceof ViewGroup.MarginLayoutParams ? new P1(((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0)) : new P1(viewGroup$LayoutParams0);
    }

    public int getGapStrategy() {
        return this.n;
    }

    public int getOrientation() {
        return this.e;
    }

    public boolean getReverseLayout() {
        return this.h;
    }

    public int getSpanCount() {
        return this.a;
    }

    public final int h(v1 v10) {
        return this.getChildCount() == 0 ? 0 : z.j(v10, this.c, this.k(!this.v), this.j(!this.v), this, this.v);
    }

    public final int i(n1 n10, r0 r00, v1 v10) {
        int v40;
        int v38;
        P1 p11;
        View view1;
        int v36;
        int v35;
        int v24;
        int v23;
        int v15;
        int v6;
        int v5;
        int v4;
        T1 t10;
        int v;
        this.j.set(0, this.a, true);
        r0 r01 = this.g;
        if(!r01.i) {
            v = r00.e == 1 ? r00.g + r00.b : r00.f - r00.b;
        }
        else if(r00.e == 1) {
            v = 0x7FFFFFFF;
        }
        else {
            v = 0x80000000;
        }
        this.C(r00.e, v);
        int v1 = this.i ? this.c.getEndAfterPadding() : this.c.getStartAfterPadding();
        boolean z = false;
        while(r00.c >= 0 && r00.c < v10.getItemCount() && (r01.i || !this.j.isEmpty())) {
            View view0 = n10.getViewForPosition(r00.c);
            r00.c += r00.d;
            P1 p10 = (P1)view0.getLayoutParams();
            int v2 = p10.getViewLayoutPosition();
            R1 r10 = this.m;
            int v3 = r10.a == null || v2 >= r10.a.length ? -1 : r10.a[v2];
            boolean z1 = v3 == -1;
            if(z1) {
                if(p10.f) {
                    t10 = this.b[0];
                }
                else {
                    if(this.v(r00.e)) {
                        v4 = this.a - 1;
                        v5 = -1;
                        v6 = -1;
                    }
                    else {
                        v5 = this.a;
                        v4 = 0;
                        v6 = 1;
                    }
                    T1 t11 = null;
                    if(r00.e == 1) {
                        int v7 = this.c.getStartAfterPadding();
                        int v8 = 0x7FFFFFFF;
                        while(v4 != v5) {
                            T1 t12 = this.b[v4];
                            int v9 = t12.f(v7);
                            if(v9 < v8) {
                                v8 = v9;
                                t11 = t12;
                            }
                            v4 += v6;
                        }
                    }
                    else {
                        int v10_1 = this.c.getEndAfterPadding();
                        int v11 = 0x80000000;
                        while(v4 != v5) {
                            T1 t13 = this.b[v4];
                            int v12 = t13.g(v10_1);
                            if(v12 > v11) {
                                t11 = t13;
                                v11 = v12;
                            }
                            v4 += v6;
                        }
                    }
                    t10 = t11;
                }
                r10.b(v2);
                r10.a[v2] = t10.e;
            }
            else {
                t10 = this.b[v3];
            }
            p10.e = t10;
            if(r00.e == 1) {
                this.addView(view0);
            }
            else {
                this.addView(view0, 0);
            }
            if(!p10.f) {
                v15 = v;
                if(this.e == 1) {
                    int v17 = f1.getChildMeasureSpec(this.f, this.getWidthMode(), 0, p10.width, false);
                    int v18 = this.getPaddingTop();
                    this.t(view0, v17, f1.getChildMeasureSpec(this.getHeight(), this.getHeightMode(), this.getPaddingBottom() + v18, p10.height, true));
                }
                else {
                    int v19 = this.getPaddingLeft();
                    this.t(view0, f1.getChildMeasureSpec(this.getWidth(), this.getWidthMode(), this.getPaddingRight() + v19, p10.width, true), f1.getChildMeasureSpec(this.f, this.getHeightMode(), 0, p10.height, false));
                }
            }
            else if(this.e == 1) {
                int v13 = this.r;
                int v14 = this.getPaddingTop();
                v15 = v;
                this.t(view0, v13, f1.getChildMeasureSpec(this.getHeight(), this.getHeightMode(), this.getPaddingBottom() + v14, p10.height, true));
            }
            else {
                v15 = v;
                int v16 = this.getPaddingLeft();
                this.t(view0, f1.getChildMeasureSpec(this.getWidth(), this.getWidthMode(), this.getPaddingRight() + v16, p10.width, true), this.r);
            }
            if(r00.e == 1) {
                int v20 = p10.f ? this.p(v1) : t10.f(v1);
                int v21 = this.c.getDecoratedMeasurement(view0);
                if(z1 && p10.f) {
                    StaggeredGridLayoutManager.LazySpanLookup.FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItem0 = new StaggeredGridLayoutManager.LazySpanLookup.FullSpanItem();  // 初始化器: Ljava/lang/Object;-><init>()V
                    staggeredGridLayoutManager$LazySpanLookup$FullSpanItem0.d = new int[this.a];
                    for(int v22 = 0; v22 < this.a; ++v22) {
                        int[] arr_v = staggeredGridLayoutManager$LazySpanLookup$FullSpanItem0.d;
                        arr_v[v22] = v20 - this.b[v22].f(v20);
                    }
                    staggeredGridLayoutManager$LazySpanLookup$FullSpanItem0.c = -1;
                    staggeredGridLayoutManager$LazySpanLookup$FullSpanItem0.b = v2;
                    r10.addFullSpanItem(staggeredGridLayoutManager$LazySpanLookup$FullSpanItem0);
                }
                v23 = v21 + v20;
                v24 = v20;
            }
            else {
                int v25 = p10.f ? this.q(v1) : t10.g(v1);
                v24 = v25 - this.c.getDecoratedMeasurement(view0);
                if(z1 && p10.f) {
                    StaggeredGridLayoutManager.LazySpanLookup.FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItem1 = new StaggeredGridLayoutManager.LazySpanLookup.FullSpanItem();  // 初始化器: Ljava/lang/Object;-><init>()V
                    staggeredGridLayoutManager$LazySpanLookup$FullSpanItem1.d = new int[this.a];
                    for(int v26 = 0; v26 < this.a; ++v26) {
                        int[] arr_v1 = staggeredGridLayoutManager$LazySpanLookup$FullSpanItem1.d;
                        arr_v1[v26] = this.b[v26].g(v25) - v25;
                    }
                    staggeredGridLayoutManager$LazySpanLookup$FullSpanItem1.c = 1;
                    staggeredGridLayoutManager$LazySpanLookup$FullSpanItem1.b = v2;
                    r10.addFullSpanItem(staggeredGridLayoutManager$LazySpanLookup$FullSpanItem1);
                }
                v23 = v25;
            }
            int v27 = 1;
            if(p10.f && r00.d == -1) {
                if(z1) {
                    this.u = true;
                }
                else {
                    if(r00.e == 1) {
                        int v28 = this.b[0].f(0x80000000);
                        int v29 = 1;
                        while(v29 < this.a) {
                            if(this.b[v29].f(0x80000000) != v28) {
                                goto label_136;
                            }
                            ++v29;
                        }
                        goto label_139;
                    }
                    else {
                        int v30 = this.b[0].g(0x80000000);
                        int v31 = 1;
                        while(true) {
                            if(v31 >= this.a) {
                                goto label_139;
                            }
                            if(this.b[v31].g(0x80000000) != v30) {
                                break;
                            }
                            ++v31;
                        }
                    }
                label_136:
                    v27 = 0;
                label_139:
                    if((v27 ^ 1) != 0) {
                        StaggeredGridLayoutManager.LazySpanLookup.FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItem2 = r10.getFullSpanItem(v2);
                        if(staggeredGridLayoutManager$LazySpanLookup$FullSpanItem2 != null) {
                            staggeredGridLayoutManager$LazySpanLookup$FullSpanItem2.e = true;
                        }
                        this.u = true;
                    }
                }
            }
            if(r00.e == 1) {
                if(p10.f) {
                    for(int v32 = this.a - 1; v32 >= 0; --v32) {
                        this.b[v32].a(view0);
                    }
                }
                else {
                    p10.e.a(view0);
                }
            }
            else if(p10.f) {
                for(int v33 = this.a - 1; v33 >= 0; --v33) {
                    this.b[v33].j(view0);
                }
            }
            else {
                p10.e.j(view0);
            }
            if(!this.isLayoutRTL() || this.e != 1) {
                int v37 = p10.f ? this.d.getStartAfterPadding() : t10.e * this.f + this.d.getStartAfterPadding();
                v36 = v37;
                v35 = this.d.getDecoratedMeasurement(view0) + v37;
            }
            else {
                int v34 = p10.f ? this.d.getEndAfterPadding() : this.d.getEndAfterPadding() - (this.a - 1 - t10.e) * this.f;
                v35 = v34;
                v36 = v34 - this.d.getDecoratedMeasurement(view0);
            }
            if(this.e == 1) {
                view1 = view0;
                this.layoutDecoratedWithMargins(view0, v36, v24, v35, v23);
                p11 = p10;
            }
            else {
                view1 = view0;
                p11 = p10;
                this.layoutDecoratedWithMargins(view1, v24, v36, v23, v35);
            }
            if(p11.f) {
                v38 = v15;
                this.C(r01.e, v38);
            }
            else {
                v38 = v15;
                this.E(t10, r01.e, v38);
            }
            this.x(n10, r01);
            if(r01.h && view1.hasFocusable()) {
                if(p11.f) {
                    this.j.clear();
                }
                else {
                    this.j.set(t10.e, false);
                }
            }
            z = true;
            v = v38;
        }
        if(!z) {
            this.x(n10, r01);
        }
        if(r01.e == -1) {
            int v39 = this.q(this.c.getStartAfterPadding());
            v40 = this.c.getStartAfterPadding() - v39;
            return v40 <= 0 ? 0 : Math.min(r00.b, v40);
        }
        v40 = this.p(this.c.getEndAfterPadding()) - this.c.getEndAfterPadding();
        return v40 <= 0 ? 0 : Math.min(r00.b, v40);
    }

    public void invalidateSpanAssignments() {
        this.m.a();
        this.requestLayout();
    }

    @Override  // androidx.recyclerview.widget.f1
    public boolean isAutoMeasureEnabled() {
        return this.n != 0;
    }

    public final boolean isLayoutRTL() {
        return this.getLayoutDirection() == 1;
    }

    public final View j(boolean z) {
        int v = this.c.getStartAfterPadding();
        int v1 = this.c.getEndAfterPadding();
        int v2 = this.getChildCount() - 1;
        View view0 = null;
        while(v2 >= 0) {
            View view1 = this.getChildAt(v2);
            int v3 = this.c.getDecoratedStart(view1);
            int v4 = this.c.getDecoratedEnd(view1);
            if(v4 > v && v3 < v1) {
                if(v4 <= v1 || !z) {
                    return view1;
                }
                if(view0 == null) {
                    view0 = view1;
                }
            }
            --v2;
        }
        return view0;
    }

    public final View k(boolean z) {
        int v = this.c.getStartAfterPadding();
        int v1 = this.c.getEndAfterPadding();
        int v2 = this.getChildCount();
        View view0 = null;
        for(int v3 = 0; v3 < v2; ++v3) {
            View view1 = this.getChildAt(v3);
            int v4 = this.c.getDecoratedStart(view1);
            if(this.c.getDecoratedEnd(view1) > v && v4 < v1) {
                if(v4 >= v || !z) {
                    return view1;
                }
                if(view0 == null) {
                    view0 = view1;
                }
            }
        }
        return view0;
    }

    public final void l(n1 n10, v1 v10, boolean z) {
        int v = this.p(0x80000000);
        if(v == 0x80000000) {
            return;
        }
        int v1 = this.c.getEndAfterPadding() - v;
        if(v1 > 0) {
            int v2 = v1 - -this.scrollBy(-v1, n10, v10);
            if(z && v2 > 0) {
                this.c.offsetChildren(v2);
            }
        }
    }

    public final void m(n1 n10, v1 v10, boolean z) {
        int v = this.q(0x7FFFFFFF);
        if(v == 0x7FFFFFFF) {
            return;
        }
        int v1 = v - this.c.getStartAfterPadding();
        if(v1 > 0) {
            int v2 = v1 - this.scrollBy(v1, n10, v10);
            if(z && v2 > 0) {
                this.c.offsetChildren(-v2);
            }
        }
    }

    public final int n() {
        return this.getChildCount() == 0 ? 0 : this.getPosition(this.getChildAt(0));
    }

    public final int o() {
        int v = this.getChildCount();
        return v == 0 ? 0 : this.getPosition(this.getChildAt(v - 1));
    }

    @Override  // androidx.recyclerview.widget.f1
    public void offsetChildrenHorizontal(int v) {
        super.offsetChildrenHorizontal(v);
        for(int v1 = 0; v1 < this.a; ++v1) {
            T1 t10 = this.b[v1];
            int v2 = t10.b;
            if(v2 != 0x80000000) {
                t10.b = v2 + v;
            }
            int v3 = t10.c;
            if(v3 != 0x80000000) {
                t10.c = v3 + v;
            }
        }
    }

    @Override  // androidx.recyclerview.widget.f1
    public void offsetChildrenVertical(int v) {
        super.offsetChildrenVertical(v);
        for(int v1 = 0; v1 < this.a; ++v1) {
            T1 t10 = this.b[v1];
            int v2 = t10.b;
            if(v2 != 0x80000000) {
                t10.b = v2 + v;
            }
            int v3 = t10.c;
            if(v3 != 0x80000000) {
                t10.c = v3 + v;
            }
        }
    }

    @Override  // androidx.recyclerview.widget.f1
    public void onAdapterChanged(Q0 q00, Q0 q01) {
        this.m.a();
        for(int v = 0; v < this.a; ++v) {
            this.b[v].d();
        }
    }

    @Override  // androidx.recyclerview.widget.f1
    public void onDetachedFromWindow(RecyclerView recyclerView0, n1 n10) {
        super.onDetachedFromWindow(recyclerView0, n10);
        this.removeCallbacks(this.x);
        for(int v = 0; v < this.a; ++v) {
            this.b[v].d();
        }
        recyclerView0.requestLayout();
    }

    @Override  // androidx.recyclerview.widget.f1
    public View onFocusSearchFailed(View view0, int v, n1 n10, v1 v10) {
        int v1;
        if(this.getChildCount() == 0) {
            return null;
        }
        View view1 = this.findContainingItemView(view0);
        if(view1 == null) {
            return null;
        }
        this.A();
        switch(v) {
            case 1: {
                v1 = this.e == 1 || !this.isLayoutRTL() ? -1 : 1;
                break;
            }
            case 2: {
                if(this.e == 1) {
                    v1 = 1;
                }
                else if(this.isLayoutRTL()) {
                    v1 = -1;
                }
                else {
                    v1 = 1;
                }
                break;
            }
            case 17: {
                v1 = this.e == 0 ? -1 : 0x80000000;
                break;
            }
            case 33: {
                v1 = this.e == 1 ? -1 : 0x80000000;
                break;
            }
            case 66: {
                v1 = this.e == 0 ? 1 : 0x80000000;
                break;
            }
            case 130: {
                v1 = this.e == 1 ? 1 : 0x80000000;
                break;
            }
            default: {
                v1 = 0x80000000;
            }
        }
        if(v1 == 0x80000000) {
            return null;
        }
        P1 p10 = (P1)view1.getLayoutParams();
        boolean z = p10.f;
        T1 t10 = p10.e;
        int v2 = v1 == 1 ? this.o() : this.n();
        this.D(v2, v10);
        this.B(v1);
        this.g.c = this.g.d + v2;
        this.g.b = (int)(((float)this.c.getTotalSpace()) * 0.333333f);
        this.g.h = true;
        this.g.a = false;
        this.i(n10, this.g, v10);
        this.o = this.i;
        if(!z) {
            View view2 = t10.getFocusableViewAfter(v2, v1);
            if(view2 != null && view2 != view1) {
                return view2;
            }
        }
        if(this.v(v1)) {
            for(int v4 = this.a - 1; v4 >= 0; --v4) {
                View view3 = this.b[v4].getFocusableViewAfter(v2, v1);
                if(view3 != null && view3 != view1) {
                    return view3;
                }
            }
        }
        else {
            for(int v5 = 0; v5 < this.a; ++v5) {
                View view4 = this.b[v5].getFocusableViewAfter(v2, v1);
                if(view4 != null && view4 != view1) {
                    return view4;
                }
            }
        }
        boolean z1 = !this.h == (v1 == -1 ? 1 : 0);
        if(!z) {
            View view5 = this.findViewByPosition((z1 ? t10.findFirstPartiallyVisibleItemPosition() : t10.findLastPartiallyVisibleItemPosition()));
            if(view5 != null && view5 != view1) {
                return view5;
            }
        }
        if(this.v(v1)) {
            for(int v6 = this.a - 1; v6 >= 0; --v6) {
                if(v6 != t10.e) {
                    View view6 = this.findViewByPosition((z1 ? this.b[v6].findFirstPartiallyVisibleItemPosition() : this.b[v6].findLastPartiallyVisibleItemPosition()));
                    if(view6 != null && view6 != view1) {
                        return view6;
                    }
                }
            }
            return null;
        }
        for(int v3 = 0; v3 < this.a; ++v3) {
            View view7 = this.findViewByPosition((z1 ? this.b[v3].findFirstPartiallyVisibleItemPosition() : this.b[v3].findLastPartiallyVisibleItemPosition()));
            if(view7 != null && view7 != view1) {
                return view7;
            }
        }
        return null;
    }

    @Override  // androidx.recyclerview.widget.f1
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent0) {
        super.onInitializeAccessibilityEvent(accessibilityEvent0);
        if(this.getChildCount() > 0) {
            View view0 = this.k(false);
            View view1 = this.j(false);
            if(view0 != null && view1 != null) {
                int v = this.getPosition(view0);
                int v1 = this.getPosition(view1);
                if(v < v1) {
                    accessibilityEvent0.setFromIndex(v);
                    accessibilityEvent0.setToIndex(v1);
                    return;
                }
                accessibilityEvent0.setFromIndex(v1);
                accessibilityEvent0.setToIndex(v);
            }
        }
    }

    @Override  // androidx.recyclerview.widget.f1
    public void onItemsAdded(RecyclerView recyclerView0, int v, int v1) {
        this.r(v, v1, 1);
    }

    @Override  // androidx.recyclerview.widget.f1
    public void onItemsChanged(RecyclerView recyclerView0) {
        this.m.a();
        this.requestLayout();
    }

    @Override  // androidx.recyclerview.widget.f1
    public void onItemsMoved(RecyclerView recyclerView0, int v, int v1, int v2) {
        this.r(v, v1, 8);
    }

    @Override  // androidx.recyclerview.widget.f1
    public void onItemsRemoved(RecyclerView recyclerView0, int v, int v1) {
        this.r(v, v1, 2);
    }

    @Override  // androidx.recyclerview.widget.f1
    public void onItemsUpdated(RecyclerView recyclerView0, int v, int v1, Object object0) {
        this.r(v, v1, 4);
    }

    @Override  // androidx.recyclerview.widget.f1
    public void onLayoutChildren(n1 n10, v1 v10) {
        this.u(n10, v10, true);
    }

    @Override  // androidx.recyclerview.widget.f1
    public void onLayoutCompleted(v1 v10) {
        super.onLayoutCompleted(v10);
        this.k = -1;
        this.l = 0x80000000;
        this.q = null;
        this.t.a();
    }

    @Override  // androidx.recyclerview.widget.f1
    public void onRestoreInstanceState(Parcelable parcelable0) {
        if(parcelable0 instanceof SavedState) {
            this.q = (SavedState)parcelable0;
            if(this.k != -1) {
                ((SavedState)parcelable0).e = null;
                ((SavedState)parcelable0).d = 0;
                ((SavedState)parcelable0).b = -1;
                ((SavedState)parcelable0).c = -1;
                ((SavedState)parcelable0).e = null;
                ((SavedState)parcelable0).d = 0;
                ((SavedState)parcelable0).f = 0;
                ((SavedState)parcelable0).g = null;
                ((SavedState)parcelable0).h = null;
            }
            this.requestLayout();
        }
    }

    @Override  // androidx.recyclerview.widget.f1
    public Parcelable onSaveInstanceState() {
        int v2;
        SavedState staggeredGridLayoutManager$SavedState0 = this.q;
        if(staggeredGridLayoutManager$SavedState0 != null) {
            return new SavedState(staggeredGridLayoutManager$SavedState0);
        }
        Parcelable parcelable0 = new SavedState();
        parcelable0.i = this.h;
        parcelable0.j = this.o;
        parcelable0.k = this.p;
        R1 r10 = this.m;
        if(r10 == null) {
            parcelable0.f = 0;
        }
        else {
            int[] arr_v = r10.a;
            if(arr_v == null) {
                parcelable0.f = 0;
            }
            else {
                parcelable0.g = arr_v;
                parcelable0.f = arr_v.length;
                parcelable0.h = r10.b;
            }
        }
        int v1 = -1;
        if(this.getChildCount() > 0) {
            parcelable0.b = this.o ? this.o() : this.n();
            View view0 = this.i ? this.j(true) : this.k(true);
            if(view0 != null) {
                v1 = this.getPosition(view0);
            }
            parcelable0.c = v1;
            parcelable0.d = this.a;
            parcelable0.e = new int[this.a];
            for(int v = 0; v < this.a; ++v) {
                if(this.o) {
                    v2 = this.b[v].f(0x80000000);
                    if(v2 != 0x80000000) {
                        v2 -= this.c.getEndAfterPadding();
                    }
                }
                else {
                    v2 = this.b[v].g(0x80000000);
                    if(v2 != 0x80000000) {
                        v2 -= this.c.getStartAfterPadding();
                    }
                }
                parcelable0.e[v] = v2;
            }
            return parcelable0;
        }
        parcelable0.b = -1;
        parcelable0.c = -1;
        parcelable0.d = 0;
        return parcelable0;
    }

    @Override  // androidx.recyclerview.widget.f1
    public void onScrollStateChanged(int v) {
        if(v == 0) {
            this.e();
        }
    }

    public final int p(int v) {
        int v1 = this.b[0].f(v);
        for(int v2 = 1; v2 < this.a; ++v2) {
            int v3 = this.b[v2].f(v);
            if(v3 > v1) {
                v1 = v3;
            }
        }
        return v1;
    }

    public final int q(int v) {
        int v1 = this.b[0].g(v);
        for(int v2 = 1; v2 < this.a; ++v2) {
            int v3 = this.b[v2].g(v);
            if(v3 < v1) {
                v1 = v3;
            }
        }
        return v1;
    }

    public final void r(int v, int v1, int v2) {
        int v5;
        int v4;
        int v3 = this.i ? this.o() : this.n();
        if(v2 != 8) {
            v4 = v + v1;
            v5 = v;
        }
        else if(v < v1) {
            v4 = v1 + 1;
            v5 = v;
        }
        else {
            v4 = v + 1;
            v5 = v1;
        }
        R1 r10 = this.m;
        r10.d(v5);
        if(v2 == 1) {
            r10.e(v, v1);
        }
        else {
            switch(v2) {
                case 2: {
                    r10.f(v, v1);
                    break;
                }
                case 8: {
                    r10.f(v, 1);
                    r10.e(v1, 1);
                }
            }
        }
        if(v4 <= v3) {
            return;
        }
        if(v5 <= (this.i ? this.n() : this.o())) {
            this.requestLayout();
        }
    }

    public final View s() {
        boolean z;
        int v5;
        int v = this.getChildCount();
        int v1 = v - 1;
        BitSet bitSet0 = new BitSet(this.a);
        bitSet0.set(0, this.a, true);
        int v2 = -1;
        int v3 = this.e != 1 || !this.isLayoutRTL() ? -1 : 1;
        if(this.i) {
            v = -1;
        }
        else {
            v1 = 0;
        }
        if(v1 < v) {
            v2 = 1;
        }
        while(v1 != v) {
            View view0 = this.getChildAt(v1);
            P1 p10 = (P1)view0.getLayoutParams();
            if(bitSet0.get(p10.e.e)) {
                T1 t10 = p10.e;
                if(this.i) {
                    int v4 = t10.c;
                    if(v4 == 0x80000000) {
                        t10.b();
                        v4 = t10.c;
                    }
                    if(v4 < this.c.getEndAfterPadding()) {
                        v5 = !((P1)((View)d.b(t10.a, 1)).getLayoutParams()).f;
                        goto label_33;
                    }
                }
                else {
                    int v6 = t10.b;
                    if(v6 == 0x80000000) {
                        t10.c();
                        v6 = t10.b;
                    }
                    if(v6 > this.c.getStartAfterPadding()) {
                        v5 = !((P1)((View)t10.a.get(0)).getLayoutParams()).f;
                        goto label_33;
                    }
                }
                v5 = 0;
            label_33:
                if(v5 != 0) {
                    return view0;
                }
                bitSet0.clear(p10.e.e);
            }
            if(!p10.f) {
                int v7 = v1 + v2;
                if(v7 != v) {
                    View view1 = this.getChildAt(v7);
                    if(this.i) {
                        int v8 = this.c.getDecoratedEnd(view0);
                        int v9 = this.c.getDecoratedEnd(view1);
                        if(v8 < v9) {
                            return view0;
                        }
                        if(v8 == v9) {
                            z = true;
                            goto label_56;
                        }
                    }
                    else {
                        int v10 = this.c.getDecoratedStart(view0);
                        int v11 = this.c.getDecoratedStart(view1);
                        if(v10 > v11) {
                            return view0;
                        }
                        if(v10 == v11) {
                            z = true;
                            goto label_56;
                        }
                    }
                    z = false;
                label_56:
                    if(z) {
                        P1 p11 = (P1)view1.getLayoutParams();
                        if((p10.e.e - p11.e.e >= 0 ? 0 : 1) != (v3 >= 0 ? 0 : 1)) {
                            return view0;
                        }
                    }
                }
            }
            v1 += v2;
        }
        return null;
    }

    public final int scrollBy(int v, n1 n10, v1 v10) {
        if(this.getChildCount() != 0 && v != 0) {
            this.w(v, v10);
            r0 r00 = this.g;
            int v1 = this.i(n10, r00, v10);
            if(r00.b >= v1) {
                v = v >= 0 ? v1 : -v1;
            }
            this.c.offsetChildren(-v);
            this.o = this.i;
            r00.b = 0;
            this.x(n10, r00);
            return v;
        }
        return 0;
    }

    @Override  // androidx.recyclerview.widget.f1
    public int scrollHorizontallyBy(int v, n1 n10, v1 v10) {
        return this.scrollBy(v, n10, v10);
    }

    @Override  // androidx.recyclerview.widget.f1
    public void scrollToPosition(int v) {
        SavedState staggeredGridLayoutManager$SavedState0 = this.q;
        if(staggeredGridLayoutManager$SavedState0 != null && staggeredGridLayoutManager$SavedState0.b != v) {
            staggeredGridLayoutManager$SavedState0.e = null;
            staggeredGridLayoutManager$SavedState0.d = 0;
            staggeredGridLayoutManager$SavedState0.b = -1;
            staggeredGridLayoutManager$SavedState0.c = -1;
        }
        this.k = v;
        this.l = 0x80000000;
        this.requestLayout();
    }

    public void scrollToPositionWithOffset(int v, int v1) {
        SavedState staggeredGridLayoutManager$SavedState0 = this.q;
        if(staggeredGridLayoutManager$SavedState0 != null) {
            staggeredGridLayoutManager$SavedState0.e = null;
            staggeredGridLayoutManager$SavedState0.d = 0;
            staggeredGridLayoutManager$SavedState0.b = -1;
            staggeredGridLayoutManager$SavedState0.c = -1;
        }
        this.k = v;
        this.l = v1;
        this.requestLayout();
    }

    @Override  // androidx.recyclerview.widget.f1
    public int scrollVerticallyBy(int v, n1 n10, v1 v10) {
        return this.scrollBy(v, n10, v10);
    }

    public void setGapStrategy(int v) {
        this.assertNotInLayoutOrScroll(null);
        if(v == this.n) {
            return;
        }
        if(v != 0 && v != 2) {
            throw new IllegalArgumentException("invalid gap strategy. Must be GAP_HANDLING_NONE or GAP_HANDLING_MOVE_ITEMS_BETWEEN_SPANS");
        }
        this.n = v;
        this.requestLayout();
    }

    @Override  // androidx.recyclerview.widget.f1
    public void setMeasuredDimension(Rect rect0, int v, int v1) {
        int v7;
        int v6;
        int v2 = this.getPaddingLeft();
        int v3 = this.getPaddingRight() + v2;
        int v4 = this.getPaddingTop();
        int v5 = this.getPaddingBottom() + v4;
        if(this.e == 1) {
            v6 = f1.chooseSize(v1, rect0.height() + v5, this.getMinimumHeight());
            v7 = f1.chooseSize(v, this.f * this.a + v3, this.getMinimumWidth());
        }
        else {
            v7 = f1.chooseSize(v, rect0.width() + v3, this.getMinimumWidth());
            v6 = f1.chooseSize(v1, this.f * this.a + v5, this.getMinimumHeight());
        }
        this.setMeasuredDimension(v7, v6);
    }

    public void setOrientation(int v) {
        if(v != 0 && v != 1) {
            throw new IllegalArgumentException("invalid orientation.");
        }
        this.assertNotInLayoutOrScroll(null);
        if(v == this.e) {
            return;
        }
        this.e = v;
        G0 g00 = this.c;
        this.c = this.d;
        this.d = g00;
        this.requestLayout();
    }

    public void setReverseLayout(boolean z) {
        this.assertNotInLayoutOrScroll(null);
        SavedState staggeredGridLayoutManager$SavedState0 = this.q;
        if(staggeredGridLayoutManager$SavedState0 != null && staggeredGridLayoutManager$SavedState0.i != z) {
            staggeredGridLayoutManager$SavedState0.i = z;
        }
        this.h = z;
        this.requestLayout();
    }

    public void setSpanCount(int v) {
        this.assertNotInLayoutOrScroll(null);
        if(v != this.a) {
            this.invalidateSpanAssignments();
            this.a = v;
            this.j = new BitSet(this.a);
            this.b = new T1[this.a];
            for(int v1 = 0; v1 < this.a; ++v1) {
                T1[] arr_t1 = this.b;
                arr_t1[v1] = new T1(this, v1);
            }
            this.requestLayout();
        }
    }

    @Override  // androidx.recyclerview.widget.f1
    public void smoothScrollToPosition(RecyclerView recyclerView0, v1 v10, int v) {
        w0 w00 = new w0(recyclerView0.getContext());
        w00.setTargetPosition(v);
        this.startSmoothScroll(w00);
    }

    @Override  // androidx.recyclerview.widget.f1
    public boolean supportsPredictiveItemAnimations() {
        return this.q == null;
    }

    public final void t(View view0, int v, int v1) {
        this.calculateItemDecorationsForChild(view0, this.s);
        P1 p10 = (P1)view0.getLayoutParams();
        int v2 = StaggeredGridLayoutManager.F(v, p10.leftMargin + this.s.left, p10.rightMargin + this.s.right);
        int v3 = StaggeredGridLayoutManager.F(v1, p10.topMargin + this.s.top, p10.bottomMargin + this.s.bottom);
        if(this.shouldMeasureChild(view0, v2, v3, p10)) {
            view0.measure(v2, v3);
        }
    }

    public final void u(n1 n10, v1 v10, boolean z) {
        boolean z1 = true;
        O1 o10 = this.t;
        if((this.q != null || this.k != -1) && v10.getItemCount() == 0) {
            this.removeAndRecycleAllViews(n10);
            o10.a();
            return;
        }
        boolean z2 = !o10.e || this.k != -1 || this.q != null;
        R1 r10 = this.m;
        StaggeredGridLayoutManager staggeredGridLayoutManager0 = o10.g;
        if(z2) {
            o10.a();
            SavedState staggeredGridLayoutManager$SavedState0 = this.q;
            if(staggeredGridLayoutManager$SavedState0 == null) {
                this.A();
                o10.c = this.i;
            }
            else {
                int v = staggeredGridLayoutManager$SavedState0.d;
                if(v > 0) {
                    if(v == this.a) {
                        for(int v1 = 0; v1 < this.a; ++v1) {
                            this.b[v1].d();
                            SavedState staggeredGridLayoutManager$SavedState1 = this.q;
                            int v2 = staggeredGridLayoutManager$SavedState1.e[v1];
                            if(v2 != 0x80000000) {
                                v2 += (staggeredGridLayoutManager$SavedState1.j ? this.c.getEndAfterPadding() : this.c.getStartAfterPadding());
                            }
                            T1 t10 = this.b[v1];
                            t10.b = v2;
                            t10.c = v2;
                        }
                    }
                    else {
                        staggeredGridLayoutManager$SavedState0.e = null;
                        staggeredGridLayoutManager$SavedState0.d = 0;
                        staggeredGridLayoutManager$SavedState0.f = 0;
                        staggeredGridLayoutManager$SavedState0.g = null;
                        staggeredGridLayoutManager$SavedState0.h = null;
                        staggeredGridLayoutManager$SavedState0.b = staggeredGridLayoutManager$SavedState0.c;
                    }
                }
                this.p = this.q.k;
                this.setReverseLayout(this.q.i);
                this.A();
                SavedState staggeredGridLayoutManager$SavedState2 = this.q;
                int v3 = staggeredGridLayoutManager$SavedState2.b;
                if(v3 == -1) {
                    o10.c = this.i;
                }
                else {
                    this.k = v3;
                    o10.c = staggeredGridLayoutManager$SavedState2.j;
                }
                if(staggeredGridLayoutManager$SavedState2.f > 1) {
                    r10.a = staggeredGridLayoutManager$SavedState2.g;
                    r10.b = staggeredGridLayoutManager$SavedState2.h;
                }
            }
            if(v10.isPreLayout()) {
            label_97:
                int v9 = 0;
                if(this.o) {
                    int v10_1 = v10.getItemCount();
                    for(int v11 = this.getChildCount() - 1; v11 >= 0; --v11) {
                        int v12 = this.getPosition(this.getChildAt(v11));
                        if(v12 >= 0 && v12 < v10_1) {
                            v9 = v12;
                            break;
                        }
                    }
                }
                else {
                    int v13 = v10.getItemCount();
                    int v14 = this.getChildCount();
                    for(int v15 = 0; v15 < v14; ++v15) {
                        int v16 = this.getPosition(this.getChildAt(v15));
                        if(v16 >= 0 && v16 < v13) {
                            v9 = v16;
                            break;
                        }
                    }
                }
                o10.a = v9;
                o10.b = 0x80000000;
            }
            else {
                int v4 = this.k;
                if(v4 == -1) {
                    goto label_97;
                }
                else if(v4 < 0 || v4 >= v10.getItemCount()) {
                    this.k = -1;
                    this.l = 0x80000000;
                    goto label_97;
                }
                else if(this.q != null && this.q.b != -1 && this.q.d >= 1) {
                    o10.b = 0x80000000;
                    o10.a = this.k;
                }
                else {
                    View view0 = this.findViewByPosition(this.k);
                    if(view0 == null) {
                        int v7 = this.k;
                        o10.a = v7;
                        int v8 = this.l;
                        if(v8 == 0x80000000) {
                            boolean z3 = this.d(v7) == 1;
                            o10.c = z3;
                            o10.b = z3 ? staggeredGridLayoutManager0.c.getEndAfterPadding() : staggeredGridLayoutManager0.c.getStartAfterPadding();
                        }
                        else if(o10.c) {
                            o10.b = staggeredGridLayoutManager0.c.getEndAfterPadding() - v8;
                        }
                        else {
                            o10.b = staggeredGridLayoutManager0.c.getStartAfterPadding() + v8;
                        }
                        o10.d = true;
                    }
                    else {
                        o10.a = this.i ? this.o() : this.n();
                        if(this.l == 0x80000000) {
                            if(this.c.getDecoratedMeasurement(view0) > this.c.getTotalSpace()) {
                                o10.b = o10.c ? this.c.getEndAfterPadding() : this.c.getStartAfterPadding();
                            }
                            else {
                                int v5 = this.c.getDecoratedStart(view0) - this.c.getStartAfterPadding();
                                if(v5 < 0) {
                                    o10.b = -v5;
                                }
                                else {
                                    int v6 = this.c.getEndAfterPadding() - this.c.getDecoratedEnd(view0);
                                    o10.b = v6 < 0 ? v6 : 0x80000000;
                                }
                            }
                        }
                        else if(o10.c) {
                            o10.b = this.c.getEndAfterPadding() - this.l - this.c.getDecoratedEnd(view0);
                        }
                        else {
                            o10.b = this.c.getStartAfterPadding() + this.l - this.c.getDecoratedStart(view0);
                        }
                    }
                }
            }
            o10.e = true;
        }
        if(this.q == null && this.k == -1 && (o10.c != this.o || this.isLayoutRTL() != this.p)) {
            r10.a();
            o10.d = true;
        }
        if(this.getChildCount() > 0 && (this.q == null || this.q.d < 1)) {
            if(o10.d) {
                for(int v17 = 0; v17 < this.a; ++v17) {
                    this.b[v17].d();
                    int v18 = o10.b;
                    if(v18 != 0x80000000) {
                        T1 t11 = this.b[v17];
                        t11.b = v18;
                        t11.c = v18;
                    }
                }
            }
            else if(z2 || o10.f == null) {
                for(int v21 = 0; v21 < this.a; ++v21) {
                    T1 t13 = this.b[v21];
                    boolean z4 = this.i;
                    int v22 = o10.b;
                    int v23 = z4 ? t13.f(0x80000000) : t13.g(0x80000000);
                    t13.d();
                    if(v23 != 0x80000000 && ((!z4 || v23 >= t13.f.c.getEndAfterPadding()) && (z4 || v23 <= t13.f.c.getStartAfterPadding()))) {
                        if(v22 != 0x80000000) {
                            v23 += v22;
                        }
                        t13.c = v23;
                        t13.b = v23;
                    }
                }
                T1[] arr_t1 = this.b;
                if(o10.f == null || o10.f.length < arr_t1.length) {
                    o10.f = new int[staggeredGridLayoutManager0.b.length];
                }
                for(int v24 = 0; v24 < arr_t1.length; ++v24) {
                    int[] arr_v = o10.f;
                    arr_v[v24] = arr_t1[v24].g(0x80000000);
                }
            }
            else {
                for(int v19 = 0; v19 < this.a; ++v19) {
                    T1 t12 = this.b[v19];
                    t12.d();
                    int v20 = o10.f[v19];
                    t12.b = v20;
                    t12.c = v20;
                }
            }
        }
        this.detachAndScrapAttachedViews(n10);
        r0 r00 = this.g;
        r00.a = false;
        this.u = false;
        int v25 = this.d.getTotalSpace();
        this.f = v25 / this.a;
        this.r = View.MeasureSpec.makeMeasureSpec(v25, this.d.getMode());
        this.D(o10.a, v10);
        if(o10.c) {
            this.B(-1);
            this.i(n10, r00, v10);
            this.B(1);
        }
        else {
            this.B(1);
            this.i(n10, r00, v10);
            this.B(-1);
        }
        r00.c = o10.a + r00.d;
        this.i(n10, r00, v10);
        if(this.d.getMode() != 0x40000000) {
            int v26 = this.getChildCount();
            float f = 0.0f;
            for(int v27 = 0; v27 < v26; ++v27) {
                View view1 = this.getChildAt(v27);
                float f1 = (float)this.d.getDecoratedMeasurement(view1);
                if(f1 >= f) {
                    if(((P1)view1.getLayoutParams()).isFullSpan()) {
                        f1 = f1 * 1.0f / ((float)this.a);
                    }
                    f = Math.max(f, f1);
                }
            }
            int v28 = this.f;
            int v29 = Math.round(f * ((float)this.a));
            v29 = this.d.getMode() == 0x80000000 ? Math.min(v29, this.d.getTotalSpace()) : Math.round(f * ((float)this.a));
            this.f = v29 / this.a;
            this.r = View.MeasureSpec.makeMeasureSpec(v29, this.d.getMode());
            if(this.f != v28) {
                for(int v30 = 0; v30 < v26; ++v30) {
                    View view2 = this.getChildAt(v30);
                    P1 p10 = (P1)view2.getLayoutParams();
                    if(!p10.f) {
                        if(!this.isLayoutRTL() || this.e != 1) {
                            int v32 = this.f * p10.e.e;
                            int v33 = p10.e.e * v28;
                            if(this.e == 1) {
                                view2.offsetLeftAndRight(v32 - v33);
                            }
                            else {
                                view2.offsetTopAndBottom(v32 - v33);
                            }
                        }
                        else {
                            int v31 = -(this.a - 1 - p10.e.e);
                            view2.offsetLeftAndRight(this.f * v31 - v31 * v28);
                        }
                    }
                }
            }
        }
        if(this.getChildCount() > 0) {
            if(this.i) {
                this.l(n10, v10, true);
                this.m(n10, v10, false);
            }
            else {
                this.m(n10, v10, true);
                this.l(n10, v10, false);
            }
        }
        if(!z || v10.isPreLayout() || this.n == 0 || this.getChildCount() <= 0 || !this.u && this.s() == null) {
            z1 = false;
        }
        else {
            this.removeCallbacks(this.x);
            if(!this.e()) {
                z1 = false;
            }
        }
        if(v10.isPreLayout()) {
            o10.a();
        }
        this.o = o10.c;
        this.p = this.isLayoutRTL();
        if(z1) {
            o10.a();
            this.u(n10, v10, false);
        }
    }

    public final boolean v(int v) {
        return this.e == 0 ? v == -1 != this.i : v == -1 == this.i == this.isLayoutRTL();
    }

    public final void w(int v, v1 v10) {
        int v2;
        int v1;
        if(v > 0) {
            v1 = this.o();
            v2 = 1;
        }
        else {
            v1 = this.n();
            v2 = -1;
        }
        this.g.a = true;
        this.D(v1, v10);
        this.B(v2);
        this.g.c = v1 + this.g.d;
        this.g.b = Math.abs(v);
    }

    public final void x(n1 n10, r0 r00) {
        int v = 1;
        if(r00.a && !r00.i) {
            if(r00.b == 0) {
                if(r00.e == -1) {
                    this.y(r00.g, n10);
                    return;
                }
                this.z(r00.f, n10);
                return;
            }
            if(r00.e == -1) {
                int v1 = r00.f;
                int v2 = this.b[0].g(v1);
                while(v < this.a) {
                    int v3 = this.b[v].g(v1);
                    if(v3 > v2) {
                        v2 = v3;
                    }
                    ++v;
                }
                int v4 = v1 - v2;
                this.y((v4 >= 0 ? r00.g - Math.min(v4, r00.b) : r00.g), n10);
                return;
            }
            int v5 = r00.g;
            int v6 = this.b[0].f(v5);
            while(v < this.a) {
                int v7 = this.b[v].f(v5);
                if(v7 < v6) {
                    v6 = v7;
                }
                ++v;
            }
            int v8 = v6 - r00.g;
            this.z((v8 >= 0 ? Math.min(v8, r00.b) + r00.f : r00.f), n10);
        }
    }

    public final void y(int v, n1 n10) {
        for(int v1 = this.getChildCount() - 1; v1 >= 0; --v1) {
            View view0 = this.getChildAt(v1);
            if(this.c.getDecoratedStart(view0) < v || this.c.getTransformedStartWithDecoration(view0) < v) {
                break;
            }
            P1 p10 = (P1)view0.getLayoutParams();
            if(p10.f) {
                for(int v3 = 0; v3 < this.a; ++v3) {
                    if(this.b[v3].a.size() == 1) {
                        return;
                    }
                }
                for(int v2 = 0; v2 < this.a; ++v2) {
                    this.b[v2].h();
                }
            }
            else {
                if(p10.e.a.size() == 1) {
                    return;
                }
                p10.e.h();
            }
            this.removeAndRecycleView(view0, n10);
        }
    }

    public final void z(int v, n1 n10) {
        while(this.getChildCount() > 0) {
            View view0 = this.getChildAt(0);
            if(this.c.getDecoratedEnd(view0) > v || this.c.getTransformedEndWithDecoration(view0) > v) {
                break;
            }
            P1 p10 = (P1)view0.getLayoutParams();
            if(p10.f) {
                for(int v2 = 0; v2 < this.a; ++v2) {
                    if(this.b[v2].a.size() == 1) {
                        return;
                    }
                }
                for(int v1 = 0; v1 < this.a; ++v1) {
                    this.b[v1].i();
                }
            }
            else {
                if(p10.e.a.size() == 1) {
                    return;
                }
                p10.e.i();
            }
            this.removeAndRecycleView(view0, n10);
        }
    }
}

