package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.SparseBooleanArray;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.core.view.c;
import androidx.core.view.e;
import java.util.ArrayList;
import k.g;
import p.a;
import q.E;
import q.F;
import q.L;
import q.d;
import r.n;
import r.o;
import r.p;
import r.r;
import r.s;
import r.t;
import r.w;

public final class b extends d implements c {
    public p A;
    public o B;
    public final t C;
    public int D;
    public r k;
    public Drawable l;
    public boolean m;
    public boolean n;
    public boolean o;
    public int p;
    public int q;
    public int r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public int w;
    public final SparseBooleanArray x;
    public s y;
    public n z;

    public b(Context context0) {
        super(context0, g.abc_action_menu_layout, g.abc_action_menu_item_layout);
        this.x = new SparseBooleanArray();
        this.C = new t(this);
    }

    @Override  // q.d
    public void bindItemView(q.t t0, E e0) {
        e0.initialize(t0, 0);
        ((ActionMenuItemView)e0).setItemInvoker(((ActionMenuView)this.i));
        if(this.B == null) {
            this.B = new o(this);
        }
        ((ActionMenuItemView)e0).setPopupCallback(this.B);
    }

    public boolean dismissPopupMenus() {
        return this.hideOverflowMenu() | this.hideSubMenus();
    }

    @Override  // q.d
    public boolean filterLeftoverView(ViewGroup viewGroup0, int v) {
        if(viewGroup0.getChildAt(v) == this.k) {
            return false;
        }
        viewGroup0.removeViewAt(v);
        return true;
    }

    @Override  // q.d
    public boolean flagActionItems() {
        boolean z4;
        int v14;
        int v9;
        int v8;
        int v;
        ArrayList arrayList0;
        q.p p0 = this.d;
        if(p0 == null) {
            arrayList0 = null;
            v = 0;
        }
        else {
            arrayList0 = p0.getVisibleItems();
            v = arrayList0.size();
        }
        int v1 = this.r;
        int v2 = this.q;
        ViewGroup viewGroup0 = (ViewGroup)this.i;
        boolean z = false;
        int v4 = 0;
        int v5 = 0;
        for(int v3 = 0; v3 < v; ++v3) {
            q.t t0 = (q.t)arrayList0.get(v3);
            if(t0.requiresActionButton()) {
                ++v4;
            }
            else if(t0.requestsActionButton()) {
                ++v5;
            }
            else {
                z = true;
            }
            if(this.v && t0.isActionViewExpanded()) {
                v1 = 0;
            }
        }
        if(this.n && (z || v5 + v4 > v1)) {
            --v1;
        }
        int v6 = v1 - v4;
        SparseBooleanArray sparseBooleanArray0 = this.x;
        sparseBooleanArray0.clear();
        if(this.t) {
            int v7 = this.w;
            v8 = v2 / v7;
            v9 = v2 % v7 / v8 + v7;
        }
        else {
            v8 = 0;
            v9 = 0;
        }
        int v10 = 0;
        int v11 = 0;
        while(v10 < v) {
            q.t t1 = (q.t)arrayList0.get(v10);
            if(t1.requiresActionButton()) {
                View view0 = this.getItemView(t1, null, viewGroup0);
                if(this.t) {
                    v8 -= ActionMenuView.h(view0, v9, v8, 0, 0);
                }
                else {
                    view0.measure(0, 0);
                }
                int v12 = view0.getMeasuredWidth();
                v2 -= v12;
                if(v11 == 0) {
                    v11 = v12;
                }
                int v13 = t1.getGroupId();
                if(v13 != 0) {
                    sparseBooleanArray0.put(v13, true);
                }
                t1.setIsActionButton(true);
                v14 = v;
            }
            else if(t1.requestsActionButton()) {
                int v15 = t1.getGroupId();
                boolean z1 = sparseBooleanArray0.get(v15);
                boolean z2 = (v6 > 0 || z1) && v2 > 0 && (!this.t || v8 > 0);
                boolean z3 = z2;
                v14 = v;
                if(z2) {
                    View view1 = this.getItemView(t1, null, viewGroup0);
                    if(this.t) {
                        int v16 = ActionMenuView.h(view1, v9, v8, 0, 0);
                        v8 -= v16;
                        if(v16 == 0) {
                            z3 = false;
                        }
                    }
                    else {
                        view1.measure(0, 0);
                    }
                    int v17 = view1.getMeasuredWidth();
                    v2 -= v17;
                    if(v11 == 0) {
                        v11 = v17;
                    }
                    if(!this.t) {
                        if(v2 + v11 > 0) {
                            z4 = true;
                        }
                    }
                    else if(v2 >= 0) {
                        z4 = true;
                    }
                    else {
                        z4 = false;
                    }
                    z2 = z3 & z4;
                }
                if(z2 && v15 != 0) {
                    sparseBooleanArray0.put(v15, true);
                }
                else if(z1) {
                    sparseBooleanArray0.put(v15, false);
                    for(int v18 = 0; v18 < v10; ++v18) {
                        q.t t2 = (q.t)arrayList0.get(v18);
                        if(t2.getGroupId() == v15) {
                            if(t2.isActionButton()) {
                                ++v6;
                            }
                            t2.setIsActionButton(false);
                        }
                    }
                }
                if(z2) {
                    --v6;
                }
                t1.setIsActionButton(z2);
            }
            else {
                v14 = v;
                t1.setIsActionButton(((boolean)0));
            }
            ++v10;
            v = v14;
        }
        return true;
    }

