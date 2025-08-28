package lc;

import L1.a;
import android.view.View;
import android.view.ViewGroup;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class m extends a {
    public final jc.a d;
    public final ArrayList e;
    public final HashMap f;

    public m(jc.a a0) {
        super();
        this.e = new ArrayList();
        this.f = new HashMap();
        this.d = a0;
    }

    public final String c(int v) {
        return this.e.size() <= v || v < 0 ? "" : ((String)this.e.get(v));
    }

    @Override  // L1.a
    public void destroyItem(ViewGroup viewGroup0, int v, Object object0) {
        String s = this.c(v);
        this.f.remove(s);
        viewGroup0.removeView(((View)object0));
    }

    @Override  // L1.a
    public int getCount() {
        return this.e.size();
    }

    public n getScheduleListView(int v) {
        String s = this.c(v);
        return (n)this.f.get(s);
    }

    @Override  // L1.a
    public Object instantiateItem(ViewGroup viewGroup0, int v) {
        Object object0 = new n(viewGroup0.getContext(), new c(this.d, v));
        viewGroup0.addView(((View)object0));
        String s = this.c(v);
        this.f.put(s, object0);
        return object0;
    }

    @Override  // L1.a
    public boolean isViewFromObject(View view0, Object object0) {
        return view0 == object0;
    }

    public void scrollToDate(LocalDate localDate0, int v) {
        String s = this.c(v);
        n n0 = (n)this.f.get(s);
        if(n0 != null) {
            n0.scrollToDate(localDate0);
        }
    }

    public void setPageKeyList(List list0) {
        this.e.addAll(list0);
        this.notifyDataSetChanged();
    }
}

