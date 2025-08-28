package androidx.datastore.core;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "androidx.datastore.core.DataStoreImpl$InitDataStore", f = "DataStoreImpl.kt", i = {0, 1}, l = {430, 434}, m = "doRun", n = {"this", "this"}, s = {"L$0", "L$0"})
@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class DataStoreImpl.InitDataStore.doRun.1 extends ContinuationImpl {
    Object L$0;
    int label;
    Object result;

    public DataStoreImpl.InitDataStore.doRun.1(l l0, kotlin.coroutines.d d0) {
        l.this = l0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return l.this.a(this);
    }
}