    @Override  // q.d
    public View getItemView(q.t t0, View view0, ViewGroup viewGroup0) {
        View view1 = t0.getActionView();
        if(view1 == null || t0.hasCollapsibleActionView()) {
            view1 = super.getItemView(t0, view0, viewGroup0);
        }
        view1.setVisibility((t0.isActionViewExpanded() ? 8 : 0));
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = view1.getLayoutParams();
        ((ActionMenuView)viewGroup0).getClass();
        if(!(viewGroup$LayoutParams0 instanceof w)) {
            view1.setLayoutParams(ActionMenuView.f(viewGroup$LayoutParams0));
        }
        return view1;
    }

    @Override  // q.d
    public F getMenuView(ViewGroup viewGroup0) {
        F f0 = this.i;
        F f1 = super.getMenuView(viewGroup0);
        if(f0 != f1) {
            ((ActionMenuView)f1).setPresenter(this);
        }
        return f1;
    }

    public Drawable getOverflowIcon() {
        r r0 = this.k;
        if(r0 != null) {
            return r0.getDrawable();
        }
        return this.m ? this.l : null;
    }

    public boolean hideOverflowMenu() {
        p p0 = this.A;
        if(p0 != null) {
            F f0 = this.i;
            if(f0 != null) {
                ((View)f0).removeCallbacks(p0);
                this.A = null;
                return true;
            }
        }
        s s0 = this.y;
        if(s0 != null) {
            s0.dismiss();
            return true;
        }
        return false;
    }

    public boolean hideSubMenus() {
        n n0 = this.z;
        if(n0 != null) {
            n0.dismiss();
            return true;
        }
        return false;
    }

    @Override  // q.d
    public void initForMenu(Context context0, q.p p0) {
        super.initForMenu(context0, p0);
        Resources resources0 = context0.getResources();
        a a0 = a.get(context0);
        if(!this.o) {
            this.n = true;
        }
        if(!this.u) {
            this.p = a0.getEmbeddedMenuWidthLimit();
        }
        if(!this.s) {
            this.r = a0.getMaxActionButtons();
        }
        int v = this.p;
        if(this.n) {
            if(this.k == null) {
                r r0 = new r(this, this.b);
                this.k = r0;
                if(this.m) {
                    r0.setImageDrawable(this.l);
                    this.l = null;
                    this.m = false;
                }
                this.k.measure(0, 0);
            }
            v -= this.k.getMeasuredWidth();
        }
        else {
            this.k = null;
        }
        this.q = v;
        this.w = (int)(resources0.getDisplayMetrics().density * 56.0f);
    }

    public boolean isOverflowMenuShowPending() {
        return this.A != null || this.isOverflowMenuShowing();
    }

    public boolean isOverflowMenuShowing() {
        return this.y != null && this.y.isShowing();
    }

    public boolean isOverflowReserved() {
        return this.n;
    }

    @Override  // q.d
    public void onCloseMenu(q.p p0, boolean z) {
        this.dismissPopupMenus();
        super.onCloseMenu(p0, z);
    }

    public void onConfigurationChanged(Configuration configuration0) {
        if(!this.s) {
            this.r = a.get(this.c).getMaxActionButtons();
        }
        q.p p0 = this.d;
        if(p0 != null) {
            p0.onItemsChanged(true);
        }
    }

    @Override  // q.d
    public void onRestoreInstanceState(Parcelable parcelable0) {
        if(!(parcelable0 instanceof ActionMenuPresenter.SavedState)) {
            return;
        }
        int v = ((ActionMenuPresenter.SavedState)parcelable0).openSubMenuId;
        if(v > 0) {
            MenuItem menuItem0 = this.d.findItem(v);
            if(menuItem0 != null) {
                this.onSubMenuSelected(((L)menuItem0.getSubMenu()));
            }
        }
    }

    @Override  // q.d
    public Parcelable onSaveInstanceState() {
        Parcelable parcelable0 = new ActionMenuPresenter.SavedState();  // 初始化器: Ljava/lang/Object;-><init>()V
        parcelable0.openSubMenuId = this.D;
        return parcelable0;
    }

