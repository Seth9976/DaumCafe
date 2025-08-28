package androidx.room;

import B1.b;
import U7.l;
import U7.p;
import android.content.Context;
import android.content.Intent;
import androidx.lifecycle.S;
import androidx.room.coroutines.RunBlockingUninterruptible_androidKt;
import androidx.room.support.AutoCloser;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.L;
import kotlin.Pair;
import kotlin.collections.G0;
import kotlin.collections.s0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.j;

public final class InvalidationTracker {
    public static final w Companion;
    public final RoomDatabase a;
    public final String[] b;
    public final TriggerBasedInvalidationTracker c;
    public final LinkedHashMap d;
    public final ReentrantLock e;
    public AutoCloser f;
    public final v g;
    public final v h;
    public final u i;
    public Intent j;
    public B k;
    public final Object l;

    static {
        InvalidationTracker.Companion = new w(null);
    }

    public InvalidationTracker(RoomDatabase roomDatabase0, Map map0, Map map1, String[] arr_s) {
        A.checkNotNullParameter(roomDatabase0, "database");
        A.checkNotNullParameter(map0, "shadowTablesMap");
        A.checkNotNullParameter(map1, "viewTables");
        A.checkNotNullParameter(arr_s, "tableNames");
        super();
        this.a = roomDatabase0;
        this.b = arr_s;
        TriggerBasedInvalidationTracker triggerBasedInvalidationTracker0 = new TriggerBasedInvalidationTracker(roomDatabase0, map0, map1, arr_s, roomDatabase0.getUseTempTrackingTable$room_runtime_release(), new l() {
            {
                super(1, object0, InvalidationTracker.class, "notifyInvalidatedObservers", "notifyInvalidatedObservers(Ljava/util/Set;)V", 0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Set)object0));
                return L.INSTANCE;
            }

            public final void invoke(Set set0) {
                A.checkNotNullParameter(set0, "p0");
                InvalidationTracker.access$notifyInvalidatedObservers(((InvalidationTracker)this.receiver), set0);
            }
        });
        this.c = triggerBasedInvalidationTracker0;
        this.d = new LinkedHashMap();
        this.e = new ReentrantLock();
        this.g = new v(this, 0);
        this.h = new v(this, 1);
        this.i = new u(roomDatabase0);
        this.l = new Object();
        triggerBasedInvalidationTracker0.setOnAllowRefresh$room_runtime_release(new v(this, 2));
    }

    @f
    public InvalidationTracker(RoomDatabase roomDatabase0, String[] arr_s) {
        A.checkNotNullParameter(roomDatabase0, "database");
        A.checkNotNullParameter(arr_s, "tableNames");
        this(roomDatabase0, G0.emptyMap(), G0.emptyMap(), ((String[])Arrays.copyOf(arr_s, arr_s.length)));
    }

    public final boolean a(x x0) {
        F f1;
        TriggerBasedInvalidationTracker triggerBasedInvalidationTracker0 = this.c;
        Pair pair0 = triggerBasedInvalidationTracker0.validateTableNames$room_runtime_release(x0.getTables$room_runtime_release());
        int[] arr_v = (int[])pair0.component2();
        F f0 = new F(x0, arr_v, ((String[])pair0.component1()));
        ReentrantLock reentrantLock0 = this.e;
        reentrantLock0.lock();
        LinkedHashMap linkedHashMap0 = this.d;
        try {
            f1 = linkedHashMap0.containsKey(x0) ? ((F)G0.getValue(linkedHashMap0, x0)) : ((F)linkedHashMap0.put(x0, f0));
        }
        catch(Throwable throwable0) {
            reentrantLock0.unlock();
            throw throwable0;
        }
        reentrantLock0.unlock();
        return f1 == null && triggerBasedInvalidationTracker0.onObserverAdded$room_runtime_release(arr_v);
    }

    public static final void access$notifyInvalidatedObservers(InvalidationTracker invalidationTracker0, Set set0) {
        ReentrantLock reentrantLock0 = invalidationTracker0.e;
        reentrantLock0.lock();
        try {
            List list0 = s0.toList(invalidationTracker0.d.values());
        }
        catch(Throwable throwable0) {
            reentrantLock0.unlock();
            throw throwable0;
        }
        reentrantLock0.unlock();
        for(Object object0: list0) {
            ((F)object0).notifyByTableIds$room_runtime_release(set0);
        }
    }

    public static final void access$onAutoCloseCallback(InvalidationTracker invalidationTracker0) {
        ReentrantLock reentrantLock0;
        B b0;
        Object object0 = invalidationTracker0.l;
        __monitor_enter(object0);
        try {
            b0 = invalidationTracker0.k;
            if(b0 != null) {
                reentrantLock0 = invalidationTracker0.e;
                reentrantLock0.lock();
                goto label_6;
            }
            goto label_21;
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        try {
        label_6:
            List list0 = s0.toList(invalidationTracker0.d.keySet());
            goto label_11;
        }
        catch(Throwable throwable1) {
            try {
                reentrantLock0.unlock();
                throw throwable1;
            label_11:
                reentrantLock0.unlock();
                ArrayList arrayList0 = new ArrayList();
                for(Object object1: list0) {
                    if(!((x)object1).isRemote$room_runtime_release()) {
                        arrayList0.add(object1);
                    }
                }
                if(arrayList0.isEmpty()) {
                    b0.stop();
                }
            label_21:
                invalidationTracker0.c.resetSync$room_runtime_release();
                goto label_26;
            }
            catch(Throwable throwable0) {
            }
        }
        __monitor_exit(object0);
        throw throwable0;
    label_26:
        __monitor_exit(object0);
    }

    public void addObserver(x x0) {
        A.checkNotNullParameter(x0, "observer");
        if(this.a(x0)) {
            RunBlockingUninterruptible_androidKt.runBlockingUninterruptible(new p(null) {
                int label;

                {
                    InvalidationTracker.this = invalidationTracker0;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    return new androidx.room.InvalidationTracker.addObserver.1(InvalidationTracker.this, d0);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((V)object0), ((d)object1));
                }

                public final Object invoke(V v0, d d0) {
                    return ((androidx.room.InvalidationTracker.addObserver.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    Object object1 = a.getCOROUTINE_SUSPENDED();
                    switch(this.label) {
                        case 0: {
                            r.throwOnFailure(object0);
                            this.label = 1;
                            return InvalidationTracker.this.c.syncTriggers$room_runtime_release(this) == object1 ? object1 : L.INSTANCE;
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
    }

    public final void addRemoteObserver$room_runtime_release(x x0) {
        A.checkNotNullParameter(x0, "observer");
        if(!x0.isRemote$room_runtime_release()) {
            throw new IllegalStateException("isRemote was false of observer argument");
        }
        this.a(x0);
    }

    public void addWeakObserver(x x0) {
        A.checkNotNullParameter(x0, "observer");
        this.addObserver(new y0(this, x0));
    }

    public final h createFlow(String[] arr_s) {
        A.checkNotNullParameter(arr_s, "tables");
        return InvalidationTracker.createFlow$default(this, arr_s, false, 2, null);
    }

    public final h createFlow(String[] arr_s, boolean z) {
        A.checkNotNullParameter(arr_s, "tables");
        Pair pair0 = this.c.validateTableNames$room_runtime_release(arr_s);
        String[] arr_s1 = (String[])pair0.component1();
        h h0 = this.c.createFlow$room_runtime_release(arr_s1, ((int[])pair0.component2()), z);
        h h1 = this.k == null ? null : this.k.createFlow(arr_s1);
        return h1 == null ? h0 : j.merge(new h[]{h0, h1});
    }

    public static h createFlow$default(InvalidationTracker invalidationTracker0, String[] arr_s, boolean z, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createFlow");
        }
        if((v & 2) != 0) {
            z = true;
        }
        return invalidationTracker0.createFlow(arr_s, z);
    }

    @f
    public S createLiveData(String[] arr_s, Callable callable0) {
        A.checkNotNullParameter(arr_s, "tableNames");
        A.checkNotNullParameter(callable0, "computeFunction");
        return this.createLiveData(arr_s, false, callable0);
    }

    public final S createLiveData(String[] arr_s, boolean z, l l0) {
        A.checkNotNullParameter(arr_s, "tableNames");
        A.checkNotNullParameter(l0, "computeFunction");
        this.c.validateTableNames$room_runtime_release(arr_s);
        return this.i.create(arr_s, z, l0);
    }

    public S createLiveData(String[] arr_s, boolean z, Callable callable0) {
        A.checkNotNullParameter(arr_s, "tableNames");
        A.checkNotNullParameter(callable0, "computeFunction");
        this.c.validateTableNames$room_runtime_release(arr_s);
        return this.i.create(arr_s, z, callable0);
    }

    public final RoomDatabase getDatabase$room_runtime_release() {
        return this.a;
    }

    public final String[] getTableNames$room_runtime_release() {
        return this.b;
    }

    public final void initMultiInstanceInvalidation$room_runtime_release(Context context0, String s, Intent intent0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(intent0, "serviceIntent");
        this.j = intent0;
        this.k = new B(context0, s, this);
    }

    public final void internalInit$room_runtime_release(b b0) {
        A.checkNotNullParameter(b0, "connection");
        this.c.configureConnection(b0);
        Object object0 = this.l;
        __monitor_enter(object0);
        try {
            B b1 = this.k;
            if(b1 != null) {
                Intent intent0 = this.j;
                if(intent0 == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                b1.start(intent0);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }

    public final void notifyObserversByTableNames$room_runtime_release(Set set0) {
        A.checkNotNullParameter(set0, "tables");
        ReentrantLock reentrantLock0 = this.e;
        reentrantLock0.lock();
        try {
            List list0 = s0.toList(this.d.values());
        }
        catch(Throwable throwable0) {
            reentrantLock0.unlock();
            throw throwable0;
        }
        reentrantLock0.unlock();
        for(Object object0: list0) {
            F f0 = (F)object0;
            if(!f0.getObserver$room_runtime_release().isRemote$room_runtime_release()) {
                f0.notifyByTableNames$room_runtime_release(set0);
            }
        }
    }

    public final Object refresh(String[] arr_s, d d0) {
        return this.c.refreshInvalidation$room_runtime_release(arr_s, this.g, this.h, d0);
    }

    public final void refreshAsync() {
        this.c.refreshInvalidationAsync$room_runtime_release(this.g, this.h);
    }

    public void refreshVersionsAsync() {
        this.c.refreshInvalidationAsync$room_runtime_release(this.g, this.h);
    }

    public void refreshVersionsSync() {
        RunBlockingUninterruptible_androidKt.runBlockingUninterruptible(new p(null) {
            int label;

            {
                InvalidationTracker.this = invalidationTracker0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new androidx.room.InvalidationTracker.refreshVersionsSync.1(InvalidationTracker.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.room.InvalidationTracker.refreshVersionsSync.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        return InvalidationTracker.this.c.refreshInvalidation$room_runtime_release(new String[0], InvalidationTracker.this.g, InvalidationTracker.this.h, this) == object1 ? object1 : L.INSTANCE;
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

    public void removeObserver(x x0) {
        A.checkNotNullParameter(x0, "observer");
        ReentrantLock reentrantLock0 = this.e;
        reentrantLock0.lock();
        try {
            F f0 = (F)this.d.remove(x0);
        }
        catch(Throwable throwable0) {
            reentrantLock0.unlock();
            throw throwable0;
        }
        reentrantLock0.unlock();
        if(f0 != null && this.c.onObserverRemoved$room_runtime_release(f0.getTableIds$room_runtime_release())) {
            RunBlockingUninterruptible_androidKt.runBlockingUninterruptible(new p(null) {
                int label;

                {
                    InvalidationTracker.this = invalidationTracker0;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    return new androidx.room.InvalidationTracker.removeObserver.1(InvalidationTracker.this, d0);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((V)object0), ((d)object1));
                }

                public final Object invoke(V v0, d d0) {
                    return ((androidx.room.InvalidationTracker.removeObserver.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    Object object1 = a.getCOROUTINE_SUSPENDED();
                    switch(this.label) {
                        case 0: {
                            r.throwOnFailure(object0);
                            this.label = 1;
                            return InvalidationTracker.this.c.syncTriggers$room_runtime_release(this) == object1 ? object1 : L.INSTANCE;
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
    }

    public final void setAutoCloser$room_runtime_release(AutoCloser autoCloser0) {
        A.checkNotNullParameter(autoCloser0, "autoCloser");
        this.f = autoCloser0;
        autoCloser0.setAutoCloseCallback(new U7.a() {
            {
                super(0, object0, InvalidationTracker.class, "onAutoCloseCallback", "onAutoCloseCallback()V", 0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                InvalidationTracker.access$onAutoCloseCallback(((InvalidationTracker)this.receiver));
            }
        });
    }

    public final void stop$room_runtime_release() {
        B b0 = this.k;
        if(b0 != null) {
            b0.stop();
        }
    }

    public final Object sync$room_runtime_release(d d0) {
        if(this.a.inCompatibilityMode$room_runtime_release() && !this.a.isOpenInternal()) {
            return L.INSTANCE;
        }
        Object object0 = this.c.syncTriggers$room_runtime_release(d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public final void syncBlocking$room_runtime_release() {
        RunBlockingUninterruptible_androidKt.runBlockingUninterruptible(new p(null) {
            int label;

            {
                InvalidationTracker.this = invalidationTracker0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new androidx.room.InvalidationTracker.syncBlocking.1(InvalidationTracker.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.room.InvalidationTracker.syncBlocking.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        return InvalidationTracker.this.sync$room_runtime_release(this) == object1 ? object1 : L.INSTANCE;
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
}

