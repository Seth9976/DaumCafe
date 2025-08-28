package androidx.sqlite.db.framework;

import C1.i;
import C1.j;
import C1.k;
import kotlin.jvm.internal.A;

public final class l implements j {
    public l() {
        super();
    }

    @Override  // C1.j
    public k create(i i0) {
        A.checkNotNullParameter(i0, "configuration");
        return new androidx.sqlite.db.framework.k(i0.context, i0.name, i0.callback, i0.useNoBackupDirectory, i0.allowDataLossOnRecovery);
    }
}

