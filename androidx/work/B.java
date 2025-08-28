package androidx.work;

import java.util.concurrent.Executor;
import kotlin.jvm.internal.A;

public final class b {
    public Executor a;
    public e0 b;
    public q c;
    public Executor d;
    public a e;
    public O f;
    public androidx.core.util.a g;
    public androidx.core.util.a h;
    public String i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;

    public b() {
        super();
        this.j = 4;
        this.l = 0x7FFFFFFF;
        this.m = 20;
        this.n = 8;
    }

    public b(e e0) {
        A.checkNotNullParameter(e0, "configuration");
        super();
        this.j = 4;
        this.l = 0x7FFFFFFF;
        this.m = 20;
        this.n = 8;
        this.a = e0.getExecutor();
        this.b = e0.getWorkerFactory();
        this.c = e0.getInputMergerFactory();
        this.d = e0.getTaskExecutor();
        this.e = e0.getClock();
        this.j = e0.getMinimumLoggingLevel();
        this.k = e0.getMinJobSchedulerId();
        this.l = e0.getMaxJobSchedulerId();
        this.m = e0.getMaxSchedulerLimit();
        this.f = e0.getRunnableScheduler();
        this.g = e0.getInitializationExceptionHandler();
        this.h = e0.getSchedulingExceptionHandler();
        this.i = e0.getDefaultProcessName();
    }

    public final e build() {
        return new e(this);
    }

    public final a getClock$work_runtime_release() {
        return this.e;
    }

    public final int getContentUriTriggerWorkersLimit$work_runtime_release() {
        return this.n;
    }

    public final String getDefaultProcessName$work_runtime_release() {
        return this.i;
    }

    public final Executor getExecutor$work_runtime_release() {
        return this.a;
    }

    public final androidx.core.util.a getInitializationExceptionHandler$work_runtime_release() {
        return this.g;
    }

    public final q getInputMergerFactory$work_runtime_release() {
        return this.c;
    }

    public final int getLoggingLevel$work_runtime_release() {
        return this.j;
    }

    public final int getMaxJobSchedulerId$work_runtime_release() {
        return this.l;
    }

    public final int getMaxSchedulerLimit$work_runtime_release() {
        return this.m;
    }

    public final int getMinJobSchedulerId$work_runtime_release() {
        return this.k;
    }

    public final O getRunnableScheduler$work_runtime_release() {
        return this.f;
    }

    public final androidx.core.util.a getSchedulingExceptionHandler$work_runtime_release() {
        return this.h;
    }

    public final Executor getTaskExecutor$work_runtime_release() {
        return this.d;
    }

    public final e0 getWorkerFactory$work_runtime_release() {
        return this.b;
    }

    public final b setClock(a a0) {
        A.checkNotNullParameter(a0, "clock");
        this.e = a0;
        return this;
    }

    public final void setClock$work_runtime_release(a a0) {
        this.e = a0;
    }

    public final b setContentUriTriggerWorkersLimit(int v) {
        this.n = Math.max(v, 0);
        return this;
    }

    public final void setContentUriTriggerWorkersLimit$work_runtime_release(int v) {
        this.n = v;
    }

    public final b setDefaultProcessName(String s) {
        A.checkNotNullParameter(s, "processName");
        this.i = s;
        return this;
    }

    public final void setDefaultProcessName$work_runtime_release(String s) {
        this.i = s;
    }

    public final b setExecutor(Executor executor0) {
        A.checkNotNullParameter(executor0, "executor");
        this.a = executor0;
        return this;
    }

    public final void setExecutor$work_runtime_release(Executor executor0) {
        this.a = executor0;
    }

    public final b setInitializationExceptionHandler(androidx.core.util.a a0) {
        A.checkNotNullParameter(a0, "exceptionHandler");
        this.g = a0;
        return this;
    }

    public final void setInitializationExceptionHandler$work_runtime_release(androidx.core.util.a a0) {
        this.g = a0;
    }

    public final b setInputMergerFactory(q q0) {
        A.checkNotNullParameter(q0, "inputMergerFactory");
        this.c = q0;
        return this;
    }

    public final void setInputMergerFactory$work_runtime_release(q q0) {
        this.c = q0;
    }

    public final b setJobSchedulerJobIdRange(int v, int v1) {
        if(v1 - v < 1000) {
            throw new IllegalArgumentException("WorkManager needs a range of at least 1000 job ids.");
        }
        this.k = v;
        this.l = v1;
        return this;
    }

    public final void setLoggingLevel$work_runtime_release(int v) {
        this.j = v;
    }

    public final void setMaxJobSchedulerId$work_runtime_release(int v) {
        this.l = v;
    }

    public final b setMaxSchedulerLimit(int v) {
        if(v < 20) {
            throw new IllegalArgumentException("WorkManager needs to be able to schedule at least 20 jobs in JobScheduler.");
        }
        this.m = Math.min(v, 50);
        return this;
    }

    public final void setMaxSchedulerLimit$work_runtime_release(int v) {
        this.m = v;
    }

    public final void setMinJobSchedulerId$work_runtime_release(int v) {
        this.k = v;
    }

    public final b setMinimumLoggingLevel(int v) {
        this.j = v;
        return this;
    }

    public final b setRunnableScheduler(O o0) {
        A.checkNotNullParameter(o0, "runnableScheduler");
        this.f = o0;
        return this;
    }

    public final void setRunnableScheduler$work_runtime_release(O o0) {
        this.f = o0;
    }

    public final b setSchedulingExceptionHandler(androidx.core.util.a a0) {
        A.checkNotNullParameter(a0, "schedulingExceptionHandler");
        this.h = a0;
        return this;
    }

    public final void setSchedulingExceptionHandler$work_runtime_release(androidx.core.util.a a0) {
        this.h = a0;
    }

    public final b setTaskExecutor(Executor executor0) {
        A.checkNotNullParameter(executor0, "taskExecutor");
        this.d = executor0;
        return this;
    }

    public final void setTaskExecutor$work_runtime_release(Executor executor0) {
        this.d = executor0;
    }

    public final b setWorkerFactory(e0 e00) {
        A.checkNotNullParameter(e00, "workerFactory");
        this.b = e00;
        return this;
    }

    public final void setWorkerFactory$work_runtime_release(e0 e00) {
        this.b = e00;
    }
}

