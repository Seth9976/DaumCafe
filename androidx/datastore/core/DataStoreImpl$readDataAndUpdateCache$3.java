package androidx.datastore.core;

import O7.d;
import U7.l;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlin.t;

@d(c = "androidx.datastore.core.DataStoreImpl$readDataAndUpdateCache$3", f = "DataStoreImpl.kt", i = {}, l = {298, 300}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000B\n\u0002\b\u0002\u0010\u0004\u001A\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0004\u0012\u00020\u00030\u0001\"\u0004\b\u0000\u0010\u0000H\u008A@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Lkotlin/Pair;", "Landroidx/datastore/core/H;", "", "<anonymous>", "()Lkotlin/Pair;"}, k = 3, mv = {1, 8, 0})
final class DataStoreImpl.readDataAndUpdateCache.3 extends SuspendLambda implements l {
    Object L$0;
    int label;

    public DataStoreImpl.readDataAndUpdateCache.3(DataStoreImpl dataStoreImpl0, kotlin.coroutines.d d0) {
        DataStoreImpl.this = dataStoreImpl0;
        super(1, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(kotlin.coroutines.d d0) {
        return new DataStoreImpl.readDataAndUpdateCache.3(DataStoreImpl.this, d0);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((kotlin.coroutines.d)object0));
    }

    public final Object invoke(kotlin.coroutines.d d0) {
        return ((DataStoreImpl.readDataAndUpdateCache.3)this.create(d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                try {
                    this.label = 1;
                    object0 = DataStoreImpl.access$readDataOrHandleCorruption(DataStoreImpl.this, true, this);
                    if(object0 == object1) {
                        return object1;
                    label_11:
                        r.throwOnFailure(object0);
                    }
                    return t.to(((H)object0), O7.a.boxBoolean(true));
                }
                catch(Throwable throwable1) {
                    break;
                }
            }
            case 1: {
                goto label_11;
            }
            case 2: {
                Throwable throwable0 = (Throwable)this.L$0;
                r.throwOnFailure(object0);
                return t.to(new C(throwable0, ((Number)object0).intValue()), O7.a.boxBoolean(true));
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        u u0 = DataStoreImpl.access$getCoordinator(DataStoreImpl.this);
        this.L$0 = throwable1;
        this.label = 2;
        Object object2 = u0.getVersion(this);
        return object2 == object1 ? object1 : t.to(new C(throwable1, ((Number)object2).intValue()), O7.a.boxBoolean(true));
    }
}

