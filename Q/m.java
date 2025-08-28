package q;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;

public final class m extends BaseAdapter {
    public final p b;
    public int c;
    public boolean d;
    public final boolean e;
    public final LayoutInflater f;
    public final int g;

    public m(p p0, LayoutInflater layoutInflater0, boolean z, int v) {
        super();
        this.c = -1;
        this.e = z;
        this.f = layoutInflater0;
        this.b = p0;
        this.g = v;
        this.a();
    }

    public final void a() {
        p p0 = this.b;
        t t0 = p0.getExpandedItem();
        if(t0 != null) {
            ArrayList arrayList0 = p0.getNonActionItems();
            int v = arrayList0.size();
            for(int v1 = 0; v1 < v; ++v1) {
                if(((t)arrayList0.get(v1)) == t0) {
                    this.c = v1;
                    return;
                }
            }
        }
        this.c = -1;
    }

    public p getAdapterMenu() {
        return this.b;
    }

    @Override  // android.widget.Adapter
    public int getCount() {
        ArrayList arrayList0 = this.e ? this.b.getNonActionItems() : this.b.getVisibleItems();
        return this.c >= 0 ? arrayList0.size() - 1 : arrayList0.size();
    }

    public boolean getForceShowIcon() {
        return this.d;
    }

    @Override  // android.widget.Adapter
    public Object getItem(int v) {
        return this.getItem(v);
    }

    public t getItem(int v) {
        ArrayList arrayList0 = this.e ? this.b.getNonActionItems() : this.b.getVisibleItems();
        if(this.c >= 0 && v >= this.c) {
            ++v;
        }
        return (t)arrayList0.get(v);
    }

    @Override  // android.widget.Adapter
    public long getItemId(int v) {
        return (long)v;
    }

    @Override  // android.widget.Adapter
    public View getView(int v, View view0, ViewGroup viewGroup0) {
        if(view0 == null) {
            view0 = this.f.inflate(this.g, viewGroup0, false);
        }
        int v1 = this.getItem(v).getGroupId();
        int v2 = v - 1 < 0 ? v1 : this.getItem(v - 1).getGroupId();
        ((ListMenuItemView)view0).setGroupDividerEnabled(this.b.isGroupDividerEnabled() && v1 != v2);
        if(this.d) {
            ((ListMenuItemView)view0).setForceShowIcon(true);
        }
        ((E)view0).initialize(this.getItem(v), 0);
        return view0;
    }

    @Override  // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        this.a();
        super.notifyDataSetChanged();
    }

    public void setForceShowIcon(boolean z) {
        this.d = z;
    }
}

