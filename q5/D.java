package Q5;

import Bd.e;
import N4.k;
import android.annotation.SuppressLint;
import android.os.SystemClock;
import c3.g;
import com.google.firebase.crashlytics.internal.common.L;
import com.google.firebase.crashlytics.internal.common.a0;
import com.google.firebase.crashlytics.internal.common.e0;
import com.google.firebase.crashlytics.internal.settings.f;
import f3.G;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public final class d {
    public final double a;
    public final double b;
    public final long c;
    public final long d;
    public final int e;
    public final ArrayBlockingQueue f;
    public final ThreadPoolExecutor g;
    public final g h;
    public final a0 i;
    public int j;
    public long k;

    public d(g g0, f f0, a0 a00) {
        super();
        this.a = f0.onDemandUploadRatePerMinute;
        this.b = f0.onDemandBackoffBase;
        this.c = ((long)f0.onDemandBackoffStepDurationSeconds) * 1000L;
        this.h = g0;
        this.i = a00;
        this.d = SystemClock.elapsedRealtime();
        this.e = (int)f0.onDemandUploadRatePerMinute;
        ArrayBlockingQueue arrayBlockingQueue0 = new ArrayBlockingQueue(((int)f0.onDemandUploadRatePerMinute));
        this.f = arrayBlockingQueue0;
        this.g = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, arrayBlockingQueue0);
        this.j = 0;
        this.k = 0L;
    }

    public final int a() {
        if(this.k == 0L) {
            this.k = System.currentTimeMillis();
        }
        int v = (int)((System.currentTimeMillis() - this.k) / this.c);
        int v1 = this.f.size() == this.e ? Math.min(100, this.j + v) : Math.max(0, this.j - v);
        if(this.j != v1) {
            this.j = v1;
            this.k = System.currentTimeMillis();
        }
        return v1;
    }

    public final void b(L l0, k k0) {
        I5.g.getLogger().d("Sending report through Google DataTransport: " + l0.getSessionId());
        boolean z = SystemClock.elapsedRealtime() - this.d < 2000L;
        c3.d d0 = c3.d.ofUrgent(l0.getReport());
        b b0 = new b(this, k0, z, l0);
        ((G)this.h).schedule(d0, b0);
    }

    @SuppressLint({"DiscouragedApi", "ThreadPoolCreation"})
    public void flushScheduledReportsIfAble() {
        CountDownLatch countDownLatch0 = new CountDownLatch(1);
        new Thread(new e(6, this, countDownLatch0)).start();
        e0.awaitUninterruptibly(countDownLatch0, 2L, TimeUnit.SECONDS);
    }
}

