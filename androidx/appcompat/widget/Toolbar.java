package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import android.text.Layout;
import android.text.TextUtils.TruncateAt;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View.MeasureSpec;
import android.view.View.OnClickListener;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import android.view.ViewGroup;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.core.view.G0;
import androidx.core.view.H;
import androidx.core.view.L;
import androidx.core.view.Q;
import androidx.core.view.z;
import androidx.customview.view.AbsSavedState;
import androidx.lifecycle.F;
import androidx.lifecycle.Lifecycle.State;
import java.util.ArrayList;
import k.a;
import k.j;
import p.k;
import q.C;
import q.n;
import q.p;
import q.t;
import r.T1;
import r.U1;
import r.V1;
import r.W1;
import r.X1;
import r.Y1;
import r.Z1;
import r.a2;
import r.b2;
import r.c2;
import r.f2;
import r.h2;
import r.l2;
import r.p1;
import r.w0;

public class Toolbar extends ViewGroup implements H {
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator CREATOR;
        public int c;
        public boolean d;

        static {
            SavedState.CREATOR = new g();  // 初始化器: Ljava/lang/Object;-><init>()V
        }

        public SavedState(Parcel parcel0) {
            this(parcel0, null);
        }

        public SavedState(Parcel parcel0, ClassLoader classLoader0) {
            super(parcel0, classLoader0);
            this.c = parcel0.readInt();
            this.d = parcel0.readInt() != 0;
        }

        public SavedState(Parcelable parcelable0) {
            super(parcelable0);
        }

