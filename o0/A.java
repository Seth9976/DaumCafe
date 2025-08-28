package O0;

import G0.u;
import android.graphics.Rect;

public final class a implements e {
    public void obtainBounds(u u0, Rect rect0) {
        u0.getBoundsInParent(rect0);
    }

    @Override  // O0.e
    public void obtainBounds(Object object0, Rect rect0) {
        this.obtainBounds(((u)object0), rect0);
    }
}

