package S0;

import U7.l;
import androidx.datastore.core.CorruptionException;
import androidx.datastore.core.e;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;

public final class b implements e {
    public final l a;

    public b(l l0) {
        A.checkNotNullParameter(l0, "produceNewData");
        super();
        this.a = l0;
    }

    @Override  // androidx.datastore.core.e
    public Object handleCorruption(CorruptionException corruptionException0, d d0) {
        return this.a.invoke(corruptionException0);
    }
}

