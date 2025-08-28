package kotlinx.coroutines.channels;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.d;
import kotlin.coroutines.m;
import kotlin.f;
import kotlinx.coroutines.V;
import kotlinx.coroutines.selects.g;

public interface b extends V, A {
    @Override  // kotlinx.coroutines.channels.A
    @f
    void cancel();

    @Override  // kotlinx.coroutines.channels.A
    void cancel(CancellationException arg1);

    @Override  // kotlinx.coroutines.channels.A
    @f
    boolean cancel(Throwable arg1);

    k getChannel();

    @Override  // kotlinx.coroutines.V
    m getCoroutineContext();

    @Override  // kotlinx.coroutines.channels.A
    g getOnReceive();

    @Override  // kotlinx.coroutines.channels.A
    g getOnReceiveCatching();

    @Override  // kotlinx.coroutines.channels.A
    g getOnReceiveOrNull();

    @Override  // kotlinx.coroutines.channels.A
    boolean isClosedForReceive();

    @Override  // kotlinx.coroutines.channels.A
    boolean isEmpty();

    @Override  // kotlinx.coroutines.channels.A
    kotlinx.coroutines.channels.m iterator();

    @Override  // kotlinx.coroutines.channels.A
    @f
    Object poll();

    @Override  // kotlinx.coroutines.channels.A
    Object receive(d arg1);

    @Override  // kotlinx.coroutines.channels.A
    Object receiveCatching-JP2dKIU(d arg1);

    @Override  // kotlinx.coroutines.channels.A
    @f
    Object receiveOrNull(d arg1);

    @Override  // kotlinx.coroutines.channels.A
    Object tryReceive-PtdJZtk();
}

