package H1;

import android.graphics.Rect;

public final class v extends G {
    public final Rect a;

    public v(Rect rect0) {
        this.a = rect0;
        super();
    }

    @Override  // H1.G
    public Rect onGetEpicenter(I i0) {
        return this.a == null || this.a.isEmpty() ? null : this.a;
    }
}

