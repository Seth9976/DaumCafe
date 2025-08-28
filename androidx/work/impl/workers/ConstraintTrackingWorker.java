package androidx.work.impl.workers;

import Ab.k;
import Y1.a;
import android.content.Context;
import android.os.Build.VERSION;
import androidx.work.WorkerParameters;
import androidx.work.impl.constraints.c;
import androidx.work.impl.constraints.d;
import androidx.work.impl.constraints.f;
import androidx.work.impl.model.K;
import androidx.work.impl.utils.futures.i;
import androidx.work.x;
import androidx.work.z;
import com.google.common.util.concurrent.l1;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000B\u001A\b\u0012\u0004\u0012\u00020\n0\tH\u0016¢\u0006\u0004\b\u000B\u0010\fJ\u000F\u0010\u000E\u001A\u00020\rH\u0016¢\u0006\u0004\b\u000E\u0010\u000FJ\u001F\u0010\u0014\u001A\u00020\r2\u0006\u0010\u0011\u001A\u00020\u00102\u0006\u0010\u0013\u001A\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R(\u0010\u001B\u001A\u0004\u0018\u00010\u00012\b\u0010\u0016\u001A\u0004\u0018\u00010\u00018G@BX\u0086\u000E¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001A\u0004\b\u0019\u0010\u001A¨\u0006\u001C"}, d2 = {"Landroidx/work/impl/workers/ConstraintTrackingWorker;", "Landroidx/work/x;", "Landroidx/work/impl/constraints/f;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "workerParameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Lcom/google/common/util/concurrent/l1;", "Landroidx/work/w;", "startWork", "()Lcom/google/common/util/concurrent/l1;", "Lkotlin/L;", "onStopped", "()V", "Landroidx/work/impl/model/K;", "workSpec", "Landroidx/work/impl/constraints/d;", "state", "onConstraintsStateChanged", "(Landroidx/work/impl/model/K;Landroidx/work/impl/constraints/d;)V", "<set-?>", "f", "Landroidx/work/x;", "getDelegate", "()Landroidx/work/x;", "delegate", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class ConstraintTrackingWorker extends x implements f {
    public final WorkerParameters b;
    public final Object c;
    public volatile boolean d;
    public final i e;
    public x f;

    public ConstraintTrackingWorker(Context context0, WorkerParameters workerParameters0) {
        A.checkNotNullParameter(context0, "appContext");
        A.checkNotNullParameter(workerParameters0, "workerParameters");
        super(context0, workerParameters0);
        this.b = workerParameters0;
        this.c = new Object();
        this.e = i.create();
    }

    public final x getDelegate() {
        return this.f;
    }

    @Override  // androidx.work.impl.constraints.f
    public void onConstraintsStateChanged(K k0, d d0) {
        A.checkNotNullParameter(k0, "workSpec");
        A.checkNotNullParameter(d0, "state");
        z.get().debug(a.a, "Constraints changed for " + k0);
        if(d0 instanceof c) {
            __monitor_enter(this.c);
            this.d = true;
            __monitor_exit(this.c);
        }
    }

    @Override  // androidx.work.x
    public void onStopped() {
        super.onStopped();
        x x0 = this.f;
        if(x0 != null && !x0.isStopped()) {
            x0.stop((Build.VERSION.SDK_INT < 0x1F ? 0 : this.getStopReason()));
        }
    }

    @Override  // androidx.work.x
    public l1 startWork() {
        this.getBackgroundExecutor().execute(new k(this, 8));
        A.checkNotNullExpressionValue(this.e, "future");
        return this.e;
    }
}

