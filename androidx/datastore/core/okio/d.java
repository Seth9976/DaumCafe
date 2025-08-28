package androidx.datastore.core.okio;

import java.util.Set;
import kotlin.jvm.internal.s;

public final class d {
    public d(s s0) {
        super();
    }

    public final Set getActiveFiles$datastore_core_okio() {
        return OkioStorage.f;
    }

    public final f getActiveFilesLock() {
        return OkioStorage.g;
    }
}

