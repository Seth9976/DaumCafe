package androidx.recyclerview.widget;

import B.e;
import G0.r;
import G0.u;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View.MeasureSpec;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import android.widget.GridView;
import java.util.Arrays;

public class GridLayoutManager extends LinearLayoutManager {
    public static final int DEFAULT_SPAN_COUNT = -1;
    public boolean a;
    public int b;
    public int[] c;
    public View[] d;
    public final SparseIntArray e;
    public final SparseIntArray f;
    public c0 g;
    public final Rect h;
    public boolean i;

    public GridLayoutManager(Context context0, int v) {
        super(context0);
        this.a = false;
        this.b = -1;
        this.e = new SparseIntArray();
        this.f = new SparseIntArray();
        this.g = new a0();
        this.h = new Rect();
        this.setSpanCount(v);
    }

    public GridLayoutManager(Context context0, int v, int v1, boolean z) {
        super(context0, v1, z);
        this.a = false;
        this.b = -1;
        this.e = new SparseIntArray();
        this.f = new SparseIntArray();
        this.g = new a0();
        this.h = new Rect();
        this.setSpanCount(v);
    }

    public GridLayoutManager(Context context0, AttributeSet attributeSet0, int v, int v1) {
        super(context0, attributeSet0, v, v1);
        this.a = false;
        this.b = -1;
        this.e = new SparseIntArray();
        this.f = new SparseIntArray();
        this.g = new a0();
        this.h = new Rect();
        this.setSpanCount(f1.getProperties(context0, attributeSet0, v, v1).spanCount);
    }

    public final void A() {
        int v1;
        int v;
        if(this.getOrientation() == 1) {
            v = this.getWidth() - this.getPaddingRight();
            v1 = this.getPaddingLeft();
        }
        else {
            v = this.getHeight() - this.getPaddingBottom();
            v1 = this.getPaddingTop();
        }
        this.r(v - v1);
    }

    @Override  // androidx.recyclerview.widget.f1
    public boolean checkLayoutParams(g1 g10) {
        return g10 instanceof b0;
    }

    @Override  // androidx.recyclerview.widget.LinearLayoutManager
    public final void collectPrefetchPositionsForLayoutState(v1 v10, u0 u00, d1 d10) {
        int v = this.b;
        for(int v1 = 0; v1 < this.b && (u00.d >= 0 && u00.d < v10.getItemCount() && v > 0); ++v1) {
            int v2 = u00.d;
            ((X)d10).addPosition(v2, Math.max(0, u00.g));
            v -= this.g.getSpanSize(v2);
            u00.d += u00.e;
        }
    }

    // 去混淆评级： 低(20)
    @Override  // androidx.recyclerview.widget.LinearLayoutManager
    public int computeHorizontalScrollOffset(v1 v10) {
        return this.i ? this.s(v10) : super.computeHorizontalScrollOffset(v10);
    }

    // 去混淆评级： 低(20)
    @Override  // androidx.recyclerview.widget.LinearLayoutManager
    public int computeHorizontalScrollRange(v1 v10) {
        return this.i ? this.t(v10) : super.computeHorizontalScrollRange(v10);
    }

    // 去混淆评级： 低(20)
    @Override  // androidx.recyclerview.widget.LinearLayoutManager
    public int computeVerticalScrollOffset(v1 v10) {
        return this.i ? this.s(v10) : super.computeVerticalScrollOffset(v10);
    }

    // 去混淆评级： 低(20)
    @Override  // androidx.recyclerview.widget.LinearLayoutManager
    public int computeVerticalScrollRange(v1 v10) {
        return this.i ? this.t(v10) : super.computeVerticalScrollRange(v10);
    }

    @Override  // androidx.recyclerview.widget.LinearLayoutManager
    public final View findReferenceChild(n1 n10, v1 v10, boolean z, boolean z1) {
        int v3;
        int v2;
        int v = this.getChildCount();
        int v1 = 1;
        if(z1) {
            v2 = this.getChildCount() - 1;
            v3 = -1;
            v1 = -1;
        }
        else {
            v3 = v;
            v2 = 0;
        }
        int v4 = v10.getItemCount();
        this.ensureLayoutState();
        int v5 = this.mOrientationHelper.getStartAfterPadding();
        int v6 = this.mOrientationHelper.getEndAfterPadding();
        View view0 = null;
        View view1 = null;
        while(v2 != v3) {
            View view2 = this.getChildAt(v2);
            int v7 = this.getPosition(view2);
            if(v7 >= 0 && v7 < v4 && this.x(v7, n10, v10) == 0) {
                if(!((g1)view2.getLayoutParams()).isItemRemoved()) {
                    if(this.mOrientationHelper.getDecoratedStart(view2) < v6 && this.mOrientationHelper.getDecoratedEnd(view2) >= v5) {
                        return view2;
                    }
                    if(view0 == null) {
                        view0 = view2;
                    }
                }
                else if(view1 == null) {
                    view1 = view2;
                }
            }
            v2 += v1;
        }
        return view0 == null ? view1 : view0;
    }

