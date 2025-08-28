package androidx.work.impl;

import T1.d;
import U1.o;
import U7.t;
import X1.a;
import X1.b;
import android.content.Context;
import androidx.work.N;
import androidx.work.e;
import androidx.work.impl.background.systemjob.SystemJobService;
import androidx.work.z;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.b0;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.FunctionReferenceImpl;

public abstract class WorkManagerImplExtKt {
    public static final List access$createSchedulers(Context context0, e e0, b b0, WorkDatabase workDatabase0, o o0, s s0) {
        d d0 = new d(context0, workDatabase0, e0);
        W1.s.setComponentEnabled(context0, SystemJobService.class, true);
        z.get().debug(w.a, "Created SystemJobScheduler and enabled SystemJobService");
        A.checkNotNullExpressionValue(d0, "createBestAvailableBackg…kDatabase, configuration)");
        return h0.listOf(new u[]{d0, new R1.d(context0, e0, o0, s0, new M(s0, b0), b0)});
    }

    public static final Q createTestWorkManager(Context context0, e e0, b b0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(e0, "configuration");
        A.checkNotNullParameter(b0, "workTaskExecutor");
        a a0 = ((X1.d)b0).getSerialTaskExecutor();
        A.checkNotNullExpressionValue(a0, "workTaskExecutor.serialTaskExecutor");
        return WorkManagerImplExtKt.createWorkManager$default(context0, e0, ((X1.d)b0), WorkDatabase.Companion.create(context0, a0, e0.getClock(), true), null, null, null, 0x70, null);
    }

    public static final Q createWorkManager(Context context0, e e0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(e0, "configuration");
        return WorkManagerImplExtKt.createWorkManager$default(context0, e0, null, null, null, null, null, 0x7C, null);
    }

    public static final Q createWorkManager(Context context0, e e0, b b0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(e0, "configuration");
        A.checkNotNullParameter(b0, "workTaskExecutor");
        return WorkManagerImplExtKt.createWorkManager$default(context0, e0, b0, null, null, null, null, 120, null);
    }

    public static final Q createWorkManager(Context context0, e e0, b b0, WorkDatabase workDatabase0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(e0, "configuration");
        A.checkNotNullParameter(b0, "workTaskExecutor");
        A.checkNotNullParameter(workDatabase0, "workDatabase");
        return WorkManagerImplExtKt.createWorkManager$default(context0, e0, b0, workDatabase0, null, null, null, 0x70, null);
    }

    public static final Q createWorkManager(Context context0, e e0, b b0, WorkDatabase workDatabase0, o o0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(e0, "configuration");
        A.checkNotNullParameter(b0, "workTaskExecutor");
        A.checkNotNullParameter(workDatabase0, "workDatabase");
        A.checkNotNullParameter(o0, "trackers");
        return WorkManagerImplExtKt.createWorkManager$default(context0, e0, b0, workDatabase0, o0, null, null, 0x60, null);
    }

    public static final Q createWorkManager(Context context0, e e0, b b0, WorkDatabase workDatabase0, o o0, s s0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(e0, "configuration");
        A.checkNotNullParameter(b0, "workTaskExecutor");
        A.checkNotNullParameter(workDatabase0, "workDatabase");
        A.checkNotNullParameter(o0, "trackers");
        A.checkNotNullParameter(s0, "processor");
        return WorkManagerImplExtKt.createWorkManager$default(context0, e0, b0, workDatabase0, o0, s0, null, 0x40, null);
    }

    public static final Q createWorkManager(Context context0, e e0, b b0, WorkDatabase workDatabase0, o o0, s s0, t t0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(e0, "configuration");
        A.checkNotNullParameter(b0, "workTaskExecutor");
        A.checkNotNullParameter(workDatabase0, "workDatabase");
        A.checkNotNullParameter(o0, "trackers");
        A.checkNotNullParameter(s0, "processor");
        A.checkNotNullParameter(t0, "schedulersCreator");
        Object object0 = t0.invoke(context0, e0, b0, workDatabase0, o0, s0);
        return new Q(context0.getApplicationContext(), e0, b0, workDatabase0, ((List)object0), s0, o0);
    }

