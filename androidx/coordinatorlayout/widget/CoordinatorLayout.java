package androidx.coordinatorlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View.MeasureSpec;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import android.view.ViewGroup.OnHierarchyChangeListener;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.util.k;
import androidx.core.view.G0;
import androidx.core.view.K1;
import androidx.core.view.X;
import androidx.core.view.Y;
import androidx.core.view.a0;
import androidx.core.view.z;
import androidx.customview.view.AbsSavedState;
import com.kakao.adfit.n.A;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p0.b;
import p0.c;
import q0.d;
import q0.e;
import q0.f;
import q0.g;
import q0.h;
import q0.i;
import q0.j;

public class CoordinatorLayout extends ViewGroup implements X, Y {
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator CREATOR;
        public SparseArray c;

        static {
            SavedState.CREATOR = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
        }

        public SavedState(Parcel parcel0, ClassLoader classLoader0) {
            super(parcel0, classLoader0);
            int v = parcel0.readInt();
            int[] arr_v = new int[v];
            parcel0.readIntArray(arr_v);
            Parcelable[] arr_parcelable = parcel0.readParcelableArray(classLoader0);
            this.c = new SparseArray(v);
            for(int v1 = 0; v1 < v; ++v1) {
                this.c.append(arr_v[v1], arr_parcelable[v1]);
            }
        }

        public SavedState(Parcelable parcelable0) {
            super(parcelable0);
        }

