package androidx.work.impl;

import U7.a;
import W1.g;
import W1.y;
import X1.d;
import androidx.compose.animation.j0;
import androidx.work.ExistingWorkPolicy;
import androidx.work.I;
import androidx.work.WorkManager.UpdateResult;
import androidx.work.a0;
import androidx.work.e;
import androidx.work.impl.model.K;
import androidx.work.impl.model.p0;
import androidx.work.impl.utils.futures.i;
import com.google.common.util.concurrent.l1;
import java.util.List;
import java.util.Set;
import kotlin.L;
import kotlin.collections.f0;
import kotlin.jvm.internal.A;

public abstract class WorkerUpdater {
    public static final WorkManager.UpdateResult a(s s0, WorkDatabase workDatabase0, e e0, List list0, K k0, Set set0) {
        String s1 = k0.id;
        K k1 = ((p0)workDatabase0.workSpecDao()).getWorkSpec(s1);
        if(k1 == null) {
            throw new IllegalArgumentException("Worker with " + s1 + " doesn\'t exist");
        }
        if(k1.state.isFinished()) {
            return WorkManager.UpdateResult.NOT_APPLIED;
        }
        if((k1.isPeriodic() ^ k0.isPeriodic()) == 0) {
            boolean z = s0.isEnqueued(s1);
            if(!z) {
                for(Object object0: list0) {
                    ((u)object0).cancel(s1);
                }
            }
            workDatabase0.runInTransaction(new U(workDatabase0, k1, k0, list0, s1, set0, z));
            if(!z) {
                w.schedule(e0, workDatabase0, list0);
            }
            return z ? WorkManager.UpdateResult.APPLIED_FOR_NEXT_RUN : WorkManager.UpdateResult.APPLIED_IMMEDIATELY;
        }
        StringBuilder stringBuilder0 = new StringBuilder("Can\'t update ");
        stringBuilder0.append(((String)WorkerUpdater.updateWorkImpl.type.1.INSTANCE.invoke(k1)));
        stringBuilder0.append(" Worker to ");
        throw new UnsupportedOperationException(j0.r(stringBuilder0, ((String)WorkerUpdater.updateWorkImpl.type.1.INSTANCE.invoke(k0)), " Worker. Update operation must preserve worker\'s type."));
    }

    public static final I enqueueUniquelyNamedPeriodic(Q q0, String s, a0 a00) {
        A.checkNotNullParameter(q0, "<this>");
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(a00, "workRequest");
        I i0 = new q();
        ((y)((d)q0.getWorkTaskExecutor()).getSerialTaskExecutor()).execute(new T(q0, s, ((q)i0), new a(a00, q0, s, ((q)i0)) {
            final String $name;
            final q $operation;
            final Q $this_enqueueUniquelyNamedPeriodic;
            final a0 $workRequest;

            {
                this.$workRequest = a00;
                this.$this_enqueueUniquelyNamedPeriodic = q0;
                this.$name = s;
                this.$operation = q1;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                List list0 = f0.listOf(this.$workRequest);
                new g(new z(this.$this_enqueueUniquelyNamedPeriodic, this.$name, ExistingWorkPolicy.KEEP, list0), this.$operation).run();
            }
        }, a00));
        return i0;
    }

    public static final l1 updateWorkImpl(Q q0, a0 a00) {
        A.checkNotNullParameter(q0, "<this>");
        A.checkNotNullParameter(a00, "workRequest");
        l1 l10 = i.create();
        ((y)((d)q0.getWorkTaskExecutor()).getSerialTaskExecutor()).execute(new Q3.K(l10, 7, q0, a00));
        A.checkNotNullExpressionValue(l10, "future");
        return l10;
    }
}