    @Override  // q.d
    public boolean onSubMenuSelected(L l0) {
        boolean z = false;
        if(!l0.hasVisibleItems()) {
            return false;
        }
        L l1;
        for(l1 = l0; l1.getParentMenu() != this.d; l1 = (L)l1.getParentMenu()) {
        }
        MenuItem menuItem0 = l1.getItem();
        ViewGroup viewGroup0 = (ViewGroup)this.i;
        View view0 = null;
        if(viewGroup0 != null) {
            int v = viewGroup0.getChildCount();
            for(int v1 = 0; v1 < v; ++v1) {
                View view1 = viewGroup0.getChildAt(v1);
                if(view1 instanceof E && ((E)view1).getItemData() == menuItem0) {
                    view0 = view1;
                    break;
                }
            }
        }
        if(view0 == null) {
            return false;
        }
        this.D = l0.getItem().getItemId();
        int v2 = l0.size();
        for(int v3 = 0; v3 < v2; ++v3) {
            MenuItem menuItem1 = l0.getItem(v3);
            if(menuItem1.isVisible() && menuItem1.getIcon() != null) {
                z = true;
                break;
            }
        }
        n n0 = new n(this, this.c, l0, view0);
        this.z = n0;
        n0.setForceShowIcon(z);
        this.z.show();
        super.onSubMenuSelected(l0);
        return true;
    }

    @Override  // androidx.core.view.c
    public void onSubUiVisibilityChanged(boolean z) {
        if(z) {
            super.onSubMenuSelected(null);
            return;
        }
        q.p p0 = this.d;
        if(p0 != null) {
            p0.close(false);
        }
    }

    public void setExpandedActionViewsExclusive(boolean z) {
        this.v = z;
    }

    public void setItemLimit(int v) {
        this.r = v;
        this.s = true;
    }

    public void setMenuView(ActionMenuView actionMenuView0) {
        this.i = actionMenuView0;
        actionMenuView0.initialize(this.d);
    }

    public void setOverflowIcon(Drawable drawable0) {
        r r0 = this.k;
        if(r0 != null) {
            r0.setImageDrawable(drawable0);
            return;
        }
        this.m = true;
        this.l = drawable0;
    }

    public void setReserveOverflow(boolean z) {
        this.n = z;
        this.o = true;
    }

    public void setWidthLimit(int v, boolean z) {
        this.p = v;
        this.t = z;
        this.u = true;
    }

    @Override  // q.d
    public boolean shouldIncludeItem(int v, q.t t0) {
        return t0.isActionButton();
    }

    public boolean showOverflowMenu() {
        if(this.n && !this.isOverflowMenuShowing() && (this.d != null && this.i != null && this.A == null && !this.d.getNonActionItems().isEmpty())) {
            p p0 = new p(this, new s(this, this.c, this.d, this.k, true));
            this.A = p0;
            ((View)this.i).post(p0);
            return true;
        }
        return false;
    }

    @Override  // q.d
    public void updateMenuView(boolean z) {
        super.updateMenuView(z);
        ((View)this.i).requestLayout();
        q.p p0 = this.d;
        int v = 0;
        if(p0 != null) {
            ArrayList arrayList0 = p0.getActionItems();
            int v1 = arrayList0.size();
            for(int v2 = 0; v2 < v1; ++v2) {
                e e0 = ((q.t)arrayList0.get(v2)).getSupportActionProvider();
                if(e0 != null) {
                    e0.setSubUiVisibilityListener(this);
                }
            }
        }
        ArrayList arrayList1 = this.d == null ? null : this.d.getNonActionItems();
        if(this.n && arrayList1 != null) {
            int v3 = arrayList1.size();
            if(v3 == 1) {
                v = !((q.t)arrayList1.get(0)).isActionViewExpanded();
            }
            else if(v3 > 0) {
                v = 1;
            }
        }
        if(v == 0) {
            r r0 = this.k;
            if(r0 != null) {
                ViewParent viewParent0 = r0.getParent();
                F f0 = this.i;
                if(viewParent0 == f0) {
                    ((ViewGroup)f0).removeView(this.k);
                }
            }
        }
        else {
            if(this.k == null) {
                this.k = new r(this, this.b);
            }
            ViewGroup viewGroup0 = (ViewGroup)this.k.getParent();
            if(viewGroup0 != this.i) {
                if(viewGroup0 != null) {
                    viewGroup0.removeView(this.k);
                }
                ActionMenuView actionMenuView0 = (ActionMenuView)this.i;
                actionMenuView0.addView(this.k, actionMenuView0.generateOverflowButtonLayoutParams());
            }
        }
        ((ActionMenuView)this.i).setOverflowReserved(this.n);
    }
}

