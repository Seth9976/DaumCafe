package androidx.lifecycle;

import kotlinx.coroutines.channels.y;

public final class o implements Y {
    public final y b;

    public o(y y0) {
        super();
        this.b = y0;
    }

    @Override  // androidx.lifecycle.Y
    public final void onChanged(Object object0) {
        androidx.lifecycle.FlowLiveDataConversions.asFlow.1.invokeSuspend$lambda$0(this.b, object0);
    }
}