    public static Q createWorkManager$default(Context context0, e e0, b b0, WorkDatabase workDatabase0, o o0, s s0, t t0, int v, Object object0) {
        o o1;
        WorkDatabase workDatabase1;
        b b1 = (v & 4) == 0 ? b0 : new X1.d(e0.getTaskExecutor());
        if((v & 8) == 0) {
            workDatabase1 = workDatabase0;
        }
        else {
            Context context1 = context0.getApplicationContext();
            A.checkNotNullExpressionValue(context1, "context.applicationContext");
            a a0 = ((X1.d)b1).getSerialTaskExecutor();
            A.checkNotNullExpressionValue(a0, "workTaskExecutor.serialTaskExecutor");
            boolean z = context0.getResources().getBoolean(N.workmanager_test_configuration);
            workDatabase1 = WorkDatabase.Companion.create(context1, a0, e0.getClock(), z);
        }
        if((v & 16) == 0) {
            o1 = o0;
        }
        else {
            Context context2 = context0.getApplicationContext();
            A.checkNotNullExpressionValue(context2, "context.applicationContext");
            o1 = new o(context2, b1, null, null, null, null, 60, null);
        }
        s s1 = (v & 0x20) == 0 ? s0 : new s(context0.getApplicationContext(), e0, b1, workDatabase1);
        return (v & 0x40) == 0 ? WorkManagerImplExtKt.createWorkManager(context0, e0, b1, workDatabase1, o1, s1, t0) : WorkManagerImplExtKt.createWorkManager(context0, e0, b1, workDatabase1, o1, s1, androidx.work.impl.WorkManagerImplExtKt.WorkManagerImpl.1.INSTANCE);

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.work.impl.WorkManagerImplExtKt.WorkManagerImpl.1 extends FunctionReferenceImpl implements t {
            public static final androidx.work.impl.WorkManagerImplExtKt.WorkManagerImpl.1 INSTANCE;

            static {
                androidx.work.impl.WorkManagerImplExtKt.WorkManagerImpl.1.INSTANCE = new androidx.work.impl.WorkManagerImplExtKt.WorkManagerImpl.1();
            }

            public androidx.work.impl.WorkManagerImplExtKt.WorkManagerImpl.1() {
                super(6, WorkManagerImplExtKt.class, "createSchedulers", "createSchedulers(Landroid/content/Context;Landroidx/work/Configuration;Landroidx/work/impl/utils/taskexecutor/TaskExecutor;Landroidx/work/impl/WorkDatabase;Landroidx/work/impl/constraints/trackers/Trackers;Landroidx/work/impl/Processor;)Ljava/util/List;", 1);
            }

            @Override  // U7.t
            public Object invoke(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5) {
                return this.invoke(((Context)object0), ((e)object1), ((b)object2), ((WorkDatabase)object3), ((o)object4), ((s)object5));
            }

            public final List invoke(Context context0, e e0, b b0, WorkDatabase workDatabase0, o o0, s s0) {
                A.checkNotNullParameter(context0, "p0");
                A.checkNotNullParameter(e0, "p1");
                A.checkNotNullParameter(b0, "p2");
                A.checkNotNullParameter(workDatabase0, "p3");
                A.checkNotNullParameter(o0, "p4");
                A.checkNotNullParameter(s0, "p5");
                return WorkManagerImplExtKt.access$createSchedulers(context0, e0, b0, workDatabase0, o0, s0);
            }
        }

    }

    public static final t schedulers(u[] arr_u) {
        A.checkNotNullParameter(arr_u, "schedulers");
        return new t(arr_u) {
            final u[] $schedulers;

            {
                this.$schedulers = arr_u;
                super(6);
            }

            @Override  // U7.t
            public Object invoke(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5) {
                return this.invoke(((Context)object0), ((e)object1), ((b)object2), ((WorkDatabase)object3), ((o)object4), ((s)object5));
            }

            public final List invoke(Context context0, e e0, b b0, WorkDatabase workDatabase0, o o0, s s0) {
                A.checkNotNullParameter(context0, "<anonymous parameter 0>");
                A.checkNotNullParameter(e0, "<anonymous parameter 1>");
                A.checkNotNullParameter(b0, "<anonymous parameter 2>");
                A.checkNotNullParameter(workDatabase0, "<anonymous parameter 3>");
                A.checkNotNullParameter(o0, "<anonymous parameter 4>");
                A.checkNotNullParameter(s0, "<anonymous parameter 5>");
                return b0.toList(this.$schedulers);
            }
        };
    }
}

