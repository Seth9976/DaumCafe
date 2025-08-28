package androidx.datastore.core;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "androidx.datastore.core.DataStoreImpl", f = "DataStoreImpl.kt", i = {0, 1, 1}, l = {0x108, 0x10A}, m = "readAndInitOrPropagateAndThrowFailure", n = {"this", "this", "preReadVersion"}, s = {"L$0", "L$0", "I$0"})
@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class DataStoreImpl.readAndInitOrPropagateAndThrowFailure.1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    int label;
    Object result;

    public DataStoreImpl.readAndInitOrPropagateAndThrowFailure.1(DataStoreImpl dataStoreImpl0, kotlin.coroutines.d d0) {
        DataStoreImpl.this = dataStoreImpl0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return DataStoreImpl.access$readAndInitOrPropagateAndThrowFailure(DataStoreImpl.this, this);
    }
}

