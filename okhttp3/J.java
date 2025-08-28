package okhttp3;

import okio.e0;
import okio.y;

public final class j extends y {
    public final m b;
    public final k c;

    public j(m m0, k k0, e0 e00) {
        this.b = m0;
        this.c = k0;
        super(e00);
    }

    @Override  // okio.y
    public void close() {
        m m0 = this.b;
        k k0 = this.c;
        __monitor_enter(m0);
        try {
            if(!k0.getDone()) {
                k0.setDone(true);
                m0.setWriteSuccessCount$okhttp(m0.getWriteSuccessCount$okhttp() + 1);
                goto label_10;
            }
            goto label_14;
        }
        catch(Throwable throwable0) {
            __monitor_exit(m0);
            throw throwable0;
        }
    label_10:
        __monitor_exit(m0);
        super.close();
        k.access$getEditor$p(this.c).commit();
        return;
    label_14:
        __monitor_exit(m0);
    }
}

