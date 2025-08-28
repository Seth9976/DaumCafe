package ee;

import be.a;
import java.io.IOException;
import okhttp3.internal.http2.ErrorCode;
import okio.l;

public final class r extends a {
    public final z e;
    public final int f;
    public final l g;
    public final int h;
    public final boolean i;

    public r(String s, boolean z, z z1, int v, l l0, int v1, boolean z2) {
        this.e = z1;
        this.f = v;
        this.g = l0;
        this.h = v1;
        this.i = z2;
        super(s, z);
    }

    @Override  // be.a
    public long runOnce() {
        z z1;
        try {
            boolean z = ((P)z.access$getPushObserver$p(this.e)).onData(this.f, this.g, this.h, this.i);
            if(z) {
                this.e.getWriter().rstStream(this.f, ErrorCode.CANCEL);
            }
            if(z || this.i) {
                z1 = this.e;
                __monitor_enter(z1);
                goto label_6;
            }
        }
        catch(IOException unused_ex) {
        }
        return -1L;
        try {
        label_6:
            z.access$getCurrentPushRequests$p(this.e).remove(this.f);
            goto label_11;
        }
        catch(Throwable throwable0) {
            try {
                __monitor_exit(z1);
                throw throwable0;
            label_11:
                __monitor_exit(z1);
                return -1L;
            }
            catch(IOException unused_ex) {
            }
            return -1L;
        }
    }
}

