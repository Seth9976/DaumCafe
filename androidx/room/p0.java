package androidx.room;

import E9.f;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.A;
import kotlin.l;
import kotlin.n;

public abstract class p0 {
    private final RoomDatabase database;
    private final AtomicBoolean lock;
    private final l stmt$delegate;

    public p0(RoomDatabase roomDatabase0) {
        A.checkNotNullParameter(roomDatabase0, "database");
        super();
        this.database = roomDatabase0;
        this.lock = new AtomicBoolean(false);
        this.stmt$delegate = n.lazy(new f(this, 14));
    }

    public final C1.n a() {
        String s = this.createQuery();
        return this.database.compileStatement(s);
    }

    public C1.n acquire() {
        this.assertNotMainThread();
        return this.lock.compareAndSet(false, true) ? ((C1.n)this.stmt$delegate.getValue()) : this.a();
    }

    public void assertNotMainThread() {
        this.database.assertNotMainThread();
    }

    public abstract String createQuery();

    public void release(C1.n n0) {
        A.checkNotNullParameter(n0, "statement");
        if(n0 == ((C1.n)this.stmt$delegate.getValue())) {
            this.lock.set(false);
        }
    }
}

