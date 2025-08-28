package net.daum.android.cafe.util.setting;

import java.util.List;
import kotlin.L;
import kotlin.collections.s0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;
import kotlinx.coroutines.flow.i;

public final class DataStoreAdapterImpl.getAll..inlined.map.1.2 implements i {
    public final i b;
    public final DataStoreAdapterImpl c;

    public DataStoreAdapterImpl.getAll..inlined.map.1.2(i i0, DataStoreAdapterImpl dataStoreAdapterImpl0) {
        this.b = i0;
        this.c = dataStoreAdapterImpl0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.i
    public final Object emit(Object object0, d d0) {
        net.daum.android.cafe.util.setting.DataStoreAdapterImpl.getAll..inlined.map.1.2.1 dataStoreAdapterImpl$getAll$$inlined$map$1$2$10;
        if(d0 instanceof net.daum.android.cafe.util.setting.DataStoreAdapterImpl.getAll..inlined.map.1.2.1) {
            dataStoreAdapterImpl$getAll$$inlined$map$1$2$10 = (net.daum.android.cafe.util.setting.DataStoreAdapterImpl.getAll..inlined.map.1.2.1)d0;
            int v = dataStoreAdapterImpl$getAll$$inlined$map$1$2$10.label;
            if((v & 0x80000000) == 0) {
                dataStoreAdapterImpl$getAll$$inlined$map$1$2$10 = new ContinuationImpl(d0) {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    Object result;

                    {
                        DataStoreAdapterImpl.getAll..inlined.map.1.2.this = dataStoreAdapterImpl$getAll$$inlined$map$1$20;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return DataStoreAdapterImpl.getAll..inlined.map.1.2.this.emit(null, this);
                    }
                };
            }
            else {
                dataStoreAdapterImpl$getAll$$inlined$map$1$2$10.label = v ^ 0x80000000;
            }
        }
        else {
            dataStoreAdapterImpl$getAll$$inlined$map$1$2$10 = new ContinuationImpl(d0) {
                int I$0;
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                int label;
                Object result;

                {
                    DataStoreAdapterImpl.getAll..inlined.map.1.2.this = dataStoreAdapterImpl$getAll$$inlined$map$1$20;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return DataStoreAdapterImpl.getAll..inlined.map.1.2.this.emit(null, this);
                }
            };
        }
        Object object1 = dataStoreAdapterImpl$getAll$$inlined$map$1$2$10.result;
        Object object2 = a.getCOROUTINE_SUSPENDED();
        switch(dataStoreAdapterImpl$getAll$$inlined$map$1$2$10.label) {
            case 0: {
                r.throwOnFailure(object1);
                List list0 = s0.take(((List)object0), DataStoreAdapterImpl.access$getLimit$p(this.c));
                dataStoreAdapterImpl$getAll$$inlined$map$1$2$10.L$0 = null;
                dataStoreAdapterImpl$getAll$$inlined$map$1$2$10.L$1 = null;
                dataStoreAdapterImpl$getAll$$inlined$map$1$2$10.L$2 = null;
                dataStoreAdapterImpl$getAll$$inlined$map$1$2$10.L$3 = null;
                dataStoreAdapterImpl$getAll$$inlined$map$1$2$10.I$0 = 0;
                dataStoreAdapterImpl$getAll$$inlined$map$1$2$10.label = 1;
                return this.b.emit(list0, dataStoreAdapterImpl$getAll$$inlined$map$1$2$10) == object2 ? object2 : L.INSTANCE;
            }
            case 1: {
                i i0 = (i)dataStoreAdapterImpl$getAll$$inlined$map$1$2$10.L$3;
                net.daum.android.cafe.util.setting.DataStoreAdapterImpl.getAll..inlined.map.1.2.1 dataStoreAdapterImpl$getAll$$inlined$map$1$2$11 = (net.daum.android.cafe.util.setting.DataStoreAdapterImpl.getAll..inlined.map.1.2.1)dataStoreAdapterImpl$getAll$$inlined$map$1$2$10.L$1;
                r.throwOnFailure(object1);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

