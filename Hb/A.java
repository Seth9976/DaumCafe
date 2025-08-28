package hb;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jb.b;
import kb.g;
import net.daum.android.cafe.model.interest.InterestArticle;

public final class a extends BaseAdapter {
    public final Context b;
    public final b c;
    public List d;

    public a(Context context0, b b0) {
        super();
        this.d = new ArrayList(0);
        this.b = context0;
        this.c = b0;
    }

    public void clear() {
        __monitor_enter(this);
        try {
            this.d.clear();
            this.notifyDataSetChanged();
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public int deleteInterestArticle(String s, String s1, String s2) {
        int v;
        __monitor_enter(this);
        try {
            v = 0;
            Iterator iterator0 = this.d.iterator();
            while(iterator0.hasNext()) {
                Object object0 = iterator0.next();
                if(((InterestArticle)object0).equals(s, s1, s2)) {
                    iterator0.remove();
                    ++v;
                }
            }
            this.notifyDataSetChanged();
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return v;
    }

    @Override  // android.widget.Adapter
    public int getCount() {
        return this.d.size();
    }

    @Override  // android.widget.Adapter
    public Object getItem(int v) {
        return this.getItem(v);
    }

    public InterestArticle getItem(int v) {
        return (InterestArticle)this.d.get(v);
    }

    @Override  // android.widget.Adapter
    public long getItemId(int v) {
        return (long)v;
    }

    public long getLastPivotId() {
        return this.getCount() == 0 ? -1L : this.getItem(this.getCount() - 1).getId();
    }

    @Override  // android.widget.Adapter
    public View getView(int v, View view0, ViewGroup viewGroup0) {
        g g0 = new g(this.getItem(v), this.c);
        boolean z = (v + 1) % this.d.size() <= 1;
        return g0.getItemView(this.b, view0, viewGroup0);
    }

    @Override  // android.widget.BaseAdapter
    public boolean hasStableIds() {
        return true;
    }

    public void updateInterestArticle(List list0) {
        __monitor_enter(this);
        try {
            this.d = list0;
            this.notifyDataSetChanged();
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }
}

