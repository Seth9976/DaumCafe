package androidx.datastore.core;

import O7.d;
import U7.l;
import U7.p;
import java.util.Iterator;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Ref.BooleanRef;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.r;
import kotlinx.coroutines.sync.MutexKt;
import kotlinx.coroutines.sync.b;

@d(c = "androidx.datastore.core.DataStoreImpl$InitDataStore$doRun$initData$1", f = "DataStoreImpl.kt", i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2}, l = {437, 458, 546, 468}, m = "invokeSuspend", n = {"updateLock", "initializationComplete", "currentData", "updateLock", "initializationComplete", "currentData", "api", "initializationComplete", "currentData", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2"})
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001A\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"T", "Landroidx/datastore/core/f;", "<anonymous>", "()Landroidx/datastore/core/f;"}, k = 3, mv = {1, 8, 0})
final class DataStoreImpl.InitDataStore.doRun.initData.1 extends SuspendLambda implements l {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;

    public DataStoreImpl.InitDataStore.doRun.initData.1(DataStoreImpl dataStoreImpl0, androidx.datastore.core.l l0, kotlin.coroutines.d d0) {
        DataStoreImpl.this = dataStoreImpl0;
        androidx.datastore.core.l.this = l0;
        super(1, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(kotlin.coroutines.d d0) {
        return new DataStoreImpl.InitDataStore.doRun.initData.1(DataStoreImpl.this, androidx.datastore.core.l.this, d0);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((kotlin.coroutines.d)object0));
    }

    public final Object invoke(kotlin.coroutines.d d0) {
        return ((DataStoreImpl.InitDataStore.doRun.initData.1)this.create(d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object2;
        Ref.BooleanRef ref$BooleanRef0;
        Ref.ObjectRef ref$ObjectRef0;
        b b0;
        b b1;
        Ref.BooleanRef ref$BooleanRef1;
        Ref.ObjectRef ref$ObjectRef1;
        DataStoreImpl.InitDataStore.doRun.initData.1.api.1 dataStoreImpl$InitDataStore$doRun$initData$1$api$10;
        Iterator iterator0;
        b b2;
        Ref.BooleanRef ref$BooleanRef2;
        Ref.ObjectRef ref$ObjectRef3;
        Ref.ObjectRef ref$ObjectRef2;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        int v = 0;
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                b2 = MutexKt.Mutex$default(false, 1, null);
                ref$BooleanRef2 = new Ref.BooleanRef();
                ref$ObjectRef2 = new Ref.ObjectRef();
                this.L$0 = b2;
                this.L$1 = ref$BooleanRef2;
                this.L$2 = ref$ObjectRef2;
                this.L$3 = ref$ObjectRef2;
                this.label = 1;
                object0 = DataStoreImpl.access$readDataOrHandleCorruption(DataStoreImpl.this, true, this);
                if(object0 == object1) {
                    return object1;
                }
                ref$ObjectRef3 = ref$ObjectRef2;
            label_39:
                ref$ObjectRef2.element = ((f)object0).getValue();
                DataStoreImpl.InitDataStore.doRun.initData.1.api.1 dataStoreImpl$InitDataStore$doRun$initData$1$api$11 = new DataStoreImpl.InitDataStore.doRun.initData.1.api.1(b2, ref$BooleanRef2, ref$ObjectRef3, DataStoreImpl.this);
                List list0 = androidx.datastore.core.l.access$getInitTasks$p(androidx.datastore.core.l.this);
                if(list0 == null) {
                    ref$BooleanRef0 = ref$BooleanRef2;
                    b0 = b2;
                }
                else {
                    b1 = b2;
                    ref$BooleanRef1 = ref$BooleanRef2;
                    ref$ObjectRef1 = ref$ObjectRef3;
                    dataStoreImpl$InitDataStore$doRun$initData$1$api$10 = dataStoreImpl$InitDataStore$doRun$initData$1$api$11;
                    iterator0 = list0.iterator();
                label_48:
                    while(iterator0.hasNext()) {
                        Object object3 = iterator0.next();
                        this.L$0 = b1;
                        this.L$1 = ref$BooleanRef1;
                        this.L$2 = ref$ObjectRef1;
                        this.L$3 = dataStoreImpl$InitDataStore$doRun$initData$1$api$10;
                        this.L$4 = iterator0;
                        this.label = 2;
                        if(((p)object3).invoke(dataStoreImpl$InitDataStore$doRun$initData$1$api$10, this) == object1) {
                            return object1;
                        }
                        if(false) {
                            break;
                        }
                    }
                    ref$ObjectRef3 = ref$ObjectRef1;
                    ref$BooleanRef0 = ref$BooleanRef1;
                    b0 = b1;
                }
                break;
            }
            case 1: {
                ref$ObjectRef2 = (Ref.ObjectRef)this.L$3;
                ref$ObjectRef3 = (Ref.ObjectRef)this.L$2;
                ref$BooleanRef2 = (Ref.BooleanRef)this.L$1;
                b2 = (b)this.L$0;
                r.throwOnFailure(object0);
                goto label_39;
            }
            case 2: {
                iterator0 = (Iterator)this.L$4;
                dataStoreImpl$InitDataStore$doRun$initData$1$api$10 = (DataStoreImpl.InitDataStore.doRun.initData.1.api.1)this.L$3;
                ref$ObjectRef1 = (Ref.ObjectRef)this.L$2;
                ref$BooleanRef1 = (Ref.BooleanRef)this.L$1;
                b1 = (b)this.L$0;
                r.throwOnFailure(object0);
                goto label_48;
            }
            case 3: {
                b0 = (b)this.L$2;
                ref$ObjectRef0 = (Ref.ObjectRef)this.L$1;
                ref$BooleanRef0 = (Ref.BooleanRef)this.L$0;
                r.throwOnFailure(object0);
                goto label_75;
            }
            case 4: {
                int v1 = this.I$0;
                object2 = this.L$0;
                r.throwOnFailure(object0);
                return new f(object2, v1, ((Number)object0).intValue());
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        androidx.datastore.core.l.access$setInitTasks$p(androidx.datastore.core.l.this, null);
        this.L$0 = ref$BooleanRef0;
        this.L$1 = ref$ObjectRef3;
        this.L$2 = b0;
        this.L$3 = null;
        this.L$4 = null;
        this.label = 3;
        if(b0.lock(null, this) == object1) {
            return object1;
        }
        ref$ObjectRef0 = ref$ObjectRef3;
    label_75:
        ref$BooleanRef0.element = true;
        b0.unlock(null);
        object2 = ref$ObjectRef0.element;
        if(object2 != null) {
            v = object2.hashCode();
        }
        u u0 = DataStoreImpl.access$getCoordinator(DataStoreImpl.this);
        this.L$0 = object2;
        this.L$1 = null;
        this.L$2 = null;
        this.I$0 = v;
        this.label = 4;
        object0 = u0.getVersion(this);
        return object0 == object1 ? object1 : new f(object2, v, ((Number)object0).intValue());
    }
}

