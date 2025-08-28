package androidx.room.coroutines;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "androidx.room.coroutines.AndroidSQLiteDriverPooledConnection", f = "AndroidSQLiteDriverConnectionPool.android.kt", i = {0, 0}, l = {87}, m = "transaction", n = {"this", "db"}, s = {"L$0", "L$1"})
@Metadata(k = 3, mv = {2, 0, 0}, xi = 0x30)
final class AndroidSQLiteDriverPooledConnection.transaction.1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    Object result;

    public AndroidSQLiteDriverPooledConnection.transaction.1(androidx.room.coroutines.d d0, kotlin.coroutines.d d1) {
        androidx.room.coroutines.d.this = d0;
        super(d1);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return androidx.room.coroutines.d.access$transaction(androidx.room.coroutines.d.this, null, null, this);
    }
}

