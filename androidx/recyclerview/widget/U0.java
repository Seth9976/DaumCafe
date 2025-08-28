package androidx.recyclerview.widget;

import android.view.View;
import java.util.List;

public final class u0 {
    public boolean a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public List k;
    public boolean l;

    public final View a(n1 n10) {
        List list0 = this.k;
        if(list0 != null) {
            int v = list0.size();
            for(int v1 = 0; v1 < v; ++v1) {
                View view0 = ((z1)this.k.get(v1)).itemView;
                g1 g10 = (g1)view0.getLayoutParams();
                if(!g10.isItemRemoved() && this.d == g10.getViewLayoutPosition()) {
                    this.assignPositionFromScrapList(view0);
                    return view0;
                }
            }
            return null;
        }
        View view1 = n10.getViewForPosition(this.d);
        this.d += this.e;
        return view1;
    }

    public void assignPositionFromScrapList() {
        this.assignPositionFromScrapList(null);
    }

    public void assignPositionFromScrapList(View view0) {
        View view1 = this.nextViewInLimitedList(view0);
        if(view1 == null) {
            this.d = -1;
            return;
        }
        this.d = ((g1)view1.getLayoutParams()).getViewLayoutPosition();
    }

    public View nextViewInLimitedList(View view0) {
        int v = this.k.size();
        View view1 = null;
        int v1 = 0x7FFFFFFF;
        for(int v2 = 0; v2 < v; ++v2) {
            View view2 = ((z1)this.k.get(v2)).itemView;
            g1 g10 = (g1)view2.getLayoutParams();
            if(view2 != view0 && !g10.isItemRemoved()) {
                int v3 = (g10.getViewLayoutPosition() - this.d) * this.e;
                if(v3 >= 0 && v3 < v1) {
                    view1 = view2;
                    if(v3 == 0) {
                        break;
                    }
                    v1 = v3;
                }
            }
        }
        return view1;
    }
}

