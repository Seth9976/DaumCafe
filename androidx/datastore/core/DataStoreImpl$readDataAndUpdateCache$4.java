package androidx.datastore.core;

import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlin.t;

@d(c = "androidx.datastore.core.DataStoreImpl$readDataAndUpdateCache$4", f = "DataStoreImpl.kt", i = {0, 1}, l = {306, 309}, m = "invokeSuspend", n = {"locked", "locked"}, s = {"Z$0", "Z$0"})
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001A\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0004\u0012\u00020\u00010\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\u008A@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "", "locked", "Lkotlin/Pair;", "Landroidx/datastore/core/H;", "<anonymous>", "(Z)Lkotlin/Pair;"}, k = 3, mv = {1, 8, 0})
final class DataStoreImpl.readDataAndUpdateCache.4 extends SuspendLambda implements p {
    final int $cachedVersion;
    Object L$0;
    boolean Z$0;
    int label;

    public DataStoreImpl.readDataAndUpdateCache.4(DataStoreImpl dataStoreImpl0, int v, kotlin.coroutines.d d0) {
        DataStoreImpl.this = dataStoreImpl0;
        this.$cachedVersion = v;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new DataStoreImpl.readDataAndUpdateCache.4(DataStoreImpl.this, this.$cachedVersion, d0);
        d1.Z$0 = ((Boolean)object0).booleanValue();
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((Boolean)object0).booleanValue(), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(boolean z, kotlin.coroutines.d d0) {
        return ((DataStoreImpl.readDataAndUpdateCache.4)this.create(Boolean.valueOf(z), d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                boolean z1 = this.Z$0;
                try {
                    this.Z$0 = z1;
                    this.label = 1;
                    object0 = DataStoreImpl.access$readDataOrHandleCorruption(DataStoreImpl.this, z1, this);
                    if(object0 == object1) {
                        return object1;
                    label_14:
                        z1 = this.Z$0;
                        r.throwOnFailure(object0);
                    }
                    return t.to(((H)object0), O7.a.boxBoolean(z1));
                }
                catch(Throwable throwable1) {
                    break;
                }
            }
            case 1: {
                goto label_14;
            }
            case 2: {
                boolean z = this.Z$0;
                Throwable throwable0 = (Throwable)this.L$0;
                r.throwOnFailure(object0);
                return t.to(new C(throwable0, ((Number)object0).intValue()), O7.a.boxBoolean(z));
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        if(z1) {
            u u0 = DataStoreImpl.access$getCoordinator(DataStoreImpl.this);
            this.L$0 = throwable1;
            this.Z$0 = true;
            this.label = 2;
            Object object2 = u0.getVersion(this);
            return object2 == object1 ? object1 : t.to(new C(throwable1, ((Number)object2).intValue()), O7.a.boxBoolean(true));
        }
        return t.to(new C(throwable1, this.$cachedVersion), O7.a.boxBoolean(false));
    }
}

