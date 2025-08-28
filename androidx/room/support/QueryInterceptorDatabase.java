package androidx.room.support;

import C1.d;
import C1.m;
import C1.n;
import U7.p;
import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteTransactionListener;
import android.os.CancellationSignal;
import androidx.room.Y;
import java.util.List;
import java.util.Locale;
import kotlin.L;
import kotlin.collections.b0;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.l;

public final class QueryInterceptorDatabase implements d {
    public final d b;
    public final V c;

    public QueryInterceptorDatabase(d d0, V v0, Y y0) {
        A.checkNotNullParameter(d0, "delegate");
        A.checkNotNullParameter(v0, "queryCallbackScope");
        A.checkNotNullParameter(y0, "queryCallback");
        super();
        this.b = d0;
        this.c = v0;
    }

    public static final Y access$getQueryCallback$p(QueryInterceptorDatabase queryInterceptorDatabase0) {
        queryInterceptorDatabase0.getClass();
        return null;
    }

    @Override  // C1.d
    public void beginTransaction() {
        androidx.room.support.QueryInterceptorDatabase.beginTransaction.1 queryInterceptorDatabase$beginTransaction$10 = new p(null) {
            int label;

            {
                QueryInterceptorDatabase.this = queryInterceptorDatabase0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new androidx.room.support.QueryInterceptorDatabase.beginTransaction.1(QueryInterceptorDatabase.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((androidx.room.support.QueryInterceptorDatabase.beginTransaction.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                QueryInterceptorDatabase.access$getQueryCallback$p(QueryInterceptorDatabase.this);
                throw null;
            }
        };
        l.launch$default(this.c, null, null, queryInterceptorDatabase$beginTransaction$10, 3, null);
        this.b.beginTransaction();
    }

    @Override  // C1.d
    public void beginTransactionNonExclusive() {
        androidx.room.support.QueryInterceptorDatabase.beginTransactionNonExclusive.1 queryInterceptorDatabase$beginTransactionNonExclusive$10 = new p(null) {
            int label;

            {
                QueryInterceptorDatabase.this = queryInterceptorDatabase0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new androidx.room.support.QueryInterceptorDatabase.beginTransactionNonExclusive.1(QueryInterceptorDatabase.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((androidx.room.support.QueryInterceptorDatabase.beginTransactionNonExclusive.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                QueryInterceptorDatabase.access$getQueryCallback$p(QueryInterceptorDatabase.this);
                throw null;
            }
        };
        l.launch$default(this.c, null, null, queryInterceptorDatabase$beginTransactionNonExclusive$10, 3, null);
        this.b.beginTransactionNonExclusive();
    }

    @Override  // C1.d
    public void beginTransactionReadOnly() {
        this.b.beginTransactionReadOnly();
    }

    @Override  // C1.d
    public void beginTransactionWithListener(SQLiteTransactionListener sQLiteTransactionListener0) {
        A.checkNotNullParameter(sQLiteTransactionListener0, "transactionListener");
        androidx.room.support.QueryInterceptorDatabase.beginTransactionWithListener.1 queryInterceptorDatabase$beginTransactionWithListener$10 = new p(null) {
            int label;

            {
                QueryInterceptorDatabase.this = queryInterceptorDatabase0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new androidx.room.support.QueryInterceptorDatabase.beginTransactionWithListener.1(QueryInterceptorDatabase.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((androidx.room.support.QueryInterceptorDatabase.beginTransactionWithListener.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                QueryInterceptorDatabase.access$getQueryCallback$p(QueryInterceptorDatabase.this);
                throw null;
            }
        };
        l.launch$default(this.c, null, null, queryInterceptorDatabase$beginTransactionWithListener$10, 3, null);
        this.b.beginTransactionWithListener(sQLiteTransactionListener0);
    }

    @Override  // C1.d
    public void beginTransactionWithListenerNonExclusive(SQLiteTransactionListener sQLiteTransactionListener0) {
        A.checkNotNullParameter(sQLiteTransactionListener0, "transactionListener");
        androidx.room.support.QueryInterceptorDatabase.beginTransactionWithListenerNonExclusive.1 queryInterceptorDatabase$beginTransactionWithListenerNonExclusive$10 = new p(null) {
            int label;

            {
                QueryInterceptorDatabase.this = queryInterceptorDatabase0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new androidx.room.support.QueryInterceptorDatabase.beginTransactionWithListenerNonExclusive.1(QueryInterceptorDatabase.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((androidx.room.support.QueryInterceptorDatabase.beginTransactionWithListenerNonExclusive.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                QueryInterceptorDatabase.access$getQueryCallback$p(QueryInterceptorDatabase.this);
                throw null;
            }
        };
        l.launch$default(this.c, null, null, queryInterceptorDatabase$beginTransactionWithListenerNonExclusive$10, 3, null);
        this.b.beginTransactionWithListenerNonExclusive(sQLiteTransactionListener0);
    }

    @Override  // C1.d
    public void beginTransactionWithListenerReadOnly(SQLiteTransactionListener sQLiteTransactionListener0) {
        A.checkNotNullParameter(sQLiteTransactionListener0, "transactionListener");
        this.b.beginTransactionWithListenerReadOnly(sQLiteTransactionListener0);
    }

    @Override
    public void close() {
        this.b.close();
    }

    @Override  // C1.d
    public n compileStatement(String s) {
        A.checkNotNullParameter(s, "sql");
        return new QueryInterceptorStatement(this.b.compileStatement(s), s, this.c, null);
    }

    @Override  // C1.d
    public int delete(String s, String s1, Object[] arr_object) {
        A.checkNotNullParameter(s, "table");
        return this.b.delete(s, s1, arr_object);
    }

    @Override  // C1.d
    public void disableWriteAheadLogging() {
        this.b.disableWriteAheadLogging();
    }

    @Override  // C1.d
    public boolean enableWriteAheadLogging() {
        return this.b.enableWriteAheadLogging();
    }

    @Override  // C1.d
    public void endTransaction() {
        androidx.room.support.QueryInterceptorDatabase.endTransaction.1 queryInterceptorDatabase$endTransaction$10 = new p(null) {
            int label;

            {
                QueryInterceptorDatabase.this = queryInterceptorDatabase0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new androidx.room.support.QueryInterceptorDatabase.endTransaction.1(QueryInterceptorDatabase.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((androidx.room.support.QueryInterceptorDatabase.endTransaction.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                QueryInterceptorDatabase.access$getQueryCallback$p(QueryInterceptorDatabase.this);
                throw null;
            }
        };
        l.launch$default(this.c, null, null, queryInterceptorDatabase$endTransaction$10, 3, null);
        this.b.endTransaction();
    }

    @Override  // C1.d
    public void execPerConnectionSQL(String s, @SuppressLint({"ArrayReturn"}) Object[] arr_object) {
        A.checkNotNullParameter(s, "sql");
        this.b.execPerConnectionSQL(s, arr_object);
    }

    @Override  // C1.d
    public void execSQL(String s) {
        A.checkNotNullParameter(s, "sql");
        androidx.room.support.QueryInterceptorDatabase.execSQL.1 queryInterceptorDatabase$execSQL$10 = new p(s, null) {
            final String $sql;
            int label;

            {
                QueryInterceptorDatabase.this = queryInterceptorDatabase0;
                this.$sql = s;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new androidx.room.support.QueryInterceptorDatabase.execSQL.1(QueryInterceptorDatabase.this, this.$sql, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((androidx.room.support.QueryInterceptorDatabase.execSQL.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                QueryInterceptorDatabase.access$getQueryCallback$p(QueryInterceptorDatabase.this);
                throw null;
            }
        };
        l.launch$default(this.c, null, null, queryInterceptorDatabase$execSQL$10, 3, null);
        this.b.execSQL(s);
    }

    @Override  // C1.d
    public void execSQL(String s, Object[] arr_object) {
        A.checkNotNullParameter(s, "sql");
        A.checkNotNullParameter(arr_object, "bindArgs");
        androidx.room.support.QueryInterceptorDatabase.execSQL.2 queryInterceptorDatabase$execSQL$20 = new p(s, b0.toList(arr_object), null) {
            final List $argsCopy;
            final String $sql;
            int label;

            {
                QueryInterceptorDatabase.this = queryInterceptorDatabase0;
                this.$sql = s;
                this.$argsCopy = list0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new androidx.room.support.QueryInterceptorDatabase.execSQL.2(QueryInterceptorDatabase.this, this.$sql, this.$argsCopy, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((androidx.room.support.QueryInterceptorDatabase.execSQL.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                QueryInterceptorDatabase.access$getQueryCallback$p(QueryInterceptorDatabase.this);
                throw null;
            }
        };
        l.launch$default(this.c, null, null, queryInterceptorDatabase$execSQL$20, 3, null);
        this.b.execSQL(s, arr_object);
    }

    @Override  // C1.d
    public List getAttachedDbs() {
        return this.b.getAttachedDbs();
    }

    @Override  // C1.d
    public long getMaximumSize() {
        return this.b.getMaximumSize();
    }

    @Override  // C1.d
    public long getPageSize() {
        return this.b.getPageSize();
    }

    @Override  // C1.d
    public String getPath() {
        return this.b.getPath();
    }

    @Override  // C1.d
    public int getVersion() {
        return this.b.getVersion();
    }

    @Override  // C1.d
    public boolean inTransaction() {
        return this.b.inTransaction();
    }

    @Override  // C1.d
    public long insert(String s, int v, ContentValues contentValues0) {
        A.checkNotNullParameter(s, "table");
        A.checkNotNullParameter(contentValues0, "values");
        return this.b.insert(s, v, contentValues0);
    }

    @Override  // C1.d
    public boolean isDatabaseIntegrityOk() {
        return this.b.isDatabaseIntegrityOk();
    }

    @Override  // C1.d
    public boolean isDbLockedByCurrentThread() {
        return this.b.isDbLockedByCurrentThread();
    }

    @Override  // C1.d
    public boolean isExecPerConnectionSQLSupported() {
        return this.b.isExecPerConnectionSQLSupported();
    }

    @Override  // C1.d
    public boolean isOpen() {
        return this.b.isOpen();
    }

    @Override  // C1.d
    public boolean isReadOnly() {
        return this.b.isReadOnly();
    }

    @Override  // C1.d
    public boolean isWriteAheadLoggingEnabled() {
        return this.b.isWriteAheadLoggingEnabled();
    }

    @Override  // C1.d
    public boolean needUpgrade(int v) {
        return this.b.needUpgrade(v);
    }

    @Override  // C1.d
    public Cursor query(m m0) {
        A.checkNotNullParameter(m0, "query");
        o o0 = new o();
        m0.bindTo(o0);
        androidx.room.support.QueryInterceptorDatabase.query.3 queryInterceptorDatabase$query$30 = new p(m0, o0, null) {
            final m $query;
            final o $queryInterceptorProgram;
            int label;

            {
                QueryInterceptorDatabase.this = queryInterceptorDatabase0;
                this.$query = m0;
                this.$queryInterceptorProgram = o0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new androidx.room.support.QueryInterceptorDatabase.query.3(QueryInterceptorDatabase.this, this.$query, this.$queryInterceptorProgram, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((androidx.room.support.QueryInterceptorDatabase.query.3)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                QueryInterceptorDatabase.access$getQueryCallback$p(QueryInterceptorDatabase.this);
                this.$query.getSql();
                this.$queryInterceptorProgram.getBindArgsCache$room_runtime_release();
                throw null;
            }
        };
        l.launch$default(this.c, null, null, queryInterceptorDatabase$query$30, 3, null);
        return this.b.query(m0);
    }

    @Override  // C1.d
    public Cursor query(m m0, CancellationSignal cancellationSignal0) {
        A.checkNotNullParameter(m0, "query");
        o o0 = new o();
        m0.bindTo(o0);
        androidx.room.support.QueryInterceptorDatabase.query.4 queryInterceptorDatabase$query$40 = new p(m0, o0, null) {
            final m $query;
            final o $queryInterceptorProgram;
            int label;

            {
                QueryInterceptorDatabase.this = queryInterceptorDatabase0;
                this.$query = m0;
                this.$queryInterceptorProgram = o0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new androidx.room.support.QueryInterceptorDatabase.query.4(QueryInterceptorDatabase.this, this.$query, this.$queryInterceptorProgram, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((androidx.room.support.QueryInterceptorDatabase.query.4)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                QueryInterceptorDatabase.access$getQueryCallback$p(QueryInterceptorDatabase.this);
                this.$query.getSql();
                this.$queryInterceptorProgram.getBindArgsCache$room_runtime_release();
                throw null;
            }
        };
        l.launch$default(this.c, null, null, queryInterceptorDatabase$query$40, 3, null);
        return this.b.query(m0);
    }

    @Override  // C1.d
    public Cursor query(String s) {
        A.checkNotNullParameter(s, "query");
        androidx.room.support.QueryInterceptorDatabase.query.1 queryInterceptorDatabase$query$10 = new p(s, null) {
            final String $query;
            int label;

            {
                QueryInterceptorDatabase.this = queryInterceptorDatabase0;
                this.$query = s;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new androidx.room.support.QueryInterceptorDatabase.query.1(QueryInterceptorDatabase.this, this.$query, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((androidx.room.support.QueryInterceptorDatabase.query.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                QueryInterceptorDatabase.access$getQueryCallback$p(QueryInterceptorDatabase.this);
                throw null;
            }
        };
        l.launch$default(this.c, null, null, queryInterceptorDatabase$query$10, 3, null);
        return this.b.query(s);
    }

    @Override  // C1.d
    public Cursor query(String s, Object[] arr_object) {
        A.checkNotNullParameter(s, "query");
        A.checkNotNullParameter(arr_object, "bindArgs");
        androidx.room.support.QueryInterceptorDatabase.query.2 queryInterceptorDatabase$query$20 = new p(s, b0.toList(arr_object), null) {
            final List $argsCopy;
            final String $query;
            int label;

            {
                QueryInterceptorDatabase.this = queryInterceptorDatabase0;
                this.$query = s;
                this.$argsCopy = list0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new androidx.room.support.QueryInterceptorDatabase.query.2(QueryInterceptorDatabase.this, this.$query, this.$argsCopy, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((androidx.room.support.QueryInterceptorDatabase.query.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                QueryInterceptorDatabase.access$getQueryCallback$p(QueryInterceptorDatabase.this);
                throw null;
            }
        };
        l.launch$default(this.c, null, null, queryInterceptorDatabase$query$20, 3, null);
        return this.b.query(s, arr_object);
    }

    @Override  // C1.d
    public void setForeignKeyConstraintsEnabled(boolean z) {
        this.b.setForeignKeyConstraintsEnabled(z);
    }

    @Override  // C1.d
    public void setLocale(Locale locale0) {
        A.checkNotNullParameter(locale0, "locale");
        this.b.setLocale(locale0);
    }

    @Override  // C1.d
    public void setMaxSqlCacheSize(int v) {
        this.b.setMaxSqlCacheSize(v);
    }

    @Override  // C1.d
    public long setMaximumSize(long v) {
        return this.b.setMaximumSize(v);
    }

    @Override  // C1.d
    public void setPageSize(long v) {
        this.b.setPageSize(v);
    }

    @Override  // C1.d
    public void setTransactionSuccessful() {
        androidx.room.support.QueryInterceptorDatabase.setTransactionSuccessful.1 queryInterceptorDatabase$setTransactionSuccessful$10 = new p(null) {
            int label;

            {
                QueryInterceptorDatabase.this = queryInterceptorDatabase0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new androidx.room.support.QueryInterceptorDatabase.setTransactionSuccessful.1(QueryInterceptorDatabase.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((androidx.room.support.QueryInterceptorDatabase.setTransactionSuccessful.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                QueryInterceptorDatabase.access$getQueryCallback$p(QueryInterceptorDatabase.this);
                throw null;
            }
        };
        l.launch$default(this.c, null, null, queryInterceptorDatabase$setTransactionSuccessful$10, 3, null);
        this.b.setTransactionSuccessful();
    }

    @Override  // C1.d
    public void setVersion(int v) {
        this.b.setVersion(v);
    }

    @Override  // C1.d
    public int update(String s, int v, ContentValues contentValues0, String s1, Object[] arr_object) {
        A.checkNotNullParameter(s, "table");
        A.checkNotNullParameter(contentValues0, "values");
        return this.b.update(s, v, contentValues0, s1, arr_object);
    }

    @Override  // C1.d
    public boolean yieldIfContendedSafely() {
        return this.b.yieldIfContendedSafely();
    }

    @Override  // C1.d
    public boolean yieldIfContendedSafely(long v) {
        return this.b.yieldIfContendedSafely(v);
    }
}

