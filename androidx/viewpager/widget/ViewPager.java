package androidx.viewpager.widget;

import B.e;
import L1.b;
import L1.c;
import L1.d;
import L1.f;
import L1.g;
import L1.h;
import L1.i;
import L1.j;
import L1.k;
import L1.l;
import L1.m;
import L1.o;
import android.content.Context;
import android.content.res.Resources.NotFoundException;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SoundEffectConstants;
import android.view.VelocityTracker;
import android.view.View.MeasureSpec;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.widget.EdgeEffect;
import android.widget.Scroller;
import androidx.core.view.G0;
import androidx.customview.view.AbsSavedState;
import java.util.ArrayList;
import java.util.Collections;

public class ViewPager extends ViewGroup {
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator CREATOR;
        public int c;
        public Parcelable d;
        public final ClassLoader e;

        static {
            SavedState.CREATOR = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
        }

        public SavedState(Parcel parcel0, ClassLoader classLoader0) {
            super(parcel0, classLoader0);
            if(classLoader0 == null) {
                classLoader0 = this.getClass().getClassLoader();
            }
            this.c = parcel0.readInt();
            this.d = parcel0.readParcelable(classLoader0);
            this.e = classLoader0;
        }

        public SavedState(Parcelable parcelable0) {
            super(parcelable0);
        }

        @Override
        public String toString() {
            StringBuilder stringBuilder0 = new StringBuilder("FragmentPager.SavedState{");
            stringBuilder0.append(Integer.toHexString(System.identityHashCode(this)));
            stringBuilder0.append(" position=");
            return e.l(this.c, "}", stringBuilder0);
        }

