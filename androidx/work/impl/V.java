package androidx.work.impl;

import Q3.J;
import androidx.work.e;
import androidx.work.impl.model.w;
import java.util.List;
import java.util.concurrent.Executor;

public final class v implements f {
    public final Executor b;
    public final List c;
    public final e d;
    public final WorkDatabase e;

    public v(Executor executor0, List list0, e e0, WorkDatabase workDatabase0) {
        super();
        this.b = executor0;
        this.c = list0;
        this.d = e0;
        this.e = workDatabase0;
    }

    @Override  // androidx.work.impl.f
    public final void onExecuted(w w0, boolean z) {
        J j0 = new J(3, this.c, w0, this.d, this.e);
        this.b.execute(j0);
    }
}

