package androidx.datastore.core;

import kotlin.jvm.internal.A;

public abstract class v {
    public static final u createSingleProcessCoordinator(String s) {
        A.checkNotNullParameter(s, "filePath");
        return new SingleProcessCoordinator(s);
    }
}

