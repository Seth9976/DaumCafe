package coil.fetch;

import android.net.Uri;
import coil.i;
import coil.request.p;
import kotlin.jvm.internal.A;

public final class t implements m {
    public t() {
        super();
    }

    public n create(Uri uri0, p p0, i i0) {
        return !A.areEqual(uri0.getScheme(), "android.resource") ? null : new u(uri0, p0);
    }

    @Override  // coil.fetch.m
    public n create(Object object0, p p0, i i0) {
        return this.create(((Uri)object0), p0, i0);
    }
}

