package androidx.room.coroutines;

import D1.a;
import U7.l;
import android.database.sqlite.SQLiteDatabase;
import androidx.room.Transactor.SQLiteTransactionType;
import androidx.room.u0;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import kotlin.r;

public final class d implements p, u0 {
    public final a a;
    public Transactor.SQLiteTransactionType b;

    public d(a a0) {
        A.checkNotNullParameter(a0, "delegate");
        super();
        this.a = a0;
    }

    public final Object a(Transactor.SQLiteTransactionType transactor$SQLiteTransactionType0, U7.p p0, kotlin.coroutines.d d0) {
        Object object3;
        Throwable throwable1;
        SQLiteDatabase sQLiteDatabase1;
        ConnectionPool.RollbackException connectionPool$RollbackException1;
        d d1;
        Object object2;
        AndroidSQLiteDriverPooledConnection.transaction.1 androidSQLiteDriverPooledConnection$transaction$10;
        if(d0 instanceof AndroidSQLiteDriverPooledConnection.transaction.1) {
            androidSQLiteDriverPooledConnection$transaction$10 = (AndroidSQLiteDriverPooledConnection.transaction.1)d0;
            int v = androidSQLiteDriverPooledConnection$transaction$10.label;
            if((v & 0x80000000) == 0) {
                androidSQLiteDriverPooledConnection$transaction$10 = new AndroidSQLiteDriverPooledConnection.transaction.1(this, d0);
            }
            else {
                androidSQLiteDriverPooledConnection$transaction$10.label = v ^ 0x80000000;
            }
        }
        else {
            androidSQLiteDriverPooledConnection$transaction$10 = new AndroidSQLiteDriverPooledConnection.transaction.1(this, d0);
        }
        Object object0 = androidSQLiteDriverPooledConnection$transaction$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(androidSQLiteDriverPooledConnection$transaction$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                SQLiteDatabase sQLiteDatabase0 = this.a.getDb();
                if(!sQLiteDatabase0.inTransaction()) {
                    this.b = transactor$SQLiteTransactionType0;
                }
                switch(c.$EnumSwitchMapping$0[transactor$SQLiteTransactionType0.ordinal()]) {
                    case 1: {
                        sQLiteDatabase0.beginTransactionNonExclusive();
                        break;
                    }
                    case 2: {
                        sQLiteDatabase0.beginTransactionNonExclusive();
                        break;
                    }
                    case 3: {
                        sQLiteDatabase0.beginTransaction();
                        break;
                    }
                    default: {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                try {
                    b b0 = new b(this);
                    androidSQLiteDriverPooledConnection$transaction$10.L$0 = this;
                    androidSQLiteDriverPooledConnection$transaction$10.L$1 = sQLiteDatabase0;
                    androidSQLiteDriverPooledConnection$transaction$10.label = 1;
                    object2 = p0.invoke(b0, androidSQLiteDriverPooledConnection$transaction$10);
                }
                catch(ConnectionPool.RollbackException connectionPool$RollbackException0) {
                    d1 = this;
                    connectionPool$RollbackException1 = connectionPool$RollbackException0;
                    sQLiteDatabase1 = sQLiteDatabase0;
                    break;
                }
                catch(Throwable throwable0) {
                    d1 = this;
                    throwable1 = throwable0;
                    sQLiteDatabase1 = sQLiteDatabase0;
                    goto label_58;
                }
                if(object2 == object1) {
                    return object1;
                }
                d1 = this;
                object0 = object2;
                sQLiteDatabase1 = sQLiteDatabase0;
                goto label_49;
            }
            case 1: {
                sQLiteDatabase1 = (SQLiteDatabase)androidSQLiteDriverPooledConnection$transaction$10.L$1;
                d1 = (d)androidSQLiteDriverPooledConnection$transaction$10.L$0;
                try {
                    r.throwOnFailure(object0);
                label_49:
                    sQLiteDatabase1.setTransactionSuccessful();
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
        sQLiteDatabase1.endTransaction();
        if(!sQLiteDatabase1.inTransaction()) {
            d1.b = null;
        }
        return object3;
    label_58:
        sQLiteDatabase1.endTransaction();
        if(!sQLiteDatabase1.inTransaction()) {
            d1.b = null;
        }
        throw throwable1;
    label_62:
        sQLiteDatabase1.endTransaction();
        if(!sQLiteDatabase1.inTransaction()) {
            d1.b = null;
        }
        return object0;
    }

    public static final Transactor.SQLiteTransactionType access$getCurrentTransactionType$p(d d0) {
        return d0.b;
    }

    public static final Object access$transaction(d d0, Transactor.SQLiteTransactionType transactor$SQLiteTransactionType0, U7.p p0, kotlin.coroutines.d d1) {
        return d0.a(transactor$SQLiteTransactionType0, p0, d1);
    }

    public final a getDelegate() {
        return this.a;
    }

    @Override  // androidx.room.coroutines.p
    public B1.b getRawConnection() {
        return this.a;
    }

    @Override  // androidx.room.u0
    public Object inTransaction(kotlin.coroutines.d d0) {
        return O7.a.boxBoolean(this.a.getDb().inTransaction());
    }

    @Override  // androidx.room.u0
    public Object usePrepared(String s, l l0, kotlin.coroutines.d d0) {
        Object object0;
        B1.d d1 = this.a.prepare(s);
        try {
            object0 = l0.invoke(d1);
        }
        catch(Throwable throwable0) {
            S7.a.closeFinally(d1, throwable0);
            throw throwable0;
        }
        S7.a.closeFinally(d1, null);
        return object0;
    }

    @Override  // androidx.room.u0
    public Object withTransaction(Transactor.SQLiteTransactionType transactor$SQLiteTransactionType0, U7.p p0, kotlin.coroutines.d d0) {
        return this.a(transactor$SQLiteTransactionType0, p0, d0);
    }
}

