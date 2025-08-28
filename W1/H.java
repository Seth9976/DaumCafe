package W1;

import androidx.work.a0;
import androidx.work.e;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.model.K;
import androidx.work.impl.model.p0;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import androidx.work.impl.z;
import androidx.work.k;
import androidx.work.l;
import androidx.work.m;
import java.util.Collection;
import java.util.List;
import kotlin.collections.h0;
import kotlin.collections.n0;
import kotlin.jvm.internal.A;

public abstract class h {
    public static final void checkContentUriTriggerWorkerLimits(WorkDatabase workDatabase0, e e0, z z0) {
        int v1;
        A.checkNotNullParameter(workDatabase0, "workDatabase");
        A.checkNotNullParameter(e0, "configuration");
        A.checkNotNullParameter(z0, "continuation");
        List list0 = h0.mutableListOf(new z[]{z0});
        int v = 0;
        while(!list0.isEmpty()) {
            z z1 = (z)n0.removeLast(list0);
            List list1 = z1.getWork();
            A.checkNotNullExpressionValue(list1, "current.work");
            Iterable iterable0 = list1;
            if(!(iterable0 instanceof Collection) || !((Collection)iterable0).isEmpty()) {
                v1 = 0;
                for(Object object0: iterable0) {
                    if(((a0)object0).getWorkSpec().constraints.hasContentUriTriggers()) {
                        ++v1;
                        if(v1 < 0) {
                            h0.throwCountOverflow();
                        }
                    }
                }
            }
            else {
                v1 = 0;
            }
            v += v1;
            List list2 = z1.getParents();
            if(list2 != null) {
                list0.addAll(list2);
            }
        }
        if(v == 0) {
            return;
        }
        int v2 = ((p0)workDatabase0.workSpecDao()).countNonFinishedContentUriTriggerWorkers();
        int v3 = e0.getContentUriTriggerWorkersLimit();
        if(v2 + v > v3) {
            throw new IllegalArgumentException(B.e.l(v, ".\nTo address this issue you can: \n1. enqueue less workers or batch some of workers with content uri triggers together;\n2. increase limit via Configuration.Builder.setContentUriTriggerWorkersLimit;\nPlease beware that workers with content uri triggers immediately occupy slots in JobScheduler so no updates to content uris are missed.", B.e.t(v3, v2, "Too many workers with contentUriTriggers are enqueued:\ncontentUriTrigger workers limit: ", ";\nalready enqueued count: ", ";\ncurrent enqueue operation count: ")));
        }
    }

    public static final K tryDelegateConstrainedWorkSpec(K k0) {
        A.checkNotNullParameter(k0, "workSpec");
        k k1 = k0.constraints;
        String s = k0.workerClassName;
        Class class0 = ConstraintTrackingWorker.class;
        if(!A.areEqual(s, class0.getName()) && (k1.requiresBatteryNotLow() || k1.requiresStorageNotLow())) {
            m m0 = new l().putAll(k0.input).putString("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME", s).build();
            A.checkNotNullExpressionValue(m0, "Builder().putAll(workSpe…ame)\n            .build()");
            String s1 = class0.getName();
            A.checkNotNullExpressionValue(s1, "name");
            return K.copy$default(k0, null, null, s1, null, m0, null, 0L, 0L, 0L, null, 0, null, 0L, 0L, 0L, 0L, false, null, 0, 0, 0L, 0, 0, 0x7FFFEB, null);
        }
        return k0;
    }

    public static final K wrapInConstraintTrackingWorkerIfNeeded(List list0, K k0) {
        A.checkNotNullParameter(list0, "schedulers");
        A.checkNotNullParameter(k0, "workSpec");
        return k0;
    }
}

