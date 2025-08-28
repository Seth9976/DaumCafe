package androidx.room.coroutines;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "androidx.room.coroutines.PooledConnectionImpl", f = "ConnectionPoolImpl.kt", i = {0, 0, 1, 1, 4}, l = {395, 0x18F, 412, 412, 412}, m = "transaction", n = {"this", "block", "this", "success", "exception"}, s = {"L$0", "L$1", "L$0", "I$0", "L$0"})
@Metadata(k = 3, mv = {2, 0, 0}, xi = 0x30)
final class PooledConnectionImpl.transaction.1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    Object result;

    public PooledConnectionImpl.transaction.1(PooledConnectionImpl pooledConnectionImpl0, kotlin.coroutines.d d0) {
        PooledConnectionImpl.this = pooledConnectionImpl0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return PooledConnectionImpl.access$transaction(PooledConnectionImpl.this, null, null, this);
    }
}

