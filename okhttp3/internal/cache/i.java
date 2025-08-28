package okhttp3.internal.cache;

import okio.g0;
import okio.z;

public final class i extends z {
    public boolean c;
    public final n d;
    public final j e;

    public i(g0 g00, n n0, j j0) {
        this.d = n0;
        this.e = j0;
        super(g00);
    }

    @Override  // okio.z
    public void close() {
        super.close();
        if(!this.c) {
            this.c = true;
            n n0 = this.d;
            j j0 = this.e;
            __monitor_enter(n0);
            try {
                j0.setLockingSourceCount$okhttp(j0.getLockingSourceCount$okhttp() - 1);
                if(j0.getLockingSourceCount$okhttp() == 0 && j0.getZombie$okhttp()) {
                    n0.removeEntry$okhttp(j0);
                }
            }
            catch(Throwable throwable0) {
                __monitor_exit(n0);
                throw throwable0;
            }
            __monitor_exit(n0);
        }
    }
}

