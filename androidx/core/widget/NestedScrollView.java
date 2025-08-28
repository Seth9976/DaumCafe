package androidx.core.widget;

import B.e;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View.BaseSavedState;
import android.view.View.MeasureSpec;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.widget.EdgeEffect;
import android.widget.FrameLayout.LayoutParams;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import androidx.core.view.G0;
import androidx.core.view.S;
import androidx.core.view.U;
import androidx.core.view.W;
import androidx.core.view.Y;
import androidx.core.view.a0;
import androidx.core.view.h0;
import androidx.core.view.q;
import java.util.ArrayList;
import r0.a;

public class NestedScrollView extends FrameLayout implements U, Y, h0 {
    static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator CREATOR;
        public int scrollPosition;

        static {
            SavedState.CREATOR = new u();  // 初始化器: Ljava/lang/Object;-><init>()V
        }

        @Override
        public String toString() {
            StringBuilder stringBuilder0 = new StringBuilder("HorizontalScrollView.SavedState{");
            stringBuilder0.append(Integer.toHexString(System.identityHashCode(this)));
            stringBuilder0.append(" scrollPosition=");
            return e.l(this.scrollPosition, "}", stringBuilder0);
        }

        @Override  // android.view.View$BaseSavedState
        public void writeToParcel(Parcel parcel0, int v) {
            super.writeToParcel(parcel0, v);
            parcel0.writeInt(this.scrollPosition);
        }
    }

    public final q A;
    public static final float B;
    public static final androidx.core.widget.q C;
    public static final int[] D;
    public final float b;
    public long c;
    public final Rect d;
    public final OverScroller e;
    public int f;
    public boolean g;
    public boolean h;
    public View i;
    public boolean j;
    public VelocityTracker k;
    public boolean l;
    public boolean m;
    public EdgeEffect mEdgeGlowBottom;
    public EdgeEffect mEdgeGlowTop;
    public final int n;
    public final int o;
    public final int p;
    public int q;
    public final int[] r;
    public final int[] s;
    public int t;
    public int u;
    public SavedState v;
    public final a0 w;
    public final W x;
    public float y;
    public t z;

    static {
        NestedScrollView.B = 2.358202f;
        NestedScrollView.C = new androidx.core.widget.q();  // 初始化器: Landroidx/core/view/b;-><init>()V
        NestedScrollView.D = new int[]{0x101017A};
    }

    public NestedScrollView(Context context0) {
        this(context0, null);
    }

    public NestedScrollView(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, a.nestedScrollViewStyle);
    }

    public NestedScrollView(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.d = new Rect();
        this.g = true;
        this.h = false;
        this.i = null;
        this.j = false;
        this.m = true;
        this.q = -1;
        this.r = new int[2];
        this.s = new int[2];
        s s0 = new s(this);
        this.A = new q(this.getContext(), s0);
        this.mEdgeGlowTop = l.create(context0, attributeSet0);
        this.mEdgeGlowBottom = l.create(context0, attributeSet0);
        this.b = context0.getResources().getDisplayMetrics().density * 51890.199219f;
        this.e = new OverScroller(this.getContext());
        this.setFocusable(true);
        this.setDescendantFocusability(0x40000);
        this.setWillNotDraw(false);
        ViewConfiguration viewConfiguration0 = ViewConfiguration.get(this.getContext());
        this.n = viewConfiguration0.getScaledTouchSlop();
        this.o = viewConfiguration0.getScaledMinimumFlingVelocity();
        this.p = viewConfiguration0.getScaledMaximumFlingVelocity();
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, NestedScrollView.D, v, 0);
        this.setFillViewport(typedArray0.getBoolean(0, false));
        typedArray0.recycle();
        this.w = new a0(this);
        this.x = new W(this);
        this.setNestedScrollingEnabled(true);
        G0.setAccessibilityDelegate(this, NestedScrollView.C);
    }

    public final int a(Rect rect0) {
        if(this.getChildCount() == 0) {
            return 0;
        }
        int v = this.getHeight();
        int v1 = this.getScrollY();
        int v2 = v1 + v;
        int v3 = this.getVerticalFadingEdgeLength();
        if(rect0.top > 0) {
            v1 += v3;
        }
        View view0 = this.getChildAt(0);
        FrameLayout.LayoutParams frameLayout$LayoutParams0 = (FrameLayout.LayoutParams)view0.getLayoutParams();
        int v4 = rect0.bottom >= view0.getHeight() + frameLayout$LayoutParams0.topMargin + frameLayout$LayoutParams0.bottomMargin ? v2 : v2 - v3;
        int v5 = rect0.bottom;
        if(v5 > v4 && rect0.top > v1) {
            return rect0.height() <= v ? Math.min(rect0.bottom - v4, view0.getBottom() + frameLayout$LayoutParams0.bottomMargin - v2) : Math.min(rect0.top - v1, view0.getBottom() + frameLayout$LayoutParams0.bottomMargin - v2);
        }
        if(rect0.top < v1 && v5 < v4) {
            return rect0.height() <= v ? Math.max(-(v1 - rect0.top), -this.getScrollY()) : Math.max(-(v4 - rect0.bottom), -this.getScrollY());
        }
        return 0;
    }

    @Override  // android.view.ViewGroup
    public void addView(View view0) {
        if(this.getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view0);
    }

    @Override  // android.view.ViewGroup
    public void addView(View view0, int v) {
        if(this.getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view0, v);
    }

    @Override  // android.view.ViewGroup
    public void addView(View view0, int v, ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        if(this.getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view0, v, viewGroup$LayoutParams0);
    }

    @Override  // android.view.ViewGroup
    public void addView(View view0, ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        if(this.getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view0, viewGroup$LayoutParams0);
    }

    public boolean arrowScroll(int v) {
        View view0 = this.findFocus();
        if(view0 == this) {
            view0 = null;
        }
        View view1 = FocusFinder.getInstance().findNextFocus(this, view0, v);
        int v1 = this.getMaxScrollAmount();
        if(view1 == null || !this.c(view1, v1, this.getHeight())) {
            if(v == 33 && this.getScrollY() < v1) {
                v1 = this.getScrollY();
            }
            else if(v == 130 && this.getChildCount() > 0) {
                View view2 = this.getChildAt(0);
                FrameLayout.LayoutParams frameLayout$LayoutParams0 = (FrameLayout.LayoutParams)view2.getLayoutParams();
                int v2 = view2.getBottom() + frameLayout$LayoutParams0.bottomMargin;
                int v3 = this.getScrollY();
                v1 = Math.min(v2 - (this.getHeight() + v3 - this.getPaddingBottom()), v1);
            }
            if(v1 == 0) {
                return false;
            }
            if(v != 130) {
                v1 = -v1;
            }
            this.h(v1, 0, 1, true);
        }
        else {
            view1.getDrawingRect(this.d);
            this.offsetDescendantRectToMyCoords(view1, this.d);
            this.h(this.a(this.d), 0, 1, true);
            view1.requestFocus(v);
        }
        if(view0 != null && view0.isFocused() && !this.c(view0, 0, this.getHeight())) {
            int v4 = this.getDescendantFocusability();
            this.setDescendantFocusability(0x20000);
            this.requestFocus();
            this.setDescendantFocusability(v4);
        }
        return true;
    }

    public static boolean b(View view0, NestedScrollView nestedScrollView0) {
        if(view0 == nestedScrollView0) {
            return true;
        }
        ViewParent viewParent0 = view0.getParent();
        return viewParent0 instanceof ViewGroup && NestedScrollView.b(((View)viewParent0), nestedScrollView0);
    }

    public final boolean c(View view0, int v, int v1) {
        view0.getDrawingRect(this.d);
        this.offsetDescendantRectToMyCoords(view0, this.d);
        return this.d.bottom + v >= this.getScrollY() && this.d.top - v <= this.getScrollY() + v1;
    }

    @Override  // androidx.core.view.h0, android.view.View
    public int computeHorizontalScrollExtent() {
        return super.computeHorizontalScrollExtent();
    }

    @Override  // androidx.core.view.h0, android.view.View
    public int computeHorizontalScrollOffset() {
        return super.computeHorizontalScrollOffset();
    }

    @Override  // androidx.core.view.h0, android.view.View
    public int computeHorizontalScrollRange() {
        return super.computeHorizontalScrollRange();
    }

    @Override  // android.view.View
    public void computeScroll() {
        int v3;
        if(this.e.isFinished()) {
            return;
        }
        this.e.computeScrollOffset();
        int v = this.e.getCurrY();
        int v1 = v - this.u;
        int v2 = this.getHeight();
        if(v1 > 0 && l.getDistance(this.mEdgeGlowTop) != 0.0f) {
            v3 = Math.round(l.onPullDistance(this.mEdgeGlowTop, ((float)(-v1)) * 4.0f / ((float)v2), 0.5f) * (((float)(-v2)) / 4.0f));
            if(v3 != v1) {
                this.mEdgeGlowTop.finish();
            }
            v1 -= v3;
        }
        else if(v1 < 0 && l.getDistance(this.mEdgeGlowBottom) != 0.0f) {
            v3 = Math.round(l.onPullDistance(this.mEdgeGlowBottom, ((float)v1) * 4.0f / ((float)v2), 0.5f) * (((float)v2) / 4.0f));
            if(v3 != v1) {
                this.mEdgeGlowBottom.finish();
            }
            v1 -= v3;
        }
        this.u = v;
        int[] arr_v = this.s;
        arr_v[1] = 0;
        this.dispatchNestedPreScroll(0, v1, arr_v, null, 1);
        int v4 = v1 - arr_v[1];
        int v5 = this.getScrollRange();
        if(v4 != 0) {
            int v6 = this.getScrollY();
            this.f(v4, this.getScrollX(), v6, v5);
            int v7 = this.getScrollY() - v6;
            int v8 = v4 - v7;
            arr_v[1] = 0;
            this.dispatchNestedScroll(0, v7, 0, v8, this.r, 1, arr_v);
            v4 = v8 - arr_v[1];
        }
        if(v4 != 0) {
            int v9 = this.getOverScrollMode();
            if(v9 == 0 || v9 == 1 && v5 > 0) {
                if(v4 >= 0) {
                    if(this.mEdgeGlowBottom.isFinished()) {
                        this.mEdgeGlowBottom.onAbsorb(((int)this.e.getCurrVelocity()));
                    }
                }
                else if(this.mEdgeGlowTop.isFinished()) {
                    this.mEdgeGlowTop.onAbsorb(((int)this.e.getCurrVelocity()));
                }
            }
            this.e.abortAnimation();
            this.stopNestedScroll(1);
        }
        if(!this.e.isFinished()) {
            this.postInvalidateOnAnimation();
            return;
        }
        this.stopNestedScroll(1);
    }

    @Override  // androidx.core.view.h0, android.view.View
    public int computeVerticalScrollExtent() {
        return super.computeVerticalScrollExtent();
    }

    @Override  // androidx.core.view.h0, android.view.View
    public int computeVerticalScrollOffset() {
        return Math.max(0, super.computeVerticalScrollOffset());
    }

    @Override  // androidx.core.view.h0, android.view.View
    public int computeVerticalScrollRange() {
        int v = this.getChildCount();
        int v1 = this.getHeight() - this.getPaddingBottom() - this.getPaddingTop();
        if(v == 0) {
            return v1;
        }
        View view0 = this.getChildAt(0);
        FrameLayout.LayoutParams frameLayout$LayoutParams0 = (FrameLayout.LayoutParams)view0.getLayoutParams();
        int v2 = view0.getBottom() + frameLayout$LayoutParams0.bottomMargin;
        int v3 = this.getScrollY();
        int v4 = Math.max(0, v2 - v1);
        if(v3 < 0) {
            return v2 - v3;
        }
        return v3 <= v4 ? v2 : v2 + (v3 - v4);
    }

    public final void d(int v, int v1, int[] arr_v) {
        int v2 = this.getScrollY();
        this.scrollBy(0, v);
        int v3 = this.getScrollY() - v2;
        if(arr_v != null) {
            arr_v[1] += v3;
        }
        this.x.dispatchNestedScroll(0, v3, 0, v - v3, null, v1, arr_v);
    }

    // 去混淆评级： 低(20)
    @Override  // android.view.ViewGroup
    public boolean dispatchKeyEvent(KeyEvent keyEvent0) {
        return super.dispatchKeyEvent(keyEvent0) || this.executeKeyEvent(keyEvent0);
    }

    @Override  // androidx.core.view.U, android.view.View
    public boolean dispatchNestedFling(float f, float f1, boolean z) {
        return this.x.dispatchNestedFling(f, f1, z);
    }

    @Override  // androidx.core.view.U, android.view.View
    public boolean dispatchNestedPreFling(float f, float f1) {
        return this.x.dispatchNestedPreFling(f, f1);
    }

    @Override  // androidx.core.view.U, android.view.View
    public boolean dispatchNestedPreScroll(int v, int v1, int[] arr_v, int[] arr_v1) {
        return this.dispatchNestedPreScroll(v, v1, arr_v, arr_v1, 0);
    }

    @Override  // androidx.core.view.U
    public boolean dispatchNestedPreScroll(int v, int v1, int[] arr_v, int[] arr_v1, int v2) {
        return this.x.dispatchNestedPreScroll(v, v1, arr_v, arr_v1, v2);
    }

    @Override  // androidx.core.view.U
    public void dispatchNestedScroll(int v, int v1, int v2, int v3, int[] arr_v, int v4, int[] arr_v1) {
        this.x.dispatchNestedScroll(v, v1, v2, v3, arr_v, v4, arr_v1);
    }

    @Override  // androidx.core.view.U, android.view.View
    public boolean dispatchNestedScroll(int v, int v1, int v2, int v3, int[] arr_v) {
        return this.x.dispatchNestedScroll(v, v1, v2, v3, arr_v);
    }

    @Override  // androidx.core.view.U
    public boolean dispatchNestedScroll(int v, int v1, int v2, int v3, int[] arr_v, int v4) {
        return this.x.dispatchNestedScroll(v, v1, v2, v3, arr_v, v4);
    }

    @Override  // android.view.View
    public void draw(Canvas canvas0) {
        int v7;
        super.draw(canvas0);
        int v = this.getScrollY();
        int v1 = 0;
        if(!this.mEdgeGlowTop.isFinished()) {
            int v2 = canvas0.save();
            int v3 = this.getWidth();
            int v4 = this.getHeight();
            int v5 = Math.min(0, v);
            if(r.a(this)) {
                int v6 = this.getPaddingLeft();
                v3 -= this.getPaddingRight() + v6;
                v7 = this.getPaddingLeft();
            }
            else {
                v7 = 0;
            }
            if(r.a(this)) {
                int v8 = this.getPaddingTop();
                v4 -= this.getPaddingBottom() + v8;
                v5 += this.getPaddingTop();
            }
            canvas0.translate(((float)v7), ((float)v5));
            this.mEdgeGlowTop.setSize(v3, v4);
            if(this.mEdgeGlowTop.draw(canvas0)) {
                this.postInvalidateOnAnimation();
            }
            canvas0.restoreToCount(v2);
        }
        if(!this.mEdgeGlowBottom.isFinished()) {
            int v9 = canvas0.save();
            int v10 = this.getWidth();
            int v11 = this.getHeight();
            int v12 = Math.max(this.getScrollRange(), v) + v11;
            if(r.a(this)) {
                int v13 = this.getPaddingLeft();
                v10 -= this.getPaddingRight() + v13;
                v1 = this.getPaddingLeft();
            }
            if(r.a(this)) {
                int v14 = this.getPaddingTop();
                v11 -= this.getPaddingBottom() + v14;
                v12 -= this.getPaddingBottom();
            }
            canvas0.translate(((float)(v1 - v10)), ((float)v12));
            canvas0.rotate(180.0f, ((float)v10), 0.0f);
            this.mEdgeGlowBottom.setSize(v10, v11);
            if(this.mEdgeGlowBottom.draw(canvas0)) {
                this.postInvalidateOnAnimation();
            }
            canvas0.restoreToCount(v9);
        }
    }

    public final void e(MotionEvent motionEvent0) {
        int v = motionEvent0.getActionIndex();
        if(motionEvent0.getPointerId(v) == this.q) {
            int v1 = v == 0 ? 1 : 0;
            this.f = (int)motionEvent0.getY(v1);
            this.q = motionEvent0.getPointerId(v1);
            VelocityTracker velocityTracker0 = this.k;
            if(velocityTracker0 != null) {
                velocityTracker0.clear();
            }
        }
    }

    public boolean executeKeyEvent(KeyEvent keyEvent0) {
        this.d.setEmpty();
        int v = 130;
        if(this.getChildCount() > 0) {
            View view0 = this.getChildAt(0);
            FrameLayout.LayoutParams frameLayout$LayoutParams0 = (FrameLayout.LayoutParams)view0.getLayoutParams();
            if(view0.getHeight() + frameLayout$LayoutParams0.topMargin + frameLayout$LayoutParams0.bottomMargin > this.getHeight() - this.getPaddingTop() - this.getPaddingBottom()) {
                if(keyEvent0.getAction() == 0) {
                    switch(keyEvent0.getKeyCode()) {
                        case 19: {
                            return keyEvent0.isAltPressed() ? this.fullScroll(33) : this.arrowScroll(33);
                        }
                        case 20: {
                            return keyEvent0.isAltPressed() ? this.fullScroll(130) : this.arrowScroll(130);
                        }
                        case 62: {
                            if(keyEvent0.isShiftPressed()) {
                                v = 33;
                            }
                            this.pageScroll(v);
                            return false;
                        }
                        case 92: {
                            return this.fullScroll(33);
                        }
                        case 93: {
                            return this.fullScroll(130);
                        }
                        case 0x7A: {
                            this.pageScroll(33);
                            return false;
                        }
                        case 0x7B: {
                            this.pageScroll(130);
                            return false;
                        }
                        default: {
                            return false;
                        }
                    }
                }
                return false;
            }
        }
        if(this.isFocused() && keyEvent0.getKeyCode() != 4) {
            View view1 = this.findFocus();
            if(view1 == this) {
                view1 = null;
            }
            View view2 = FocusFinder.getInstance().findNextFocus(this, view1, 130);
            return view2 != null && view2 != this && view2.requestFocus(130);
        }
        return false;
    }

    public final boolean f(int v, int v1, int v2, int v3) {
        boolean z1;
        boolean z;
        this.getOverScrollMode();
        this.computeHorizontalScrollRange();
        this.computeHorizontalScrollExtent();
        this.computeVerticalScrollRange();
        this.computeVerticalScrollExtent();
        int v4 = v2 + v;
        if(v1 > 0) {
            v1 = 0;
            z = true;
        }
        else if(v1 >= 0) {
            z = false;
        }
        else {
            v1 = 0;
            z = true;
        }
        if(v4 > v3) {
            z1 = true;
        }
        else if(v4 < 0) {
            v3 = 0;
            z1 = true;
        }
        else {
            v3 = v4;
            z1 = false;
        }
        if(z1 && !this.hasNestedScrollingParent(1)) {
            int v5 = this.getScrollRange();
            this.e.springBack(v1, v3, 0, 0, 0, v5);
        }
        super.scrollTo(v1, v3);
        return z || z1;
    }

    public void fling(int v) {
        if(this.getChildCount() > 0) {
            int v1 = this.getScrollX();
            int v2 = this.getScrollY();
            this.e.fling(v1, v2, 0, v, 0, 0, 0x80000000, 0x7FFFFFFF, 0, 0);
            this.startNestedScroll(2, 1);
            this.u = this.getScrollY();
            this.postInvalidateOnAnimation();
        }
    }

    public boolean fullScroll(int v) {
        int v1 = this.getHeight();
        Rect rect0 = this.d;
        rect0.top = 0;
        rect0.bottom = v1;
        if(v == 130) {
            int v2 = this.getChildCount();
            if(v2 > 0) {
                View view0 = this.getChildAt(v2 - 1);
                FrameLayout.LayoutParams frameLayout$LayoutParams0 = (FrameLayout.LayoutParams)view0.getLayoutParams();
                int v3 = view0.getBottom() + frameLayout$LayoutParams0.bottomMargin;
                rect0.bottom = this.getPaddingBottom() + v3;
                rect0.top = rect0.bottom - v1;
            }
        }
        return this.g(v, rect0.top, rect0.bottom);
    }

    public final boolean g(int v, int v1, int v2) {
        boolean z1;
        int v3 = this.getHeight();
        int v4 = this.getScrollY();
        int v5 = v3 + v4;
        ArrayList arrayList0 = this.getFocusables(2);
        int v6 = arrayList0.size();
        View view0 = null;
        int v8 = 0;
        for(int v7 = 0; v7 < v6; ++v7) {
            View view1 = (View)arrayList0.get(v7);
            int v9 = view1.getTop();
            int v10 = view1.getBottom();
            if(v1 < v10 && v9 < v2) {
                int v11 = v1 >= v9 || v10 >= v2 ? 0 : 1;
                if(view0 == null) {
                    view0 = view1;
                    v8 = v11;
                }
                else {
                    boolean z = v == 33 && v9 < view0.getTop() || v != 33 && v10 > view0.getBottom();
                    if(v8 == 0) {
                        if(v11 != 0) {
                            view0 = view1;
                            v8 = 1;
                        }
                        else if(z) {
                            view0 = view1;
                        }
                    }
                    else if(v11 != 0 && z) {
                        view0 = view1;
                    }
                }
            }
        }
        if(view0 == null) {
            view0 = this;
        }
        if(v1 < v4 || v2 > v5) {
            this.h((v == 33 ? v2 - v5 : v1 - v4), 0, 1, true);
            z1 = true;
        }
        else {
            z1 = false;
        }
        if(view0 != this.findFocus()) {
            view0.requestFocus(v);
        }
        return z1;
    }

    @Override  // android.view.View
    public float getBottomFadingEdgeStrength() {
        if(this.getChildCount() == 0) {
            return 0.0f;
        }
        View view0 = this.getChildAt(0);
        FrameLayout.LayoutParams frameLayout$LayoutParams0 = (FrameLayout.LayoutParams)view0.getLayoutParams();
        int v = this.getVerticalFadingEdgeLength();
        int v1 = this.getHeight();
        int v2 = this.getPaddingBottom();
        int v3 = view0.getBottom() + frameLayout$LayoutParams0.bottomMargin - this.getScrollY() - (v1 - v2);
        return v3 >= v ? 1.0f : ((float)v3) / ((float)v);
    }

    public int getMaxScrollAmount() {
        return (int)(((float)this.getHeight()) * 0.5f);
    }

    @Override  // androidx.core.view.Y, android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.w.getNestedScrollAxes();
    }

    public int getScrollRange() {
        if(this.getChildCount() > 0) {
            View view0 = this.getChildAt(0);
            FrameLayout.LayoutParams frameLayout$LayoutParams0 = (FrameLayout.LayoutParams)view0.getLayoutParams();
            return Math.max(0, view0.getHeight() + frameLayout$LayoutParams0.topMargin + frameLayout$LayoutParams0.bottomMargin - (this.getHeight() - this.getPaddingTop() - this.getPaddingBottom()));
        }
        return 0;
    }

    @Override  // android.view.View
    public float getTopFadingEdgeStrength() {
        if(this.getChildCount() == 0) {
            return 0.0f;
        }
        int v = this.getVerticalFadingEdgeLength();
        int v1 = this.getScrollY();
        return v1 >= v ? 1.0f : ((float)v1) / ((float)v);
    }

    public float getVerticalScrollFactorCompat() {
        if(this.y == 0.0f) {
            TypedValue typedValue0 = new TypedValue();
            Context context0 = this.getContext();
            if(!context0.getTheme().resolveAttribute(0x101004D, typedValue0, true)) {
                throw new IllegalStateException("Expected theme to define listPreferredItemHeight.");
            }
            this.y = typedValue0.getDimension(context0.getResources().getDisplayMetrics());
            return this.y;
        }
        return this.y;
    }

    public final int h(int v, int v1, int v2, boolean z) {
        int v13;
        int v4;
        int v3;
        if(v2 == 1) {
            this.startNestedScroll(2, 1);
        }
        boolean z1 = this.dispatchNestedPreScroll(0, v, this.s, this.r, v2);
        int[] arr_v = this.s;
        int[] arr_v1 = this.r;
        if(z1) {
            v3 = v - arr_v[1];
            v4 = arr_v1[1];
        }
        else {
            v3 = v;
            v4 = 0;
        }
        int v5 = this.getScrollY();
        int v6 = this.getScrollRange();
        int v7 = this.getOverScrollMode();
        boolean z2 = (v7 == 0 || v7 == 1 && this.getScrollRange() > 0) && !z;
        int v8 = !this.f(v3, 0, v5, v6) || this.hasNestedScrollingParent(v2) ? 0 : 1;
        int v9 = this.getScrollY();
        arr_v[1] = 0;
        this.dispatchNestedScroll(0, v9 - v5, 0, v3 - (v9 - v5), this.r, v2, arr_v);
        int v10 = v4 + arr_v1[1];
        int v11 = v3 - arr_v[1];
        int v12 = v5 + v11;
        if(v12 >= 0) {
            if(v12 > v6 && z2) {
                l.onPullDistance(this.mEdgeGlowBottom, ((float)v11) / ((float)this.getHeight()), 1.0f - ((float)v1) / ((float)this.getWidth()));
                if(!this.mEdgeGlowTop.isFinished()) {
                    this.mEdgeGlowTop.onRelease();
                }
            }
        }
        else if(z2) {
            l.onPullDistance(this.mEdgeGlowTop, ((float)(-v11)) / ((float)this.getHeight()), ((float)v1) / ((float)this.getWidth()));
            if(!this.mEdgeGlowBottom.isFinished()) {
                this.mEdgeGlowBottom.onRelease();
            }
        }
        if(!this.mEdgeGlowTop.isFinished() || !this.mEdgeGlowBottom.isFinished()) {
            this.postInvalidateOnAnimation();
            v13 = 0;
        }
        else {
            v13 = v8;
        }
        if(v13 != 0 && v2 == 0) {
            VelocityTracker velocityTracker0 = this.k;
            if(velocityTracker0 != null) {
                velocityTracker0.clear();
            }
        }
        if(v2 == 1) {
            this.stopNestedScroll(1);
            this.mEdgeGlowTop.onRelease();
            this.mEdgeGlowBottom.onRelease();
        }
        return v10;
    }

    @Override  // androidx.core.view.U, android.view.View
    public boolean hasNestedScrollingParent() {
        return this.hasNestedScrollingParent(0);
    }

    @Override  // androidx.core.view.U
    public boolean hasNestedScrollingParent(int v) {
        return this.x.hasNestedScrollingParent(v);
    }

    public final boolean i(EdgeEffect edgeEffect0, int v) {
        if(v > 0) {
            return true;
        }
        float f = l.getDistance(edgeEffect0) * ((float)this.getHeight());
        return ((float)(Math.exp(((double)NestedScrollView.B) / (((double)NestedScrollView.B) - 1.0) * Math.log(((float)Math.abs(-v)) * 0.35f / (this.b * 0.015f))) * ((double)(this.b * 0.015f)))) < f;
    }

    public boolean isFillViewport() {
        return this.l;
    }

    @Override  // androidx.core.view.U, android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.x.isNestedScrollingEnabled();
    }

    public boolean isSmoothScrollingEnabled() {
        return this.m;
    }

    public final void j(int v, int v1, int v2, boolean z) {
        if(this.getChildCount() == 0) {
            return;
        }
        if(Long.compare(AnimationUtils.currentAnimationTimeMillis() - this.c, 0xFAL) > 0) {
            View view0 = this.getChildAt(0);
            FrameLayout.LayoutParams frameLayout$LayoutParams0 = (FrameLayout.LayoutParams)view0.getLayoutParams();
            int v3 = view0.getHeight() + frameLayout$LayoutParams0.topMargin + frameLayout$LayoutParams0.bottomMargin;
            int v4 = this.getHeight();
            int v5 = this.getPaddingTop();
            int v6 = this.getPaddingBottom();
            int v7 = this.getScrollY();
            int v8 = this.getScrollX();
            this.e.startScroll(v8, v7, 0, Math.max(0, Math.min(v1 + v7, Math.max(0, v3 - (v4 - v5 - v6)))) - v7, v2);
            if(z) {
                this.startNestedScroll(2, 1);
            }
            else {
                this.stopNestedScroll(1);
            }
            this.u = this.getScrollY();
            this.postInvalidateOnAnimation();
        }
        else {
            if(!this.e.isFinished()) {
                this.e.abortAnimation();
                this.stopNestedScroll(1);
            }
            this.scrollBy(v, v1);
        }
        this.c = AnimationUtils.currentAnimationTimeMillis();
    }

    public final boolean k(MotionEvent motionEvent0) {
        boolean z;
        if(Float.compare(l.getDistance(this.mEdgeGlowTop), 0.0f) == 0) {
            z = false;
        }
        else {
            l.onPullDistance(this.mEdgeGlowTop, 0.0f, motionEvent0.getX() / ((float)this.getWidth()));
            z = true;
        }
        if(l.getDistance(this.mEdgeGlowBottom) != 0.0f) {
            l.onPullDistance(this.mEdgeGlowBottom, 0.0f, 1.0f - motionEvent0.getX() / ((float)this.getWidth()));
            return true;
        }
        return z;
    }

    @Override  // android.view.ViewGroup
    public final void measureChild(View view0, int v, int v1) {
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = view0.getLayoutParams();
        int v2 = this.getPaddingLeft();
        view0.measure(ViewGroup.getChildMeasureSpec(v, this.getPaddingRight() + v2, viewGroup$LayoutParams0.width), 0);
    }

    @Override  // android.view.ViewGroup
    public final void measureChildWithMargins(View view0, int v, int v1, int v2, int v3) {
        ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0 = (ViewGroup.MarginLayoutParams)view0.getLayoutParams();
        int v4 = this.getPaddingLeft();
        view0.measure(ViewGroup.getChildMeasureSpec(v, this.getPaddingRight() + v4 + viewGroup$MarginLayoutParams0.leftMargin + viewGroup$MarginLayoutParams0.rightMargin + v1, viewGroup$MarginLayoutParams0.width), View.MeasureSpec.makeMeasureSpec(viewGroup$MarginLayoutParams0.topMargin + viewGroup$MarginLayoutParams0.bottomMargin, 0));
    }

    @Override  // android.view.ViewGroup
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.h = false;
    }

    @Override  // android.view.View
    public boolean onGenericMotionEvent(MotionEvent motionEvent0) {
        int v1;
        float f;
        int v;
        if(motionEvent0.getAction() == 8 && !this.j) {
            if(S.isFromSource(motionEvent0, 2)) {
                v = 9;
                f = motionEvent0.getAxisValue(9);
                v1 = (int)motionEvent0.getX();
            }
            else if(S.isFromSource(motionEvent0, 0x400000)) {
                float f1 = motionEvent0.getAxisValue(26);
                v1 = this.getWidth() / 2;
                v = 26;
                f = f1;
            }
            else {
                v = 0;
                v1 = 0;
                f = 0.0f;
            }
            if(f != 0.0f) {
                this.h(-((int)(this.getVerticalScrollFactorCompat() * f)), v1, 1, S.isFromSource(motionEvent0, 0x2002));
                if(v != 0) {
                    this.A.onMotionEvent(motionEvent0, v);
                }
                return true;
            }
        }
        return false;
    }

    @Override  // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent0) {
        int v = motionEvent0.getAction();
        boolean z = true;
        if(v == 2 && this.j) {
            return true;
        }
        if((v & 0xFF) == 0) {
            int v7 = (int)motionEvent0.getY();
            int v8 = (int)motionEvent0.getX();
            if(this.getChildCount() > 0) {
                int v9 = this.getScrollY();
                View view0 = this.getChildAt(0);
                if(v7 >= view0.getTop() - v9 && v7 < view0.getBottom() - v9 && v8 >= view0.getLeft() && v8 < view0.getRight()) {
                    this.f = v7;
                    this.q = motionEvent0.getPointerId(0);
                    VelocityTracker velocityTracker1 = this.k;
                    if(velocityTracker1 == null) {
                        this.k = VelocityTracker.obtain();
                    }
                    else {
                        velocityTracker1.clear();
                    }
                    this.k.addMovement(motionEvent0);
                    this.e.computeScrollOffset();
                    if(!this.k(motionEvent0) && this.e.isFinished()) {
                        z = false;
                    }
                    this.j = z;
                    this.startNestedScroll(2, 0);
                    return this.j;
                }
            }
            if(!this.k(motionEvent0) && this.e.isFinished()) {
                z = false;
            }
            this.j = z;
            VelocityTracker velocityTracker2 = this.k;
            if(velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.k = null;
            }
        }
        else {
            switch(v & 0xFF) {
                case 1: {
                    goto label_8;
                }
                case 2: {
                    goto label_23;
                }
            }
            switch(v & 0xFF) {
                case 3: {
                label_8:
                    this.j = false;
                    this.q = -1;
                    VelocityTracker velocityTracker0 = this.k;
                    if(velocityTracker0 != null) {
                        velocityTracker0.recycle();
                        this.k = null;
                    }
                    int v1 = this.getScrollX();
                    int v2 = this.getScrollY();
                    int v3 = this.getScrollRange();
                    if(this.e.springBack(v1, v2, 0, 0, 0, v3)) {
                        this.postInvalidateOnAnimation();
                    }
                    this.stopNestedScroll(0);
                    return this.j;
                }
                case 6: {
                    this.e(motionEvent0);
                    return this.j;
                }
                default: {
                    return this.j;
                }
            }
        label_23:
            int v4 = this.q;
            if(v4 != -1) {
                int v5 = motionEvent0.findPointerIndex(v4);
                if(v5 == -1) {
                    Log.e("NestedScrollView", "Invalid pointerId=" + v4 + " in onInterceptTouchEvent");
                    return this.j;
                }
                int v6 = (int)motionEvent0.getY(v5);
                if(Math.abs(v6 - this.f) > this.n && (2 & this.getNestedScrollAxes()) == 0) {
                    this.j = true;
                    this.f = v6;
                    if(this.k == null) {
                        this.k = VelocityTracker.obtain();
                    }
                    this.k.addMovement(motionEvent0);
                    this.t = 0;
                    ViewParent viewParent0 = this.getParent();
                    if(viewParent0 != null) {
                        viewParent0.requestDisallowInterceptTouchEvent(true);
                        return this.j;
                    }
                }
            }
        }
        return this.j;
    }

    @Override  // android.widget.FrameLayout
    public final void onLayout(boolean z, int v, int v1, int v2, int v3) {
        int v6;
        super.onLayout(z, v, v1, v2, v3);
        int v4 = 0;
        this.g = false;
        if(this.i != null && NestedScrollView.b(this.i, this)) {
            View view0 = this.i;
            view0.getDrawingRect(this.d);
            this.offsetDescendantRectToMyCoords(view0, this.d);
            int v5 = this.a(this.d);
            if(v5 != 0) {
                this.scrollBy(0, v5);
            }
        }
        this.i = null;
        if(!this.h) {
            if(this.v != null) {
                this.scrollTo(this.getScrollX(), this.v.scrollPosition);
                this.v = null;
            }
            if(this.getChildCount() > 0) {
                View view1 = this.getChildAt(0);
                FrameLayout.LayoutParams frameLayout$LayoutParams0 = (FrameLayout.LayoutParams)view1.getLayoutParams();
                v6 = view1.getMeasuredHeight() + frameLayout$LayoutParams0.topMargin + frameLayout$LayoutParams0.bottomMargin;
            }
            else {
                v6 = 0;
            }
            int v7 = v3 - v1 - this.getPaddingTop() - this.getPaddingBottom();
            int v8 = this.getScrollY();
            if(v7 < v6 && v8 >= 0) {
                v4 = v7 + v8 <= v6 ? v8 : v6 - v7;
            }
            if(v4 != v8) {
                this.scrollTo(this.getScrollX(), v4);
            }
        }
        this.scrollTo(this.getScrollX(), this.getScrollY());
        this.h = true;
    }

    @Override  // android.widget.FrameLayout
    public final void onMeasure(int v, int v1) {
        super.onMeasure(v, v1);
        if(!this.l) {
            return;
        }
        if(View.MeasureSpec.getMode(v1) == 0) {
            return;
        }
        if(this.getChildCount() > 0) {
            View view0 = this.getChildAt(0);
            FrameLayout.LayoutParams frameLayout$LayoutParams0 = (FrameLayout.LayoutParams)view0.getLayoutParams();
            int v2 = view0.getMeasuredHeight();
            int v3 = this.getMeasuredHeight() - this.getPaddingTop() - this.getPaddingBottom() - frameLayout$LayoutParams0.topMargin - frameLayout$LayoutParams0.bottomMargin;
            if(v2 < v3) {
                int v4 = this.getPaddingLeft();
                view0.measure(ViewGroup.getChildMeasureSpec(v, this.getPaddingRight() + v4 + frameLayout$LayoutParams0.leftMargin + frameLayout$LayoutParams0.rightMargin, frameLayout$LayoutParams0.width), View.MeasureSpec.makeMeasureSpec(v3, 0x40000000));
            }
        }
    }

    @Override  // androidx.core.view.Y, android.view.ViewGroup
    public boolean onNestedFling(View view0, float f, float f1, boolean z) {
        if(!z) {
            this.dispatchNestedFling(0.0f, f1, true);
            this.fling(((int)f1));
            return true;
        }
        return false;
    }

    @Override  // androidx.core.view.Y, android.view.ViewGroup
    public boolean onNestedPreFling(View view0, float f, float f1) {
        return this.dispatchNestedPreFling(f, f1);
    }

    @Override  // androidx.core.view.Y, android.view.ViewGroup
    public void onNestedPreScroll(View view0, int v, int v1, int[] arr_v) {
        this.onNestedPreScroll(view0, v, v1, arr_v, 0);
    }

    @Override  // androidx.core.view.Y
    public void onNestedPreScroll(View view0, int v, int v1, int[] arr_v, int v2) {
        this.dispatchNestedPreScroll(v, v1, arr_v, null, v2);
    }

    @Override  // androidx.core.view.Y, android.view.ViewGroup
    public void onNestedScroll(View view0, int v, int v1, int v2, int v3) {
        this.d(v3, 0, null);
    }

    @Override  // androidx.core.view.Y
    public void onNestedScroll(View view0, int v, int v1, int v2, int v3, int v4) {
        this.d(v3, v4, null);
    }

    @Override  // androidx.core.view.Y
    public void onNestedScroll(View view0, int v, int v1, int v2, int v3, int v4, int[] arr_v) {
        this.d(v3, v4, arr_v);
    }

    @Override  // androidx.core.view.Y, android.view.ViewGroup
    public void onNestedScrollAccepted(View view0, View view1, int v) {
        this.onNestedScrollAccepted(view0, view1, v, 0);
    }

    @Override  // androidx.core.view.Y
    public void onNestedScrollAccepted(View view0, View view1, int v, int v1) {
        this.w.onNestedScrollAccepted(view0, view1, v, v1);
        this.startNestedScroll(2, v1);
    }

    @Override  // android.view.View
    public final void onOverScrolled(int v, int v1, boolean z, boolean z1) {
        super.scrollTo(v, v1);
    }

    @Override  // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int v, Rect rect0) {
        switch(v) {
            case 1: {
                v = 33;
                break;
            }
            case 2: {
                v = 130;
            }
        }
        View view0 = rect0 == null ? FocusFinder.getInstance().findNextFocus(this, null, v) : FocusFinder.getInstance().findNextFocusFromRect(this, rect0, v);
        if(view0 == null) {
            return false;
        }
        return this.c(view0, 0, this.getHeight()) ? view0.requestFocus(v, rect0) : false;
    }

    @Override  // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable0) {
        if(!(parcelable0 instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable0);
            return;
        }
        super.onRestoreInstanceState(((SavedState)parcelable0).getSuperState());
        this.v = (SavedState)parcelable0;
        this.requestLayout();
    }

    @Override  // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable parcelable0 = new SavedState(super.onSaveInstanceState());  // 初始化器: Landroid/view/View$BaseSavedState;-><init>(Landroid/os/Parcelable;)V
        parcelable0.scrollPosition = this.getScrollY();
        return parcelable0;
    }

    @Override  // android.view.View
    public final void onScrollChanged(int v, int v1, int v2, int v3) {
        super.onScrollChanged(v, v1, v2, v3);
        t t0 = this.z;
        if(t0 != null) {
            t0.onScrollChange(this, v, v1, v2, v3);
        }
    }

    @Override  // android.view.View
    public final void onSizeChanged(int v, int v1, int v2, int v3) {
        super.onSizeChanged(v, v1, v2, v3);
        View view0 = this.findFocus();
        if(view0 != null && this != view0 && this.c(view0, 0, v3)) {
            view0.getDrawingRect(this.d);
            this.offsetDescendantRectToMyCoords(view0, this.d);
            int v4 = this.a(this.d);
            if(v4 != 0) {
                if(this.m) {
                    this.smoothScrollBy(0, v4);
                    return;
                }
                this.scrollBy(0, v4);
            }
        }
    }

    @Override  // androidx.core.view.Y, android.view.ViewGroup
    public boolean onStartNestedScroll(View view0, View view1, int v) {
        return this.onStartNestedScroll(view0, view1, v, 0);
    }

    @Override  // androidx.core.view.Y
    public boolean onStartNestedScroll(View view0, View view1, int v, int v1) {
        return (v & 2) != 0;
    }

    @Override  // androidx.core.view.Y, android.view.ViewGroup
    public void onStopNestedScroll(View view0) {
        this.onStopNestedScroll(view0, 0);
    }

    @Override  // androidx.core.view.Y
    public void onStopNestedScroll(View view0, int v) {
        this.w.onStopNestedScroll(view0, v);
        this.stopNestedScroll(v);
    }

    @Override  // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent0) {
        float f3;
        if(this.k == null) {
            this.k = VelocityTracker.obtain();
        }
        int v = motionEvent0.getActionMasked();
        if(v == 0) {
            this.t = 0;
        }
        MotionEvent motionEvent1 = MotionEvent.obtain(motionEvent0);
        float f = 0.0f;
        motionEvent1.offsetLocation(0.0f, ((float)this.t));
        if(v == 0) {
            if(this.getChildCount() == 0) {
                return false;
            }
            if(this.j) {
                ViewParent viewParent1 = this.getParent();
                if(viewParent1 != null) {
                    viewParent1.requestDisallowInterceptTouchEvent(true);
                }
            }
            if(!this.e.isFinished()) {
                this.e.abortAnimation();
                this.stopNestedScroll(1);
            }
            int v15 = (int)motionEvent0.getY();
            int v16 = motionEvent0.getPointerId(0);
            this.f = v15;
            this.q = v16;
            this.startNestedScroll(2, 0);
        }
        else {
            switch(v) {
                case 1: {
                    VelocityTracker velocityTracker0 = this.k;
                    velocityTracker0.computeCurrentVelocity(1000, ((float)this.p));
                    int v1 = (int)velocityTracker0.getYVelocity(this.q);
                    if(Math.abs(v1) < this.o) {
                        int v2 = this.getScrollX();
                        int v3 = this.getScrollY();
                        int v4 = this.getScrollRange();
                        if(this.e.springBack(v2, v3, 0, 0, 0, v4)) {
                            this.postInvalidateOnAnimation();
                        }
                    }
                    else if(l.getDistance(this.mEdgeGlowTop) == 0.0f) {
                        if(l.getDistance(this.mEdgeGlowBottom) == 0.0f) {
                            if(!this.dispatchNestedPreFling(0.0f, ((float)(-v1)))) {
                                this.dispatchNestedFling(0.0f, ((float)(-v1)), true);
                                this.fling(-v1);
                            }
                        }
                        else if(this.i(this.mEdgeGlowBottom, -v1)) {
                            this.mEdgeGlowBottom.onAbsorb(-v1);
                        }
                        else {
                            this.fling(-v1);
                        }
                    }
                    else if(this.i(this.mEdgeGlowTop, v1)) {
                        this.mEdgeGlowTop.onAbsorb(v1);
                    }
                    else {
                        this.fling(-v1);
                    }
                    this.q = -1;
                    this.j = false;
                    VelocityTracker velocityTracker1 = this.k;
                    if(velocityTracker1 != null) {
                        velocityTracker1.recycle();
                        this.k = null;
                    }
                    this.stopNestedScroll(0);
                    this.mEdgeGlowTop.onRelease();
                    this.mEdgeGlowBottom.onRelease();
                    break;
                }
                case 2: {
                    int v5 = motionEvent0.findPointerIndex(this.q);
                    if(v5 == -1) {
                        Log.e("NestedScrollView", "Invalid pointerId=" + this.q + " in onTouchEvent");
                    }
                    else {
                        int v6 = (int)motionEvent0.getY(v5);
                        int v7 = this.f - v6;
                        float f1 = motionEvent0.getX(v5) / ((float)this.getWidth());
                        float f2 = ((float)v7) / ((float)this.getHeight());
                        if(l.getDistance(this.mEdgeGlowTop) != 0.0f) {
                            f3 = -l.onPullDistance(this.mEdgeGlowTop, -f2, f1);
                            if(l.getDistance(this.mEdgeGlowTop) == 0.0f) {
                                this.mEdgeGlowTop.onRelease();
                            }
                            f = f3;
                        }
                        else if(l.getDistance(this.mEdgeGlowBottom) != 0.0f) {
                            f3 = l.onPullDistance(this.mEdgeGlowBottom, f2, 1.0f - f1);
                            if(l.getDistance(this.mEdgeGlowBottom) == 0.0f) {
                                this.mEdgeGlowBottom.onRelease();
                            }
                            f = f3;
                        }
                        int v8 = Math.round(f * ((float)this.getHeight()));
                        if(v8 != 0) {
                            this.invalidate();
                        }
                        int v9 = v7 - v8;
                        if(!this.j && Math.abs(v9) > this.n) {
                            ViewParent viewParent0 = this.getParent();
                            if(viewParent0 != null) {
                                viewParent0.requestDisallowInterceptTouchEvent(true);
                            }
                            this.j = true;
                            v9 = v9 <= 0 ? v9 + this.n : v9 - this.n;
                        }
                        if(this.j) {
                            int v10 = this.h(v9, ((int)motionEvent0.getX(v5)), 0, false);
                            this.f = v6 - v10;
                            this.t += v10;
                        }
                    }
                    break;
                }
                case 3: {
                    if(this.j && this.getChildCount() > 0) {
                        int v11 = this.getScrollX();
                        int v12 = this.getScrollY();
                        int v13 = this.getScrollRange();
                        if(this.e.springBack(v11, v12, 0, 0, 0, v13)) {
                            this.postInvalidateOnAnimation();
                        }
                    }
                    this.q = -1;
                    this.j = false;
                    VelocityTracker velocityTracker2 = this.k;
                    if(velocityTracker2 != null) {
                        velocityTracker2.recycle();
                        this.k = null;
                    }
                    this.stopNestedScroll(0);
                    this.mEdgeGlowTop.onRelease();
                    this.mEdgeGlowBottom.onRelease();
                    break;
                }
                case 5: {
                    int v14 = motionEvent0.getActionIndex();
                    this.f = (int)motionEvent0.getY(v14);
                    this.q = motionEvent0.getPointerId(v14);
                    break;
                }
                case 6: {
                    this.e(motionEvent0);
                    this.f = (int)motionEvent0.getY(motionEvent0.findPointerIndex(this.q));
                }
            }
        }
        VelocityTracker velocityTracker3 = this.k;
        if(velocityTracker3 != null) {
            velocityTracker3.addMovement(motionEvent1);
        }
        motionEvent1.recycle();
        return true;
    }

    public boolean pageScroll(int v) {
        int v1 = this.getHeight();
        Rect rect0 = this.d;
        if(v == 130) {
            rect0.top = this.getScrollY() + v1;
            int v2 = this.getChildCount();
            if(v2 > 0) {
                View view0 = this.getChildAt(v2 - 1);
                FrameLayout.LayoutParams frameLayout$LayoutParams0 = (FrameLayout.LayoutParams)view0.getLayoutParams();
                int v3 = view0.getBottom() + frameLayout$LayoutParams0.bottomMargin;
                int v4 = this.getPaddingBottom() + v3;
                if(rect0.top + v1 > v4) {
                    rect0.top = v4 - v1;
                }
            }
        }
        else {
            rect0.top = this.getScrollY() - v1;
            if(rect0.top < 0) {
                rect0.top = 0;
            }
        }
        int v5 = v1 + rect0.top;
        rect0.bottom = v5;
        return this.g(v, rect0.top, v5);
    }

    @Override  // android.view.ViewGroup
    public void requestChildFocus(View view0, View view1) {
        if(this.g) {
            this.i = view1;
        }
        else {
            view1.getDrawingRect(this.d);
            this.offsetDescendantRectToMyCoords(view1, this.d);
            int v = this.a(this.d);
            if(v != 0) {
                this.scrollBy(0, v);
            }
        }
        super.requestChildFocus(view0, view1);
    }

    @Override  // android.view.ViewGroup
    public boolean requestChildRectangleOnScreen(View view0, Rect rect0, boolean z) {
        rect0.offset(view0.getLeft() - view0.getScrollX(), view0.getTop() - view0.getScrollY());
        int v = this.a(rect0);
        if(v != 0) {
            if(z) {
                this.scrollBy(0, v);
                return true;
            }
            this.smoothScrollBy(0, v);
        }
        return v != 0;
    }

    @Override  // android.view.ViewGroup
    public void requestDisallowInterceptTouchEvent(boolean z) {
        if(z) {
            VelocityTracker velocityTracker0 = this.k;
            if(velocityTracker0 != null) {
                velocityTracker0.recycle();
                this.k = null;
            }
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override  // android.view.View, android.view.ViewParent
    public void requestLayout() {
        this.g = true;
        super.requestLayout();
    }

    @Override  // android.view.View
    public void scrollTo(int v, int v1) {
        if(this.getChildCount() > 0) {
            View view0 = this.getChildAt(0);
            FrameLayout.LayoutParams frameLayout$LayoutParams0 = (FrameLayout.LayoutParams)view0.getLayoutParams();
            int v2 = this.getWidth() - this.getPaddingLeft() - this.getPaddingRight();
            int v3 = view0.getWidth() + frameLayout$LayoutParams0.leftMargin + frameLayout$LayoutParams0.rightMargin;
            int v4 = this.getHeight() - this.getPaddingTop() - this.getPaddingBottom();
            int v5 = view0.getHeight() + frameLayout$LayoutParams0.topMargin + frameLayout$LayoutParams0.bottomMargin;
            if(v2 >= v3 || v < 0) {
                v = 0;
            }
            else if(v2 + v > v3) {
                v = v3 - v2;
            }
            if(v4 >= v5 || v1 < 0) {
                v1 = 0;
            }
            else if(v4 + v1 > v5) {
                v1 = v5 - v4;
            }
            if(v != this.getScrollX() || v1 != this.getScrollY()) {
                super.scrollTo(v, v1);
            }
        }
    }

    public void setFillViewport(boolean z) {
        if(z != this.l) {
            this.l = z;
            this.requestLayout();
        }
    }

    @Override  // androidx.core.view.U, android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        this.x.setNestedScrollingEnabled(z);
    }

    public void setOnScrollChangeListener(t t0) {
        this.z = t0;
    }

    public void setSmoothScrollingEnabled(boolean z) {
        this.m = z;
    }

    @Override  // android.widget.FrameLayout
    public boolean shouldDelayChildPressedState() {
        return true;
    }

    public final void smoothScrollBy(int v, int v1) {
        this.j(v, v1, 0xFA, false);
    }

    public final void smoothScrollBy(int v, int v1, int v2) {
        this.j(v, v1, v2, false);
    }

    public final void smoothScrollTo(int v, int v1) {
        this.j(v - this.getScrollX(), v1 - this.getScrollY(), 0xFA, false);
    }

    public final void smoothScrollTo(int v, int v1, int v2) {
        this.j(v - this.getScrollX(), v1 - this.getScrollY(), v2, false);
    }

    @Override  // androidx.core.view.U, android.view.View
    public boolean startNestedScroll(int v) {
        return this.startNestedScroll(v, 0);
    }

    @Override  // androidx.core.view.U
    public boolean startNestedScroll(int v, int v1) {
        return this.x.startNestedScroll(v, v1);
    }

    @Override  // androidx.core.view.U, android.view.View
    public void stopNestedScroll() {
        this.stopNestedScroll(0);
    }

    @Override  // androidx.core.view.U
    public void stopNestedScroll(int v) {
        this.x.stopNestedScroll(v);
    }
}

