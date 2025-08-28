package q;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Parcelable;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View.OnKeyListener;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow.OnDismissListener;
import android.widget.TextView;
import java.util.ArrayList;
import k.d;
import k.g;
import r.e1;

public final class j extends z implements View.OnKeyListener, PopupWindow.OnDismissListener {
    public PopupWindow.OnDismissListener A;
    public boolean B;
    public static final int C;
    public final Context c;
    public final int d;
    public final int e;
    public final int f;
    public final boolean g;
    public final Handler h;
    public final ArrayList i;
    public final ArrayList j;
    public final e k;
    public final f l;
    public final h m;
    public int n;
    public int o;
    public View p;
    public View q;
    public int r;
    public boolean s;
    public boolean t;
    public int u;
    public int v;
    public boolean w;
    public boolean x;
    public C y;
    public ViewTreeObserver z;

    static {
        j.C = g.abc_cascading_menu_item_layout;
    }

    public j(Context context0, View view0, int v, int v1, boolean z) {
        super();
        this.i = new ArrayList();
        this.j = new ArrayList();
        this.k = new e(this);
        this.l = new f(this);
        this.m = new h(this);
        int v2 = 0;
        this.n = 0;
        this.o = 0;
        this.c = context0;
        this.p = view0;
        this.e = v;
        this.f = v1;
        this.g = z;
        this.w = false;
        if(view0.getLayoutDirection() != 1) {
            v2 = 1;
        }
        this.r = v2;
        Resources resources0 = context0.getResources();
        this.d = Math.max(resources0.getDisplayMetrics().widthPixels / 2, resources0.getDimensionPixelSize(d.abc_config_prefDialogWidth));
        this.h = new Handler();
    }

    @Override  // q.z
    public void addMenu(p p0) {
        p0.addMenuPresenter(this, this.c);
        if(this.isShowing()) {
            this.b(p0);
            return;
        }
        this.i.add(p0);
    }

