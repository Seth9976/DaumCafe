package androidx.room;

import U7.p;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;

public abstract class v0 {
    public static final Object deferredTransaction(u0 u00, p p0, d d0) {
        return u00.withTransaction(Transactor.SQLiteTransactionType.DEFERRED, p0, d0);
    }

    public static final Object exclusiveTransaction(u0 u00, p p0, d d0) {
        return u00.withTransaction(Transactor.SQLiteTransactionType.EXCLUSIVE, p0, d0);
    }

    public static final Object execSQL(G g0, String s, d d0) {
        Object object0 = g0.usePrepared(s, new F9.d(21), d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public static final Object immediateTransaction(u0 u00, p p0, d d0) {
        return u00.withTransaction(Transactor.SQLiteTransactionType.IMMEDIATE, p0, d0);
    }
}

