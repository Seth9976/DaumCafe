package W1;

import androidx.work.impl.Q;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.model.p0;
import androidx.work.impl.w;

public final class c extends e {
    public final Q c;
    public final String d;
    public final boolean e;

    public c(String s, Q q0, boolean z) {
        this.c = q0;
        this.d = s;
        this.e = z;
        super();
    }

    @Override  // W1.e
    public final void b() {
        Q q0 = this.c;
        WorkDatabase workDatabase0 = q0.getWorkDatabase();
        workDatabase0.beginTransaction();
        try {
            for(Object object0: ((p0)workDatabase0.workSpecDao()).getUnfinishedWorkWithName(this.d)) {
                e.a(q0, ((String)object0));
            }
            workDatabase0.setTransactionSuccessful();
        }
        catch(Throwable throwable0) {
            workDatabase0.endTransaction();
            throw throwable0;
        }
        workDatabase0.endTransaction();
        if(this.e) {
            w.schedule(q0.getConfiguration(), q0.getWorkDatabase(), q0.getSchedulers());
        }
    }
}

