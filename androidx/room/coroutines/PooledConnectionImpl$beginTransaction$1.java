package androidx.room.coroutines;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "androidx.room.coroutines.PooledConnectionImpl", f = "ConnectionPoolImpl.kt", i = {0, 0, 0}, l = {562}, m = "beginTransaction", n = {"this", "type", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$2"})
@Metadata(k = 3, mv = {2, 0, 0}, xi = 0x30)
final class PooledConnectionImpl.beginTransaction.1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    Object result;

    public PooledConnectionImpl.beginTransaction.1(PooledConnectionImpl pooledConnectionImpl0, kotlin.coroutines.d d0) {
        PooledConnectionImpl.this = pooledConnectionImpl0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return PooledConnectionImpl.access$beginTransaction(PooledConnectionImpl.this, null, this);
    }
}

