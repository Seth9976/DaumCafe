package t7;

import C1.n;
import java.util.concurrent.Callable;
import kotlin.L;

public final class g implements Callable {
    public final long a;
    public final l b;

    public g(l l0, long v) {
        this.b = l0;
        this.a = v;
        super();
    }

    @Override
    public final Object call() {
        Object object0;
        n n0 = this.b.c.acquire();
        n0.bindLong(1, this.a);
        try {
            this.b.a.beginTransaction();
            try {
                n0.executeUpdateDelete();
                this.b.a.setTransactionSuccessful();
                object0 = L.INSTANCE;
            }
            catch(Throwable throwable1) {
                this.b.a.endTransaction();
                throw throwable1;
            }
            this.b.a.endTransaction();
        }
        catch(Throwable throwable0) {
            this.b.c.release(n0);
            throw throwable0;
        }
        this.b.c.release(n0);
        return object0;
    }
}

