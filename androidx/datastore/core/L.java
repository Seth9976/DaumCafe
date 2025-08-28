package androidx.datastore.core;

import java.util.List;
import kotlin.L;
import kotlin.collections.s0;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.r;

public final class l extends RunOnce {
    public List c;
    public final DataStoreImpl d;

    public l(DataStoreImpl dataStoreImpl0, List list0) {
        A.checkNotNullParameter(list0, "initTasksList");
        this.d = dataStoreImpl0;
        super();
        this.c = s0.toList(list0);
    }

    @Override  // androidx.datastore.core.RunOnce
    public final Object a(ContinuationImpl continuationImpl0) {
        l l0;
        DataStoreImpl.InitDataStore.doRun.1 dataStoreImpl$InitDataStore$doRun$10;
        if(continuationImpl0 instanceof DataStoreImpl.InitDataStore.doRun.1) {
            dataStoreImpl$InitDataStore$doRun$10 = (DataStoreImpl.InitDataStore.doRun.1)continuationImpl0;
            int v = dataStoreImpl$InitDataStore$doRun$10.label;
            if((v & 0x80000000) == 0) {
                dataStoreImpl$InitDataStore$doRun$10 = new DataStoreImpl.InitDataStore.doRun.1(this, continuationImpl0);
            }
            else {
                dataStoreImpl$InitDataStore$doRun$10.label = v ^ 0x80000000;
            }
        }
        else {
            dataStoreImpl$InitDataStore$doRun$10 = new DataStoreImpl.InitDataStore.doRun.1(this, continuationImpl0);
        }
        Object object0 = dataStoreImpl$InitDataStore$doRun$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(dataStoreImpl$InitDataStore$doRun$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                List list0 = this.c;
                DataStoreImpl dataStoreImpl0 = this.d;
                if(list0 == null) {
                label_28:
                    dataStoreImpl$InitDataStore$doRun$10.L$0 = this;
                    dataStoreImpl$InitDataStore$doRun$10.label = 1;
                    object0 = DataStoreImpl.access$readDataOrHandleCorruption(dataStoreImpl0, false, dataStoreImpl$InitDataStore$doRun$10);
                    if(object0 == object1) {
                        return object1;
                    }
                    l0 = this;
                }
                else {
                    A.checkNotNull(list0);
                    if(!list0.isEmpty()) {
                        u u0 = dataStoreImpl0.a();
                        DataStoreImpl.InitDataStore.doRun.initData.1 dataStoreImpl$InitDataStore$doRun$initData$10 = new DataStoreImpl.InitDataStore.doRun.initData.1(dataStoreImpl0, this, null);
                        dataStoreImpl$InitDataStore$doRun$10.L$0 = this;
                        dataStoreImpl$InitDataStore$doRun$10.label = 2;
                        object0 = u0.lock(dataStoreImpl$InitDataStore$doRun$initData$10, dataStoreImpl$InitDataStore$doRun$10);
                        if(object0 == object1) {
                            return object1;
                        }
                        l0 = this;
                        break;
                    }
                    goto label_28;
                }
                break;
            }
            case 1: {
                l0 = (l)dataStoreImpl$InitDataStore$doRun$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            case 2: {
                l0 = (l)dataStoreImpl$InitDataStore$doRun$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        l0.d.h.tryUpdate(((f)object0));
        return L.INSTANCE;
    }

    public static final List access$getInitTasks$p(l l0) {
        return l0.c;
    }

    public static final void access$setInitTasks$p(l l0, List list0) {
        l0.c = list0;
    }
}

