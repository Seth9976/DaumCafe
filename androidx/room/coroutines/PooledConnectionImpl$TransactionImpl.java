package androidx.room.coroutines;

import B1.b;
import U7.l;
import androidx.room.t0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;

public final class PooledConnectionImpl.TransactionImpl implements p, t0 {
    public final PooledConnectionImpl a;

    public PooledConnectionImpl.TransactionImpl(PooledConnectionImpl pooledConnectionImpl0) {
        this.a = pooledConnectionImpl0;
        super();
    }

    @Override  // androidx.room.coroutines.p
    public b getRawConnection() {
        return this.a.getRawConnection();
    }

    @Override  // androidx.room.t0
    public Object rollback(Object object0, d d0) {
        kotlinx.coroutines.sync.b b0;
        PooledConnectionImpl pooledConnectionImpl1;
        Object object3;
        androidx.room.coroutines.PooledConnectionImpl.TransactionImpl.rollback.1 pooledConnectionImpl$TransactionImpl$rollback$10;
        if(d0 instanceof androidx.room.coroutines.PooledConnectionImpl.TransactionImpl.rollback.1) {
            pooledConnectionImpl$TransactionImpl$rollback$10 = (androidx.room.coroutines.PooledConnectionImpl.TransactionImpl.rollback.1)d0;
            int v = pooledConnectionImpl$TransactionImpl$rollback$10.label;
            if((v & 0x80000000) == 0) {
                pooledConnectionImpl$TransactionImpl$rollback$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    int label;
                    Object result;

                    {
                        PooledConnectionImpl.TransactionImpl.this = pooledConnectionImpl$TransactionImpl0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return PooledConnectionImpl.TransactionImpl.this.rollback(null, this);
                    }
                };
            }
            else {
                pooledConnectionImpl$TransactionImpl$rollback$10.label = v ^ 0x80000000;
            }
        }
        else {
            pooledConnectionImpl$TransactionImpl$rollback$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                Object L$2;
                int label;
                Object result;

                {
                    PooledConnectionImpl.TransactionImpl.this = pooledConnectionImpl$TransactionImpl0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return PooledConnectionImpl.TransactionImpl.this.rollback(null, this);
                }
            };
        }
        Object object1 = pooledConnectionImpl$TransactionImpl$rollback$10.result;
        Object object2 = a.getCOROUTINE_SUSPENDED();
        switch(pooledConnectionImpl$TransactionImpl$rollback$10.label) {
            case 0: {
                r.throwOnFailure(object1);
                PooledConnectionImpl pooledConnectionImpl0 = this.a;
                if(PooledConnectionImpl.access$isRecycled(pooledConnectionImpl0)) {
                    throw androidx.compose.ui.contentcapture.a.x(21, "Connection is recycled");
                }
                f f0 = (f)pooledConnectionImpl$TransactionImpl$rollback$10.getContext().get(f.Key);
                if(f0 == null || f0.getConnectionWrapper() != pooledConnectionImpl0) {
                    throw androidx.compose.ui.contentcapture.a.x(21, "Attempted to use connection on a different coroutine");
                }
                if(PooledConnectionImpl.access$getTransactionStack$p(pooledConnectionImpl0).isEmpty()) {
                    throw new IllegalStateException("Not in a transaction");
                }
                j j0 = pooledConnectionImpl0.getDelegate();
                pooledConnectionImpl$TransactionImpl$rollback$10.L$0 = object0;
                pooledConnectionImpl$TransactionImpl$rollback$10.L$1 = pooledConnectionImpl0;
                pooledConnectionImpl$TransactionImpl$rollback$10.L$2 = j0;
                pooledConnectionImpl$TransactionImpl$rollback$10.label = 1;
                if(j0.lock(null, pooledConnectionImpl$TransactionImpl$rollback$10) == object2) {
                    return object2;
                }
                object3 = object0;
                pooledConnectionImpl1 = pooledConnectionImpl0;
                b0 = j0;
                break;
            }
            case 1: {
                b0 = (kotlinx.coroutines.sync.b)pooledConnectionImpl$TransactionImpl$rollback$10.L$2;
                pooledConnectionImpl1 = (PooledConnectionImpl)pooledConnectionImpl$TransactionImpl$rollback$10.L$1;
                object3 = pooledConnectionImpl$TransactionImpl$rollback$10.L$0;
                r.throwOnFailure(object1);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        try {
            ((n)PooledConnectionImpl.access$getTransactionStack$p(pooledConnectionImpl1).last()).setShouldRollback(true);
        }
        catch(Throwable throwable0) {
            b0.unlock(null);
            throw throwable0;
        }
        b0.unlock(null);
        throw new ConnectionPool.RollbackException(object3);
    }

    @Override  // androidx.room.t0
    public Object usePrepared(String s, l l0, d d0) {
        return this.a.usePrepared(s, l0, d0);
    }

    @Override  // androidx.room.t0
    public Object withNestedTransaction(U7.p p0, d d0) {
        PooledConnectionImpl pooledConnectionImpl0 = this.a;
        if(PooledConnectionImpl.access$isRecycled(pooledConnectionImpl0)) {
            throw androidx.compose.ui.contentcapture.a.x(21, "Connection is recycled");
        }
        f f0 = (f)d0.getContext().get(f.Key);
        if(f0 == null || f0.getConnectionWrapper() != pooledConnectionImpl0) {
            throw androidx.compose.ui.contentcapture.a.x(21, "Attempted to use connection on a different coroutine");
        }
        return PooledConnectionImpl.access$transaction(pooledConnectionImpl0, null, p0, d0);
    }
}