    @Override  // androidx.recyclerview.widget.LinearLayoutManager
    public g1 generateDefaultLayoutParams() {
        return this.mOrientation == 0 ? new b0(-2, -1) : new b0(-1, -2);
    }

    @Override  // androidx.recyclerview.widget.f1
    public g1 generateLayoutParams(Context context0, AttributeSet attributeSet0) {
        return new b0(context0, attributeSet0);
    }

    // 去混淆评级： 低(20)
    @Override  // androidx.recyclerview.widget.f1
    public g1 generateLayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        return viewGroup$LayoutParams0 instanceof ViewGroup.MarginLayoutParams ? new b0(((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0)) : new b0(viewGroup$LayoutParams0);
    }

    @Override  // androidx.recyclerview.widget.f1
    public int getColumnCountForAccessibility(n1 n10, v1 v10) {
        if(this.mOrientation == 1) {
            return this.b;
        }
        return v10.getItemCount() >= 1 ? this.w(v10.getItemCount() - 1, n10, v10) + 1 : 0;
    }

    @Override  // androidx.recyclerview.widget.f1
    public int getRowCountForAccessibility(n1 n10, v1 v10) {
        if(this.mOrientation == 0) {
            return this.b;
        }
        return v10.getItemCount() >= 1 ? this.w(v10.getItemCount() - 1, n10, v10) + 1 : 0;
    }

    public int getSpanCount() {
        return this.b;
    }

    public c0 getSpanSizeLookup() {
        return this.g;
    }

    public boolean isUsingSpansToEstimateScrollbarDimensions() {
        return this.i;
    }

