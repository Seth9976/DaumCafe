package androidx.work.impl;

import androidx.work.P;
import androidx.work.a;
import androidx.work.e;
import androidx.work.impl.model.K;
import androidx.work.impl.model.L;
import androidx.work.impl.model.p0;
import androidx.work.z;
import java.util.List;
import java.util.concurrent.Executor;

public abstract class w {
    public static final String GCM_SCHEDULER = "androidx.work.impl.background.gcm.GcmScheduler";
    public static final String a;

    static {
        w.a = z.tagWithPrefix("Schedulers");
    }

    public static void a(p0 p00, a a0, List list0) {
        if(list0.size() > 0) {
            long v = ((P)a0).currentTimeMillis();
            for(Object object0: list0) {
                p00.markWorkSpecScheduled(((K)object0).id, v);
            }
        }
    }

    public static void registerRescheduling(List list0, s s0, Executor executor0, WorkDatabase workDatabase0, e e0) {
        s0.addExecutionListener(new v(executor0, list0, e0, workDatabase0));
    }

    public static void schedule(e e0, WorkDatabase workDatabase0, List list0) {
        List list3;
        List list2;
        if(list0 != null && list0.size() != 0) {
            L l0 = workDatabase0.workSpecDao();
            workDatabase0.beginTransaction();
            try {
                List list1 = ((p0)l0).getEligibleWorkForSchedulingWithContentUris();
                w.a(((p0)l0), e0.getClock(), list1);
                list2 = ((p0)l0).getEligibleWorkForScheduling(e0.getMaxSchedulerLimit());
                w.a(((p0)l0), e0.getClock(), list2);
                list2.addAll(list1);
                list3 = ((p0)l0).getAllEligibleWorkSpecsForScheduling(200);
                workDatabase0.setTransactionSuccessful();
            }
            catch(Throwable throwable0) {
                workDatabase0.endTransaction();
                throw throwable0;
            }
            workDatabase0.endTransaction();
            if(list2.size() > 0) {
                K[] arr_k = (K[])list2.toArray(new K[list2.size()]);
                for(Object object0: list0) {
                    u u0 = (u)object0;
                    if(u0.hasLimitedSchedulingSlots()) {
                        u0.schedule(arr_k);
                    }
                }
            }
            if(list3.size() > 0) {
                K[] arr_k1 = (K[])list3.toArray(new K[list3.size()]);
                for(Object object1: list0) {
                    u u1 = (u)object1;
                    if(!u1.hasLimitedSchedulingSlots()) {
                        u1.schedule(arr_k1);
                    }
                }
            }
        }
    }
}

