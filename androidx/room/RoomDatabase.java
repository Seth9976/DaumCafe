package androidx.room;

import B1.b;
import C1.d;
import C1.k;
import C1.n;
import U7.p;
import android.database.Cursor;
import android.os.CancellationSignal;
import android.os.Looper;
import androidx.compose.animation.j0;
import androidx.room.coroutines.RunBlockingUninterruptible_androidKt;
import androidx.room.support.AutoCloser;
import androidx.room.util.c;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import kotlin.L;
import kotlin.NotImplementedError;
import kotlin.Pair;
import kotlin.collections.F0;
import kotlin.collections.G0;
import kotlin.collections.T0;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.coroutines.g;
import kotlin.coroutines.m;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlin.t;
import kotlinx.coroutines.C0;
import kotlinx.coroutines.D;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.W;
import kotlinx.coroutines.o1;
import z1.a;

public abstract class RoomDatabase {
    public static final V Companion = null;
    public static final int MAX_BIND_PARAMETER_CNT = 999;
    private boolean allowMainThreadQueries;
    private AutoCloser autoCloser;
    private final a closeBarrier;
    private O connectionManager;
    private kotlinx.coroutines.V coroutineScope;
    private Executor internalQueryExecutor;
    private InvalidationTracker internalTracker;
    private Executor internalTransactionExecutor;
    protected List mCallbacks;
    protected volatile d mDatabase;
    private final ThreadLocal suspendingTransactionId;
    private m transactionContext;
    private final Map typeConverters;
    private boolean useTempTrackingTable;

    static {
        RoomDatabase.Companion = new V(null);
    }