    @Override  // androidx.recyclerview.widget.LinearLayoutManager
    public final void layoutChunk(n1 n10, v1 v10, u0 u00, t0 t00) {
        int v32;
        int v31;
        int v30;
        int v29;
        int v27;
        int v26;
        int v25;
        int v24;
        int v21;
        int v20;
        int v8;
        int v7;
        int v6;
        int v = this.mOrientationHelper.getModeInOther();
        int v1 = this.getChildCount() <= 0 ? 0 : this.c[this.b];
        if(v != 0x40000000) {
            this.A();
        }
        boolean z = u00.e == 1;
        int v2 = z ? this.b : this.x(u00.d, n10, v10) + this.y(u00.d, n10, v10);
        int v3 = 0;
        while(v3 < this.b && (u00.d >= 0 && u00.d < v10.getItemCount() && v2 > 0)) {
            int v4 = u00.d;
            int v5 = this.y(v4, n10, v10);
            if(v5 <= this.b) {
                v2 -= v5;
                if(v2 < 0) {
                    break;
                }
                View view0 = u00.a(n10);
                if(view0 == null) {
                    break;
                }
                this.d[v3] = view0;
                ++v3;
                continue;
            }
            StringBuilder stringBuilder0 = e.t(v4, v5, "Item at position ", " requires ", " spans but GridLayoutManager has only ");
            throw new IllegalArgumentException(e.l(this.b, " spans.", stringBuilder0));
        }
        if(v3 == 0) {
            t00.mFinished = true;
            return;
        }
        if(z) {
            v6 = 1;
            v7 = v3;
            v8 = 0;
        }
        else {
            v8 = v3 - 1;
            v7 = -1;
            v6 = -1;
        }
        int v9 = 0;
        while(v8 != v7) {
            View view1 = this.d[v8];
            ViewGroup.LayoutParams viewGroup$LayoutParams0 = view1.getLayoutParams();
            int v10_1 = this.y(this.getPosition(view1), n10, v10);
            ((b0)viewGroup$LayoutParams0).f = v10_1;
            ((b0)viewGroup$LayoutParams0).e = v9;
            v9 += v10_1;
            v8 += v6;
        }
        float f = 0.0f;
        int v12 = 0;
        for(int v11 = 0; v11 < v3; ++v11) {
            View view2 = this.d[v11];
            if(u00.k == null) {
                if(z) {
                    this.addView(view2);
                }
                else {
                    this.addView(view2, 0);
                }
            }
            else if(z) {
                this.addDisappearingView(view2);
            }
            else {
                this.addDisappearingView(view2, 0);
            }
            this.calculateItemDecorationsForChild(view2, this.h);
            this.z(view2, v, false);
            int v13 = this.mOrientationHelper.getDecoratedMeasurement(view2);
            if(v13 > v12) {
                v12 = v13;
            }
            b0 b00 = (b0)view2.getLayoutParams();
            float f1 = ((float)this.mOrientationHelper.getDecoratedMeasurementInOther(view2)) * 1.0f / ((float)b00.f);
            if(f1 > f) {
                f = f1;
            }
        }
        if(v != 0x40000000) {
            this.r(Math.max(Math.round(f * ((float)this.b)), v1));
            v12 = 0;
            for(int v14 = 0; v14 < v3; ++v14) {
                View view3 = this.d[v14];
                this.z(view3, 0x40000000, true);
                int v15 = this.mOrientationHelper.getDecoratedMeasurement(view3);
                if(v15 > v12) {
                    v12 = v15;
                }
            }
        }
        for(int v16 = 0; v16 < v3; ++v16) {
            View view4 = this.d[v16];
            if(this.mOrientationHelper.getDecoratedMeasurement(view4) != v12) {
                b0 b01 = (b0)view4.getLayoutParams();
                int v17 = b01.b.top + b01.b.bottom + b01.topMargin + b01.bottomMargin;
                int v18 = b01.b.left + b01.b.right + b01.leftMargin + b01.rightMargin;
                int v19 = this.v(b01.e, b01.f);
                if(this.mOrientation == 1) {
                    v20 = f1.getChildMeasureSpec(v19, 0x40000000, v18, b01.width, false);
                    v21 = View.MeasureSpec.makeMeasureSpec(v12 - v17, 0x40000000);
                }
                else {
                    int v22 = View.MeasureSpec.makeMeasureSpec(v12 - v18, 0x40000000);
                    v21 = f1.getChildMeasureSpec(v19, 0x40000000, v17, b01.height, false);
                    v20 = v22;
                }
                if(this.shouldReMeasureChild(view4, v20, v21, ((g1)view4.getLayoutParams()))) {
                    view4.measure(v20, v21);
                }
            }
        }
        int v23 = 0;
        t00.mConsumed = v12;
        if(this.mOrientation != 1) {
            if(u00.f == -1) {
                v26 = u00.b - v12;
                v27 = u00.b;
            }
            else {
                v27 = u00.b + v12;
                v26 = u00.b;
            }
            v25 = 0;
            v24 = 0;
        }
        else if(u00.f == -1) {
            v24 = u00.b;
            v25 = v24 - v12;
            v26 = 0;
            v27 = 0;
        }
        else {
            v25 = u00.b;
            v27 = 0;
            v24 = u00.b + v12;
            v26 = 0;
        }
        while(v23 < v3) {
            View view5 = this.d[v23];
            b0 b02 = (b0)view5.getLayoutParams();
            if(this.mOrientation != 1) {
                int v34 = this.getPaddingTop() + this.c[b02.e];
                v32 = v26;
                v29 = v27;
                v30 = v34;
                v31 = this.mOrientationHelper.getDecoratedMeasurementInOther(view5) + v34;
            }
            else if(this.isLayoutRTL()) {
                int v28 = this.getPaddingLeft() + this.c[this.b - b02.e];
                v29 = v28;
                v30 = v25;
                v31 = v24;
                v32 = v28 - this.mOrientationHelper.getDecoratedMeasurementInOther(view5);
            }
            else {
                int v33 = this.getPaddingLeft() + this.c[b02.e];
                v29 = this.mOrientationHelper.getDecoratedMeasurementInOther(view5) + v33;
                v30 = v25;
                v31 = v24;
                v32 = v33;
            }
            this.layoutDecoratedWithMargins(view5, v32, v30, v29, v31);
            if(b02.isItemRemoved() || b02.isItemChanged()) {
                t00.mIgnoreConsumed = true;
            }
            t00.mFocusable |= view5.hasFocusable();
            ++v23;
            v26 = v32;
            v27 = v29;
            v25 = v30;
            v24 = v31;
        }
        Arrays.fill(this.d, null);
    }

