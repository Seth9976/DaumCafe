package androidx.datastore.core;

import kotlin.jvm.internal.A;

public final class s extends H {
    public final Throwable b;

    public s(Throwable throwable0) {
        A.checkNotNullParameter(throwable0, "finalException");
        super(0x7FFFFFFF, null);
        this.b = throwable0;
    }

    public final Throwable getFinalException() {
        return this.b;
    }
}

