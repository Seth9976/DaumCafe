package q;

import android.os.SystemClock;
import android.view.MenuItem;
import java.util.ArrayList;
import r.a1;

public final class h implements a1 {
    public final j b;

    public h(j j0) {
        super();
        this.b = j0;
    }

    @Override  // r.a1
    public void onItemHoverEnter(p p0, MenuItem menuItem0) {
        j j0 = this.b;
        i i0 = null;
        j0.h.removeCallbacksAndMessages(null);
        ArrayList arrayList0 = j0.j;
        int v = arrayList0.size();
        int v1;
        for(v1 = 0; true; ++v1) {
            if(v1 >= v) {
                v1 = -1;
                break;
            }
            if(p0 == ((i)arrayList0.get(v1)).menu) {
                break;
            }
        }
        if(v1 == -1) {
            return;
        }
        if(v1 + 1 < arrayList0.size()) {
            i0 = (i)arrayList0.get(v1 + 1);
        }
        g g0 = new g(this, i0, menuItem0, p0);
        long v2 = SystemClock.uptimeMillis();
        j0.h.postAtTime(g0, p0, v2 + 200L);
    }

    @Override  // r.a1
    public void onItemHoverExit(p p0, MenuItem menuItem0) {
        this.b.h.removeCallbacksAndMessages(p0);
    }
}