    @Override  // androidx.recyclerview.widget.LinearLayoutManager
    public final void onAnchorReady(n1 n10, v1 v10, s0 s00, int v) {
        super.onAnchorReady(n10, v10, s00, v);
        this.A();
        if(v10.getItemCount() > 0 && !v10.isPreLayout()) {
            int v1 = this.x(s00.b, n10, v10);
            if(v == 1) {
                while(v1 > 0) {
                    int v2 = s00.b;
                    if(v2 <= 0) {
                        break;
                    }
                    s00.b = v2 - 1;
                    v1 = this.x(v2 - 1, n10, v10);
                }
            }
            else {
                int v3 = v10.getItemCount();
                int v4 = s00.b;
                while(v4 < v3 - 1) {
                    int v5 = this.x(v4 + 1, n10, v10);
                    if(v5 <= v1) {
                        break;
                    }
                    ++v4;
                    v1 = v5;
                }
                s00.b = v4;
            }
        }
        this.u();
    }

    @Override  // androidx.recyclerview.widget.LinearLayoutManager
    public View onFocusSearchFailed(View view0, int v, n1 n10, v1 v10) {
        int v17;
        int v16;
        int v15;
        int v14;
        View view5;
        int v5;
        int v4;
        int v3;
        View view1 = this.findContainingItemView(view0);
        View view2 = null;
        if(view1 == null) {
            return null;
        }
        b0 b00 = (b0)view1.getLayoutParams();
        int v1 = b00.e;
        int v2 = b00.f + v1;
        if(super.onFocusSearchFailed(view0, v, n10, v10) == null) {
            return null;
        }
        if(this.convertFocusDirectionToLayoutDirection(v) == 1 == this.mShouldReverseLayout) {
            v4 = this.getChildCount();
            v5 = 1;
            v3 = 0;
        }
        else {
            v3 = this.getChildCount() - 1;
            v4 = -1;
            v5 = -1;
        }
        int v6 = this.mOrientation != 1 || !this.isLayoutRTL() ? 0 : 1;
        int v7 = this.w(v3, n10, v10);
        int v8 = -1;
        int v9 = -1;
        int v10_1 = 0;
        int v11 = 0;
        int v12 = v3;
        View view3 = null;
        while(v12 != v4) {
            int v13 = this.w(v12, n10, v10);
            View view4 = this.getChildAt(v12);
            if(view4 == view1) {
                break;
            }
            if(!view4.hasFocusable() || v13 == v7) {
                b0 b01 = (b0)view4.getLayoutParams();
                int v18 = b01.e;
                int v19 = b01.f + v18;
                if(view4.hasFocusable() && v18 == v1 && v19 == v2) {
                    return view4;
                }
                if((!view4.hasFocusable() || view2 != null) && (view4.hasFocusable() || view3 != null)) {
                    view5 = view3;
                    int v20 = Math.min(v19, v2) - Math.max(v18, v1);
                    if(view4.hasFocusable()) {
                        if(v20 <= v10_1 && (v20 != v10_1 || v6 != (v18 <= v8 ? 0 : 1))) {
                            v14 = v10_1;
                            v15 = v4;
                            v16 = v9;
                            v17 = v11;
                            goto label_95;
                        }
                        else {
                        label_49:
                            v14 = v10_1;
                            v15 = v4;
                            v16 = v9;
                            v17 = v11;
                            goto label_73;
                        }
                        goto label_59;
                    }
                    else {
                    label_59:
                        if(view2 == null) {
                            v14 = v10_1;
                            v15 = v4;
                            int v21 = 1;
                            if(this.isViewPartiallyVisible(view4, false, true)) {
                                v17 = v11;
                                if(v20 > v17) {
                                    v16 = v9;
                                    goto label_73;
                                }
                                else if(v20 == v17) {
                                    v16 = v9;
                                    if(v18 <= v16) {
                                        v21 = 0;
                                    }
                                    if(v6 == v21) {
                                    label_73:
                                        if(view4.hasFocusable()) {
                                            v8 = b01.e;
                                            v9 = v16;
                                            v11 = v17;
                                            view3 = view5;
                                            view2 = view4;
                                            v10_1 = Math.min(v19, v2) - Math.max(v18, v1);
                                        }
                                        else {
                                            v11 = Math.min(v19, v2) - Math.max(v18, v1);
                                            v9 = b01.e;
                                            v10_1 = v14;
                                            view3 = view4;
                                        }
                                        goto label_99;
                                    }
                                }
                                else {
                                    v16 = v9;
                                }
                            }
                            else {
                                v16 = v9;
                                v17 = v11;
                            }
                        }
                        else {
                            v14 = v10_1;
                            v15 = v4;
                            v16 = v9;
                            v17 = v11;
                        }
                    }
                }
                else {
                    view5 = view3;
                    goto label_49;
                }
            }
            else {
                if(view2 != null) {
                    break;
                }
                view5 = view3;
                v14 = v10_1;
                v15 = v4;
                v16 = v9;
                v17 = v11;
            }
        label_95:
            v9 = v16;
            v11 = v17;
            v10_1 = v14;
            view3 = view5;
        label_99:
            v12 += v5;
            v4 = v15;
        }
        return view2 == null ? view3 : view2;
    }

