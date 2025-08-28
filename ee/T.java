package ee;

import be.a;
import java.io.IOException;
import java.util.List;
import okhttp3.internal.http2.ErrorCode;

public final class t extends a {
    public final z e;
    public final int f;
    public final List g;

    public t(String s, boolean z, z z1, int v, List list0) {
        this.e = z1;
        this.f = v;
        this.g = list0;
        super(s, z);
    }

    @Override  // be.a
    public long runOnce() {
        if(((P)z.access$getPushObserver$p(this.e)).onRequest(this.f, this.g)) {
            try {
                this.e.getWriter().rstStream(this.f, ErrorCode.CANCEL);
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
            catch(IOException unused_ex) {
            }
        }
        return -1L;
    }
}

