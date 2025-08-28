package androidx.datastore.core;

import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;

@d(c = "androidx.datastore.core.DataStoreImpl$readDataOrHandleCorruption$2", f = "DataStoreImpl.kt", i = {0, 1}, l = {370, 371}, m = "invokeSuspend", n = {"locked", "data"}, s = {"Z$0", "L$0"})
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001A\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\u008A@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "", "locked", "Landroidx/datastore/core/f;", "<anonymous>", "(Z)Landroidx/datastore/core/f;"}, k = 3, mv = {1, 8, 0})
final class DataStoreImpl.readDataOrHandleCorruption.2 extends SuspendLambda implements p {
    final int $preLockVersion;
    Object L$0;
    boolean Z$0;
    int label;

    public DataStoreImpl.readDataOrHandleCorruption.2(DataStoreImpl dataStoreImpl0, int v, kotlin.coroutines.d d0) {
        DataStoreImpl.this = dataStoreImpl0;
        this.$preLockVersion = v;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new DataStoreImpl.readDataOrHandleCorruption.2(DataStoreImpl.this, this.$preLockVersion, d0);
        d1.Z$0 = ((Boolean)object0).booleanValue();
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((Boolean)object0).booleanValue(), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(boolean z, kotlin.coroutines.d d0) {
        return ((DataStoreImpl.readDataOrHandleCorruption.2)this.create(Boolean.valueOf(z), d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object3;
        boolean z;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                z = this.Z$0;
                this.Z$0 = z;
                this.label = 1;
                object0 = DataStoreImpl.access$readDataFromFileOrDefault(DataStoreImpl.this, this);
                if(object0 == object1) {
                    return object1;
                }
                goto label_12;
            }
            case 1: {
                z = this.Z$0;
                r.throwOnFailure(object0);
            label_12:
                if(z) {
                    u u0 = DataStoreImpl.access$getCoordinator(DataStoreImpl.this);
                    this.L$0 = object0;
                    this.label = 2;
                    Object object2 = u0.getVersion(this);
                    if(object2 == object1) {
                        return object1;
                    }
                    object3 = object0;
                    object0 = object2;
                    break;
                }
                return object0 == null ? new f(null, 0, this.$preLockVersion) : new f(object0, object0.hashCode(), this.$preLockVersion);
            }
            case 2: {
                object3 = this.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        int v = ((Number)object0).intValue();
        return object3 == null ? new f(null, 0, v) : new f(object3, object3.hashCode(), v);
    }
}

