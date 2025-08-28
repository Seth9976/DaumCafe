package net.daum.android.cafe.v5.data.base;

import U7.p;
import U7.q;
import androidx.datastore.core.i;
import androidx.datastore.preferences.core.MutablePreferences;
import androidx.datastore.preferences.core.PreferencesKt;
import androidx.datastore.preferences.core.f;
import androidx.datastore.preferences.core.g;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.L0;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.j;
import kotlinx.coroutines.k;
import kotlinx.coroutines.l;

public interface BaseDataStore {
    static ConcurrentHashMap a(i i0) {
        ConcurrentHashMap concurrentHashMap0 = c.access$getDataStoreJobs$p();
        Object object0 = concurrentHashMap0.get(i0);
        if(object0 == null) {
            object0 = new ConcurrentHashMap();
            Object object1 = concurrentHashMap0.putIfAbsent(i0, object0);
            if(object1 != null) {
                object0 = object1;
            }
        }
        return (ConcurrentHashMap)object0;
    }

    static Object access$clear$jd(BaseDataStore baseDataStore0, i i0, d d0) {
        return baseDataStore0.super.clear(i0, d0);
    }

    static void access$destroyCache$jd(BaseDataStore baseDataStore0, i i0) {
        baseDataStore0.super.destroyCache(i0);
    }

    static Object access$get$jd(BaseDataStore baseDataStore0, i i0, String s, Object object0, d d0) {
        return baseDataStore0.super.get(i0, s, object0, d0);
    }

    static Object access$getSync$jd(BaseDataStore baseDataStore0, i i0, String s, Object object0) {
        return baseDataStore0.super.getSync(i0, s, object0);
    }

    static h access$getValueFlow$jd(BaseDataStore baseDataStore0, i i0, androidx.datastore.preferences.core.c c0, Object object0) {
        return baseDataStore0.super.getValueFlow(i0, c0, object0);
    }

    static h access$getValueFlow$jd(BaseDataStore baseDataStore0, i i0, String s, Object object0) {
        return baseDataStore0.super.getValueFlow(i0, s, object0);
    }

    static Object access$initDataMapForCache$jd(BaseDataStore baseDataStore0, i i0, d d0) {
        return baseDataStore0.super.initDataMapForCache(i0, d0);
    }

    static Object access$migrateBooleanNames$jd(BaseDataStore baseDataStore0, i i0, String[] arr_s, String[] arr_s1, d d0) {
        return baseDataStore0.super.migrateBooleanNames(i0, arr_s, arr_s1, d0);
    }

    static Object access$migrateIntNames$jd(BaseDataStore baseDataStore0, i i0, String[] arr_s, String[] arr_s1, d d0) {
        return baseDataStore0.super.migrateIntNames(i0, arr_s, arr_s1, d0);
    }

    static Object access$migrateLongNames$jd(BaseDataStore baseDataStore0, i i0, String[] arr_s, String[] arr_s1, d d0) {
        return baseDataStore0.super.migrateLongNames(i0, arr_s, arr_s1, d0);
    }

    static Object access$migrateStringNames$jd(BaseDataStore baseDataStore0, i i0, String[] arr_s, String[] arr_s1, d d0) {
        return baseDataStore0.super.migrateStringNames(i0, arr_s, arr_s1, d0);
    }

    static void access$put$jd(BaseDataStore baseDataStore0, i i0, String s, Object object0) {
        baseDataStore0.super.put(i0, s, object0);
    }

