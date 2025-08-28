package kotlinx.coroutines.channels;

import kotlin.L;
import kotlin.coroutines.m;
import kotlinx.coroutines.P;

public final class w extends l implements y {
    public w(m m0, k k0) {
        super(m0, k0, true, true);
    }

    @Override  // kotlinx.coroutines.a
    public final void A(Throwable throwable0, boolean z) {
        if(!this.e.close(throwable0) && !z) {
            P.handleCoroutineException(this.getContext(), throwable0);
        }
    }

    @Override  // kotlinx.coroutines.channels.y
    public C getChannel() {
        return this.getChannel();
    }

    @Override  // kotlinx.coroutines.a
    public boolean isActive() {
        return super.isActive();
    }

    @Override  // kotlinx.coroutines.a
    public void onCompleted(Object object0) {
        L l0 = (L)object0;
        B.close$default(this.e, null, 1, null);
    }
}

