package androidx.room.coroutines;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "androidx.room.coroutines.PooledConnectionImpl", f = "ConnectionPoolImpl.kt", i = {0, 0, 0}, l = {562}, m = "endTransaction", n = {"this", "$this$withLock_u24default$iv", "success"}, s = {"L$0", "L$1", "Z$0"})
@Metadata(k = 3, mv = {2, 0, 0}, xi = 0x30)
final class PooledConnectionImpl.endTransaction.1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    boolean Z$0;
    int label;
    Object result;

    public PooledConnectionImpl.endTransaction.1(PooledConnectionImpl pooledConnectionImpl0, kotlin.coroutines.d d0) {
        PooledConnectionImpl.this = pooledConnectionImpl0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return PooledConnectionImpl.access$endTransaction(PooledConnectionImpl.this, false, this);
    }
}

