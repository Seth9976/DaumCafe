package kotlinx.coroutines.channels;

import U7.l;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.d;
import kotlin.f;
import kotlinx.coroutines.selects.i;

public interface c extends C {
    void cancel(CancellationException arg1);

    @f
    boolean cancel(Throwable arg1);

    @Override  // kotlinx.coroutines.channels.C
    boolean close(Throwable arg1);

    @Override  // kotlinx.coroutines.channels.C
    i getOnSend();

    @Override  // kotlinx.coroutines.channels.C
    void invokeOnClose(l arg1);

    @Override  // kotlinx.coroutines.channels.C
    boolean isClosedForSend();

    @Override  // kotlinx.coroutines.channels.C
    @f
    boolean offer(Object arg1);

    A openSubscription();

    @Override  // kotlinx.coroutines.channels.C
    Object send(Object arg1, d arg2);

    @Override  // kotlinx.coroutines.channels.C
    Object trySend-JP2dKIU(Object arg1);
}

