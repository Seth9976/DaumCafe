package com.google.android.gms.measurement.internal;

import android.content.Context;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import u4.s;
import y4.f;

public final class w2 extends b3 {
    public A2 c;
    public A2 d;
    public final PriorityBlockingQueue e;
    public final LinkedBlockingQueue f;
    public final y2 g;
    public final y2 h;
    public final Object i;
    public final Semaphore j;
    public static final AtomicLong k;

    static {
        w2.k = new AtomicLong(0x8000000000000000L);
    }

    public w2(D2 d20) {
        super(d20);
        this.i = new Object();
        this.j = new Semaphore(2);
        this.e = new PriorityBlockingQueue();
        this.f = new LinkedBlockingQueue();
        this.g = new y2(this, "Thread death: Uncaught exception on worker thread");
        this.h = new y2(this, "Thread death: Uncaught exception on network thread");
    }

    @Override  // com.google.android.gms.measurement.internal.b3
    public final boolean b() {
        return false;
    }

    public final Object c(AtomicReference atomicReference0, long v, String s, Runnable runnable0) {
        __monitor_enter(atomicReference0);
        try {
            this.zzl().zzb(runnable0);
            try {
                atomicReference0.wait(v);
                goto label_10;
            }
            catch(InterruptedException unused_ex) {
            }
            this.zzj().zzu().zza("Interrupted waiting for " + s);
        }
        catch(Throwable throwable0) {
            __monitor_exit(atomicReference0);
            throw throwable0;
        }
        __monitor_exit(atomicReference0);
        return null;
    label_10:
        __monitor_exit(atomicReference0);
        Object object0 = atomicReference0.get();
        if(object0 == null) {
            this.zzj().zzu().zza("Timed out waiting for " + s);
        }
        return object0;
    }

    public final void d(B2 b20) {
        Object object0 = this.i;
        __monitor_enter(object0);
        try {
            this.e.add(b20);
            A2 a20 = this.c;
            if(a20 == null) {
                A2 a21 = new A2(this, "Measurement Worker", this.e);
                this.c = a21;
                a21.setUncaughtExceptionHandler(this.g);
                this.c.start();
            }
            else {
                a20.zza();
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final Context zza() {
        return super.zza();
    }

    public final Future zza(Callable callable0) {
        this.a();
        s.checkNotNull(callable0);
        Future future0 = new B2(this, callable0, false);
        if(Thread.currentThread() == this.c) {
            if(!this.e.isEmpty()) {
                this.zzj().zzu().zza("Callable skipped the worker queue.");
            }
            ((FutureTask)future0).run();
            return future0;
        }
        this.d(((B2)future0));
        return future0;
    }

    public final void zza(Runnable runnable0) {
        this.a();
        s.checkNotNull(runnable0);
        B2 b20 = new B2(this, runnable0, false, "Task exception on network thread");
        Object object0 = this.i;
        __monitor_enter(object0);
        try {
            this.f.add(b20);
            A2 a20 = this.d;
            if(a20 == null) {
                A2 a21 = new A2(this, "Measurement Network", this.f);
                this.d = a21;
                a21.setUncaughtExceptionHandler(this.h);
                this.d.start();
            }
            else {
                a20.zza();
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }

    public final Future zzb(Callable callable0) {
        this.a();
        s.checkNotNull(callable0);
        Future future0 = new B2(this, callable0, true);
        if(Thread.currentThread() == this.c) {
            ((FutureTask)future0).run();
            return future0;
        }
        this.d(((B2)future0));
        return future0;
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final f zzb() {
        return super.zzb();
    }

    public final void zzb(Runnable runnable0) {
        this.a();
        s.checkNotNull(runnable0);
        this.d(new B2(this, runnable0, false, "Task exception on worker thread"));
    }

    public final void zzc(Runnable runnable0) {
        this.a();
        s.checkNotNull(runnable0);
        this.d(new B2(this, runnable0, true, "Task exception on worker thread"));
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final e zzd() {
        return super.zzd();
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final h zze() {
        return super.zze();
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final w zzf() {
        return super.zzf();
    }

    public final boolean zzg() {
        return Thread.currentThread() == this.c;
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final O1 zzi() {
        return super.zzi();
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final P1 zzj() {
        return super.zzj();
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final b2 zzk() {
        return super.zzk();
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final w2 zzl() {
        return super.zzl();
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final H5 zzq() {
        return super.zzq();
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final void zzr() {
        if(Thread.currentThread() != this.d) {
            throw new IllegalStateException("Call expected from network thread");
        }
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final void zzs() {
        super.zzs();
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final void zzt() {
        if(Thread.currentThread() != this.c) {
            throw new IllegalStateException("Call expected from worker thread");
        }
    }
}

