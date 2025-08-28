package kotlinx.coroutines.flow.internal;

import kotlinx.coroutines.internal.N;

public abstract class s {
    public static final N DONE;
    public static final N NULL;
    public static final N UNINITIALIZED;

    static {
        s.NULL = new N("NULL");
        s.UNINITIALIZED = new N("UNINITIALIZED");
        s.DONE = new N("DONE");
    }
}

