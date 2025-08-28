package androidx.room;

import U7.l;
import U7.p;
import kotlin.coroutines.d;

public interface u0 extends G {
    Object inTransaction(d arg1);

    @Override  // androidx.room.G
    Object usePrepared(String arg1, l arg2, d arg3);

    Object withTransaction(Transactor.SQLiteTransactionType arg1, p arg2, d arg3);
}

