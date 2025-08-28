package androidx.datastore.core;

import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;

@d(c = "androidx.datastore.core.DataStoreImpl$readState$2", f = "DataStoreImpl.kt", i = {}, l = {0xDA, 0xE2}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001A\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008A@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lkotlinx/coroutines/V;", "Landroidx/datastore/core/H;", "<anonymous>", "(Lkotlinx/coroutines/V;)Landroidx/datastore/core/H;"}, k = 3, mv = {1, 8, 0})
final class DataStoreImpl.readState.2 extends SuspendLambda implements p {
    final boolean $requireLock;
    int label;

    public DataStoreImpl.readState.2(DataStoreImpl dataStoreImpl0, boolean z, kotlin.coroutines.d d0) {
        DataStoreImpl.this = dataStoreImpl0;
        this.$requireLock = z;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new DataStoreImpl.readState.2(DataStoreImpl.this, this.$requireLock, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((DataStoreImpl.readState.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                if(DataStoreImpl.access$getInMemoryCache$p(DataStoreImpl.this).getCurrentState() instanceof s) {
                    return DataStoreImpl.access$getInMemoryCache$p(DataStoreImpl.this).getCurrentState();
                }
                try {
                    this.label = 1;
                    if(DataStoreImpl.access$readAndInitOrPropagateAndThrowFailure(DataStoreImpl.this, this) == object1) {
                        return object1;
                    label_11:
                        r.throwOnFailure(object0);
                    }
                    break;
                }
                catch(Throwable throwable0) {
                    return new C(throwable0, -1);
                }
            }
            case 1: {
                goto label_11;
            }
            case 2: {
                r.throwOnFailure(object0);
                return (H)object0;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        this.label = 2;
        object0 = DataStoreImpl.access$readDataAndUpdateCache(DataStoreImpl.this, this.$requireLock, this);
        return object0 == object1 ? object1 : ((H)object0);
    }
}

