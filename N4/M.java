package N4;

import H4.a;
import android.os.Looper;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import u4.s;

public abstract class m {
    public static Object a(j j0) {
        if(j0.isSuccessful()) {
            return j0.getResult();
        }
        if(!j0.isCanceled()) {
            throw new ExecutionException(j0.getException());
        }
        throw new CancellationException("Task is already canceled");
    }

    public static Object await(j j0) {
        s.checkNotMainThread();
        s.checkNotNull(j0, "Task must not be null");
        if(j0.isComplete()) {
            return m.a(j0);
        }
        q q0 = new q();
        j0.addOnSuccessListener(l.a, q0);
        j0.addOnFailureListener(l.a, q0);
        j0.addOnCanceledListener(l.a, q0);
        q0.zza();
        return m.a(j0);
    }

    public static Object await(j j0, long v, TimeUnit timeUnit0) {
        s.checkNotMainThread();
        s.checkNotNull(j0, "Task must not be null");
        s.checkNotNull(timeUnit0, "TimeUnit must not be null");
        if(j0.isComplete()) {
            return m.a(j0);
        }
        q q0 = new q();
        j0.addOnSuccessListener(l.a, q0);
        j0.addOnFailureListener(l.a, q0);
        j0.addOnCanceledListener(l.a, q0);
        if(!q0.zzb(v, timeUnit0)) {
            throw new TimeoutException("Timed out waiting for Task");
        }
        return m.a(j0);
    }

    @Deprecated
    public static j call(Callable callable0) {
        return m.call(l.MAIN_THREAD, callable0);
    }

    @Deprecated
    public static j call(Executor executor0, Callable callable0) {
        s.checkNotNull(executor0, "Executor must not be null");
        s.checkNotNull(callable0, "Callback must not be null");
        j j0 = new O();
        executor0.execute(new S(((O)j0), callable0));
        return j0;
    }

    public static j forCanceled() {
        j j0 = new O();
        ((O)j0).zzc();
        return j0;
    }

    public static j forException(Exception exception0) {
        j j0 = new O();
        ((O)j0).zza(exception0);
        return j0;
    }

    public static j forResult(Object object0) {
        j j0 = new O();
        ((O)j0).zzb(object0);
        return j0;
    }

    public static j whenAll(Collection collection0) {
        if(collection0 != null && !collection0.isEmpty()) {
            for(Object object0: collection0) {
                if(((j)object0) == null) {
                    throw new NullPointerException("null tasks are not accepted");
                }
                if(false) {
                    break;
                }
            }
            j j0 = new O();
            N4.s s0 = new N4.s(collection0.size(), ((O)j0));
            for(Object object1: collection0) {
                ((j)object1).addOnSuccessListener(l.a, s0);
                ((j)object1).addOnFailureListener(l.a, s0);
                ((j)object1).addOnCanceledListener(l.a, s0);
            }
            return j0;
        }
        return m.forResult(null);
    }

    public static j whenAll(j[] arr_j) {
        return arr_j == null || arr_j.length == 0 ? m.forResult(null) : m.whenAll(Arrays.asList(arr_j));
    }

    public static j whenAllComplete(Collection collection0) {
        if(collection0 != null && !collection0.isEmpty()) {
            j j0 = m.whenAll(collection0);
            p p0 = new p(collection0);
            return j0.continueWithTask(l.MAIN_THREAD, p0);
        }
        return m.forResult(Collections.emptyList());
    }

    public static j whenAllComplete(j[] arr_j) {
        return arr_j == null || arr_j.length == 0 ? m.forResult(Collections.emptyList()) : m.whenAllComplete(Arrays.asList(arr_j));
    }

    public static j whenAllSuccess(Collection collection0) {
        if(collection0 != null && !collection0.isEmpty()) {
            j j0 = m.whenAll(collection0);
            o o0 = new o(collection0);
            return j0.continueWith(l.MAIN_THREAD, o0);
        }
        return m.forResult(Collections.emptyList());
    }

    public static j whenAllSuccess(j[] arr_j) {
        return arr_j == null || arr_j.length == 0 ? m.forResult(Collections.emptyList()) : m.whenAllSuccess(Arrays.asList(arr_j));
    }

    public static j withTimeout(j j0, long v, TimeUnit timeUnit0) {
        s.checkNotNull(j0, "Task must not be null");
        s.checkArgument(v > 0L, "Timeout must be positive");
        s.checkNotNull(timeUnit0, "TimeUnit must not be null");
        t t0 = new t();
        k k0 = new k(t0);
        a a0 = new a(Looper.getMainLooper());
        a0.postDelayed(new P(k0), timeUnit0.toMillis(v));
        j0.addOnCompleteListener(new Q(a0, k0, t0));
        return k0.getTask();
    }
}

