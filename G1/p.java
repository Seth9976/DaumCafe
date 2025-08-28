package G1;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View.MeasureSpec;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.ListView;
import androidx.core.view.G0;
import androidx.core.view.V;
import androidx.core.view.W;
import androidx.core.view.Z;
import androidx.core.view.a0;

public class p extends ViewGroup implements V, Z {
    public int A;
    public final e B;
    public g C;
    public h D;
    public static final int DEFAULT = 1;
    public static final int DEFAULT_SLINGSHOT_DISTANCE = -1;
    public i E;
    public i F;
    public m G;
    public boolean H;
    public int I;
    public boolean J;
    public n K;
    public final f L;
    public static final int LARGE;
    public final k M;
    public final l N;
    public static final int[] O;
    public View b;
    public o c;
    public boolean d;
    public final int e;
    public float f;
    public float g;
    public final a0 h;
    public final W i;
    public final int[] j;
    public final int[] k;
    public boolean l;
    public final int m;
    public int n;
    public float o;
    public float p;
    public boolean q;
    public int r;
    public boolean s;
    public final DecelerateInterpolator t;
    public final a u;
    public int v;
    public int w;
    public float x;
    public int y;
    public int z;

    static {
        p.O = new int[]{0x101000E};
    }

    public p(Context context0) {
        this(context0, null);
    }