    @Override  // androidx.recyclerview.widget.f1
    public void onInitializeAccessibilityNodeInfo(n1 n10, v1 v10, u u0) {
        super.onInitializeAccessibilityNodeInfo(n10, v10, u0);
        u0.setClassName(GridView.class.getName());
    }

    @Override  // androidx.recyclerview.widget.f1
    public void onInitializeAccessibilityNodeInfoForItem(n1 n10, v1 v10, View view0, u u0) {
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = view0.getLayoutParams();
        if(!(viewGroup$LayoutParams0 instanceof b0)) {
            super.onInitializeAccessibilityNodeInfoForItem(view0, u0);
            return;
        }
        int v = this.w(((b0)viewGroup$LayoutParams0).getViewLayoutPosition(), n10, v10);
        if(this.mOrientation == 0) {
            u0.setCollectionItemInfo(r.obtain(((b0)viewGroup$LayoutParams0).getSpanIndex(), ((b0)viewGroup$LayoutParams0).getSpanSize(), v, 1, false, false));
            return;
        }
        u0.setCollectionItemInfo(r.obtain(v, 1, ((b0)viewGroup$LayoutParams0).getSpanIndex(), ((b0)viewGroup$LayoutParams0).getSpanSize(), false, false));
    }

    @Override  // androidx.recyclerview.widget.f1
    public void onItemsAdded(RecyclerView recyclerView0, int v, int v1) {
        this.g.invalidateSpanIndexCache();
        this.g.invalidateSpanGroupIndexCache();
    }

    @Override  // androidx.recyclerview.widget.f1
    public void onItemsChanged(RecyclerView recyclerView0) {
        this.g.invalidateSpanIndexCache();
        this.g.invalidateSpanGroupIndexCache();
    }

    @Override  // androidx.recyclerview.widget.f1
    public void onItemsMoved(RecyclerView recyclerView0, int v, int v1, int v2) {
        this.g.invalidateSpanIndexCache();
        this.g.invalidateSpanGroupIndexCache();
    }

    @Override  // androidx.recyclerview.widget.f1
    public void onItemsRemoved(RecyclerView recyclerView0, int v, int v1) {
        this.g.invalidateSpanIndexCache();
        this.g.invalidateSpanGroupIndexCache();
    }

    @Override  // androidx.recyclerview.widget.f1
    public void onItemsUpdated(RecyclerView recyclerView0, int v, int v1, Object object0) {
        this.g.invalidateSpanIndexCache();
        this.g.invalidateSpanGroupIndexCache();
    }

    @Override  // androidx.recyclerview.widget.LinearLayoutManager
    public void onLayoutChildren(n1 n10, v1 v10) {
        SparseIntArray sparseIntArray0 = this.f;
        SparseIntArray sparseIntArray1 = this.e;
        if(v10.isPreLayout()) {
            int v = this.getChildCount();
            for(int v1 = 0; v1 < v; ++v1) {
                b0 b00 = (b0)this.getChildAt(v1).getLayoutParams();
                int v2 = b00.getViewLayoutPosition();
                sparseIntArray1.put(v2, b00.getSpanSize());
                sparseIntArray0.put(v2, b00.getSpanIndex());
            }
        }
        super.onLayoutChildren(n10, v10);
        sparseIntArray1.clear();
        sparseIntArray0.clear();
    }

    @Override  // androidx.recyclerview.widget.LinearLayoutManager
    public void onLayoutCompleted(v1 v10) {
        super.onLayoutCompleted(v10);
        this.a = false;
    }

