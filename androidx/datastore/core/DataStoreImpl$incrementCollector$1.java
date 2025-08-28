package androidx.datastore.core;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "androidx.datastore.core.DataStoreImpl", f = "DataStoreImpl.kt", i = {0, 0}, l = {0x220}, m = "incrementCollector", n = {"this", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1"})
@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class DataStoreImpl.incrementCollector.1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    Object result;

    public DataStoreImpl.incrementCollector.1(DataStoreImpl dataStoreImpl0, kotlin.coroutines.d d0) {
        DataStoreImpl.this = dataStoreImpl0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return DataStoreImpl.access$incrementCollector(DataStoreImpl.this, this);
    }
}

