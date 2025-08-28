package net.daum.android.cafe.activity.search.suggest;

import androidx.lifecycle.Y;
import java.util.List;

public final class c implements Y {
    public final int b;
    public final e c;

    public c(e e0, int v) {
        this.b = v;
        this.c = e0;
        super();
    }

    @Override  // androidx.lifecycle.Y
    public final void onChanged(Object object0) {
        e e0 = this.c;
        if(this.b != 0) {
            e0.getClass();
            boolean z = ((Boolean)object0).booleanValue();
            e0.l = z;
            if(e0.i != null) {
                if(z && (e0.k != null && e0.k.size() > 0)) {
                    e0.i.setVisibility(8);
                    e0.j.setVisibility(0);
                    e0.m();
                    return;
                }
                e0.l();
            }
            return;
        }
        e0.k = (List)object0;
        e0.m();
    }
}

