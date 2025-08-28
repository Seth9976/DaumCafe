package androidx.work.impl;

import W1.h;
import androidx.work.impl.model.G;
import androidx.work.impl.model.K;
import androidx.work.impl.model.L;
import androidx.work.impl.model.p0;
import androidx.work.impl.model.t0;
import androidx.work.impl.model.w0;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.A;

public final class U implements Runnable {
    public final WorkDatabase b;
    public final K c;
    public final K d;
    public final List e;
    public final String f;
    public final Set g;
    public final boolean h;

    public U(WorkDatabase workDatabase0, K k0, K k1, List list0, String s, Set set0, boolean z) {
        super();
        this.b = workDatabase0;
        this.c = k0;
        this.d = k1;
        this.e = list0;
        this.f = s;
        this.g = set0;
        this.h = z;
    }

    @Override
    public final void run() {
        WorkDatabase workDatabase0 = this.b;
        A.checkNotNullParameter(workDatabase0, "$workDatabase");
        A.checkNotNullParameter(this.c, "$oldWorkSpec");
        A.checkNotNullParameter(this.d, "$newWorkSpec");
        A.checkNotNullParameter(this.e, "$schedulers");
        A.checkNotNullParameter(this.f, "$workSpecId");
        A.checkNotNullParameter(this.g, "$tags");
        L l0 = workDatabase0.workSpecDao();
        t0 t00 = workDatabase0.workTagDao();
        Set set0 = this.g;
        List list0 = this.e;
        String s = this.f;
        K k0 = this.d;
        K k1 = K.copy$default(this.d, null, this.c.state, null, null, null, null, 0L, 0L, 0L, null, this.c.runAttemptCount, null, 0L, this.c.lastEnqueueTime, 0L, 0L, false, null, this.c.getPeriodCount(), this.c.getGeneration() + 1, this.c.getNextScheduleTimeOverride(), this.c.getNextScheduleTimeOverrideGeneration(), 0, 0x43DBFD, null);
        if(k0.getNextScheduleTimeOverrideGeneration() == 1) {
            k1.setNextScheduleTimeOverride(k0.getNextScheduleTimeOverride());
            k1.setNextScheduleTimeOverrideGeneration(k1.getNextScheduleTimeOverrideGeneration() + 1);
        }
        ((p0)l0).updateWorkSpec(h.wrapInConstraintTrackingWorkerIfNeeded(list0, k1));
        ((w0)t00).deleteByWorkSpecId(s);
        ((w0)t00).insertTags(s, set0);
        if(!this.h) {
            ((p0)l0).markWorkSpecScheduled(s, -1L);
            ((G)workDatabase0.workProgressDao()).delete(s);
        }
    }
}

