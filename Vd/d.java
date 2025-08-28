package vd;

import android.text.TextUtils;
import android.widget.Filter.FilterListener;
import android.widget.Filter;
import android.widget.Filterable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import net.daum.android.cafe.util.z;

public final class d extends b implements Filterable {
    public c g;
    public ArrayList h;
    public int i;
    public ArrayList j;

    public d() {
        super();
        this.h = new ArrayList(this.getAllItems());
        this.j = new ArrayList();
    }

    @Override  // vd.a
    public void add(Object object0) {
        this.add(((e)object0));
    }

    public void add(e e0) {
        super.add(e0);
        __monitor_enter("lock");
        try {
            this.h.add(e0);
        }
        catch(Throwable throwable0) {
            __monitor_exit("lock");
            throw throwable0;
        }
        __monitor_exit("lock");
    }

    @Override  // vd.a
    public void addAll(Collection collection0) {
        super.addAll(collection0);
        this.c();
    }

    @Override  // vd.a
    public void addAll(Object[] arr_object) {
        this.addAll(((e[])arr_object));
    }

    public void addAll(e[] arr_e) {
        super.addAll(arr_e);
        this.c();
    }

    public final void c() {
        __monitor_enter("lock");
        try {
            ArrayList arrayList0 = new ArrayList(this.getAllItems());
            this.h = arrayList0;
            Collections.copy(arrayList0, this.getAllItems());
        }
        catch(Throwable throwable0) {
            __monitor_exit("lock");
            throw throwable0;
        }
        __monitor_exit("lock");
    }

    @Override  // vd.a
    public void clear() {
        super.clear();
        this.c();
    }

    @Override  // vd.a
    public int getCount() {
        return this.h.size();
    }

    @Override  // android.widget.Filterable
    public Filter getFilter() {
        if(this.g == null) {
            this.g = new c(this);
        }
        return this.g;
    }

    public ArrayList getFilterStr() {
        return this.j;
    }

    @Override  // vd.a
    public Object getItem(int v) {
        return this.getItem(v);
    }

    public e getItem(int v) {
        return v < 0 || v >= this.getCount() ? null : ((e)this.h.get(v));
    }

    @Override  // vd.a
    public void insert(Object object0, int v) {
        this.insert(((e)object0), v);
    }

    public void insert(e e0, int v) {
        super.insert(e0, v);
        this.c();
    }

    @Override  // vd.a
    public void insertAll(int v, Collection collection0) {
        super.insertAll(v, collection0);
        this.c();
    }

    public boolean isFltered() {
        return z.isNotEmpty(TextUtils.join("_", this.j.subList(0, this.i)));
    }

    public void perfomeFiltering(ArrayList arrayList0, Filter.FilterListener filter$FilterListener0) {
        this.i = arrayList0.size();
        this.j = arrayList0;
        this.getFilter().filter(TextUtils.join("_", this.j.subList(0, this.i)), filter$FilterListener0);
    }

    @Override  // vd.a
    public void remove(int v) {
        super.remove(v);
        this.c();
    }

    @Override  // vd.a
    public void remove(Object object0) {
        this.remove(((e)object0));
    }

    public void remove(e e0) {
        super.remove(e0);
        this.c();
    }

    @Override  // vd.a
    public void replace(Object object0, int v) {
        this.replace(((e)object0), v);
    }

    public void replace(e e0, int v) {
        super.replace(e0, v);
        this.c();
    }
}

