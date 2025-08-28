package androidx.drawerlayout.widget;

import O0.i;
import O0.m;
import U0.b;
import U0.c;
import U0.d;
import U0.e;
import U0.f;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View.MeasureSpec;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import android.view.ViewGroup;
import android.view.WindowInsets;
import androidx.core.view.G0;
import androidx.core.view.K1;
import androidx.core.view.z;
import androidx.customview.view.AbsSavedState;
import java.util.ArrayList;
import u0.h;

public class DrawerLayout extends ViewGroup implements i {
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator CREATOR;
        public int c;
        public int d;
        public int e;
        public int f;
        public int g;

        static {
            SavedState.CREATOR = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
        }

        public SavedState(Parcel parcel0, ClassLoader classLoader0) {
            super(parcel0, classLoader0);
            this.c = 0;
            this.c = parcel0.readInt();
            this.d = parcel0.readInt();
            this.e = parcel0.readInt();
            this.f = parcel0.readInt();
            this.g = parcel0.readInt();
        }

        public SavedState(Parcelable parcelable0) {
            super(parcelable0);
            this.c = 0;
        }

        @Override  // androidx.customview.view.AbsSavedState
        public void writeToParcel(Parcel parcel0, int v) {
            super.writeToParcel(parcel0, v);
            parcel0.writeInt(this.c);
            parcel0.writeInt(this.d);
            parcel0.writeInt(this.e);
            parcel0.writeInt(this.f);
            parcel0.writeInt(this.g);
        }
    }

    public CharSequence A;
    public CharSequence B;
    public Object C;
    public boolean D;
    public Drawable E;
    public Drawable F;
    public Drawable G;
    public Drawable H;
    public final ArrayList I;
    public Rect J;
    public Matrix K;
    public final U0.a L;
    public static final int LOCK_MODE_LOCKED_CLOSED = 1;
    public static final int LOCK_MODE_LOCKED_OPEN = 2;
    public static final int LOCK_MODE_UNDEFINED = 3;
    public static final int LOCK_MODE_UNLOCKED = 0;
    public static final int[] M = null;
    public static final int[] N = null;
    public static final boolean O = false;
    public static final boolean P = false;
    public static final boolean Q = false;
    public static final int STATE_DRAGGING = 1;
    public static final int STATE_IDLE = 0;
    public static final int STATE_SETTLING = 2;
    public final d b;
    public float c;
    public final int d;
    public int e;
    public float f;
    public final Paint g;
    public final m h;
    public final m i;
    public final U0.i j;
    public final U0.i k;
    public int l;
    public boolean m;
    public boolean n;
    public int o;
    public int p;
    public int q;
    public int r;
    public boolean s;
    public e t;
    public ArrayList u;
    public float v;
    public float w;
    public Drawable x;
    public Drawable y;
    public Drawable z;

    static {
        DrawerLayout.M = new int[]{0x1010434};
        DrawerLayout.N = new int[]{0x10100B3};
        boolean z = true;
        DrawerLayout.O = true;
        DrawerLayout.P = true;
        if(Build.VERSION.SDK_INT < 29) {
            z = false;
        }
        DrawerLayout.Q = z;
    }

    public DrawerLayout(Context context0) {
        this(context0, null);
    }

    public DrawerLayout(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, T0.a.drawerLayoutStyle);
    }

    public DrawerLayout(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.b = new d();  // 初始化器: Landroidx/core/view/b;-><init>()V
        this.e = 0x99000000;
        this.g = new Paint();
        this.n = true;
        this.o = 3;
        this.p = 3;
        this.q = 3;
        this.r = 3;
        this.E = null;
        this.F = null;
        this.G = null;
        this.H = null;
        this.L = new U0.a(this);
        this.setDescendantFocusability(0x40000);
        DisplayMetrics displayMetrics0 = this.getResources().getDisplayMetrics();
        this.d = (int)(64.0f * displayMetrics0.density + 0.5f);
        float f = displayMetrics0.density * 400.0f;
        U0.i i0 = new U0.i(this, 3);
        this.j = i0;
        U0.i i1 = new U0.i(this, 5);
        this.k = i1;
        m m0 = m.create(this, 1.0f, i0);
        this.h = m0;
        m0.setEdgeTrackingEnabled(1);
        m0.setMinVelocity(f);
        i0.setDragger(m0);
        m m1 = m.create(this, 1.0f, i1);
        this.i = m1;
        m1.setEdgeTrackingEnabled(2);
        m1.setMinVelocity(f);
        i1.setDragger(m1);
        this.setFocusableInTouchMode(true);
        G0.setImportantForAccessibility(this, 1);
        G0.setAccessibilityDelegate(this, new c(this));
        this.setMotionEventSplittingEnabled(false);
        if(G0.getFitsSystemWindows(this)) {
            this.setOnApplyWindowInsetsListener(new b());  // 初始化器: Ljava/lang/Object;-><init>()V
            this.setSystemUiVisibility(0x500);
            TypedArray typedArray0 = context0.obtainStyledAttributes(DrawerLayout.M);
            try {
                this.x = typedArray0.getDrawable(0);
            }
            catch(Throwable throwable0) {
                typedArray0.recycle();
                throw throwable0;
            }
            typedArray0.recycle();
        }
        TypedArray typedArray1 = context0.obtainStyledAttributes(attributeSet0, T0.c.DrawerLayout, v, 0);
        try {
            this.c = typedArray1.hasValue(T0.c.DrawerLayout_elevation) ? typedArray1.getDimension(T0.c.DrawerLayout_elevation, 0.0f) : this.getResources().getDimension(T0.b.def_drawer_elevation);
        }
        catch(Throwable throwable1) {
            typedArray1.recycle();
            throw throwable1;
        }
        typedArray1.recycle();
        this.I = new ArrayList();
    }

    public final boolean a(int v, View view0) {
        return (this.f(view0) & v) == v;
    }

    public void addDrawerListener(e e0) {
        if(e0 == null) {
            return;
        }
        if(this.u == null) {
            this.u = new ArrayList();
        }
        this.u.add(e0);
    }

    @Override  // android.view.ViewGroup
    public void addFocusables(ArrayList arrayList0, int v, int v1) {
        ArrayList arrayList1;
        if(this.getDescendantFocusability() == 0x60000) {
            return;
        }
        int v2 = this.getChildCount();
        boolean z = false;
        for(int v4 = 0; true; ++v4) {
            arrayList1 = this.I;
            if(v4 >= v2) {
                break;
            }
            View view0 = this.getChildAt(v4);
            if(!DrawerLayout.j(view0)) {
                arrayList1.add(view0);
            }
            else if(this.isDrawerOpen(view0)) {
                view0.addFocusables(arrayList0, v, v1);
                z = true;
            }
        }
        if(!z) {
            int v5 = arrayList1.size();
            for(int v3 = 0; v3 < v5; ++v3) {
                View view1 = (View)arrayList1.get(v3);
                if(view1.getVisibility() == 0) {
                    view1.addFocusables(arrayList0, v, v1);
                }
            }
        }
        arrayList1.clear();
    }

    @Override  // android.view.ViewGroup
    public void addView(View view0, int v, ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        super.addView(view0, v, viewGroup$LayoutParams0);
        if(this.d() != null || DrawerLayout.j(view0)) {
            G0.setImportantForAccessibility(view0, 4);
        }
        else {
            G0.setImportantForAccessibility(view0, 1);
        }
        if(!DrawerLayout.O) {
            G0.setAccessibilityDelegate(view0, this.b);
        }
    }

    public final void b(boolean z) {
        boolean z2;
        int v = this.getChildCount();
        boolean z1 = false;
        for(int v1 = 0; v1 < v; ++v1) {
            View view0 = this.getChildAt(v1);
            f f0 = (f)view0.getLayoutParams();
            if(DrawerLayout.j(view0) && (!z || f0.b)) {
                int v2 = view0.getWidth();
                if(this.a(3, view0)) {
                    int v3 = view0.getTop();
                    z2 = this.h.smoothSlideViewTo(view0, -v2, v3);
                }
                else {
                    int v4 = this.getWidth();
                    int v5 = view0.getTop();
                    z2 = this.i.smoothSlideViewTo(view0, v4, v5);
                }
                z1 |= z2;
                f0.b = false;
            }
        }
        this.j.removeCallbacks();
        this.k.removeCallbacks();
        if(z1) {
            this.invalidate();
        }
    }

    public final View c(int v) {
        int v1 = z.getAbsoluteGravity(v, G0.getLayoutDirection(this));
        int v2 = this.getChildCount();
        for(int v3 = 0; v3 < v2; ++v3) {
            View view0 = this.getChildAt(v3);
            if((this.f(view0) & 7) == (v1 & 7)) {
                return view0;
            }
        }
        return null;
    }

    // 去混淆评级： 低(20)
    @Override  // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        return viewGroup$LayoutParams0 instanceof f && super.checkLayoutParams(viewGroup$LayoutParams0);
    }

    @Override  // O0.i
    public void close() {
        this.closeDrawer(0x800003);
    }

    public void closeDrawer(int v) {
        this.closeDrawer(v, true);
    }

    public void closeDrawer(int v, boolean z) {
        View view0 = this.c(v);
        if(view0 == null) {
            throw new IllegalArgumentException("No drawer view found with gravity " + DrawerLayout.g(v));
        }
        this.closeDrawer(view0, z);
    }

    public void closeDrawer(View view0) {
        this.closeDrawer(view0, true);
    }

    public void closeDrawer(View view0, boolean z) {
        if(!DrawerLayout.j(view0)) {
            throw new IllegalArgumentException("View " + view0 + " is not a sliding drawer");
        }
        f f0 = (f)view0.getLayoutParams();
        if(this.n) {
            f0.a = 0.0f;
            f0.c = 0;
        }
        else if(z) {
            f0.c |= 4;
            if(this.a(3, view0)) {
                int v = view0.getWidth();
                int v1 = view0.getTop();
                this.h.smoothSlideViewTo(view0, -v, v1);
            }
            else {
                int v2 = this.getWidth();
                int v3 = view0.getTop();
                this.i.smoothSlideViewTo(view0, v2, v3);
            }
        }
        else {
            this.k(view0, 0.0f);
            this.p(0, view0);
            view0.setVisibility(4);
        }
        this.invalidate();
    }

    public void closeDrawers() {
        this.b(false);
    }

    @Override  // android.view.View
    public void computeScroll() {
        int v = this.getChildCount();
        float f = 0.0f;
        for(int v1 = 0; v1 < v; ++v1) {
            f = Math.max(f, ((f)this.getChildAt(v1).getLayoutParams()).a);
        }
        this.f = f;
        if(this.h.continueSettling(true) || this.i.continueSettling(true)) {
            G0.postInvalidateOnAnimation(this);
        }
    }

    public final View d() {
        int v = this.getChildCount();
        for(int v1 = 0; v1 < v; ++v1) {
            View view0 = this.getChildAt(v1);
            if((((f)view0.getLayoutParams()).c & 1) == 1) {
                return view0;
            }
        }
        return null;
    }

    @Override  // android.view.View
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent0) {
        boolean z;
        if((motionEvent0.getSource() & 2) != 0 && motionEvent0.getAction() != 10 && this.f > 0.0f) {
            int v = this.getChildCount();
            if(v != 0) {
                float f = motionEvent0.getX();
                float f1 = motionEvent0.getY();
                for(int v1 = v - 1; v1 >= 0; --v1) {
                    View view0 = this.getChildAt(v1);
                    if(this.J == null) {
                        this.J = new Rect();
                    }
                    view0.getHitRect(this.J);
                    if(this.J.contains(((int)f), ((int)f1)) && !DrawerLayout.i(view0)) {
                        if(view0.getMatrix().isIdentity()) {
                            float f2 = (float)(this.getScrollX() - view0.getLeft());
                            float f3 = (float)(this.getScrollY() - view0.getTop());
                            motionEvent0.offsetLocation(f2, f3);
                            z = view0.dispatchGenericMotionEvent(motionEvent0);
                            motionEvent0.offsetLocation(-f2, -f3);
                        }
                        else {
                            int v2 = this.getScrollX();
                            int v3 = view0.getLeft();
                            int v4 = this.getScrollY();
                            int v5 = view0.getTop();
                            MotionEvent motionEvent1 = MotionEvent.obtain(motionEvent0);
                            motionEvent1.offsetLocation(((float)(v2 - v3)), ((float)(v4 - v5)));
                            Matrix matrix0 = view0.getMatrix();
                            if(!matrix0.isIdentity()) {
                                if(this.K == null) {
                                    this.K = new Matrix();
                                }
                                matrix0.invert(this.K);
                                motionEvent1.transform(this.K);
                            }
                            z = view0.dispatchGenericMotionEvent(motionEvent1);
                            motionEvent1.recycle();
                        }
                        if(z) {
                            return true;
                        }
                    }
                }
            }
            return false;
        }
        return super.dispatchGenericMotionEvent(motionEvent0);
    }

    @Override  // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas0, View view0, long v) {
        int v1 = this.getHeight();
        boolean z = DrawerLayout.i(view0);
        int v2 = this.getWidth();
        int v3 = canvas0.save();
        int v4 = 0;
        if(z) {
            int v5 = this.getChildCount();
            int v7 = 0;
            for(int v6 = 0; v6 < v5; ++v6) {
                View view1 = this.getChildAt(v6);
                if(view1 != view0 && view1.getVisibility() == 0) {
                    Drawable drawable0 = view1.getBackground();
                    if(drawable0 != null && drawable0.getOpacity() == -1 && DrawerLayout.j(view1) && view1.getHeight() >= v1) {
                        if(this.a(3, view1)) {
                            int v8 = view1.getRight();
                            if(v8 > v7) {
                                v7 = v8;
                            }
                        }
                        else {
                            int v9 = view1.getLeft();
                            if(v9 < v2) {
                                v2 = v9;
                            }
                        }
                    }
                }
            }
            canvas0.clipRect(v7, 0, v2, this.getHeight());
            v4 = v7;
        }
        boolean z1 = super.drawChild(canvas0, view0, v);
        canvas0.restoreToCount(v3);
        float f = this.f;
        if(f > 0.0f && z) {
            this.g.setColor(this.e & 0xFFFFFF | ((int)(((float)((0xFF000000 & this.e) >>> 24)) * f)) << 24);
            canvas0.drawRect(((float)v4), 0.0f, ((float)v2), ((float)this.getHeight()), this.g);
            return z1;
        }
        if(this.y != null && this.a(3, view0)) {
            int v10 = this.y.getIntrinsicWidth();
            int v11 = view0.getRight();
            this.y.setBounds(v11, view0.getTop(), v10 + v11, view0.getBottom());
            this.y.setAlpha(((int)(Math.max(0.0f, Math.min(((float)v11) / ((float)this.h.getEdgeSize()), 1.0f)) * 255.0f)));
            this.y.draw(canvas0);
            return z1;
        }
        if(this.z != null && this.a(5, view0)) {
            int v12 = this.z.getIntrinsicWidth();
            int v13 = view0.getLeft();
            float f1 = Math.max(0.0f, Math.min(((float)(this.getWidth() - v13)) / ((float)this.i.getEdgeSize()), 1.0f));
            this.z.setBounds(v13 - v12, view0.getTop(), v13, view0.getBottom());
            this.z.setAlpha(((int)(f1 * 255.0f)));
            this.z.draw(canvas0);
        }
        return z1;
    }

    public final View e() {
        int v = this.getChildCount();
        for(int v1 = 0; v1 < v; ++v1) {
            View view0 = this.getChildAt(v1);
            if(DrawerLayout.j(view0) && this.isDrawerVisible(view0)) {
                return view0;
            }
        }
        return null;
    }

    public final int f(View view0) {
        return z.getAbsoluteGravity(((f)view0.getLayoutParams()).gravity, G0.getLayoutDirection(this));
    }

    public static String g(int v) {
        if((v & 3) == 3) {
            return "LEFT";
        }
        return (v & 5) == 5 ? "RIGHT" : Integer.toHexString(v);
    }

    @Override  // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new f(-1, -1);
    }

    @Override  // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet0) {
        return new f(this.getContext(), attributeSet0);
    }

    @Override  // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        if(viewGroup$LayoutParams0 instanceof f) {
            return new f(((f)viewGroup$LayoutParams0));
        }
        return viewGroup$LayoutParams0 instanceof ViewGroup.MarginLayoutParams ? new f(((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0)) : new f(viewGroup$LayoutParams0);
    }

    // 去混淆评级： 低(20)
    public float getDrawerElevation() {
        return DrawerLayout.P ? this.c : 0.0f;
    }

    public int getDrawerLockMode(int v) {
        int v1 = G0.getLayoutDirection(this);
        switch(v) {
            case 3: {
                int v2 = this.o;
                if(v2 != 3) {
                    return v2;
                }
                int v3 = v1 == 0 ? this.q : this.r;
                return v3 == 3 ? 0 : v3;
            }
            case 5: {
                int v4 = this.p;
                if(v4 != 3) {
                    return v4;
                }
                int v5 = v1 == 0 ? this.r : this.q;
                return v5 == 3 ? 0 : v5;
            }
            case 0x800003: {
                int v6 = this.q;
                if(v6 != 3) {
                    return v6;
                }
                int v7 = v1 == 0 ? this.o : this.p;
                return v7 == 3 ? 0 : v7;
            }
            case 0x800005: {
                int v8 = this.r;
                if(v8 != 3) {
                    return v8;
                }
                int v9 = v1 == 0 ? this.p : this.o;
                return v9 == 3 ? 0 : v9;
            }
            default: {
                return 0;
            }
        }
    }

    public int getDrawerLockMode(View view0) {
        if(!DrawerLayout.j(view0)) {
            throw new IllegalArgumentException("View " + view0 + " is not a drawer");
        }
        return this.getDrawerLockMode(((f)view0.getLayoutParams()).gravity);
    }

    public CharSequence getDrawerTitle(int v) {
        int v1 = z.getAbsoluteGravity(v, G0.getLayoutDirection(this));
        if(v1 == 3) {
            return this.A;
        }
        return v1 == 5 ? this.B : null;
    }

    public Drawable getStatusBarBackgroundDrawable() {
        return this.x;
    }

    public static boolean h(View view0) {
        switch(G0.getImportantForAccessibility(view0)) {
            case 2: 
            case 4: {
                return false;
            }
            default: {
                return true;
            }
        }
    }

    public static boolean i(View view0) {
        return ((f)view0.getLayoutParams()).gravity == 0;
    }

    public boolean isDrawerOpen(int v) {
        View view0 = this.c(v);
        return view0 == null ? false : this.isDrawerOpen(view0);
    }

    public boolean isDrawerOpen(View view0) {
        if(!DrawerLayout.j(view0)) {
            throw new IllegalArgumentException("View " + view0 + " is not a drawer");
        }
        return (((f)view0.getLayoutParams()).c & 1) == 1;
    }

    public boolean isDrawerVisible(int v) {
        View view0 = this.c(v);
        return view0 == null ? false : this.isDrawerVisible(view0);
    }

    public boolean isDrawerVisible(View view0) {
        if(!DrawerLayout.j(view0)) {
            throw new IllegalArgumentException("View " + view0 + " is not a drawer");
        }
        return ((f)view0.getLayoutParams()).a > 0.0f;
    }

    @Override  // O0.i
    public boolean isOpen() {
        return this.isDrawerOpen(0x800003);
    }

    public static boolean j(View view0) {
        int v = z.getAbsoluteGravity(((f)view0.getLayoutParams()).gravity, G0.getLayoutDirection(view0));
        return (v & 3) == 0 ? (v & 5) != 0 : true;
    }

    public final void k(View view0, float f) {
        float f1 = ((f)view0.getLayoutParams()).a;
        float f2 = (float)view0.getWidth();
        view0.offsetLeftAndRight((this.a(3, view0) ? ((int)(f2 * f)) - ((int)(f1 * f2)) : -(((int)(f2 * f)) - ((int)(f1 * f2)))));
        this.m(view0, f);
    }

    public final void l() {
        Drawable drawable4;
        Drawable drawable1;
        if(DrawerLayout.P) {
            return;
        }
        int v = G0.getLayoutDirection(this);
        if(v == 0) {
            Drawable drawable0 = this.E;
            if(drawable0 == null) {
                drawable1 = this.G;
            }
            else {
                if(y0.c.isAutoMirrored(drawable0)) {
                    y0.c.setLayoutDirection(drawable0, 0);
                }
                drawable1 = this.E;
            }
        }
        else {
            Drawable drawable2 = this.F;
            if(drawable2 == null) {
                drawable1 = this.G;
            }
            else {
                if(y0.c.isAutoMirrored(drawable2)) {
                    y0.c.setLayoutDirection(drawable2, v);
                }
                drawable1 = this.F;
            }
        }
        this.y = drawable1;
        int v1 = G0.getLayoutDirection(this);
        if(v1 == 0) {
            Drawable drawable3 = this.F;
            if(drawable3 == null) {
                drawable4 = this.H;
            }
            else {
                if(y0.c.isAutoMirrored(drawable3)) {
                    y0.c.setLayoutDirection(drawable3, 0);
                }
                drawable4 = this.F;
            }
        }
        else {
            Drawable drawable5 = this.E;
            if(drawable5 == null) {
                drawable4 = this.H;
            }
            else {
                if(y0.c.isAutoMirrored(drawable5)) {
                    y0.c.setLayoutDirection(drawable5, v1);
                }
                drawable4 = this.E;
            }
        }
        this.z = drawable4;
    }

    public final void m(View view0, float f) {
        f f1 = (f)view0.getLayoutParams();
        if(f == f1.a) {
            return;
        }
        f1.a = f;
        ArrayList arrayList0 = this.u;
        if(arrayList0 != null) {
            for(int v = arrayList0.size() - 1; v >= 0; --v) {
                ((e)this.u.get(v)).onDrawerSlide(view0, f);
            }
        }
    }

    public final void n(View view0) {
        G0.m m0 = G0.m.ACTION_DISMISS;
        G0.removeAccessibilityAction(view0, m0.getId());
        if(this.isDrawerOpen(view0) && this.getDrawerLockMode(view0) != 2) {
            G0.replaceAccessibilityAction(view0, m0, null, this.L);
        }
    }

    public final void o(View view0, boolean z) {
        int v = this.getChildCount();
        for(int v1 = 0; v1 < v; ++v1) {
            View view1 = this.getChildAt(v1);
            if((z || DrawerLayout.j(view1)) && (!z || view1 != view0)) {
                G0.setImportantForAccessibility(view1, 4);
            }
            else {
                G0.setImportantForAccessibility(view1, 1);
            }
        }
    }

    @Override  // android.view.ViewGroup
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.n = true;
    }

    @Override  // android.view.ViewGroup
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.n = true;
    }

    @Override  // android.view.View
    public void onDraw(Canvas canvas0) {
        super.onDraw(canvas0);
        if(this.D && this.x != null) {
            int v = this.C == null ? 0 : ((WindowInsets)this.C).getSystemWindowInsetTop();
            if(v > 0) {
                this.x.setBounds(0, 0, this.getWidth(), v);
                this.x.draw(canvas0);
            }
        }
    }

    @Override  // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent0) {
        boolean z2;
        int v = motionEvent0.getActionMasked();
        m m0 = this.h;
        boolean z = m0.shouldInterceptTouchEvent(motionEvent0);
        boolean z1 = this.i.shouldInterceptTouchEvent(motionEvent0);
        switch(v) {
            case 0: {
                float f = motionEvent0.getX();
                float f1 = motionEvent0.getY();
                this.v = f;
                this.w = f1;
                if(this.f > 0.0f) {
                    View view0 = m0.findTopChildUnder(((int)f), ((int)f1));
                    z2 = view0 == null || !DrawerLayout.i(view0) ? false : true;
                }
                else {
                    z2 = false;
                }
                this.s = false;
                break;
            }
            case 2: {
                if(m0.checkTouchSlop(3)) {
                    this.j.removeCallbacks();
                    this.k.removeCallbacks();
                }
                z2 = false;
                break;
            }
            case 1: 
            case 3: {
                this.b(true);
                this.s = false;
                z2 = false;
                break;
            }
            default: {
                z2 = false;
            }
        }
        if((z | z1) == 0 && !z2) {
            int v1 = this.getChildCount();
            for(int v2 = 0; v2 < v1; ++v2) {
                if(((f)this.getChildAt(v2).getLayoutParams()).b) {
                    return true;
                }
            }
            return this.s;
        }
        return true;
    }

    @Override  // android.view.View
    public boolean onKeyDown(int v, KeyEvent keyEvent0) {
        if(v == 4 && this.e() != null) {
            keyEvent0.startTracking();
            return true;
        }
        return super.onKeyDown(v, keyEvent0);
    }

    @Override  // android.view.View
    public boolean onKeyUp(int v, KeyEvent keyEvent0) {
        if(v == 4) {
            View view0 = this.e();
            if(view0 != null && this.getDrawerLockMode(view0) == 0) {
                this.closeDrawers();
            }
            return view0 != null;
        }
        return super.onKeyUp(v, keyEvent0);
    }

    @Override  // android.view.ViewGroup
    public final void onLayout(boolean z, int v, int v1, int v2, int v3) {
        float f1;
        int v13;
        this.m = true;
        int v4 = v2 - v;
        int v5 = this.getChildCount();
        for(int v6 = 0; v6 < v5; ++v6) {
            View view0 = this.getChildAt(v6);
            if(view0.getVisibility() != 8) {
                f f0 = (f)view0.getLayoutParams();
                if(DrawerLayout.i(view0)) {
                    int v7 = f0.leftMargin;
                    int v8 = f0.topMargin;
                    int v9 = view0.getMeasuredWidth();
                    int v10 = f0.topMargin;
                    view0.layout(v7, v8, v9 + v7, view0.getMeasuredHeight() + v10);
                }
                else {
                    int v11 = view0.getMeasuredWidth();
                    int v12 = view0.getMeasuredHeight();
                    if(this.a(3, view0)) {
                        v13 = ((int)(f0.a * ((float)v11))) - v11;
                        f1 = ((float)(v11 + v13)) / ((float)v11);
                    }
                    else {
                        int v14 = v4 - ((int)(f0.a * ((float)v11)));
                        f1 = ((float)(v4 - v14)) / ((float)v11);
                        v13 = v14;
                    }
                    boolean z1 = f1 != f0.a;
                    switch(f0.gravity & 0x70) {
                        case 16: {
                            int v15 = v3 - v1;
                            int v16 = (v15 - v12) / 2;
                            int v17 = f0.topMargin;
                            if(v16 < v17) {
                                v16 = v17;
                            }
                            else {
                                int v18 = v15 - f0.bottomMargin;
                                if(v16 + v12 > v18) {
                                    v16 = v18 - v12;
                                }
                            }
                            view0.layout(v13, v16, v11 + v13, v12 + v16);
                            break;
                        }
                        case 80: {
                            view0.layout(v13, v3 - v1 - f0.bottomMargin - view0.getMeasuredHeight(), v11 + v13, v3 - v1 - f0.bottomMargin);
                            break;
                        }
                        default: {
                            view0.layout(v13, f0.topMargin, v11 + v13, v12 + f0.topMargin);
                        }
                    }
                    if(z1) {
                        this.m(view0, f1);
                    }
                    int v19 = f0.a > 0.0f ? 0 : 4;
                    if(view0.getVisibility() != v19) {
                        view0.setVisibility(v19);
                    }
                }
            }
        }
        if(DrawerLayout.Q) {
            WindowInsets windowInsets0 = this.getRootWindowInsets();
            if(windowInsets0 != null) {
                x0.f f2 = K1.toWindowInsetsCompat(windowInsets0).getSystemGestureInsets();
                this.h.setEdgeSize(Math.max(this.h.getDefaultEdgeSize(), f2.left));
                this.i.setEdgeSize(Math.max(this.i.getDefaultEdgeSize(), f2.right));
            }
        }
        this.m = false;
        this.n = false;
    }

    @Override  // android.view.View
    public final void onMeasure(int v, int v1) {
        int v2 = View.MeasureSpec.getMode(v);
        int v3 = View.MeasureSpec.getMode(v1);
        int v4 = View.MeasureSpec.getSize(v);
        int v5 = View.MeasureSpec.getSize(v1);
        if(v2 != 0x40000000 || v3 != 0x40000000) {
            if(!this.isInEditMode()) {
                throw new IllegalArgumentException("DrawerLayout must be measured with MeasureSpec.EXACTLY.");
            }
            if(v2 == 0) {
                v4 = 300;
            }
            if(v3 == 0) {
                v5 = 300;
            }
        }
        this.setMeasuredDimension(v4, v5);
        boolean z = this.C != null && G0.getFitsSystemWindows(this);
        int v6 = G0.getLayoutDirection(this);
        int v7 = this.getChildCount();
        boolean z1 = false;
        boolean z2 = false;
        for(int v8 = 0; v8 < v7; ++v8) {
            View view0 = this.getChildAt(v8);
            if(view0.getVisibility() != 8) {
                f f0 = (f)view0.getLayoutParams();
                if(z) {
                    int v9 = z.getAbsoluteGravity(f0.gravity, v6);
                    if(G0.getFitsSystemWindows(view0)) {
                        WindowInsets windowInsets0 = (WindowInsets)this.C;
                        if(v9 == 3) {
                            windowInsets0 = windowInsets0.replaceSystemWindowInsets(windowInsets0.getSystemWindowInsetLeft(), windowInsets0.getSystemWindowInsetTop(), 0, windowInsets0.getSystemWindowInsetBottom());
                        }
                        else if(v9 == 5) {
                            windowInsets0 = windowInsets0.replaceSystemWindowInsets(0, windowInsets0.getSystemWindowInsetTop(), windowInsets0.getSystemWindowInsetRight(), windowInsets0.getSystemWindowInsetBottom());
                        }
                        view0.dispatchApplyWindowInsets(windowInsets0);
                    }
                    else {
                        WindowInsets windowInsets1 = (WindowInsets)this.C;
                        if(v9 == 3) {
                            windowInsets1 = windowInsets1.replaceSystemWindowInsets(windowInsets1.getSystemWindowInsetLeft(), windowInsets1.getSystemWindowInsetTop(), 0, windowInsets1.getSystemWindowInsetBottom());
                        }
                        else if(v9 == 5) {
                            windowInsets1 = windowInsets1.replaceSystemWindowInsets(0, windowInsets1.getSystemWindowInsetTop(), windowInsets1.getSystemWindowInsetRight(), windowInsets1.getSystemWindowInsetBottom());
                        }
                        f0.leftMargin = windowInsets1.getSystemWindowInsetLeft();
                        f0.topMargin = windowInsets1.getSystemWindowInsetTop();
                        f0.rightMargin = windowInsets1.getSystemWindowInsetRight();
                        f0.bottomMargin = windowInsets1.getSystemWindowInsetBottom();
                    }
                }
                if(DrawerLayout.i(view0)) {
                    view0.measure(View.MeasureSpec.makeMeasureSpec(v4 - f0.leftMargin - f0.rightMargin, 0x40000000), View.MeasureSpec.makeMeasureSpec(v5 - f0.topMargin - f0.bottomMargin, 0x40000000));
                }
                else {
                    if(!DrawerLayout.j(view0)) {
                        throw new IllegalStateException("Child " + view0 + " at index " + v8 + " does not have a valid layout_gravity - must be Gravity.LEFT, Gravity.RIGHT or Gravity.NO_GRAVITY");
                    }
                    if(DrawerLayout.P) {
                        float f1 = G0.getElevation(view0);
                        float f2 = this.c;
                        if(f1 != f2) {
                            G0.setElevation(view0, f2);
                        }
                    }
                    int v10 = this.f(view0) & 7;
                    if(v10 == 3 && z1 || v10 != 3 && z2) {
                        throw new IllegalStateException("Child drawer has absolute gravity " + DrawerLayout.g(v10) + " but this DrawerLayout already has a drawer view along that edge");
                    }
                    if(v10 == 3) {
                        z1 = true;
                    }
                    else {
                        z2 = true;
                    }
                    view0.measure(ViewGroup.getChildMeasureSpec(v, this.d + f0.leftMargin + f0.rightMargin, f0.width), ViewGroup.getChildMeasureSpec(v1, f0.topMargin + f0.bottomMargin, f0.height));
                    continue;
                }
            }
        }
    }

    @Override  // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable0) {
        if(!(parcelable0 instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable0);
            return;
        }
        super.onRestoreInstanceState(((SavedState)parcelable0).getSuperState());
        int v = ((SavedState)parcelable0).c;
        if(v != 0) {
            View view0 = this.c(v);
            if(view0 != null) {
                this.openDrawer(view0);
            }
        }
        int v1 = ((SavedState)parcelable0).d;
        if(v1 != 3) {
            this.setDrawerLockMode(v1, 3);
        }
        int v2 = ((SavedState)parcelable0).e;
        if(v2 != 3) {
            this.setDrawerLockMode(v2, 5);
        }
        int v3 = ((SavedState)parcelable0).f;
        if(v3 != 3) {
            this.setDrawerLockMode(v3, 0x800003);
        }
        int v4 = ((SavedState)parcelable0).g;
        if(v4 != 3) {
            this.setDrawerLockMode(v4, 0x800005);
        }
    }

    @Override  // android.view.View
    public void onRtlPropertiesChanged(int v) {
        this.l();
    }

    @Override  // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable parcelable0 = new SavedState(super.onSaveInstanceState());
        int v = this.getChildCount();
        int v1 = 0;
        while(v1 < v) {
            f f0 = (f)this.getChildAt(v1).getLayoutParams();
            if(f0.c != 1 && f0.c != 2) {
                ++v1;
            }
            else {
                parcelable0.c = f0.gravity;
                if(true) {
                    break;
                }
            }
        }
        parcelable0.d = this.o;
        parcelable0.e = this.p;
        parcelable0.f = this.q;
        parcelable0.g = this.r;
        return parcelable0;
    }

    @Override  // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent0) {
        m m0 = this.h;
        m0.processTouchEvent(motionEvent0);
        this.i.processTouchEvent(motionEvent0);
        int v = motionEvent0.getAction();
        boolean z = false;
        switch(v & 0xFF) {
            case 0: {
                float f4 = motionEvent0.getX();
                float f5 = motionEvent0.getY();
                this.v = f4;
                this.w = f5;
                this.s = false;
                break;
            }
            case 1: {
                float f = motionEvent0.getX();
                float f1 = motionEvent0.getY();
                View view0 = m0.findTopChildUnder(((int)f), ((int)f1));
                if(view0 == null || !DrawerLayout.i(view0)) {
                    z = true;
                }
                else {
                    float f2 = f - this.v;
                    float f3 = f1 - this.w;
                    int v1 = m0.getTouchSlop();
                    if(f3 * f3 + f2 * f2 < ((float)(v1 * v1))) {
                        View view1 = this.d();
                        if(view1 == null || this.getDrawerLockMode(view1) == 2) {
                            z = true;
                        }
                    }
                    else {
                        z = true;
                    }
                }
                this.b(z);
                return true;
            label_24:
                if((v & 0xFF) == 3) {
                    this.b(true);
                    this.s = false;
                    return true;
                }
                break;
            }
            default: {
                goto label_24;
            }
        }
        return true;
    }

    @Override  // O0.i
    public void open() {
        this.openDrawer(0x800003);
    }

    public void openDrawer(int v) {
        this.openDrawer(v, true);
    }

    public void openDrawer(int v, boolean z) {
        View view0 = this.c(v);
        if(view0 == null) {
            throw new IllegalArgumentException("No drawer view found with gravity " + DrawerLayout.g(v));
        }
        this.openDrawer(view0, z);
    }

    public void openDrawer(View view0) {
        this.openDrawer(view0, true);
    }

    public void openDrawer(View view0, boolean z) {
        if(!DrawerLayout.j(view0)) {
            throw new IllegalArgumentException("View " + view0 + " is not a sliding drawer");
        }
        f f0 = (f)view0.getLayoutParams();
        if(this.n) {
            f0.a = 1.0f;
            f0.c = 1;
            this.o(view0, true);
            this.n(view0);
        }
        else if(z) {
            f0.c |= 2;
            if(this.a(3, view0)) {
                int v = view0.getTop();
                this.h.smoothSlideViewTo(view0, 0, v);
            }
            else {
                int v1 = this.getWidth();
                int v2 = view0.getWidth();
                int v3 = view0.getTop();
                this.i.smoothSlideViewTo(view0, v1 - v2, v3);
            }
        }
        else {
            this.k(view0, 1.0f);
            this.p(0, view0);
            view0.setVisibility(0);
        }
        this.invalidate();
    }

    public final void p(int v, View view0) {
        int v1 = 2;
        int v2 = this.h.getViewDragState();
        int v3 = this.i.getViewDragState();
        if(v2 == 1 || v3 == 1) {
            v1 = 1;
        }
        else if(v2 != 2 && v3 != 2) {
            v1 = 0;
        }
        if(view0 != null && v == 0) {
            float f = ((f)view0.getLayoutParams()).a;
            if(Float.compare(f, 0.0f) == 0) {
                f f1 = (f)view0.getLayoutParams();
                if((f1.c & 1) == 1) {
                    f1.c = 0;
                    ArrayList arrayList0 = this.u;
                    if(arrayList0 != null) {
                        for(int v4 = arrayList0.size() - 1; v4 >= 0; --v4) {
                            ((e)this.u.get(v4)).onDrawerClosed(view0);
                        }
                    }
                    this.o(view0, false);
                    this.n(view0);
                    if(this.hasWindowFocus()) {
                        View view1 = this.getRootView();
                        if(view1 != null) {
                            view1.sendAccessibilityEvent(0x20);
                        }
                    }
                }
            }
            else if(f == 1.0f) {
                f f2 = (f)view0.getLayoutParams();
                if((f2.c & 1) == 0) {
                    f2.c = 1;
                    ArrayList arrayList1 = this.u;
                    if(arrayList1 != null) {
                        for(int v5 = arrayList1.size() - 1; v5 >= 0; --v5) {
                            ((e)this.u.get(v5)).onDrawerOpened(view0);
                        }
                    }
                    this.o(view0, true);
                    this.n(view0);
                    if(this.hasWindowFocus()) {
                        this.sendAccessibilityEvent(0x20);
                    }
                }
            }
        }
        if(v1 != this.l) {
            this.l = v1;
            ArrayList arrayList2 = this.u;
            if(arrayList2 != null) {
                for(int v6 = arrayList2.size() - 1; v6 >= 0; --v6) {
                    ((e)this.u.get(v6)).onDrawerStateChanged(v1);
                }
            }
        }
    }

    public void removeDrawerListener(e e0) {
        if(e0 == null) {
            return;
        }
        ArrayList arrayList0 = this.u;
        if(arrayList0 == null) {
            return;
        }
        arrayList0.remove(e0);
    }

    @Override  // android.view.ViewGroup
    public void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        if(z) {
            this.b(true);
        }
    }

    @Override  // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if(!this.m) {
            super.requestLayout();
        }
    }

    public void setChildInsets(Object object0, boolean z) {
        this.C = object0;
        this.D = z;
        this.setWillNotDraw(!z && this.getBackground() == null);
        this.requestLayout();
    }

    public void setDrawerElevation(float f) {
        this.c = f;
        for(int v = 0; v < this.getChildCount(); ++v) {
            View view0 = this.getChildAt(v);
            if(DrawerLayout.j(view0)) {
                G0.setElevation(view0, this.c);
            }
        }
    }

    @Deprecated
    public void setDrawerListener(e e0) {
        e e1 = this.t;
        if(e1 != null) {
            this.removeDrawerListener(e1);
        }
        if(e0 != null) {
            this.addDrawerListener(e0);
        }
        this.t = e0;
    }

    public void setDrawerLockMode(int v) {
        this.setDrawerLockMode(v, 3);
        this.setDrawerLockMode(v, 5);
    }

    public void setDrawerLockMode(int v, int v1) {
        int v2 = z.getAbsoluteGravity(v1, G0.getLayoutDirection(this));
        switch(v1) {
            case 3: {
                this.o = v;
                break;
            }
            case 5: {
                this.p = v;
                break;
            }
            case 0x800003: {
                this.q = v;
                break;
            }
            case 0x800005: {
                this.r = v;
            }
        }
        if(v != 0) {
            (v2 == 3 ? this.h : this.i).cancel();
        }
        switch(v) {
            case 1: {
                View view0 = this.c(v2);
                if(view0 != null) {
                    this.closeDrawer(view0);
                    return;
                }
                break;
            }
            case 2: {
                View view1 = this.c(v2);
                if(view1 != null) {
                    this.openDrawer(view1);
                    return;
                }
                break;
            }
        }
    }

    public void setDrawerLockMode(int v, View view0) {
        if(!DrawerLayout.j(view0)) {
            throw new IllegalArgumentException("View " + view0 + " is not a drawer with appropriate layout_gravity");
        }
        this.setDrawerLockMode(v, ((f)view0.getLayoutParams()).gravity);
    }

    public void setDrawerShadow(int v, int v1) {
        this.setDrawerShadow(h.getDrawable(this.getContext(), v), v1);
    }

    public void setDrawerShadow(Drawable drawable0, int v) {
        if(DrawerLayout.P) {
            return;
        }
        if((v & 0x800003) == 0x800003) {
            this.E = drawable0;
            this.l();
            this.invalidate();
            return;
        }
        if((v & 0x800005) == 0x800005) {
            this.F = drawable0;
            this.l();
            this.invalidate();
            return;
        }
        if((v & 3) == 3) {
            this.G = drawable0;
            this.l();
            this.invalidate();
            return;
        }
        if((v & 5) == 5) {
            this.H = drawable0;
            this.l();
            this.invalidate();
        }
    }

    public void setDrawerTitle(int v, CharSequence charSequence0) {
        int v1 = z.getAbsoluteGravity(v, G0.getLayoutDirection(this));
        if(v1 == 3) {
            this.A = charSequence0;
            return;
        }
        if(v1 == 5) {
            this.B = charSequence0;
        }
    }

    public void setScrimColor(int v) {
        this.e = v;
        this.invalidate();
    }

    public void setStatusBarBackground(int v) {
        this.x = v == 0 ? null : h.getDrawable(this.getContext(), v);
        this.invalidate();
    }

    public void setStatusBarBackground(Drawable drawable0) {
        this.x = drawable0;
        this.invalidate();
    }

    public void setStatusBarBackgroundColor(int v) {
        this.x = new ColorDrawable(v);
        this.invalidate();
    }
}

