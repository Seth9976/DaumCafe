package coil.decode;

import okio.g0;
import okio.l;
import okio.z;

public final class c extends z {
    public Exception c;

    public c(g0 g00) {
        super(g00);
    }

    public final Exception getException() {
        return this.c;
    }

    @Override  // okio.z
    public long read(l l0, long v) {
        try {
            return super.read(l0, v);
        }
        catch(Exception exception0) {
            this.c = exception0;
            throw exception0;
        }
    }
}

