package t7;

import java.util.concurrent.Callable;
import kotlin.L;

public final class f implements Callable {
    public final m a;
    public final l b;

    public f(l l0, m m0) {
        this.b = l0;
        this.a = m0;
        super();
    }

    @Override
    public final Object call() {
        this.b.a.beginTransaction();
        try {
            this.b.b.insert(this.a);
            this.b.a.setTransactionSuccessful();
        }
        catch(Throwable throwable0) {
            this.b.a.endTransaction();
            throw throwable0;
        }
        this.b.a.endTransaction();
        return L.INSTANCE;
    }
}

