package androidx.datastore.core;

import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlinx.coroutines.flow.i;

public final class n implements i {
    public final DataStoreImpl b;

    public n(DataStoreImpl dataStoreImpl0) {
        super();
        this.b = dataStoreImpl0;
    }

    @Override  // kotlinx.coroutines.flow.i
    public Object emit(Object object0, d d0) {
        return this.emit(((L)object0), d0);
    }

    public final Object emit(L l0, d d0) {
        DataStoreImpl dataStoreImpl0 = this.b;
        if(!(dataStoreImpl0.h.getCurrentState() instanceof s)) {
            Object object0 = DataStoreImpl.access$readDataAndUpdateCache(dataStoreImpl0, true, d0);
            return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
        }
        return L.INSTANCE;
    }
}

