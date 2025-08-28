package androidx.work.impl;

import V1.a;
import V1.d;
import W1.G;
import W1.y;
import X1.b;
import android.content.Context;
import android.content.Intent;
import android.os.PowerManager.WakeLock;
import androidx.work.e;
import androidx.work.f0;
import androidx.work.impl.model.K;
import androidx.work.impl.model.w;
import androidx.work.n;
import androidx.work.z;
import com.google.common.util.concurrent.l1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import u0.h;

public final class s implements a {
    public PowerManager.WakeLock a;
    public final Context b;
    public final e c;
    public final b d;
    public final WorkDatabase e;
    public final HashMap f;
    public final HashMap g;
    public final HashMap h;
    public final HashSet i;
    public final ArrayList j;
    public final Object k;
    public static final String l;

    static {
        s.l = z.tagWithPrefix("Processor");
    }

    public s(Context context0, e e0, b b0, WorkDatabase workDatabase0) {
        super();
        this.b = context0;
        this.c = e0;
        this.d = b0;
        this.e = workDatabase0;
        this.g = new HashMap();
        this.f = new HashMap();
        this.i = new HashSet();
        this.j = new ArrayList();
        this.a = null;
        this.k = new Object();
        this.h = new HashMap();
    }

    public final Y a(String s) {
        Y y0 = (Y)this.f.remove(s);
        boolean z = y0 != null;
        if(!z) {
            y0 = (Y)this.g.remove(s);
        }
        this.h.remove(s);
        if(z) {
            Object object0 = this.k;
            __monitor_enter(object0);
            try {
                if(this.f.isEmpty()) {
                    Intent intent0 = d.createStopForegroundIntent(this.b);
                    try {
                        this.b.startService(intent0);
                    }
                    catch(Throwable throwable1) {
                        z.get().error(s.l, "Unable to stop foreground service", throwable1);
                    }
                    PowerManager.WakeLock powerManager$WakeLock0 = this.a;
                    if(powerManager$WakeLock0 != null) {
                        powerManager$WakeLock0.release();
                        this.a = null;
                    }
                }
            }
            catch(Throwable throwable0) {
                __monitor_exit(object0);
                throw throwable0;
            }
            __monitor_exit(object0);
        }
        return y0;
    }