    public final void r(int v) {
        int v7;
        int[] arr_v = this.c;
        int v1 = this.b;
        if(arr_v == null || arr_v.length != v1 + 1 || arr_v[arr_v.length - 1] != v) {
            arr_v = new int[v1 + 1];
        }
        int v3 = 0;
        arr_v[0] = 0;
        int v4 = v / v1;
        int v5 = v % v1;
        int v6 = 0;
        for(int v2 = 1; v2 <= v1; ++v2) {
            v3 += v5;
            if(v3 <= 0 || v1 - v3 >= v5) {
                v7 = v4;
            }
            else {
                v7 = v4 + 1;
                v3 -= v1;
            }
            v6 += v7;
            arr_v[v2] = v6;
        }
        this.c = arr_v;
    }

    public final int s(v1 v10) {
        if(this.getChildCount() != 0 && v10.getItemCount() != 0) {
            this.ensureLayoutState();
            boolean z = this.isSmoothScrollbarEnabled();
            View view0 = this.findFirstVisibleChildClosestToStart(!z, true);
            View view1 = this.findFirstVisibleChildClosestToEnd(!z, true);
            if(view0 != null && view1 != null) {
                int v = this.g.getCachedSpanGroupIndex(this.getPosition(view0), this.b);
                int v1 = this.g.getCachedSpanGroupIndex(this.getPosition(view1), this.b);
                int v2 = this.g.getCachedSpanGroupIndex(v10.getItemCount() - 1, this.b);
                int v3 = this.mShouldReverseLayout ? Math.max(0, v2 + 1 - Math.max(v, v1) - 1) : Math.max(0, Math.min(v, v1));
                if(!z) {
                    return v3;
                }
                int v4 = this.mOrientationHelper.getDecoratedEnd(view1);
                int v5 = this.mOrientationHelper.getDecoratedStart(view0);
                int v6 = this.g.getCachedSpanGroupIndex(this.getPosition(view0), this.b);
                return Math.round(((float)v3) * (((float)Math.abs(v4 - v5)) / ((float)(this.g.getCachedSpanGroupIndex(this.getPosition(view1), this.b) - v6 + 1))) + ((float)(this.mOrientationHelper.getStartAfterPadding() - this.mOrientationHelper.getDecoratedStart(view0))));
            }
        }
        return 0;
    }

    @Override  // androidx.recyclerview.widget.LinearLayoutManager
    public int scrollHorizontallyBy(int v, n1 n10, v1 v10) {
        this.A();
        this.u();
        return super.scrollHorizontallyBy(v, n10, v10);
    }

    @Override  // androidx.recyclerview.widget.LinearLayoutManager
    public int scrollVerticallyBy(int v, n1 n10, v1 v10) {
        this.A();
        this.u();
        return super.scrollVerticallyBy(v, n10, v10);
    }

    @Override  // androidx.recyclerview.widget.f1
    public void setMeasuredDimension(Rect rect0, int v, int v1) {
        int v7;
        int v6;
        if(this.c == null) {
            super.setMeasuredDimension(rect0, v, v1);
        }
        int v2 = this.getPaddingLeft();
        int v3 = this.getPaddingRight() + v2;
        int v4 = this.getPaddingTop();
        int v5 = this.getPaddingBottom() + v4;
        if(this.mOrientation == 1) {
            v6 = f1.chooseSize(v1, rect0.height() + v5, this.getMinimumHeight());
            v7 = f1.chooseSize(v, this.c[this.c.length - 1] + v3, this.getMinimumWidth());
        }
        else {
            v7 = f1.chooseSize(v, rect0.width() + v3, this.getMinimumWidth());
            v6 = f1.chooseSize(v1, this.c[this.c.length - 1] + v5, this.getMinimumHeight());
        }
        this.setMeasuredDimension(v7, v6);
    }

    public void setSpanCount(int v) {
        if(v == this.b) {
            return;
        }
        this.a = true;
        if(v < 1) {
            throw new IllegalArgumentException("Span count should be at least 1. Provided " + v);
        }
        this.b = v;
        this.g.invalidateSpanIndexCache();
        this.requestLayout();
    }

    public void setSpanSizeLookup(c0 c00) {
        this.g = c00;
    }

    @Override  // androidx.recyclerview.widget.LinearLayoutManager
    public void setStackFromEnd(boolean z) {
        if(z) {
            throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
        }
        super.setStackFromEnd(false);
    }

