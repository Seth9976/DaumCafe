package androidx.datastore.core;

import O7.d;
import U7.l;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Ref.IntRef;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.r;

@d(c = "androidx.datastore.core.DataStoreImpl$readDataOrHandleCorruption$3", f = "DataStoreImpl.kt", i = {}, l = {387, 388, 390}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001A\u00020\u0001\"\u0004\b\u0000\u0010\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"T", "Lkotlin/L;", "<anonymous>", "()V"}, k = 3, mv = {1, 8, 0})
final class DataStoreImpl.readDataOrHandleCorruption.3 extends SuspendLambda implements l {
    final Ref.ObjectRef $newData;
    final Ref.IntRef $version;
    Object L$0;
    int label;

    public DataStoreImpl.readDataOrHandleCorruption.3(Ref.ObjectRef ref$ObjectRef0, DataStoreImpl dataStoreImpl0, Ref.IntRef ref$IntRef0, kotlin.coroutines.d d0) {
        this.$newData = ref$ObjectRef0;
        DataStoreImpl.this = dataStoreImpl0;
        this.$version = ref$IntRef0;
        super(1, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(kotlin.coroutines.d d0) {
        return new DataStoreImpl.readDataOrHandleCorruption.3(this.$newData, DataStoreImpl.this, this.$version, d0);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((kotlin.coroutines.d)object0));
    }

    public final Object invoke(kotlin.coroutines.d d0) {
        return ((DataStoreImpl.readDataOrHandleCorruption.3)this.create(d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Ref.IntRef ref$IntRef2;
        Ref.IntRef ref$IntRef0;
        Ref.ObjectRef ref$ObjectRef0;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                try {
                    ref$ObjectRef0 = this.$newData;
                    this.L$0 = ref$ObjectRef0;
                    this.label = 1;
                    object0 = DataStoreImpl.access$readDataFromFileOrDefault(DataStoreImpl.this, this);
                    if(object0 == object1) {
                        return object1;
                    }
                    goto label_12;
                }
                catch(CorruptionException unused_ex) {
                    goto label_24;
                }
            }
            case 1: {
                ref$ObjectRef0 = (Ref.ObjectRef)this.L$0;
                try {
                    r.throwOnFailure(object0);
                label_12:
                    ref$ObjectRef0.element = object0;
                    ref$IntRef0 = this.$version;
                    u u0 = DataStoreImpl.access$getCoordinator(DataStoreImpl.this);
                    this.L$0 = ref$IntRef0;
                    this.label = 2;
                    object0 = u0.getVersion(this);
                    if(object0 == object1) {
                        return object1;
                    }
                    ref$IntRef0.element = ((Number)object0).intValue();
                    return L.INSTANCE;
                }
                catch(CorruptionException unused_ex) {
                    goto label_24;
                }
            }
            case 2: {
                ref$IntRef0 = (Ref.IntRef)this.L$0;
                try {
                    r.throwOnFailure(object0);
                    ref$IntRef0.element = ((Number)object0).intValue();
                }
                catch(CorruptionException unused_ex) {
                label_24:
                    Ref.IntRef ref$IntRef1 = this.$version;
                    this.L$0 = ref$IntRef1;
                    this.label = 3;
                    Object object2 = DataStoreImpl.this.writeData$datastore_core_release(this.$newData.element, true, this);
                    if(object2 == object1) {
                        return object1;
                    }
                    ref$IntRef2 = ref$IntRef1;
                    object0 = object2;
                    ref$IntRef2.element = ((Number)object0).intValue();
                }
                return L.INSTANCE;
            }
            case 3: {
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        ref$IntRef2 = (Ref.IntRef)this.L$0;
        r.throwOnFailure(object0);
        ref$IntRef2.element = ((Number)object0).intValue();
        return L.INSTANCE;
    }
}

