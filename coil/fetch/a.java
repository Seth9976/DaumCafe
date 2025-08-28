package coil.fetch;

import android.net.Uri;
import coil.i;
import coil.request.p;
import coil.util.q;

public final class a implements m {
    public a() {
        super();
    }

    public n create(Uri uri0, p p0, i i0) {
        return !q.isAssetUri(uri0) ? null : new b(uri0, p0);
    }

    @Override  // coil.fetch.m
    public n create(Object object0, p p0, i i0) {
        return this.create(((Uri)object0), p0, i0);
    }
}

