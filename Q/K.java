package q;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;

public final class k extends BaseAdapter {
    public int b;
    public final l c;

    public k(l l0) {
        this.c = l0;
        super();
        this.b = -1;
        this.a();
    }

    public final void a() {
        l l0 = this.c;
        t t0 = l0.d.getExpandedItem();
        if(t0 != null) {
            ArrayList arrayList0 = l0.d.getNonActionItems();
            int v = arrayList0.size();
            for(int v1 = 0; v1 < v; ++v1) {
                if(((t)arrayList0.get(v1)) == t0) {
                    this.b = v1;
                    return;
                }
            }
        }
        this.b = -1;
    }

    @Override  // android.widget.Adapter
    public int getCount() {
        int v = this.c.d.getNonActionItems().size() - this.c.f;
        return this.b >= 0 ? v - 1 : v;
    }

    @Override  // android.widget.Adapter
    public Object getItem(int v) {
        return this.getItem(v);
    }

    public t getItem(int v) {
        ArrayList arrayList0 = this.c.d.getNonActionItems();
        int v1 = v + this.c.f;
        return (t)arrayList0.get((this.b < 0 || v1 < this.b ? v + this.c.f : v1 + 1));
    }

    @Override  // android.widget.Adapter
    public long getItemId(int v) {
        return (long)v;
    }

    @Override  // android.widget.Adapter
    public View getView(int v, View view0, ViewGroup viewGroup0) {
        if(view0 == null) {
            view0 = this.c.c.inflate(this.c.h, viewGroup0, false);
        }
        ((E)view0).initialize(this.getItem(v), 0);
        return view0;
    }

    @Override  // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        this.a();
        super.notifyDataSetChanged();
    }
}

