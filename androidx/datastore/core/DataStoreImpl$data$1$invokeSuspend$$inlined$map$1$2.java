package androidx.datastore.core;

import kotlin.L;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;
import kotlinx.coroutines.flow.i;

public final class DataStoreImpl.data.1.invokeSuspend..inlined.map.1.2 implements i {
    public final i b;

    public DataStoreImpl.data.1.invokeSuspend..inlined.map.1.2(i i0) {
        this.b = i0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.i
    public final Object emit(Object object0, d d0) {
        androidx.datastore.core.DataStoreImpl.data.1.invokeSuspend..inlined.map.1.2.1 dataStoreImpl$data$1$invokeSuspend$$inlined$map$1$2$10;
        if(d0 instanceof androidx.datastore.core.DataStoreImpl.data.1.invokeSuspend..inlined.map.1.2.1) {
            dataStoreImpl$data$1$invokeSuspend$$inlined$map$1$2$10 = (androidx.datastore.core.DataStoreImpl.data.1.invokeSuspend..inlined.map.1.2.1)d0;
            int v = dataStoreImpl$data$1$invokeSuspend$$inlined$map$1$2$10.label;
            if((v & 0x80000000) == 0) {
                dataStoreImpl$data$1$invokeSuspend$$inlined$map$1$2$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    int label;
                    Object result;

                    {
                        DataStoreImpl.data.1.invokeSuspend..inlined.map.1.2.this = dataStoreImpl$data$1$invokeSuspend$$inlined$map$1$20;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return DataStoreImpl.data.1.invokeSuspend..inlined.map.1.2.this.emit(null, this);
                    }
                };
            }
            else {
                dataStoreImpl$data$1$invokeSuspend$$inlined$map$1$2$10.label = v ^ 0x80000000;
            }
        }
        else {
            dataStoreImpl$data$1$invokeSuspend$$inlined$map$1$2$10 = new ContinuationImpl(d0) {
                Object L$0;
                int label;
                Object result;

                {
                    DataStoreImpl.data.1.invokeSuspend..inlined.map.1.2.this = dataStoreImpl$data$1$invokeSuspend$$inlined$map$1$20;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return DataStoreImpl.data.1.invokeSuspend..inlined.map.1.2.this.emit(null, this);
                }
            };
        }
        Object object1 = dataStoreImpl$data$1$invokeSuspend$$inlined$map$1$2$10.result;
        Object object2 = a.getCOROUTINE_SUSPENDED();
        boolean z = true;
        switch(dataStoreImpl$data$1$invokeSuspend$$inlined$map$1$2$10.label) {
            case 0: {
                r.throwOnFailure(object1);
                if(((H)object0) instanceof C) {
                    throw ((C)(((H)object0))).getReadException();
                }
                if(((H)object0) instanceof f) {
                    Object object3 = ((f)(((H)object0))).getValue();
                    dataStoreImpl$data$1$invokeSuspend$$inlined$map$1$2$10.label = 1;
                    return this.b.emit(object3, dataStoreImpl$data$1$invokeSuspend$$inlined$map$1$2$10) == object2 ? object2 : L.INSTANCE;
                }
                if(!(((H)object0) instanceof s)) {
                    z = ((H)object0) instanceof K;
                }
                if(!z) {
                    throw new NoWhenBranchMatchedException();
                }
                throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
            }
            case 1: {
                r.throwOnFailure(object1);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

