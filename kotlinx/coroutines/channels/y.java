package kotlinx.coroutines.channels;

import U7.l;
import kotlin.coroutines.d;
import kotlin.coroutines.m;
import kotlin.f;
import kotlinx.coroutines.V;
import kotlinx.coroutines.selects.i;

public interface y extends V, C {
    @Override  // kotlinx.coroutines.channels.C
    boolean close(Throwable arg1);

    C getChannel();

    @Override  // kotlinx.coroutines.V
    m getCoroutineContext();

    @Override  // kotlinx.coroutines.channels.C
    i getOnSend();

    @Override  // kotlinx.coroutines.channels.C
    void invokeOnClose(l arg1);

    @Override  // kotlinx.coroutines.channels.C
    boolean isClosedForSend();

    @Override  // kotlinx.coroutines.channels.C
    @f
    boolean offer(Object arg1);

    @Override  // kotlinx.coroutines.channels.C
    Object send(Object arg1, d arg2);

    @Override  // kotlinx.coroutines.channels.C
    Object trySend-JP2dKIU(Object arg1);
}

