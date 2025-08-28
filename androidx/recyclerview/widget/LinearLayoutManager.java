package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.accessibility.AccessibilityEvent;
import java.util.List;
import kotlin.jvm.internal.z;

public class LinearLayoutManager extends f1 implements n0, t1 {
    @SuppressLint({"BanParcelableUsage"})
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator CREATOR;
        public int b;
        public int c;
        public boolean d;

        static {
            SavedState.CREATOR = new v0();  // 初始化器: Ljava/lang/Object;-><init>()V
        }

        public SavedState() {
            super();
        }

        @SuppressLint({"UnknownNullness"})
        public SavedState(SavedState linearLayoutManager$SavedState0) {
            super();
            this.b = linearLayoutManager$SavedState0.b;
            this.c = linearLayoutManager$SavedState0.c;
            this.d = linearLayoutManager$SavedState0.d;
        }

        @Override  // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override  // android.os.Parcelable
        public void writeToParcel(Parcel parcel0, int v) {
            parcel0.writeInt(this.b);
            parcel0.writeInt(this.c);
            parcel0.writeInt(((int)this.d));
        }
    }

    static final boolean DEBUG = false;
    public static final int HORIZONTAL = 0;
    public static final int INVALID_OFFSET = 0x80000000;
    private static final float MAX_SCROLL_FACTOR = 0.333333f;
    private static final String TAG = "LinearLayoutManager";
    public static final int VERTICAL = 1;
    final s0 mAnchorInfo;
    private int mInitialPrefetchItemCount;
    private boolean mLastStackFromEnd;
    private final t0 mLayoutChunkResult;
    private u0 mLayoutState;
    int mOrientation;
    G0 mOrientationHelper;
    SavedState mPendingSavedState;
    int mPendingScrollPosition;
    int mPendingScrollPositionOffset;
    private boolean mRecycleChildrenOnDetach;
    private int[] mReusableIntPair;
    private boolean mReverseLayout;
    boolean mShouldReverseLayout;
    private boolean mSmoothScrollbarEnabled;
    private boolean mStackFromEnd;

    public LinearLayoutManager(@SuppressLint({"UnknownNullness"}) Context context0) {
        this(context0, 1, false);
    }

    public LinearLayoutManager(@SuppressLint({"UnknownNullness"}) Context context0, int v, boolean z) {
        super();
        this.mOrientation = 1;
        this.mReverseLayout = false;
        this.mShouldReverseLayout = false;
        this.mStackFromEnd = false;
        this.mSmoothScrollbarEnabled = true;
        this.mPendingScrollPosition = -1;
        this.mPendingScrollPositionOffset = 0x80000000;
        this.mPendingSavedState = null;
        this.mAnchorInfo = new s0();
        this.mLayoutChunkResult = new t0();  // 初始化器: Ljava/lang/Object;-><init>()V
        this.mInitialPrefetchItemCount = 2;
        this.mReusableIntPair = new int[2];
        this.setOrientation(v);
        this.setReverseLayout(z);
    }

    @SuppressLint({"UnknownNullness"})
    public LinearLayoutManager(Context context0, AttributeSet attributeSet0, int v, int v1) {
        super();
        this.mOrientation = 1;
        this.mReverseLayout = false;
        this.mShouldReverseLayout = false;
        this.mStackFromEnd = false;
        this.mSmoothScrollbarEnabled = true;
        this.mPendingScrollPosition = -1;
        this.mPendingScrollPositionOffset = 0x80000000;
        this.mPendingSavedState = null;
        this.mAnchorInfo = new s0();
        this.mLayoutChunkResult = new t0();  // 初始化器: Ljava/lang/Object;-><init>()V
        this.mInitialPrefetchItemCount = 2;
        this.mReusableIntPair = new int[2];
        e1 e10 = f1.getProperties(context0, attributeSet0, v, v1);
        this.setOrientation(e10.orientation);
        this.setReverseLayout(e10.reverseLayout);
        this.setStackFromEnd(e10.stackFromEnd);
    }

    @Override  // androidx.recyclerview.widget.f1
    @SuppressLint({"UnknownNullness"})
    public void assertNotInLayoutOrScroll(String s) {
        if(this.mPendingSavedState == null) {
            super.assertNotInLayoutOrScroll(s);
        }
    }

    public void calculateExtraLayoutSpace(v1 v10, int[] arr_v) {
        int v1;
        int v = this.getExtraLayoutSpace(v10);
        if(this.mLayoutState.f == -1) {
            v1 = 0;
        }
        else {
            v1 = v;
            v = 0;
        }
        arr_v[0] = v;
        arr_v[1] = v1;
    }

    @Override  // androidx.recyclerview.widget.f1
    public boolean canScrollHorizontally() {
        return this.mOrientation == 0;
    }

    @Override  // androidx.recyclerview.widget.f1
    public boolean canScrollVertically() {
        return this.mOrientation == 1;
    }

    @Override  // androidx.recyclerview.widget.f1
    @SuppressLint({"UnknownNullness"})
    public void collectAdjacentPrefetchPositions(int v, int v1, v1 v10, d1 d10) {
        if(this.mOrientation != 0) {
            v = v1;
        }
        if(this.getChildCount() != 0 && v != 0) {
            this.ensureLayoutState();
            this.o((v <= 0 ? -1 : 1), Math.abs(v), true, v10);
            this.collectPrefetchPositionsForLayoutState(v10, this.mLayoutState, d10);
        }
    }

    @Override  // androidx.recyclerview.widget.f1
    @SuppressLint({"UnknownNullness"})
    public void collectInitialPrefetchPositions(int v, d1 d10) {
        boolean z;
        int v2;
        SavedState linearLayoutManager$SavedState0 = this.mPendingSavedState;
        int v1 = -1;
        if(linearLayoutManager$SavedState0 == null) {
        label_7:
            this.n();
            z = this.mShouldReverseLayout;
            v2 = this.mPendingScrollPosition;
            if(v2 == -1) {
                v2 = z ? v - 1 : 0;
            }
        }
        else {
            v2 = linearLayoutManager$SavedState0.b;
            if(v2 >= 0) {
                z = linearLayoutManager$SavedState0.d;
                goto label_12;
            }
            goto label_7;
        }
    label_12:
        if(!z) {
            v1 = 1;
        }
        for(int v3 = 0; v3 < this.mInitialPrefetchItemCount && v2 >= 0 && v2 < v; ++v3) {
            ((X)d10).addPosition(v2, 0);
            v2 += v1;
        }
    }

    public void collectPrefetchPositionsForLayoutState(v1 v10, u0 u00, d1 d10) {
        int v = u00.d;
        if(v >= 0 && v < v10.getItemCount()) {
            ((X)d10).addPosition(v, Math.max(0, u00.g));
        }
    }

    @Override  // androidx.recyclerview.widget.f1
    @SuppressLint({"UnknownNullness"})
    public int computeHorizontalScrollExtent(v1 v10) {
        return this.d(v10);
    }

    @Override  // androidx.recyclerview.widget.f1
    @SuppressLint({"UnknownNullness"})
    public int computeHorizontalScrollOffset(v1 v10) {
        return this.e(v10);
    }

    @Override  // androidx.recyclerview.widget.f1
    @SuppressLint({"UnknownNullness"})
    public int computeHorizontalScrollRange(v1 v10) {
        return this.f(v10);
    }

    @Override  // androidx.recyclerview.widget.t1
    @SuppressLint({"UnknownNullness"})
    public PointF computeScrollVectorForPosition(int v) {
        if(this.getChildCount() == 0) {
            return null;
        }
        boolean z = false;
        int v1 = 1;
        if(v < this.getPosition(this.getChildAt(0))) {
            z = true;
        }
        if(z != this.mShouldReverseLayout) {
            v1 = -1;
        }
        return this.mOrientation == 0 ? new PointF(((float)v1), 0.0f) : new PointF(0.0f, ((float)v1));
    }

    @Override  // androidx.recyclerview.widget.f1
    @SuppressLint({"UnknownNullness"})
    public int computeVerticalScrollExtent(v1 v10) {
        return this.d(v10);
    }

    @Override  // androidx.recyclerview.widget.f1
    @SuppressLint({"UnknownNullness"})
    public int computeVerticalScrollOffset(v1 v10) {
        return this.e(v10);
    }

    @Override  // androidx.recyclerview.widget.f1
    @SuppressLint({"UnknownNullness"})
    public int computeVerticalScrollRange(v1 v10) {
        return this.f(v10);
    }

    public int convertFocusDirectionToLayoutDirection(int v) {
        switch(v) {
            case 1: {
                if(this.mOrientation == 1) {
                    return -1;
                }
                return this.isLayoutRTL() ? 1 : -1;
            }
            case 2: {
                if(this.mOrientation == 1) {
                    return 1;
                }
                return this.isLayoutRTL() ? -1 : 1;
            }
            case 17: {
                return this.mOrientation == 0 ? -1 : 0x80000000;
            }
            case 33: {
                return this.mOrientation == 1 ? -1 : 0x80000000;
            }
            case 66: {
                return this.mOrientation == 0 ? 1 : 0x80000000;
            }
            case 130: {
                return this.mOrientation == 1 ? 1 : 0x80000000;
            }
            default: {
                return 0x80000000;
            }
        }
    }

    public u0 createLayoutState() {
        u0 u00 = new u0();  // 初始化器: Ljava/lang/Object;-><init>()V
        u00.a = true;
        u00.h = 0;
        u00.i = 0;
        u00.k = null;
        return u00;
    }

    public final int d(v1 v10) {
        if(this.getChildCount() == 0) {
            return 0;
        }
        this.ensureLayoutState();
        return z.h(v10, this.mOrientationHelper, this.findFirstVisibleChildClosestToStart(!this.mSmoothScrollbarEnabled, true), this.findFirstVisibleChildClosestToEnd(!this.mSmoothScrollbarEnabled, true), this, this.mSmoothScrollbarEnabled);
    }

    public final int e(v1 v10) {
        if(this.getChildCount() == 0) {
            return 0;
        }
        this.ensureLayoutState();
        return z.i(v10, this.mOrientationHelper, this.findFirstVisibleChildClosestToStart(!this.mSmoothScrollbarEnabled, true), this.findFirstVisibleChildClosestToEnd(!this.mSmoothScrollbarEnabled, true), this, this.mSmoothScrollbarEnabled, this.mShouldReverseLayout);
    }

    public void ensureLayoutState() {
        if(this.mLayoutState == null) {
            this.mLayoutState = this.createLayoutState();
        }
    }

    public final int f(v1 v10) {
        if(this.getChildCount() == 0) {
            return 0;
        }
        this.ensureLayoutState();
        return z.j(v10, this.mOrientationHelper, this.findFirstVisibleChildClosestToStart(!this.mSmoothScrollbarEnabled, true), this.findFirstVisibleChildClosestToEnd(!this.mSmoothScrollbarEnabled, true), this, this.mSmoothScrollbarEnabled);
    }

    public int fill(n1 n10, u0 u00, v1 v10, boolean z) {
        int v = u00.c;
        int v1 = u00.g;
        if(v1 != 0x80000000) {
            if(v < 0) {
                u00.g = v1 + v;
            }
            this.l(n10, u00);
        }
        int v2 = u00.c + u00.h;
        t0 t00 = this.mLayoutChunkResult;
        while((u00.l || v2 > 0) && (u00.d >= 0 && u00.d < v10.getItemCount())) {
            t00.mConsumed = 0;
            t00.mFinished = false;
            t00.mIgnoreConsumed = false;
            t00.mFocusable = false;
            this.layoutChunk(n10, v10, u00, t00);
            if(t00.mFinished) {
                break;
            }
            u00.b = t00.mConsumed * u00.f + u00.b;
            if(!t00.mIgnoreConsumed || u00.k != null || !v10.isPreLayout()) {
                u00.c -= t00.mConsumed;
                v2 -= t00.mConsumed;
            }
            int v3 = u00.g;
            if(v3 != 0x80000000) {
                int v4 = v3 + t00.mConsumed;
                u00.g = v4;
                int v5 = u00.c;
                if(v5 < 0) {
                    u00.g = v4 + v5;
                }
                this.l(n10, u00);
            }
            if(z && t00.mFocusable) {
                break;
            }
        }
        return v - u00.c;
    }

    public int findFirstCompletelyVisibleItemPosition() {
        View view0 = this.findOneVisibleChild(0, this.getChildCount(), true, false);
        return view0 == null ? -1 : this.getPosition(view0);
    }

    // 去混淆评级： 低(20)
    public View findFirstVisibleChildClosestToEnd(boolean z, boolean z1) {
        return this.mShouldReverseLayout ? this.findOneVisibleChild(0, this.getChildCount(), z, z1) : this.findOneVisibleChild(this.getChildCount() - 1, -1, z, z1);
    }

    // 去混淆评级： 低(20)
    public View findFirstVisibleChildClosestToStart(boolean z, boolean z1) {
        return this.mShouldReverseLayout ? this.findOneVisibleChild(this.getChildCount() - 1, -1, z, z1) : this.findOneVisibleChild(0, this.getChildCount(), z, z1);
    }

    public int findFirstVisibleItemPosition() {
        View view0 = this.findOneVisibleChild(0, this.getChildCount(), false, true);
        return view0 == null ? -1 : this.getPosition(view0);
    }

    public int findLastCompletelyVisibleItemPosition() {
        View view0 = this.findOneVisibleChild(this.getChildCount() - 1, -1, true, false);
        return view0 == null ? -1 : this.getPosition(view0);
    }

    public int findLastVisibleItemPosition() {
        View view0 = this.findOneVisibleChild(this.getChildCount() - 1, -1, false, true);
        return view0 == null ? -1 : this.getPosition(view0);
    }

    public View findOnePartiallyOrCompletelyInvisibleChild(int v, int v1) {
        this.ensureLayoutState();
        if(v1 > v || v1 < v) {
            if(this.mOrientationHelper.getDecoratedStart(this.getChildAt(v)) < this.mOrientationHelper.getStartAfterPadding()) {
                return this.mOrientation == 0 ? this.mHorizontalBoundCheck.a(v, v1, 0x4104, 0x4004) : this.mVerticalBoundCheck.a(v, v1, 0x4104, 0x4004);
            }
            return this.mOrientation == 0 ? this.mHorizontalBoundCheck.a(v, v1, 0x1041, 0x1001) : this.mVerticalBoundCheck.a(v, v1, 0x1041, 0x1001);
        }
        return this.getChildAt(v);
    }

    public View findOneVisibleChild(int v, int v1, boolean z, boolean z1) {
        this.ensureLayoutState();
        int v2 = 320;
        int v3 = z ? 0x6003 : 320;
        if(!z1) {
            v2 = 0;
        }
        return this.mOrientation == 0 ? this.mHorizontalBoundCheck.a(v, v1, v3, v2) : this.mVerticalBoundCheck.a(v, v1, v3, v2);
    }

    public View findReferenceChild(n1 n10, v1 v10, boolean z, boolean z1) {
        int v3;
        int v2;
        int v1;
        this.ensureLayoutState();
        int v = this.getChildCount();
        if(z1) {
            v1 = this.getChildCount() - 1;
            v2 = -1;
            v3 = -1;
        }
        else {
            v2 = v;
            v1 = 0;
            v3 = 1;
        }
        int v4 = v10.getItemCount();
        int v5 = this.mOrientationHelper.getStartAfterPadding();
        int v6 = this.mOrientationHelper.getEndAfterPadding();
        View view0 = null;
        View view1 = null;
        View view2 = null;
        while(v1 != v2) {
            View view3 = this.getChildAt(v1);
            int v7 = this.getPosition(view3);
            int v8 = this.mOrientationHelper.getDecoratedStart(view3);
            int v9 = this.mOrientationHelper.getDecoratedEnd(view3);
            if(v7 >= 0 && v7 < v4) {
                if(!((g1)view3.getLayoutParams()).isItemRemoved()) {
                    boolean z2 = v9 <= v5 && v8 < v5;
                    boolean z3 = v8 >= v6 && v9 > v6;
                    if(!z2 && !z3) {
                        return view3;
                    }
                    if(!z) {
                        if(z2) {
                            view1 = view3;
                        }
                        else if(view0 == null) {
                            view0 = view3;
                        }
                    }
                    else if(z3) {
                        view1 = view3;
                    }
                    else if(view0 == null) {
                        view0 = view3;
                    }
                }
                else if(view2 == null) {
                    view2 = view3;
                }
            }
            v1 += v3;
        }
        if(view0 == null) {
            return view1 == null ? view2 : view1;
        }
        return view0;
    }

    @Override  // androidx.recyclerview.widget.f1
    @SuppressLint({"UnknownNullness"})
    public View findViewByPosition(int v) {
        int v1 = this.getChildCount();
        if(v1 == 0) {
            return null;
        }
        int v2 = v - this.getPosition(this.getChildAt(0));
        if(v2 >= 0 && v2 < v1) {
            View view0 = this.getChildAt(v2);
            return this.getPosition(view0) == v ? view0 : super.findViewByPosition(v);
        }
        return super.findViewByPosition(v);
    }

    public final int g(int v, n1 n10, v1 v10, boolean z) {
        int v1 = this.mOrientationHelper.getEndAfterPadding() - v;
        if(v1 > 0) {
            int v2 = this.scrollBy(-v1, n10, v10);
            if(z) {
                int v3 = this.mOrientationHelper.getEndAfterPadding() - (v - v2);
                if(v3 > 0) {
                    this.mOrientationHelper.offsetChildren(v3);
                    return v3 - v2;
                }
            }
            return -v2;
        }
        return 0;
    }

    @Override  // androidx.recyclerview.widget.f1
    @SuppressLint({"UnknownNullness"})
    public g1 generateDefaultLayoutParams() {
        return new g1(-2, -2);
    }

    // 去混淆评级： 低(20)
    @Deprecated
    public int getExtraLayoutSpace(v1 v10) {
        return v10.hasTargetScrollPosition() ? this.mOrientationHelper.getTotalSpace() : 0;
    }

    public int getInitialPrefetchItemCount() {
        return this.mInitialPrefetchItemCount;
    }

    public int getOrientation() {
        return this.mOrientation;
    }

    public boolean getRecycleChildrenOnDetach() {
        return this.mRecycleChildrenOnDetach;
    }

    public boolean getReverseLayout() {
        return this.mReverseLayout;
    }

    public boolean getStackFromEnd() {
        return this.mStackFromEnd;
    }

    public final int h(int v, n1 n10, v1 v10, boolean z) {
        int v1 = v - this.mOrientationHelper.getStartAfterPadding();
        if(v1 > 0) {
            int v2 = -this.scrollBy(v1, n10, v10);
            if(z) {
                int v3 = v + v2 - this.mOrientationHelper.getStartAfterPadding();
                if(v3 > 0) {
                    this.mOrientationHelper.offsetChildren(-v3);
                    return v2 - v3;
                }
            }
            return v2;
        }
        return 0;
    }

    // 去混淆评级： 低(20)
    public final View i() {
        return this.mShouldReverseLayout ? this.getChildAt(0) : this.getChildAt(this.getChildCount() - 1);
    }

    @Override  // androidx.recyclerview.widget.f1
    public boolean isAutoMeasureEnabled() {
        return true;
    }

    public boolean isLayoutRTL() {
        return this.getLayoutDirection() == 1;
    }

    public boolean isSmoothScrollbarEnabled() {
        return this.mSmoothScrollbarEnabled;
    }

    // 去混淆评级： 低(20)
    public final View j() {
        return this.mShouldReverseLayout ? this.getChildAt(this.getChildCount() - 1) : this.getChildAt(0);
    }

    public final void k() {
        Log.d("LinearLayoutManager", "internal representation of views on the screen");
        for(int v = 0; v < this.getChildCount(); ++v) {
            View view0 = this.getChildAt(v);
            Log.d("LinearLayoutManager", "item " + this.getPosition(view0) + ", coord:" + this.mOrientationHelper.getDecoratedStart(view0));
        }
        Log.d("LinearLayoutManager", "==============");
    }

    public final void l(n1 n10, u0 u00) {
        if(u00.a && !u00.l) {
            int v = u00.g;
            int v1 = u00.i;
            if(u00.f == -1) {
                int v2 = this.getChildCount();
                if(v >= 0) {
                    int v3 = this.mOrientationHelper.getEnd() - v + v1;
                    if(this.mShouldReverseLayout) {
                        int v4 = 0;
                        while(v4 < v2) {
                            View view0 = this.getChildAt(v4);
                            if(this.mOrientationHelper.getDecoratedStart(view0) >= v3 && this.mOrientationHelper.getTransformedStartWithDecoration(view0) >= v3) {
                                ++v4;
                                continue;
                            }
                            this.m(n10, 0, v4);
                            return;
                        }
                    }
                    else {
                        int v5 = v2 - 1;
                        while(v5 >= 0) {
                            View view1 = this.getChildAt(v5);
                            if(this.mOrientationHelper.getDecoratedStart(view1) >= v3 && this.mOrientationHelper.getTransformedStartWithDecoration(view1) >= v3) {
                                --v5;
                                continue;
                            }
                            this.m(n10, v2 - 1, v5);
                            return;
                        }
                    }
                }
            }
            else if(v >= 0) {
                int v6 = v - v1;
                int v7 = this.getChildCount();
                if(this.mShouldReverseLayout) {
                    int v8 = v7 - 1;
                    while(v8 >= 0) {
                        View view2 = this.getChildAt(v8);
                        if(this.mOrientationHelper.getDecoratedEnd(view2) <= v6 && this.mOrientationHelper.getTransformedEndWithDecoration(view2) <= v6) {
                            --v8;
                            continue;
                        }
                        this.m(n10, v7 - 1, v8);
                        return;
                    }
                }
                else {
                    int v9 = 0;
                    while(v9 < v7) {
                        View view3 = this.getChildAt(v9);
                        if(this.mOrientationHelper.getDecoratedEnd(view3) <= v6 && this.mOrientationHelper.getTransformedEndWithDecoration(view3) <= v6) {
                            ++v9;
                        }
                        else {
                            this.m(n10, 0, v9);
                            if(true) {
                                break;
                            }
                        }
                    }
                }
            }
        }
    }

    public void layoutChunk(n1 n10, v1 v10, u0 u00, t0 t00) {
        int v4;
        int v3;
        int v2;
        int v1;
        int v;
        View view0 = u00.a(n10);
        if(view0 == null) {
            t00.mFinished = true;
            return;
        }
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = view0.getLayoutParams();
        if(u00.k != null) {
            if(this.mShouldReverseLayout == (u00.f == -1)) {
                this.addDisappearingView(view0);
            }
            else {
                this.addDisappearingView(view0, 0);
            }
        }
        else if(this.mShouldReverseLayout == (u00.f == -1)) {
            this.addView(view0);
        }
        else {
            this.addView(view0, 0);
        }
        this.measureChildWithMargins(view0, 0, 0);
        t00.mConsumed = this.mOrientationHelper.getDecoratedMeasurement(view0);
        if(this.mOrientation == 1) {
            if(this.isLayoutRTL()) {
                v = this.getWidth() - this.getPaddingRight();
                v1 = v - this.mOrientationHelper.getDecoratedMeasurementInOther(view0);
            }
            else {
                v1 = this.getPaddingLeft();
                v = this.mOrientationHelper.getDecoratedMeasurementInOther(view0) + v1;
            }
            if(u00.f == -1) {
                v2 = u00.b;
                v3 = v;
                v4 = u00.b - t00.mConsumed;
            }
            else {
                v4 = u00.b;
                v3 = v;
                v2 = t00.mConsumed + u00.b;
            }
        }
        else {
            int v5 = this.getPaddingTop();
            int v6 = this.mOrientationHelper.getDecoratedMeasurementInOther(view0) + v5;
            if(u00.f == -1) {
                v3 = u00.b;
                v4 = v5;
                v2 = v6;
                v1 = u00.b - t00.mConsumed;
            }
            else {
                v4 = v5;
                v3 = t00.mConsumed + u00.b;
                v2 = v6;
                v1 = u00.b;
            }
        }
        this.layoutDecoratedWithMargins(view0, v1, v4, v3, v2);
        if(((g1)viewGroup$LayoutParams0).isItemRemoved() || ((g1)viewGroup$LayoutParams0).isItemChanged()) {
            t00.mIgnoreConsumed = true;
        }
        t00.mFocusable = view0.hasFocusable();
    }

    public final void m(n1 n10, int v, int v1) {
        if(v == v1) {
            return;
        }
        if(v1 > v) {
            for(int v2 = v1 - 1; v2 >= v; --v2) {
                this.removeAndRecycleViewAt(v2, n10);
            }
            return;
        }
        while(v > v1) {
            this.removeAndRecycleViewAt(v, n10);
            --v;
        }
    }

    public final void n() {
        if(this.mOrientation != 1 && this.isLayoutRTL()) {
            this.mShouldReverseLayout = !this.mReverseLayout;
            return;
        }
        this.mShouldReverseLayout = this.mReverseLayout;
    }

    public final void o(int v, int v1, boolean z, v1 v10) {
        int v7;
        u0 u00 = this.mLayoutState;
        u00.l = this.resolveIsInfinite();
        this.mLayoutState.f = v;
        int[] arr_v = this.mReusableIntPair;
        boolean z1 = false;
        arr_v[0] = 0;
        int v2 = 1;
        arr_v[1] = 0;
        this.calculateExtraLayoutSpace(v10, arr_v);
        int v3 = Math.max(0, this.mReusableIntPair[0]);
        int v4 = Math.max(0, this.mReusableIntPair[1]);
        if(v == 1) {
            z1 = true;
        }
        u0 u01 = this.mLayoutState;
        int v5 = z1 ? v4 : v3;
        u01.h = v5;
        if(!z1) {
            v3 = v4;
        }
        u01.i = v3;
        if(z1) {
            u01.h = this.mOrientationHelper.getEndPadding() + v5;
            View view0 = this.i();
            u0 u02 = this.mLayoutState;
            if(this.mShouldReverseLayout) {
                v2 = -1;
            }
            u02.e = v2;
            int v6 = this.getPosition(view0);
            u0 u03 = this.mLayoutState;
            u02.d = v6 + u03.e;
            u03.b = this.mOrientationHelper.getDecoratedEnd(view0);
            v7 = this.mOrientationHelper.getDecoratedEnd(view0) - this.mOrientationHelper.getEndAfterPadding();
        }
        else {
            View view1 = this.j();
            u0 u04 = this.mLayoutState;
            int v8 = u04.h;
            u04.h = this.mOrientationHelper.getStartAfterPadding() + v8;
            u0 u05 = this.mLayoutState;
            if(!this.mShouldReverseLayout) {
                v2 = -1;
            }
            u05.e = v2;
            int v9 = this.getPosition(view1);
            u0 u06 = this.mLayoutState;
            u05.d = v9 + u06.e;
            u06.b = this.mOrientationHelper.getDecoratedStart(view1);
            v7 = -this.mOrientationHelper.getDecoratedStart(view1) + this.mOrientationHelper.getStartAfterPadding();
        }
        u0 u07 = this.mLayoutState;
        u07.c = v1;
        if(z) {
            u07.c = v1 - v7;
        }
        u07.g = v7;
    }

    public void onAnchorReady(n1 n10, v1 v10, s0 s00, int v) {
    }

    @Override  // androidx.recyclerview.widget.f1
    @SuppressLint({"UnknownNullness"})
    public void onDetachedFromWindow(RecyclerView recyclerView0, n1 n10) {
        super.onDetachedFromWindow(recyclerView0, n10);
        if(this.mRecycleChildrenOnDetach) {
            this.removeAndRecycleAllViews(n10);
            n10.clear();
        }
    }

    @Override  // androidx.recyclerview.widget.f1
    @SuppressLint({"UnknownNullness"})
    public View onFocusSearchFailed(View view0, int v, n1 n10, v1 v10) {
        View view1;
        this.n();
        if(this.getChildCount() == 0) {
            return null;
        }
        int v1 = this.convertFocusDirectionToLayoutDirection(v);
        if(v1 == 0x80000000) {
            return null;
        }
        this.ensureLayoutState();
        this.o(v1, ((int)(((float)this.mOrientationHelper.getTotalSpace()) * 0.333333f)), false, v10);
        this.mLayoutState.g = 0x80000000;
        this.mLayoutState.a = false;
        this.fill(n10, this.mLayoutState, v10, true);
        if(v1 != -1) {
            view1 = this.mShouldReverseLayout ? this.findOnePartiallyOrCompletelyInvisibleChild(0, this.getChildCount()) : this.findOnePartiallyOrCompletelyInvisibleChild(this.getChildCount() - 1, -1);
        }
        else if(this.mShouldReverseLayout) {
            view1 = this.findOnePartiallyOrCompletelyInvisibleChild(this.getChildCount() - 1, -1);
        }
        else {
            view1 = this.findOnePartiallyOrCompletelyInvisibleChild(0, this.getChildCount());
        }
        View view2 = v1 == -1 ? this.j() : this.i();
        if(view2.hasFocusable()) {
            return view1 == null ? null : view2;
        }
        return view1;
    }

    @Override  // androidx.recyclerview.widget.f1
    @SuppressLint({"UnknownNullness"})
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent0) {
        super.onInitializeAccessibilityEvent(accessibilityEvent0);
        if(this.getChildCount() > 0) {
            accessibilityEvent0.setFromIndex(this.findFirstVisibleItemPosition());
            accessibilityEvent0.setToIndex(this.findLastVisibleItemPosition());
        }
    }

    @Override  // androidx.recyclerview.widget.f1
    @SuppressLint({"UnknownNullness"})
    public void onLayoutChildren(n1 n10, v1 v10) {
        int v32;
        int v31;
        int v30;
        int v23;
        int v20;
        int v18;
        int v17;
        int v6;
        int v = -1;
        if((this.mPendingSavedState != null || this.mPendingScrollPosition != -1) && v10.getItemCount() == 0) {
            this.removeAndRecycleAllViews(n10);
            return;
        }
        SavedState linearLayoutManager$SavedState0 = this.mPendingSavedState;
        if(linearLayoutManager$SavedState0 != null) {
            int v1 = linearLayoutManager$SavedState0.b;
            if(v1 >= 0) {
                this.mPendingScrollPosition = v1;
            }
        }
        this.ensureLayoutState();
        this.mLayoutState.a = false;
        this.n();
        View view0 = this.getFocusedChild();
        s0 s00 = this.mAnchorInfo;
        if(!s00.e || this.mPendingScrollPosition != -1 || this.mPendingSavedState != null) {
            s00.b();
            s0 s01 = this.mAnchorInfo;
            s01.d = this.mShouldReverseLayout ^ this.mStackFromEnd;
            if(v10.isPreLayout()) {
            label_71:
                if(this.getChildCount() == 0) {
                    s01.a();
                    s01.b = this.mStackFromEnd ? v10.getItemCount() - 1 : 0;
                }
                else {
                    View view2 = this.getFocusedChild();
                    if(view2 == null) {
                    label_78:
                        boolean z1 = this.mStackFromEnd;
                        if(this.mLastStackFromEnd == z1) {
                            View view3 = this.findReferenceChild(n10, v10, s01.d, z1);
                            if(view3 == null) {
                                s01.a();
                                s01.b = this.mStackFromEnd ? v10.getItemCount() - 1 : 0;
                            }
                            else {
                                s01.assignFromView(view3, this.getPosition(view3));
                                if(!v10.isPreLayout() && this.supportsPredictiveItemAnimations()) {
                                    int v8 = this.mOrientationHelper.getDecoratedStart(view3);
                                    int v9 = this.mOrientationHelper.getDecoratedEnd(view3);
                                    int v10_1 = this.mOrientationHelper.getStartAfterPadding();
                                    int v11 = this.mOrientationHelper.getEndAfterPadding();
                                    if(v9 <= v10_1 && v8 < v10_1 || v8 >= v11 && v9 > v11) {
                                        if(s01.d) {
                                            v10_1 = v11;
                                        }
                                        s01.c = v10_1;
                                    }
                                }
                            }
                        }
                        else {
                            s01.a();
                            s01.b = this.mStackFromEnd ? v10.getItemCount() - 1 : 0;
                        }
                    }
                    else {
                        g1 g10 = (g1)view2.getLayoutParams();
                        if(!g10.isItemRemoved() && g10.getViewLayoutPosition() >= 0 && g10.getViewLayoutPosition() < v10.getItemCount()) {
                            s01.assignFromViewAndKeepVisibleRect(view2, this.getPosition(view2));
                            goto label_101;
                        }
                        goto label_78;
                    }
                }
            }
            else {
                int v3 = this.mPendingScrollPosition;
                if(v3 == -1) {
                    goto label_71;
                }
                else if(v3 >= 0 && v3 < v10.getItemCount()) {
                    int v4 = this.mPendingScrollPosition;
                    s01.b = v4;
                    SavedState linearLayoutManager$SavedState1 = this.mPendingSavedState;
                    if(linearLayoutManager$SavedState1 != null && linearLayoutManager$SavedState1.b >= 0) {
                        boolean z = linearLayoutManager$SavedState1.d;
                        s01.d = z;
                        s01.c = z ? this.mOrientationHelper.getEndAfterPadding() - this.mPendingSavedState.c : this.mOrientationHelper.getStartAfterPadding() + this.mPendingSavedState.c;
                    }
                    else if(this.mPendingScrollPositionOffset == 0x80000000) {
                        View view1 = this.findViewByPosition(v4);
                        if(view1 == null) {
                            if(this.getChildCount() > 0) {
                                int v7 = this.getPosition(this.getChildAt(0));
                                s01.d = this.mPendingScrollPosition < v7 == this.mShouldReverseLayout;
                            }
                            s01.a();
                        }
                        else if(this.mOrientationHelper.getDecoratedMeasurement(view1) > this.mOrientationHelper.getTotalSpace()) {
                            s01.a();
                        }
                        else if(this.mOrientationHelper.getDecoratedStart(view1) - this.mOrientationHelper.getStartAfterPadding() < 0) {
                            s01.c = this.mOrientationHelper.getStartAfterPadding();
                            s01.d = false;
                        }
                        else if(this.mOrientationHelper.getEndAfterPadding() - this.mOrientationHelper.getDecoratedEnd(view1) < 0) {
                            s01.c = this.mOrientationHelper.getEndAfterPadding();
                            s01.d = true;
                        }
                        else {
                            if(s01.d) {
                                int v5 = this.mOrientationHelper.getDecoratedEnd(view1);
                                v6 = this.mOrientationHelper.getTotalSpaceChange() + v5;
                            }
                            else {
                                v6 = this.mOrientationHelper.getDecoratedStart(view1);
                            }
                            s01.c = v6;
                        }
                    }
                    else {
                        s01.d = this.mShouldReverseLayout;
                        s01.c = this.mShouldReverseLayout ? this.mOrientationHelper.getEndAfterPadding() - this.mPendingScrollPositionOffset : this.mOrientationHelper.getStartAfterPadding() + this.mPendingScrollPositionOffset;
                    }
                }
                else {
                    this.mPendingScrollPosition = -1;
                    this.mPendingScrollPositionOffset = 0x80000000;
                    goto label_71;
                }
            }
        label_101:
            this.mAnchorInfo.e = true;
        }
        else if(view0 != null && (this.mOrientationHelper.getDecoratedStart(view0) >= this.mOrientationHelper.getEndAfterPadding() || this.mOrientationHelper.getDecoratedEnd(view0) <= this.mOrientationHelper.getStartAfterPadding())) {
            int v2 = this.getPosition(view0);
            this.mAnchorInfo.assignFromViewAndKeepVisibleRect(view0, v2);
        }
        this.mLayoutState.f = this.mLayoutState.j < 0 ? -1 : 1;
        int[] arr_v = this.mReusableIntPair;
        arr_v[0] = 0;
        arr_v[1] = 0;
        this.calculateExtraLayoutSpace(v10, arr_v);
        int v12 = Math.max(0, this.mReusableIntPair[0]);
        int v13 = this.mOrientationHelper.getStartAfterPadding() + v12;
        int v14 = Math.max(0, this.mReusableIntPair[1]);
        int v15 = this.mOrientationHelper.getEndPadding() + v14;
        if(v10.isPreLayout()) {
            int v16 = this.mPendingScrollPosition;
            if(v16 != -1 && this.mPendingScrollPositionOffset != 0x80000000) {
                View view4 = this.findViewByPosition(v16);
                if(view4 != null) {
                    if(this.mShouldReverseLayout) {
                        v17 = this.mOrientationHelper.getEndAfterPadding() - this.mOrientationHelper.getDecoratedEnd(view4);
                        v18 = this.mPendingScrollPositionOffset;
                    }
                    else {
                        v18 = this.mOrientationHelper.getDecoratedStart(view4) - this.mOrientationHelper.getStartAfterPadding();
                        v17 = this.mPendingScrollPositionOffset;
                    }
                    int v19 = v17 - v18;
                    if(v19 > 0) {
                        v13 += v19;
                    }
                    else {
                        v15 -= v19;
                    }
                }
            }
        }
        s0 s02 = this.mAnchorInfo;
        if(!s02.d) {
            if(!this.mShouldReverseLayout) {
                v = 1;
            }
        }
        else if(this.mShouldReverseLayout) {
            v = 1;
        }
        this.onAnchorReady(n10, v10, s02, v);
        this.detachAndScrapAttachedViews(n10);
        u0 u00 = this.mLayoutState;
        u00.l = this.resolveIsInfinite();
        this.mLayoutState.getClass();
        this.mLayoutState.i = 0;
        s0 s03 = this.mAnchorInfo;
        if(s03.d) {
            this.q(s03.b, s03.c);
            this.mLayoutState.h = v13;
            this.fill(n10, this.mLayoutState, v10, false);
            v20 = this.mLayoutState.b;
            int v21 = this.mLayoutState.d;
            int v22 = this.mLayoutState.c;
            if(v22 > 0) {
                v15 += v22;
            }
            this.p(this.mAnchorInfo.b, this.mAnchorInfo.c);
            this.mLayoutState.h = v15;
            this.mLayoutState.d += this.mLayoutState.e;
            this.fill(n10, this.mLayoutState, v10, false);
            v23 = this.mLayoutState.b;
            int v24 = this.mLayoutState.c;
            if(v24 > 0) {
                this.q(v21, v20);
                this.mLayoutState.h = v24;
                this.fill(n10, this.mLayoutState, v10, false);
                v20 = this.mLayoutState.b;
            }
        }
        else {
            this.p(s03.b, s03.c);
            this.mLayoutState.h = v15;
            this.fill(n10, this.mLayoutState, v10, false);
            v23 = this.mLayoutState.b;
            int v25 = this.mLayoutState.d;
            int v26 = this.mLayoutState.c;
            if(v26 > 0) {
                v13 += v26;
            }
            this.q(this.mAnchorInfo.b, this.mAnchorInfo.c);
            this.mLayoutState.h = v13;
            this.mLayoutState.d += this.mLayoutState.e;
            this.fill(n10, this.mLayoutState, v10, false);
            int v27 = this.mLayoutState.b;
            int v28 = this.mLayoutState.c;
            if(v28 > 0) {
                this.p(v25, v23);
                this.mLayoutState.h = v28;
                this.fill(n10, this.mLayoutState, v10, false);
                v23 = this.mLayoutState.b;
            }
            v20 = v27;
        }
        if(this.getChildCount() > 0) {
            if((this.mShouldReverseLayout ^ this.mStackFromEnd) == 0) {
                int v33 = this.h(v20, n10, v10, true);
                v30 = v20 + v33;
                v31 = v23 + v33;
                v32 = this.g(v31, n10, v10, false);
            }
            else {
                int v29 = this.g(v23, n10, v10, true);
                v30 = v20 + v29;
                v31 = v23 + v29;
                v32 = this.h(v30, n10, v10, false);
            }
            v20 = v30 + v32;
            v23 = v31 + v32;
        }
        if(v10.willRunPredictiveAnimations() && this.getChildCount() != 0 && !v10.isPreLayout() && this.supportsPredictiveItemAnimations()) {
            List list0 = n10.getScrapList();
            int v34 = list0.size();
            int v35 = this.getPosition(this.getChildAt(0));
            int v37 = 0;
            int v38 = 0;
            for(int v36 = 0; v36 < v34; ++v36) {
                z1 z10 = (z1)list0.get(v36);
                if(!z10.isRemoved()) {
                    if(z10.getLayoutPosition() < v35 == this.mShouldReverseLayout) {
                        v38 += this.mOrientationHelper.getDecoratedMeasurement(z10.itemView);
                    }
                    else {
                        v37 += this.mOrientationHelper.getDecoratedMeasurement(z10.itemView);
                    }
                }
            }
            this.mLayoutState.k = list0;
            if(v37 > 0) {
                this.q(this.getPosition(this.j()), v20);
                this.mLayoutState.h = v37;
                this.mLayoutState.c = 0;
                this.mLayoutState.assignPositionFromScrapList();
                this.fill(n10, this.mLayoutState, v10, false);
            }
            if(v38 > 0) {
                this.p(this.getPosition(this.i()), v23);
                this.mLayoutState.h = v38;
                this.mLayoutState.c = 0;
                this.mLayoutState.assignPositionFromScrapList();
                this.fill(n10, this.mLayoutState, v10, false);
            }
            this.mLayoutState.k = null;
        }
        if(v10.isPreLayout()) {
            this.mAnchorInfo.b();
        }
        else {
            this.mOrientationHelper.onLayoutComplete();
        }
        this.mLastStackFromEnd = this.mStackFromEnd;
    }

    @Override  // androidx.recyclerview.widget.f1
    @SuppressLint({"UnknownNullness"})
    public void onLayoutCompleted(v1 v10) {
        super.onLayoutCompleted(v10);
        this.mPendingSavedState = null;
        this.mPendingScrollPosition = -1;
        this.mPendingScrollPositionOffset = 0x80000000;
        this.mAnchorInfo.b();
    }

    @Override  // androidx.recyclerview.widget.f1
    @SuppressLint({"UnknownNullness"})
    public void onRestoreInstanceState(Parcelable parcelable0) {
        if(parcelable0 instanceof SavedState) {
            this.mPendingSavedState = (SavedState)parcelable0;
            if(this.mPendingScrollPosition != -1) {
                ((SavedState)parcelable0).b = -1;
            }
            this.requestLayout();
        }
    }

    @Override  // androidx.recyclerview.widget.f1
    @SuppressLint({"UnknownNullness"})
    public Parcelable onSaveInstanceState() {
        SavedState linearLayoutManager$SavedState0 = this.mPendingSavedState;
        if(linearLayoutManager$SavedState0 != null) {
            return new SavedState(linearLayoutManager$SavedState0);
        }
        Parcelable parcelable0 = new SavedState();
        if(this.getChildCount() > 0) {
            this.ensureLayoutState();
            int v = this.mLastStackFromEnd ^ this.mShouldReverseLayout;
            parcelable0.d = v;
            if(v != 0) {
                View view0 = this.i();
                parcelable0.c = this.mOrientationHelper.getEndAfterPadding() - this.mOrientationHelper.getDecoratedEnd(view0);
                parcelable0.b = this.getPosition(view0);
                return parcelable0;
            }
            View view1 = this.j();
            parcelable0.b = this.getPosition(view1);
            parcelable0.c = this.mOrientationHelper.getDecoratedStart(view1) - this.mOrientationHelper.getStartAfterPadding();
            return parcelable0;
        }
        parcelable0.b = -1;
        return parcelable0;
    }

    public final void p(int v, int v1) {
        u0 u00 = this.mLayoutState;
        u00.c = this.mOrientationHelper.getEndAfterPadding() - v1;
        this.mLayoutState.e = this.mShouldReverseLayout ? -1 : 1;
        this.mLayoutState.d = v;
        this.mLayoutState.f = 1;
        this.mLayoutState.b = v1;
        this.mLayoutState.g = 0x80000000;
    }

    @Override  // androidx.recyclerview.widget.n0
    public void prepareForDrop(View view0, View view1, int v, int v1) {
        this.assertNotInLayoutOrScroll("Cannot drop a view during a scroll or layout calculation");
        this.ensureLayoutState();
        this.n();
        int v2 = this.getPosition(view0);
        int v3 = this.getPosition(view1);
        int v4 = v2 >= v3 ? -1 : 1;
        if(this.mShouldReverseLayout) {
            if(v4 == 1) {
                int v5 = this.mOrientationHelper.getEndAfterPadding();
                int v6 = this.mOrientationHelper.getDecoratedStart(view1);
                this.scrollToPositionWithOffset(v3, v5 - (this.mOrientationHelper.getDecoratedMeasurement(view0) + v6));
                return;
            }
            this.scrollToPositionWithOffset(v3, this.mOrientationHelper.getEndAfterPadding() - this.mOrientationHelper.getDecoratedEnd(view1));
            return;
        }
        if(v4 == -1) {
            this.scrollToPositionWithOffset(v3, this.mOrientationHelper.getDecoratedStart(view1));
            return;
        }
        this.scrollToPositionWithOffset(v3, this.mOrientationHelper.getDecoratedEnd(view1) - this.mOrientationHelper.getDecoratedMeasurement(view0));
    }

    public final void q(int v, int v1) {
        u0 u00 = this.mLayoutState;
        u00.c = v1 - this.mOrientationHelper.getStartAfterPadding();
        this.mLayoutState.d = v;
        this.mLayoutState.e = this.mShouldReverseLayout ? 1 : -1;
        this.mLayoutState.f = -1;
        this.mLayoutState.b = v1;
        this.mLayoutState.g = 0x80000000;
    }

    public boolean resolveIsInfinite() {
        return this.mOrientationHelper.getMode() == 0 && this.mOrientationHelper.getEnd() == 0;
    }

    public int scrollBy(int v, n1 n10, v1 v10) {
        if(this.getChildCount() != 0 && v != 0) {
            this.ensureLayoutState();
            this.mLayoutState.a = true;
            int v1 = v <= 0 ? -1 : 1;
            int v2 = Math.abs(v);
            this.o(v1, v2, true, v10);
            int v3 = this.mLayoutState.g;
            int v4 = this.fill(n10, this.mLayoutState, v10, false) + v3;
            if(v4 < 0) {
                return 0;
            }
            if(v2 > v4) {
                v = v1 * v4;
            }
            this.mOrientationHelper.offsetChildren(-v);
            this.mLayoutState.j = v;
            return v;
        }
        return 0;
    }

    @Override  // androidx.recyclerview.widget.f1
    @SuppressLint({"UnknownNullness"})
    public int scrollHorizontallyBy(int v, n1 n10, v1 v10) {
        return this.mOrientation == 1 ? 0 : this.scrollBy(v, n10, v10);
    }

    @Override  // androidx.recyclerview.widget.f1
    public void scrollToPosition(int v) {
        this.mPendingScrollPosition = v;
        this.mPendingScrollPositionOffset = 0x80000000;
        SavedState linearLayoutManager$SavedState0 = this.mPendingSavedState;
        if(linearLayoutManager$SavedState0 != null) {
            linearLayoutManager$SavedState0.b = -1;
        }
        this.requestLayout();
    }

    public void scrollToPositionWithOffset(int v, int v1) {
        this.mPendingScrollPosition = v;
        this.mPendingScrollPositionOffset = v1;
        SavedState linearLayoutManager$SavedState0 = this.mPendingSavedState;
        if(linearLayoutManager$SavedState0 != null) {
            linearLayoutManager$SavedState0.b = -1;
        }
        this.requestLayout();
    }

    @Override  // androidx.recyclerview.widget.f1
    @SuppressLint({"UnknownNullness"})
    public int scrollVerticallyBy(int v, n1 n10, v1 v10) {
        return this.mOrientation == 0 ? 0 : this.scrollBy(v, n10, v10);
    }

    public void setInitialPrefetchItemCount(int v) {
        this.mInitialPrefetchItemCount = v;
    }

    public void setOrientation(int v) {
        if(v != 0 && v != 1) {
            throw new IllegalArgumentException("invalid orientation:" + v);
        }
        this.assertNotInLayoutOrScroll(null);
        if(v != this.mOrientation || this.mOrientationHelper == null) {
            G0 g00 = G0.createOrientationHelper(this, v);
            this.mOrientationHelper = g00;
            this.mAnchorInfo.a = g00;
            this.mOrientation = v;
            this.requestLayout();
        }
    }

    public void setRecycleChildrenOnDetach(boolean z) {
        this.mRecycleChildrenOnDetach = z;
    }

    public void setReverseLayout(boolean z) {
        this.assertNotInLayoutOrScroll(null);
        if(z == this.mReverseLayout) {
            return;
        }
        this.mReverseLayout = z;
        this.requestLayout();
    }

    public void setSmoothScrollbarEnabled(boolean z) {
        this.mSmoothScrollbarEnabled = z;
    }

    public void setStackFromEnd(boolean z) {
        this.assertNotInLayoutOrScroll(null);
        if(this.mStackFromEnd == z) {
            return;
        }
        this.mStackFromEnd = z;
        this.requestLayout();
    }

    @Override  // androidx.recyclerview.widget.f1
    public boolean shouldMeasureTwice() {
        return this.getHeightMode() != 0x40000000 && this.getWidthMode() != 0x40000000 && this.hasFlexibleChildInBothOrientations();
    }

    @Override  // androidx.recyclerview.widget.f1
    @SuppressLint({"UnknownNullness"})
    public void smoothScrollToPosition(RecyclerView recyclerView0, v1 v10, int v) {
        w0 w00 = new w0(recyclerView0.getContext());
        w00.setTargetPosition(v);
        this.startSmoothScroll(w00);
    }

    @Override  // androidx.recyclerview.widget.f1
    public boolean supportsPredictiveItemAnimations() {
        return this.mPendingSavedState == null && this.mLastStackFromEnd == this.mStackFromEnd;
    }

    public void validateChildOrder() {
        Log.d("LinearLayoutManager", "validating child count " + this.getChildCount());
        boolean z = true;
        if(this.getChildCount() < 1) {
            return;
        }
        int v = this.getPosition(this.getChildAt(0));
        int v1 = this.mOrientationHelper.getDecoratedStart(this.getChildAt(0));
        if(this.mShouldReverseLayout) {
            int v2 = 1;
            while(v2 < this.getChildCount()) {
                View view0 = this.getChildAt(v2);
                int v3 = this.getPosition(view0);
                int v4 = this.mOrientationHelper.getDecoratedStart(view0);
                if(v3 < v) {
                    this.k();
                    StringBuilder stringBuilder0 = new StringBuilder("detected invalid position. loc invalid? ");
                    if(v4 >= v1) {
                        z = false;
                    }
                    stringBuilder0.append(z);
                    throw new RuntimeException(stringBuilder0.toString());
                }
                if(v4 <= v1) {
                    ++v2;
                    continue;
                }
                this.k();
                throw new RuntimeException("detected invalid location");
            }
        }
        else {
            int v5 = 1;
            while(v5 < this.getChildCount()) {
                View view1 = this.getChildAt(v5);
                int v6 = this.getPosition(view1);
                int v7 = this.mOrientationHelper.getDecoratedStart(view1);
                if(v6 < v) {
                    this.k();
                    StringBuilder stringBuilder1 = new StringBuilder("detected invalid position. loc invalid? ");
                    if(v7 >= v1) {
                        z = false;
                    }
                    stringBuilder1.append(z);
                    throw new RuntimeException(stringBuilder1.toString());
                }
                if(v7 >= v1) {
                    ++v5;
                    continue;
                }
                this.k();
                throw new RuntimeException("detected invalid location");
            }
        }
    }
}

