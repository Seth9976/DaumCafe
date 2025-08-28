package kotlinx.coroutines.channels;

import U7.l;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.d;
import kotlin.f;
import kotlinx.coroutines.selects.g;
import kotlinx.coroutines.selects.i;

public interface k extends A, C {
    public static final int BUFFERED = -2;
    public static final int CONFLATED = -1;
    public static final String DEFAULT_BUFFER_PROPERTY_NAME = "kotlinx.coroutines.channels.defaultBuffer";
    public static final j Factory = null;
    public static final int OPTIONAL_CHANNEL = -3;
    public static final int RENDEZVOUS = 0;
    public static final int UNLIMITED = 0x7FFFFFFF;

    static {
        k.Factory = j.a;
    }

    @Override  // kotlinx.coroutines.channels.A
    @f
    void cancel();

    @Override  // kotlinx.coroutines.channels.A
    void cancel(CancellationException arg1);

    @Override  // kotlinx.coroutines.channels.A
    @f
    boolean cancel(Throwable arg1);

    @Override  // kotlinx.coroutines.channels.C
    boolean close(Throwable arg1);

    @Override  // kotlinx.coroutines.channels.A
    g getOnReceive();

    @Override  // kotlinx.coroutines.channels.A
    g getOnReceiveCatching();

    @Override  // kotlinx.coroutines.channels.A
    g getOnReceiveOrNull();

    @Override  // kotlinx.coroutines.channels.C
    i getOnSend();

    @Override  // kotlinx.coroutines.channels.C
    void invokeOnClose(l arg1);

    @Override  // kotlinx.coroutines.channels.A
    boolean isClosedForReceive();

    @Override  // kotlinx.coroutines.channels.C
    boolean isClosedForSend();

    @Override  // kotlinx.coroutines.channels.A
    boolean isEmpty();

    @Override  // kotlinx.coroutines.channels.A
    m iterator();

    @Override  // kotlinx.coroutines.channels.C
    @f
    boolean offer(Object arg1);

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

    @Override  // kotlinx.coroutines.channels.C
    Object send(Object arg1, d arg2);

    @Override  // kotlinx.coroutines.channels.A
    Object tryReceive-PtdJZtk();

    @Override  // kotlinx.coroutines.channels.C
    Object trySend-JP2dKIU(Object arg1);
}

