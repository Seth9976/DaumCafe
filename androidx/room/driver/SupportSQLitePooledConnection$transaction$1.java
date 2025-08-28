package androidx.room.driver;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "androidx.room.driver.SupportSQLitePooledConnection", f = "SupportSQLiteConnectionPool.android.kt", i = {0, 0}, l = {83}, m = "transaction", n = {"this", "db"}, s = {"L$0", "L$1"})
@Metadata(k = 3, mv = {2, 0, 0}, xi = 0x30)
final class SupportSQLitePooledConnection.transaction.1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    Object result;

    public SupportSQLitePooledConnection.transaction.1(f f0, kotlin.coroutines.d d0) {
        f.this = f0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return f.access$transaction(f.this, null, null, this);
    }
}

