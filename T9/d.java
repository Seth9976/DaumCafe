package t9;

import Gd.f;
import android.widget.AbsListView;

public final class d extends f {
    public final t9.f g;

    public d(t9.f f0) {
        this.g = f0;
        super();
    }

    @Override  // Gd.f
    public void onScroll(AbsListView absListView0, int v, int v1, int v2) {
        super.onScroll(absListView0, v, v1, v2);
        f f0 = this.g.d;
        if(f0 != null) {
            f0.onScroll(absListView0, v, v1, v2);
        }
    }

    @Override  // Gd.f
    public void onScrollPositionChanged(int v, int v1) {
        this.g.c.onScroll(v, v1);
        f f0 = this.g.d;
        if(f0 != null) {
            f0.onScrollPositionChanged(v, v1);
        }
    }
}

