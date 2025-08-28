package androidx.datastore.core;

import U7.p;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.BooleanRef;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.r;
import kotlinx.coroutines.sync.b;

public final class DataStoreImpl.InitDataStore.doRun.initData.1.api.1 implements t {
    public final b a;
    public final Ref.BooleanRef b;
    public final Ref.ObjectRef c;
    public final DataStoreImpl d;

    public DataStoreImpl.InitDataStore.doRun.initData.1.api.1(b b0, Ref.BooleanRef ref$BooleanRef0, Ref.ObjectRef ref$ObjectRef0, DataStoreImpl dataStoreImpl0) {
        super();
        this.a = b0;
        this.b = ref$BooleanRef0;
        this.c = ref$ObjectRef0;
        this.d = dataStoreImpl0;
    }

    @Override  // androidx.datastore.core.t
    public Object updateData(p p0, d d0) {
        Object object4;
        DataStoreImpl dataStoreImpl2;
        b b3;
        b b2;
        Object object2;
        Ref.ObjectRef ref$ObjectRef1;
        Ref.BooleanRef ref$BooleanRef1;
        DataStoreImpl dataStoreImpl0;
        b b0;
        androidx.datastore.core.DataStoreImpl.InitDataStore.doRun.initData.1.api.1.updateData.1 dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$10;
        if(d0 instanceof androidx.datastore.core.DataStoreImpl.InitDataStore.doRun.initData.1.api.1.updateData.1) {
            dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$10 = (androidx.datastore.core.DataStoreImpl.InitDataStore.doRun.initData.1.api.1.updateData.1)d0;
            int v = dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$10.label;
            if((v & 0x80000000) == 0) {
                dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    Object L$4;
                    int label;
                    Object result;

                    {
                        DataStoreImpl.InitDataStore.doRun.initData.1.api.1.this = dataStoreImpl$InitDataStore$doRun$initData$1$api$10;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return DataStoreImpl.InitDataStore.doRun.initData.1.api.1.this.updateData(null, this);
                    }
                };
            }
            else {
                dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$10.label = v ^ 0x80000000;
            }
        }
        else {
            dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                int label;
                Object result;

                {
                    DataStoreImpl.InitDataStore.doRun.initData.1.api.1.this = dataStoreImpl$InitDataStore$doRun$initData$1$api$10;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return DataStoreImpl.InitDataStore.doRun.initData.1.api.1.this.updateData(null, this);
                }
            };
        }
        Object object0 = dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$10.L$0 = p0;
                b0 = this.a;
                dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$10.L$1 = b0;
                Ref.BooleanRef ref$BooleanRef0 = this.b;
                dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$10.L$2 = ref$BooleanRef0;
                Ref.ObjectRef ref$ObjectRef0 = this.c;
                dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$10.L$3 = ref$ObjectRef0;
                dataStoreImpl0 = this.d;
                dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$10.L$4 = dataStoreImpl0;
                dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$10.label = 1;
                if(b0.lock(null, dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$10) == object1) {
                    return object1;
                }
                ref$BooleanRef1 = ref$BooleanRef0;
                ref$ObjectRef1 = ref$ObjectRef0;
                goto label_38;
            }
            case 1: {
                DataStoreImpl dataStoreImpl1 = (DataStoreImpl)dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$10.L$4;
                ref$ObjectRef1 = (Ref.ObjectRef)dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$10.L$3;
                ref$BooleanRef1 = (Ref.BooleanRef)dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$10.L$2;
                b b1 = (b)dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$10.L$1;
                p p1 = (p)dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$10.L$0;
                r.throwOnFailure(object0);
                b0 = b1;
                dataStoreImpl0 = dataStoreImpl1;
                p0 = p1;
                try {
                label_38:
                    if(ref$BooleanRef1.element) {
                        throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.");
                    }
                    dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$10.L$0 = b0;
                    dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$10.L$1 = ref$ObjectRef1;
                    dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$10.L$2 = dataStoreImpl0;
                    dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$10.L$3 = null;
                    dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$10.L$4 = null;
                    dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$10.label = 2;
                    object2 = p0.invoke(ref$ObjectRef1.element, dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$10);
                }
                catch(Throwable throwable0) {
                    b2 = b0;
                    break;
                }
                if(object2 == object1) {
                    return object1;
                }
                b3 = b0;
                object0 = object2;
                dataStoreImpl2 = dataStoreImpl0;
                goto label_61;
            }
            case 2: {
                dataStoreImpl2 = (DataStoreImpl)dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$10.L$2;
                ref$ObjectRef1 = (Ref.ObjectRef)dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$10.L$1;
                b3 = (b)dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$10.L$0;
                try {
                    r.throwOnFailure(object0);
                label_61:
                    if(A.areEqual(object0, ref$ObjectRef1.element)) {
                        b2 = b3;
                    }
                    else {
                        dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$10.L$0 = b3;
                        dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$10.L$1 = ref$ObjectRef1;
                        dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$10.L$2 = object0;
                        dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$10.label = 3;
                        if(dataStoreImpl2.writeData$datastore_core_release(object0, false, dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$10) == object1) {
                            return object1;
                        }
                        b2 = b3;
                        ref$ObjectRef1.element = object0;
                    }
                    object4 = ref$ObjectRef1.element;
                    goto label_88;
                }
                catch(Throwable throwable0) {
                    b2 = b3;
                    break;
                }
                return object1;
            }
            case 3: {
                Object object3 = dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$10.L$2;
                Ref.ObjectRef ref$ObjectRef2 = (Ref.ObjectRef)dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$10.L$1;
                b2 = (b)dataStoreImpl$InitDataStore$doRun$initData$1$api$1$updateData$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    ref$ObjectRef2.element = object3;
                    ref$ObjectRef1 = ref$ObjectRef2;
                    object4 = ref$ObjectRef1.element;
                    goto label_88;
                }
                catch(Throwable throwable0) {
                }
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        b2.unlock(null);
        throw throwable0;
    label_88:
        b2.unlock(null);
        return object4;
    }
}

