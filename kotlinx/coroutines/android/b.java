package kotlinx.coroutines.android;

import kotlin.coroutines.a;
import kotlin.coroutines.m;
import kotlinx.coroutines.N;

public final class b extends a implements N {
    private volatile Object _preHandler;

    public b() {
        super(N.Key);
        this._preHandler = this;
    }

    @Override  // kotlinx.coroutines.N
    public void handleException(m m0, Throwable throwable0) {
    }
}

