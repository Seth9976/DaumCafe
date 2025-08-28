package r;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import l.d;

public final class r1 extends BaseAdapter {
    public final v1 b;

    public r1(v1 v10) {
        this.b = v10;
        super();
    }

    @Override  // android.widget.Adapter
    public int getCount() {
        return this.b.d.getChildCount();
    }

    @Override  // android.widget.Adapter
    public Object getItem(int v) {
        return ((t1)this.b.d.getChildAt(v)).getTab();
    }

    @Override  // android.widget.Adapter
    public long getItemId(int v) {
        return (long)v;
    }

    @Override  // android.widget.Adapter
    public View getView(int v, View view0, ViewGroup viewGroup0) {
        if(view0 == null) {
            d d0 = (d)this.getItem(v);
            return this.b.a(d0, true);
        }
        ((t1)view0).bindTab(((d)this.getItem(v)));
        return view0;
    }
}