    static Object access$putAsync(BaseDataStore baseDataStore0, i i0, String s, Object object0, d d0) {
        Object object1;
        baseDataStore0.getClass();
        if(object0 instanceof Boolean) {
            object1 = baseDataStore0.putValue(i0, g.booleanKey(s), object0, d0);
            return object1 == a.getCOROUTINE_SUSPENDED() ? object1 : L.INSTANCE;
        }
        if(object0 instanceof Integer) {
            object1 = baseDataStore0.putValue(i0, g.intKey(s), object0, d0);
            return object1 == a.getCOROUTINE_SUSPENDED() ? object1 : L.INSTANCE;
        }
        if(object0 instanceof Long) {
            object1 = baseDataStore0.putValue(i0, g.longKey(s), object0, d0);
            return object1 == a.getCOROUTINE_SUSPENDED() ? object1 : L.INSTANCE;
        }
        if(object0 instanceof String) {
            object1 = baseDataStore0.putValue(i0, g.stringKey(s), object0, d0);
            return object1 != a.getCOROUTINE_SUSPENDED() ? L.INSTANCE : object1;
        }
        return L.INSTANCE;
    }

    static Object access$putValue$jd(BaseDataStore baseDataStore0, i i0, androidx.datastore.preferences.core.c c0, Object object0, d d0) {
        return baseDataStore0.super.putValue(i0, c0, object0, d0);
    }

    static Object access$removeBoolean$jd(BaseDataStore baseDataStore0, i i0, String s, d d0) {
        return baseDataStore0.super.removeBoolean(i0, s, d0);
    }

    static void access$removeCacheByName(BaseDataStore baseDataStore0, i i0, String s) {
        baseDataStore0.getClass();
        BaseDataStore.a(i0).remove(s);
    }

    static Object access$removeInt$jd(BaseDataStore baseDataStore0, i i0, String s, d d0) {
        return baseDataStore0.super.removeInt(i0, s, d0);
    }

    static void access$removeString$jd(BaseDataStore baseDataStore0, i i0, String s) {
        baseDataStore0.super.removeString(i0, s);
    }

    static void access$removeStrings$jd(BaseDataStore baseDataStore0, i i0, String[] arr_s) {
        baseDataStore0.super.removeStrings(i0, arr_s);
    }

    default Object clear(i i0, d d0) {
        return BaseDataStore.clear$suspendImpl(this, i0, d0);
    }

