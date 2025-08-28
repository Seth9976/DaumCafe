package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window.Callback;
import android.view.WindowInsets;
import android.widget.OverScroller;
import androidx.core.view.G0;
import androidx.core.view.K1;
import androidx.core.view.X;
import androidx.core.view.Y;
import androidx.core.view.Z;
import androidx.core.view.a0;
import androidx.core.view.x1;
import k.a;
import l.u0;
import q.C;
import r.f2;
import r.h;
import r.i;
import r.j;
import r.k;
import r.l;
import r.m;
import r.v0;
import r.w0;
import x0.f;

@SuppressLint({"UnknownNullness"})
public class ActionBarOverlayLayout extends ViewGroup implements X, Y, Z, v0 {
    public final j A;
    public final a0 B;
    public final m C;
    public static final int[] D;
    public static final K1 E;
    public static final Rect F;
    public int b;
    public int c;
    public ContentFrameLayout d;
    public ActionBarContainer e;
    public w0 f;
    public Drawable g;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;
    public int l;
    public int m;
    public final Rect n;
    public final Rect o;
    public final Rect p;
    public final Rect q;
    public K1 r;
    public K1 s;
    public K1 t;
    public K1 u;
    public k v;
    public OverScroller w;
    public ViewPropertyAnimator x;
    public final h y;
    public final i z;

    static {
        ActionBarOverlayLayout.D = new int[]{a.actionBarSize, 0x1010059};
        ActionBarOverlayLayout.E = new x1().setSystemWindowInsets(f.of(0, 1, 0, 1)).build();
        ActionBarOverlayLayout.F = new Rect();
    }

    public ActionBarOverlayLayout(Context context0) {
        this(context0, null);
    }

    public ActionBarOverlayLayout(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.c = 0;
        this.n = new Rect();
        this.o = new Rect();
        this.p = new Rect();
        this.q = new Rect();
        new Rect();
        new Rect();
        new Rect();
        new Rect();
        this.r = K1.CONSUMED;
        this.s = K1.CONSUMED;
        this.t = K1.CONSUMED;
        this.u = K1.CONSUMED;
        this.y = new h(this);
        this.z = new i(this);
        this.A = new j(this);
        this.c(context0);
        this.B = new a0(this);
        m m0 = new m(context0);  // 初始化器: Landroid/view/View;-><init>(Landroid/content/Context;)V
        m0.setWillNotDraw(true);
        this.C = m0;
        this.addView(m0);
    }

    public static boolean a(View view0, Rect rect0, boolean z) {
        boolean z1;
        l l0 = (l)view0.getLayoutParams();
        int v = rect0.left;
        if(l0.leftMargin == v) {
            z1 = false;
        }
        else {
            l0.leftMargin = v;
            z1 = true;
        }
        int v1 = rect0.top;
        if(l0.topMargin != v1) {
            l0.topMargin = v1;
            z1 = true;
        }
        int v2 = rect0.right;
        if(l0.rightMargin != v2) {
            l0.rightMargin = v2;
            z1 = true;
        }
        if(z) {
            int v3 = rect0.bottom;
            if(l0.bottomMargin != v3) {
                l0.bottomMargin = v3;
                return true;
            }
        }
        return z1;
    }

    public final void b() {
        this.removeCallbacks(this.z);
        this.removeCallbacks(this.A);
        ViewPropertyAnimator viewPropertyAnimator0 = this.x;
        if(viewPropertyAnimator0 != null) {
            viewPropertyAnimator0.cancel();
        }
    }

    public final void c(Context context0) {
        TypedArray typedArray0 = this.getContext().getTheme().obtainStyledAttributes(ActionBarOverlayLayout.D);
        boolean z = false;
        this.b = typedArray0.getDimensionPixelSize(0, 0);
        Drawable drawable0 = typedArray0.getDrawable(1);
        this.g = drawable0;
        if(drawable0 == null) {
            z = true;
        }
        this.setWillNotDraw(z);
        typedArray0.recycle();
        this.w = new OverScroller(context0);
    }

    @Override  // r.v0
    public boolean canShowOverflowMenu() {
        this.d();
        return ((f2)this.f).canShowOverflowMenu();
    }

