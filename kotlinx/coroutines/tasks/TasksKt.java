package kotlinx.coroutines.tasks;

import N4.b;
import N4.j;
import N4.k;
import O7.f;
import U7.l;
import com.google.android.gms.tasks.RuntimeExecutionException;
import java.util.concurrent.CancellationException;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlinx.coroutines.A;
import kotlinx.coroutines.B;
import kotlinx.coroutines.C;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.L0;
import kotlinx.coroutines.b0;
import kotlinx.coroutines.s;

public abstract class TasksKt {
    public static final c a(j j0, b b0) {
        A a0 = C.CompletableDeferred$default(null, 1, null);
        if(j0.isComplete()) {
            Exception exception0 = j0.getException();
            if(exception0 != null) {
                ((B)a0).completeExceptionally(exception0);
            }
            else if(j0.isCanceled()) {
                L0.cancel$default(a0, null, 1, null);
            }
            else {
                ((B)a0).complete(j0.getResult());
            }
        }
        else {
            kotlinx.coroutines.tasks.b b1 = new kotlinx.coroutines.tasks.b(a0, 0);
            j0.addOnCompleteListener(a.INSTANCE, b1);
        }
        if(b0 != null) {
            ((JobSupport)a0).invokeOnCompletion(new TasksKt.asDeferredImpl.2(b0));
        }
        return new c(a0);
    }

    public static final Object access$awaitImpl(j j0, b b0, d d0) {
        return TasksKt.b(j0, b0, d0);
    }

    public static final b0 asDeferred(j j0) {
        return TasksKt.a(j0, null);
    }

    public static final b0 asDeferred(j j0, b b0) {
        return TasksKt.a(j0, b0);
    }

    public static final j asTask(b0 b00) {
        b b0 = new b();
        k k0 = new k(b0.getToken());
        b00.invokeOnCompletion(new l(b0, b00, k0) {
            final b $cancellation;
            final k $source;
            final b0 $this_asTask;

            {
                this.$cancellation = b0;
                this.$this_asTask = b00;
                this.$source = k0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Throwable)object0));
                return L.INSTANCE;
            }

            public final void invoke(Throwable throwable0) {
                if(throwable0 instanceof CancellationException) {
                    this.$cancellation.cancel();
                    return;
                }
                Throwable throwable1 = this.$this_asTask.getCompletionExceptionOrNull();
                if(throwable1 == null) {
                    Object object0 = this.$this_asTask.getCompleted();
                    this.$source.setResult(object0);
                    return;
                }
                k k0 = this.$source;
                Exception exception0 = throwable1 instanceof Exception ? ((Exception)throwable1) : null;
                if(exception0 == null) {
                    exception0 = new RuntimeExecutionException(throwable1);
                }
                k0.setException(exception0);
            }
        });
        return k0.getTask();
    }

    public static final Object await(j j0, b b0, d d0) {
        return TasksKt.b(j0, b0, d0);
    }

    public static final Object await(j j0, d d0) {
        return TasksKt.b(j0, null, d0);
    }

    public static final Object b(j j0, b b0, d d0) {
        if(j0.isComplete()) {
            Exception exception0 = j0.getException();
            if(exception0 != null) {
                throw exception0;
            }
            if(j0.isCanceled()) {
                throw new CancellationException("Task " + j0 + " was cancelled normally.");
            }
            return j0.getResult();
        }
        s s0 = new s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(d0), 1);
        s0.initCancellability();
        kotlinx.coroutines.tasks.d d1 = new kotlinx.coroutines.tasks.d(s0);
        j0.addOnCompleteListener(a.INSTANCE, d1);
        if(b0 != null) {
            s0.invokeOnCancellation(new TasksKt.awaitImpl.2.2(b0));
        }
        Object object0 = s0.getResult();
        if(object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
            f.probeCoroutineSuspended(d0);
        }
        return object0;
    }
}

