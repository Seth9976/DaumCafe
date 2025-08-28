package W1;

import androidx.work.P;
import androidx.work.impl.Q;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.model.p0;

public final class d extends e {
    public final Q c;

    public d(Q q0) {
        this.c = q0;
        super();
    }

    @Override  // W1.e
    public final void b() {
        Q q0 = this.c;
        WorkDatabase workDatabase0 = q0.getWorkDatabase();
        workDatabase0.beginTransaction();
        try {
            for(Object object0: ((p0)workDatabase0.workSpecDao()).getAllUnfinishedWork()) {
                e.a(q0, ((String)object0));
            }
            new t(q0.getWorkDatabase()).setLastCancelAllTimeMillis(((P)q0.getConfiguration().getClock()).currentTimeMillis());
            workDatabase0.setTransactionSuccessful();
        }
        catch(Throwable throwable0) {
            workDatabase0.endTransaction();
            throw throwable0;
        }
        workDatabase0.endTransaction();
    }
}

