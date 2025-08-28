package W1;

import androidx.work.E;
import androidx.work.I;
import androidx.work.WorkInfo.State;
import androidx.work.impl.Q;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.model.L;
import androidx.work.impl.model.b;
import androidx.work.impl.model.d;
import androidx.work.impl.model.p0;
import androidx.work.impl.q;
import androidx.work.impl.u;
import java.util.LinkedList;
import java.util.UUID;

public abstract class e implements Runnable {
    public final q b;

    public e() {
        super();
        this.b = new q();
    }

    public static void a(Q q0, String s) {
        WorkDatabase workDatabase0 = q0.getWorkDatabase();
        L l0 = workDatabase0.workSpecDao();
        b b0 = workDatabase0.dependencyDao();
        LinkedList linkedList0 = new LinkedList();
        linkedList0.add(s);
        while(!linkedList0.isEmpty()) {
            String s1 = (String)linkedList0.remove();
            WorkInfo.State workInfo$State0 = ((p0)l0).getState(s1);
            if(workInfo$State0 != WorkInfo.State.SUCCEEDED && workInfo$State0 != WorkInfo.State.FAILED) {
                ((p0)l0).setCancelledState(s1);
            }
            linkedList0.addAll(((d)b0).getDependentWorkIds(s1));
        }
        q0.getProcessor().stopAndCancelWork(s, 1);
        for(Object object0: q0.getSchedulers()) {
            ((u)object0).cancel(s);
        }
    }

    public abstract void b();

    public static e forAll(Q q0) {
        return new W1.d(q0);
    }

    public static e forId(UUID uUID0, Q q0) {
        return new W1.b(q0, uUID0, 0);
    }

    public static e forName(String s, Q q0, boolean z) {
        return new c(s, q0, z);
    }

    public static e forTag(String s, Q q0) {
        return new W1.b(q0, s, 1);
    }

    public I getOperation() {
        return this.b;
    }

    @Override
    public void run() {
        q q0;
        try {
            q0 = this.b;
            this.b();
            q0.markState(I.SUCCESS);
        }
        catch(Throwable throwable0) {
            q0.markState(new E(throwable0));
        }
    }
}