    public final void b(p p0) {
        int v10;
        m m1;
        int v5;
        View view0;
        i i0;
        boolean z;
        Context context0 = this.c;
        LayoutInflater layoutInflater0 = LayoutInflater.from(context0);
        m m0 = new m(p0, layoutInflater0, this.g, j.C);
        if(!this.isShowing() && this.w) {
            m0.setForceShowIcon(true);
        }
        else if(this.isShowing()) {
            int v = p0.size();
            for(int v1 = 0; true; ++v1) {
                z = false;
                if(v1 >= v) {
                    break;
                }
                MenuItem menuItem0 = p0.getItem(v1);
                if(menuItem0.isVisible() && menuItem0.getIcon() != null) {
                    z = true;
                    break;
                }
            }
            m0.setForceShowIcon(z);
        }
        int v2 = z.a(m0, context0, this.d);
        e1 e10 = new e1(context0, null, this.e, this.f);
        e10.setHoverListener(this.m);
        e10.setOnItemClickListener(this);
        e10.setOnDismissListener(this);
        e10.setAnchorView(this.p);
        e10.setDropDownGravity(this.o);
        e10.setModal(true);
        e10.setInputMethodMode(2);
        e10.setAdapter(m0);
        e10.setContentWidth(v2);
        e10.setDropDownGravity(this.o);
        ArrayList arrayList0 = this.j;
        if(arrayList0.size() > 0) {
            i0 = (i)net.daum.android.cafe.widget.errorlayout.d.b(arrayList0, 1);
            p p1 = i0.menu;
            int v3 = p1.size();
            for(int v4 = 0; true; ++v4) {
                MenuItem menuItem1 = null;
                if(v4 >= v3) {
                    break;
                }
                MenuItem menuItem2 = p1.getItem(v4);
                if(menuItem2.hasSubMenu() && p0 == menuItem2.getSubMenu()) {
                    menuItem1 = menuItem2;
                    break;
                }
            }
            if(menuItem1 == null) {
                view0 = null;
            }
            else {
                ListView listView0 = i0.getListView();
                ListAdapter listAdapter0 = listView0.getAdapter();
                if(listAdapter0 instanceof HeaderViewListAdapter) {
                    v5 = ((HeaderViewListAdapter)listAdapter0).getHeadersCount();
                    m1 = (m)((HeaderViewListAdapter)listAdapter0).getWrappedAdapter();
                }
                else {
                    m1 = (m)listAdapter0;
                    v5 = 0;
                }
                int v6 = m1.getCount();
                int v7;
                for(v7 = 0; true; ++v7) {
                    if(v7 >= v6) {
                        v7 = -1;
                        break;
                    }
                    if(menuItem1 == m1.getItem(v7)) {
                        break;
                    }
                }
                if(v7 == -1) {
                    view0 = null;
                }
                else {
                    int v8 = v7 + v5 - listView0.getFirstVisiblePosition();
                    view0 = v8 < 0 || v8 >= listView0.getChildCount() ? null : listView0.getChildAt(v8);
                }
            }
        }
        else {
            view0 = null;
            i0 = null;
        }
        if(view0 == null) {
            if(this.s) {
                e10.setHorizontalOffset(this.u);
            }
            if(this.t) {
                e10.setVerticalOffset(this.v);
            }
            e10.setEpicenterBounds(this.getEpicenterBounds());
        }
        else {
            e10.setTouchModal(false);
            e10.setEnterTransition(null);
            ListView listView1 = ((i)arrayList0.get(arrayList0.size() - 1)).getListView();
            int[] arr_v = new int[2];
            listView1.getLocationOnScreen(arr_v);
            Rect rect0 = new Rect();
            this.q.getWindowVisibleDisplayFrame(rect0);
            if(this.r == 1) {
                int v9 = arr_v[0];
                v10 = listView1.getWidth() + v9 + v2 <= rect0.right ? 1 : 0;
            }
            else {
                v10 = arr_v[0] - v2 >= 0 ? 0 : 1;
            }
            this.r = v10;
            e10.setAnchorView(view0);
            if((this.o & 5) != 5) {
                v2 = v10 == 1 ? -v2 : view0.getWidth();
            }
            else if(v10 != 1) {
                v2 = -view0.getWidth();
            }
            e10.setHorizontalOffset(v2);
            e10.setOverlapAnchor(true);
            e10.setVerticalOffset(0);
        }
        arrayList0.add(new i(e10, p0, this.r));
        e10.show();
        ListView listView2 = e10.getListView();
        listView2.setOnKeyListener(this);
        if(i0 == null && this.x && p0.getHeaderTitle() != null) {
            FrameLayout frameLayout0 = (FrameLayout)layoutInflater0.inflate(g.abc_popup_menu_header_item_layout, listView2, false);
            TextView textView0 = (TextView)frameLayout0.findViewById(0x1020016);
            frameLayout0.setEnabled(false);
            textView0.setText(p0.getHeaderTitle());
            listView2.addHeaderView(frameLayout0, null, false);
            e10.show();
        }
    }

    @Override  // q.z
    public void dismiss() {
        ArrayList arrayList0 = this.j;
        int v = arrayList0.size();
        if(v > 0) {
            i[] arr_i = (i[])arrayList0.toArray(new i[v]);
            for(int v1 = v - 1; v1 >= 0; --v1) {
                i i0 = arr_i[v1];
                if(i0.window.isShowing()) {
                    i0.window.dismiss();
                }
            }
        }
    }

    @Override  // q.z
    public boolean flagActionItems() {
        return false;
    }

    // 去混淆评级： 低(20)
    @Override  // q.z
    public ListView getListView() {
        return this.j.isEmpty() ? null : ((i)net.daum.android.cafe.widget.errorlayout.d.b(this.j, 1)).getListView();
    }

    @Override  // q.z
    public boolean isShowing() {
        return this.j.size() > 0 && ((i)this.j.get(0)).window.isShowing();
    }

    @Override  // q.z
    public void onCloseMenu(p p0, boolean z) {
        ArrayList arrayList0 = this.j;
        int v = arrayList0.size();
        int v1;
        for(v1 = 0; true; ++v1) {
            if(v1 >= v) {
                v1 = -1;
                break;
            }
            if(p0 == ((i)arrayList0.get(v1)).menu) {
                break;
            }
        }
        if(v1 < 0) {
            return;
        }
        if(v1 + 1 < arrayList0.size()) {
            ((i)arrayList0.get(v1 + 1)).menu.close(false);
        }
        i i0 = (i)arrayList0.remove(v1);
        i0.menu.removeMenuPresenter(this);
        if(this.B) {
            i0.window.setExitTransition(null);
            i0.window.setAnimationStyle(0);
        }
        i0.window.dismiss();
        int v2 = arrayList0.size();
        if(v2 > 0) {
            this.r = ((i)arrayList0.get(v2 - 1)).position;
        }
        else {
            this.r = this.p.getLayoutDirection() == 1 ? 0 : 1;
        }
        if(v2 == 0) {
            this.dismiss();
            C c0 = this.y;
            if(c0 != null) {
                c0.onCloseMenu(p0, true);
            }
            ViewTreeObserver viewTreeObserver0 = this.z;
            if(viewTreeObserver0 != null) {
                if(viewTreeObserver0.isAlive()) {
                    this.z.removeGlobalOnLayoutListener(this.k);
                }
                this.z = null;
            }
            this.q.removeOnAttachStateChangeListener(this.l);
            this.A.onDismiss();
            return;
        }
        if(z) {
            ((i)arrayList0.get(0)).menu.close(false);
        }
    }

