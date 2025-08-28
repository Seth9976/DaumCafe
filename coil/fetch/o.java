package coil.fetch;

import coil.i;
import coil.request.p;
import java.io.File;

public final class o implements m {
    public o() {
        super();
    }

    public n create(File file0, p p0, i i0) {
        return new coil.fetch.p(file0);
    }

    @Override  // coil.fetch.m
    public n create(Object object0, p p0, i i0) {
        return this.create(((File)object0), p0, i0);
    }
}

