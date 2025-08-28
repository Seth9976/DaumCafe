package q;

import android.content.Context;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

public abstract class d implements D {
    public final Context b;
    public Context c;
    public p d;
    public final LayoutInflater e;
    public C f;
    public final int g;
    public final int h;
    public F i;
    public int j;

    public d(Context context0, int v, int v1) {
        super();
        this.b = context0;
        this.e = LayoutInflater.from(context0);
        this.g = v;
        this.h = v1;
    }

    public abstract void bindItemView(t arg1, E arg2);

    @Override  // q.D
    public boolean collapseItemActionView(p p0, t t0) {
        return false;
    }

    public E createItemView(ViewGroup viewGroup0) {
        return (E)this.e.inflate(this.h, viewGroup0, false);
    }

    @Override  // q.D
    public boolean expandItemActionView(p p0, t t0) {
        return false;
    }

    public boolean filterLeftoverView(ViewGroup viewGroup0, int v) {
        viewGroup0.removeViewAt(v);
        return true;
    }

    @Override  // q.D
    public boolean flagActionItems() {
        return false;
    }

    public C getCallback() {
        return this.f;
    }

    @Override  // q.D
    public int getId() {
        return this.j;
    }

    public View getItemView(t t0, View view0, ViewGroup viewGroup0) {
        E e0 = view0 instanceof E ? ((E)view0) : this.createItemView(viewGroup0);
        this.bindItemView(t0, e0);
        return (View)e0;
    }

    @Override  // q.D
    public F getMenuView(ViewGroup viewGroup0) {
        if(this.i == null) {
            F f0 = (F)this.e.inflate(this.g, viewGroup0, false);
            this.i = f0;
            f0.initialize(this.d);
            this.updateMenuView(true);
        }
        return this.i;
    }

    @Override  // q.D
    public void initForMenu(Context context0, p p0) {
        this.c = context0;
        LayoutInflater.from(context0);
        this.d = p0;
    }

    @Override  // q.D
    public void onCloseMenu(p p0, boolean z) {
        C c0 = this.f;
        if(c0 != null) {
            c0.onCloseMenu(p0, z);
        }
    }

    @Override  // q.D
    public abstract void onRestoreInstanceState(Parcelable arg1);

    @Override  // q.D
    public abstract Parcelable onSaveInstanceState();

    @Override  // q.D
    public boolean onSubMenuSelected(L l0) {
        C c0 = this.f;
        if(c0 != null) {
            if(l0 == null) {
                l0 = this.d;
            }
            return c0.onOpenSubMenu(l0);
        }
        return false;
    }

    @Override  // q.D
    public void setCallback(C c0) {
        this.f = c0;
    }

    public void setId(int v) {
        this.j = v;
    }

    public boolean shouldIncludeItem(int v, t t0) {
        return true;
    }

    @Override  // q.D
    public void updateMenuView(boolean z) {
        ViewGroup viewGroup0 = (ViewGroup)this.i;
        if(viewGroup0 == null) {
            return;
        }
        p p0 = this.d;
        int v = 0;
        if(p0 != null) {
            p0.flagActionItems();
            ArrayList arrayList0 = this.d.getVisibleItems();
            int v1 = arrayList0.size();
            int v3 = 0;
            for(int v2 = 0; v2 < v1; ++v2) {
                t t0 = (t)arrayList0.get(v2);
                if(this.shouldIncludeItem(v3, t0)) {
                    View view0 = viewGroup0.getChildAt(v3);
                    t t1 = view0 instanceof E ? ((E)view0).getItemData() : null;
                    View view1 = this.getItemView(t0, view0, viewGroup0);
                    if(t0 != t1) {
                        view1.setPressed(false);
                        view1.jumpDrawablesToCurrentState();
                    }
                    if(view1 != view0) {
                        ViewGroup viewGroup1 = (ViewGroup)view1.getParent();
                        if(viewGroup1 != null) {
                            viewGroup1.removeView(view1);
                        }
                        ((ViewGroup)this.i).addView(view1, v3);
                    }
                    ++v3;
                }
            }
            v = v3;
        }
        while(v < viewGroup0.getChildCount()) {
            if(!this.filterLeftoverView(viewGroup0, v)) {
                ++v;
            }
        }
    }
}