    @Override  // android.widget.PopupWindow$OnDismissListener
    public void onDismiss() {
        i i0;
        ArrayList arrayList0 = this.j;
        int v = arrayList0.size();
        for(int v1 = 0; true; ++v1) {
            i0 = null;
            if(v1 >= v) {
                break;
            }
            i i1 = (i)arrayList0.get(v1);
            if(!i1.window.isShowing()) {
                i0 = i1;
                break;
            }
        }
        if(i0 != null) {
            i0.menu.close(false);
        }
    }

    @Override  // android.view.View$OnKeyListener
    public boolean onKey(View view0, int v, KeyEvent keyEvent0) {
        if(keyEvent0.getAction() == 1 && v == 82) {
            this.dismiss();
            return true;
        }
        return false;
    }

    @Override  // q.z
    public void onRestoreInstanceState(Parcelable parcelable0) {
    }

    @Override  // q.z
    public Parcelable onSaveInstanceState() {
        return null;
    }

    @Override  // q.z
    public boolean onSubMenuSelected(L l0) {
        for(Object object0: this.j) {
            i i0 = (i)object0;
            if(l0 == i0.menu) {
                i0.getListView().requestFocus();
                return true;
            }
            if(false) {
                break;
            }
        }
        if(l0.hasVisibleItems()) {
            this.addMenu(l0);
            C c0 = this.y;
            if(c0 != null) {
                c0.onOpenSubMenu(l0);
            }
            return true;
        }
        return false;
    }

    @Override  // q.z
    public void setAnchorView(View view0) {
        if(this.p != view0) {
            this.p = view0;
            this.o = androidx.core.view.z.getAbsoluteGravity(this.n, view0.getLayoutDirection());
        }
    }

    @Override  // q.z
    public void setCallback(C c0) {
        this.y = c0;
    }

    @Override  // q.z
    public void setForceShowIcon(boolean z) {
        this.w = z;
    }

    @Override  // q.z
    public void setGravity(int v) {
        if(this.n != v) {
            this.n = v;
            this.o = androidx.core.view.z.getAbsoluteGravity(v, this.p.getLayoutDirection());
        }
    }

    @Override  // q.z
    public void setHorizontalOffset(int v) {
        this.s = true;
        this.u = v;
    }

    @Override  // q.z
    public void setOnDismissListener(PopupWindow.OnDismissListener popupWindow$OnDismissListener0) {
        this.A = popupWindow$OnDismissListener0;
    }

    @Override  // q.z
    public void setShowTitle(boolean z) {
        this.x = z;
    }

    @Override  // q.z
    public void setVerticalOffset(int v) {
        this.t = true;
        this.v = v;
    }

    @Override  // q.z
    public void show() {
        if(this.isShowing()) {
            return;
        }
        ArrayList arrayList0 = this.i;
        for(Object object0: arrayList0) {
            this.b(((p)object0));
        }
        arrayList0.clear();
        View view0 = this.p;
        this.q = view0;
        if(view0 != null) {
            boolean z = this.z == null;
            ViewTreeObserver viewTreeObserver0 = view0.getViewTreeObserver();
            this.z = viewTreeObserver0;
            if(z) {
                viewTreeObserver0.addOnGlobalLayoutListener(this.k);
            }
            this.q.addOnAttachStateChangeListener(this.l);
        }
    }

    @Override  // q.z
    public void updateMenuView(boolean z) {
        for(Object object0: this.j) {
            ListAdapter listAdapter0 = ((i)object0).getListView().getAdapter();
            (listAdapter0 instanceof HeaderViewListAdapter ? ((m)((HeaderViewListAdapter)listAdapter0).getWrappedAdapter()) : ((m)listAdapter0)).notifyDataSetChanged();
        }
    }
}

