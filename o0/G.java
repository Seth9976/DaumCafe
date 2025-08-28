package O0;

import android.graphics.Rect;
import java.util.Comparator;

public final class g implements Comparator {
    public final Rect b;
    public final Rect c;
    public final boolean d;
    public final e e;

    public g(boolean z, e e0) {
        super();
        this.b = new Rect();
        this.c = new Rect();
        this.d = z;
        this.e = e0;
    }

    @Override
    public int compare(Object object0, Object object1) {
        Rect rect0 = this.b;
        ((a)this.e).obtainBounds(object0, rect0);
        Rect rect1 = this.c;
        ((a)this.e).obtainBounds(object1, rect1);
        int v = rect0.top;
        int v1 = rect1.top;
        if(v < v1) {
            return -1;
        }
        if(v > v1) {
            return 1;
        }
        int v2 = rect0.left;
        int v3 = rect1.left;
        boolean z = this.d;
        if(v2 < v3) {
            return z ? 1 : -1;
        }
        if(v2 > v3) {
            return z ? -1 : 1;
        }
        int v4 = rect0.bottom;
        int v5 = rect1.bottom;
        if(v4 < v5) {
            return -1;
        }
        if(v4 > v5) {
            return 1;
        }
        int v6 = rect0.right;
        int v7 = rect1.right;
        if(v6 < v7) {
            return z ? 1 : -1;
        }
        if(v6 > v7) {
            return z ? -1 : 1;
        }
        return 0;
    }
}

