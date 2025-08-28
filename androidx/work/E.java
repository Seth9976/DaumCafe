package androidx.work;

import java.util.concurrent.Executor;
import kotlin.jvm.internal.A;

public final class e {
    public static final c Companion = null;
    public static final int MIN_SCHEDULER_LIMIT = 20;
    public final Executor a;
    public final Executor b;
    public final a c;
    public final e0 d;
    public final q e;
    public final O f;
    public final androidx.core.util.a g;
    public final androidx.core.util.a h;
    public final String i;
    public final int j;
    public final int k;
    public final int l;
    public final int m;
    public final int n;
    public final boolean o;

    static {
        e.Companion = new c(null);
    }

    public e(b b0) {
        A.checkNotNullParameter(b0, "builder");
        super();
        Executor executor0 = b0.getExecutor$work_runtime_release();
        boolean z = false;
        if(executor0 == null) {
            executor0 = g.access$createDefaultExecutor(false);
        }
        this.a = executor0;
        if(b0.getTaskExecutor$work_runtime_release() == null) {
            z = true;
        }
        this.o = z;
        this.b = b0.getTaskExecutor$work_runtime_release() == null ? g.access$createDefaultExecutor(true) : b0.getTaskExecutor$work_runtime_release();
        a a0 = b0.getClock$work_runtime_release();
        if(a0 == null) {
            a0 = new P();
        }
        this.c = a0;
        e0 e00 = b0.getWorkerFactory$work_runtime_release();
        if(e00 == null) {
            e00 = e0.getDefaultWorkerFactory();
            A.checkNotNullExpressionValue(e00, "getDefaultWorkerFactory()");
        }
        this.d = e00;
        q q0 = b0.getInputMergerFactory$work_runtime_release();
        if(q0 == null) {
            q0 = androidx.work.A.INSTANCE;
        }
        this.e = q0;
        O o0 = b0.getRunnableScheduler$work_runtime_release();
        if(o0 == null) {
            o0 = new androidx.work.impl.e();
        }
        this.f = o0;
        this.j = b0.getLoggingLevel$work_runtime_release();
        this.k = b0.getMinJobSchedulerId$work_runtime_release();
        this.l = b0.getMaxJobSchedulerId$work_runtime_release();
        this.n = b0.getMaxSchedulerLimit$work_runtime_release();
        this.g = b0.getInitializationExceptionHandler$work_runtime_release();
        this.h = b0.getSchedulingExceptionHandler$work_runtime_release();
        this.i = b0.getDefaultProcessName$work_runtime_release();
        this.m = b0.getContentUriTriggerWorkersLimit$work_runtime_release();
    }

    public final a getClock() {
        return this.c;
    }

    public final int getContentUriTriggerWorkersLimit() {
        return this.m;
    }

    public final String getDefaultProcessName() {
        return this.i;
    }

    public final Executor getExecutor() {
        return this.a;
    }

    public final androidx.core.util.a getInitializationExceptionHandler() {
        return this.g;
    }

    public final q getInputMergerFactory() {
        return this.e;
    }

    public final int getMaxJobSchedulerId() {
        return this.l;
    }

    public final int getMaxSchedulerLimit() {
        return this.n;
    }

    public final int getMinJobSchedulerId() {
        return this.k;
    }

    public final int getMinimumLoggingLevel() {
        return this.j;
    }

    public final O getRunnableScheduler() {
        return this.f;
    }

    public final androidx.core.util.a getSchedulingExceptionHandler() {
        return this.h;
    }

    public final Executor getTaskExecutor() {
        return this.b;
    }

    public final e0 getWorkerFactory() {
        return this.d;
    }

    public final boolean isUsingDefaultTaskExecutor() {
        return this.o;
    }
}

