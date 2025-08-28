package androidx.room.driver;

import B1.b;
import U7.l;
import androidx.room.Transactor.SQLiteTransactionType;
import androidx.room.coroutines.ConnectionPool.RollbackException;
import androidx.room.coroutines.p;
import androidx.room.u0;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.r;

public final class f implements p, u0 {
    public final a a;
    public Transactor.SQLiteTransactionType b;

    public f(a a0) {
        A.checkNotNullParameter(a0, "delegate");
        super();
        this.a = a0;
    }

    public final Object a(Transactor.SQLiteTransactionType transactor$SQLiteTransactionType0, U7.p p0, d d0) {
        Object object3;
        Throwable throwable1;
        C1.d d3;
        ConnectionPool.RollbackException connectionPool$RollbackException1;
        f f0;
        Object object2;
        SupportSQLitePooledConnection.transaction.1 supportSQLitePooledConnection$transaction$10;
        if(d0 instanceof SupportSQLitePooledConnection.transaction.1) {
            supportSQLitePooledConnection$transaction$10 = (SupportSQLitePooledConnection.transaction.1)d0;
            int v = supportSQLitePooledConnection$transaction$10.label;
            if((v & 0x80000000) == 0) {
                supportSQLitePooledConnection$transaction$10 = new SupportSQLitePooledConnection.transaction.1(this, d0);
            }
            else {
                supportSQLitePooledConnection$transaction$10.label = v ^ 0x80000000;
            }
        }
        else {
            supportSQLitePooledConnection$transaction$10 = new SupportSQLitePooledConnection.transaction.1(this, d0);
        }
        Object object0 = supportSQLitePooledConnection$transaction$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(supportSQLitePooledConnection$transaction$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                C1.d d1 = this.a.getDb();
                if(!d1.inTransaction()) {
                    this.b = transactor$SQLiteTransactionType0;
                }
                switch(e.$EnumSwitchMapping$0[transactor$SQLiteTransactionType0.ordinal()]) {
                    case 1: {
                        d1.beginTransactionReadOnly();
                        break;
                    }
                    case 2: {
                        d1.beginTransactionNonExclusive();
                        break;
                    }
                    case 3: {
                        d1.beginTransaction();
                        break;
                    }
                    default: {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                try {
                    androidx.room.driver.d d2 = new androidx.room.driver.d(this);
                    supportSQLitePooledConnection$transaction$10.L$0 = this;
                    supportSQLitePooledConnection$transaction$10.L$1 = d1;
                    supportSQLitePooledConnection$transaction$10.label = 1;
                    object2 = p0.invoke(d2, supportSQLitePooledConnection$transaction$10);
                }
                catch(ConnectionPool.RollbackException connectionPool$RollbackException0) {
                    f0 = this;
                    connectionPool$RollbackException1 = connectionPool$RollbackException0;
                    d3 = d1;
                    break;
                }
                catch(Throwable throwable0) {
                    f0 = this;
                    throwable1 = throwable0;
                    d3 = d1;
                    goto label_58;
                }
                if(object2 == object1) {
                    return object1;
                }
                f0 = this;
                object0 = object2;
                d3 = d1;
                goto label_49;
            }
            case 1: {
                d3 = (C1.d)supportSQLitePooledConnection$transaction$10.L$1;
                f0 = (f)supportSQLitePooledConnection$transaction$10.L$0;
                try {
                    r.throwOnFailure(object0);
                label_49:
                    d3.setTransactionSuccessful();
                    goto label_62;
                }
                catch(ConnectionPool.RollbackException connectionPool$RollbackException1) {
                    break;
                }
                catch(Throwable throwable1) {
                    goto label_58;
                }
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        try {
            object3 = connectionPool$RollbackException1.getResult();
        }
        catch(Throwable throwable1) {
            goto label_58;
        }
        d3.endTransaction();
        if(!d3.inTransaction()) {
            f0.b = null;
        }
        return object3;
    label_58:
        d3.endTransaction();
        if(!d3.inTransaction()) {
            f0.b = null;
        }
        throw throwable1;
    label_62:
        d3.endTransaction();
        if(!d3.inTransaction()) {
            f0.b = null;
        }
        return object0;
    }

    public static final Transactor.SQLiteTransactionType access$getCurrentTransactionType$p(f f0) {
        return f0.b;
    }

    public static final Object access$transaction(f f0, Transactor.SQLiteTransactionType transactor$SQLiteTransactionType0, U7.p p0, d d0) {
        return f0.a(transactor$SQLiteTransactionType0, p0, d0);
    }

    public final a getDelegate() {
        return this.a;
    }

    @Override  // androidx.room.coroutines.p
    public b getRawConnection() {
        return this.a;
    }

    @Override  // androidx.room.u0
    public Object inTransaction(d d0) {
        return O7.a.boxBoolean(this.a.getDb().inTransaction());
    }

    @Override  // androidx.room.u0
    public Object usePrepared(String s, l l0, d d0) {
        Object object0;
        androidx.room.driver.l l1 = this.a.prepare(s);
        try {
            object0 = l0.invoke(l1);
        }
        catch(Throwable throwable0) {
            S7.a.closeFinally(l1, throwable0);
            throw throwable0;
        }
        S7.a.closeFinally(l1, null);
        return object0;
    }

    @Override  // androidx.room.u0
    public Object withTransaction(Transactor.SQLiteTransactionType transactor$SQLiteTransactionType0, U7.p p0, d d0) {
        return this.a(transactor$SQLiteTransactionType0, p0, d0);
    }
}

