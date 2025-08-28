package kotlinx.coroutines.channels;

import U7.l;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.d;
import kotlin.f;
import kotlinx.coroutines.selects.i;

public final class u implements c {
    public final BroadcastChannelImpl b;

    public u() {
        BroadcastChannelImpl broadcastChannelImpl0 = new BroadcastChannelImpl(-1);
        super();
        this.b = broadcastChannelImpl0;
    }

    public u(Object object0) {
        this();
        this.trySend-JP2dKIU(object0);
    }

    @Override  // kotlinx.coroutines.channels.c
    public void cancel(CancellationException cancellationException0) {
        this.b.cancel(cancellationException0);
    }

    @Override  // kotlinx.coroutines.channels.c
    @f
    public boolean cancel(Throwable throwable0) {
        return this.b.cancel(throwable0);
    }

    @Override  // kotlinx.coroutines.channels.c
    public boolean close(Throwable throwable0) {
        return this.b.close(throwable0);
    }

    @Override  // kotlinx.coroutines.channels.c
    public i getOnSend() {
        return this.b.getOnSend();
    }

    public final Object getValue() {
        return this.b.getValue();
    }

    public final Object getValueOrNull() {
        return this.b.getValueOrNull();
    }

    @Override  // kotlinx.coroutines.channels.c
    public void invokeOnClose(l l0) {
        this.b.invokeOnClose(l0);
    }

    @Override  // kotlinx.coroutines.channels.c
    public boolean isClosedForSend() {
        return this.b.isClosedForSend();
    }

    @Override  // kotlinx.coroutines.channels.c
    @f
    public boolean offer(Object object0) {
        return this.b.offer(object0);
    }

    @Override  // kotlinx.coroutines.channels.c
    public A openSubscription() {
        return this.b.openSubscription();
    }

    @Override  // kotlinx.coroutines.channels.c
    public Object send(Object object0, d d0) {
        return this.b.send(object0, d0);
    }

    @Override  // kotlinx.coroutines.channels.c
    public Object trySend-JP2dKIU(Object object0) {
        return this.b.trySend-JP2dKIU(object0);
    }
}

