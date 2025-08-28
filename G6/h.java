package g6;

import d6.m;
import java.util.concurrent.TimeUnit;

public final class h {
    public final m a;
    public long b;
    public int c;
    public static final long d;
    public static final long e;

    static {
        h.d = TimeUnit.HOURS.toMillis(24L);
        h.e = TimeUnit.MINUTES.toMillis(30L);
    }

    public h() {
        super();
        this.a = m.getInstance();
    }

    public boolean isRequestAllowed() {
        __monitor_enter(this);
        try {
            if(this.c == 0 || this.a.currentTimeInMillis() > this.b) {
                goto label_8;
            }
            else {
                goto label_6;
            }
            goto label_9;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_6:
        boolean z = false;
        goto label_9;
    label_8:
        z = true;
    label_9:
        __monitor_exit(this);
        return z;
    }

    public void setNextRequestTime(int v) {
        double f;
        long v1;
        __monitor_enter(this);
        try {
            if(v >= 200 && v < 300 || (v == 401 || v == 404)) {
                __monitor_enter(this);
                goto label_3;
            }
            goto label_7;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_3:
        this.c = 0;
        __monitor_exit(this);
        __monitor_exit(this);
        return;
        try {
        label_7:
            ++this.c;
            __monitor_enter(this);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        try {
            if(v == 429 || v >= 500 && v < 600) {
                goto label_13;
            }
            else {
                v1 = h.d;
                goto label_11;
            }
            goto label_20;
        }
        catch(Throwable throwable1) {
            goto label_16;
        }
    label_11:
        __monitor_exit(this);
        goto label_20;
        try {
        label_13:
            f = Math.min(Math.pow(2.0, this.c) + ((double)this.a.getRandomDelayForSyncPrevention()), h.e);
        }
        catch(Throwable throwable1) {
            try {
            label_16:
                __monitor_exit(this);
                throw throwable1;
            }
            catch(Throwable throwable0) {
                __monitor_exit(this);
                throw throwable0;
            }
        }
        v1 = (long)f;
        __monitor_exit(this);
        try {
        label_20:
            this.b = this.a.currentTimeInMillis() + v1;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }
}