    public void setUsingSpansToEstimateScrollbarDimensions(boolean z) {
        this.i = z;
    }

    @Override  // androidx.recyclerview.widget.LinearLayoutManager
    public boolean supportsPredictiveItemAnimations() {
        return this.mPendingSavedState == null && !this.a;
    }

    public final int t(v1 v10) {
        if(this.getChildCount() != 0 && v10.getItemCount() != 0) {
            this.ensureLayoutState();
            View view0 = this.findFirstVisibleChildClosestToStart(!this.isSmoothScrollbarEnabled(), true);
            View view1 = this.findFirstVisibleChildClosestToEnd(!this.isSmoothScrollbarEnabled(), true);
            if(view0 != null && view1 != null) {
                if(!this.isSmoothScrollbarEnabled()) {
                    return this.g.getCachedSpanGroupIndex(v10.getItemCount() - 1, this.b) + 1;
                }
                int v = this.mOrientationHelper.getDecoratedEnd(view1);
                int v1 = this.mOrientationHelper.getDecoratedStart(view0);
                int v2 = this.g.getCachedSpanGroupIndex(this.getPosition(view0), this.b);
                return (int)(((float)(v - v1)) / ((float)(this.g.getCachedSpanGroupIndex(this.getPosition(view1), this.b) - v2 + 1)) * ((float)(this.g.getCachedSpanGroupIndex(v10.getItemCount() - 1, this.b) + 1)));
            }
        }
        return 0;
    }

    public final void u() {
        if(this.d == null || this.d.length != this.b) {
            this.d = new View[this.b];
        }
    }

    public final int v(int v, int v1) {
        return this.mOrientation != 1 || !this.isLayoutRTL() ? this.c[v1 + v] - this.c[v] : this.c[this.b - v] - this.c[this.b - v - v1];
    }

    public final int w(int v, n1 n10, v1 v10) {
        if(!v10.isPreLayout()) {
            return this.g.getCachedSpanGroupIndex(v, this.b);
        }
        int v1 = n10.convertPreLayoutPositionToPostLayout(v);
        if(v1 == -1) {
            Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + v);
            return 0;
        }
        return this.g.getCachedSpanGroupIndex(v1, this.b);
    }

    public final int x(int v, n1 n10, v1 v10) {
        if(!v10.isPreLayout()) {
            return this.g.getCachedSpanIndex(v, this.b);
        }
        int v1 = this.f.get(v, -1);
        if(v1 != -1) {
            return v1;
        }
        int v2 = n10.convertPreLayoutPositionToPostLayout(v);
        if(v2 == -1) {
            Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + v);
            return 0;
        }
        return this.g.getCachedSpanIndex(v2, this.b);
    }

    public final int y(int v, n1 n10, v1 v10) {
        if(!v10.isPreLayout()) {
            return this.g.getSpanSize(v);
        }
        int v1 = this.e.get(v, -1);
        if(v1 != -1) {
            return v1;
        }
        int v2 = n10.convertPreLayoutPositionToPostLayout(v);
        if(v2 == -1) {
            Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + v);
            return 1;
        }
        return this.g.getSpanSize(v2);
    }

    public final void z(View view0, int v, boolean z) {
        int v5;
        int v4;
        b0 b00 = (b0)view0.getLayoutParams();
        int v1 = b00.b.top + b00.b.bottom + b00.topMargin + b00.bottomMargin;
        int v2 = b00.b.left + b00.b.right + b00.leftMargin + b00.rightMargin;
        int v3 = this.v(b00.e, b00.f);
        if(this.mOrientation == 1) {
            v4 = f1.getChildMeasureSpec(v3, v, v2, b00.width, false);
            v5 = f1.getChildMeasureSpec(this.mOrientationHelper.getTotalSpace(), this.getHeightMode(), v1, b00.height, true);
        }
        else {
            v5 = f1.getChildMeasureSpec(v3, v, v1, b00.height, false);
            v4 = f1.getChildMeasureSpec(this.mOrientationHelper.getTotalSpace(), this.getWidthMode(), v2, b00.width, true);
        }
        g1 g10 = (g1)view0.getLayoutParams();
        if((z ? this.shouldReMeasureChild(view0, v4, v5, g10) : this.shouldMeasureChild(view0, v4, v5, g10))) {
            view0.measure(v4, v5);
        }
    }
}