        @Override  // androidx.customview.view.AbsSavedState
        public void writeToParcel(Parcel parcel0, int v) {
            super.writeToParcel(parcel0, v);
            parcel0.writeInt(this.c);
            parcel0.writeParcelable(this.d, v);
        }
    }

    public int A;
    public int B;
    public int C;
    public float D;
    public float E;
    public float F;
    public float G;
    public int H;
    public VelocityTracker I;
    public int J;
    public int K;
    public int L;
    public int M;
    public boolean N;
    public long O;
    public EdgeEffect P;
    public EdgeEffect Q;
    public boolean R;
    public boolean S;
    public static final int SCROLL_STATE_DRAGGING = 1;
    public static final int SCROLL_STATE_IDLE = 0;
    public static final int SCROLL_STATE_SETTLING = 2;
    public int T;
    public ArrayList U;
    public k V;
    public ArrayList W;
    public int a0;
    public int b;
    public ArrayList b0;
    public final ArrayList c;
    public final d c0;
    public final g d;
    public int d0;
    public final Rect e;
    public static final int[] e0;
    public L1.a f;
    public static final b f0;
    public int g;
    public static final c g0;
    public int h;
    public static final o h0;
    public Parcelable i;
    public ClassLoader j;
    public Scroller k;
    public boolean l;
    public m m;
    public int n;
    public Drawable o;
    public int p;
    public int q;
    public float r;
    public float s;
    public int t;
    public boolean u;
    public boolean v;
    public boolean w;
    public int x;
    public boolean y;
    public boolean z;

    static {
        ViewPager.e0 = new int[]{0x10100B3};
        ViewPager.f0 = new b();  // 初始化器: Ljava/lang/Object;-><init>()V
        ViewPager.g0 = new c();  // 初始化器: Ljava/lang/Object;-><init>()V
        ViewPager.h0 = new o();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public ViewPager(Context context0) {
        super(context0);
        this.c = new ArrayList();
        this.d = new g();  // 初始化器: Ljava/lang/Object;-><init>()V
        this.e = new Rect();
        this.h = -1;
        this.i = null;
        this.j = null;
        this.r = -3.402823E+38f;
        this.s = 3.402823E+38f;
        this.x = 1;
        this.H = -1;
        this.R = true;
        this.c0 = new d(this);
        this.d0 = 0;
        this.k();
    }

    public ViewPager(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.c = new ArrayList();
        this.d = new g();  // 初始化器: Ljava/lang/Object;-><init>()V
        this.e = new Rect();
        this.h = -1;
        this.i = null;
        this.j = null;
        this.r = -3.402823E+38f;
        this.s = 3.402823E+38f;
        this.x = 1;
        this.H = -1;
        this.R = true;
        this.c0 = new d(this);
        this.d0 = 0;
        this.k();
    }

    public final g a(int v, int v1) {
        g g0 = new g();  // 初始化器: Ljava/lang/Object;-><init>()V
        g0.b = v;
        g0.a = this.f.instantiateItem(this, v);
        g0.d = 1.0f;
        ArrayList arrayList0 = this.c;
        if(v1 >= 0 && v1 < arrayList0.size()) {
            arrayList0.add(v1, g0);
            return g0;
        }
        arrayList0.add(g0);
        return g0;
    }

    @Override  // android.view.ViewGroup
    public void addFocusables(ArrayList arrayList0, int v, int v1) {
        int v2 = arrayList0.size();
        int v3 = this.getDescendantFocusability();
        if(v3 != 0x60000) {
            for(int v4 = 0; v4 < this.getChildCount(); ++v4) {
                View view0 = this.getChildAt(v4);
                if(view0.getVisibility() == 0) {
                    g g0 = this.h(view0);
                    if(g0 != null && g0.b == this.g) {
                        view0.addFocusables(arrayList0, v, v1);
                    }
                }
            }
        }
        if(v3 == 0x40000 && v2 != arrayList0.size() || !this.isFocusable()) {
            return;
        }
        if((v1 & 1) == 1 && this.isInTouchMode() && !this.isFocusableInTouchMode()) {
            return;
        }
        arrayList0.add(this);
    }

    public void addOnAdapterChangeListener(j j0) {
        if(this.W == null) {
            this.W = new ArrayList();
        }
        this.W.add(j0);
    }

    public void addOnPageChangeListener(k k0) {
        if(this.U == null) {
            this.U = new ArrayList();
        }
        this.U.add(k0);
    }

    @Override  // android.view.ViewGroup
    public void addTouchables(ArrayList arrayList0) {
        for(int v = 0; v < this.getChildCount(); ++v) {
            View view0 = this.getChildAt(v);
            if(view0.getVisibility() == 0) {
                g g0 = this.h(view0);
                if(g0 != null && g0.b == this.g) {
                    view0.addTouchables(arrayList0);
                }
            }
        }
    }

    @Override  // android.view.ViewGroup
    public void addView(View view0, int v, ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        if(!this.checkLayoutParams(viewGroup$LayoutParams0)) {
            viewGroup$LayoutParams0 = new h();
        }
        int v1 = ((h)viewGroup$LayoutParams0).isDecor | view0.getClass().getAnnotation(f.class) != null;
        ((h)viewGroup$LayoutParams0).isDecor = v1;
        if(this.u) {
            if(v1 != 0) {
                throw new IllegalStateException("Cannot add pager decor view during layout");
            }
            ((h)viewGroup$LayoutParams0).b = true;
            this.addViewInLayout(view0, v, viewGroup$LayoutParams0);
            return;
        }
        super.addView(view0, v, viewGroup$LayoutParams0);
    }

    public boolean arrowScroll(int v) {
        View view0 = this.findFocus();
        if(view0 == this) {
            view0 = null;
        }
        else if(view0 != null) {
            ViewParent viewParent0 = view0.getParent();
            while(viewParent0 instanceof ViewGroup) {
                if(viewParent0 == this) {
                    goto label_20;
                }
                viewParent0 = viewParent0.getParent();
            }
            StringBuilder stringBuilder0 = new StringBuilder();
            stringBuilder0.append(view0.getClass().getSimpleName());
            for(ViewParent viewParent1 = view0.getParent(); viewParent1 instanceof ViewGroup; viewParent1 = viewParent1.getParent()) {
                stringBuilder0.append(" => ");
                stringBuilder0.append(viewParent1.getClass().getSimpleName());
            }
            Log.e("ViewPager", "arrowScroll tried to find focus based on non-child current focused view " + stringBuilder0.toString());
            view0 = null;
        }
    label_20:
        View view1 = FocusFinder.getInstance().findNextFocus(this, view0, v);
        boolean z = false;
        if(view1 != null && view1 != view0) {
            Rect rect0 = this.e;
            if(v != 17) {
                if(v == 66) {
                    z = view0 == null || this.g(view1, rect0).left > this.g(view0, rect0).left ? view1.requestFocus() : this.n();
                }
            }
            else if(view0 != null && this.g(view1, rect0).left >= this.g(view0, rect0).left) {
                int v1 = this.g;
                if(v1 > 0) {
                    this.setCurrentItem(v1 - 1, true);
                    z = true;
                }
            }
            else {
                z = view1.requestFocus();
            }
        }
        else if(v == 1 || v == 17) {
            int v2 = this.g;
            if(v2 > 0) {
                this.setCurrentItem(v2 - 1, true);
                z = true;
            }
        }
        else if(v == 2 || v == 66) {
            z = this.n();
        }
        if(z) {
            this.playSoundEffect(SoundEffectConstants.getContantForFocusDirection(v));
        }
        return z;
    }

    public static boolean b(int v, int v1, int v2, View view0, boolean z) {
        if(view0 instanceof ViewGroup) {
            int v3 = view0.getScrollX();
            int v4 = view0.getScrollY();
            for(int v5 = ((ViewGroup)view0).getChildCount() - 1; v5 >= 0; --v5) {
                View view1 = ((ViewGroup)view0).getChildAt(v5);
                int v6 = v1 + v3;
                if(v6 >= view1.getLeft() && v6 < view1.getRight()) {
                    int v7 = v2 + v4;
                    if(v7 >= view1.getTop() && v7 < view1.getBottom() && ViewPager.b(v, v6 - view1.getLeft(), v7 - view1.getTop(), view1, true)) {
                        return true;
                    }
                }
            }
        }
        return z && view0.canScrollHorizontally(-v);
    }

    public boolean beginFakeDrag() {
        if(this.y) {
            return false;
        }
        this.N = true;
        this.setScrollState(1);
        this.D = 0.0f;
        this.F = 0.0f;
        VelocityTracker velocityTracker0 = this.I;
        if(velocityTracker0 == null) {
            this.I = VelocityTracker.obtain();
        }
        else {
            velocityTracker0.clear();
        }
        long v = SystemClock.uptimeMillis();
        MotionEvent motionEvent0 = MotionEvent.obtain(v, v, 0, 0.0f, 0.0f, 0);
        this.I.addMovement(motionEvent0);
        motionEvent0.recycle();
        this.O = v;
        return true;
    }

    public final void c(boolean z) {
        boolean z1 = this.d0 == 2;
        if(z1) {
            this.setScrollingCacheEnabled(false);
            if(!this.k.isFinished()) {
                this.k.abortAnimation();
                int v = this.getScrollX();
                int v1 = this.getScrollY();
                int v2 = this.k.getCurrX();
                int v3 = this.k.getCurrY();
                if(v != v2 || v1 != v3) {
                    this.scrollTo(v2, v3);
                    if(v2 != v) {
                        this.o(v2);
                    }
                }
            }
        }
        this.w = false;
        for(int v4 = 0; true; ++v4) {
            ArrayList arrayList0 = this.c;
            if(v4 >= arrayList0.size()) {
                break;
            }
            g g0 = (g)arrayList0.get(v4);
            if(g0.c) {
                g0.c = false;
                z1 = true;
            }
        }
        if(z1) {
            d d0 = this.c0;
            if(z) {
                G0.postOnAnimation(this, d0);
                return;
            }
            d0.run();
        }
    }

    @Override  // android.view.View
    public boolean canScrollHorizontally(int v) {
        if(this.f == null) {
            return false;
        }
        int v1 = this.getClientWidth();
        int v2 = this.getScrollX();
        return v >= 0 ? v > 0 && v2 < ((int)(((float)v1) * this.s)) : v2 > ((int)(((float)v1) * this.r));
    }

    // 去混淆评级： 低(20)
    @Override  // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        return viewGroup$LayoutParams0 instanceof h && super.checkLayoutParams(viewGroup$LayoutParams0);
    }

    public void clearOnPageChangeListeners() {
        ArrayList arrayList0 = this.U;
        if(arrayList0 != null) {
            arrayList0.clear();
        }
    }

    @Override  // android.view.View
    public void computeScroll() {
        this.l = true;
        if(!this.k.isFinished() && this.k.computeScrollOffset()) {
            int v = this.getScrollX();
            int v1 = this.getScrollY();
            int v2 = this.k.getCurrX();
            int v3 = this.k.getCurrY();
            if(v != v2 || v1 != v3) {
                this.scrollTo(v2, v3);
                if(!this.o(v2)) {
                    this.k.abortAnimation();
                    this.scrollTo(0, v3);
                }
            }
            G0.postInvalidateOnAnimation(this);
            return;
        }
        this.c(true);
    }

    public final void d() {
        int v = this.f.getCount();
        this.b = v;
        ArrayList arrayList0 = this.c;
        boolean z = arrayList0.size() < this.x * 2 + 1 && arrayList0.size() < v;
        int v1 = this.g;
        boolean z1 = false;
        for(int v2 = 0; v2 < arrayList0.size(); ++v2) {
            g g0 = (g)arrayList0.get(v2);
            int v3 = this.f.getItemPosition(g0.a);
            if(v3 != -1) {
                if(v3 == -2) {
                    arrayList0.remove(v2);
                    --v2;
                    if(!z1) {
                        this.f.startUpdate(this);
                        z1 = true;
                    }
                    this.f.destroyItem(this, g0.b, g0.a);
                    int v4 = this.g;
                    if(v4 == g0.b) {
                        v1 = Math.max(0, Math.min(v4, v - 1));
                    }
                    z = true;
                }
                else {
                    int v5 = g0.b;
                    if(v5 != v3) {
                        if(v5 == this.g) {
                            v1 = v3;
                        }
                        g0.b = v3;
                        z = true;
                    }
                }
            }
        }
        if(z1) {
            this.f.finishUpdate(this);
        }
        Collections.sort(arrayList0, ViewPager.f0);
        if(z) {
            int v6 = this.getChildCount();
            for(int v7 = 0; v7 < v6; ++v7) {
                h h0 = (h)this.getChildAt(v7).getLayoutParams();
                if(!h0.isDecor) {
                    h0.a = 0.0f;
                }
            }
            this.v(v1, 0, false, true);
            this.requestLayout();
        }
    }

    // 去混淆评级： 低(20)
    @Override  // android.view.ViewGroup
    public boolean dispatchKeyEvent(KeyEvent keyEvent0) {
        return super.dispatchKeyEvent(keyEvent0) || this.executeKeyEvent(keyEvent0);
    }

    @Override  // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent0) {
        if(accessibilityEvent0.getEventType() == 0x1000) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent0);
        }
        int v = this.getChildCount();
        for(int v1 = 0; v1 < v; ++v1) {
            View view0 = this.getChildAt(v1);
            if(view0.getVisibility() == 0) {
                g g0 = this.h(view0);
                if(g0 != null && g0.b == this.g && view0.dispatchPopulateAccessibilityEvent(accessibilityEvent0)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override  // android.view.View
    public void draw(Canvas canvas0) {
        super.draw(canvas0);
        int v = this.getOverScrollMode();
        boolean z = false;
        if(v == 0 || v == 1 && (this.f != null && this.f.getCount() > 1)) {
            if(!this.P.isFinished()) {
                int v1 = canvas0.save();
                int v2 = this.getHeight() - this.getPaddingTop() - this.getPaddingBottom();
                int v3 = this.getWidth();
                canvas0.rotate(270.0f);
                canvas0.translate(((float)(this.getPaddingTop() - v2)), this.r * ((float)v3));
                this.P.setSize(v2, v3);
                z = this.P.draw(canvas0);
                canvas0.restoreToCount(v1);
            }
            if(!this.Q.isFinished()) {
                int v4 = canvas0.save();
                int v5 = this.getWidth();
                int v6 = this.getHeight();
                int v7 = this.getPaddingTop();
                int v8 = this.getPaddingBottom();
                canvas0.rotate(90.0f);
                canvas0.translate(((float)(-this.getPaddingTop())), -(this.s + 1.0f) * ((float)v5));
                this.Q.setSize(v6 - v7 - v8, v5);
                z |= this.Q.draw(canvas0);
                canvas0.restoreToCount(v4);
            }
        }
        else {
            this.P.finish();
            this.Q.finish();
        }
        if(z) {
            G0.postInvalidateOnAnimation(this);
        }
    }

    @Override  // android.view.ViewGroup
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable0 = this.o;
        if(drawable0 != null && drawable0.isStateful()) {
            drawable0.setState(this.getDrawableState());
        }
    }

    public final int e(float f, int v, int v1, int v2) {
        if(Math.abs(v2) <= this.L || Math.abs(v1) <= this.J) {
            v += (int)(f + (v < this.g ? 0.6f : 0.4f));
        }
        else if(v1 <= 0) {
            ++v;
        }
        ArrayList arrayList0 = this.c;
        if(arrayList0.size() > 0) {
            g g0 = (g)arrayList0.get(0);
            int v3 = Math.min(v, ((g)net.daum.android.cafe.widget.errorlayout.d.b(arrayList0, 1)).b);
            return Math.max(g0.b, v3);
        }
        return v;
    }

    public void endFakeDrag() {
        if(!this.N) {
            throw new IllegalStateException("No fake drag in progress. Call beginFakeDrag first.");
        }
        if(this.f != null) {
            VelocityTracker velocityTracker0 = this.I;
            velocityTracker0.computeCurrentVelocity(1000, ((float)this.K));
            int v = (int)velocityTracker0.getXVelocity(this.H);
            this.w = true;
            int v1 = this.getClientWidth();
            int v2 = this.getScrollX();
            g g0 = this.i();
            this.v(this.e((((float)v2) / ((float)v1) - g0.e) / g0.d, g0.b, v, ((int)(this.D - this.F))), v, true, true);
        }
        this.y = false;
        this.z = false;
        VelocityTracker velocityTracker1 = this.I;
        if(velocityTracker1 != null) {
            velocityTracker1.recycle();
            this.I = null;
        }
        this.N = false;
    }

    public boolean executeKeyEvent(KeyEvent keyEvent0) {
        if(keyEvent0.getAction() == 0) {
            switch(keyEvent0.getKeyCode()) {
                case 21: {
                    if(!keyEvent0.hasModifiers(2)) {
                        return this.arrowScroll(17);
                    }
                    int v = this.g;
                    if(v > 0) {
                        this.setCurrentItem(v - 1, true);
                        return true;
                    }
                    break;
                }
                case 22: {
                    return keyEvent0.hasModifiers(2) ? this.n() : this.arrowScroll(66);
                }
                case 61: {
                    if(keyEvent0.hasNoModifiers()) {
                        return this.arrowScroll(2);
                    }
                    return keyEvent0.hasModifiers(1) ? this.arrowScroll(1) : false;
                }
                default: {
                    return false;
                }
            }
        }
        return false;
    }

    public final void f(int v) {
        k k0 = this.V;
        if(k0 != null) {
            k0.onPageSelected(v);
        }
        ArrayList arrayList0 = this.U;
        if(arrayList0 != null) {
            int v1 = arrayList0.size();
            for(int v2 = 0; v2 < v1; ++v2) {
                k k1 = (k)this.U.get(v2);
                if(k1 != null) {
                    k1.onPageSelected(v);
                }
            }
        }
    }

    public void fakeDragBy(float f) {
        if(!this.N) {
            throw new IllegalStateException("No fake drag in progress. Call beginFakeDrag first.");
        }
        if(this.f == null) {
            return;
        }
        this.D += f;
        float f1 = ((float)this.getScrollX()) - f;
        float f2 = (float)this.getClientWidth();
        float f3 = this.r * f2;
        float f4 = this.s * f2;
        g g0 = (g)this.c.get(0);
        g g1 = (g)net.daum.android.cafe.widget.errorlayout.d.b(this.c, 1);
        if(g0.b != 0) {
            f3 = g0.e * f2;
        }
        if(g1.b != this.f.getCount() - 1) {
            f4 = g1.e * f2;
        }
        if(f1 < f3) {
            f1 = f3;
        }
        else if(f1 > f4) {
            f1 = f4;
        }
        this.D = f1 - ((float)(((int)f1))) + this.D;
        this.scrollTo(((int)f1), this.getScrollY());
        this.o(((int)f1));
        long v = SystemClock.uptimeMillis();
        MotionEvent motionEvent0 = MotionEvent.obtain(this.O, v, 2, this.D, 0.0f, 0);
        this.I.addMovement(motionEvent0);
        motionEvent0.recycle();
    }

    public final Rect g(View view0, Rect rect0) {
        if(rect0 == null) {
            rect0 = new Rect();
        }
        if(view0 == null) {
            rect0.set(0, 0, 0, 0);
            return rect0;
        }
        rect0.left = view0.getLeft();
        rect0.right = view0.getRight();
        rect0.top = view0.getTop();
        rect0.bottom = view0.getBottom();
        for(ViewParent viewParent0 = view0.getParent(); viewParent0 instanceof ViewGroup && viewParent0 != this; viewParent0 = ((ViewGroup)viewParent0).getParent()) {
            int v = rect0.left;
            rect0.left = ((ViewGroup)viewParent0).getLeft() + v;
            int v1 = rect0.right;
            rect0.right = ((ViewGroup)viewParent0).getRight() + v1;
            int v2 = rect0.top;
            rect0.top = ((ViewGroup)viewParent0).getTop() + v2;
            int v3 = rect0.bottom;
            rect0.bottom = ((ViewGroup)viewParent0).getBottom() + v3;
        }
        return rect0;
    }

    @Override  // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new h();
    }

    @Override  // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet0) {
        return new h(this.getContext(), attributeSet0);
    }

    @Override  // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        return new h();
    }

    public L1.a getAdapter() {
        return this.f;
    }

    @Override  // android.view.ViewGroup
    public final int getChildDrawingOrder(int v, int v1) {
        if(this.a0 == 2) {
            v1 = v - 1 - v1;
        }
        return ((h)((View)this.b0.get(v1)).getLayoutParams()).d;
    }

    private int getClientWidth() {
        return this.getMeasuredWidth() - this.getPaddingLeft() - this.getPaddingRight();
    }

    public int getCurrentItem() {
        return this.g;
    }

    public int getOffscreenPageLimit() {
        return this.x;
    }

    public int getPageMargin() {
        return this.n;
    }

    public final g h(View view0) {
        for(int v = 0; true; ++v) {
            ArrayList arrayList0 = this.c;
            if(v >= arrayList0.size()) {
                break;
            }
            g g0 = (g)arrayList0.get(v);
            if(this.f.isViewFromObject(view0, g0.a)) {
                return g0;
            }
        }
        return null;
    }

    public final g i() {
        g g2;
        int v = this.getClientWidth();
        float f = 0.0f;
        float f1 = v <= 0 ? 0.0f : ((float)this.getScrollX()) / ((float)v);
        float f2 = v <= 0 ? 0.0f : ((float)this.n) / ((float)v);
        int v1 = 0;
        boolean z = true;
        g g0 = null;
        int v2 = -1;
        float f3 = 0.0f;
        while(true) {
            ArrayList arrayList0 = this.c;
            if(v1 >= arrayList0.size()) {
                break;
            }
            g g1 = (g)arrayList0.get(v1);
            if(z || g1.b == v2 + 1) {
                g2 = g1;
            }
            else {
                this.d.e = f + f3 + f2;
                this.d.b = v2 + 1;
                this.d.d = 1.0f;
                --v1;
                g2 = this.d;
            }
            f = g2.e;
            float f4 = g2.d + f + f2;
            if(!z && f1 < f) {
                return g0;
            }
            if(f1 >= f4 && v1 != arrayList0.size() - 1) {
                ++v1;
                z = false;
                v2 = g2.b;
                f3 = g2.d;
                g0 = g2;
                continue;
            }
            return g2;
        }
        return g0;
    }

    public boolean isFakeDragging() {
        return this.N;
    }

    public final g j(int v) {
        for(int v1 = 0; true; ++v1) {
            ArrayList arrayList0 = this.c;
            if(v1 >= arrayList0.size()) {
                break;
            }
            g g0 = (g)arrayList0.get(v1);
            if(g0.b == v) {
                return g0;
            }
        }
        return null;
    }

    public final void k() {
        this.setWillNotDraw(false);
        this.setDescendantFocusability(0x40000);
        this.setFocusable(true);
        Context context0 = this.getContext();
        this.k = new Scroller(context0, ViewPager.g0);
        ViewConfiguration viewConfiguration0 = ViewConfiguration.get(context0);
        float f = context0.getResources().getDisplayMetrics().density;
        this.C = viewConfiguration0.getScaledPagingTouchSlop();
        this.J = (int)(400.0f * f);
        this.K = viewConfiguration0.getScaledMaximumFlingVelocity();
        this.P = new EdgeEffect(context0);
        this.Q = new EdgeEffect(context0);
        this.L = (int)(25.0f * f);
        this.M = (int)(2.0f * f);
        this.A = (int)(f * 16.0f);
        G0.setAccessibilityDelegate(this, new i(this));
        if(G0.getImportantForAccessibility(this) == 0) {
            G0.setImportantForAccessibility(this, 1);
        }
        G0.setOnApplyWindowInsetsListener(this, new L1.e(this));
    }

    public final void l(int v, float f, int v1) {
        int v9;
        if(this.T > 0) {
            int v3 = this.getScrollX();
            int v4 = this.getPaddingLeft();
            int v5 = this.getPaddingRight();
            int v6 = this.getWidth();
            int v7 = this.getChildCount();
            for(int v8 = 0; v8 < v7; ++v8) {
                View view0 = this.getChildAt(v8);
                h h0 = (h)view0.getLayoutParams();
                if(h0.isDecor) {
                    switch(h0.gravity & 7) {
                        case 1: {
                            v9 = v4;
                            v4 = Math.max((v6 - view0.getMeasuredWidth()) / 2, v4);
                            break;
                        }
                        case 3: {
                            v9 = view0.getWidth() + v4;
                            break;
                        }
                        case 5: {
                            int v10 = v6 - v5 - view0.getMeasuredWidth();
                            v5 += view0.getMeasuredWidth();
                            v9 = v4;
                            v4 = v10;
                            break;
                        }
                        default: {
                            v9 = v4;
                        }
                    }
                    int v11 = v4 + v3 - view0.getLeft();
                    if(v11 != 0) {
                        view0.offsetLeftAndRight(v11);
                    }
                    v4 = v9;
                }
            }
        }
        k k0 = this.V;
        if(k0 != null) {
            k0.onPageScrolled(v, f, v1);
        }
        ArrayList arrayList0 = this.U;
        if(arrayList0 != null) {
            int v12 = arrayList0.size();
            for(int v2 = 0; v2 < v12; ++v2) {
                k k1 = (k)this.U.get(v2);
                if(k1 != null) {
                    k1.onPageScrolled(v, f, v1);
                }
            }
        }
        this.S = true;
    }

    public final void m(MotionEvent motionEvent0) {
        int v = motionEvent0.getActionIndex();
        if(motionEvent0.getPointerId(v) == this.H) {
            int v1 = v == 0 ? 1 : 0;
            this.D = motionEvent0.getX(v1);
            this.H = motionEvent0.getPointerId(v1);
            VelocityTracker velocityTracker0 = this.I;
            if(velocityTracker0 != null) {
                velocityTracker0.clear();
            }
        }
    }

    public final boolean n() {
        if(this.f != null && this.g < this.f.getCount() - 1) {
            this.setCurrentItem(this.g + 1, true);
            return true;
        }
        return false;
    }

    public final boolean o(int v) {
        if(this.c.size() == 0) {
            if(this.R) {
                return false;
            }
            this.S = false;
            this.l(0, 0.0f, 0);
            if(!this.S) {
                throw new IllegalStateException("onPageScrolled did not call superclass implementation");
            }
            return false;
        }
        g g0 = this.i();
        int v1 = this.getClientWidth();
        int v2 = v1 + this.n;
        int v3 = g0.b;
        float f = (((float)v) / ((float)v1) - g0.e) / (g0.d + ((float)this.n) / ((float)v1));
        this.S = false;
        this.l(v3, f, ((int)(((float)v2) * f)));
        if(!this.S) {
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
        return true;
    }

    @Override  // android.view.ViewGroup
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.R = true;
    }

    @Override  // android.view.ViewGroup
    public final void onDetachedFromWindow() {
        this.removeCallbacks(this.c0);
        if(this.k != null && !this.k.isFinished()) {
            this.k.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    @Override  // android.view.View
    public final void onDraw(Canvas canvas0) {
        float f3;
        ArrayList arrayList1;
        float f2;
        super.onDraw(canvas0);
        if(this.n > 0 && this.o != null) {
            ArrayList arrayList0 = this.c;
            if(arrayList0.size() > 0 && this.f != null) {
                int v = this.getScrollX();
                int v1 = this.getWidth();
                float f = ((float)this.n) / ((float)v1);
                int v2 = 0;
                g g0 = (g)arrayList0.get(0);
                float f1 = g0.e;
                int v3 = arrayList0.size();
                int v4 = g0.b;
                int v5 = ((g)arrayList0.get(v3 - 1)).b;
                while(v4 < v5) {
                    while(true) {
                        int v6 = g0.b;
                        if(v4 <= v6 || v2 >= v3) {
                            break;
                        }
                        ++v2;
                        g0 = (g)arrayList0.get(v2);
                    }
                    if(v4 == v6) {
                        f2 = (g0.e + g0.d) * ((float)v1);
                        f1 = g0.e + g0.d + f;
                    }
                    else {
                        f2 = (f1 + 1.0f) * ((float)v1);
                        f1 = f + 1.0f + f1;
                    }
                    if(((float)this.n) + f2 > ((float)v)) {
                        arrayList1 = arrayList0;
                        f3 = f;
                        this.o.setBounds(Math.round(f2), this.p, Math.round(((float)this.n) + f2), this.q);
                        this.o.draw(canvas0);
                    }
                    else {
                        arrayList1 = arrayList0;
                        f3 = f;
                    }
                    if(f2 > ((float)(v + v1))) {
                        break;
                    }
                    ++v4;
                    arrayList0 = arrayList1;
                    f = f3;
                }
            }
        }
    }

    @Override  // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent0) {
        int v = motionEvent0.getAction();
        switch(v & 0xFF) {
            case 0: {
                break;
            }
            case 1: 
            case 3: {
                this.t();
                return false;
            label_5:
                if(this.y) {
                    return true;
                }
                if(this.z) {
                    return false;
                }
                break;
            }
            default: {
                goto label_5;
            }
        }
        switch(v & 0xFF) {
            case 0: {
                float f = motionEvent0.getX();
                this.F = f;
                this.D = f;
                float f1 = motionEvent0.getY();
                this.G = f1;
                this.E = f1;
                this.H = motionEvent0.getPointerId(0);
                this.z = false;
                this.l = true;
                this.k.computeScrollOffset();
                if(this.d0 != 2 || Math.abs(this.k.getFinalX() - this.k.getCurrX()) <= this.M) {
                    this.c(false);
                    this.y = false;
                }
                else {
                    this.k.abortAnimation();
                    this.w = false;
                    this.q();
                    this.y = true;
                    ViewParent viewParent0 = this.getParent();
                    if(viewParent0 != null) {
                        viewParent0.requestDisallowInterceptTouchEvent(true);
                    }
                    this.setScrollState(1);
                }
                break;
            }
            case 2: {
                int v1 = this.H;
                if(v1 != -1) {
                    int v2 = motionEvent0.findPointerIndex(v1);
                    float f2 = motionEvent0.getX(v2);
                    float f3 = f2 - this.D;
                    float f4 = Math.abs(f3);
                    float f5 = motionEvent0.getY(v2);
                    float f6 = Math.abs(f5 - this.G);
                    int v3 = Float.compare(f3, 0.0f);
                    if(v3 != 0 && ((this.D >= ((float)this.B) || v3 <= 0) && (this.D <= ((float)(this.getWidth() - this.B)) || f3 >= 0.0f) && ViewPager.b(((int)f3), ((int)f2), ((int)f5), this, false))) {
                        this.D = f2;
                        this.E = f5;
                        this.z = true;
                        return false;
                    }
                    float f7 = (float)this.C;
                    if(f4 > f7 && f4 * 0.5f > f6) {
                        this.y = true;
                        ViewParent viewParent1 = this.getParent();
                        if(viewParent1 != null) {
                            viewParent1.requestDisallowInterceptTouchEvent(true);
                        }
                        this.setScrollState(1);
                        float f8 = (float)this.C;
                        this.D = v3 <= 0 ? this.F - f8 : this.F + f8;
                        this.E = f5;
                        this.setScrollingCacheEnabled(true);
                    }
                    else if(f6 > f7) {
                        this.z = true;
                    }
                    if(this.y && this.p(f2)) {
                        G0.postInvalidateOnAnimation(this);
                    }
                }
                break;
            }
            default: {
                if((v & 0xFF) == 6) {
                    this.m(motionEvent0);
                }
            }
        }
        if(this.I == null) {
            this.I = VelocityTracker.obtain();
        }
        this.I.addMovement(motionEvent0);
        return this.y;
    }

    @Override  // android.view.ViewGroup
    public final void onLayout(boolean z, int v, int v1, int v2, int v3) {
        int v17;
        int v15;
        int v4 = this.getChildCount();
        int v5 = v2 - v;
        int v6 = v3 - v1;
        int v7 = this.getPaddingLeft();
        int v8 = this.getPaddingTop();
        int v9 = this.getPaddingRight();
        int v10 = this.getPaddingBottom();
        int v11 = this.getScrollX();
        int v13 = 0;
        for(int v12 = 0; v12 < v4; ++v12) {
            View view0 = this.getChildAt(v12);
            if(view0.getVisibility() != 8) {
                h h0 = (h)view0.getLayoutParams();
                if(h0.isDecor) {
                    int v14 = h0.gravity & 0x70;
                    switch(h0.gravity & 7) {
                        case 1: {
                            v15 = v7;
                            v7 = Math.max((v5 - view0.getMeasuredWidth()) / 2, v7);
                            break;
                        }
                        case 3: {
                            v15 = view0.getMeasuredWidth() + v7;
                            break;
                        }
                        case 5: {
                            int v16 = v5 - v9 - view0.getMeasuredWidth();
                            v9 += view0.getMeasuredWidth();
                            v15 = v7;
                            v7 = v16;
                            break;
                        }
                        default: {
                            v15 = v7;
                        }
                    }
                    switch(v14) {
                        case 16: {
                            v17 = v8;
                            v8 = Math.max((v6 - view0.getMeasuredHeight()) / 2, v8);
                            break;
                        }
                        case 0x30: {
                            v17 = view0.getMeasuredHeight() + v8;
                            break;
                        }
                        case 80: {
                            int v18 = v6 - v10 - view0.getMeasuredHeight();
                            v10 += view0.getMeasuredHeight();
                            v17 = v8;
                            v8 = v18;
                            break;
                        }
                        default: {
                            v17 = v8;
                        }
                    }
                    view0.layout(v7 + v11, v8, view0.getMeasuredWidth() + (v7 + v11), view0.getMeasuredHeight() + v8);
                    ++v13;
                    v8 = v17;
                    v7 = v15;
                }
            }
        }
        for(int v19 = 0; v19 < v4; ++v19) {
            View view1 = this.getChildAt(v19);
            if(view1.getVisibility() != 8) {
                h h1 = (h)view1.getLayoutParams();
                if(!h1.isDecor) {
                    g g0 = this.h(view1);
                    if(g0 != null) {
                        float f = (float)(v5 - v7 - v9);
                        int v20 = ((int)(g0.e * f)) + v7;
                        if(h1.b) {
                            h1.b = false;
                            view1.measure(View.MeasureSpec.makeMeasureSpec(((int)(f * h1.a)), 0x40000000), View.MeasureSpec.makeMeasureSpec(v6 - v8 - v10, 0x40000000));
                        }
                        view1.layout(v20, v8, view1.getMeasuredWidth() + v20, view1.getMeasuredHeight() + v8);
                    }
                }
            }
        }
        this.p = v8;
        this.q = v6 - v10;
        this.T = v13;
        if(this.R) {
            this.u(this.g, 0, false, false);
        }
        this.R = false;
    }

    @Override  // android.view.View
    public final void onMeasure(int v, int v1) {
        int v11;
        this.setMeasuredDimension(View.getDefaultSize(0, v), View.getDefaultSize(0, v1));
        int v3 = this.getMeasuredWidth();
        this.B = Math.min(v3 / 10, this.A);
        int v4 = v3 - this.getPaddingLeft() - this.getPaddingRight();
        int v5 = this.getMeasuredHeight() - this.getPaddingTop() - this.getPaddingBottom();
        int v6 = this.getChildCount();
        for(int v7 = 0; true; ++v7) {
            boolean z = true;
            int v8 = 0x40000000;
            if(v7 >= v6) {
                break;
            }
            View view0 = this.getChildAt(v7);
            if(view0.getVisibility() != 8) {
                h h0 = (h)view0.getLayoutParams();
                if(h0 != null && h0.isDecor) {
                    int v9 = h0.gravity & 7;
                    boolean z1 = (h0.gravity & 0x70) == 0x30 || (h0.gravity & 0x70) == 80;
                    if(v9 != 3 && v9 != 5) {
                        z = false;
                    }
                    int v10 = 0x80000000;
                    if(z1) {
                        v11 = 0x80000000;
                        v10 = 0x40000000;
                    }
                    else {
                        v11 = z ? 0x40000000 : 0x80000000;
                    }
                    int v12 = h0.width;
                    switch(v12) {
                        case -2: {
                            v12 = v4;
                            break;
                        }
                        case -1: {
                            v12 = v4;
                            v10 = 0x40000000;
                            break;
                        }
                        default: {
                            v10 = 0x40000000;
                        }
                    }
                    int v13 = h0.height;
                    switch(v13) {
                        case -2: {
                            v13 = v5;
                            v8 = v11;
                            break;
                        }
                        case -1: {
                            v13 = v5;
                        }
                    }
                    view0.measure(View.MeasureSpec.makeMeasureSpec(v12, v10), View.MeasureSpec.makeMeasureSpec(v13, v8));
                    if(z1) {
                        v5 -= view0.getMeasuredHeight();
                    }
                    else if(z) {
                        v4 -= view0.getMeasuredWidth();
                    }
                }
            }
        }
        View.MeasureSpec.makeMeasureSpec(v4, 0x40000000);
        this.t = View.MeasureSpec.makeMeasureSpec(v5, 0x40000000);
        this.u = true;
        this.q();
        this.u = false;
        int v14 = this.getChildCount();
        for(int v2 = 0; v2 < v14; ++v2) {
            View view1 = this.getChildAt(v2);
            if(view1.getVisibility() != 8) {
                h h1 = (h)view1.getLayoutParams();
                if(h1 == null || !h1.isDecor) {
                    view1.measure(View.MeasureSpec.makeMeasureSpec(((int)(((float)v4) * h1.a)), 0x40000000), this.t);
                }
            }
        }
    }

    @Override  // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int v, Rect rect0) {
        int v4;
        int v3;
        int v2;
        int v1 = this.getChildCount();
        if((v & 2) == 0) {
            v3 = v1 - 1;
            v2 = -1;
            v4 = -1;
        }
        else {
            v2 = v1;
            v3 = 0;
            v4 = 1;
        }
        while(v3 != v2) {
            View view0 = this.getChildAt(v3);
            if(view0.getVisibility() == 0) {
                g g0 = this.h(view0);
                if(g0 != null && g0.b == this.g && view0.requestFocus(v, rect0)) {
                    return true;
                }
            }
            v3 += v4;
        }
        return false;
    }

    @Override  // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable0) {
        if(!(parcelable0 instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable0);
            return;
        }
        super.onRestoreInstanceState(((SavedState)parcelable0).getSuperState());
        L1.a a0 = this.f;
        ClassLoader classLoader0 = ((SavedState)parcelable0).e;
        if(a0 != null) {
            a0.restoreState(((SavedState)parcelable0).d, classLoader0);
            this.v(((SavedState)parcelable0).c, 0, false, true);
            return;
        }
        this.h = ((SavedState)parcelable0).c;
        this.i = ((SavedState)parcelable0).d;
        this.j = classLoader0;
    }

    @Override  // android.view.View
    public Parcelable onSaveInstanceState() {
        Parcelable parcelable0 = new SavedState(super.onSaveInstanceState());
        parcelable0.c = this.g;
        L1.a a0 = this.f;
        if(a0 != null) {
            parcelable0.d = a0.saveState();
        }
        return parcelable0;
    }

    @Override  // android.view.View
    public final void onSizeChanged(int v, int v1, int v2, int v3) {
        super.onSizeChanged(v, v1, v2, v3);
        if(v != v2) {
            this.s(v, v2, this.n, this.n);
        }
    }

    @Override  // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent0) {
        boolean z = false;
        if(this.N) {
            return true;
        }
        if(motionEvent0.getAction() == 0 && motionEvent0.getEdgeFlags() != 0) {
            return false;
        }
        if(this.f != null && this.f.getCount() != 0) {
            if(this.I == null) {
                this.I = VelocityTracker.obtain();
            }
            this.I.addMovement(motionEvent0);
            int v = motionEvent0.getAction();
            switch(v & 0xFF) {
                case 0: {
                    this.k.abortAnimation();
                    this.w = false;
                    this.q();
                    float f3 = motionEvent0.getX();
                    this.F = f3;
                    this.D = f3;
                    float f4 = motionEvent0.getY();
                    this.G = f4;
                    this.E = f4;
                    this.H = motionEvent0.getPointerId(0);
                    break;
                }
                case 1: {
                    if(this.y) {
                        VelocityTracker velocityTracker0 = this.I;
                        velocityTracker0.computeCurrentVelocity(1000, ((float)this.K));
                        int v3 = (int)velocityTracker0.getXVelocity(this.H);
                        this.w = true;
                        int v4 = this.getClientWidth();
                        int v5 = this.getScrollX();
                        g g0 = this.i();
                        this.v(this.e((((float)v5) / ((float)v4) - g0.e) / (g0.d + ((float)this.n) / ((float)v4)), g0.b, v3, ((int)(motionEvent0.getX(motionEvent0.findPointerIndex(this.H)) - this.F))), v3, true, true);
                        z = this.t();
                    }
                    break;
                }
                default: {
                    switch(v & 0xFF) {
                        case 2: {
                            if(this.y) {
                            label_33:
                                if(this.y) {
                                    z = this.p(motionEvent0.getX(motionEvent0.findPointerIndex(this.H)));
                                }
                            }
                            else {
                                int v1 = motionEvent0.findPointerIndex(this.H);
                                if(v1 == -1) {
                                    z = this.t();
                                }
                                else {
                                    float f = motionEvent0.getX(v1);
                                    float f1 = Math.abs(f - this.D);
                                    float f2 = motionEvent0.getY(v1);
                                    if(f1 > ((float)this.C) && f1 > Math.abs(f2 - this.E)) {
                                        this.y = true;
                                        ViewParent viewParent0 = this.getParent();
                                        if(viewParent0 != null) {
                                            viewParent0.requestDisallowInterceptTouchEvent(true);
                                        }
                                        this.D = f - this.F > 0.0f ? this.F + ((float)this.C) : this.F - ((float)this.C);
                                        this.E = f2;
                                        this.setScrollState(1);
                                        this.setScrollingCacheEnabled(true);
                                        ViewParent viewParent1 = this.getParent();
                                        if(viewParent1 != null) {
                                            viewParent1.requestDisallowInterceptTouchEvent(true);
                                        }
                                    }
                                    goto label_33;
                                }
                            }
                            break;
                        }
                        case 3: {
                            if(this.y) {
                                this.u(this.g, 0, true, false);
                                z = this.t();
                            }
                            break;
                        }
                        case 5: {
                            int v2 = motionEvent0.getActionIndex();
                            this.D = motionEvent0.getX(v2);
                            this.H = motionEvent0.getPointerId(v2);
                            break;
                        }
                        case 6: {
                            this.m(motionEvent0);
                            this.D = motionEvent0.getX(motionEvent0.findPointerIndex(this.H));
                        }
                    }
                }
            }
            if(z) {
                G0.postInvalidateOnAnimation(this);
            }
            return true;
        }
        return false;
    }

    public final boolean p(float f) {
        boolean z2;
        boolean z1;
        float f1 = this.D - f;
        this.D = f;
        float f2 = ((float)this.getScrollX()) + f1;
        float f3 = (float)this.getClientWidth();
        float f4 = this.r * f3;
        float f5 = this.s * f3;
        boolean z = false;
        g g0 = (g)this.c.get(0);
        g g1 = (g)net.daum.android.cafe.widget.errorlayout.d.b(this.c, 1);
        if(g0.b == 0) {
            z1 = true;
        }
        else {
            f4 = g0.e * f3;
            z1 = false;
        }
        if(g1.b == this.f.getCount() - 1) {
            z2 = true;
        }
        else {
            f5 = g1.e * f3;
            z2 = false;
        }
        if(f2 < f4) {
            if(z1) {
                this.P.onPull(Math.abs(f4 - f2) / f3);
                z = true;
            }
            f2 = f4;
        }
        else if(f2 > f5) {
            if(z2) {
                this.Q.onPull(Math.abs(f2 - f5) / f3);
                z = true;
            }
            f2 = f5;
        }
        this.D = f2 - ((float)(((int)f2))) + this.D;
        this.scrollTo(((int)f2), this.getScrollY());
        this.o(((int)f2));
        return z;
    }

    public final void q() {
        this.r(this.g);
    }

    public final void r(int v) {
        String s;
        g g11;
        g g3;
        float f;
        g g1;
        ArrayList arrayList0;
        g g0;
        int v1 = this.g;
        if(v1 == v) {
            g0 = null;
        }
        else {
            g0 = this.j(v1);
            this.g = v;
        }
        if(this.f == null) {
            this.w();
            return;
        }
        if(this.w) {
            this.w();
            return;
        }
        if(this.getWindowToken() == null) {
            return;
        }
        this.f.startUpdate(this);
        int v2 = this.x;
        int v3 = Math.max(0, this.g - v2);
        int v4 = this.f.getCount();
        int v5 = Math.min(v4 - 1, this.g + v2);
        if(v4 == this.b) {
            int v6 = 0;
            while(true) {
                arrayList0 = this.c;
                if(v6 < arrayList0.size()) {
                    g1 = (g)arrayList0.get(v6);
                    int v7 = g1.b;
                    int v8 = this.g;
                    if(v7 < v8) {
                        ++v6;
                        continue;
                    }
                    else if(v7 == v8) {
                        break;
                    }
                }
                g1 = null;
                break;
            }
            if(g1 == null && v4 > 0) {
                g1 = this.a(this.g, v6);
            }
            if(g1 != null) {
                int v9 = v6 - 1;
                g g2 = v9 < 0 ? null : ((g)arrayList0.get(v9));
                int v10 = this.getClientWidth();
                if(v10 <= 0) {
                    f = 0.0f;
                }
                else {
                    float f1 = 2.0f - g1.d;
                    f = ((float)this.getPaddingLeft()) / ((float)v10) + f1;
                }
                int v11 = this.g - 1;
                float f2 = 0.0f;
                while(v11 >= 0) {
                    if(f2 < f || v11 >= v3) {
                        if(g2 == null || v11 != g2.b) {
                            f2 += this.a(v11, v9 + 1).d;
                            ++v6;
                            if(v9 >= 0) {
                                g3 = (g)arrayList0.get(v9);
                                goto label_71;
                            }
                        }
                        else {
                            f2 += g2.d;
                            --v9;
                            if(v9 >= 0) {
                                g3 = (g)arrayList0.get(v9);
                                goto label_71;
                            }
                        }
                        g3 = null;
                    label_71:
                        g2 = g3;
                    }
                    else {
                        if(g2 == null) {
                            break;
                        }
                        if(v11 == g2.b && !g2.c) {
                            arrayList0.remove(v9);
                            this.f.destroyItem(this, v11, g2.a);
                            --v9;
                            --v6;
                            g2 = v9 >= 0 ? ((g)arrayList0.get(v9)) : null;
                        }
                    }
                    --v11;
                }
                float f3 = g1.d;
                int v12 = v6 + 1;
                if(f3 < 2.0f) {
                    g g4 = v12 >= arrayList0.size() ? null : ((g)arrayList0.get(v12));
                    float f4 = v10 > 0 ? ((float)this.getPaddingRight()) / ((float)v10) + 2.0f : 0.0f;
                    int v13 = this.g + 1;
                    int v14 = v12;
                    while(v13 < v4) {
                        if(f3 < f4 || v13 <= v5) {
                        label_93:
                            if(g4 == null || v13 != g4.b) {
                                g g5 = this.a(v13, v14);
                                ++v14;
                                f3 += g5.d;
                                if(v14 < arrayList0.size()) {
                                    g4 = (g)arrayList0.get(v14);
                                    goto label_106;
                                }
                            }
                            else {
                                f3 += g4.d;
                                ++v14;
                                if(v14 < arrayList0.size()) {
                                    g4 = (g)arrayList0.get(v14);
                                    goto label_106;
                                }
                            }
                            g4 = null;
                        }
                        else {
                            if(g4 == null) {
                                break;
                            }
                            if(v13 == g4.b && !g4.c) {
                                arrayList0.remove(v14);
                                this.f.destroyItem(this, v13, g4.a);
                                if(v14 < arrayList0.size()) {
                                    g4 = (g)arrayList0.get(v14);
                                    goto label_106;
                                }
                                else {
                                    g4 = null;
                                    ++v13;
                                    continue;
                                }
                                goto label_93;
                            }
                        }
                    label_106:
                        ++v13;
                    }
                }
                int v15 = this.f.getCount();
                int v16 = this.getClientWidth();
                float f5 = v16 <= 0 ? 0.0f : ((float)this.n) / ((float)v16);
                if(g0 != null) {
                    int v17 = g0.b;
                    int v18 = g1.b;
                    if(v17 < v18) {
                        float f6 = g0.e + g0.d + f5;
                        int v19 = v17 + 1;
                        int v20 = 0;
                        while(v19 <= g1.b && v20 < arrayList0.size()) {
                            g g6;
                            for(g6 = (g)arrayList0.get(v20); v19 > g6.b && v20 < arrayList0.size() - 1; g6 = (g)arrayList0.get(v20)) {
                                ++v20;
                            }
                            while(v19 < g6.b) {
                                f6 += f5 + 1.0f;
                                ++v19;
                            }
                            g6.e = f6;
                            f6 += g6.d + f5;
                            ++v19;
                        }
                    }
                    else if(v17 > v18) {
                        int v21 = arrayList0.size() - 1;
                        float f7 = g0.e;
                        for(int v22 = v17 - 1; v22 >= g1.b && v21 >= 0; --v22) {
                            g g7;
                            for(g7 = (g)arrayList0.get(v21); v22 < g7.b && v21 > 0; g7 = (g)arrayList0.get(v21)) {
                                --v21;
                            }
                            while(v22 > g7.b) {
                                f7 -= f5 + 1.0f;
                                --v22;
                            }
                            f7 -= g7.d + f5;
                            g7.e = f7;
                        }
                    }
                }
                int v23 = arrayList0.size();
                float f8 = g1.e;
                int v24 = g1.b - 1;
                this.r = g1.b == 0 ? f8 : -3.402823E+38f;
                this.s = g1.b == v15 - 1 ? g1.d + f8 - 1.0f : 3.402823E+38f;
                int v25 = v6 - 1;
                while(v25 >= 0) {
                    g g8 = (g)arrayList0.get(v25);
                    while(true) {
                        int v26 = g8.b;
                        if(v24 <= v26) {
                            break;
                        }
                        f8 -= f5 + 1.0f;
                        --v24;
                    }
                    f8 -= g8.d + f5;
                    g8.e = f8;
                    if(v26 == 0) {
                        this.r = f8;
                    }
                    --v25;
                    --v24;
                }
                float f9 = g1.e + g1.d + f5;
                int v27 = g1.b;
                while(true) {
                    ++v27;
                    if(v12 >= v23) {
                        break;
                    }
                    g g9 = (g)arrayList0.get(v12);
                    while(true) {
                        int v28 = g9.b;
                        if(v27 >= v28) {
                            break;
                        }
                        f9 += f5 + 1.0f;
                        ++v27;
                    }
                    if(v28 == v15 - 1) {
                        this.s = g9.d + f9 - 1.0f;
                    }
                    g9.e = f9;
                    f9 += g9.d + f5;
                    ++v12;
                }
                this.f.setPrimaryItem(this, this.g, g1.a);
            }
            this.f.finishUpdate(this);
            int v29 = this.getChildCount();
            for(int v30 = 0; v30 < v29; ++v30) {
                View view0 = this.getChildAt(v30);
                h h0 = (h)view0.getLayoutParams();
                h0.d = v30;
                if(!h0.isDecor && h0.a == 0.0f) {
                    g g10 = this.h(view0);
                    if(g10 != null) {
                        h0.a = g10.d;
                        h0.c = g10.b;
                    }
                }
            }
            this.w();
            if(this.hasFocus()) {
                View view1 = this.findFocus();
                if(view1 == null) {
                label_213:
                    g11 = null;
                }
                else {
                    ViewParent viewParent0;
                    while((viewParent0 = view1.getParent()) != this) {
                        if(viewParent0 == null || !(viewParent0 instanceof View)) {
                            goto label_213;
                        }
                        view1 = (View)viewParent0;
                    }
                    g11 = this.h(view1);
                }
                if(g11 == null || g11.b != this.g) {
                    for(int v31 = 0; v31 < this.getChildCount(); ++v31) {
                        View view2 = this.getChildAt(v31);
                        g g12 = this.h(view2);
                        if(g12 != null && g12.b == this.g && view2.requestFocus(2)) {
                            break;
                        }
                    }
                }
            }
            return;
        }
        try {
            s = this.getResources().getResourceName(this.getId());
        }
        catch(Resources.NotFoundException unused_ex) {
            s = Integer.toHexString(this.getId());
        }
        StringBuilder stringBuilder0 = new StringBuilder("The application\'s PagerAdapter changed the adapter\'s contents without calling PagerAdapter#notifyDataSetChanged! Expected adapter item count: ");
        e.D(stringBuilder0, this.b, ", found: ", v4, " Pager id: ");
        stringBuilder0.append(s);
        stringBuilder0.append(" Pager class: ");
        stringBuilder0.append(this.getClass());
        stringBuilder0.append(" Problematic adapter: ");
        stringBuilder0.append(this.f.getClass());
        throw new IllegalStateException(stringBuilder0.toString());
    }

    public void removeOnAdapterChangeListener(j j0) {
        ArrayList arrayList0 = this.W;
        if(arrayList0 != null) {
            arrayList0.remove(j0);
        }
    }

    public void removeOnPageChangeListener(k k0) {
        ArrayList arrayList0 = this.U;
        if(arrayList0 != null) {
            arrayList0.remove(k0);
        }
    }

    @Override  // android.view.ViewGroup
    public void removeView(View view0) {
        if(this.u) {
            this.removeViewInLayout(view0);
            return;
        }
        super.removeView(view0);
    }

    public final void s(int v, int v1, int v2, int v3) {
        if(v1 > 0 && !this.c.isEmpty()) {
            if(!this.k.isFinished()) {
                this.k.setFinalX(this.getCurrentItem() * this.getClientWidth());
                return;
            }
            int v4 = this.getPaddingLeft();
            int v5 = this.getPaddingRight();
            int v6 = this.getPaddingLeft();
            int v7 = this.getPaddingRight();
            this.scrollTo(((int)(((float)this.getScrollX()) / ((float)(v1 - v6 - v7 + v3)) * ((float)(v - v4 - v5 + v2)))), this.getScrollY());
            return;
        }
        g g0 = this.j(this.g);
        int v8 = (int)((g0 == null ? 0.0f : Math.min(g0.e, this.s)) * ((float)(v - this.getPaddingLeft() - this.getPaddingRight())));
        if(v8 != this.getScrollX()) {
            this.c(false);
            this.scrollTo(v8, this.getScrollY());
        }
    }

    public void setAdapter(L1.a a0) {
        ArrayList arrayList0;
        L1.a a1 = this.f;
        if(a1 != null) {
            a1.setViewPagerObserver(null);
            this.f.startUpdate(this);
            for(int v1 = 0; true; ++v1) {
                arrayList0 = this.c;
                if(v1 >= arrayList0.size()) {
                    break;
                }
                g g0 = (g)arrayList0.get(v1);
                this.f.destroyItem(this, g0.b, g0.a);
            }
            this.f.finishUpdate(this);
            arrayList0.clear();
            for(int v2 = 0; v2 < this.getChildCount(); ++v2) {
                if(!((h)this.getChildAt(v2).getLayoutParams()).isDecor) {
                    this.removeViewAt(v2);
                    --v2;
                }
            }
            this.g = 0;
            this.scrollTo(0, 0);
        }
        L1.a a2 = this.f;
        this.f = a0;
        this.b = 0;
        if(a0 != null) {
            if(this.m == null) {
                this.m = new m(this);
            }
            this.f.setViewPagerObserver(this.m);
            this.w = false;
            boolean z = this.R;
            this.R = true;
            this.b = this.f.getCount();
            if(this.h >= 0) {
                this.f.restoreState(this.i, this.j);
                this.v(this.h, 0, false, true);
                this.h = -1;
                this.i = null;
                this.j = null;
            }
            else if(z) {
                this.requestLayout();
            }
            else {
                this.q();
            }
        }
        if(this.W != null && !this.W.isEmpty()) {
            int v3 = this.W.size();
            for(int v = 0; v < v3; ++v) {
                ((u5.d)(((j)this.W.get(v)))).onAdapterChanged(this, a2, a0);
            }
        }
    }

    public void setCurrentItem(int v) {
        this.w = false;
        this.v(v, 0, !this.R, false);
    }

    public void setCurrentItem(int v, boolean z) {
        this.w = false;
        this.v(v, 0, z, false);
    }

    public void setOffscreenPageLimit(int v) {
        if(v < 1) {
            Log.w("ViewPager", "Requested offscreen page limit " + v + " too small; defaulting to 1");
            v = 1;
        }
        if(v != this.x) {
            this.x = v;
            this.q();
        }
    }

    @Deprecated
    public void setOnPageChangeListener(k k0) {
        this.V = k0;
    }

    public void setPageMargin(int v) {
        int v1 = this.n;
        this.n = v;
        int v2 = this.getWidth();
        this.s(v2, v2, v, v1);
        this.requestLayout();
    }

    public void setPageMarginDrawable(int v) {
        this.setPageMarginDrawable(u0.h.getDrawable(this.getContext(), v));
    }

    public void setPageMarginDrawable(Drawable drawable0) {
        this.o = drawable0;
        if(drawable0 != null) {
            this.refreshDrawableState();
        }
        this.setWillNotDraw(drawable0 == null);
        this.invalidate();
    }

    public void setPageTransformer(boolean z, l l0) {
        this.setPageTransformer(z, l0, 2);
    }

    public void setPageTransformer(boolean z, l l0, int v) {
        int v1 = 1;
        this.setChildrenDrawingOrderEnabled(l0 != null);
        if(l0 == null) {
            this.a0 = 0;
        }
        else {
            if(z) {
                v1 = 2;
            }
            this.a0 = v1;
        }
        if(l0 != null) {
            this.q();
        }
    }

    public void setScrollState(int v) {
        if(this.d0 == v) {
            return;
        }
        this.d0 = v;
        k k0 = this.V;
        if(k0 != null) {
            k0.onPageScrollStateChanged(v);
        }
        ArrayList arrayList0 = this.U;
        if(arrayList0 != null) {
            int v1 = arrayList0.size();
            for(int v2 = 0; v2 < v1; ++v2) {
                k k1 = (k)this.U.get(v2);
                if(k1 != null) {
                    k1.onPageScrollStateChanged(v);
                }
            }
        }
    }

    private void setScrollingCacheEnabled(boolean z) {
        if(this.v != z) {
            this.v = z;
        }
    }

    public final boolean t() {
        this.H = -1;
        this.y = false;
        this.z = false;
        VelocityTracker velocityTracker0 = this.I;
        if(velocityTracker0 != null) {
            velocityTracker0.recycle();
            this.I = null;
        }
        this.P.onRelease();
        this.Q.onRelease();
        return this.P.isFinished() || this.Q.isFinished();
    }

    public final void u(int v, int v1, boolean z, boolean z1) {
        int v3;
        int v2;
        g g0 = this.j(v);
        if(g0 == null) {
            v2 = 0;
        }
        else {
            float f = (float)this.getClientWidth();
            v2 = (int)(Math.max(this.r, Math.min(g0.e, this.s)) * f);
        }
        if(z) {
            if(this.getChildCount() == 0) {
                this.setScrollingCacheEnabled(false);
            }
            else {
                if(this.k == null || this.k.isFinished()) {
                    v3 = this.getScrollX();
                }
                else {
                    v3 = this.l ? this.k.getCurrX() : this.k.getStartX();
                    this.k.abortAnimation();
                    this.setScrollingCacheEnabled(false);
                }
                int v4 = this.getScrollY();
                int v5 = v2 - v3;
                if(v5 != 0 || -v4 != 0) {
                    this.setScrollingCacheEnabled(true);
                    this.setScrollState(2);
                    int v6 = this.getClientWidth();
                    int v7 = Math.abs(v1);
                    this.l = false;
                    this.k.startScroll(v3, v4, v5, -v4, Math.min((v7 <= 0 ? ((int)((((float)Math.abs(v5)) / (1.0f * ((float)v6) + ((float)this.n)) + 1.0f) * 100.0f)) : Math.round(Math.abs((((float)Math.sin((Math.min(1.0f, ((float)Math.abs(v5)) * 1.0f / ((float)v6)) - 0.5f) * 0.471239f)) * ((float)(v6 / 2)) + ((float)(v6 / 2))) / ((float)v7)) * 1000.0f) * 4), 600));
                    G0.postInvalidateOnAnimation(this);
                }
                else {
                    this.c(false);
                    this.q();
                    this.setScrollState(0);
                }
            }
            if(z1) {
                this.f(v);
            }
        }
        else {
            if(z1) {
                this.f(v);
            }
            this.c(false);
            this.scrollTo(v2, 0);
            this.o(v2);
        }
    }

    public final void v(int v, int v1, boolean z, boolean z1) {
        boolean z2 = false;
        if(this.f != null && this.f.getCount() > 0) {
            ArrayList arrayList0 = this.c;
            if(!z1 && this.g == v && arrayList0.size() != 0) {
                this.setScrollingCacheEnabled(false);
                return;
            }
            if(v < 0) {
                v = 0;
            }
            else if(v >= this.f.getCount()) {
                v = this.f.getCount() - 1;
            }
            if(v > this.g + this.x || v < this.g - this.x) {
                for(int v2 = 0; v2 < arrayList0.size(); ++v2) {
                    ((g)arrayList0.get(v2)).c = true;
                }
            }
            if(this.g != v) {
                z2 = true;
            }
            if(this.R) {
                this.g = v;
                if(z2) {
                    this.f(v);
                }
                this.requestLayout();
                return;
            }
            this.r(v);
            this.u(v, v1, z, z2);
            return;
        }
        this.setScrollingCacheEnabled(false);
    }

    @Override  // android.view.View
    public final boolean verifyDrawable(Drawable drawable0) {
        return super.verifyDrawable(drawable0) || drawable0 == this.o;
    }

    public final void w() {
        if(this.a0 != 0) {
            ArrayList arrayList0 = this.b0;
            if(arrayList0 == null) {
                this.b0 = new ArrayList();
            }
            else {
                arrayList0.clear();
            }
            int v = this.getChildCount();
            for(int v1 = 0; v1 < v; ++v1) {
                View view0 = this.getChildAt(v1);
                this.b0.add(view0);
            }
            Collections.sort(this.b0, ViewPager.h0);
        }
    }
}

