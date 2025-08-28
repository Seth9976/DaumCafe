package androidx.room.support;

import C1.n;
import U7.p;
import androidx.room.Y;
import java.util.ArrayList;
import java.util.List;
import kotlin.L;
import kotlin.collections.s0;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.l;

public final class QueryInterceptorStatement implements n {
    public final n b;
    public final String c;
    public final V d;
    public final ArrayList e;

    public QueryInterceptorStatement(n n0, String s, V v0, Y y0) {
        A.checkNotNullParameter(n0, "delegate");
        A.checkNotNullParameter(s, "sqlStatement");
        A.checkNotNullParameter(v0, "queryCallbackScope");
        A.checkNotNullParameter(y0, "queryCallback");
        super();
        this.b = n0;
        this.c = s;
        this.d = v0;
        this.e = new ArrayList();
    }

    public final void a(int v, Object object0) {
        ArrayList arrayList0 = this.e;
        if(v - 1 >= arrayList0.size()) {
            int v1 = arrayList0.size();
            for(int v2 = 0; v2 < v - 1 - v1 + 1; ++v2) {
                arrayList0.add(null);
            }
        }
        arrayList0.set(v - 1, object0);
    }

    public static final Y access$getQueryCallback$p(QueryInterceptorStatement queryInterceptorStatement0) {
        queryInterceptorStatement0.getClass();
        return null;
    }

    public static final String access$getSqlStatement$p(QueryInterceptorStatement queryInterceptorStatement0) {
        return queryInterceptorStatement0.c;
    }

    @Override  // C1.n
    public void bindBlob(int v, byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "value");
        this.a(v, arr_b);
        this.b.bindBlob(v, arr_b);
    }

    @Override  // C1.n
    public void bindDouble(int v, double f) {
        this.a(v, f);
        this.b.bindDouble(v, f);
    }

    @Override  // C1.n
    public void bindLong(int v, long v1) {
        this.a(v, v1);
        this.b.bindLong(v, v1);
    }

    @Override  // C1.n
    public void bindNull(int v) {
        this.a(v, null);
        this.b.bindNull(v);
    }

    @Override  // C1.n
    public void bindString(int v, String s) {
        A.checkNotNullParameter(s, "value");
        this.a(v, s);
        this.b.bindString(v, s);
    }

    @Override  // C1.n
    public void clearBindings() {
        this.e.clear();
        this.b.clearBindings();
    }

    @Override
    public void close() {
        this.b.close();
    }

    @Override  // C1.n
    public void execute() {
        androidx.room.support.QueryInterceptorStatement.execute.1 queryInterceptorStatement$execute$10 = new p(s0.toList(this.e), null) {
            final List $argsCopy;
            int label;

            {
                QueryInterceptorStatement.this = queryInterceptorStatement0;
                this.$argsCopy = list0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new androidx.room.support.QueryInterceptorStatement.execute.1(QueryInterceptorStatement.this, this.$argsCopy, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.room.support.QueryInterceptorStatement.execute.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                QueryInterceptorStatement.access$getQueryCallback$p(QueryInterceptorStatement.this);
                QueryInterceptorStatement.access$getSqlStatement$p(QueryInterceptorStatement.this);
                throw null;
            }
        };
        l.launch$default(this.d, null, null, queryInterceptorStatement$execute$10, 3, null);
        this.b.execute();
    }

    @Override  // C1.n
    public long executeInsert() {
        androidx.room.support.QueryInterceptorStatement.executeInsert.1 queryInterceptorStatement$executeInsert$10 = new p(s0.toList(this.e), null) {
            final List $argsCopy;
            int label;

            {
                QueryInterceptorStatement.this = queryInterceptorStatement0;
                this.$argsCopy = list0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new androidx.room.support.QueryInterceptorStatement.executeInsert.1(QueryInterceptorStatement.this, this.$argsCopy, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.room.support.QueryInterceptorStatement.executeInsert.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                QueryInterceptorStatement.access$getQueryCallback$p(QueryInterceptorStatement.this);
                throw null;
            }
        };
        l.launch$default(this.d, null, null, queryInterceptorStatement$executeInsert$10, 3, null);
        return this.b.executeInsert();
    }

    @Override  // C1.n
    public int executeUpdateDelete() {
        androidx.room.support.QueryInterceptorStatement.executeUpdateDelete.1 queryInterceptorStatement$executeUpdateDelete$10 = new p(s0.toList(this.e), null) {
            final List $argsCopy;
            int label;

            {
                QueryInterceptorStatement.this = queryInterceptorStatement0;
                this.$argsCopy = list0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new androidx.room.support.QueryInterceptorStatement.executeUpdateDelete.1(QueryInterceptorStatement.this, this.$argsCopy, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.room.support.QueryInterceptorStatement.executeUpdateDelete.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                QueryInterceptorStatement.access$getQueryCallback$p(QueryInterceptorStatement.this);
                throw null;
            }
        };
        l.launch$default(this.d, null, null, queryInterceptorStatement$executeUpdateDelete$10, 3, null);
        return this.b.executeUpdateDelete();
    }

    @Override  // C1.n
    public long simpleQueryForLong() {
        androidx.room.support.QueryInterceptorStatement.simpleQueryForLong.1 queryInterceptorStatement$simpleQueryForLong$10 = new p(s0.toList(this.e), null) {
            final List $argsCopy;
            int label;

            {
                QueryInterceptorStatement.this = queryInterceptorStatement0;
                this.$argsCopy = list0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new androidx.room.support.QueryInterceptorStatement.simpleQueryForLong.1(QueryInterceptorStatement.this, this.$argsCopy, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.room.support.QueryInterceptorStatement.simpleQueryForLong.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                QueryInterceptorStatement.access$getQueryCallback$p(QueryInterceptorStatement.this);
                throw null;
            }
        };
        l.launch$default(this.d, null, null, queryInterceptorStatement$simpleQueryForLong$10, 3, null);
        return this.b.simpleQueryForLong();
    }

    @Override  // C1.n
    public String simpleQueryForString() {
        androidx.room.support.QueryInterceptorStatement.simpleQueryForString.1 queryInterceptorStatement$simpleQueryForString$10 = new p(s0.toList(this.e), null) {
            final List $argsCopy;
            int label;

            {
                QueryInterceptorStatement.this = queryInterceptorStatement0;
                this.$argsCopy = list0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new androidx.room.support.QueryInterceptorStatement.simpleQueryForString.1(QueryInterceptorStatement.this, this.$argsCopy, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.room.support.QueryInterceptorStatement.simpleQueryForString.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                QueryInterceptorStatement.access$getQueryCallback$p(QueryInterceptorStatement.this);
                throw null;
            }
        };
        l.launch$default(this.d, null, null, queryInterceptorStatement$simpleQueryForString$10, 3, null);
        return this.b.simpleQueryForString();
    }
}

