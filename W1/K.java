package W1;

import Ab.r;
import androidx.work.impl.WorkDatabase;
import kotlin.jvm.internal.A;

public final class k {
    public final WorkDatabase a;

    public k(WorkDatabase workDatabase0) {
        A.checkNotNullParameter(workDatabase0, "workDatabase");
        super();
        this.a = workDatabase0;
    }

    public final int nextAlarmManagerId() {
        r r0 = new r(this, 4);
        Object object0 = this.a.runInTransaction(r0);
        A.checkNotNullExpressionValue(object0, "workDatabase.runInTransa…ANAGER_ID_KEY)\n        })");
        return ((Number)object0).intValue();
    }

    public final int nextJobSchedulerIdWithRange(int v, int v1) {
        j j0 = new j(this, v, v1);
        Object object0 = this.a.runInTransaction(j0);
        A.checkNotNullExpressionValue(object0, "workDatabase.runInTransa…            id\n        })");
        return ((Number)object0).intValue();
    }
}