    @Override  // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        return viewGroup$LayoutParams0 instanceof l;
    }

    public final void d() {
        w0 w00;
        if(this.d == null) {
            this.d = (ContentFrameLayout)this.findViewById(k.f.action_bar_activity_content);
            this.e = (ActionBarContainer)this.findViewById(k.f.action_bar_container);
            View view0 = this.findViewById(k.f.action_bar);
            if(view0 instanceof w0) {
                w00 = (w0)view0;
            }
            else if(view0 instanceof Toolbar) {
                w00 = ((Toolbar)view0).getWrapper();
            }
            else {
                throw new IllegalStateException("Can\'t make a decor toolbar out of " + view0.getClass().getSimpleName());
            }
            this.f = w00;
        }
    }

    @Override  // r.v0
    public void dismissPopups() {
        this.d();
        ((f2)this.f).dismissPopupMenus();
    }

    @Override  // android.view.View
    public void draw(Canvas canvas0) {
        int v;
        super.draw(canvas0);
        if(this.g != null) {
            if(this.e.getVisibility() == 0) {
                float f = (float)this.e.getBottom();
                v = (int)(this.e.getTranslationY() + f + 0.5f);
            }
            else {
                v = 0;
            }
            this.g.setBounds(0, v, this.getWidth(), this.g.getIntrinsicHeight() + v);
            this.g.draw(canvas0);
        }
    }

    @Override  // android.view.View
    public final boolean fitSystemWindows(Rect rect0) {
        return super.fitSystemWindows(rect0);
    }

    @Override  // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new l(-1, -1);
    }

    @Override  // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet0) {
        return this.generateLayoutParams(attributeSet0);
    }

    @Override  // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        return new l(viewGroup$LayoutParams0);
    }

    public l generateLayoutParams(AttributeSet attributeSet0) {
        return new l(this.getContext(), attributeSet0);
    }

    public int getActionBarHideOffset() {
        return this.e == null ? 0 : -((int)this.e.getTranslationY());
    }

    @Override  // android.view.ViewGroup, androidx.core.view.Z, androidx.core.view.X, androidx.core.view.Y
    public int getNestedScrollAxes() {
        return this.B.getNestedScrollAxes();
    }

    @Override  // r.v0
    public CharSequence getTitle() {
        this.d();
        return ((f2)this.f).getTitle();
    }

    @Override  // r.v0
    public boolean hasIcon() {
        this.d();
        return ((f2)this.f).hasIcon();
    }

    @Override  // r.v0
    public boolean hasLogo() {
        this.d();
        return ((f2)this.f).hasLogo();
    }

    @Override  // r.v0
    public boolean hideOverflowMenu() {
        this.d();
        return ((f2)this.f).hideOverflowMenu();
    }

    @Override  // r.v0
    public void initFeature(int v) {
        this.d();
        switch(v) {
            case 2: {
                ((f2)this.f).initProgress();
                return;
            }
            case 5: {
                ((f2)this.f).initIndeterminateProgress();
                return;
            }
            case 109: {
                this.setOverlayMode(true);
            }
        }
    }

    public boolean isHideOnContentScrollEnabled() {
        return this.j;
    }

    public boolean isInOverlayMode() {
        return this.h;
    }

    @Override  // r.v0
    public boolean isOverflowMenuShowPending() {
        this.d();
        return ((f2)this.f).isOverflowMenuShowPending();
    }

    @Override  // r.v0
    public boolean isOverflowMenuShowing() {
        this.d();
        return ((f2)this.f).isOverflowMenuShowing();
    }

    @Override  // android.view.View
    public WindowInsets onApplyWindowInsets(WindowInsets windowInsets0) {
        this.d();
        K1 k10 = K1.toWindowInsetsCompat(windowInsets0, this);
        Rect rect0 = new Rect(k10.getSystemWindowInsetLeft(), k10.getSystemWindowInsetTop(), k10.getSystemWindowInsetRight(), k10.getSystemWindowInsetBottom());
        boolean z = ActionBarOverlayLayout.a(this.e, rect0, false);
        Rect rect1 = this.n;
        G0.computeSystemWindowInsets(this, k10, rect1);
        K1 k11 = k10.inset(rect1.left, rect1.top, rect1.right, rect1.bottom);
        this.r = k11;
        boolean z1 = true;
        if(!this.s.equals(k11)) {
            this.s = this.r;
            z = true;
        }
        Rect rect2 = this.o;
        if(rect2.equals(rect1)) {
            z1 = z;
        }
        else {
            rect2.set(rect1);
        }
        if(z1) {
            this.requestLayout();
        }
        return k10.consumeDisplayCutout().consumeSystemWindowInsets().consumeStableInsets().toWindowInsets();
    }

    @Override  // android.view.View
    public final void onConfigurationChanged(Configuration configuration0) {
        super.onConfigurationChanged(configuration0);
        this.c(this.getContext());
        G0.requestApplyInsets(this);
    }

    @Override  // android.view.ViewGroup
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b();
    }

    @Override  // android.view.ViewGroup
    public final void onLayout(boolean z, int v, int v1, int v2, int v3) {
        int v4 = this.getChildCount();
        int v5 = this.getPaddingLeft();
        int v6 = this.getPaddingTop();
        for(int v7 = 0; v7 < v4; ++v7) {
            View view0 = this.getChildAt(v7);
            if(view0.getVisibility() != 8) {
                l l0 = (l)view0.getLayoutParams();
                int v8 = view0.getMeasuredWidth();
                int v9 = view0.getMeasuredHeight();
                int v10 = l0.leftMargin + v5;
                int v11 = l0.topMargin + v6;
                view0.layout(v10, v11, v8 + v10, v9 + v11);
            }
        }
    }

    @Override  // android.view.View
    public final void onMeasure(int v, int v1) {
        f f0;
        int v5;
        this.d();
        this.measureChildWithMargins(this.e, v, 0, v1, 0);
        l l0 = (l)this.e.getLayoutParams();
        int v2 = Math.max(0, this.e.getMeasuredWidth() + l0.leftMargin + l0.rightMargin);
        int v3 = Math.max(0, this.e.getMeasuredHeight() + l0.topMargin + l0.bottomMargin);
        int v4 = View.combineMeasuredStates(0, this.e.getMeasuredState());
        boolean z = (G0.getWindowSystemUiVisibility(this) & 0x100) != 0;
        if(z) {
            v5 = this.b;
            if(this.i && this.e.getTabContainer() != null) {
                v5 += this.b;
            }
        }
        else {
            v5 = this.e.getVisibility() == 8 ? 0 : this.e.getMeasuredHeight();
        }
        Rect rect0 = this.p;
        rect0.set(this.n);
        this.t = this.r;
        if(this.h || z) {
            f0 = f.of(this.t.getSystemWindowInsetLeft(), this.t.getSystemWindowInsetTop() + v5, this.t.getSystemWindowInsetRight(), this.t.getSystemWindowInsetBottom());
            this.t = new x1(this.t).setSystemWindowInsets(f0).build();
        }
        else {
            G0.computeSystemWindowInsets(this.C, ActionBarOverlayLayout.E, this.q);
            if(this.q.equals(ActionBarOverlayLayout.F)) {
                f0 = f.of(this.t.getSystemWindowInsetLeft(), this.t.getSystemWindowInsetTop() + v5, this.t.getSystemWindowInsetRight(), this.t.getSystemWindowInsetBottom());
                this.t = new x1(this.t).setSystemWindowInsets(f0).build();
            }
            else {
                rect0.top += v5;
                rect0.bottom = rect0.bottom;
                this.t = this.t.inset(0, v5, 0, 0);
            }
        }
        ActionBarOverlayLayout.a(this.d, rect0, true);
        if(!this.u.equals(this.t)) {
            this.u = this.t;
            G0.dispatchApplyWindowInsets(this.d, this.t);
        }
        this.measureChildWithMargins(this.d, v, 0, v1, 0);
        l l1 = (l)this.d.getLayoutParams();
        int v6 = Math.max(v2, this.d.getMeasuredWidth() + l1.leftMargin + l1.rightMargin);
        int v7 = Math.max(v3, this.d.getMeasuredHeight() + l1.topMargin + l1.bottomMargin);
        int v8 = View.combineMeasuredStates(v4, this.d.getMeasuredState());
        int v9 = this.getPaddingLeft();
        int v10 = this.getPaddingRight();
        int v11 = this.getPaddingTop();
        int v12 = Math.max(this.getPaddingBottom() + v11 + v7, this.getSuggestedMinimumHeight());
        this.setMeasuredDimension(View.resolveSizeAndState(Math.max(v10 + v9 + v6, this.getSuggestedMinimumWidth()), v, v8), View.resolveSizeAndState(v12, v1, v8 << 16));
    }

    @Override  // android.view.ViewGroup, androidx.core.view.Z, androidx.core.view.X, androidx.core.view.Y
    public boolean onNestedFling(View view0, float f, float f1, boolean z) {
        if(this.j && z) {
            this.w.fling(0, 0, 0, ((int)f1), 0, 0, 0x80000000, 0x7FFFFFFF);
            if(this.w.getFinalY() > this.e.getHeight()) {
                this.b();
                this.A.run();
            }
            else {
                this.b();
                this.z.run();
            }
            this.k = true;
            return true;
        }
        return false;
    }

    @Override  // android.view.ViewGroup, androidx.core.view.Z, androidx.core.view.X, androidx.core.view.Y
    public boolean onNestedPreFling(View view0, float f, float f1) {
        return false;
    }

    @Override  // android.view.ViewGroup, androidx.core.view.Z, androidx.core.view.X, androidx.core.view.Y
    public void onNestedPreScroll(View view0, int v, int v1, int[] arr_v) {
    }

    @Override  // androidx.core.view.X, androidx.core.view.Y
    public void onNestedPreScroll(View view0, int v, int v1, int[] arr_v, int v2) {
    }

    @Override  // android.view.ViewGroup, androidx.core.view.Z, androidx.core.view.X, androidx.core.view.Y
    public void onNestedScroll(View view0, int v, int v1, int v2, int v3) {
        int v4 = this.l + v1;
        this.l = v4;
        this.setActionBarHideOffset(v4);
    }

    @Override  // androidx.core.view.X, androidx.core.view.Y
    public void onNestedScroll(View view0, int v, int v1, int v2, int v3, int v4) {
        if(v4 == 0) {
            this.onNestedScroll(view0, v, v1, v2, v3);
        }
    }

    @Override  // androidx.core.view.Y
    public void onNestedScroll(View view0, int v, int v1, int v2, int v3, int v4, int[] arr_v) {
        this.onNestedScroll(view0, v, v1, v2, v3, v4);
    }

    @Override  // android.view.ViewGroup, androidx.core.view.Z, androidx.core.view.X, androidx.core.view.Y
    public void onNestedScrollAccepted(View view0, View view1, int v) {
        this.B.onNestedScrollAccepted(view0, view1, v);
        this.l = this.getActionBarHideOffset();
        this.b();
        k k0 = this.v;
        if(k0 != null) {
            ((u0)k0).onContentScrollStarted();
        }
    }

    @Override  // androidx.core.view.X, androidx.core.view.Y
    public void onNestedScrollAccepted(View view0, View view1, int v, int v1) {
        if(v1 == 0) {
            this.onNestedScrollAccepted(view0, view1, v);
        }
    }

    @Override  // android.view.ViewGroup, androidx.core.view.Z, androidx.core.view.X, androidx.core.view.Y
    public boolean onStartNestedScroll(View view0, View view1, int v) {
        return (v & 2) == 0 || this.e.getVisibility() != 0 ? false : this.j;
    }

    @Override  // androidx.core.view.X, androidx.core.view.Y
    public boolean onStartNestedScroll(View view0, View view1, int v, int v1) {
        return v1 == 0 && this.onStartNestedScroll(view0, view1, v);
    }

    @Override  // android.view.ViewGroup, androidx.core.view.Z, androidx.core.view.X, androidx.core.view.Y
    public void onStopNestedScroll(View view0) {
        if(this.j && !this.k) {
            if(this.l <= this.e.getHeight()) {
                this.b();
                this.postDelayed(this.z, 600L);
            }
            else {
                this.b();
                this.postDelayed(this.A, 600L);
            }
        }
        k k0 = this.v;
        if(k0 != null) {
            ((u0)k0).onContentScrollStopped();
        }
    }

    @Override  // androidx.core.view.X, androidx.core.view.Y
    public void onStopNestedScroll(View view0, int v) {
        if(v == 0) {
            this.onStopNestedScroll(view0);
        }
    }

    @Override  // android.view.View
    @Deprecated
    public void onWindowSystemUiVisibilityChanged(int v) {
        super.onWindowSystemUiVisibilityChanged(v);
        this.d();
        int v1 = this.m ^ v;
        this.m = v;
        int v2 = (v & 0x100) == 0 ? 0 : 1;
        k k0 = this.v;
        if(k0 != null) {
            ((u0)k0).enableContentAnimations(((boolean)(v2 ^ 1)));
            if((v & 4) == 0 || v2 == 0) {
                ((u0)this.v).showForSystem();
            }
            else {
                ((u0)this.v).hideForSystem();
            }
        }
        if((v1 & 0x100) != 0 && this.v != null) {
            G0.requestApplyInsets(this);
        }
    }

    @Override  // android.view.View
    public final void onWindowVisibilityChanged(int v) {
        super.onWindowVisibilityChanged(v);
        this.c = v;
        k k0 = this.v;
        if(k0 != null) {
            ((u0)k0).onWindowVisibilityChanged(v);
        }
    }

    @Override  // r.v0
    public void restoreToolbarHierarchyState(SparseArray sparseArray0) {
        this.d();
        ((f2)this.f).restoreHierarchyState(sparseArray0);
    }

    @Override  // r.v0
    public void saveToolbarHierarchyState(SparseArray sparseArray0) {
        this.d();
        ((f2)this.f).saveHierarchyState(sparseArray0);
    }

    public void setActionBarHideOffset(int v) {
        this.b();
        int v1 = Math.max(0, Math.min(v, this.e.getHeight()));
        this.e.setTranslationY(((float)(-v1)));
    }

    public void setActionBarVisibilityCallback(k k0) {
        this.v = k0;
        if(this.getWindowToken() != null) {
            ((u0)this.v).onWindowVisibilityChanged(this.c);
            int v = this.m;
            if(v != 0) {
                this.onWindowSystemUiVisibilityChanged(v);
                G0.requestApplyInsets(this);
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z) {
        this.i = z;
    }

    public void setHideOnContentScrollEnabled(boolean z) {
        if(z != this.j) {
            this.j = z;
            if(!z) {
                this.b();
                this.setActionBarHideOffset(0);
            }
        }
    }

    @Override  // r.v0
    public void setIcon(int v) {
        this.d();
        ((f2)this.f).setIcon(v);
    }

    @Override  // r.v0
    public void setIcon(Drawable drawable0) {
        this.d();
        ((f2)this.f).setIcon(drawable0);
    }

    @Override  // r.v0
    public void setLogo(int v) {
        this.d();
        ((f2)this.f).setLogo(v);
    }

    @Override  // r.v0
    public void setMenu(Menu menu0, C c0) {
        this.d();
        ((f2)this.f).setMenu(menu0, c0);
    }

    @Override  // r.v0
    public void setMenuPrepared() {
        this.d();
        ((f2)this.f).setMenuPrepared();
    }

    public void setOverlayMode(boolean z) {
        this.h = z;
    }

    public void setShowingForActionMode(boolean z) {
    }

    @Override  // r.v0
    public void setUiOptions(int v) {
    }

    @Override  // r.v0
    public void setWindowCallback(Window.Callback window$Callback0) {
        this.d();
        ((f2)this.f).setWindowCallback(window$Callback0);
    }

    @Override  // r.v0
    public void setWindowTitle(CharSequence charSequence0) {
        this.d();
        ((f2)this.f).setWindowTitle(charSequence0);
    }

    @Override  // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override  // r.v0
    public boolean showOverflowMenu() {
        this.d();
        return ((f2)this.f).showOverflowMenu();
    }
}

