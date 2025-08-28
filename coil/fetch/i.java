package coil.fetch;

import android.graphics.drawable.Drawable;
import coil.request.p;

public final class i implements m {
    public i() {
        super();
    }

    public n create(Drawable drawable0, p p0, coil.i i0) {
        return new j(drawable0, p0);
    }

    @Override  // coil.fetch.m
    public n create(Object object0, p p0, coil.i i0) {
        return this.create(((Drawable)object0), p0, i0);
    }
}

