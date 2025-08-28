package t7;

import C1.n;
import java.util.concurrent.Callable;
import kotlin.L;

public final class h implements Callable {
    public final String a;
    public final long b;
    public final int c;
    public final l d;

    public h(l l0, String s, long v, int v1) {
        this.d = l0;
        this.a = s;
        this.b = v;
        this.c = v1;
        super();
    }

    @Override
    public final Object call() {
        Object object0;
        n n0 = this.d.d.acquire();
        n0.bindString(1, this.a);
        n0.bindLong(2, this.b);
        n0.bindLong(3, ((long)this.c));
        try {
            this.d.a.beginTransaction();
            try {
                n0.executeUpdateDelete();
                this.d.a.setTransactionSuccessful();
                object0 = L.INSTANCE;
            }
            catch(Throwable throwable1) {
                this.d.a.endTransaction();
                throw throwable1;
            }
            this.d.a.endTransaction();
        }
        catch(Throwable throwable0) {
            this.d.d.release(n0);
            throw throwable0;
        }
        this.d.d.release(n0);
        return object0;
    }
}

