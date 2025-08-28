package androidx.work.impl.workers;

import Y1.b;
import android.content.Context;
import androidx.work.P;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.impl.Q;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.model.L;
import androidx.work.impl.model.p0;
import androidx.work.impl.model.q;
import androidx.work.impl.model.t0;
import androidx.work.impl.model.y;
import androidx.work.w;
import androidx.work.z;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\u001E\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0005\u001A\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000F\u0010\t\u001A\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000B"}, d2 = {"Landroidx/work/impl/workers/DiagnosticsWorker;", "Landroidx/work/Worker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "parameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroidx/work/w;", "doWork", "()Landroidx/work/w;", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class DiagnosticsWorker extends Worker {
    public DiagnosticsWorker(Context context0, WorkerParameters workerParameters0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(workerParameters0, "parameters");
        super(context0, workerParameters0);
    }

    @Override  // androidx.work.Worker
    public w doWork() {
        Q q0 = Q.getInstance(this.getApplicationContext());
        A.checkNotNullExpressionValue(q0, "getInstance(applicationContext)");
        WorkDatabase workDatabase0 = q0.getWorkDatabase();
        A.checkNotNullExpressionValue(workDatabase0, "workManager.workDatabase");
        L l0 = workDatabase0.workSpecDao();
        y y0 = workDatabase0.workNameDao();
        t0 t00 = workDatabase0.workTagDao();
        q q1 = workDatabase0.systemIdInfoDao();
        List list0 = ((p0)l0).getRecentlyCompletedWork(((P)q0.getConfiguration().getClock()).currentTimeMillis() - TimeUnit.DAYS.toMillis(1L));
        List list1 = ((p0)l0).getRunningWork();
        List list2 = ((p0)l0).getAllEligibleWorkSpecsForScheduling(200);
        if(!list0.isEmpty()) {
            z.get().info(b.a, "Recently completed work:\n\n");
            z.get().info(b.a, b.access$workSpecRows(y0, t00, q1, list0));
        }
        if(!list1.isEmpty()) {
            z.get().info(b.a, "Running work:\n\n");
            z.get().info(b.a, b.access$workSpecRows(y0, t00, q1, list1));
        }
        if(!list2.isEmpty()) {
            z.get().info(b.a, "Enqueued work:\n\n");
            z.get().info(b.a, b.access$workSpecRows(y0, t00, q1, list2));
        }
        w w0 = w.success();
        A.checkNotNullExpressionValue(w0, "success()");
        return w0;
    }
}

