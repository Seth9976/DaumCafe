package ee;

import be.a;

public final class w extends a {
    public final z e;
    public final long f;

    public w(String s, z z0, long v) {
        this.e = z0;
        this.f = v;
        super(s, false, 2, null);
    }

    @Override  // be.a
    public long runOnce() {
        boolean z1;
        z z0 = this.e;
        __monitor_enter(z0);
        try {
            if(Long.compare(z.access$getIntervalPongsReceived$p(this.e), z.access$getIntervalPingsSent$p(this.e)) < 0) {
                z1 = true;
            }
            else {
                z.access$setIntervalPingsSent$p(this.e, z.access$getIntervalPingsSent$p(this.e) + 1L);
                z1 = false;
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(z0);
            throw throwable0;
        }
        __monitor_exit(z0);
        if(z1) {
            z.access$failConnection(this.e, null);
            return -1L;
        }
        this.e.writePing(false, 1, 0);
        return this.f;
    }
}