    static Object clear$suspendImpl(BaseDataStore baseDataStore0, i i0, d d0) {
        baseDataStore0.getClass();
        BaseDataStore.a(i0).clear();
        Object object0 = PreferencesKt.edit(i0, new p(null) {
            Object L$0;
            int label;

            {
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.data.base.BaseDataStore.clear.2(d0);
                d1.L$0 = object0;
                return d1;
            }

            public final Object invoke(MutablePreferences mutablePreferences0, d d0) {
                return ((net.daum.android.cafe.v5.data.base.BaseDataStore.clear.2)this.create(mutablePreferences0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((MutablePreferences)object0), ((d)object1));
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                MutablePreferences mutablePreferences0 = (MutablePreferences)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                mutablePreferences0.clear();
                return L.INSTANCE;
            }
        }, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    default void destroyCache(i i0) {
        A.checkNotNullParameter(i0, "<this>");
        c.access$getDataStoreJobs$p().remove(i0);
    }

    default Object get(i i0, String s, Object object0, d d0) {
        return BaseDataStore.get$suspendImpl(this, i0, s, object0, d0);
    }

    static Object get$suspendImpl(BaseDataStore baseDataStore0, i i0, String s, Object object0, d d0) {
        return j.first(baseDataStore0.getValueFlow(i0, s, object0), d0);
    }

    V getJobScope();

    default Object getSync(i i0, String s, Object object0) {
        A.checkNotNullParameter(i0, "<this>");
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(object0, "defValue");
        e e0 = (e)BaseDataStore.a(i0).get(s);
        if(e0 != null && e0.isActive() || e0 != null && e0.isCompleted() && !e0.isCancelled()) {
            Object object1 = e0.getValue();
            A.checkNotNull(object1, "null cannot be cast to non-null type T of net.daum.android.cafe.v5.data.base.BaseDataStore.getSync");
            return object1;
        }
        return k.runBlocking$default(null, new p(i0, s, object0, null) {
            final Object $defValue;
            final String $name;
            final i $this_getSync;
            int label;

            {
                BaseDataStore.this = baseDataStore0;
                this.$this_getSync = i0;
                this.$name = s;
                this.$defValue = object0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.data.base.BaseDataStore.getSync.1.1(BaseDataStore.this, this.$this_getSync, this.$name, this.$defValue, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.v5.data.base.BaseDataStore.getSync.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        object0 = BaseDataStore.this.get(this.$this_getSync, this.$name, this.$defValue, this);
                        return object0 == object1 ? object1 : object0;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return object0;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 1, null);
    }

    default h getValueFlow(i i0, androidx.datastore.preferences.core.c c0, Object object0) {
        A.checkNotNullParameter(i0, "<this>");
        A.checkNotNullParameter(c0, "key");
        A.checkNotNullParameter(object0, "defValue");
        return j.distinctUntilChanged(new b(j.catch(i0.getData(), new q() {
            private Object L$0;
            int label;

            {
                super(3, d0);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((kotlinx.coroutines.flow.i)object0), ((Throwable)object1), ((d)object2));
            }

            public final Object invoke(kotlinx.coroutines.flow.i i0, Throwable throwable0, d d0) {
                net.daum.android.cafe.v5.data.base.BaseDataStore.getValueFlow.1 baseDataStore$getValueFlow$10 = new net.daum.android.cafe.v5.data.base.BaseDataStore.getValueFlow.1(d0);
                baseDataStore$getValueFlow$10.L$0 = i0;
                return baseDataStore$getValueFlow$10.invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                kotlinx.coroutines.flow.i i0 = (kotlinx.coroutines.flow.i)this.L$0;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        androidx.datastore.preferences.core.e e0 = f.createEmpty();
                        this.L$0 = null;
                        this.label = 1;
                        return i0.emit(e0, this) == object1 ? object1 : L.INSTANCE;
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
        }), c0, object0));
    }

    default h getValueFlow(i i0, String s, Object object0) {
        h h0;
        A.checkNotNullParameter(i0, "<this>");
        A.checkNotNullParameter(s, "name");
        if(object0 instanceof Boolean) {
            h0 = this.getValueFlow(i0, g.booleanKey(s), object0);
            A.checkNotNull(h0, "null cannot be cast to non-null type kotlinx.coroutines.flow.Flow<T of net.daum.android.cafe.v5.data.base.BaseDataStore.getValueFlow>");
            return h0;
        }
        if(object0 instanceof Integer) {
            h0 = this.getValueFlow(i0, g.intKey(s), object0);
            A.checkNotNull(h0, "null cannot be cast to non-null type kotlinx.coroutines.flow.Flow<T of net.daum.android.cafe.v5.data.base.BaseDataStore.getValueFlow>");
            return h0;
        }
        if(object0 instanceof Long) {
            h0 = this.getValueFlow(i0, g.longKey(s), object0);
            A.checkNotNull(h0, "null cannot be cast to non-null type kotlinx.coroutines.flow.Flow<T of net.daum.android.cafe.v5.data.base.BaseDataStore.getValueFlow>");
            return h0;
        }
        if(object0 instanceof String) {
            h0 = this.getValueFlow(i0, g.stringKey(s), object0);
            A.checkNotNull(h0, "null cannot be cast to non-null type kotlinx.coroutines.flow.Flow<T of net.daum.android.cafe.v5.data.base.BaseDataStore.getValueFlow>");
            return h0;
        }
        return j.flowOf(object0);
    }

    default Object initDataMapForCache(i i0, d d0) {
        return BaseDataStore.initDataMapForCache$suspendImpl(this, i0, d0);
    }

    static Object initDataMapForCache$suspendImpl(BaseDataStore baseDataStore0, i i0, d d0) {
        Object object0 = j.firstOrNull(j.catch(i0.getData(), new q(null) {
            Object L$0;
            int label;

            {
                super(3, d0);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((kotlinx.coroutines.flow.i)object0), ((Throwable)object1), ((d)object2));
            }

            public final Object invoke(kotlinx.coroutines.flow.i i0, Throwable throwable0, d d0) {
                net.daum.android.cafe.v5.data.base.BaseDataStore.initDataMapForCache.2 baseDataStore$initDataMapForCache$20 = new net.daum.android.cafe.v5.data.base.BaseDataStore.initDataMapForCache.2(d0);
                baseDataStore$initDataMapForCache$20.L$0 = throwable0;
                return baseDataStore$initDataMapForCache$20.invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Throwable throwable0 = (Throwable)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                bc.a.e(throwable0);
                return L.INSTANCE;
            }
        }), d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    default Object migrateBooleanNames(i i0, String[] arr_s, String[] arr_s1, d d0) {
        return BaseDataStore.migrateBooleanNames$suspendImpl(this, i0, arr_s, arr_s1, d0);
    }

    static Object migrateBooleanNames$suspendImpl(BaseDataStore baseDataStore0, i i0, String[] arr_s, String[] arr_s1, d d0) {
        if(arr_s.length != arr_s1.length) {
            return L.INSTANCE;
        }
        Object object0 = PreferencesKt.edit(i0, new p(arr_s, arr_s1, null) {
            final String[] $newNames;
            final String[] $oldNames;
            Object L$0;
            int label;

            {
                this.$oldNames = arr_s;
                this.$newNames = arr_s1;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.data.base.BaseDataStore.migrateBooleanNames.2(this.$oldNames, this.$newNames, d0);
                d1.L$0 = object0;
                return d1;
            }

            public final Object invoke(MutablePreferences mutablePreferences0, d d0) {
                return ((net.daum.android.cafe.v5.data.base.BaseDataStore.migrateBooleanNames.2)this.create(mutablePreferences0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((MutablePreferences)object0), ((d)object1));
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                MutablePreferences mutablePreferences0 = (MutablePreferences)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                for(int v = 0; v < this.$oldNames.length; ++v) {
                    androidx.datastore.preferences.core.c c0 = g.booleanKey(this.$oldNames[v]);
                    if(mutablePreferences0.contains(c0)) {
                        boolean z = ((Boolean)mutablePreferences0.remove(c0)).booleanValue();
                        mutablePreferences0.set(g.booleanKey(this.$newNames[v]), O7.a.boxBoolean(z));
                    }
                }
                return L.INSTANCE;
            }
        }, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    default Object migrateIntNames(i i0, String[] arr_s, String[] arr_s1, d d0) {
        return BaseDataStore.migrateIntNames$suspendImpl(this, i0, arr_s, arr_s1, d0);
    }

    static Object migrateIntNames$suspendImpl(BaseDataStore baseDataStore0, i i0, String[] arr_s, String[] arr_s1, d d0) {
        if(arr_s.length != arr_s1.length) {
            return L.INSTANCE;
        }
        Object object0 = PreferencesKt.edit(i0, new p(arr_s, arr_s1, null) {
            final String[] $newNames;
            final String[] $oldNames;
            Object L$0;
            int label;

            {
                this.$oldNames = arr_s;
                this.$newNames = arr_s1;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.data.base.BaseDataStore.migrateIntNames.2(this.$oldNames, this.$newNames, d0);
                d1.L$0 = object0;
                return d1;
            }

            public final Object invoke(MutablePreferences mutablePreferences0, d d0) {
                return ((net.daum.android.cafe.v5.data.base.BaseDataStore.migrateIntNames.2)this.create(mutablePreferences0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((MutablePreferences)object0), ((d)object1));
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                MutablePreferences mutablePreferences0 = (MutablePreferences)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                for(int v = 0; v < this.$oldNames.length; ++v) {
                    androidx.datastore.preferences.core.c c0 = g.intKey(this.$oldNames[v]);
                    if(mutablePreferences0.contains(c0)) {
                        int v1 = ((Number)mutablePreferences0.remove(c0)).intValue();
                        mutablePreferences0.set(g.intKey(this.$newNames[v]), O7.a.boxInt(v1));
                    }
                }
                return L.INSTANCE;
            }
        }, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    default Object migrateLongNames(i i0, String[] arr_s, String[] arr_s1, d d0) {
        return BaseDataStore.migrateLongNames$suspendImpl(this, i0, arr_s, arr_s1, d0);
    }

    static Object migrateLongNames$suspendImpl(BaseDataStore baseDataStore0, i i0, String[] arr_s, String[] arr_s1, d d0) {
        if(arr_s.length != arr_s1.length) {
            return L.INSTANCE;
        }
        Object object0 = PreferencesKt.edit(i0, new p(arr_s, arr_s1, null) {
            final String[] $newNames;
            final String[] $oldNames;
            Object L$0;
            int label;

            {
                this.$oldNames = arr_s;
                this.$newNames = arr_s1;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.data.base.BaseDataStore.migrateLongNames.2(this.$oldNames, this.$newNames, d0);
                d1.L$0 = object0;
                return d1;
            }

            public final Object invoke(MutablePreferences mutablePreferences0, d d0) {
                return ((net.daum.android.cafe.v5.data.base.BaseDataStore.migrateLongNames.2)this.create(mutablePreferences0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((MutablePreferences)object0), ((d)object1));
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                MutablePreferences mutablePreferences0 = (MutablePreferences)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                for(int v = 0; v < this.$oldNames.length; ++v) {
                    androidx.datastore.preferences.core.c c0 = g.longKey(this.$oldNames[v]);
                    if(mutablePreferences0.contains(c0)) {
                        long v1 = ((Number)mutablePreferences0.remove(c0)).longValue();
                        mutablePreferences0.set(g.longKey(this.$newNames[v]), O7.a.boxLong(v1));
                    }
                }
                return L.INSTANCE;
            }
        }, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    default Object migrateStringNames(i i0, String[] arr_s, String[] arr_s1, d d0) {
        return BaseDataStore.migrateStringNames$suspendImpl(this, i0, arr_s, arr_s1, d0);
    }

    static Object migrateStringNames$suspendImpl(BaseDataStore baseDataStore0, i i0, String[] arr_s, String[] arr_s1, d d0) {
        if(arr_s.length != arr_s1.length) {
            return L.INSTANCE;
        }
        Object object0 = PreferencesKt.edit(i0, new p(arr_s, arr_s1, null) {
            final String[] $newNames;
            final String[] $oldNames;
            Object L$0;
            int label;

            {
                this.$oldNames = arr_s;
                this.$newNames = arr_s1;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.data.base.BaseDataStore.migrateStringNames.2(this.$oldNames, this.$newNames, d0);
                d1.L$0 = object0;
                return d1;
            }

            public final Object invoke(MutablePreferences mutablePreferences0, d d0) {
                return ((net.daum.android.cafe.v5.data.base.BaseDataStore.migrateStringNames.2)this.create(mutablePreferences0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((MutablePreferences)object0), ((d)object1));
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                MutablePreferences mutablePreferences0 = (MutablePreferences)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                for(int v = 0; v < this.$oldNames.length; ++v) {
                    androidx.datastore.preferences.core.c c0 = g.stringKey(this.$oldNames[v]);
                    if(mutablePreferences0.contains(c0)) {
                        String s = (String)mutablePreferences0.remove(c0);
                        mutablePreferences0.set(g.stringKey(this.$newNames[v]), s);
                    }
                }
                return L.INSTANCE;
            }
        }, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    default void put(i i0, String s, Object object0) {
        A.checkNotNullParameter(i0, "<this>");
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(object0, "value");
        ConcurrentHashMap concurrentHashMap0 = BaseDataStore.a(i0);
        e e0 = (e)concurrentHashMap0.get(s);
        if(e0 != null) {
            L0.cancel$default(e0, null, 1, null);
        }
        V v0 = this.getJobScope();
        if(v0 != null) {
            N0 n00 = l.launch$default(v0, null, null, new p(i0, s, object0, null) {
                final String $name;
                final i $this_put;
                final Object $value;
                int label;

                {
                    BaseDataStore.this = baseDataStore0;
                    this.$this_put = i0;
                    this.$name = s;
                    this.$value = object0;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    return new net.daum.android.cafe.v5.data.base.BaseDataStore.put.1.1(BaseDataStore.this, this.$this_put, this.$name, this.$value, d0);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((V)object0), ((d)object1));
                }

                public final Object invoke(V v0, d d0) {
                    return ((net.daum.android.cafe.v5.data.base.BaseDataStore.put.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    Object object1 = a.getCOROUTINE_SUSPENDED();
                    switch(this.label) {
                        case 0: {
                            r.throwOnFailure(object0);
                            this.label = 1;
                            return BaseDataStore.access$putAsync(BaseDataStore.this, this.$this_put, this.$name, this.$value, this) == object1 ? object1 : L.INSTANCE;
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
            }, 3, null);
            if(n00 != null) {
                A.checkNotNull(concurrentHashMap0);
                concurrentHashMap0.put(s, new e(n00, object0));
                n00.invokeOnCompletion(new net.daum.android.cafe.activity.setting.keyword.j(5, concurrentHashMap0, s));
            }
        }
    }

    default Object putValue(i i0, androidx.datastore.preferences.core.c c0, Object object0, d d0) {
        return BaseDataStore.putValue$suspendImpl(this, i0, c0, object0, d0);
    }

    static Object putValue$suspendImpl(BaseDataStore baseDataStore0, i i0, androidx.datastore.preferences.core.c c0, Object object0, d d0) {
        Object object1 = PreferencesKt.edit(i0, new p(c0, object0, null) {
            final androidx.datastore.preferences.core.c $key;
            final Object $value;
            Object L$0;
            int label;

            {
                this.$key = c0;
                this.$value = object0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.data.base.BaseDataStore.putValue.2(this.$key, this.$value, d0);
                d1.L$0 = object0;
                return d1;
            }

            public final Object invoke(MutablePreferences mutablePreferences0, d d0) {
                return ((net.daum.android.cafe.v5.data.base.BaseDataStore.putValue.2)this.create(mutablePreferences0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((MutablePreferences)object0), ((d)object1));
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                MutablePreferences mutablePreferences0 = (MutablePreferences)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                mutablePreferences0.set(this.$key, this.$value);
                return L.INSTANCE;
            }
        }, d0);
        return object1 == a.getCOROUTINE_SUSPENDED() ? object1 : L.INSTANCE;
    }

    default Object removeBoolean(i i0, String s, d d0) {
        return BaseDataStore.removeBoolean$suspendImpl(this, i0, s, d0);
    }

    static Object removeBoolean$suspendImpl(BaseDataStore baseDataStore0, i i0, String s, d d0) {
        Object object0 = PreferencesKt.edit(i0, new p(s, baseDataStore0, i0, null) {
            final String $name;
            final i $this_removeBoolean;
            Object L$0;
            int label;

            {
                this.$name = s;
                BaseDataStore.this = baseDataStore0;
                this.$this_removeBoolean = i0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.data.base.BaseDataStore.removeBoolean.2(this.$name, BaseDataStore.this, this.$this_removeBoolean, d0);
                d1.L$0 = object0;
                return d1;
            }

            public final Object invoke(MutablePreferences mutablePreferences0, d d0) {
                return ((net.daum.android.cafe.v5.data.base.BaseDataStore.removeBoolean.2)this.create(mutablePreferences0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((MutablePreferences)object0), ((d)object1));
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                MutablePreferences mutablePreferences0 = (MutablePreferences)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                androidx.datastore.preferences.core.c c0 = g.booleanKey(this.$name);
                if(mutablePreferences0.contains(c0)) {
                    mutablePreferences0.remove(c0);
                    BaseDataStore.access$removeCacheByName(BaseDataStore.this, this.$this_removeBoolean, this.$name);
                }
                return L.INSTANCE;
            }
        }, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    default Object removeInt(i i0, String s, d d0) {
        return BaseDataStore.removeInt$suspendImpl(this, i0, s, d0);
    }

    static Object removeInt$suspendImpl(BaseDataStore baseDataStore0, i i0, String s, d d0) {
        Object object0 = PreferencesKt.edit(i0, new p(s, baseDataStore0, i0, null) {
            final String $name;
            final i $this_removeInt;
            Object L$0;
            int label;

            {
                this.$name = s;
                BaseDataStore.this = baseDataStore0;
                this.$this_removeInt = i0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.data.base.BaseDataStore.removeInt.2(this.$name, BaseDataStore.this, this.$this_removeInt, d0);
                d1.L$0 = object0;
                return d1;
            }

            public final Object invoke(MutablePreferences mutablePreferences0, d d0) {
                return ((net.daum.android.cafe.v5.data.base.BaseDataStore.removeInt.2)this.create(mutablePreferences0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((MutablePreferences)object0), ((d)object1));
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                MutablePreferences mutablePreferences0 = (MutablePreferences)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                androidx.datastore.preferences.core.c c0 = g.intKey(this.$name);
                if(mutablePreferences0.contains(c0)) {
                    mutablePreferences0.remove(c0);
                    BaseDataStore.access$removeCacheByName(BaseDataStore.this, this.$this_removeInt, this.$name);
                }
                return L.INSTANCE;
            }
        }, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    default void removeString(i i0, String s) {
        A.checkNotNullParameter(i0, "<this>");
        A.checkNotNullParameter(s, "name");
        V v0 = this.getJobScope();
        if(v0 != null) {
            l.launch$default(v0, null, null, new p(s, this, null) {
                final String $name;
                final i $this_removeString;
                int label;

                {
                    this.$this_removeString = i0;
                    this.$name = s;
                    BaseDataStore.this = baseDataStore0;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    return new net.daum.android.cafe.v5.data.base.BaseDataStore.removeString.1(this.$this_removeString, this.$name, BaseDataStore.this, d0);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((V)object0), ((d)object1));
                }

                public final Object invoke(V v0, d d0) {
                    return ((net.daum.android.cafe.v5.data.base.BaseDataStore.removeString.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    Object object1 = a.getCOROUTINE_SUSPENDED();
                    switch(this.label) {
                        case 0: {
                            r.throwOnFailure(object0);
                            net.daum.android.cafe.v5.data.base.BaseDataStore.removeString.1.1 baseDataStore$removeString$1$10 = new p(BaseDataStore.this, this.$this_removeString, null) {
                                final String $name;
                                final i $this_removeString;
                                Object L$0;
                                int label;

                                {
                                    this.$name = s;
                                    BaseDataStore.this = baseDataStore0;
                                    this.$this_removeString = i0;
                                    super(2, d0);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final d create(Object object0, d d0) {
                                    d d1 = new net.daum.android.cafe.v5.data.base.BaseDataStore.removeString.1.1(this.$name, BaseDataStore.this, this.$this_removeString, d0);
                                    d1.L$0 = object0;
                                    return d1;
                                }

                                public final Object invoke(MutablePreferences mutablePreferences0, d d0) {
                                    return ((net.daum.android.cafe.v5.data.base.BaseDataStore.removeString.1.1)this.create(mutablePreferences0, d0)).invokeSuspend(L.INSTANCE);
                                }

                                @Override  // U7.p
                                public Object invoke(Object object0, Object object1) {
                                    return this.invoke(((MutablePreferences)object0), ((d)object1));
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object object0) {
                                    MutablePreferences mutablePreferences0 = (MutablePreferences)this.L$0;
                                    if(this.label != 0) {
                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                    }
                                    r.throwOnFailure(object0);
                                    androidx.datastore.preferences.core.c c0 = g.stringKey(this.$name);
                                    if(mutablePreferences0.contains(c0)) {
                                        mutablePreferences0.remove(c0);
                                        BaseDataStore.access$removeCacheByName(BaseDataStore.this, this.$this_removeString, this.$name);
                                    }
                                    return L.INSTANCE;
                                }
                            };
                            this.label = 1;
                            return PreferencesKt.edit(this.$this_removeString, baseDataStore$removeString$1$10, this) == object1 ? object1 : L.INSTANCE;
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
            }, 3, null);
        }
    }

    default void removeStrings(i i0, String[] arr_s) {
        A.checkNotNullParameter(i0, "<this>");
        A.checkNotNullParameter(arr_s, "names");
        V v0 = this.getJobScope();
        if(v0 != null) {
            l.launch$default(v0, null, null, new p(arr_s, this, null) {
                final String[] $names;
                final i $this_removeStrings;
                int label;

                {
                    this.$this_removeStrings = i0;
                    this.$names = arr_s;
                    BaseDataStore.this = baseDataStore0;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    return new net.daum.android.cafe.v5.data.base.BaseDataStore.removeStrings.1(this.$this_removeStrings, this.$names, BaseDataStore.this, d0);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((V)object0), ((d)object1));
                }

                public final Object invoke(V v0, d d0) {
                    return ((net.daum.android.cafe.v5.data.base.BaseDataStore.removeStrings.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    Object object1 = a.getCOROUTINE_SUSPENDED();
                    switch(this.label) {
                        case 0: {
                            r.throwOnFailure(object0);
                            net.daum.android.cafe.v5.data.base.BaseDataStore.removeStrings.1.1 baseDataStore$removeStrings$1$10 = new p(BaseDataStore.this, this.$this_removeStrings, null) {
                                final String[] $names;
                                final i $this_removeStrings;
                                Object L$0;
                                int label;

                                {
                                    this.$names = arr_s;
                                    BaseDataStore.this = baseDataStore0;
                                    this.$this_removeStrings = i0;
                                    super(2, d0);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final d create(Object object0, d d0) {
                                    d d1 = new net.daum.android.cafe.v5.data.base.BaseDataStore.removeStrings.1.1(this.$names, BaseDataStore.this, this.$this_removeStrings, d0);
                                    d1.L$0 = object0;
                                    return d1;
                                }

                                public final Object invoke(MutablePreferences mutablePreferences0, d d0) {
                                    return ((net.daum.android.cafe.v5.data.base.BaseDataStore.removeStrings.1.1)this.create(mutablePreferences0, d0)).invokeSuspend(L.INSTANCE);
                                }

                                @Override  // U7.p
                                public Object invoke(Object object0, Object object1) {
                                    return this.invoke(((MutablePreferences)object0), ((d)object1));
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object object0) {
                                    MutablePreferences mutablePreferences0 = (MutablePreferences)this.L$0;
                                    if(this.label != 0) {
                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                    }
                                    r.throwOnFailure(object0);
                                    String[] arr_s = this.$names;
                                    for(int v = 0; v < arr_s.length; ++v) {
                                        String s = arr_s[v];
                                        androidx.datastore.preferences.core.c c0 = g.stringKey(s);
                                        if(mutablePreferences0.contains(c0)) {
                                            mutablePreferences0.remove(c0);
                                            BaseDataStore.access$removeCacheByName(BaseDataStore.this, this.$this_removeStrings, s);
                                        }
                                    }
                                    return L.INSTANCE;
                                }
                            };
                            this.label = 1;
                            return PreferencesKt.edit(this.$this_removeStrings, baseDataStore$removeStrings$1$10, this) == object1 ? object1 : L.INSTANCE;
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
            }, 3, null);
        }
    }
}

