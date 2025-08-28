package ee;

import be.a;
import java.io.IOException;
import java.util.List;
import okhttp3.internal.http2.ErrorCode;

public final class s extends a {
    public final z e;
    public final int f;
    public final List g;
    public final boolean h;

    public s(String s, boolean z, z z1, int v, List list0, boolean z2) {
        this.e = z1;
        this.f = v;
        this.g = list0;
        this.h = z2;
        super(s, z);
    }

    @Override  // be.a
    public long runOnce() {
        z z1;
        boolean z = ((P)z.access$getPushObserver$p(this.e)).onHeaders(this.f, this.g, this.h);
        try {
            if(z) {
                this.e.getWriter().rstStream(this.f, ErrorCode.CANCEL);
            }
            if(z || this.h) {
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

