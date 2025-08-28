package coil.fetch;

import android.net.Uri;
import coil.i;
import coil.request.p;
import kotlin.jvm.internal.A;
import kotlin.l;

public final class r implements m {
    public final l a;
    public final l b;
    public final boolean c;

    public r(l l0, l l1, boolean z) {
        super();
        this.a = l0;
        this.b = l1;
        this.c = z;
    }

    public n create(Uri uri0, p p0, i i0) {
        return !A.areEqual(uri0.getScheme(), "http") && !A.areEqual(uri0.getScheme(), "https") ? null : new HttpUriFetcher(uri0.toString(), p0, this.a, this.b, this.c);
    }

    @Override  // coil.fetch.m
    public n create(Object object0, p p0, i i0) {
        return this.create(((Uri)object0), p0, i0);
    }
}

