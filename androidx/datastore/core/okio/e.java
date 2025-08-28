package androidx.datastore.core.okio;

import androidx.datastore.core.u;
import androidx.datastore.core.v;
import kotlin.jvm.internal.A;
import okio.V;

public abstract class e {
    public static final u createSingleProcessCoordinator(V v0) {
        A.checkNotNullParameter(v0, "path");
        return v.createSingleProcessCoordinator(v0.normalized().toString());
    }
}