        @Override  // androidx.customview.view.AbsSavedState
        public void writeToParcel(Parcel parcel0, int v) {
            super.writeToParcel(parcel0, v);
            int v2 = this.c == null ? 0 : this.c.size();
            parcel0.writeInt(v2);
            int[] arr_v = new int[v2];
            Parcelable[] arr_parcelable = new Parcelable[v2];
            for(int v1 = 0; v1 < v2; ++v1) {
                arr_v[v1] = this.c.keyAt(v1);
                arr_parcelable[v1] = (Parcelable)this.c.valueAt(v1);
            }
            parcel0.writeIntArray(arr_v);
            parcel0.writeParcelableArray(arr_parcelable, v);
        }
    }

    public final ArrayList b;
    public final i c;
    public final ArrayList d;
    public final ArrayList e;
    public Paint f;
    public final int[] g;
    public final int[] h;
    public boolean i;
    public boolean j;
    public final int[] k;
    public View l;
    public View m;
    public g n;
    public boolean o;
    public K1 p;
    public boolean q;
    public Drawable r;
    public ViewGroup.OnHierarchyChangeListener s;
    public q0.a t;
    public final a0 u;
    public static final String v;
    public static final Class[] w;
    public static final ThreadLocal x;
    public static final h y;
    public static final k z;

    static {
        Package package0 = CoordinatorLayout.class.getPackage();
        CoordinatorLayout.v = package0 == null ? null : package0.getName();
        CoordinatorLayout.y = new h();  // 初始化器: Ljava/lang/Object;-><init>()V
        CoordinatorLayout.w = new Class[]{Context.class, AttributeSet.class};
        CoordinatorLayout.x = new ThreadLocal();
        CoordinatorLayout.z = new k(12);
    }

    public CoordinatorLayout(Context context0) {
        this(context0, null);
    }

    public CoordinatorLayout(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, p0.a.coordinatorLayoutStyle);
    }

    public CoordinatorLayout(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.b = new ArrayList();
        this.c = new i();
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.g = new int[2];
        this.h = new int[2];
        this.u = new a0(this);
        TypedArray typedArray0 = v == 0 ? context0.obtainStyledAttributes(attributeSet0, c.CoordinatorLayout, 0, b.Widget_Support_CoordinatorLayout) : context0.obtainStyledAttributes(attributeSet0, c.CoordinatorLayout, v, 0);
        if(Build.VERSION.SDK_INT >= 29) {
            if(v == 0) {
                A.r(this, context0, c.CoordinatorLayout, attributeSet0, typedArray0, b.Widget_Support_CoordinatorLayout);
            }
            else {
                A.C(this, context0, c.CoordinatorLayout, attributeSet0, typedArray0, v);
            }
        }
        int v2 = typedArray0.getResourceId(c.CoordinatorLayout_keylines, 0);
        if(v2 != 0) {
            Resources resources0 = context0.getResources();
            int[] arr_v = resources0.getIntArray(v2);
            this.k = arr_v;
            float f = resources0.getDisplayMetrics().density;
            for(int v1 = 0; v1 < arr_v.length; ++v1) {
                this.k[v1] = (int)(((float)this.k[v1]) * f);
            }
        }
        this.r = typedArray0.getDrawable(c.CoordinatorLayout_statusBarBackground);
        typedArray0.recycle();
        this.m();
        super.setOnHierarchyChangeListener(new e(this));
        if(G0.getImportantForAccessibility(this) == 0) {
            G0.setImportantForAccessibility(this, 1);
        }
    }

    public static Rect a() {
        Rect rect0 = (Rect)CoordinatorLayout.z.acquire();
        return rect0 == null ? new Rect() : rect0;
    }

    public final void b(f f0, Rect rect0, int v, int v1) {
        int v2 = this.getWidth();
        int v3 = this.getHeight();
        int v4 = Math.max(this.getPaddingLeft() + f0.leftMargin, Math.min(rect0.left, v2 - this.getPaddingRight() - v - f0.rightMargin));
        int v5 = Math.max(this.getPaddingTop() + f0.topMargin, Math.min(rect0.top, v3 - this.getPaddingBottom() - v1 - f0.bottomMargin));
        rect0.set(v4, v5, v + v4, v1 + v5);
    }

    public final void c(View view0, Rect rect0, boolean z) {
        if(!view0.isLayoutRequested() && view0.getVisibility() != 8) {
            if(z) {
                j.getDescendantRect(this, view0, rect0);
                return;
            }
            rect0.set(view0.getLeft(), view0.getTop(), view0.getRight(), view0.getBottom());
            return;
        }
        rect0.setEmpty();
    }

    // 去混淆评级： 低(20)
    @Override  // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        return viewGroup$LayoutParams0 instanceof f && super.checkLayoutParams(viewGroup$LayoutParams0);
    }

    public static void d(int v, Rect rect0, Rect rect1, f f0, int v1, int v2) {
        int v7;
        int v6;
        int v3 = z.getAbsoluteGravity((f0.gravity == 0 ? 17 : f0.gravity), v);
        int v4 = (f0.anchorGravity & 7) == 0 ? f0.anchorGravity | 0x800003 : f0.anchorGravity;
        if((v4 & 0x70) == 0) {
            v4 |= 0x30;
        }
        int v5 = z.getAbsoluteGravity(v4, v);
        switch(v5 & 7) {
            case 1: {
                v6 = rect0.left + rect0.width() / 2;
                break;
            }
            case 5: {
                v6 = rect0.right;
                break;
            }
            default: {
                v6 = rect0.left;
            }
        }
        switch(v5 & 0x70) {
            case 16: {
                v7 = rect0.top + rect0.height() / 2;
                break;
            }
            case 80: {
                v7 = rect0.bottom;
                break;
            }
            default: {
                v7 = rect0.top;
            }
        }
        if((v3 & 7) == 1) {
            v6 -= v1 / 2;
        }
        else if((v3 & 7) != 5) {
            v6 -= v1;
        }
        if((v3 & 0x70) == 16) {
            v7 -= v2 / 2;
        }
        else if((v3 & 0x70) != 80) {
            v7 -= v2;
        }
        rect1.set(v6, v7, v1 + v6, v2 + v7);
    }

    public void dispatchDependentViewsChanged(View view0) {
        List list0 = this.c.getIncomingEdges(view0);
        if(list0 != null && !list0.isEmpty()) {
            for(int v = 0; v < list0.size(); ++v) {
                View view1 = (View)list0.get(v);
                q0.c c0 = ((f)view1.getLayoutParams()).getBehavior();
                if(c0 != null) {
                    c0.onDependentViewChanged(this, view1, view0);
                }
            }
        }
    }

    public boolean doViewsOverlap(View view0, View view1) {
        k k0 = CoordinatorLayout.z;
        boolean z = false;
        if(view0.getVisibility() == 0 && view1.getVisibility() == 0) {
            Rect rect0 = CoordinatorLayout.a();
            this.c(view0, rect0, view0.getParent() != this);
            Rect rect1 = CoordinatorLayout.a();
            this.c(view1, rect1, view1.getParent() != this);
            if(rect0.left <= rect1.right && rect0.top <= rect1.bottom && rect0.right >= rect1.left && rect0.bottom >= rect1.top) {
                z = true;
            }
            rect0.setEmpty();
            k0.release(rect0);
            rect1.setEmpty();
            k0.release(rect1);
            return z;
        }
        return false;
    }

    @Override  // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas0, View view0, long v) {
        boolean z = ((f)view0.getLayoutParams()).a == null;
        return super.drawChild(canvas0, view0, v);
    }

    @Override  // android.view.ViewGroup
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] arr_v = this.getDrawableState();
        Drawable drawable0 = this.r;
        if((drawable0 == null || !drawable0.isStateful() ? false : drawable0.setState(arr_v))) {
            this.invalidate();
        }
    }

    public final int e(int v) {
        int[] arr_v = this.k;
        if(arr_v == null) {
            Log.e("CoordinatorLayout", "No keylines defined for " + this + " - attempted index lookup " + v);
            return 0;
        }
        if(v >= 0 && v < arr_v.length) {
            return arr_v[v];
        }
        Log.e("CoordinatorLayout", "Keyline index " + v + " out of range for " + this);
        return 0;
    }

    public static f f(View view0) {
        f f0 = (f)view0.getLayoutParams();
        if(!f0.b) {
            if(view0 instanceof q0.b) {
                q0.c c0 = ((q0.b)view0).getBehavior();
                if(c0 == null) {
                    Log.e("CoordinatorLayout", "Attached behavior class is null");
                }
                f0.setBehavior(c0);
                f0.b = true;
                return f0;
            }
            Class class0 = view0.getClass();
            d d0 = null;
            while(class0 != null) {
                d0 = (d)class0.getAnnotation(d.class);
                if(d0 != null) {
                    break;
                }
                class0 = class0.getSuperclass();
            }
            if(d0 != null) {
                try {
                    f0.setBehavior(((q0.c)d0.value().getDeclaredConstructor(null).newInstance(null)));
                }
                catch(Exception exception0) {
                    Log.e("CoordinatorLayout", "Default behavior class " + d0.value().getName() + " could not be instantiated. Did you forget a default constructor?", exception0);
                }
            }
            f0.b = true;
        }
        return f0;
    }

    public final void g(int v) {
        int v5;
        Rect rect3;
        int v4;
        ArrayList arrayList1;
        boolean z2;
        int v27;
        int v24;
        boolean z1;
        boolean z;
        int v13;
        f f3;
        k k1;
        Rect rect7;
        View view2;
        f f2;
        int v11;
        int v9;
        int v7;
        ArrayList arrayList2;
        k k0;
        int v1 = G0.getLayoutDirection(this);
        ArrayList arrayList0 = this.b;
        int v2 = arrayList0.size();
        Rect rect0 = CoordinatorLayout.a();
        Rect rect1 = CoordinatorLayout.a();
        Rect rect2 = CoordinatorLayout.a();
        int v3 = 0;
        while(true) {
            k0 = CoordinatorLayout.z;
            if(v3 >= v2) {
                break;
            }
            View view0 = (View)arrayList0.get(v3);
            f f0 = (f)view0.getLayoutParams();
            if(v != 0 || view0.getVisibility() != 8) {
                int v6 = 0;
                while(v6 < v3) {
                    View view1 = (View)arrayList0.get(v6);
                    if(f0.g == view1) {
                        f f1 = (f)view0.getLayoutParams();
                        if(f1.f != null) {
                            Rect rect4 = CoordinatorLayout.a();
                            Rect rect5 = CoordinatorLayout.a();
                            arrayList2 = arrayList0;
                            Rect rect6 = CoordinatorLayout.a();
                            v7 = v6;
                            j.getDescendantRect(this, f1.f, rect4);
                            this.c(view0, rect5, false);
                            int v8 = view0.getMeasuredWidth();
                            v9 = v2;
                            int v10 = view0.getMeasuredHeight();
                            v11 = v3;
                            int v12 = v8;
                            f2 = f0;
                            view2 = view0;
                            rect7 = rect2;
                            k1 = k0;
                            CoordinatorLayout.d(v1, rect4, rect6, f1, v12, v10);
                            if(rect6.left != rect5.left || rect6.top != rect5.top) {
                                f3 = f1;
                                v13 = v12;
                                z = true;
                            }
                            else {
                                f3 = f1;
                                v13 = v12;
                                z = false;
                            }
                            this.b(f3, rect6, v13, v10);
                            int v14 = rect6.left - rect5.left;
                            int v15 = rect6.top - rect5.top;
                            if(v14 != 0) {
                                G0.offsetLeftAndRight(view2, v14);
                            }
                            if(v15 != 0) {
                                G0.offsetTopAndBottom(view2, v15);
                            }
                            if(z) {
                                q0.c c0 = f3.getBehavior();
                                if(c0 != null) {
                                    c0.onDependentViewChanged(this, view2, f3.f);
                                }
                            }
                            rect4.setEmpty();
                            k1.release(rect4);
                            rect5.setEmpty();
                            k1.release(rect5);
                            rect6.setEmpty();
                            k1.release(rect6);
                        }
                    }
                    else {
                        v7 = v6;
                        f2 = f0;
                        arrayList2 = arrayList0;
                        v9 = v2;
                        rect7 = rect2;
                        v11 = v3;
                        view2 = view0;
                        k1 = k0;
                    }
                    v6 = v7 + 1;
                    k0 = k1;
                    view0 = view2;
                    arrayList0 = arrayList2;
                    v2 = v9;
                    v3 = v11;
                    f0 = f2;
                    rect2 = rect7;
                }
                ArrayList arrayList3 = arrayList0;
                v5 = v3;
                View view3 = view0;
                this.c(view3, rect1, true);
                if(f0.insetEdge != 0 && !rect1.isEmpty()) {
                    int v16 = z.getAbsoluteGravity(f0.insetEdge, v1);
                    switch(v16 & 0x70) {
                        case 0x30: {
                            rect0.top = Math.max(rect0.top, rect1.bottom);
                            break;
                        }
                        case 80: {
                            rect0.bottom = Math.max(rect0.bottom, this.getHeight() - rect1.top);
                        }
                    }
                    switch(v16 & 7) {
                        case 3: {
                            rect0.left = Math.max(rect0.left, rect1.right);
                            break;
                        }
                        case 5: {
                            rect0.right = Math.max(rect0.right, this.getWidth() - rect1.left);
                        }
                    }
                }
                if(f0.dodgeInsetEdges != 0 && view3.getVisibility() == 0 && G0.isLaidOut(view3) && view3.getWidth() > 0 && view3.getHeight() > 0) {
                    f f4 = (f)view3.getLayoutParams();
                    q0.c c1 = f4.getBehavior();
                    Rect rect8 = CoordinatorLayout.a();
                    Rect rect9 = CoordinatorLayout.a();
                    rect9.set(view3.getLeft(), view3.getTop(), view3.getRight(), view3.getBottom());
                    if(c1 == null || !c1.getInsetDodgeRect(this, view3, rect8)) {
                        rect8.set(rect9);
                    }
                    else if(!rect9.contains(rect8)) {
                        throw new IllegalArgumentException("Rect should be within the child\'s bounds. Rect:" + rect8.toShortString() + " | Bounds:" + rect9.toShortString());
                    }
                    rect9.setEmpty();
                    k0.release(rect9);
                    if(!rect8.isEmpty()) {
                        int v17 = z.getAbsoluteGravity(f4.dodgeInsetEdges, v1);
                        if((v17 & 0x30) == 0x30) {
                            int v18 = rect8.top - f4.topMargin - f4.e;
                            int v19 = rect0.top;
                            if(v18 < v19) {
                                CoordinatorLayout.l(v19 - v18, view3);
                                z1 = true;
                            }
                        }
                        else {
                            z1 = false;
                        }
                        if((v17 & 80) == 80) {
                            int v20 = this.getHeight() - rect8.bottom - f4.bottomMargin + f4.e;
                            int v21 = rect0.bottom;
                            if(v20 < v21) {
                                CoordinatorLayout.l(v20 - v21, view3);
                                z1 = true;
                            }
                        }
                        if(!z1) {
                            CoordinatorLayout.l(0, view3);
                        }
                        if((v17 & 3) == 3) {
                            int v22 = rect8.left - f4.leftMargin - f4.d;
                            int v23 = rect0.left;
                            if(v22 < v23) {
                                CoordinatorLayout.k(v23 - v22, view3);
                                v24 = 1;
                            }
                        }
                        else {
                            v24 = 0;
                        }
                        if((v17 & 5) == 5) {
                            int v25 = this.getWidth() - rect8.right - f4.rightMargin + f4.d;
                            int v26 = rect0.right;
                            if(v25 < v26) {
                                CoordinatorLayout.k(v25 - v26, view3);
                                v27 = 1;
                            }
                        }
                        else {
                            v27 = v24;
                        }
                        if(v27 == 0) {
                            CoordinatorLayout.k(0, view3);
                        }
                    }
                    rect8.setEmpty();
                    k0.release(rect8);
                }
                if(v == 2) {
                label_161:
                    rect3 = rect2;
                }
                else {
                    rect3 = rect2;
                    rect3.set(((f)view3.getLayoutParams()).l);
                    if(rect3.equals(rect1)) {
                        arrayList1 = arrayList3;
                        v4 = v2;
                        goto label_183;
                    }
                    else {
                        ((f)view3.getLayoutParams()).l.set(rect1);
                        goto label_162;
                    }
                    goto label_161;
                }
            label_162:
                int v28 = v5 + 1;
                v4 = v2;
                while(true) {
                    arrayList1 = arrayList3;
                    if(v28 >= v4) {
                        break;
                    }
                    View view4 = (View)arrayList1.get(v28);
                    f f5 = (f)view4.getLayoutParams();
                    q0.c c2 = f5.getBehavior();
                    if(c2 != null && c2.layoutDependsOn(this, view4, view3)) {
                        if(v != 0 || !f5.k) {
                            if(v == 2) {
                                c2.onDependentViewRemoved(this, view4, view3);
                                z2 = true;
                            }
                            else {
                                z2 = c2.onDependentViewChanged(this, view4, view3);
                            }
                            if(v == 1) {
                                f5.k = z2;
                            }
                        }
                        else {
                            f5.k = false;
                        }
                    }
                    ++v28;
                    arrayList3 = arrayList1;
                }
            }
            else {
                arrayList1 = arrayList0;
                v4 = v2;
                rect3 = rect2;
                v5 = v3;
            }
        label_183:
            v3 = v5 + 1;
            rect2 = rect3;
            v2 = v4;
            arrayList0 = arrayList1;
        }
        rect0.setEmpty();
        k0.release(rect0);
        rect1.setEmpty();
        k0.release(rect1);
        rect2.setEmpty();
        k0.release(rect2);
    }

    @Override  // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new f(-2, -2);
    }

    @Override  // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet0) {
        return this.generateLayoutParams(attributeSet0);
    }

    @Override  // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        if(viewGroup$LayoutParams0 instanceof f) {
            return new f(((f)viewGroup$LayoutParams0));
        }
        return viewGroup$LayoutParams0 instanceof ViewGroup.MarginLayoutParams ? new f(((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0)) : new f(viewGroup$LayoutParams0);
    }

    public f generateLayoutParams(AttributeSet attributeSet0) {
        return new f(this.getContext(), attributeSet0);
    }

    public List getDependencies(View view0) {
        List list0 = this.c.getOutgoingEdges(view0);
        List list1 = this.e;
        ((ArrayList)list1).clear();
        if(list0 != null) {
            ((ArrayList)list1).addAll(list0);
        }
        return list1;
    }

    public final List getDependencySortedChildren() {
        this.i();
        return Collections.unmodifiableList(this.b);
    }

    public List getDependents(View view0) {
        List list0 = this.c.getIncomingEdges(view0);
        List list1 = this.e;
        ((ArrayList)list1).clear();
        if(list0 != null) {
            ((ArrayList)list1).addAll(list0);
        }
        return list1;
    }

    public final K1 getLastWindowInsets() {
        return this.p;
    }

    @Override  // android.view.ViewGroup, androidx.core.view.X, androidx.core.view.Y
    public int getNestedScrollAxes() {
        return this.u.getNestedScrollAxes();
    }

    public Drawable getStatusBarBackground() {
        return this.r;
    }

    @Override  // android.view.View
    public int getSuggestedMinimumHeight() {
        int v = super.getSuggestedMinimumHeight();
        int v1 = this.getPaddingTop();
        return Math.max(v, this.getPaddingBottom() + v1);
    }

    @Override  // android.view.View
    public int getSuggestedMinimumWidth() {
        int v = super.getSuggestedMinimumWidth();
        int v1 = this.getPaddingLeft();
        return Math.max(v, this.getPaddingRight() + v1);
    }

    public final boolean h(MotionEvent motionEvent0, int v) {
        int v9;
        int v1 = motionEvent0.getActionMasked();
        ArrayList arrayList0 = this.d;
        arrayList0.clear();
        boolean z = this.isChildrenDrawingOrderEnabled();
        int v2 = this.getChildCount();
        for(int v3 = v2 - 1; v3 >= 0; --v3) {
            arrayList0.add(this.getChildAt((z ? this.getChildDrawingOrder(v2, v3) : v3)));
        }
        h h0 = CoordinatorLayout.y;
        if(h0 != null) {
            Collections.sort(arrayList0, h0);
        }
        int v4 = arrayList0.size();
        MotionEvent motionEvent1 = null;
        boolean z1 = false;
        int v6 = 0;
        for(int v5 = 0; v5 < v4; ++v5) {
            View view0 = (View)arrayList0.get(v5);
            f f0 = (f)view0.getLayoutParams();
            q0.c c0 = f0.getBehavior();
            int v7 = 1;
            if(!z1 && v6 == 0 || v1 == 0) {
                if(!z1 && c0 != null) {
                    switch(v) {
                        case 0: {
                            z1 = c0.onInterceptTouchEvent(this, view0, motionEvent0);
                            break;
                        }
                        case 1: {
                            z1 = c0.onTouchEvent(this, view0, motionEvent0);
                        }
                    }
                    if(z1) {
                        this.l = view0;
                    }
                }
                q0.c c1 = f0.a;
                if(c1 == null) {
                    f0.h = false;
                }
                boolean z2 = f0.h;
                if(z2) {
                    v9 = 1;
                }
                else {
                    v9 = c1 == null ? false : c1.blocksInteractionBelow(this, view0);
                    f0.h = v9;
                }
                if(v9 == 0 || z2) {
                    v7 = 0;
                }
                if(v9 != 0 && v7 == 0) {
                    break;
                }
                v6 = v7;
            }
            else if(c0 != null) {
                if(motionEvent1 == null) {
                    long v8 = SystemClock.uptimeMillis();
                    motionEvent1 = MotionEvent.obtain(v8, v8, 3, 0.0f, 0.0f, 0);
                }
                switch(v) {
                    case 0: {
                        c0.onInterceptTouchEvent(this, view0, motionEvent1);
                        break;
                    }
                    case 1: {
                        c0.onTouchEvent(this, view0, motionEvent1);
                    }
                }
            }
        }
        arrayList0.clear();
        return z1;
    }

    public final void i() {
        ArrayList arrayList0 = this.b;
        arrayList0.clear();
        i i0 = this.c;
        i0.clear();
        int v = this.getChildCount();
        int v1 = 0;
        while(v1 < v) {
            View view0 = this.getChildAt(v1);
            f f0 = CoordinatorLayout.f(view0);
            if(f0.c == -1) {
                f0.g = null;
                f0.f = null;
            }
            else {
                if(f0.f != null && f0.f.getId() == f0.c) {
                    View view1 = f0.f;
                    ViewParent viewParent0 = view1.getParent();
                    while(viewParent0 != this) {
                        if(viewParent0 != null && viewParent0 != view0) {
                            if(viewParent0 instanceof View) {
                                view1 = (View)viewParent0;
                            }
                            viewParent0 = viewParent0.getParent();
                            continue;
                        }
                        f0.g = null;
                        f0.f = null;
                        goto label_27;
                    }
                    f0.g = view1;
                    goto label_53;
                }
            label_27:
                View view2 = this.findViewById(f0.c);
                f0.f = view2;
                if(view2 == null) {
                    if(!this.isInEditMode()) {
                        throw new IllegalStateException("Could not find CoordinatorLayout descendant view with id " + this.getResources().getResourceName(f0.c) + " to anchor view " + view0);
                    }
                    f0.g = null;
                    f0.f = null;
                }
                else if(view2 == this) {
                    if(!this.isInEditMode()) {
                        throw new IllegalStateException("View can not be anchored to the the parent CoordinatorLayout");
                    }
                    f0.g = null;
                    f0.f = null;
                }
                else {
                    ViewParent viewParent1 = view2.getParent();
                    while(viewParent1 != this && viewParent1 != null) {
                        if(viewParent1 == view0) {
                            if(!this.isInEditMode()) {
                                throw new IllegalStateException("Anchor must not be a descendant of the anchored view");
                            }
                            f0.g = null;
                            f0.f = null;
                            goto label_53;
                        }
                        if(viewParent1 instanceof View) {
                            view2 = (View)viewParent1;
                        }
                        viewParent1 = viewParent1.getParent();
                    }
                    f0.g = view2;
                }
            }
        label_53:
            i0.addNode(view0);
            int v2 = 0;
            while(v2 < v) {
                if(v2 != v1) {
                    View view3 = this.getChildAt(v2);
                    if(view3 == f0.g) {
                    label_62:
                        if(!i0.contains(view3)) {
                            i0.addNode(view3);
                        }
                        i0.addEdge(view3, view0);
                    }
                    else {
                        int v3 = G0.getLayoutDirection(this);
                        int v4 = z.getAbsoluteGravity(((f)view3.getLayoutParams()).insetEdge, v3);
                        if(v4 != 0 && (z.getAbsoluteGravity(f0.dodgeInsetEdges, v3) & v4) == v4 || f0.a != null && f0.a.layoutDependsOn(this, view0, view3)) {
                            goto label_62;
                        }
                    }
                }
                ++v2;
            }
            ++v1;
        }
        arrayList0.addAll(i0.getSortedList());
        Collections.reverse(arrayList0);
    }

    public boolean isPointInChildBounds(View view0, int v, int v1) {
        boolean z;
        k k0 = CoordinatorLayout.z;
        Rect rect0 = CoordinatorLayout.a();
        j.getDescendantRect(this, view0, rect0);
        try {
            z = rect0.contains(v, v1);
        }
        catch(Throwable throwable0) {
            rect0.setEmpty();
            k0.release(rect0);
            throw throwable0;
        }
        rect0.setEmpty();
        k0.release(rect0);
        return z;
    }

    public final void j(boolean z) {
        int v = this.getChildCount();
        for(int v1 = 0; v1 < v; ++v1) {
            View view0 = this.getChildAt(v1);
            q0.c c0 = ((f)view0.getLayoutParams()).getBehavior();
            if(c0 != null) {
                long v2 = SystemClock.uptimeMillis();
                MotionEvent motionEvent0 = MotionEvent.obtain(v2, v2, 3, 0.0f, 0.0f, 0);
                if(z) {
                    c0.onInterceptTouchEvent(this, view0, motionEvent0);
                }
                else {
                    c0.onTouchEvent(this, view0, motionEvent0);
                }
                motionEvent0.recycle();
            }
        }
        for(int v3 = 0; v3 < v; ++v3) {
            ((f)this.getChildAt(v3).getLayoutParams()).h = false;
        }
        this.l = null;
        this.i = false;
    }

    public static void k(int v, View view0) {
        f f0 = (f)view0.getLayoutParams();
        int v1 = f0.d;
        if(v1 != v) {
            G0.offsetLeftAndRight(view0, v - v1);
            f0.d = v;
        }
    }

    public static void l(int v, View view0) {
        f f0 = (f)view0.getLayoutParams();
        int v1 = f0.e;
        if(v1 != v) {
            G0.offsetTopAndBottom(view0, v - v1);
            f0.e = v;
        }
    }

    public final void m() {
        if(G0.getFitsSystemWindows(this)) {
            if(this.t == null) {
                this.t = new q0.a(this);
            }
            G0.setOnApplyWindowInsetsListener(this, this.t);
            this.setSystemUiVisibility(0x500);
            return;
        }
        G0.setOnApplyWindowInsetsListener(this, null);
    }

    @Override  // android.view.ViewGroup
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.j(false);
        if(this.o) {
            if(this.n == null) {
                this.n = new g(this);
            }
            this.getViewTreeObserver().addOnPreDrawListener(this.n);
        }
        if(this.p == null && G0.getFitsSystemWindows(this)) {
            G0.requestApplyInsets(this);
        }
        this.j = true;
    }

    @Override  // android.view.ViewGroup
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.j(false);
        if(this.o && this.n != null) {
            this.getViewTreeObserver().removeOnPreDrawListener(this.n);
        }
        View view0 = this.m;
        if(view0 != null) {
            this.onStopNestedScroll(view0);
        }
        this.j = false;
    }

    @Override  // android.view.View
    public void onDraw(Canvas canvas0) {
        super.onDraw(canvas0);
        if(this.q && this.r != null) {
            int v = this.p == null ? 0 : this.p.getSystemWindowInsetTop();
            if(v > 0) {
                this.r.setBounds(0, 0, this.getWidth(), v);
                this.r.draw(canvas0);
            }
        }
    }

    @Override  // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent0) {
        int v = motionEvent0.getActionMasked();
        if(v == 0) {
            this.j(true);
        }
        boolean z = this.h(motionEvent0, 0);
        if(v == 1 || v == 3) {
            this.j(true);
        }
        return z;
    }

    @Override  // android.view.ViewGroup
    public final void onLayout(boolean z, int v, int v1, int v2, int v3) {
        int v4 = G0.getLayoutDirection(this);
        ArrayList arrayList0 = this.b;
        int v5 = arrayList0.size();
        for(int v6 = 0; v6 < v5; ++v6) {
            View view0 = (View)arrayList0.get(v6);
            if(view0.getVisibility() != 8) {
                q0.c c0 = ((f)view0.getLayoutParams()).getBehavior();
                if(c0 == null || !c0.onLayoutChild(this, view0, v4)) {
                    this.onLayoutChild(view0, v4);
                }
            }
        }
    }

    public void onLayoutChild(View view0, int v) {
        int v10;
        f f0 = (f)view0.getLayoutParams();
        View view1 = f0.f;
        if(view1 == null && f0.c != -1) {
            throw new IllegalStateException("An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete.");
        }
        k k0 = CoordinatorLayout.z;
        if(view1 != null) {
            Rect rect0 = CoordinatorLayout.a();
            Rect rect1 = CoordinatorLayout.a();
            try {
                j.getDescendantRect(this, view1, rect0);
                f f1 = (f)view0.getLayoutParams();
                int v1 = view0.getMeasuredWidth();
                int v2 = view0.getMeasuredHeight();
                CoordinatorLayout.d(v, rect0, rect1, f1, v1, v2);
                this.b(f1, rect1, v1, v2);
                view0.layout(rect1.left, rect1.top, rect1.right, rect1.bottom);
            }
            catch(Throwable throwable0) {
                rect0.setEmpty();
                k0.release(rect0);
                rect1.setEmpty();
                k0.release(rect1);
                throw throwable0;
            }
            rect0.setEmpty();
            k0.release(rect0);
            rect1.setEmpty();
            k0.release(rect1);
            return;
        }
        int v3 = f0.keyline;
        if(v3 >= 0) {
            f f2 = (f)view0.getLayoutParams();
            int v4 = z.getAbsoluteGravity((f2.gravity == 0 ? 0x800035 : f2.gravity), v);
            int v5 = this.getWidth();
            int v6 = this.getHeight();
            int v7 = view0.getMeasuredWidth();
            int v8 = view0.getMeasuredHeight();
            if(v == 1) {
                v3 = v5 - v3;
            }
            int v9 = this.e(v3) - v7;
            switch(v4 & 7) {
                case 1: {
                    v9 += v7 / 2;
                    break;
                }
                case 5: {
                    v9 += v7;
                }
            }
            switch(v4 & 0x70) {
                case 16: {
                    v10 = v8 / 2;
                    break;
                }
                case 80: {
                    v10 = v8;
                    break;
                }
                default: {
                    v10 = 0;
                }
            }
            int v11 = Math.max(this.getPaddingLeft() + f2.leftMargin, Math.min(v9, v5 - this.getPaddingRight() - v7 - f2.rightMargin));
            int v12 = Math.max(this.getPaddingTop() + f2.topMargin, Math.min(v10, v6 - this.getPaddingBottom() - v8 - f2.bottomMargin));
            view0.layout(v11, v12, v7 + v11, v8 + v12);
            return;
        }
        f f3 = (f)view0.getLayoutParams();
        Rect rect2 = CoordinatorLayout.a();
        rect2.set(this.getPaddingLeft() + f3.leftMargin, this.getPaddingTop() + f3.topMargin, this.getWidth() - this.getPaddingRight() - f3.rightMargin, this.getHeight() - this.getPaddingBottom() - f3.bottomMargin);
        if(this.p != null && G0.getFitsSystemWindows(this) && !G0.getFitsSystemWindows(view0)) {
            int v13 = rect2.left;
            rect2.left = this.p.getSystemWindowInsetLeft() + v13;
            int v14 = rect2.top;
            rect2.top = this.p.getSystemWindowInsetTop() + v14;
            rect2.right -= this.p.getSystemWindowInsetRight();
            rect2.bottom -= this.p.getSystemWindowInsetBottom();
        }
        Rect rect3 = CoordinatorLayout.a();
        int v15 = (f3.gravity & 7) == 0 ? f3.gravity | 0x800003 : f3.gravity;
        if((v15 & 0x70) == 0) {
            v15 |= 0x30;
        }
        z.apply(v15, view0.getMeasuredWidth(), view0.getMeasuredHeight(), rect2, rect3, v);
        view0.layout(rect3.left, rect3.top, rect3.right, rect3.bottom);
        rect2.setEmpty();
        k0.release(rect2);
        rect3.setEmpty();
        k0.release(rect3);
    }

    @Override  // android.view.View
    public final void onMeasure(int v, int v1) {
        int v35;
        int v34;
        int v33;
        int v32;
        int v31;
        int v26;
        int v24;
        ArrayList arrayList1;
        int v21;
        int v20;
        this.i();
        int v2 = this.getChildCount();
        for(int v3 = 0; true; ++v3) {
            boolean z = false;
            if(v3 >= v2) {
                break;
            }
            View view0 = this.getChildAt(v3);
            if(this.c.hasOutgoingEdges(view0)) {
                z = true;
                break;
            }
        }
        if(z != this.o) {
            if(z) {
                if(this.j) {
                    if(this.n == null) {
                        this.n = new g(this);
                    }
                    this.getViewTreeObserver().addOnPreDrawListener(this.n);
                }
                this.o = true;
            }
            else {
                if(this.j && this.n != null) {
                    this.getViewTreeObserver().removeOnPreDrawListener(this.n);
                }
                this.o = false;
            }
        }
        int v4 = this.getPaddingLeft();
        int v5 = this.getPaddingTop();
        int v6 = this.getPaddingRight();
        int v7 = this.getPaddingBottom();
        int v8 = G0.getLayoutDirection(this);
        int v9 = View.MeasureSpec.getMode(v);
        int v10 = View.MeasureSpec.getSize(v);
        int v11 = View.MeasureSpec.getMode(v1);
        int v12 = View.MeasureSpec.getSize(v1);
        int v13 = this.getSuggestedMinimumWidth();
        int v14 = this.getSuggestedMinimumHeight();
        boolean z1 = this.p != null && G0.getFitsSystemWindows(this);
        ArrayList arrayList0 = this.b;
        int v15 = arrayList0.size();
        int v16 = v13;
        int v17 = v14;
        int v18 = 0;
        int v19 = 0;
        while(v19 < v15) {
            View view1 = (View)arrayList0.get(v19);
            if(view1.getVisibility() == 8) {
                v20 = v19;
                v21 = v15;
                arrayList1 = arrayList0;
            }
            else {
                f f0 = (f)view1.getLayoutParams();
                int v22 = f0.keyline;
                if(v22 < 0 || v9 == 0) {
                    v24 = v18;
                    v20 = v19;
                }
                else {
                    int v23 = this.e(v22);
                    v24 = v18;
                    int v25 = z.getAbsoluteGravity((f0.gravity == 0 ? 0x800035 : f0.gravity), v8) & 7;
                    v20 = v19;
                    if(v25 == 3 && v8 != 1 || v25 == 5 && v8 == 1) {
                        v26 = Math.max(0, v10 - v6 - v23);
                        goto label_64;
                    }
                    else if(v25 == 5 && v8 != 1 || v25 == 3 && v8 == 1) {
                        v26 = Math.max(0, v23 - v4);
                        goto label_64;
                    }
                }
                v26 = 0;
            label_64:
                if(!z1 || G0.getFitsSystemWindows(view1)) {
                    v31 = v;
                    v32 = v1;
                }
                else {
                    int v27 = this.p.getSystemWindowInsetLeft();
                    int v28 = this.p.getSystemWindowInsetRight();
                    int v29 = this.p.getSystemWindowInsetTop();
                    int v30 = this.p.getSystemWindowInsetBottom();
                    v31 = View.MeasureSpec.makeMeasureSpec(v10 - (v28 + v27), v9);
                    v32 = View.MeasureSpec.makeMeasureSpec(v12 - (v30 + v29), v11);
                }
                q0.c c0 = f0.getBehavior();
                if(c0 == null) {
                    v34 = v17;
                    v35 = v16;
                    v21 = v15;
                    arrayList1 = arrayList0;
                    v33 = v24;
                    this.onMeasureChild(view1, v31, v26, v32, 0);
                }
                else {
                    v33 = v24;
                    v34 = v17;
                    v35 = v16;
                    v21 = v15;
                    arrayList1 = arrayList0;
                    if(!c0.onMeasureChild(this, view1, v31, v26, v32, 0)) {
                        this.onMeasureChild(view1, v31, v26, v32, 0);
                    }
                }
                v16 = Math.max(v35, view1.getMeasuredWidth() + (v4 + v6) + f0.leftMargin + f0.rightMargin);
                v17 = Math.max(v34, view1.getMeasuredHeight() + (v5 + v7) + f0.topMargin + f0.bottomMargin);
                v18 = View.combineMeasuredStates(v33, view1.getMeasuredState());
            }
            v19 = v20 + 1;
            v15 = v21;
            arrayList0 = arrayList1;
        }
        this.setMeasuredDimension(View.resolveSizeAndState(v16, v, 0xFF000000 & v18), View.resolveSizeAndState(v17, v1, v18 << 16));
    }

    public void onMeasureChild(View view0, int v, int v1, int v2, int v3) {
        this.measureChildWithMargins(view0, v, v1, v2, v3);
    }

    @Override  // android.view.ViewGroup, androidx.core.view.X, androidx.core.view.Y
    public boolean onNestedFling(View view0, float f, float f1, boolean z) {
        int v = this.getChildCount();
        for(int v1 = 0; v1 < v; ++v1) {
            View view1 = this.getChildAt(v1);
            if(view1.getVisibility() != 8) {
                boolean z1 = !((f)view1.getLayoutParams()).a(0);
            }
        }
        return false;
    }

    @Override  // android.view.ViewGroup, androidx.core.view.X, androidx.core.view.Y
    public boolean onNestedPreFling(View view0, float f, float f1) {
        int v = this.getChildCount();
        boolean z = false;
        for(int v1 = 0; v1 < v; ++v1) {
            View view1 = this.getChildAt(v1);
            if(view1.getVisibility() != 8) {
                f f2 = (f)view1.getLayoutParams();
                if(f2.a(0)) {
                    q0.c c0 = f2.getBehavior();
                    if(c0 != null) {
                        z |= c0.onNestedPreFling(this, view1, view0, f, f1);
                    }
                }
            }
        }
        return z;
    }

    @Override  // android.view.ViewGroup, androidx.core.view.X, androidx.core.view.Y
    public void onNestedPreScroll(View view0, int v, int v1, int[] arr_v) {
        this.onNestedPreScroll(view0, v, v1, arr_v, 0);
    }

    @Override  // androidx.core.view.X, androidx.core.view.Y
    public void onNestedPreScroll(View view0, int v, int v1, int[] arr_v, int v2) {
        int v3 = this.getChildCount();
        boolean z = false;
        int v5 = 0;
        int v6 = 0;
        for(int v4 = 0; v4 < v3; ++v4) {
            View view1 = this.getChildAt(v4);
            if(view1.getVisibility() != 8) {
                f f0 = (f)view1.getLayoutParams();
                if(f0.a(v2)) {
                    q0.c c0 = f0.getBehavior();
                    if(c0 != null) {
                        this.g[0] = 0;
                        this.g[1] = 0;
                        c0.onNestedPreScroll(this, view1, view0, v, v1, this.g, v2);
                        v5 = v <= 0 ? Math.min(v5, this.g[0]) : Math.max(v5, this.g[0]);
                        v6 = v1 <= 0 ? Math.min(v6, this.g[1]) : Math.max(v6, this.g[1]);
                        z = true;
                    }
                }
            }
        }
        arr_v[0] = v5;
        arr_v[1] = v6;
        if(z) {
            this.g(1);
        }
    }

    @Override  // android.view.ViewGroup, androidx.core.view.X, androidx.core.view.Y
    public void onNestedScroll(View view0, int v, int v1, int v2, int v3) {
        this.onNestedScroll(view0, v, v1, v2, v3, 0);
    }

    @Override  // androidx.core.view.X, androidx.core.view.Y
    public void onNestedScroll(View view0, int v, int v1, int v2, int v3, int v4) {
        this.onNestedScroll(view0, v, v1, v2, v3, 0, this.h);
    }

    @Override  // androidx.core.view.Y
    public void onNestedScroll(View view0, int v, int v1, int v2, int v3, int v4, int[] arr_v) {
        int v5 = this.getChildCount();
        boolean z = false;
        int v7 = 0;
        int v8 = 0;
        for(int v6 = 0; v6 < v5; ++v6) {
            View view1 = this.getChildAt(v6);
            if(view1.getVisibility() != 8) {
                f f0 = (f)view1.getLayoutParams();
                if(f0.a(v4)) {
                    q0.c c0 = f0.getBehavior();
                    if(c0 != null) {
                        this.g[0] = 0;
                        this.g[1] = 0;
                        c0.onNestedScroll(this, view1, view0, v, v1, v2, v3, v4, this.g);
                        v7 = v2 <= 0 ? Math.min(v7, this.g[0]) : Math.max(v7, this.g[0]);
                        v8 = v3 <= 0 ? Math.min(v8, this.g[1]) : Math.max(v8, this.g[1]);
                        z = true;
                    }
                }
            }
        }
        arr_v[0] += v7;
        arr_v[1] += v8;
        if(z) {
            this.g(1);
        }
    }

    @Override  // android.view.ViewGroup, androidx.core.view.X, androidx.core.view.Y
    public void onNestedScrollAccepted(View view0, View view1, int v) {
        this.onNestedScrollAccepted(view0, view1, v, 0);
    }

    @Override  // androidx.core.view.X, androidx.core.view.Y
    public void onNestedScrollAccepted(View view0, View view1, int v, int v1) {
        this.u.onNestedScrollAccepted(view0, view1, v, v1);
        this.m = view1;
        int v2 = this.getChildCount();
        for(int v3 = 0; v3 < v2; ++v3) {
            View view2 = this.getChildAt(v3);
            f f0 = (f)view2.getLayoutParams();
            if(f0.a(v1)) {
                q0.c c0 = f0.getBehavior();
                if(c0 != null) {
                    c0.onNestedScrollAccepted(this, view2, view0, view1, v, v1);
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
        SparseArray sparseArray0 = ((SavedState)parcelable0).c;
        int v = this.getChildCount();
        for(int v1 = 0; v1 < v; ++v1) {
            View view0 = this.getChildAt(v1);
            int v2 = view0.getId();
            q0.c c0 = CoordinatorLayout.f(view0).getBehavior();
            if(v2 != -1 && c0 != null) {
                Parcelable parcelable1 = (Parcelable)sparseArray0.get(v2);
                if(parcelable1 != null) {
                    c0.onRestoreInstanceState(this, view0, parcelable1);
                }
            }
        }
    }

    @Override  // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable parcelable0 = new SavedState(super.onSaveInstanceState());
        SparseArray sparseArray0 = new SparseArray();
        int v = this.getChildCount();
        for(int v1 = 0; v1 < v; ++v1) {
            View view0 = this.getChildAt(v1);
            int v2 = view0.getId();
            q0.c c0 = ((f)view0.getLayoutParams()).getBehavior();
            if(v2 != -1 && c0 != null) {
                Parcelable parcelable1 = c0.onSaveInstanceState(this, view0);
                if(parcelable1 != null) {
                    sparseArray0.append(v2, parcelable1);
                }
            }
        }
        parcelable0.c = sparseArray0;
        return parcelable0;
    }

    @Override  // android.view.ViewGroup, androidx.core.view.X, androidx.core.view.Y
    public boolean onStartNestedScroll(View view0, View view1, int v) {
        return this.onStartNestedScroll(view0, view1, v, 0);
    }

    @Override  // androidx.core.view.X, androidx.core.view.Y
    public boolean onStartNestedScroll(View view0, View view1, int v, int v1) {
        int v2 = this.getChildCount();
        boolean z = false;
        for(int v3 = 0; v3 < v2; ++v3) {
            View view2 = this.getChildAt(v3);
            if(view2.getVisibility() != 8) {
                f f0 = (f)view2.getLayoutParams();
                q0.c c0 = f0.getBehavior();
                if(c0 == null) {
                    switch(v1) {
                        case 0: {
                            f0.i = false;
                            break;
                        }
                        case 1: {
                            f0.j = false;
                        }
                    }
                }
                else {
                    boolean z1 = c0.onStartNestedScroll(this, view2, view0, view1, v, v1);
                    z |= z1;
                    switch(v1) {
                        case 0: {
                            f0.i = z1;
                            break;
                        }
                        case 1: {
                            f0.j = z1;
                        }
                    }
                }
            }
        }
        return z;
    }

    @Override  // android.view.ViewGroup, androidx.core.view.X, androidx.core.view.Y
    public void onStopNestedScroll(View view0) {
        this.onStopNestedScroll(view0, 0);
    }

    @Override  // androidx.core.view.X, androidx.core.view.Y
    public void onStopNestedScroll(View view0, int v) {
        this.u.onStopNestedScroll(view0, v);
        int v1 = this.getChildCount();
        for(int v2 = 0; v2 < v1; ++v2) {
            View view1 = this.getChildAt(v2);
            f f0 = (f)view1.getLayoutParams();
            if(f0.a(v)) {
                q0.c c0 = f0.getBehavior();
                if(c0 != null) {
                    c0.onStopNestedScroll(this, view1, view0, v);
                }
                switch(v) {
                    case 0: {
                        f0.i = false;
                        break;
                    }
                    case 1: {
                        f0.j = false;
                    }
                }
                f0.k = false;
            }
        }
        this.m = null;
    }

    @Override  // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent0) {
        boolean z1;
        boolean z;
        int v = motionEvent0.getActionMasked();
        if(this.l == null) {
            z = this.h(motionEvent0, 1);
            if(z) {
                goto label_7;
            }
            else {
                z1 = false;
            }
        }
        else {
            z = false;
        label_7:
            q0.c c0 = ((f)this.l.getLayoutParams()).getBehavior();
            z1 = c0 == null ? false : c0.onTouchEvent(this, this.l, motionEvent0);
        }
        MotionEvent motionEvent1 = null;
        if(this.l == null) {
            z1 |= super.onTouchEvent(motionEvent0);
        }
        else if(z) {
            long v1 = SystemClock.uptimeMillis();
            motionEvent1 = MotionEvent.obtain(v1, v1, 3, 0.0f, 0.0f, 0);
            super.onTouchEvent(motionEvent1);
        }
        if(motionEvent1 != null) {
            motionEvent1.recycle();
        }
        if(v == 1 || v == 3) {
            this.j(false);
        }
        return z1;
    }

    @Override  // android.view.ViewGroup
    public boolean requestChildRectangleOnScreen(View view0, Rect rect0, boolean z) {
        q0.c c0 = ((f)view0.getLayoutParams()).getBehavior();
        return c0 == null || !c0.onRequestChildRectangleOnScreen(this, view0, rect0, z) ? super.requestChildRectangleOnScreen(view0, rect0, z) : true;
    }

    @Override  // android.view.ViewGroup
    public void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        if(z && !this.i) {
            this.j(false);
            this.i = true;
        }
    }

    @Override  // android.view.View
    public void setFitsSystemWindows(boolean z) {
        super.setFitsSystemWindows(z);
        this.m();
    }

    @Override  // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener viewGroup$OnHierarchyChangeListener0) {
        this.s = viewGroup$OnHierarchyChangeListener0;
    }

    public void setStatusBarBackground(Drawable drawable0) {
        Drawable drawable1 = null;
        Drawable drawable2 = this.r;
        if(drawable2 != drawable0) {
            if(drawable2 != null) {
                drawable2.setCallback(null);
            }
            if(drawable0 != null) {
                drawable1 = drawable0.mutate();
            }
            this.r = drawable1;
            if(drawable1 != null) {
                if(drawable1.isStateful()) {
                    this.r.setState(this.getDrawableState());
                }
                y0.c.setLayoutDirection(this.r, G0.getLayoutDirection(this));
                this.r.setVisible(this.getVisibility() == 0, false);
                this.r.setCallback(this);
            }
            G0.postInvalidateOnAnimation(this);
        }
    }

    public void setStatusBarBackgroundColor(int v) {
        this.setStatusBarBackground(new ColorDrawable(v));
    }

    public void setStatusBarBackgroundResource(int v) {
        this.setStatusBarBackground((v == 0 ? null : u0.h.getDrawable(this.getContext(), v)));
    }

    @Override  // android.view.View
    public void setVisibility(int v) {
        super.setVisibility(v);
        if(this.r != null && this.r.isVisible() != (v == 0)) {
            this.r.setVisible(v == 0, false);
        }
    }

    @Override  // android.view.View
    public final boolean verifyDrawable(Drawable drawable0) {
        return super.verifyDrawable(drawable0) || drawable0 == this.r;
    }
}

