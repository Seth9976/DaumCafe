package vd;

import android.widget.BaseAdapter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public abstract class a extends BaseAdapter {
    public final Object b;
    public final ArrayList c;
    public boolean d;

    public a() {
        super();
        this.b = new Object();
        this.c = new ArrayList();
        this.d = true;
    }

    public final boolean a(int v) {
        return v < 0 || v >= this.c.size();
    }

    public void add(Object object0) {
        Object object1 = this.b;
        __monitor_enter(object1);
        try {
            this.c.add(object0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(object1);
            throw throwable0;
        }
        __monitor_exit(object1);
        this.b();
    }

    public void addAll(Collection collection0) {
        Object object0 = this.b;
        __monitor_enter(object0);
        try {
            this.c.addAll(collection0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        this.b();
    }

    public void addAll(Object[] arr_object) {
        Object object0 = this.b;
        __monitor_enter(object0);
        try {
            Collections.addAll(this.c, arr_object);
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        this.b();
    }

    public final void b() {
        if(this.d) {
            this.notifyDataSetChanged();
        }
    }

    public void clear() {
        Object object0 = this.b;
        __monitor_enter(object0);
        try {
            this.c.clear();
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        this.b();
    }

    public List getAllItems() {
        return this.c;
    }

    @Override  // android.widget.Adapter
    public int getCount() {
        return this.c.size();
    }

    // 去混淆评级： 低(20)
    @Override  // android.widget.Adapter
    public Object getItem(int v) {
        return this.a(v) ? null : this.c.get(v);
    }

    @Override  // android.widget.Adapter
    public long getItemId(int v) {
        return (long)v;
    }

    public int getPosition(Object object0) {
        return this.c.indexOf(object0);
    }

    @Override  // android.widget.BaseAdapter
    public boolean hasStableIds() {
        return true;
    }

    public void insert(Object object0, int v) {
        if(v >= 0 && v <= this.c.size()) {
            Object object1 = this.b;
            __monitor_enter(object1);
            try {
                this.c.add(v, object0);
            }
            catch(Throwable throwable0) {
                __monitor_exit(object1);
                throw throwable0;
            }
            __monitor_exit(object1);
            this.b();
        }
    }

    public void insertAll(int v, Collection collection0) {
        if(v >= 0 && v <= this.c.size()) {
            Object object0 = this.b;
            __monitor_enter(object0);
            try {
                this.c.addAll(v, collection0);
            }
            catch(Throwable throwable0) {
                __monitor_exit(object0);
                throw throwable0;
            }
            __monitor_exit(object0);
            this.b();
        }
    }

    @Override  // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        super.notifyDataSetChanged();
        this.d = true;
    }

    public void remove(int v) {
        if(this.a(v)) {
            return;
        }
        Object object0 = this.b;
        __monitor_enter(object0);
        try {
            this.c.remove(v);
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        this.b();
    }

    public void remove(Object object0) {
        Object object1 = this.b;
        __monitor_enter(object1);
        try {
            this.c.remove(object0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(object1);
            throw throwable0;
        }
        __monitor_exit(object1);
        this.b();
    }

    public void replace(Object object0, int v) {
        if(this.a(v)) {
            return;
        }
        Object object1 = this.b;
        __monitor_enter(object1);
        try {
            this.c.set(v, object0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(object1);
            throw throwable0;
        }
        __monitor_exit(object1);
        this.b();
    }

    public void setHaveToNotifyChange(boolean z) {
        this.d = z;
    }

    public void sort(Comparator comparator0) {
        Object object0 = this.b;
        __monitor_enter(object0);
        try {
            Collections.sort(this.c, comparator0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        this.b();
    }
}

