package net.daum.android.cafe.util.setting;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "net.daum.android.cafe.util.setting.DataStoreAdapterImpl", f = "DataStoreAdapter.kt", i = {0, 1}, l = {0x75, 0x76}, m = "update", n = {"newValue", "newValue"}, s = {"L$0", "L$0"})
@Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
final class DataStoreAdapterImpl.update.1 extends ContinuationImpl {
    Object L$0;
    int label;
    Object result;

    public DataStoreAdapterImpl.update.1(DataStoreAdapterImpl dataStoreAdapterImpl0, kotlin.coroutines.d d0) {
        DataStoreAdapterImpl.this = dataStoreAdapterImpl0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return DataStoreAdapterImpl.access$update(DataStoreAdapterImpl.this, null, this);
    }
}

