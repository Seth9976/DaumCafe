package q;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ExpandedMenuView;
import k.g;

public final class l implements AdapterView.OnItemClickListener, D {
    public static final String VIEWS_TAG = "android:menu:list";
    public Context b;
    public LayoutInflater c;
    public p d;
    public ExpandedMenuView e;
    public int f;
    public final int g;
    public final int h;
    public C i;
    public k j;
    public int k;

    public l(int v, int v1) {
        super();
        this.h = v;
        this.g = v1;
    }

    public l(Context context0, int v) {
        this(v, 0);
        this.b = context0;
        this.c = LayoutInflater.from(context0);
    }

    @Override  // q.D
    public boolean collapseItemActionView(p p0, t t0) {
        return false;
    }

    @Override  // q.D
    public boolean expandItemActionView(p p0, t t0) {
        return false;
    }

    @Override  // q.D
    public boolean flagActionItems() {
        return false;
    }

    public ListAdapter getAdapter() {
        if(this.j == null) {
            this.j = new k(this);
        }
        return this.j;
    }

    @Override  // q.D
    public int getId() {
        return this.k;
    }

    @Override  // q.D
    public F getMenuView(ViewGroup viewGroup0) {
        if(this.e == null) {
            this.e = (ExpandedMenuView)this.c.inflate(g.abc_expanded_menu_layout, viewGroup0, false);
            if(this.j == null) {
                this.j = new k(this);
            }
            this.e.setAdapter(this.j);
            this.e.setOnItemClickListener(this);
        }
        return this.e;
    }

    @Override  // q.D
    public void initForMenu(Context context0, p p0) {
        int v = this.g;
        if(v != 0) {
            ContextThemeWrapper contextThemeWrapper0 = new ContextThemeWrapper(context0, v);
            this.b = contextThemeWrapper0;
            this.c = LayoutInflater.from(contextThemeWrapper0);
        }
        else if(this.b != null) {
            this.b = context0;
            if(this.c == null) {
                this.c = LayoutInflater.from(context0);
            }
        }
        this.d = p0;
        k k0 = this.j;
        if(k0 != null) {
            k0.notifyDataSetChanged();
        }
    }

    @Override  // q.D
    public void onCloseMenu(p p0, boolean z) {
        C c0 = this.i;
        if(c0 != null) {
            c0.onCloseMenu(p0, z);
        }
    }

    @Override  // android.widget.AdapterView$OnItemClickListener
    public void onItemClick(AdapterView adapterView0, View view0, int v, long v1) {
        this.d.performItemAction(this.j.getItem(v), this, 0);
    }

    @Override  // q.D
    public void onRestoreInstanceState(Parcelable parcelable0) {
        this.restoreHierarchyState(((Bundle)parcelable0));
    }

    @Override  // q.D
    public Parcelable onSaveInstanceState() {
        if(this.e == null) {
            return null;
        }
        Parcelable parcelable0 = new Bundle();
        this.saveHierarchyState(((Bundle)parcelable0));
        return parcelable0;
    }

    @Override  // q.D
    public boolean onSubMenuSelected(L l0) {
        if(!l0.hasVisibleItems()) {
            return false;
        }
        new q(l0).show(null);
        C c0 = this.i;
        if(c0 != null) {
            c0.onOpenSubMenu(l0);
        }
        return true;
    }

    public void restoreHierarchyState(Bundle bundle0) {
        SparseArray sparseArray0 = bundle0.getSparseParcelableArray("android:menu:list");
        if(sparseArray0 != null) {
            this.e.restoreHierarchyState(sparseArray0);
        }
    }

    public void saveHierarchyState(Bundle bundle0) {
        SparseArray sparseArray0 = new SparseArray();
        ExpandedMenuView expandedMenuView0 = this.e;
        if(expandedMenuView0 != null) {
            expandedMenuView0.saveHierarchyState(sparseArray0);
        }
        bundle0.putSparseParcelableArray("android:menu:list", sparseArray0);
    }

    @Override  // q.D
    public void setCallback(C c0) {
        this.i = c0;
    }

    public void setId(int v) {
        this.k = v;
    }

    public void setItemIndexOffset(int v) {
        this.f = v;
        if(this.e != null) {
            this.updateMenuView(false);
        }
    }

    @Override  // q.D
    public void updateMenuView(boolean z) {
        k k0 = this.j;
        if(k0 != null) {
            k0.notifyDataSetChanged();
        }
    }
}

