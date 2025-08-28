package androidx.room.coroutines;

import U7.l;
import android.database.SQLException;
import androidx.room.Transactor.SQLiteTransactionType;
import androidx.room.u0;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.L;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.n0;
import kotlin.collections.v;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.g;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.sync.b;

public final class PooledConnectionImpl implements p, u0 {
    public final j a;
    public final boolean b;
    public final v c;
    public final AtomicBoolean d;

    public PooledConnectionImpl(j j0, boolean z) {
        A.checkNotNullParameter(j0, "delegate");
        super();
        this.a = j0;
        this.b = z;
        this.c = new v();
        this.d = new AtomicBoolean(false);
    }

    public final Object a(Transactor.SQLiteTransactionType transactor$SQLiteTransactionType0, d d0) {
        PooledConnectionImpl pooledConnectionImpl0;
        b b0;
        PooledConnectionImpl.beginTransaction.1 pooledConnectionImpl$beginTransaction$10;
        if(d0 instanceof PooledConnectionImpl.beginTransaction.1) {
            pooledConnectionImpl$beginTransaction$10 = (PooledConnectionImpl.beginTransaction.1)d0;
            int v = pooledConnectionImpl$beginTransaction$10.label;
            if((v & 0x80000000) == 0) {
                pooledConnectionImpl$beginTransaction$10 = new PooledConnectionImpl.beginTransaction.1(this, d0);
            }
            else {
                pooledConnectionImpl$beginTransaction$10.label = v ^ 0x80000000;
            }
        }
        else {
            pooledConnectionImpl$beginTransaction$10 = new PooledConnectionImpl.beginTransaction.1(this, d0);
        }
        Object object0 = pooledConnectionImpl$beginTransaction$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(pooledConnectionImpl$beginTransaction$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                pooledConnectionImpl$beginTransaction$10.L$0 = this;
                pooledConnectionImpl$beginTransaction$10.L$1 = transactor$SQLiteTransactionType0;
                b0 = this.a;
                pooledConnectionImpl$beginTransaction$10.L$2 = b0;
                pooledConnectionImpl$beginTransaction$10.label = 1;
                if(b0.lock(null, pooledConnectionImpl$beginTransaction$10) == object1) {
                    return object1;
                }
                pooledConnectionImpl0 = this;
                break;
            }
            case 1: {
                b b1 = (b)pooledConnectionImpl$beginTransaction$10.L$2;
                Transactor.SQLiteTransactionType transactor$SQLiteTransactionType1 = (Transactor.SQLiteTransactionType)pooledConnectionImpl$beginTransaction$10.L$1;
                pooledConnectionImpl0 = (PooledConnectionImpl)pooledConnectionImpl$beginTransaction$10.L$0;
                r.throwOnFailure(object0);
                b0 = b1;
                transactor$SQLiteTransactionType0 = transactor$SQLiteTransactionType1;
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        try {
            v v1 = pooledConnectionImpl0.c;
            int v2 = pooledConnectionImpl0.c.size();
            j j0 = pooledConnectionImpl0.a;
            if(v1.isEmpty()) {
                switch(o.$EnumSwitchMapping$0[transactor$SQLiteTransactionType0.ordinal()]) {
                    case 1: {
                        B1.a.execSQL(j0, "BEGIN DEFERRED TRANSACTION");
                        break;
                    }
                    case 2: {
                        B1.a.execSQL(j0, "BEGIN IMMEDIATE TRANSACTION");
                        break;
                    }
                    case 3: {
                        B1.a.execSQL(j0, "BEGIN EXCLUSIVE TRANSACTION");
                        break;
                    }
                    default: {
                        throw new NoWhenBranchMatchedException();
                    }
                }
            }
            else {
                B1.a.execSQL(j0, "SAVEPOINT \'" + v2 + '\'');
            }
            v1.addLast(new n(v2, false));
        }
        catch(Throwable throwable0) {
            b0.unlock(null);
            throw throwable0;
        }
        b0.unlock(null);
        return L.INSTANCE;
    }

    public static final Object access$beginTransaction(PooledConnectionImpl pooledConnectionImpl0, Transactor.SQLiteTransactionType transactor$SQLiteTransactionType0, d d0) {
        return pooledConnectionImpl0.a(transactor$SQLiteTransactionType0, d0);
    }

    public static final Object access$endTransaction(PooledConnectionImpl pooledConnectionImpl0, boolean z, d d0) {
        return pooledConnectionImpl0.b(z, d0);
    }

    public static final v access$getTransactionStack$p(PooledConnectionImpl pooledConnectionImpl0) {
        return pooledConnectionImpl0.c;
    }

    public static final boolean access$isRecycled(PooledConnectionImpl pooledConnectionImpl0) {
        return pooledConnectionImpl0.d.get();
    }

    public static final Object access$transaction(PooledConnectionImpl pooledConnectionImpl0, Transactor.SQLiteTransactionType transactor$SQLiteTransactionType0, U7.p p0, d d0) {
        return pooledConnectionImpl0.c(transactor$SQLiteTransactionType0, p0, d0);
    }

    public final Object b(boolean z, d d0) {
        b b0;
        PooledConnectionImpl pooledConnectionImpl0;
        PooledConnectionImpl.endTransaction.1 pooledConnectionImpl$endTransaction$10;
        if(d0 instanceof PooledConnectionImpl.endTransaction.1) {
            pooledConnectionImpl$endTransaction$10 = (PooledConnectionImpl.endTransaction.1)d0;
            int v = pooledConnectionImpl$endTransaction$10.label;
            if((v & 0x80000000) == 0) {
                pooledConnectionImpl$endTransaction$10 = new PooledConnectionImpl.endTransaction.1(this, d0);
            }
            else {
                pooledConnectionImpl$endTransaction$10.label = v ^ 0x80000000;
            }
        }
        else {
            pooledConnectionImpl$endTransaction$10 = new PooledConnectionImpl.endTransaction.1(this, d0);
        }
        Object object0 = pooledConnectionImpl$endTransaction$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(pooledConnectionImpl$endTransaction$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                pooledConnectionImpl$endTransaction$10.L$0 = this;
                j j0 = this.a;
                pooledConnectionImpl$endTransaction$10.L$1 = j0;
                pooledConnectionImpl$endTransaction$10.Z$0 = z;
                pooledConnectionImpl$endTransaction$10.label = 1;
                if(j0.lock(null, pooledConnectionImpl$endTransaction$10) == object1) {
                    return object1;
                }
                pooledConnectionImpl0 = this;
                b0 = j0;
                break;
            }
            case 1: {
                z = pooledConnectionImpl$endTransaction$10.Z$0;
                b0 = (b)pooledConnectionImpl$endTransaction$10.L$1;
                pooledConnectionImpl0 = (PooledConnectionImpl)pooledConnectionImpl$endTransaction$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        try {
            v v1 = pooledConnectionImpl0.c;
            if(pooledConnectionImpl0.c.isEmpty()) {
                throw new IllegalStateException("Not in a transaction");
            }
            n n0 = (n)n0.removeLast(v1);
            j j1 = pooledConnectionImpl0.a;
            if(!z || n0.getShouldRollback()) {
                if(v1.isEmpty()) {
                    B1.a.execSQL(j1, "ROLLBACK TRANSACTION");
                }
                else {
                    B1.a.execSQL(j1, "ROLLBACK TRANSACTION TO SAVEPOINT \'" + n0.getId() + '\'');
                }
            }
            else if(v1.isEmpty()) {
                B1.a.execSQL(j1, "END TRANSACTION");
            }
            else {
                B1.a.execSQL(j1, "RELEASE SAVEPOINT \'" + n0.getId() + '\'');
            }
        }
        catch(Throwable throwable0) {
            b0.unlock(null);
            throw throwable0;
        }
        b0.unlock(null);
        return L.INSTANCE;
    }

    public final Object c(Transactor.SQLiteTransactionType transactor$SQLiteTransactionType0, U7.p p0, d d0) {
        Throwable throwable2;
        Throwable throwable1;
        Object object2;
        PooledConnectionImpl pooledConnectionImpl0;
        int v1;
        PooledConnectionImpl pooledConnectionImpl1;
        PooledConnectionImpl.transaction.1 pooledConnectionImpl$transaction$10;
        if(d0 instanceof PooledConnectionImpl.transaction.1) {
            pooledConnectionImpl$transaction$10 = (PooledConnectionImpl.transaction.1)d0;
            int v = pooledConnectionImpl$transaction$10.label;
            if((v & 0x80000000) == 0) {
                pooledConnectionImpl$transaction$10 = new PooledConnectionImpl.transaction.1(this, d0);
            }
            else {
                pooledConnectionImpl$transaction$10.label = v ^ 0x80000000;
            }
        }
        else {
            pooledConnectionImpl$transaction$10 = new PooledConnectionImpl.transaction.1(this, d0);
        }
        Object object0 = pooledConnectionImpl$transaction$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        boolean z = false;
        Throwable throwable0 = null;
        switch(pooledConnectionImpl$transaction$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                if(transactor$SQLiteTransactionType0 == null) {
                    transactor$SQLiteTransactionType0 = Transactor.SQLiteTransactionType.DEFERRED;
                }
                pooledConnectionImpl$transaction$10.L$0 = this;
                pooledConnectionImpl$transaction$10.L$1 = p0;
                pooledConnectionImpl$transaction$10.label = 1;
                if(this.a(transactor$SQLiteTransactionType0, pooledConnectionImpl$transaction$10) == object1) {
                    return object1;
                }
                pooledConnectionImpl1 = this;
                break;
            }
            case 1: {
                p0 = (U7.p)pooledConnectionImpl$transaction$10.L$1;
                pooledConnectionImpl1 = (PooledConnectionImpl)pooledConnectionImpl$transaction$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            case 2: {
                v1 = pooledConnectionImpl$transaction$10.I$0;
                pooledConnectionImpl0 = (PooledConnectionImpl)pooledConnectionImpl$transaction$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    goto label_86;
                }
                catch(Throwable throwable3) {
                    goto label_56;
                }
            }
            case 3: {
                Object object3 = pooledConnectionImpl$transaction$10.L$0;
                r.throwOnFailure(object0);
                return object3;
            }
            case 4: {
                object2 = pooledConnectionImpl$transaction$10.L$0;
                r.throwOnFailure(object0);
                return object2;
            }
            case 5: {
                throwable1 = (Throwable)pooledConnectionImpl$transaction$10.L$1;
                throwable2 = (Throwable)pooledConnectionImpl$transaction$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    throw throwable1;
                }
                catch(SQLException sQLException0) {
                    goto label_76;
                }
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        try {
            PooledConnectionImpl.TransactionImpl pooledConnectionImpl$TransactionImpl0 = new PooledConnectionImpl.TransactionImpl(pooledConnectionImpl1);
            pooledConnectionImpl$transaction$10.L$0 = pooledConnectionImpl1;
            pooledConnectionImpl$transaction$10.L$1 = null;
            pooledConnectionImpl$transaction$10.I$0 = 1;
            pooledConnectionImpl$transaction$10.label = 2;
            object0 = p0.invoke(pooledConnectionImpl$TransactionImpl0, pooledConnectionImpl$transaction$10);
            goto label_82;
        }
        catch(Throwable throwable4) {
            pooledConnectionImpl0 = pooledConnectionImpl1;
            throwable3 = throwable4;
        }
        try {
        label_56:
            if(!(throwable3 instanceof ConnectionPool.RollbackException)) {
                throw throwable3;
            }
            object2 = ((ConnectionPool.RollbackException)throwable3).getResult();
        }
        catch(Throwable throwable1) {
            goto label_69;
        }
        pooledConnectionImpl$transaction$10.L$0 = object2;
        pooledConnectionImpl$transaction$10.L$1 = null;
        pooledConnectionImpl$transaction$10.label = 4;
        return pooledConnectionImpl0.b(false, pooledConnectionImpl$transaction$10) == object1 ? object1 : object2;
        try {
            throw throwable3;
        }
        catch(Throwable throwable5) {
            throwable0 = throwable3;
            throwable1 = throwable5;
        }
        try {
        label_69:
            pooledConnectionImpl$transaction$10.L$0 = throwable0;
            pooledConnectionImpl$transaction$10.L$1 = throwable1;
            pooledConnectionImpl$transaction$10.label = 5;
            if(pooledConnectionImpl0.b(false, pooledConnectionImpl$transaction$10) != object1) {
                throw throwable1;
            }
            return object1;
        }
        catch(SQLException sQLException0) {
            throwable2 = throwable0;
        }
    label_76:
        if(throwable2 == null) {
            throw sQLException0;
        }
        else {
            g.addSuppressed(throwable2, sQLException0);
        }
        throw throwable1;
    label_82:
        if(object0 == object1) {
            return object1;
        }
        pooledConnectionImpl0 = pooledConnectionImpl1;
        v1 = 1;
    label_86:
        if(v1 != 0) {
            z = true;
        }
        pooledConnectionImpl$transaction$10.L$0 = object0;
        pooledConnectionImpl$transaction$10.label = 3;
        return pooledConnectionImpl0.b(z, pooledConnectionImpl$transaction$10) == object1 ? object1 : object0;
    }

    public final j getDelegate() {
        return this.a;
    }

    @Override  // androidx.room.coroutines.p
    public B1.b getRawConnection() {
        return this.a;
    }

    @Override  // androidx.room.u0
    public Object inTransaction(d d0) {
        if(PooledConnectionImpl.access$isRecycled(this)) {
            throw androidx.compose.ui.contentcapture.a.x(21, "Connection is recycled");
        }
        f f0 = (f)d0.getContext().get(f.Key);
        if(f0 == null || f0.getConnectionWrapper() != this) {
            throw androidx.compose.ui.contentcapture.a.x(21, "Attempted to use connection on a different coroutine");
        }
        return O7.a.boxBoolean(!this.c.isEmpty());
    }

    public final boolean isReadOnly() {
        return this.b;
    }

    public final void markRecycled() {
        if(this.d.compareAndSet(false, true)) {
            try {
                B1.a.execSQL(this.a, "ROLLBACK TRANSACTION");
            }
            catch(SQLException unused_ex) {
            }
        }
    }

    @Override  // androidx.room.u0
    public Object usePrepared(String s, l l0, d d0) {
        Object object2;
        PooledConnectionImpl pooledConnectionImpl0;
        b b0;
        androidx.room.coroutines.PooledConnectionImpl.usePrepared.1 pooledConnectionImpl$usePrepared$10;
        if(d0 instanceof androidx.room.coroutines.PooledConnectionImpl.usePrepared.1) {
            pooledConnectionImpl$usePrepared$10 = (androidx.room.coroutines.PooledConnectionImpl.usePrepared.1)d0;
            int v = pooledConnectionImpl$usePrepared$10.label;
            if((v & 0x80000000) == 0) {
                pooledConnectionImpl$usePrepared$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    Object result;

                    {
                        PooledConnectionImpl.this = pooledConnectionImpl0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return PooledConnectionImpl.this.usePrepared(null, null, this);
                    }
                };
            }
            else {
                pooledConnectionImpl$usePrepared$10.label = v ^ 0x80000000;
            }
        }
        else {
            pooledConnectionImpl$usePrepared$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                int label;
                Object result;

                {
                    PooledConnectionImpl.this = pooledConnectionImpl0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return PooledConnectionImpl.this.usePrepared(null, null, this);
                }
            };
        }
        Object object0 = pooledConnectionImpl$usePrepared$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(pooledConnectionImpl$usePrepared$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                if(PooledConnectionImpl.access$isRecycled(this)) {
                    throw androidx.compose.ui.contentcapture.a.x(21, "Connection is recycled");
                }
                f f0 = (f)pooledConnectionImpl$usePrepared$10.getContext().get(f.Key);
                if(f0 == null || f0.getConnectionWrapper() != this) {
                    throw androidx.compose.ui.contentcapture.a.x(21, "Attempted to use connection on a different coroutine");
                }
                pooledConnectionImpl$usePrepared$10.L$0 = this;
                pooledConnectionImpl$usePrepared$10.L$1 = s;
                pooledConnectionImpl$usePrepared$10.L$2 = l0;
                b0 = this.a;
                pooledConnectionImpl$usePrepared$10.L$3 = b0;
                pooledConnectionImpl$usePrepared$10.label = 1;
                if(b0.lock(null, pooledConnectionImpl$usePrepared$10) == object1) {
                    return object1;
                }
                pooledConnectionImpl0 = this;
                break;
            }
            case 1: {
                b b1 = (b)pooledConnectionImpl$usePrepared$10.L$3;
                l0 = (l)pooledConnectionImpl$usePrepared$10.L$2;
                String s1 = (String)pooledConnectionImpl$usePrepared$10.L$1;
                pooledConnectionImpl0 = (PooledConnectionImpl)pooledConnectionImpl$usePrepared$10.L$0;
                r.throwOnFailure(object0);
                b0 = b1;
                s = s1;
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        try {
            m m0 = new m(pooledConnectionImpl0, pooledConnectionImpl0.a.prepare(s));
            try {
                object2 = l0.invoke(m0);
            }
            catch(Throwable throwable1) {
                S7.a.closeFinally(m0, throwable1);
                throw throwable1;
            }
            S7.a.closeFinally(m0, null);
        }
        catch(Throwable throwable0) {
            b0.unlock(null);
            throw throwable0;
        }
        b0.unlock(null);
        return object2;
    }

    @Override  // androidx.room.u0
    public Object withTransaction(Transactor.SQLiteTransactionType transactor$SQLiteTransactionType0, U7.p p0, d d0) {
        if(PooledConnectionImpl.access$isRecycled(this)) {
            throw androidx.compose.ui.contentcapture.a.x(21, "Connection is recycled");
        }
        f f0 = (f)d0.getContext().get(f.Key);
        if(f0 == null || f0.getConnectionWrapper() != this) {
            throw androidx.compose.ui.contentcapture.a.x(21, "Attempted to use connection on a different coroutine");
        }
        return this.c(transactor$SQLiteTransactionType0, p0, d0);
    }
}

