package androidx.room.driver;

import B1.b;
import U7.l;
import androidx.room.Transactor.SQLiteTransactionType;
import androidx.room.coroutines.ConnectionPool.RollbackException;
import androidx.room.coroutines.p;
import androidx.room.t0;

public final class d implements p, t0 {
    public final f a;

    public d(f f0) {
        this.a = f0;
        super();
    }

    @Override  // androidx.room.coroutines.p
    public b getRawConnection() {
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
        f f0 = this.a;
        Transactor.SQLiteTransactionType transactor$SQLiteTransactionType0 = f.access$getCurrentTransactionType$p(f0);
        if(transactor$SQLiteTransactionType0 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        return f.access$transaction(f0, transactor$SQLiteTransactionType0, p0, d0);
    }
}

