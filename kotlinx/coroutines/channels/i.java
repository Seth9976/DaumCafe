package kotlinx.coroutines.channels;

import kotlin.coroutines.d;
import kotlin.f;
import kotlinx.coroutines.selects.g;

public abstract class i {
    @f
    public static void cancel(k k0) {
        ReceiveChannel.DefaultImpls.cancel(k0);
    }

    public static g getOnReceiveOrNull(k k0) {
        return ReceiveChannel.DefaultImpls.getOnReceiveOrNull(k0);
    }

    @f
    public static boolean offer(k k0, Object object0) {
        return B.offer(k0, object0);
    }

    @f
    public static Object poll(k k0) {
        return ReceiveChannel.DefaultImpls.poll(k0);
    }

    @f
    public static Object receiveOrNull(k k0, d d0) {
        return ReceiveChannel.DefaultImpls.receiveOrNull(k0, d0);
    }
}