    public RoomDatabase() {
        super();
        this.closeBarrier = new a(new U7.a() {
            {
                super(0, object0, RoomDatabase.class, "onClosed", "onClosed()V", 0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                RoomDatabase.access$onClosed(((RoomDatabase)this.receiver));
            }
        });
        this.suspendingTransactionId = new ThreadLocal();
        this.typeConverters = new LinkedHashMap();
        this.useTempTrackingTable = true;
    }

    public static final void access$onClosed(RoomDatabase roomDatabase0) {
        kotlinx.coroutines.V v0 = roomDatabase0.coroutineScope;
        O o0 = null;
        if(v0 == null) {
            A.throwUninitializedPropertyAccessException("coroutineScope");
            v0 = null;
        }
        W.cancel$default(v0, null, 1, null);
        roomDatabase0.getInvalidationTracker().stop$room_runtime_release();
        O o1 = roomDatabase0.connectionManager;
        if(o1 == null) {
            A.throwUninitializedPropertyAccessException("connectionManager");
        }
        else {
            o0 = o1;
        }
        o0.close();
    }

    public final void addTypeConverter$room_runtime_release(kotlin.reflect.d d0, Object object0) {
        A.checkNotNullParameter(d0, "kclass");
        A.checkNotNullParameter(object0, "converter");
        this.typeConverters.put(d0, object0);
    }

    public void assertNotMainThread() {
        if(this.allowMainThreadQueries) {
            return;
        }
        if(this.isMainThread$room_runtime_release()) {
            throw new IllegalStateException("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.");
        }
    }

    public void assertNotSuspendingTransaction() {
        if(this.inCompatibilityMode$room_runtime_release() && !this.inTransaction() && this.suspendingTransactionId.get() != null) {
            throw new IllegalStateException("Cannot access database on a different coroutine context inherited from a suspending transaction.");
        }
    }

    public final void b() {
        this.assertNotMainThread();
        d d0 = this.getOpenHelper().getWritableDatabase();
        if(!d0.inTransaction()) {
            this.getInvalidationTracker().syncBlocking$room_runtime_release();
        }
        if(d0.isWriteAheadLoggingEnabled()) {
            d0.beginTransactionNonExclusive();
            return;
        }
        d0.beginTransaction();
    }

    @f
    public void beginTransaction() {
        this.assertNotMainThread();
        AutoCloser autoCloser0 = this.autoCloser;
        if(autoCloser0 == null) {
            this.b();
            return;
        }
        autoCloser0.executeRefCountingFunction(new Q(this, 2));
    }

    public final Object c(U7.a a0) {
        Object object0;
        if(this.inCompatibilityMode$room_runtime_release()) {
            this.beginTransaction();
            try {
                object0 = a0.invoke();
                this.setTransactionSuccessful();
            }
            catch(Throwable throwable0) {
                this.endTransaction();
                throw throwable0;
            }
            this.endTransaction();
            return object0;
        }
        return c.performBlocking(this, false, true, new S(a0, 0));
    }

    public abstract void clearAllTables();

    public void close() {
        this.closeBarrier.close$room_runtime_release();
    }

    public n compileStatement(String s) {
        A.checkNotNullParameter(s, "sql");
        this.assertNotMainThread();
        this.assertNotSuspendingTransaction();
        return this.getOpenHelper().getWritableDatabase().compileStatement(s);
    }

    public List createAutoMigrations(Map map0) {
        A.checkNotNullParameter(map0, "autoMigrationSpecs");
        LinkedHashMap linkedHashMap0 = new LinkedHashMap(F0.mapCapacity(map0.size()));
        for(Object object0: map0.entrySet()) {
            linkedHashMap0.put(T7.a.getJavaClass(((kotlin.reflect.d)((Map.Entry)object0).getKey())), ((Map.Entry)object0).getValue());
        }
        return this.getAutoMigrations(linkedHashMap0);
    }

    public final O createConnectionManager$room_runtime_release(j j0) {
        d0 d00;
        A.checkNotNullParameter(j0, "configuration");
        try {
            e0 e00 = this.createOpenDelegate();
            A.checkNotNull(e00, "null cannot be cast to non-null type androidx.room.RoomOpenDelegate");
            d00 = null;
            d00 = (d0)e00;
        }
        catch(NotImplementedError unused_ex) {
        }
        return d00 == null ? new O(j0, new Q(this, 1)) : new O(j0, d00);
    }

    public abstract InvalidationTracker createInvalidationTracker();

    public e0 createOpenDelegate() {
        throw new NotImplementedError(null, 1, null);
    }

    @f
    public k createOpenHelper(j j0) {
        A.checkNotNullParameter(j0, "config");
        throw new NotImplementedError(null, 1, null);
    }

    @f
    public void endTransaction() {
        AutoCloser autoCloser0 = this.autoCloser;
        if(autoCloser0 == null) {
            this.getOpenHelper().getWritableDatabase().endTransaction();
            if(!this.inTransaction()) {
                this.getInvalidationTracker().refreshVersionsAsync();
            }
        }
        else {
            autoCloser0.executeRefCountingFunction(new Q(this, 0));
        }
    }

    @f
    public List getAutoMigrations(Map map0) {
        A.checkNotNullParameter(map0, "autoMigrationSpecs");
        return h0.emptyList();
    }

    public final a getCloseBarrier$room_runtime_release() {
        return this.closeBarrier;
    }

    public final kotlinx.coroutines.V getCoroutineScope() {
        kotlinx.coroutines.V v0 = this.coroutineScope;
        if(v0 == null) {
            A.throwUninitializedPropertyAccessException("coroutineScope");
            return null;
        }
        return v0;
    }

    public InvalidationTracker getInvalidationTracker() {
        InvalidationTracker invalidationTracker0 = this.internalTracker;
        if(invalidationTracker0 == null) {
            A.throwUninitializedPropertyAccessException("internalTracker");
            return null;
        }
        return invalidationTracker0;
    }

    @f
    public static void getMCallbacks$annotations() {
    }

    @f
    public static void getMDatabase$annotations() {
    }

    public k getOpenHelper() {
        O o0 = this.connectionManager;
        if(o0 == null) {
            A.throwUninitializedPropertyAccessException("connectionManager");
            o0 = null;
        }
        k k0 = o0.getSupportOpenHelper$room_runtime_release();
        if(k0 == null) {
            throw new IllegalStateException("Cannot return a SupportSQLiteOpenHelper since no SupportSQLiteOpenHelper.Factory was configured with Room.");
        }
        return k0;
    }

    public final m getQueryContext() {
        kotlinx.coroutines.V v0 = this.coroutineScope;
        if(v0 == null) {
            A.throwUninitializedPropertyAccessException("coroutineScope");
            v0 = null;
        }
        return v0.getCoroutineContext();
    }

    public Executor getQueryExecutor() {
        Executor executor0 = this.internalQueryExecutor;
        if(executor0 == null) {
            A.throwUninitializedPropertyAccessException("internalQueryExecutor");
            return null;
        }
        return executor0;
    }

    public Set getRequiredAutoMigrationSpecClasses() {
        Iterable iterable0 = this.getRequiredAutoMigrationSpecs();
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
        for(Object object0: iterable0) {
            arrayList0.add(T7.a.getKotlinClass(((Class)object0)));
        }
        return s0.toSet(arrayList0);
    }

    @f
    public Set getRequiredAutoMigrationSpecs() {
        return T0.emptySet();
    }

    public Map getRequiredTypeConverterClasses() {
        Iterable iterable0 = this.getRequiredTypeConverters().entrySet();
        Map map0 = new LinkedHashMap(j0.h(iterable0, 10, 16));
        for(Object object0: iterable0) {
            Class class0 = (Class)((Map.Entry)object0).getKey();
            List list0 = (List)((Map.Entry)object0).getValue();
            kotlin.reflect.d d0 = T7.a.getKotlinClass(class0);
            ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
            for(Object object1: list0) {
                arrayList0.add(T7.a.getKotlinClass(((Class)object1)));
            }
            Pair pair0 = t.to(d0, arrayList0);
            map0.put(pair0.getFirst(), pair0.getSecond());
        }
        return map0;
    }

    public final Map getRequiredTypeConverterClassesMap$room_runtime_release() {
        return this.getRequiredTypeConverterClasses();
    }

    public Map getRequiredTypeConverters() {
        return G0.emptyMap();
    }

    public final ThreadLocal getSuspendingTransactionId() {
        return this.suspendingTransactionId;
    }

    public final m getTransactionContext$room_runtime_release() {
        m m0 = this.transactionContext;
        if(m0 == null) {
            A.throwUninitializedPropertyAccessException("transactionContext");
            return null;
        }
        return m0;
    }

    public Executor getTransactionExecutor() {
        Executor executor0 = this.internalTransactionExecutor;
        if(executor0 == null) {
            A.throwUninitializedPropertyAccessException("internalTransactionExecutor");
            return null;
        }
        return executor0;
    }

    @f
    public Object getTypeConverter(Class class0) {
        A.checkNotNullParameter(class0, "klass");
        kotlin.reflect.d d0 = T7.a.getKotlinClass(class0);
        return this.typeConverters.get(d0);
    }

    public final Object getTypeConverter(kotlin.reflect.d d0) {
        A.checkNotNullParameter(d0, "klass");
        Object object0 = this.typeConverters.get(d0);
        A.checkNotNull(object0, "null cannot be cast to non-null type T of androidx.room.RoomDatabase.getTypeConverter");
        return object0;
    }

    public final boolean getUseTempTrackingTable$room_runtime_release() {
        return this.useTempTrackingTable;
    }

    public final boolean inCompatibilityMode$room_runtime_release() {
        O o0 = this.connectionManager;
        if(o0 == null) {
            A.throwUninitializedPropertyAccessException("connectionManager");
            o0 = null;
        }
        return o0.getSupportOpenHelper$room_runtime_release() != null;
    }

    // 去混淆评级： 低(20)
    public boolean inTransaction() {
        return this.isOpenInternal() && this.getOpenHelper().getWritableDatabase().inTransaction();
    }

    public void init(j j0) {
        m m1;
        A.checkNotNullParameter(j0, "configuration");
        this.useTempTrackingTable = j0.getUseTempTrackingTable$room_runtime_release();
        this.connectionManager = this.createConnectionManager$room_runtime_release(j0);
        this.internalTracker = this.createInvalidationTracker();
        Z.validateAutoMigrations(this, j0);
        Z.validateTypeConverters(this, j0);
        m m0 = j0.queryCoroutineContext;
        kotlinx.coroutines.V v0 = null;
        if(m0 == null) {
            this.internalQueryExecutor = j0.queryExecutor;
            this.internalTransactionExecutor = new androidx.room.s0(j0.transactionExecutor);
            Executor executor1 = this.internalQueryExecutor;
            if(executor1 == null) {
                A.throwUninitializedPropertyAccessException("internalQueryExecutor");
                executor1 = null;
            }
            kotlinx.coroutines.V v3 = W.CoroutineScope(C0.from(executor1).plus(o1.SupervisorJob$default(null, 1, null)));
            this.coroutineScope = v3;
            if(v3 == null) {
                A.throwUninitializedPropertyAccessException("coroutineScope");
                v3 = null;
            }
            m m2 = v3.getCoroutineContext();
            Executor executor2 = this.internalTransactionExecutor;
            if(executor2 == null) {
                A.throwUninitializedPropertyAccessException("internalTransactionExecutor");
                executor2 = null;
            }
            this.transactionContext = m2.plus(C0.from(executor2));
        }
        else {
            kotlin.coroutines.k k0 = m0.get(g.Key);
            A.checkNotNull(k0, "null cannot be cast to non-null type kotlinx.coroutines.CoroutineDispatcher");
            Executor executor0 = C0.asExecutor(((kotlinx.coroutines.L)k0));
            this.internalQueryExecutor = executor0;
            if(executor0 == null) {
                A.throwUninitializedPropertyAccessException("internalQueryExecutor");
                executor0 = null;
            }
            this.internalTransactionExecutor = new androidx.room.s0(executor0);
            D d0 = o1.SupervisorJob(((N0)j0.queryCoroutineContext.get(N0.Key)));
            this.coroutineScope = W.CoroutineScope(j0.queryCoroutineContext.plus(d0));
            if(this.inCompatibilityMode$room_runtime_release()) {
                kotlinx.coroutines.V v1 = this.coroutineScope;
                if(v1 == null) {
                    A.throwUninitializedPropertyAccessException("coroutineScope");
                    v1 = null;
                }
                m1 = v1.getCoroutineContext().plus(((kotlinx.coroutines.L)k0).limitedParallelism(1));
            }
            else {
                kotlinx.coroutines.V v2 = this.coroutineScope;
                if(v2 == null) {
                    A.throwUninitializedPropertyAccessException("coroutineScope");
                    v2 = null;
                }
                m1 = v2.getCoroutineContext();
            }
            this.transactionContext = m1;
        }
        this.allowMainThreadQueries = j0.allowMainThreadQueries;
        O o0 = this.connectionManager;
        if(o0 == null) {
            A.throwUninitializedPropertyAccessException("connectionManager");
            o0 = null;
        }
        k k1 = o0.getSupportOpenHelper$room_runtime_release();
        if(k1 == null) {
        label_62:
            k1 = null;
        }
        else {
            while(!(k1 instanceof androidx.room.support.m)) {
                if(!(k1 instanceof androidx.room.k)) {
                    goto label_62;
                }
                k1 = ((androidx.room.k)k1).getDelegate();
            }
        }
        if(((androidx.room.support.m)k1) != null) {
            ((androidx.room.support.m)k1).setDatabaseConfiguration(j0);
        }
        O o1 = this.connectionManager;
        if(o1 == null) {
            A.throwUninitializedPropertyAccessException("connectionManager");
            o1 = null;
        }
        k k2 = o1.getSupportOpenHelper$room_runtime_release();
        if(k2 == null) {
        label_76:
            k2 = null;
        }
        else {
            while(!(k2 instanceof androidx.room.support.j)) {
                if(!(k2 instanceof androidx.room.k)) {
                    goto label_76;
                }
                k2 = ((androidx.room.k)k2).getDelegate();
            }
        }
        if(((androidx.room.support.j)k2) != null) {
            this.autoCloser = ((androidx.room.support.j)k2).getAutoCloser$room_runtime_release();
            AutoCloser autoCloser0 = ((androidx.room.support.j)k2).getAutoCloser$room_runtime_release();
            kotlinx.coroutines.V v4 = this.coroutineScope;
            if(v4 == null) {
                A.throwUninitializedPropertyAccessException("coroutineScope");
            }
            else {
                v0 = v4;
            }
            autoCloser0.initCoroutineScope(v0);
            this.getInvalidationTracker().setAutoCloser$room_runtime_release(((androidx.room.support.j)k2).getAutoCloser$room_runtime_release());
        }
        if(j0.multiInstanceInvalidationServiceIntent != null) {
            if(j0.name == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            this.getInvalidationTracker().initMultiInstanceInvalidation$room_runtime_release(j0.context, j0.name, j0.multiInstanceInvalidationServiceIntent);
        }
    }

    public final void internalInitInvalidationTracker(b b0) {
        A.checkNotNullParameter(b0, "connection");
        this.getInvalidationTracker().internalInit$room_runtime_release(b0);
    }

    @f
    public void internalInitInvalidationTracker(d d0) {
        A.checkNotNullParameter(d0, "db");
        this.internalInitInvalidationTracker(new androidx.room.driver.a(d0));
    }

    public final boolean isMainThread$room_runtime_release() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    public boolean isOpen() {
        AutoCloser autoCloser0 = this.autoCloser;
        if(autoCloser0 != null) {
            return autoCloser0.isActive();
        }
        O o0 = this.connectionManager;
        if(o0 == null) {
            A.throwUninitializedPropertyAccessException("connectionManager");
            o0 = null;
        }
        return o0.isSupportDatabaseOpen();
    }

    public final boolean isOpenInternal() {
        O o0 = this.connectionManager;
        if(o0 == null) {
            A.throwUninitializedPropertyAccessException("connectionManager");
            o0 = null;
        }
        return o0.isSupportDatabaseOpen();
    }

    public final void performClear(boolean z, String[] arr_s) {
        A.checkNotNullParameter(arr_s, "tableNames");
        this.assertNotMainThread();
        this.assertNotSuspendingTransaction();
        RunBlockingUninterruptible_androidKt.runBlockingUninterruptible(new p(z, arr_s, null) {
            final boolean $hasForeignKeys;
            final String[] $tableNames;
            int label;

            {
                RoomDatabase.this = roomDatabase0;
                this.$hasForeignKeys = z;
                this.$tableNames = arr_s;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new androidx.room.RoomDatabase.performClear.1(RoomDatabase.this, this.$hasForeignKeys, this.$tableNames, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(kotlinx.coroutines.V v0, kotlin.coroutines.d d0) {
                return ((androidx.room.RoomDatabase.performClear.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        O o0 = RoomDatabase.this.connectionManager;
                        if(o0 == null) {
                            A.throwUninitializedPropertyAccessException("connectionManager");
                            o0 = null;
                        }
                        androidx.room.RoomDatabase.performClear.1.1 roomDatabase$performClear$1$10 = new p(this.$hasForeignKeys, this.$tableNames, null) {
                            final boolean $hasForeignKeys;
                            final String[] $tableNames;
                            Object L$0;
                            int label;

                            {
                                RoomDatabase.this = roomDatabase0;
                                this.$hasForeignKeys = z;
                                this.$tableNames = arr_s;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                kotlin.coroutines.d d1 = new androidx.room.RoomDatabase.performClear.1.1(RoomDatabase.this, this.$hasForeignKeys, this.$tableNames, d0);
                                d1.L$0 = object0;
                                return d1;
                            }

                            public final Object invoke(u0 u00, kotlin.coroutines.d d0) {
                                return ((androidx.room.RoomDatabase.performClear.1.1)this.create(u00, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((u0)object0), ((kotlin.coroutines.d)object1));
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                u0 u01;
                                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        r.throwOnFailure(object0);
                                        u0 u00 = (u0)this.L$0;
                                        this.L$0 = u00;
                                        this.label = 1;
                                        Object object2 = u00.inTransaction(this);
                                        if(object2 == object1) {
                                            return object1;
                                        }
                                        u01 = u00;
                                        object0 = object2;
                                        goto label_15;
                                    }
                                    case 1: {
                                        u01 = (u0)this.L$0;
                                        r.throwOnFailure(object0);
                                    label_15:
                                        if(!((Boolean)object0).booleanValue()) {
                                            InvalidationTracker invalidationTracker0 = RoomDatabase.this.getInvalidationTracker();
                                            this.L$0 = u01;
                                            this.label = 2;
                                            if(invalidationTracker0.sync$room_runtime_release(this) == object1) {
                                                return object1;
                                            }
                                        }
                                        goto label_23;
                                    }
                                    case 2: {
                                        u01 = (u0)this.L$0;
                                        r.throwOnFailure(object0);
                                    label_23:
                                        androidx.room.RoomDatabase.performClear.1.1.1 roomDatabase$performClear$1$1$10 = new p(this.$tableNames, null) {
                                            final boolean $hasForeignKeys;
                                            final String[] $tableNames;
                                            int I$0;
                                            int I$1;
                                            private Object L$0;
                                            Object L$1;
                                            int label;

                                            {
                                                this.$hasForeignKeys = z;
                                                this.$tableNames = arr_s;
                                                super(2, d0);
                                            }

                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                                kotlin.coroutines.d d1 = new androidx.room.RoomDatabase.performClear.1.1.1(this.$hasForeignKeys, this.$tableNames, d0);
                                                d1.L$0 = object0;
                                                return d1;
                                            }

                                            public final Object invoke(t0 t00, kotlin.coroutines.d d0) {
                                                return ((androidx.room.RoomDatabase.performClear.1.1.1)this.create(t00, d0)).invokeSuspend(L.INSTANCE);
                                            }

                                            @Override  // U7.p
                                            public Object invoke(Object object0, Object object1) {
                                                return this.invoke(((t0)object0), ((kotlin.coroutines.d)object1));
                                            }

                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Object invokeSuspend(Object object0) {
                                                String[] arr_s;
                                                int v1;
                                                int v;
                                                t0 t01;
                                                t0 t00;
                                                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                                switch(this.label) {
                                                    case 0: {
                                                        r.throwOnFailure(object0);
                                                        t00 = (t0)this.L$0;
                                                        if(this.$hasForeignKeys) {
                                                            this.L$0 = t00;
                                                            this.label = 1;
                                                            if(v0.execSQL(t00, "PRAGMA defer_foreign_keys = TRUE", this) == object1) {
                                                                return object1;
                                                            }
                                                        }
                                                        goto label_12;
                                                    }
                                                    case 1: {
                                                        t00 = (t0)this.L$0;
                                                        r.throwOnFailure(object0);
                                                    label_12:
                                                        t01 = t00;
                                                        v = this.$tableNames.length;
                                                        v1 = 0;
                                                        arr_s = this.$tableNames;
                                                        goto label_23;
                                                    }
                                                    case 2: {
                                                        v = this.I$1;
                                                        v1 = this.I$0;
                                                        arr_s = (String[])this.L$1;
                                                        t01 = (t0)this.L$0;
                                                        r.throwOnFailure(object0);
                                                        break;
                                                    }
                                                    default: {
                                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                                    }
                                                }
                                                while(true) {
                                                    ++v1;
                                                label_23:
                                                    if(v1 >= v) {
                                                        break;
                                                    }
                                                    this.L$0 = t01;
                                                    this.L$1 = arr_s;
                                                    this.I$0 = v1;
                                                    this.I$1 = v;
                                                    this.label = 2;
                                                    if(v0.execSQL(t01, androidx.compose.ui.contentcapture.a.h('`', "DELETE FROM `", arr_s[v1]), this) != object1) {
                                                        continue;
                                                    }
                                                    return object1;
                                                }
                                                return L.INSTANCE;
                                            }
                                        };
                                        this.L$0 = u01;
                                        this.label = 3;
                                        if(u01.withTransaction(Transactor.SQLiteTransactionType.IMMEDIATE, roomDatabase$performClear$1$1$10, this) == object1) {
                                            return object1;
                                        }
                                        goto label_30;
                                    }
                                    case 3: {
                                        u01 = (u0)this.L$0;
                                        r.throwOnFailure(object0);
                                    label_30:
                                        this.L$0 = u01;
                                        this.label = 4;
                                        object0 = u01.inTransaction(this);
                                        if(object0 == object1) {
                                            return object1;
                                        }
                                        goto label_37;
                                    }
                                    case 4: {
                                        u01 = (u0)this.L$0;
                                        r.throwOnFailure(object0);
                                    label_37:
                                        if(!((Boolean)object0).booleanValue()) {
                                            this.L$0 = u01;
                                            this.label = 5;
                                            if(v0.execSQL(u01, "PRAGMA wal_checkpoint(FULL)", this) == object1) {
                                                return object1;
                                            }
                                            goto label_44;
                                        }
                                        break;
                                    }
                                    case 5: {
                                        u01 = (u0)this.L$0;
                                        r.throwOnFailure(object0);
                                    label_44:
                                        this.L$0 = null;
                                        this.label = 6;
                                        if(v0.execSQL(u01, "VACUUM", this) == object1) {
                                            return object1;
                                        }
                                        RoomDatabase.this.getInvalidationTracker().refreshAsync();
                                        return L.INSTANCE;
                                    }
                                    case 6: {
                                        r.throwOnFailure(object0);
                                        RoomDatabase.this.getInvalidationTracker().refreshAsync();
                                        break;
                                    }
                                    default: {
                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                    }
                                }
                                return L.INSTANCE;
                            }
                        };
                        this.label = 1;
                        return o0.useConnection(false, roomDatabase$performClear$1$10, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        });
    }

    public final Cursor query(C1.m m0) {
        A.checkNotNullParameter(m0, "query");
        return RoomDatabase.query$default(this, m0, null, 2, null);
    }

    public Cursor query(C1.m m0, CancellationSignal cancellationSignal0) {
        A.checkNotNullParameter(m0, "query");
        this.assertNotMainThread();
        this.assertNotSuspendingTransaction();
        return cancellationSignal0 == null ? this.getOpenHelper().getWritableDatabase().query(m0) : this.getOpenHelper().getWritableDatabase().query(m0, cancellationSignal0);
    }

    public Cursor query(String s, Object[] arr_object) {
        A.checkNotNullParameter(s, "query");
        this.assertNotMainThread();
        this.assertNotSuspendingTransaction();
        return this.getOpenHelper().getWritableDatabase().query(new C1.b(s, arr_object));
    }

    public static Cursor query$default(RoomDatabase roomDatabase0, C1.m m0, CancellationSignal cancellationSignal0, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: query");
        }
        if((v & 2) != 0) {
            cancellationSignal0 = null;
        }
        return roomDatabase0.query(m0, cancellationSignal0);
    }

    public Object runInTransaction(Callable callable0) {
        A.checkNotNullParameter(callable0, "body");
        return this.c(new E9.f(callable0, 13));
    }

    public void runInTransaction(Runnable runnable0) {
        A.checkNotNullParameter(runnable0, "body");
        this.c(new P(runnable0, 0));
    }

    @f
    public void setTransactionSuccessful() {
        this.getOpenHelper().getWritableDatabase().setTransactionSuccessful();
    }

    public final void setUseTempTrackingTable$room_runtime_release(boolean z) {
        this.useTempTrackingTable = z;
    }

    public final Object useConnection$room_runtime_release(boolean z, p p0, kotlin.coroutines.d d0) {
        O o0 = this.connectionManager;
        if(o0 == null) {
            A.throwUninitializedPropertyAccessException("connectionManager");
            o0 = null;
        }
        return o0.useConnection(z, p0, d0);
    }
}

