package androidx.room.coroutines;

import U7.l;
import androidx.room.Transactor.SQLiteTransactionType;
import androidx.room.t0;

public final class b implements p, t0 {
    public final d a;

    public b(d d0) {
        this.a = d0;
        super();
    }

    @Override  // androidx.room.coroutines.p
    public B1.b getRawConnection() {
        return this.a.getRawConnection();
    }

    @Override  // androidx.room.t0
    public Object rollback(Object object0, kotlin.coroutines.d d0) {
        throw new ConnectionPool.RollbackException(object0);
    }

    @Override  // androidx.room.t0
    public Object usePrepared(String s, l l0, kotlin.coroutines.d d0) {
        return this.a.usePrepared(s, l0, d0);
    }

    @Override  // androidx.room.t0
    public Object withNestedTransaction(U7.p p0, kotlin.coroutines.d d0) {
        d d1 = this.a;
        Transactor.SQLiteTransactionType transactor$SQLiteTransactionType0 = d.access$getCurrentTransactionType$p(d1);
        if(transactor$SQLiteTransactionType0 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        return d.access$transaction(d1, transactor$SQLiteTransactionType0, p0, d0);
    }
}

