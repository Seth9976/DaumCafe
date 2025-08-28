package ee;

import be.a;
import okhttp3.internal.http2.ErrorCode;

public final class u extends a {
    public final z e;
    public final int f;
    public final ErrorCode g;

    public u(String s, boolean z, z z1, int v, ErrorCode errorCode0) {
        this.e = z1;
        this.f = v;
        this.g = errorCode0;
        super(s, z);
    }

    @Override  // be.a
    public long runOnce() {
        ((P)z.access$getPushObserver$p(this.e)).onReset(this.f, this.g);
        z z0 = this.e;
        __monitor_enter(z0);
        try {
            z.access$getCurrentPushRequests$p(this.e).remove(this.f);
        }
        catch(Throwable throwable0) {
            __monitor_exit(z0);
            throw throwable0;
        }
        __monitor_exit(z0);
        return -1L;
    }
}

