package F2;

import D2.m;
import W2.o;
import W2.r;
import W2.t;
import X2.h;
import androidx.core.util.i;

public final class y {
    public final o a;
    public final i b;

    public y() {
        super();
        this.a = new o(1000L);
        this.b = h.threadSafe(10, new w());  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public String getSafeKey(m m0) {
        String s1;
        String s;
        o o0 = this.a;
        __monitor_enter(o0);
        try {
            s = (String)this.a.get(m0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(o0);
            throw throwable0;
        }
        __monitor_exit(o0);
        if(s == null) {
            i i0 = this.b;
            x x0 = (x)r.checkNotNull(i0.acquire());
            try {
                m0.updateDiskCacheKey(x0.b);
                s1 = t.sha256BytesToHex(x0.b.digest());
            }
            catch(Throwable throwable1) {
                i0.release(x0);
                throw throwable1;
            }
            i0.release(x0);
            s = s1;
        }
        o o1 = this.a;
        __monitor_enter(o1);
        try {
            this.a.put(m0, s);
        }
        catch(Throwable throwable2) {
            __monitor_exit(o1);
            throw throwable2;
        }
        __monitor_exit(o1);
        return s;
    }
}

