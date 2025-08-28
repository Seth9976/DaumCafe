package coil.fetch;

import android.graphics.Bitmap;
import coil.i;
import coil.request.p;

public final class c implements m {
    public c() {
        super();
    }

    public n create(Bitmap bitmap0, p p0, i i0) {
        return new d(bitmap0, p0);
    }

    @Override  // coil.fetch.m
    public n create(Object object0, p p0, i i0) {
        return this.create(((Bitmap)object0), p0, i0);
    }
}

