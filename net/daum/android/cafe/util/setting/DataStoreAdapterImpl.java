package net.daum.android.cafe.util.setting;

import I8.a;
import Tb.e;
import U7.p;
import androidx.datastore.core.i;
import androidx.datastore.preferences.core.c;
import androidx.datastore.preferences.core.g;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.collections.h0;
import kotlin.collections.s0;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.L;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.flow.P;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.f0;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.j;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.l;
import net.daum.android.cafe.MainApplication;

public final class DataStoreAdapterImpl implements b {
    public static final int $stable = 8;
    public final i a;
    public final String b;
    public final int c;
    public final L d;
    public final V e;
    public final c f;
    public final kotlinx.serialization.b g;
    public final P h;
    public final N0 i;

    public DataStoreAdapterImpl(i i0, V v0, kotlinx.serialization.b b0, String s, int v1) {
        A.checkNotNullParameter(i0, "dataStore");
        A.checkNotNullParameter(v0, "applicationScope");
        A.checkNotNullParameter(b0, "serializer");
        A.checkNotNullParameter(s, "keyName");
        super();
        this.a = i0;
        this.b = s;
        this.c = v1;
        L l0 = j0.getIO().limitedParallelism(1);
        this.d = l0;
        V v2 = W.CoroutineScope(v0.getCoroutineContext().plus(l0));
        this.e = v2;
        this.f = g.stringKey(s);
        this.g = a.ListSerializer(b0);
        this.h = f0.MutableStateFlow(h0.emptyList());
        this.i = l.launch$default(v2, null, null, new p(null) {
            int label;

            {
                DataStoreAdapterImpl.this = dataStoreAdapterImpl0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.util.setting.DataStoreAdapterImpl.1(DataStoreAdapterImpl.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.util.setting.DataStoreAdapterImpl.1)this.create(v0, d0)).invokeSuspend(kotlin.L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        return DataStoreAdapterImpl.access$fetch(DataStoreAdapterImpl.this, this) == object1 ? object1 : kotlin.L.INSTANCE;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return kotlin.L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 3, null);
    }

    public final Object a(List list0, d d0) {
        DataStoreAdapterImpl.update.1 dataStoreAdapterImpl$update$10;
        if(d0 instanceof DataStoreAdapterImpl.update.1) {
            dataStoreAdapterImpl$update$10 = (DataStoreAdapterImpl.update.1)d0;
            int v = dataStoreAdapterImpl$update$10.label;
            if((v & 0x80000000) == 0) {
                dataStoreAdapterImpl$update$10 = new DataStoreAdapterImpl.update.1(this, d0);
            }
            else {
                dataStoreAdapterImpl$update$10.label = v ^ 0x80000000;
            }
        }
        else {
            dataStoreAdapterImpl$update$10 = new DataStoreAdapterImpl.update.1(this, d0);
        }
        Object object0 = dataStoreAdapterImpl$update$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(dataStoreAdapterImpl$update$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                dataStoreAdapterImpl$update$10.L$0 = list0;
                dataStoreAdapterImpl$update$10.label = 1;
                if(((StateFlowImpl)this.h).emit(list0, dataStoreAdapterImpl$update$10) == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                list0 = (List)dataStoreAdapterImpl$update$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            case 2: {
                List list1 = (List)dataStoreAdapterImpl$update$10.L$0;
                r.throwOnFailure(object0);
                return kotlin.L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        String s = e.getJSON_SPEC().encodeToString(this.g, list0);
        dataStoreAdapterImpl$update$10.L$0 = null;
        dataStoreAdapterImpl$update$10.label = 2;
        return UserDataStoreManager.INSTANCE.putValue(this.a, this.f, s, dataStoreAdapterImpl$update$10) == object1 ? object1 : kotlin.L.INSTANCE;
    }

    public static final Object access$fetch(DataStoreAdapterImpl dataStoreAdapterImpl0, d d0) {
        List list2;
        Object object2;
        DataStoreAdapterImpl.fetch.1 dataStoreAdapterImpl$fetch$10;
        dataStoreAdapterImpl0.getClass();
        if(d0 instanceof DataStoreAdapterImpl.fetch.1) {
            dataStoreAdapterImpl$fetch$10 = (DataStoreAdapterImpl.fetch.1)d0;
            int v = dataStoreAdapterImpl$fetch$10.label;
            if((v & 0x80000000) == 0) {
                dataStoreAdapterImpl$fetch$10 = new DataStoreAdapterImpl.fetch.1(dataStoreAdapterImpl0, d0);
            }
            else {
                dataStoreAdapterImpl$fetch$10.label = v ^ 0x80000000;
            }
        }
        else {
            dataStoreAdapterImpl$fetch$10 = new DataStoreAdapterImpl.fetch.1(dataStoreAdapterImpl0, d0);
        }
        Object object0 = dataStoreAdapterImpl$fetch$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(dataStoreAdapterImpl$fetch$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                h h0 = UserDataStoreManager.INSTANCE.getValueFlow(dataStoreAdapterImpl0.a, dataStoreAdapterImpl0.f, "");
                dataStoreAdapterImpl$fetch$10.label = 1;
                object0 = j.first(h0, dataStoreAdapterImpl$fetch$10);
                if(object0 != object1) {
                    goto label_25;
                }
                break;
            }
            case 1: {
                r.throwOnFailure(object0);
            label_25:
                String s1 = (String)object0;
                if(s1.length() > 0) {
                    try {
                        object2 = Result.constructor-impl(((List)e.getJSON_SPEC().decodeFromString(dataStoreAdapterImpl0.g, s1)));
                    }
                    catch(Throwable throwable0) {
                        object2 = Result.constructor-impl(r.createFailure(throwable0));
                    }
                    List list1 = h0.emptyList();
                    if(Result.isFailure-impl(object2)) {
                        object2 = list1;
                    }
                    list2 = (List)object2;
                }
                else {
                    list2 = h0.emptyList();
                }
                dataStoreAdapterImpl$fetch$10.L$0 = null;
                dataStoreAdapterImpl$fetch$10.L$1 = null;
                dataStoreAdapterImpl$fetch$10.label = 2;
                if(((StateFlowImpl)dataStoreAdapterImpl0.h).emit(list2, dataStoreAdapterImpl$fetch$10) != object1) {
                    return kotlin.L.INSTANCE;
                }
                break;
            }
            case 2: {
                List list0 = (List)dataStoreAdapterImpl$fetch$10.L$1;
                String s = (String)dataStoreAdapterImpl$fetch$10.L$0;
                r.throwOnFailure(object0);
                return kotlin.L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        return object1;
    }

    public static final int access$getLimit$p(DataStoreAdapterImpl dataStoreAdapterImpl0) {
        return dataStoreAdapterImpl0.c;
    }

    public static final String access$migrationKey(DataStoreAdapterImpl dataStoreAdapterImpl0, String s) {
        String s1 = s == null ? null : dataStoreAdapterImpl0.b + "_" + s;
        return s1 == null ? dataStoreAdapterImpl0.b : s1;
    }

    @Override  // net.daum.android.cafe.util.setting.b
    public Object find(U7.l l0, d d0) {
        net.daum.android.cafe.util.setting.DataStoreAdapterImpl.find.2 dataStoreAdapterImpl$find$20 = new p(l0, null) {
            final U7.l $predicate;
            int label;

            {
                DataStoreAdapterImpl.this = dataStoreAdapterImpl0;
                this.$predicate = l0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.util.setting.DataStoreAdapterImpl.find.2(DataStoreAdapterImpl.this, this.$predicate, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.util.setting.DataStoreAdapterImpl.find.2)this.create(v0, d0)).invokeSuspend(kotlin.L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                Iterable iterable0 = (Iterable)((StateFlowImpl)DataStoreAdapterImpl.this.h).getValue();
                U7.l l0 = this.$predicate;
                for(Object object1: iterable0) {
                    if(((Boolean)l0.invoke(object1)).booleanValue()) {
                        return object1;
                    }
                    if(false) {
                        break;
                    }
                }
                return null;
            }
        };
        return kotlinx.coroutines.j.withContext(this.d, dataStoreAdapterImpl$find$20, d0);
    }

    @Override  // net.daum.android.cafe.util.setting.b
    public Object get(String s, d d0) {
        net.daum.android.cafe.util.setting.DataStoreAdapterImpl.get.2 dataStoreAdapterImpl$get$20 = new p(s, null) {
            final String $key;
            int label;

            {
                DataStoreAdapterImpl.this = dataStoreAdapterImpl0;
                this.$key = s;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.util.setting.DataStoreAdapterImpl.get.2(DataStoreAdapterImpl.this, this.$key, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.util.setting.DataStoreAdapterImpl.get.2)this.create(v0, d0)).invokeSuspend(kotlin.L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                Iterable iterable0 = (Iterable)((StateFlowImpl)DataStoreAdapterImpl.this.h).getValue();
                String s = this.$key;
                for(Object object1: iterable0) {
                    if(A.areEqual(((net.daum.android.cafe.util.setting.e)object1).getKey(), s)) {
                        return object1;
                    }
                    if(false) {
                        break;
                    }
                }
                return null;
            }
        };
        return kotlinx.coroutines.j.withContext(this.d, dataStoreAdapterImpl$get$20, d0);
    }

    @Override  // net.daum.android.cafe.util.setting.b
    public h getAll() {
        return new net.daum.android.cafe.util.setting.d(this.h, this);
    }

    @Override  // net.daum.android.cafe.util.setting.b
    public Object insertAll(List list0, InsertPolicy insertPolicy0, d d0) {
        Set set0 = s0.toMutableSet(((Iterable)((StateFlowImpl)this.h).getValue()));
        A.checkNotNullParameter(set0, "it");
        set0.addAll(list0);
        List list1 = s0.toList(set0);
        int v = this.c;
        if(list1.size() >= v) {
            switch(net.daum.android.cafe.util.setting.c.$EnumSwitchMapping$0[insertPolicy0.ordinal()]) {
                case 1: {
                    if(list1.size() > v) {
                        throw new CancellationException("List size is over limit.");
                    }
                    break;
                }
                case 2: {
                    list1 = s0.takeLast(list1, v);
                    break;
                }
                case 3: {
                    list1 = s0.take(list1, v);
                    break;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
        }
        Object object0 = this.a(list1, d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : kotlin.L.INSTANCE;
    }

    @Override  // net.daum.android.cafe.util.setting.b
    public Object insertOrReplace(net.daum.android.cafe.util.setting.e e0, InsertPolicy insertPolicy0, d d0) {
        net.daum.android.cafe.util.setting.DataStoreAdapterImpl.insertOrReplace.1 dataStoreAdapterImpl$insertOrReplace$10;
        if(d0 instanceof net.daum.android.cafe.util.setting.DataStoreAdapterImpl.insertOrReplace.1) {
            dataStoreAdapterImpl$insertOrReplace$10 = (net.daum.android.cafe.util.setting.DataStoreAdapterImpl.insertOrReplace.1)d0;
            int v = dataStoreAdapterImpl$insertOrReplace$10.label;
            if((v & 0x80000000) == 0) {
                dataStoreAdapterImpl$insertOrReplace$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    int label;
                    Object result;

                    {
                        DataStoreAdapterImpl.this = dataStoreAdapterImpl0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return DataStoreAdapterImpl.this.insertOrReplace(null, null, this);
                    }
                };
            }
            else {
                dataStoreAdapterImpl$insertOrReplace$10.label = v ^ 0x80000000;
            }
        }
        else {
            dataStoreAdapterImpl$insertOrReplace$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                int label;
                Object result;

                {
                    DataStoreAdapterImpl.this = dataStoreAdapterImpl0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return DataStoreAdapterImpl.this.insertOrReplace(null, null, this);
                }
            };
        }
        Object object0 = dataStoreAdapterImpl$insertOrReplace$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(dataStoreAdapterImpl$insertOrReplace$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                String s = e0.getKey();
                dataStoreAdapterImpl$insertOrReplace$10.L$0 = e0;
                dataStoreAdapterImpl$insertOrReplace$10.L$1 = insertPolicy0;
                dataStoreAdapterImpl$insertOrReplace$10.label = 1;
                if(this.remove(s, dataStoreAdapterImpl$insertOrReplace$10) == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                insertPolicy0 = (InsertPolicy)dataStoreAdapterImpl$insertOrReplace$10.L$1;
                e0 = (net.daum.android.cafe.util.setting.e)dataStoreAdapterImpl$insertOrReplace$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            case 2: {
                InsertPolicy insertPolicy1 = (InsertPolicy)dataStoreAdapterImpl$insertOrReplace$10.L$1;
                net.daum.android.cafe.util.setting.e e1 = (net.daum.android.cafe.util.setting.e)dataStoreAdapterImpl$insertOrReplace$10.L$0;
                r.throwOnFailure(object0);
                return kotlin.L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        List list0 = kotlin.collections.f0.listOf(e0);
        dataStoreAdapterImpl$insertOrReplace$10.L$0 = null;
        dataStoreAdapterImpl$insertOrReplace$10.L$1 = null;
        dataStoreAdapterImpl$insertOrReplace$10.label = 2;
        return this.insertAll(list0, insertPolicy0, dataStoreAdapterImpl$insertOrReplace$10) == object1 ? object1 : kotlin.L.INSTANCE;
    }

    public final void onMigration(String s, U7.l l0) {
        A.checkNotNullParameter(l0, "doMigration");
        net.daum.android.cafe.util.setting.DataStoreAdapterImpl.onMigration.1 dataStoreAdapterImpl$onMigration$10 = new p(s, l0, null) {
            final String $appendKeyName;
            final U7.l $doMigration;
            Object L$0;
            int label;

            {
                DataStoreAdapterImpl.this = dataStoreAdapterImpl0;
                this.$appendKeyName = s;
                this.$doMigration = l0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.util.setting.DataStoreAdapterImpl.onMigration.1(DataStoreAdapterImpl.this, this.$appendKeyName, this.$doMigration, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.util.setting.DataStoreAdapterImpl.onMigration.1)this.create(v0, d0)).invokeSuspend(kotlin.L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                String s1;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        if(DataStoreAdapterImpl.this.i.join(this) == object1) {
                            return object1;
                        }
                        break;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        break;
                    }
                    case 2: {
                        s1 = (String)this.L$0;
                        r.throwOnFailure(object0);
                        goto label_26;
                    }
                    case 3: {
                        s1 = (String)this.L$0;
                        r.throwOnFailure(object0);
                        goto label_31;
                    }
                    case 4: {
                        String s = (String)this.L$0;
                        r.throwOnFailure(object0);
                        return kotlin.L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                String s2 = DataStoreAdapterImpl.access$migrationKey(DataStoreAdapterImpl.this, this.$appendKeyName);
                this.L$0 = s2;
                this.label = 2;
                Object object2 = SettingManager.INSTANCE.isMigrationCompleteForKey(s2, this);
                if(object2 == object1) {
                    return object1;
                }
                s1 = s2;
                object0 = object2;
            label_26:
                if(!((Boolean)object0).booleanValue() && !MainApplication.Companion.getInstance().isFirstInstall()) {
                    this.L$0 = s1;
                    this.label = 3;
                    if(this.$doMigration.invoke(this) == object1) {
                        return object1;
                    }
                label_31:
                    this.L$0 = null;
                    this.label = 4;
                    if(SettingManager.INSTANCE.completeMigrationForKey(s1, this) == object1) {
                        return object1;
                    }
                }
                return kotlin.L.INSTANCE;
            }
        };
        l.launch$default(this.e, null, null, dataStoreAdapterImpl$onMigration$10, 3, null);
    }

    public static void onMigration$default(DataStoreAdapterImpl dataStoreAdapterImpl0, String s, U7.l l0, int v, Object object0) {
        if((v & 1) != 0) {
            s = null;
        }
        dataStoreAdapterImpl0.onMigration(s, l0);
    }

    @Override  // net.daum.android.cafe.util.setting.b
    public Object remove(String s, d d0) {
        Iterable iterable0 = (Iterable)((StateFlowImpl)this.h).getValue();
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: iterable0) {
            if(!A.areEqual(((net.daum.android.cafe.util.setting.e)object0).getKey(), s)) {
                arrayList0.add(object0);
            }
        }
        Object object1 = this.a(arrayList0, d0);
        return object1 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object1 : kotlin.L.INSTANCE;
    }

    @Override  // net.daum.android.cafe.util.setting.b
    public Object removeAll(U7.l l0, d d0) {
        net.daum.android.cafe.util.setting.DataStoreAdapterImpl.removeAll.2 dataStoreAdapterImpl$removeAll$20 = new p(this, null) {
            final U7.l $predicate;
            Object L$0;
            int label;

            {
                this.$predicate = l0;
                DataStoreAdapterImpl.this = dataStoreAdapterImpl0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.util.setting.DataStoreAdapterImpl.removeAll.2(this.$predicate, DataStoreAdapterImpl.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.util.setting.DataStoreAdapterImpl.removeAll.2)this.create(v0, d0)).invokeSuspend(kotlin.L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        if(this.$predicate == null) {
                            this.label = 1;
                            if(DataStoreAdapterImpl.this.a(h0.emptyList(), this) == object1) {
                                return object1;
                            }
                        }
                        else {
                            Iterable iterable0 = (Iterable)((StateFlowImpl)DataStoreAdapterImpl.this.h).getValue();
                            U7.l l0 = this.$predicate;
                            ArrayList arrayList0 = new ArrayList();
                            for(Object object2: iterable0) {
                                if(!((Boolean)l0.invoke(object2)).booleanValue()) {
                                    arrayList0.add(object2);
                                }
                            }
                            this.L$0 = null;
                            this.label = 2;
                            if(DataStoreAdapterImpl.this.a(arrayList0, this) == object1) {
                                return object1;
                            }
                        }
                        return kotlin.L.INSTANCE;
                    }
                    case 1: {
                        break;
                    }
                    case 2: {
                        List list0 = (List)this.L$0;
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                r.throwOnFailure(object0);
                return kotlin.L.INSTANCE;
            }
        };
        Object object0 = kotlinx.coroutines.j.withContext(this.d, dataStoreAdapterImpl$removeAll$20, d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : kotlin.L.INSTANCE;
    }

    @Override  // net.daum.android.cafe.util.setting.b
    public void runWithScope(U7.l l0) {
        A.checkNotNullParameter(l0, "initAction");
        net.daum.android.cafe.util.setting.DataStoreAdapterImpl.runWithScope.1 dataStoreAdapterImpl$runWithScope$10 = new p(null) {
            final U7.l $initAction;
            int label;

            {
                this.$initAction = l0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.util.setting.DataStoreAdapterImpl.runWithScope.1(this.$initAction, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.util.setting.DataStoreAdapterImpl.runWithScope.1)this.create(v0, d0)).invokeSuspend(kotlin.L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        return this.$initAction.invoke(this) == object1 ? object1 : kotlin.L.INSTANCE;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return kotlin.L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        };
        l.launch$default(this.e, null, null, dataStoreAdapterImpl$runWithScope$10, 3, null);
    }
}