    public void addExecutionListener(f f0) {
        Object object0 = this.k;
        __monitor_enter(object0);
        try {
            this.j.add(f0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }

    public final Y b(String s) {
        Y y0 = (Y)this.f.get(s);
        return y0 == null ? ((Y)this.g.get(s)) : y0;
    }

    public static boolean c(String s, Y y0, int v) {
        String s1 = s.l;
        if(y0 != null) {
            y0.interrupt(v);
            z.get().debug(s1, "WorkerWrapper interrupted for " + s);
            return true;
        }
        z.get().debug(s1, "WorkerWrapper could not be found for " + s);
        return false;
    }

    public K getRunningWorkSpec(String s) {
        Y y0;
        Object object0 = this.k;
        __monitor_enter(object0);
        try {
            y0 = this.b(s);
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        if(y0 != null) {
            __monitor_exit(object0);
            return y0.getWorkSpec();
        }
        __monitor_exit(object0);
        return null;
    }

    public boolean hasWork() {
        boolean z;
        Object object0 = this.k;
        __monitor_enter(object0);
        try {
            z = !this.g.isEmpty() || !this.f.isEmpty();
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        return z;
    }

    public boolean isCancelled(String s) {
        __monitor_enter(this.k);
        __monitor_exit(this.k);
        return this.i.contains(s);
    }

    public boolean isEnqueued(String s) {
        boolean z;
        Object object0 = this.k;
        __monitor_enter(object0);
        try {
            z = this.b(s) != null;
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        return z;
    }

    public void removeExecutionListener(f f0) {
        Object object0 = this.k;
        __monitor_enter(object0);
        try {
            this.j.remove(f0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }

    @Override  // V1.a
    public void startForeground(String s, n n0) {
        Object object0 = this.k;
        __monitor_enter(object0);
        try {
            z.get().info(s.l, "Moving WorkSpec (" + s + ") to the foreground");
            Y y0 = (Y)this.g.remove(s);
            if(y0 != null) {
                if(this.a == null) {
                    PowerManager.WakeLock powerManager$WakeLock0 = G.newWakeLock(this.b, "ProcessorForegroundLck");
                    this.a = powerManager$WakeLock0;
                    powerManager$WakeLock0.acquire();
                }
                this.f.put(s, y0);
                w w0 = y0.getWorkGenerationalId();
                Intent intent0 = d.createStartForegroundIntent(this.b, w0, n0);
                h.startForegroundService(this.b, intent0);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }

    public boolean startWork(x x0) {
        return this.startWork(x0, null);
    }

    public boolean startWork(x x0, f0 f00) {
        Y y0;
        w w0 = x0.getId();
        String s = w0.getWorkSpecId();
        ArrayList arrayList0 = new ArrayList();
        r r0 = new r(this, 0, arrayList0, s);
        K k0 = (K)this.e.runInTransaction(r0);
        if(k0 == null) {
            z.get().warning(s.l, "Didn\'t find WorkSpec for id " + w0);
            ((X1.d)this.d).getMainThreadExecutor().execute(new Bd.e(18, this, w0));
            return false;
        }
        Object object0 = this.k;
        __monitor_enter(object0);
        try {
            if(this.isEnqueued(s)) {
                Set set0 = (Set)this.h.get(s);
                Object object1 = set0.iterator().next();
                if(((x)object1).getId().getGeneration() == w0.getGeneration()) {
                    set0.add(x0);
                    z.get().debug(s.l, "Work " + w0 + " is already enqueued for processing");
                }
                else {
                    ((X1.d)this.d).getMainThreadExecutor().execute(new Bd.e(18, this, w0));
                }
                goto label_19;
            }
            goto label_21;
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
    label_19:
        __monitor_exit(object0);
        return false;
        try {
        label_21:
            if(k0.getGeneration() != w0.getGeneration()) {
                ((X1.d)this.d).getMainThreadExecutor().execute(new Bd.e(18, this, w0));
                goto label_23;
            }
            goto label_25;
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
    label_23:
        __monitor_exit(object0);
        return false;
        try {
        label_25:
            y0 = new X(this.b, this.c, this.d, this, this.e, k0, arrayList0).withRuntimeExtras(f00).build();
            l1 l10 = y0.getFuture();
            l10.addListener(new Q3.K(this, 6, l10, y0), ((X1.d)this.d).getMainThreadExecutor());
            this.g.put(s, y0);
            HashSet hashSet0 = new HashSet();
            hashSet0.add(x0);
            this.h.put(s, hashSet0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        ((y)((X1.d)this.d).getSerialTaskExecutor()).execute(y0);
        z.get().debug(s.l, s.class.getSimpleName() + ": processing " + w0);
        return true;
    }

    public boolean stopAndCancelWork(String s, int v) {
        Y y0;
        Object object0 = this.k;
        __monitor_enter(object0);
        try {
            z.get().debug(s.l, "Processor cancelling " + s);
            this.i.add(s);
            y0 = this.a(s);
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        return s.c(s, y0, v);
    }

    public boolean stopForegroundWork(x x0, int v) {
        Y y0;
        String s = x0.getId().getWorkSpecId();
        Object object0 = this.k;
        __monitor_enter(object0);
        try {
            y0 = this.a(s);
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        return s.c(s, y0, v);
    }

    public boolean stopWork(x x0, int v) {
        Y y0;
        String s = x0.getId().getWorkSpecId();
        Object object0 = this.k;
        __monitor_enter(object0);
        try {
            if(this.f.get(s) != null) {
                z.get().debug(s.l, "Ignored stopWork. WorkerWrapper " + s + " is in foreground");
                goto label_5;
            }
            goto label_7;
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
    label_5:
        __monitor_exit(object0);
        return false;
        try {
        label_7:
            Set set0 = (Set)this.h.get(s);
            if(set0 != null && set0.contains(x0)) {
                y0 = this.a(s);
                goto label_14;
            }
            goto label_16;
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
    label_14:
        __monitor_exit(object0);
        return s.c(s, y0, v);
    label_16:
        __monitor_exit(object0);
        return false;
    }
}