    public p(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.d = false;
        this.f = -1.0f;
        this.j = new int[2];
        this.k = new int[2];
        this.r = -1;
        this.v = -1;
        this.L = new f(this);
        this.M = new k(this);
        this.N = new l(this);
        this.e = ViewConfiguration.get(context0).getScaledTouchSlop();
        this.m = this.getResources().getInteger(0x10E0001);
        this.setWillNotDraw(false);
        this.t = new DecelerateInterpolator(2.0f);
        DisplayMetrics displayMetrics0 = this.getResources().getDisplayMetrics();
        this.I = (int)(displayMetrics0.density * 40.0f);
        a a0 = new a(this.getContext());  // 初始化器: Landroid/widget/ImageView;-><init>(Landroid/content/Context;)V
        float f = a0.getContext().getResources().getDisplayMetrics().density;
        ShapeDrawable shapeDrawable0 = new ShapeDrawable(new OvalShape());
        G0.setElevation(a0, f * 4.0f);
        shapeDrawable0.getPaint().setColor(0xFFFAFAFA);
        G0.setBackground(a0, shapeDrawable0);
        this.u = a0;
        e e0 = new e(this.getContext());
        this.B = e0;
        e0.setStyle(1);
        this.u.setImageDrawable(this.B);
        this.u.setVisibility(8);
        this.addView(this.u);
        this.setChildrenDrawingOrderEnabled(true);
        int v = (int)(displayMetrics0.density * 64.0f);
        this.z = v;
        this.f = (float)v;
        this.h = new a0(this);
        this.i = new W(this);
        this.setNestedScrollingEnabled(true);
        this.n = -this.I;
        this.y = -this.I;
        this.d(1.0f);
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, p.O);
        this.setEnabled(typedArray0.getBoolean(0, true));
        typedArray0.recycle();
    }

    public final void a() {
        if(this.b == null) {
            for(int v = 0; v < this.getChildCount(); ++v) {
                View view0 = this.getChildAt(v);
                if(!view0.equals(this.u)) {
                    this.b = view0;
                    return;
                }
            }
        }
    }

    public final void b(float f) {
        if(f > this.f) {
            this.f(true, true);
            return;
        }
        this.d = false;
        this.B.setStartEndTrim(0.0f, 0.0f);
        boolean z = this.s;
        j j0 = z ? null : new j(this);
        int v = this.n;
        if(z) {
            this.w = v;
            this.x = this.u.getScaleX();
            m m0 = new m(this);
            this.G = m0;
            m0.setDuration(150L);
            if(j0 != null) {
                this.u.setAnimationListener(j0);
            }
            this.u.clearAnimation();
            this.u.startAnimation(this.G);
        }
        else {
            this.w = v;
            l l0 = this.N;
            l0.reset();
            l0.setDuration(200L);
            l0.setInterpolator(this.t);
            if(j0 != null) {
                this.u.setAnimationListener(j0);
            }
            this.u.clearAnimation();
            this.u.startAnimation(l0);
        }
        this.B.setArrowEnabled(false);
    }

    public final void c(float f) {
        this.B.setArrowEnabled(true);
        float f1 = Math.min(1.0f, Math.abs(f / this.f));
        float f2 = ((float)Math.max(((double)f1) - 0.4, 0.0)) * 5.0f / 3.0f;
        float f3 = Math.abs(f) - this.f;
        int v = this.A;
        if(v <= 0) {
            v = this.J ? this.z - this.y : this.z;
        }
        float f4 = Math.max(0.0f, Math.min(f3, ((float)v) * 2.0f) / ((float)v));
        float f5 = ((float)(((double)(f4 / 4.0f)) - Math.pow(f4 / 4.0f, 2.0))) * 2.0f;
        int v1 = this.y + ((int)(((float)v) * f1 + ((float)v) * f5 * 2.0f));
        if(this.u.getVisibility() != 0) {
            this.u.setVisibility(0);
        }
        if(!this.s) {
            this.u.setScaleX(1.0f);
            this.u.setScaleY(1.0f);
        }
        if(this.s) {
            this.setAnimationProgress(Math.min(1.0f, f / this.f));
        }
        if(Float.compare(f, this.f) >= 0) {
            if(this.B.getAlpha() < 0xFF) {
                i i2 = this.F;
                if(i2 == null || !i2.hasStarted() || i2.hasEnded()) {
                    i i3 = new i(this, this.B.getAlpha(), 0xFF);
                    i3.setDuration(300L);
                    this.u.setAnimationListener(null);
                    this.u.clearAnimation();
                    this.u.startAnimation(i3);
                    this.F = i3;
                }
            }
        }
        else if(this.B.getAlpha() > 76) {
            i i0 = this.E;
            if(i0 == null || !i0.hasStarted() || i0.hasEnded()) {
                i i1 = new i(this, this.B.getAlpha(), 76);
                i1.setDuration(300L);
                this.u.setAnimationListener(null);
                this.u.clearAnimation();
                this.u.startAnimation(i1);
                this.E = i1;
            }
        }
        this.B.setStartEndTrim(0.0f, Math.min(0.8f, f2 * 0.8f));
        this.B.setArrowScale(Math.min(1.0f, f2));
        this.B.setProgressRotation((f5 * 2.0f + (f2 * 0.4f - 0.25f)) * 0.5f);
        this.setTargetOffsetTopAndBottom(v1 - this.n);
    }

    public boolean canChildScrollUp() {
        n n0 = this.K;
        if(n0 != null) {
            return ((Bd.g)n0).canChildScrollUp(this, this.b);
        }
        View view0 = this.b;
        return view0 instanceof ListView ? androidx.core.widget.p.canScrollList(((ListView)view0), -1) : view0.canScrollVertically(-1);
    }

    public final void d(float f) {
        this.setTargetOffsetTopAndBottom(this.w + ((int)(((float)(this.y - this.w)) * f)) - this.u.getTop());
    }

    @Override  // androidx.core.view.V, android.view.View
    public boolean dispatchNestedFling(float f, float f1, boolean z) {
        return this.i.dispatchNestedFling(f, f1, z);
    }

    @Override  // androidx.core.view.V, android.view.View
    public boolean dispatchNestedPreFling(float f, float f1) {
        return this.i.dispatchNestedPreFling(f, f1);
    }

    @Override  // androidx.core.view.V, android.view.View
    public boolean dispatchNestedPreScroll(int v, int v1, int[] arr_v, int[] arr_v1) {
        return this.i.dispatchNestedPreScroll(v, v1, arr_v, arr_v1);
    }

    @Override  // androidx.core.view.V, android.view.View
    public boolean dispatchNestedScroll(int v, int v1, int v2, int v3, int[] arr_v) {
        return this.i.dispatchNestedScroll(v, v1, v2, v3, arr_v);
    }

    public final void e() {
        this.u.clearAnimation();
        this.B.stop();
        this.u.setVisibility(8);
        this.setColorViewAlpha(0xFF);
        if(this.s) {
            this.setAnimationProgress(0.0f);
        }
        else {
            this.setTargetOffsetTopAndBottom(this.y - this.n);
        }
        this.n = this.u.getTop();
    }

    public final void f(boolean z, boolean z1) {
        if(this.d != z) {
            this.H = z1;
            this.a();
            this.d = z;
            f f0 = this.L;
            if(z) {
                this.w = this.n;
                k k0 = this.M;
                k0.reset();
                k0.setDuration(200L);
                k0.setInterpolator(this.t);
                if(f0 != null) {
                    this.u.setAnimationListener(f0);
                }
                this.u.clearAnimation();
                this.u.startAnimation(k0);
                return;
            }
            this.h(f0);
        }
    }

    public final void g(float f) {
        float f1 = this.p;
        float f2 = (float)this.e;
        if(f - f1 > f2 && !this.q) {
            this.o = f1 + f2;
            this.q = true;
            this.B.setAlpha(76);
        }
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

    @Override  // android.view.ViewGroup, androidx.core.view.Z
    public int getNestedScrollAxes() {
        return this.h.getNestedScrollAxes();
    }

    public int getProgressCircleDiameter() {
        return this.I;
    }

    public int getProgressViewEndOffset() {
        return this.z;
    }

    public int getProgressViewStartOffset() {
        return this.y;
    }

    public final void h(f f0) {
        h h0 = new h(this);
        this.D = h0;
        h0.setDuration(150L);
        this.u.setAnimationListener(f0);
        this.u.clearAnimation();
        this.u.startAnimation(this.D);
    }

    @Override  // androidx.core.view.V, android.view.View
    public boolean hasNestedScrollingParent() {
        return this.i.hasNestedScrollingParent();
    }

    @Override  // androidx.core.view.V, android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.i.isNestedScrollingEnabled();
    }

    public boolean isRefreshing() {
        return this.d;
    }

    @Override  // android.view.ViewGroup
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.e();
    }

    @Override  // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent0) {
        this.a();
        int v = motionEvent0.getActionMasked();
        int v1 = 0;
        if(this.isEnabled() && !this.canChildScrollUp() && !this.d && !this.l) {
            switch(v) {
                case 0: {
                    this.setTargetOffsetTopAndBottom(this.y - this.u.getTop());
                    int v5 = motionEvent0.getPointerId(0);
                    this.r = v5;
                    this.q = false;
                    int v6 = motionEvent0.findPointerIndex(v5);
                    if(v6 < 0) {
                        return false;
                    }
                    this.p = motionEvent0.getY(v6);
                    break;
                }
                case 2: {
                    int v2 = this.r;
                    if(v2 == -1) {
                        Log.e("p", "Got ACTION_MOVE event but don\'t have an active pointer id.");
                        return false;
                    }
                    int v3 = motionEvent0.findPointerIndex(v2);
                    if(v3 < 0) {
                        return false;
                    }
                    this.g(motionEvent0.getY(v3));
                    return this.q;
                }
                case 1: 
                case 3: {
                    this.q = false;
                    this.r = -1;
                    return this.q;
                }
                case 6: {
                    int v4 = motionEvent0.getActionIndex();
                    if(motionEvent0.getPointerId(v4) == this.r) {
                        if(v4 == 0) {
                            v1 = 1;
                        }
                        this.r = motionEvent0.getPointerId(v1);
                        return this.q;
                    }
                    break;
                }
                default: {
                    return this.q;
                }
            }
            return this.q;
        }
        return false;
    }

    @Override  // android.view.ViewGroup
    public final void onLayout(boolean z, int v, int v1, int v2, int v3) {
        int v4 = this.getMeasuredWidth();
        int v5 = this.getMeasuredHeight();
        if(this.getChildCount() == 0) {
            return;
        }
        if(this.b == null) {
            this.a();
        }
        View view0 = this.b;
        if(view0 == null) {
            return;
        }
        int v6 = this.getPaddingLeft();
        int v7 = this.getPaddingTop();
        view0.layout(v6, v7, v4 - this.getPaddingLeft() - this.getPaddingRight() + v6, v5 - this.getPaddingTop() - this.getPaddingBottom() + v7);
        int v8 = this.u.getMeasuredWidth();
        int v9 = this.u.getMeasuredHeight();
        this.u.layout(v4 / 2 - v8 / 2, this.n, v4 / 2 + v8 / 2, v9 + this.n);
    }

    @Override  // android.view.View
    public void onMeasure(int v, int v1) {
        super.onMeasure(v, v1);
        if(this.b == null) {
            this.a();
        }
        View view0 = this.b;
        if(view0 == null) {
            return;
        }
        view0.measure(View.MeasureSpec.makeMeasureSpec(this.getMeasuredWidth() - this.getPaddingLeft() - this.getPaddingRight(), 0x40000000), View.MeasureSpec.makeMeasureSpec(this.getMeasuredHeight() - this.getPaddingTop() - this.getPaddingBottom(), 0x40000000));
        int v2 = View.MeasureSpec.makeMeasureSpec(this.I, 0x40000000);
        int v3 = View.MeasureSpec.makeMeasureSpec(this.I, 0x40000000);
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
        return this.dispatchNestedFling(f, f1, z);
    }

    @Override  // android.view.ViewGroup, androidx.core.view.Z
    public boolean onNestedPreFling(View view0, float f, float f1) {
        return this.dispatchNestedPreFling(f, f1);
    }

    @Override  // android.view.ViewGroup, androidx.core.view.Z
    public void onNestedPreScroll(View view0, int v, int v1, int[] arr_v) {
        if(v1 > 0) {
            float f = this.g;
            if(f > 0.0f) {
                if(((float)v1) > f) {
                    arr_v[1] = v1 - ((int)f);
                    this.g = 0.0f;
                }
                else {
                    this.g = f - ((float)v1);
                    arr_v[1] = v1;
                }
                this.c(this.g);
            }
        }
        if(this.J && v1 > 0 && this.g == 0.0f && Math.abs(v1 - arr_v[1]) > 0) {
            this.u.setVisibility(8);
        }
        int[] arr_v1 = this.j;
        if(this.dispatchNestedPreScroll(v - arr_v[0], v1 - arr_v[1], arr_v1, null)) {
            arr_v[0] += arr_v1[0];
            arr_v[1] += arr_v1[1];
        }
    }

    @Override  // android.view.ViewGroup, androidx.core.view.Z
    public void onNestedScroll(View view0, int v, int v1, int v2, int v3) {
        this.dispatchNestedScroll(v, v1, v2, v3, this.k);
        int v4 = v3 + this.k[1];
        if(v4 < 0 && !this.canChildScrollUp()) {
            float f = this.g + ((float)Math.abs(v4));
            this.g = f;
            this.c(f);
        }
    }

    @Override  // android.view.ViewGroup, androidx.core.view.Z
    public void onNestedScrollAccepted(View view0, View view1, int v) {
        this.h.onNestedScrollAccepted(view0, view1, v);
        this.startNestedScroll(v & 2);
        this.g = 0.0f;
        this.l = true;
    }

    // 去混淆评级： 低(20)
    @Override  // android.view.ViewGroup, androidx.core.view.Z
    public boolean onStartNestedScroll(View view0, View view1, int v) {
        return this.isEnabled() && !this.d && (v & 2) != 0;
    }

    @Override  // android.view.ViewGroup, androidx.core.view.Z
    public void onStopNestedScroll(View view0) {
        this.h.onStopNestedScroll(view0);
        this.l = false;
        float f = this.g;
        if(f > 0.0f) {
            this.b(f);
            this.g = 0.0f;
        }
        this.stopNestedScroll();
    }

    @Override  // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent0) {
        int v = motionEvent0.getActionMasked();
        int v1 = 0;
        if(this.isEnabled() && !this.canChildScrollUp() && !this.d && !this.l) {
            switch(v) {
                case 0: {
                    this.r = motionEvent0.getPointerId(0);
                    this.q = false;
                    break;
                }
                case 1: {
                    int v3 = motionEvent0.findPointerIndex(this.r);
                    if(v3 < 0) {
                        Log.e("p", "Got ACTION_UP event but don\'t have an active pointer id.");
                        return false;
                    }
                    if(this.q) {
                        float f = motionEvent0.getY(v3);
                        this.q = false;
                        this.b((f - this.o) * 0.5f);
                    }
                    this.r = -1;
                    return false;
                }
                case 2: {
                    int v5 = motionEvent0.findPointerIndex(this.r);
                    if(v5 < 0) {
                        Log.e("p", "Got ACTION_MOVE event but have an invalid active pointer id.");
                        return false;
                    }
                    float f1 = motionEvent0.getY(v5);
                    this.g(f1);
                    if(this.q) {
                        float f2 = (f1 - this.o) * 0.5f;
                        if(f2 > 0.0f) {
                            this.c(f2);
                            return true;
                        }
                        return false;
                    }
                    break;
                }
                case 3: {
                    return false;
                }
                case 5: {
                    int v2 = motionEvent0.getActionIndex();
                    if(v2 < 0) {
                        Log.e("p", "Got ACTION_POINTER_DOWN event but have an invalid action index.");
                        return false;
                    }
                    this.r = motionEvent0.getPointerId(v2);
                    return true;
                }
                case 6: {
                    int v4 = motionEvent0.getActionIndex();
                    if(motionEvent0.getPointerId(v4) == this.r) {
                        if(v4 == 0) {
                            v1 = 1;
                        }
                        this.r = motionEvent0.getPointerId(v1);
                        return true;
                    }
                    break;
                }
                default: {
                    return true;
                }
            }
            return true;
        }
        return false;
    }

    @Override  // android.view.ViewGroup
    public void requestDisallowInterceptTouchEvent(boolean z) {
        if(this.b == null || G0.isNestedScrollingEnabled(this.b)) {
            super.requestDisallowInterceptTouchEvent(z);
        }
    }

    public void setAnimationProgress(float f) {
        this.u.setScaleX(f);
        this.u.setScaleY(f);
    }

    @Deprecated
    public void setColorScheme(int[] arr_v) {
        this.setColorSchemeResources(arr_v);
    }

    public void setColorSchemeColors(int[] arr_v) {
        this.a();
        this.B.setColorSchemeColors(arr_v);
    }

    public void setColorSchemeResources(int[] arr_v) {
        Context context0 = this.getContext();
        int[] arr_v1 = new int[arr_v.length];
        for(int v = 0; v < arr_v.length; ++v) {
            arr_v1[v] = u0.h.getColor(context0, arr_v[v]);
        }
        this.setColorSchemeColors(arr_v1);
    }

    private void setColorViewAlpha(int v) {
        this.u.getBackground().setAlpha(v);
        this.B.setAlpha(v);
    }

    public void setDistanceToTriggerSync(int v) {
        this.f = (float)v;
    }

    @Override  // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        if(!z) {
            this.e();
        }
    }

    @Override  // androidx.core.view.V, android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        this.i.setNestedScrollingEnabled(z);
    }

    public void setOnChildScrollUpCallback(n n0) {
        this.K = n0;
    }

    public void setOnRefreshListener(o o0) {
        this.c = o0;
    }

    @Deprecated
    public void setProgressBackgroundColor(int v) {
        this.setProgressBackgroundColorSchemeResource(v);
    }

    public void setProgressBackgroundColorSchemeColor(int v) {
        this.u.setBackgroundColor(v);
    }

    public void setProgressBackgroundColorSchemeResource(int v) {
        this.setProgressBackgroundColorSchemeColor(u0.h.getColor(this.getContext(), v));
    }

    public void setProgressViewEndTarget(boolean z, int v) {
        this.z = v;
        this.s = z;
        this.u.invalidate();
    }

    public void setProgressViewOffset(boolean z, int v, int v1) {
        this.s = z;
        this.y = v;
        this.z = v1;
        this.J = true;
        this.e();
        this.d = false;
    }

    public void setRefreshing(boolean z) {
        if(z && !this.d) {
            this.d = true;
            this.setTargetOffsetTopAndBottom((this.J ? this.z : this.z + this.y) - this.n);
            this.H = false;
            f f0 = this.L;
            this.u.setVisibility(0);
            this.B.setAlpha(0xFF);
            g g0 = new g(this);
            this.C = g0;
            g0.setDuration(((long)this.m));
            if(f0 != null) {
                this.u.setAnimationListener(f0);
            }
            this.u.clearAnimation();
            this.u.startAnimation(this.C);
            return;
        }
        this.f(z, false);
    }

    public void setSize(int v) {
        if(v != 0 && v != 1) {
            return;
        }
        DisplayMetrics displayMetrics0 = this.getResources().getDisplayMetrics();
        this.I = v == 0 ? ((int)(displayMetrics0.density * 56.0f)) : ((int)(displayMetrics0.density * 40.0f));
        this.u.setImageDrawable(null);
        this.B.setStyle(v);
        this.u.setImageDrawable(this.B);
    }

    public void setSlingshotDistance(int v) {
        this.A = v;
    }

    public void setTargetOffsetTopAndBottom(int v) {
        this.u.bringToFront();
        G0.offsetTopAndBottom(this.u, v);
        this.n = this.u.getTop();
    }

    @Override  // androidx.core.view.V, android.view.View
    public boolean startNestedScroll(int v) {
        return this.i.startNestedScroll(v);
    }

    @Override  // androidx.core.view.V, android.view.View
    public void stopNestedScroll() {
        this.i.stopNestedScroll();
    }
}

