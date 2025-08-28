package androidx.work.impl;

import androidx.room.U;
import androidx.work.P;
import androidx.work.a;
import kotlin.jvm.internal.A;

public final class d extends U {
    public final a a;

    public d(a a0) {
        A.checkNotNullParameter(a0, "clock");
        super();
        this.a = a0;
    }

    public final a getClock() {
        return this.a;
    }

    @Override  // androidx.room.U
    public void onOpen(C1.d d0) {
        A.checkNotNullParameter(d0, "db");
        super.onOpen(d0);
        d0.beginTransaction();
        try {
            d0.execSQL("DELETE FROM workspec WHERE state IN (2, 3, 5) AND (last_enqueue_time + minimum_retention_duration) < " + (((P)this.a).currentTimeMillis() - B.PRUNE_THRESHOLD_MILLIS) + " AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))");
            d0.setTransactionSuccessful();
        }
        catch(Throwable throwable0) {
            d0.endTransaction();
            throw throwable0;
        }
        d0.endTransaction();
    }
}