        @Override  // androidx.customview.view.AbsSavedState
        public void writeToParcel(Parcel parcel0, int v) {
            super.writeToParcel(parcel0, v);
            parcel0.writeInt(this.c);
            parcel0.writeInt(((int)this.d));
        }
    }

    public ColorStateList A;
    public ColorStateList B;
    public boolean C;
    public boolean D;
    public final ArrayList E;
    public final ArrayList F;
    public final int[] G;
    public final L H;
    public ArrayList I;
    public c2 J;
    public final V1 K;
    public f2 L;
    public b M;
    public a2 N;
    public C O;
    public n P;
    public boolean Q;
    public OnBackInvokedCallback R;
    public OnBackInvokedDispatcher S;
    public boolean T;
    public final W1 U;
    public ActionMenuView b;
    public AppCompatTextView c;
    public AppCompatTextView d;
    public AppCompatImageButton e;
    public AppCompatImageView f;
    public final Drawable g;
    public final CharSequence h;
    public AppCompatImageButton i;
    public View j;
    public Context k;
    public int l;
    public int m;
    public int n;
    public final int o;
    public final int p;
    public int q;
    public int r;
    public int s;
    public int t;
    public p1 u;
    public int v;
    public int w;
    public final int x;
    public CharSequence y;
    public CharSequence z;

    public Toolbar(Context context0) {
        this(context0, null);
    }

    public Toolbar(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, a.toolbarStyle);
    }

    public Toolbar(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.x = 0x800013;
        this.E = new ArrayList();
        this.F = new ArrayList();
        this.G = new int[2];
        this.H = new L(new U1(this, 1));
        this.I = new ArrayList();
        this.K = new V1(this);
        this.U = new W1(this);
        T1 t10 = T1.obtainStyledAttributes(this.getContext(), attributeSet0, j.Toolbar, v, 0);
        G0.saveAttributeDataForStyleable(this, context0, j.Toolbar, attributeSet0, t10.getWrappedTypeArray(), v, 0);
        this.m = t10.getResourceId(j.Toolbar_titleTextAppearance, 0);
        this.n = t10.getResourceId(j.Toolbar_subtitleTextAppearance, 0);
        this.x = t10.getInteger(j.Toolbar_android_gravity, 0x800013);
        this.o = t10.getInteger(j.Toolbar_buttonGravity, 0x30);
        int v1 = t10.getDimensionPixelOffset(j.Toolbar_titleMargin, 0);
        if(t10.hasValue(j.Toolbar_titleMargins)) {
            v1 = t10.getDimensionPixelOffset(j.Toolbar_titleMargins, v1);
        }
        this.t = v1;
        this.s = v1;
        this.r = v1;
        this.q = v1;
        int v2 = t10.getDimensionPixelOffset(j.Toolbar_titleMarginStart, -1);
        if(v2 >= 0) {
            this.q = v2;
        }
        int v3 = t10.getDimensionPixelOffset(j.Toolbar_titleMarginEnd, -1);
        if(v3 >= 0) {
            this.r = v3;
        }
        int v4 = t10.getDimensionPixelOffset(j.Toolbar_titleMarginTop, -1);
        if(v4 >= 0) {
            this.s = v4;
        }
        int v5 = t10.getDimensionPixelOffset(j.Toolbar_titleMarginBottom, -1);
        if(v5 >= 0) {
            this.t = v5;
        }
        this.p = t10.getDimensionPixelSize(j.Toolbar_maxButtonHeight, -1);
        int v6 = t10.getDimensionPixelOffset(j.Toolbar_contentInsetStart, 0x80000000);
        int v7 = t10.getDimensionPixelOffset(j.Toolbar_contentInsetEnd, 0x80000000);
        int v8 = t10.getDimensionPixelSize(j.Toolbar_contentInsetLeft, 0);
        int v9 = t10.getDimensionPixelSize(j.Toolbar_contentInsetRight, 0);
        this.d();
        this.u.setAbsolute(v8, v9);
        if(v6 != 0x80000000 || v7 != 0x80000000) {
            this.u.setRelative(v6, v7);
        }
        this.v = t10.getDimensionPixelOffset(j.Toolbar_contentInsetStartWithNavigation, 0x80000000);
        this.w = t10.getDimensionPixelOffset(j.Toolbar_contentInsetEndWithActions, 0x80000000);
        this.g = t10.getDrawable(j.Toolbar_collapseIcon);
        this.h = t10.getText(j.Toolbar_collapseContentDescription);
        CharSequence charSequence0 = t10.getText(j.Toolbar_title);
        if(!TextUtils.isEmpty(charSequence0)) {
            this.setTitle(charSequence0);
        }
        CharSequence charSequence1 = t10.getText(j.Toolbar_subtitle);
        if(!TextUtils.isEmpty(charSequence1)) {
            this.setSubtitle(charSequence1);
        }
        this.k = this.getContext();
        this.setPopupTheme(t10.getResourceId(j.Toolbar_popupTheme, 0));
        Drawable drawable0 = t10.getDrawable(j.Toolbar_navigationIcon);
        if(drawable0 != null) {
            this.setNavigationIcon(drawable0);
        }
        CharSequence charSequence2 = t10.getText(j.Toolbar_navigationContentDescription);
        if(!TextUtils.isEmpty(charSequence2)) {
            this.setNavigationContentDescription(charSequence2);
        }
        Drawable drawable1 = t10.getDrawable(j.Toolbar_logo);
        if(drawable1 != null) {
            this.setLogo(drawable1);
        }
        CharSequence charSequence3 = t10.getText(j.Toolbar_logoDescription);
        if(!TextUtils.isEmpty(charSequence3)) {
            this.setLogoDescription(charSequence3);
        }
        if(t10.hasValue(j.Toolbar_titleTextColor)) {
            this.setTitleTextColor(t10.getColorStateList(j.Toolbar_titleTextColor));
        }
        if(t10.hasValue(j.Toolbar_subtitleTextColor)) {
            this.setSubtitleTextColor(t10.getColorStateList(j.Toolbar_subtitleTextColor));
        }
        if(t10.hasValue(j.Toolbar_menu)) {
            this.inflateMenu(t10.getResourceId(j.Toolbar_menu, 0));
        }
        t10.recycle();
    }

    public final void a(ArrayList arrayList0, int v) {
        boolean z = this.getLayoutDirection() == 1;
        int v2 = this.getChildCount();
        int v3 = z.getAbsoluteGravity(v, this.getLayoutDirection());
        arrayList0.clear();
        if(z) {
            for(int v4 = v2 - 1; v4 >= 0; --v4) {
                View view0 = this.getChildAt(v4);
                b2 b20 = (b2)view0.getLayoutParams();
                if(b20.a == 0 && this.r(view0)) {
                    int v5 = b20.gravity;
                    int v6 = this.getLayoutDirection();
                    int v7 = z.getAbsoluteGravity(v5, v6) & 7;
                    if(v7 != 1 && v7 != 3 && v7 != 5) {
                        v7 = v6 == 1 ? 5 : 3;
                    }
                    if(v7 == v3) {
                        arrayList0.add(view0);
                    }
                }
            }
            return;
        }
        for(int v1 = 0; v1 < v2; ++v1) {
            View view1 = this.getChildAt(v1);
            b2 b21 = (b2)view1.getLayoutParams();
            if(b21.a == 0 && this.r(view1)) {
                int v8 = b21.gravity;
                int v9 = this.getLayoutDirection();
                int v10 = z.getAbsoluteGravity(v8, v9) & 7;
                if(v10 != 1 && v10 != 3 && v10 != 5) {
                    v10 = v9 == 1 ? 5 : 3;
                }
                if(v10 == v3) {
                    arrayList0.add(view1);
                }
            }
        }
    }

    @Override  // androidx.core.view.H
    public void addMenuProvider(Q q0) {
        this.H.addMenuProvider(q0);
    }

    @Override  // androidx.core.view.H
    public void addMenuProvider(Q q0, F f0) {
        this.H.addMenuProvider(q0, f0);
    }

    @Override  // androidx.core.view.H
    @SuppressLint({"LambdaLast"})
    public void addMenuProvider(Q q0, F f0, Lifecycle.State lifecycle$State0) {
        this.H.addMenuProvider(q0, f0, lifecycle$State0);
    }

    public final void b(View view0, boolean z) {
        b2 b20;
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = view0.getLayoutParams();
        if(viewGroup$LayoutParams0 == null) {
            b20 = Toolbar.h();
        }
        else {
            b20 = this.checkLayoutParams(viewGroup$LayoutParams0) ? ((b2)viewGroup$LayoutParams0) : Toolbar.i(viewGroup$LayoutParams0);
        }
        b20.a = 1;
        if(z && this.j != null) {
            view0.setLayoutParams(b20);
            this.F.add(view0);
            return;
        }
        this.addView(view0, b20);
    }

    public final void c() {
        if(this.i == null) {
            AppCompatImageButton appCompatImageButton0 = new AppCompatImageButton(this.getContext(), null, a.toolbarNavigationButtonStyle);
            this.i = appCompatImageButton0;
            appCompatImageButton0.setImageDrawable(this.g);
            this.i.setContentDescription(this.h);
            b2 b20 = Toolbar.h();
            b20.gravity = this.o & 0x70 | 0x800003;
            b20.a = 2;
            this.i.setLayoutParams(b20);
            this.i.setOnClickListener(new Y1(this));
        }
    }

    public boolean canShowOverflowMenu() {
        return this.getVisibility() == 0 && (this.b != null && this.b.isOverflowReserved());
    }

    // 去混淆评级： 低(20)
    @Override  // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        return super.checkLayoutParams(viewGroup$LayoutParams0) && viewGroup$LayoutParams0 instanceof b2;
    }

    public void collapseActionView() {
        t t0 = this.N == null ? null : this.N.c;
        if(t0 != null) {
            t0.collapseActionView();
        }
    }

    public final void d() {
        if(this.u == null) {
            p1 p10 = new p1();  // 初始化器: Ljava/lang/Object;-><init>()V
            p10.a = 0;
            p10.b = 0;
            p10.c = 0x80000000;
            p10.d = 0x80000000;
            p10.e = 0;
            p10.f = 0;
            p10.g = false;
            p10.h = false;
            this.u = p10;
        }
    }

    public void dismissPopupMenus() {
        ActionMenuView actionMenuView0 = this.b;
        if(actionMenuView0 != null) {
            actionMenuView0.dismissPopupMenus();
        }
    }

    public final void e() {
        this.f();
        if(this.b.peekMenu() == null) {
            p p0 = (p)this.b.getMenu();
            if(this.N == null) {
                this.N = new a2(this);
            }
            this.b.setExpandedActionViewsExclusive(true);
            p0.addMenuPresenter(this.N, this.k);
            this.s();
        }
    }

    public final void f() {
        if(this.b == null) {
            ActionMenuView actionMenuView0 = new ActionMenuView(this.getContext());
            this.b = actionMenuView0;
            actionMenuView0.setPopupTheme(this.l);
            this.b.setOnMenuItemClickListener(this.K);
            this.b.setMenuCallbacks(this.O, new X1(this));
            b2 b20 = Toolbar.h();
            b20.gravity = this.o & 0x70 | 0x800005;
            this.b.setLayoutParams(b20);
            this.b(this.b, false);
        }
    }

    public final void g() {
        if(this.e == null) {
            this.e = new AppCompatImageButton(this.getContext(), null, a.toolbarNavigationButtonStyle);
            b2 b20 = Toolbar.h();
            b20.gravity = this.o & 0x70 | 0x800003;
            this.e.setLayoutParams(b20);
        }
    }

    @Override  // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return Toolbar.h();
    }

    @Override  // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet0) {
        return this.generateLayoutParams(attributeSet0);
    }

    @Override  // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        return Toolbar.i(viewGroup$LayoutParams0);
    }

    public b2 generateLayoutParams(AttributeSet attributeSet0) {
        return new b2(this.getContext(), attributeSet0);
    }

    public CharSequence getCollapseContentDescription() {
        return this.i == null ? null : this.i.getContentDescription();
    }

    public Drawable getCollapseIcon() {
        return this.i == null ? null : this.i.getDrawable();
    }

    public int getContentInsetEnd() {
        return this.u == null ? 0 : this.u.getEnd();
    }

    public int getContentInsetEndWithActions() {
        return this.w == 0x80000000 ? this.getContentInsetEnd() : this.w;
    }

    public int getContentInsetLeft() {
        return this.u == null ? 0 : this.u.getLeft();
    }

    public int getContentInsetRight() {
        return this.u == null ? 0 : this.u.getRight();
    }

    public int getContentInsetStart() {
        return this.u == null ? 0 : this.u.getStart();
    }

    public int getContentInsetStartWithNavigation() {
        return this.v == 0x80000000 ? this.getContentInsetStart() : this.v;
    }

    public int getCurrentContentInsetEnd() {
        ActionMenuView actionMenuView0 = this.b;
        if(actionMenuView0 != null) {
            p p0 = actionMenuView0.peekMenu();
            return p0 == null || !p0.hasVisibleItems() ? this.getContentInsetEnd() : Math.max(this.getContentInsetEnd(), Math.max(this.w, 0));
        }
        return this.getContentInsetEnd();
    }

    public int getCurrentContentInsetLeft() {
        return this.getLayoutDirection() == 1 ? this.getCurrentContentInsetEnd() : this.getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        return this.getLayoutDirection() == 1 ? this.getCurrentContentInsetStart() : this.getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return this.getNavigationIcon() == null ? this.getContentInsetStart() : Math.max(this.getContentInsetStart(), Math.max(this.v, 0));
    }

    private ArrayList getCurrentMenuItems() {
        ArrayList arrayList0 = new ArrayList();
        Menu menu0 = this.getMenu();
        for(int v = 0; v < menu0.size(); ++v) {
            arrayList0.add(menu0.getItem(v));
        }
        return arrayList0;
    }

    public Drawable getLogo() {
        return this.f == null ? null : this.f.getDrawable();
    }

    public CharSequence getLogoDescription() {
        return this.f == null ? null : this.f.getContentDescription();
    }

    public Menu getMenu() {
        this.e();
        return this.b.getMenu();
    }

    private MenuInflater getMenuInflater() {
        return new k(this.getContext());
    }

    public View getNavButtonView() {
        return this.e;
    }

    public CharSequence getNavigationContentDescription() {
        return this.e == null ? null : this.e.getContentDescription();
    }

    public Drawable getNavigationIcon() {
        return this.e == null ? null : this.e.getDrawable();
    }

    public b getOuterActionMenuPresenter() {
        return this.M;
    }

    public Drawable getOverflowIcon() {
        this.e();
        return this.b.getOverflowIcon();
    }

    public Context getPopupContext() {
        return this.k;
    }

    public int getPopupTheme() {
        return this.l;
    }

    public CharSequence getSubtitle() {
        return this.z;
    }

    public final TextView getSubtitleTextView() {
        return this.d;
    }

    public CharSequence getTitle() {
        return this.y;
    }

    public int getTitleMarginBottom() {
        return this.t;
    }

    public int getTitleMarginEnd() {
        return this.r;
    }

    public int getTitleMarginStart() {
        return this.q;
    }

    public int getTitleMarginTop() {
        return this.s;
    }

    public final TextView getTitleTextView() {
        return this.c;
    }

    public w0 getWrapper() {
        if(this.L == null) {
            this.L = new f2(this, true);
        }
        return this.L;
    }

    public static b2 h() {
        return new b2(-2, -2);
    }

    public boolean hasExpandedActionView() {
        return this.N != null && this.N.c != null;
    }

    public boolean hideOverflowMenu() {
        return this.b != null && this.b.hideOverflowMenu();
    }

    public static b2 i(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        if(viewGroup$LayoutParams0 instanceof b2) {
            return new b2(((b2)viewGroup$LayoutParams0));
        }
        if(viewGroup$LayoutParams0 instanceof l.a) {
            return new b2(((l.a)viewGroup$LayoutParams0));
        }
        return viewGroup$LayoutParams0 instanceof ViewGroup.MarginLayoutParams ? new b2(((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0)) : new b2(viewGroup$LayoutParams0);
    }

    public void inflateMenu(int v) {
        this.getMenuInflater().inflate(v, this.getMenu());
    }

    @Override  // androidx.core.view.H
    public void invalidateMenu() {
        for(Object object0: this.I) {
            this.getMenu().removeItem(((MenuItem)object0).getItemId());
        }
        Menu menu0 = this.getMenu();
        ArrayList arrayList0 = this.getCurrentMenuItems();
        MenuInflater menuInflater0 = this.getMenuInflater();
        this.H.onCreateMenu(menu0, menuInflater0);
        ArrayList arrayList1 = this.getCurrentMenuItems();
        arrayList1.removeAll(arrayList0);
        this.I = arrayList1;
    }

    public boolean isBackInvokedCallbackEnabled() {
        return this.T;
    }

    public boolean isOverflowMenuShowPending() {
        return this.b != null && this.b.isOverflowMenuShowPending();
    }

    public boolean isOverflowMenuShowing() {
        return this.b != null && this.b.isOverflowMenuShowing();
    }

    public boolean isTitleTruncated() {
        AppCompatTextView appCompatTextView0 = this.c;
        if(appCompatTextView0 == null) {
            return false;
        }
        Layout layout0 = appCompatTextView0.getLayout();
        if(layout0 == null) {
            return false;
        }
        int v = layout0.getLineCount();
        for(int v1 = 0; v1 < v; ++v1) {
            if(layout0.getEllipsisCount(v1) > 0) {
                return true;
            }
        }
        return false;
    }

    public final int j(int v, View view0) {
        b2 b20 = (b2)view0.getLayoutParams();
        int v1 = view0.getMeasuredHeight();
        int v2 = v <= 0 ? 0 : (v1 - v) / 2;
        int v3 = b20.gravity & 0x70;
        switch((v3 == 16 || v3 == 0x30 || v3 == 80 ? b20.gravity & 0x70 : this.x & 0x70)) {
            case 0x30: {
                return this.getPaddingTop() - v2;
            }
            case 80: {
                return this.getHeight() - this.getPaddingBottom() - v1 - b20.bottomMargin - v2;
            }
            default: {
                int v4 = this.getPaddingTop();
                int v5 = this.getPaddingBottom();
                int v6 = this.getHeight();
                int v7 = (v6 - v4 - v5 - v1) / 2;
                int v8 = b20.topMargin;
                if(v7 < v8) {
                    return v4 + v8;
                }
                int v9 = v6 - v5 - v1 - v7 - v4;
                int v10 = b20.bottomMargin;
                if(v9 < v10) {
                    v7 = Math.max(0, v7 - (v10 - v9));
                }
                return v4 + v7;
            }
        }
    }

    public static int k(View view0) {
        ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0 = (ViewGroup.MarginLayoutParams)view0.getLayoutParams();
        int v = viewGroup$MarginLayoutParams0.getMarginStart();
        return viewGroup$MarginLayoutParams0.getMarginEnd() + v;
    }

    public static int l(View view0) {
        ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0 = (ViewGroup.MarginLayoutParams)view0.getLayoutParams();
        return viewGroup$MarginLayoutParams0.topMargin + viewGroup$MarginLayoutParams0.bottomMargin;
    }

    public final boolean m(View view0) {
        return view0.getParent() == this || this.F.contains(view0);
    }

    public final int n(View view0, int v, int v1, int[] arr_v) {
        b2 b20 = (b2)view0.getLayoutParams();
        int v2 = b20.leftMargin - arr_v[0];
        int v3 = Math.max(0, v2) + v;
        arr_v[0] = Math.max(0, -v2);
        int v4 = this.j(v1, view0);
        int v5 = view0.getMeasuredWidth();
        view0.layout(v3, v4, v3 + v5, view0.getMeasuredHeight() + v4);
        return v5 + b20.rightMargin + v3;
    }

    public final int o(View view0, int v, int v1, int[] arr_v) {
        b2 b20 = (b2)view0.getLayoutParams();
        int v2 = b20.rightMargin - arr_v[1];
        int v3 = v - Math.max(0, v2);
        arr_v[1] = Math.max(0, -v2);
        int v4 = this.j(v1, view0);
        int v5 = view0.getMeasuredWidth();
        view0.layout(v3 - v5, v4, v3, view0.getMeasuredHeight() + v4);
        return v3 - (v5 + b20.leftMargin);
    }

    @Override  // android.view.ViewGroup
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.s();
    }

    @Override  // android.view.ViewGroup
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.removeCallbacks(this.U);
        this.s();
    }

    @Override  // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent0) {
        int v = motionEvent0.getActionMasked();
        if(v == 9) {
            this.D = false;
        }
        if(!this.D && (v == 9 && !super.onHoverEvent(motionEvent0))) {
            this.D = true;
        }
        if(v == 3 || v == 10) {
            this.D = false;
        }
        return true;
    }

    @Override  // android.view.ViewGroup
    public void onLayout(boolean z, int v, int v1, int v2, int v3) {
        int v43;
        int v39;
        int v35;
        int v31;
        int v27;
        int v21;
        int v14;
        int v13;
        boolean z1 = this.getLayoutDirection() == 1;
        int v4 = this.getWidth();
        int v5 = this.getHeight();
        int v6 = this.getPaddingLeft();
        int v7 = this.getPaddingRight();
        int v8 = this.getPaddingTop();
        int v9 = this.getPaddingBottom();
        int v10 = v4 - v7;
        int[] arr_v = this.G;
        arr_v[1] = 0;
        arr_v[0] = 0;
        int v11 = G0.getMinimumHeight(this);
        int v12 = v11 < 0 ? 0 : Math.min(v11, v3 - v1);
        if(!this.r(this.e)) {
            v14 = v6;
            v13 = v10;
        }
        else if(z1) {
            v13 = this.o(this.e, v10, v12, arr_v);
            v14 = v6;
        }
        else {
            v14 = this.n(this.e, v6, v12, arr_v);
            v13 = v10;
        }
        if(this.r(this.i)) {
            if(z1) {
                v13 = this.o(this.i, v13, v12, arr_v);
            }
            else {
                v14 = this.n(this.i, v14, v12, arr_v);
            }
        }
        if(this.r(this.b)) {
            if(z1) {
                v14 = this.n(this.b, v14, v12, arr_v);
            }
            else {
                v13 = this.o(this.b, v13, v12, arr_v);
            }
        }
        int v15 = this.getCurrentContentInsetLeft();
        int v16 = this.getCurrentContentInsetRight();
        arr_v[0] = Math.max(0, v15 - v14);
        arr_v[1] = Math.max(0, v16 - (v10 - v13));
        int v17 = Math.max(v14, v15);
        int v18 = Math.min(v13, v10 - v16);
        if(this.r(this.j)) {
            if(z1) {
                v18 = this.o(this.j, v18, v12, arr_v);
            }
            else {
                v17 = this.n(this.j, v17, v12, arr_v);
            }
        }
        if(this.r(this.f)) {
            if(z1) {
                v18 = this.o(this.f, v18, v12, arr_v);
            }
            else {
                v17 = this.n(this.f, v17, v12, arr_v);
            }
        }
        boolean z2 = this.r(this.c);
        boolean z3 = this.r(this.d);
        if(z2) {
            b2 b20 = (b2)this.c.getLayoutParams();
            int v19 = b20.topMargin;
            int v20 = this.c.getMeasuredHeight();
            v21 = b20.bottomMargin + (v20 + v19);
        }
        else {
            v21 = 0;
        }
        if(z3) {
            b2 b21 = (b2)this.d.getLayoutParams();
            int v22 = b21.topMargin;
            v21 += this.d.getMeasuredHeight() + v22 + b21.bottomMargin;
        }
        if(z2 || z3) {
            AppCompatTextView appCompatTextView0 = z3 ? this.d : this.c;
            b2 b22 = (b2)(z2 ? this.c : this.d).getLayoutParams();
            b2 b23 = (b2)appCompatTextView0.getLayoutParams();
            boolean z4 = z2 && this.c.getMeasuredWidth() > 0 || z3 && this.d.getMeasuredWidth() > 0;
            switch(this.x & 0x70) {
                case 0x30: {
                    v27 = this.getPaddingTop() + b22.topMargin + this.s;
                    break;
                }
                case 80: {
                    v27 = v5 - v9 - b23.bottomMargin - this.t - v21;
                    break;
                }
                default: {
                    int v23 = (v5 - v8 - v9 - v21) / 2;
                    int v24 = b22.topMargin + this.s;
                    if(v23 < v24) {
                        v23 = v24;
                    }
                    else {
                        int v25 = v5 - v9 - v21 - v23 - v8;
                        int v26 = this.t;
                        if(v25 < b22.bottomMargin + v26) {
                            v23 = Math.max(0, v23 - (b23.bottomMargin + v26 - v25));
                        }
                    }
                    v27 = v8 + v23;
                }
            }
            if(z1) {
                int v28 = (z4 ? this.q : 0) - arr_v[1];
                v18 -= Math.max(0, v28);
                arr_v[1] = Math.max(0, -v28);
                if(z2) {
                    b2 b24 = (b2)this.c.getLayoutParams();
                    int v29 = v18 - this.c.getMeasuredWidth();
                    int v30 = this.c.getMeasuredHeight() + v27;
                    this.c.layout(v29, v27, v18, v30);
                    v31 = v29 - this.r;
                    v27 = v30 + b24.bottomMargin;
                }
                else {
                    v31 = v18;
                }
                if(z3) {
                    int v32 = v27 + ((b2)this.d.getLayoutParams()).topMargin;
                    int v33 = this.d.getMeasuredWidth();
                    int v34 = this.d.getMeasuredHeight();
                    this.d.layout(v18 - v33, v32, v18, v34 + v32);
                    v35 = v18 - this.r;
                }
                else {
                    v35 = v18;
                }
                if(z4) {
                    v18 = Math.min(v31, v35);
                }
            }
            else {
                int v36 = (z4 ? this.q : 0) - arr_v[0];
                v17 += Math.max(0, v36);
                arr_v[0] = Math.max(0, -v36);
                if(z2) {
                    b2 b25 = (b2)this.c.getLayoutParams();
                    int v37 = this.c.getMeasuredWidth() + v17;
                    int v38 = this.c.getMeasuredHeight() + v27;
                    this.c.layout(v17, v27, v37, v38);
                    v39 = v37 + this.r;
                    v27 = v38 + b25.bottomMargin;
                }
                else {
                    v39 = v17;
                }
                if(z3) {
                    int v40 = v27 + ((b2)this.d.getLayoutParams()).topMargin;
                    int v41 = this.d.getMeasuredWidth() + v17;
                    int v42 = this.d.getMeasuredHeight();
                    this.d.layout(v17, v40, v41, v42 + v40);
                    v43 = v41 + this.r;
                }
                else {
                    v43 = v17;
                }
                if(z4) {
                    v17 = Math.max(v39, v43);
                }
            }
        }
        ArrayList arrayList0 = this.E;
        this.a(arrayList0, 3);
        int v44 = arrayList0.size();
        int v45 = v17;
        for(int v46 = 0; v46 < v44; ++v46) {
            v45 = this.n(((View)arrayList0.get(v46)), v45, v12, arr_v);
        }
        this.a(arrayList0, 5);
        int v47 = arrayList0.size();
        for(int v48 = 0; v48 < v47; ++v48) {
            v18 = this.o(((View)arrayList0.get(v48)), v18, v12, arr_v);
        }
        this.a(arrayList0, 1);
        int v49 = arr_v[0];
        int v50 = arrayList0.size();
        int v51 = arr_v[1];
        int v52 = v49;
        int v53 = 0;
        int v54 = 0;
        while(v53 < v50) {
            View view0 = (View)arrayList0.get(v53);
            b2 b26 = (b2)view0.getLayoutParams();
            int v55 = b26.leftMargin - v52;
            int v56 = b26.rightMargin - v51;
            v54 += view0.getMeasuredWidth() + Math.max(0, v55) + Math.max(0, v56);
            ++v53;
            v51 = Math.max(0, -v56);
            v52 = Math.max(0, -v55);
        }
        int v58 = (v4 - v6 - v7) / 2 + v6 - v54 / 2;
        int v59 = v54 + v58;
        if(v58 >= v45) {
            v45 = v59 <= v18 ? v58 : v58 - (v59 - v18);
        }
        int v60 = arrayList0.size();
        for(int v57 = 0; v57 < v60; ++v57) {
            v45 = this.n(((View)arrayList0.get(v57)), v45, v12, arr_v);
        }
        arrayList0.clear();
    }

    @Override  // android.view.View
    public void onMeasure(int v, int v1) {
        int v29;
        int v28;
        int v27;
        int v13;
        int v7;
        int v6;
        int v4;
        boolean z = l2.isLayoutRtl(this);
        int v2 = 0;
        if(this.r(this.e)) {
            this.q(this.e, v, 0, v1, this.p);
            int v3 = this.e.getMeasuredWidth();
            v4 = Toolbar.k(this.e) + v3;
            int v5 = this.e.getMeasuredHeight();
            v6 = Math.max(0, Toolbar.l(this.e) + v5);
            v7 = View.combineMeasuredStates(0, this.e.getMeasuredState());
        }
        else {
            v4 = 0;
            v6 = 0;
            v7 = 0;
        }
        if(this.r(this.i)) {
            this.q(this.i, v, 0, v1, this.p);
            int v8 = this.i.getMeasuredWidth();
            v4 = Toolbar.k(this.i) + v8;
            int v9 = this.i.getMeasuredHeight();
            v6 = Math.max(v6, Toolbar.l(this.i) + v9);
            v7 = View.combineMeasuredStates(v7, this.i.getMeasuredState());
        }
        int v10 = this.getCurrentContentInsetStart();
        int v11 = Math.max(v10, v4);
        int[] arr_v = this.G;
        arr_v[z] = Math.max(0, v10 - v4);
        if(this.r(this.b)) {
            this.q(this.b, v, v11, v1, this.p);
            int v12 = this.b.getMeasuredWidth();
            v13 = Toolbar.k(this.b) + v12;
            int v14 = this.b.getMeasuredHeight();
            v6 = Math.max(v6, Toolbar.l(this.b) + v14);
            v7 = View.combineMeasuredStates(v7, this.b.getMeasuredState());
        }
        else {
            v13 = 0;
        }
        int v15 = this.getCurrentContentInsetEnd();
        int v16 = v11 + Math.max(v15, v13);
        arr_v[!z] = Math.max(0, v15 - v13);
        if(this.r(this.j)) {
            v16 += this.p(this.j, v, v16, v1, 0, arr_v);
            int v17 = this.j.getMeasuredHeight();
            v6 = Math.max(v6, Toolbar.l(this.j) + v17);
            v7 = View.combineMeasuredStates(v7, this.j.getMeasuredState());
        }
        if(this.r(this.f)) {
            v16 += this.p(this.f, v, v16, v1, 0, arr_v);
            int v18 = this.f.getMeasuredHeight();
            v6 = Math.max(v6, Toolbar.l(this.f) + v18);
            v7 = View.combineMeasuredStates(v7, this.f.getMeasuredState());
        }
        int v19 = this.getChildCount();
        for(int v20 = 0; v20 < v19; ++v20) {
            View view0 = this.getChildAt(v20);
            if(((b2)view0.getLayoutParams()).a == 0 && this.r(view0)) {
                v16 += this.p(view0, v, v16, v1, 0, arr_v);
                int v21 = view0.getMeasuredHeight();
                v6 = Math.max(v6, Toolbar.l(view0) + v21);
                v7 = View.combineMeasuredStates(v7, view0.getMeasuredState());
            }
        }
        int v22 = this.s + this.t;
        int v23 = this.q + this.r;
        if(this.r(this.c)) {
            this.p(this.c, v, v16 + v23, v1, v22, arr_v);
            int v24 = this.c.getMeasuredWidth();
            int v25 = Toolbar.k(this.c);
            int v26 = this.c.getMeasuredHeight();
            v27 = Toolbar.l(this.c) + v26;
            v28 = View.combineMeasuredStates(v7, this.c.getMeasuredState());
            v29 = v25 + v24;
        }
        else {
            v27 = 0;
            v28 = v7;
            v29 = 0;
        }
        if(this.r(this.d)) {
            v29 = Math.max(v29, this.p(this.d, v, v16 + v23, v1, v27 + v22, arr_v));
            int v30 = this.d.getMeasuredHeight();
            v27 += Toolbar.l(this.d) + v30;
            v28 = View.combineMeasuredStates(v28, this.d.getMeasuredState());
        }
        int v31 = this.getPaddingLeft();
        int v32 = this.getPaddingRight();
        int v33 = this.getPaddingTop();
        int v34 = this.getPaddingBottom();
        int v35 = View.resolveSizeAndState(Math.max(v32 + v31 + (v16 + v29), this.getSuggestedMinimumWidth()), v, 0xFF000000 & v28);
        int v36 = View.resolveSizeAndState(Math.max(v34 + v33 + Math.max(v6, v27), this.getSuggestedMinimumHeight()), v1, v28 << 16);
        if(this.Q) {
            int v37 = this.getChildCount();
            for(int v38 = 0; v38 < v37; ++v38) {
                View view1 = this.getChildAt(v38);
                if(this.r(view1) && view1.getMeasuredWidth() > 0 && view1.getMeasuredHeight() > 0) {
                    v2 = v36;
                    this.setMeasuredDimension(v35, v2);
                    return;
                }
            }
        }
        else {
            v2 = v36;
        }
        this.setMeasuredDimension(v35, v2);
    }

    @Override  // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable0) {
        if(!(parcelable0 instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable0);
            return;
        }
        super.onRestoreInstanceState(((SavedState)parcelable0).getSuperState());
        p p0 = this.b == null ? null : this.b.peekMenu();
        int v = ((SavedState)parcelable0).c;
        if(v != 0 && this.N != null && p0 != null) {
            MenuItem menuItem0 = p0.findItem(v);
            if(menuItem0 != null) {
                menuItem0.expandActionView();
            }
        }
        if(((SavedState)parcelable0).d) {
            this.removeCallbacks(this.U);
            this.post(this.U);
        }
    }

    @Override  // android.view.View
    public void onRtlPropertiesChanged(int v) {
        super.onRtlPropertiesChanged(v);
        this.d();
        this.u.setDirection(v == 1);
    }

    @Override  // android.view.View
    public Parcelable onSaveInstanceState() {
        Parcelable parcelable0 = new SavedState(super.onSaveInstanceState());
        a2 a20 = this.N;
        if(a20 != null) {
            t t0 = a20.c;
            if(t0 != null) {
                parcelable0.c = t0.getItemId();
            }
        }
        parcelable0.d = this.isOverflowMenuShowing();
        return parcelable0;
    }

    @Override  // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent0) {
        int v = motionEvent0.getActionMasked();
        if(v == 0) {
            this.C = false;
        }
        if(!this.C && (v == 0 && !super.onTouchEvent(motionEvent0))) {
            this.C = true;
        }
        if(v == 1 || v == 3) {
            this.C = false;
        }
        return true;
    }

    public final int p(View view0, int v, int v1, int v2, int v3, int[] arr_v) {
        ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0 = (ViewGroup.MarginLayoutParams)view0.getLayoutParams();
        int v4 = viewGroup$MarginLayoutParams0.leftMargin - arr_v[0];
        int v5 = viewGroup$MarginLayoutParams0.rightMargin - arr_v[1];
        int v6 = Math.max(0, v5) + Math.max(0, v4);
        arr_v[0] = Math.max(0, -v4);
        arr_v[1] = Math.max(0, -v5);
        int v7 = this.getPaddingLeft();
        int v8 = ViewGroup.getChildMeasureSpec(v, this.getPaddingRight() + v7 + v6 + v1, viewGroup$MarginLayoutParams0.width);
        int v9 = this.getPaddingTop();
        view0.measure(v8, ViewGroup.getChildMeasureSpec(v2, this.getPaddingBottom() + v9 + viewGroup$MarginLayoutParams0.topMargin + viewGroup$MarginLayoutParams0.bottomMargin + v3, viewGroup$MarginLayoutParams0.height));
        return view0.getMeasuredWidth() + v6;
    }

    public final void q(View view0, int v, int v1, int v2, int v3) {
        ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0 = (ViewGroup.MarginLayoutParams)view0.getLayoutParams();
        int v4 = this.getPaddingLeft();
        int v5 = ViewGroup.getChildMeasureSpec(v, this.getPaddingRight() + v4 + viewGroup$MarginLayoutParams0.leftMargin + viewGroup$MarginLayoutParams0.rightMargin + v1, viewGroup$MarginLayoutParams0.width);
        int v6 = this.getPaddingTop();
        int v7 = ViewGroup.getChildMeasureSpec(v2, this.getPaddingBottom() + v6 + viewGroup$MarginLayoutParams0.topMargin + viewGroup$MarginLayoutParams0.bottomMargin, viewGroup$MarginLayoutParams0.height);
        int v8 = View.MeasureSpec.getMode(v7);
        if(v8 != 0x40000000 && v3 >= 0) {
            if(v8 != 0) {
                v3 = Math.min(View.MeasureSpec.getSize(v7), v3);
            }
            v7 = View.MeasureSpec.makeMeasureSpec(v3, 0x40000000);
        }
        view0.measure(v5, v7);
    }

    public final boolean r(View view0) {
        return view0 != null && view0.getParent() == this && view0.getVisibility() != 8;
    }

    @Override  // androidx.core.view.H
    public void removeMenuProvider(Q q0) {
        this.H.removeMenuProvider(q0);
    }

    public final void s() {
        if(Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher onBackInvokedDispatcher0 = Z1.a(this);
            boolean z = this.hasExpandedActionView() && onBackInvokedDispatcher0 != null && this.isAttachedToWindow() && this.T;
            if(z && this.S == null) {
                if(this.R == null) {
                    this.R = Z1.b(new U1(this, 0));
                }
                Z1.c(onBackInvokedDispatcher0, this.R);
                this.S = onBackInvokedDispatcher0;
                return;
            }
            if(!z) {
                OnBackInvokedDispatcher onBackInvokedDispatcher1 = this.S;
                if(onBackInvokedDispatcher1 != null) {
                    Z1.d(onBackInvokedDispatcher1, this.R);
                    this.S = null;
                }
            }
        }
    }

    public void setBackInvokedCallbackEnabled(boolean z) {
        if(this.T != z) {
            this.T = z;
            this.s();
        }
    }

    public void setCollapseContentDescription(int v) {
        this.setCollapseContentDescription((v == 0 ? null : this.getContext().getText(v)));
    }

    public void setCollapseContentDescription(CharSequence charSequence0) {
        if(!TextUtils.isEmpty(charSequence0)) {
            this.c();
        }
        AppCompatImageButton appCompatImageButton0 = this.i;
        if(appCompatImageButton0 != null) {
            appCompatImageButton0.setContentDescription(charSequence0);
        }
    }

    public void setCollapseIcon(int v) {
        this.setCollapseIcon(m.a.getDrawable(this.getContext(), v));
    }

    public void setCollapseIcon(Drawable drawable0) {
        if(drawable0 != null) {
            this.c();
            this.i.setImageDrawable(drawable0);
            return;
        }
        AppCompatImageButton appCompatImageButton0 = this.i;
        if(appCompatImageButton0 != null) {
            appCompatImageButton0.setImageDrawable(this.g);
        }
    }

    public void setCollapsible(boolean z) {
        this.Q = z;
        this.requestLayout();
    }

    public void setContentInsetEndWithActions(int v) {
        if(v < 0) {
            v = 0x80000000;
        }
        if(v != this.w) {
            this.w = v;
            if(this.getNavigationIcon() != null) {
                this.requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int v) {
        if(v < 0) {
            v = 0x80000000;
        }
        if(v != this.v) {
            this.v = v;
            if(this.getNavigationIcon() != null) {
                this.requestLayout();
            }
        }
    }

    public void setContentInsetsAbsolute(int v, int v1) {
        this.d();
        this.u.setAbsolute(v, v1);
    }

    public void setContentInsetsRelative(int v, int v1) {
        this.d();
        this.u.setRelative(v, v1);
    }

    public void setLogo(int v) {
        this.setLogo(m.a.getDrawable(this.getContext(), v));
    }

    public void setLogo(Drawable drawable0) {
        if(drawable0 != null) {
            if(this.f == null) {
                this.f = new AppCompatImageView(this.getContext());
            }
            if(!this.m(this.f)) {
                this.b(this.f, true);
            }
        }
        else if(this.f != null && this.m(this.f)) {
            this.removeView(this.f);
            this.F.remove(this.f);
        }
        AppCompatImageView appCompatImageView0 = this.f;
        if(appCompatImageView0 != null) {
            appCompatImageView0.setImageDrawable(drawable0);
        }
    }

    public void setLogoDescription(int v) {
        this.setLogoDescription(this.getContext().getText(v));
    }

    public void setLogoDescription(CharSequence charSequence0) {
        if(!TextUtils.isEmpty(charSequence0) && this.f == null) {
            this.f = new AppCompatImageView(this.getContext());
        }
        AppCompatImageView appCompatImageView0 = this.f;
        if(appCompatImageView0 != null) {
            appCompatImageView0.setContentDescription(charSequence0);
        }
    }

    public void setMenu(p p0, b b0) {
        if(p0 == null && this.b == null) {
            return;
        }
        this.f();
        p p1 = this.b.peekMenu();
        if(p1 == p0) {
            return;
        }
        if(p1 != null) {
            p1.removeMenuPresenter(this.M);
            p1.removeMenuPresenter(this.N);
        }
        if(this.N == null) {
            this.N = new a2(this);
        }
        b0.setExpandedActionViewsExclusive(true);
        if(p0 == null) {
            b0.initForMenu(this.k, null);
            this.N.initForMenu(this.k, null);
            b0.updateMenuView(true);
            this.N.updateMenuView(true);
        }
        else {
            p0.addMenuPresenter(b0, this.k);
            p0.addMenuPresenter(this.N, this.k);
        }
        this.b.setPopupTheme(this.l);
        this.b.setPresenter(b0);
        this.M = b0;
        this.s();
    }

    public void setMenuCallbacks(C c0, n n0) {
        this.O = c0;
        this.P = n0;
        ActionMenuView actionMenuView0 = this.b;
        if(actionMenuView0 != null) {
            actionMenuView0.setMenuCallbacks(c0, n0);
        }
    }

    public void setNavigationContentDescription(int v) {
        this.setNavigationContentDescription((v == 0 ? null : this.getContext().getText(v)));
    }

    public void setNavigationContentDescription(CharSequence charSequence0) {
        if(!TextUtils.isEmpty(charSequence0)) {
            this.g();
        }
        AppCompatImageButton appCompatImageButton0 = this.e;
        if(appCompatImageButton0 != null) {
            appCompatImageButton0.setContentDescription(charSequence0);
            h2.setTooltipText(this.e, charSequence0);
        }
    }

    public void setNavigationIcon(int v) {
        this.setNavigationIcon(m.a.getDrawable(this.getContext(), v));
    }

    public void setNavigationIcon(Drawable drawable0) {
        if(drawable0 != null) {
            this.g();
            if(!this.m(this.e)) {
                this.b(this.e, true);
            }
        }
        else if(this.e != null && this.m(this.e)) {
            this.removeView(this.e);
            this.F.remove(this.e);
        }
        AppCompatImageButton appCompatImageButton0 = this.e;
        if(appCompatImageButton0 != null) {
            appCompatImageButton0.setImageDrawable(drawable0);
        }
    }

    public void setNavigationOnClickListener(View.OnClickListener view$OnClickListener0) {
        this.g();
        this.e.setOnClickListener(view$OnClickListener0);
    }

    public void setOnMenuItemClickListener(c2 c20) {
        this.J = c20;
    }

    public void setOverflowIcon(Drawable drawable0) {
        this.e();
        this.b.setOverflowIcon(drawable0);
    }

    public void setPopupTheme(int v) {
        if(this.l != v) {
            this.l = v;
            if(v == 0) {
                this.k = this.getContext();
                return;
            }
            this.k = new ContextThemeWrapper(this.getContext(), v);
        }
    }

    public void setSubtitle(int v) {
        this.setSubtitle(this.getContext().getText(v));
    }

    public void setSubtitle(CharSequence charSequence0) {
        if(!TextUtils.isEmpty(charSequence0)) {
            if(this.d == null) {
                Context context0 = this.getContext();
                AppCompatTextView appCompatTextView0 = new AppCompatTextView(context0);
                this.d = appCompatTextView0;
                appCompatTextView0.setSingleLine();
                this.d.setEllipsize(TextUtils.TruncateAt.END);
                int v = this.n;
                if(v != 0) {
                    this.d.setTextAppearance(context0, v);
                }
                ColorStateList colorStateList0 = this.B;
                if(colorStateList0 != null) {
                    this.d.setTextColor(colorStateList0);
                }
            }
            if(!this.m(this.d)) {
                this.b(this.d, true);
            }
        }
        else if(this.d != null && this.m(this.d)) {
            this.removeView(this.d);
            this.F.remove(this.d);
        }
        AppCompatTextView appCompatTextView1 = this.d;
        if(appCompatTextView1 != null) {
            appCompatTextView1.setText(charSequence0);
        }
        this.z = charSequence0;
    }

    public void setSubtitleTextAppearance(Context context0, int v) {
        this.n = v;
        AppCompatTextView appCompatTextView0 = this.d;
        if(appCompatTextView0 != null) {
            appCompatTextView0.setTextAppearance(context0, v);
        }
    }

    public void setSubtitleTextColor(int v) {
        this.setSubtitleTextColor(ColorStateList.valueOf(v));
    }

    public void setSubtitleTextColor(ColorStateList colorStateList0) {
        this.B = colorStateList0;
        AppCompatTextView appCompatTextView0 = this.d;
        if(appCompatTextView0 != null) {
            appCompatTextView0.setTextColor(colorStateList0);
        }
    }

    public void setTitle(int v) {
        this.setTitle(this.getContext().getText(v));
    }

    public void setTitle(CharSequence charSequence0) {
        if(!TextUtils.isEmpty(charSequence0)) {
            if(this.c == null) {
                Context context0 = this.getContext();
                AppCompatTextView appCompatTextView0 = new AppCompatTextView(context0);
                this.c = appCompatTextView0;
                appCompatTextView0.setSingleLine();
                this.c.setEllipsize(TextUtils.TruncateAt.END);
                int v = this.m;
                if(v != 0) {
                    this.c.setTextAppearance(context0, v);
                }
                ColorStateList colorStateList0 = this.A;
                if(colorStateList0 != null) {
                    this.c.setTextColor(colorStateList0);
                }
            }
            if(!this.m(this.c)) {
                this.b(this.c, true);
            }
        }
        else if(this.c != null && this.m(this.c)) {
            this.removeView(this.c);
            this.F.remove(this.c);
        }
        AppCompatTextView appCompatTextView1 = this.c;
        if(appCompatTextView1 != null) {
            appCompatTextView1.setText(charSequence0);
        }
        this.y = charSequence0;
    }

    public void setTitleMargin(int v, int v1, int v2, int v3) {
        this.q = v;
        this.s = v1;
        this.r = v2;
        this.t = v3;
        this.requestLayout();
    }

    public void setTitleMarginBottom(int v) {
        this.t = v;
        this.requestLayout();
    }

    public void setTitleMarginEnd(int v) {
        this.r = v;
        this.requestLayout();
    }

    public void setTitleMarginStart(int v) {
        this.q = v;
        this.requestLayout();
    }

    public void setTitleMarginTop(int v) {
        this.s = v;
        this.requestLayout();
    }

    public void setTitleTextAppearance(Context context0, int v) {
        this.m = v;
        AppCompatTextView appCompatTextView0 = this.c;
        if(appCompatTextView0 != null) {
            appCompatTextView0.setTextAppearance(context0, v);
        }
    }

    public void setTitleTextColor(int v) {
        this.setTitleTextColor(ColorStateList.valueOf(v));
    }

    public void setTitleTextColor(ColorStateList colorStateList0) {
        this.A = colorStateList0;
        AppCompatTextView appCompatTextView0 = this.c;
        if(appCompatTextView0 != null) {
            appCompatTextView0.setTextColor(colorStateList0);
        }
    }

    public boolean showOverflowMenu() {
        return this.b != null && this.b.showOverflowMenu();
    }
}

