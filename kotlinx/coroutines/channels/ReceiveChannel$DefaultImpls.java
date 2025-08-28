package kotlinx.coroutines.channels;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.f;
import kotlinx.coroutines.selects.g;

public abstract class ReceiveChannel.DefaultImpls {
    @f
    public static void cancel(A a0) {
        a0.cancel(null);
    }

    public static void cancel$default(A a0, CancellationException cancellationException0, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
        }
        if((v & 1) != 0) {
            cancellationException0 = null;
        }
        a0.cancel(cancellationException0);
    }

    public static boolean cancel$default(A a0, Throwable throwable0, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
        }
        if((v & 1) != 0) {
            throwable0 = null;
        }
        return a0.cancel(throwable0);
    }

    public static g getOnReceiveOrNull(A a0) {
        kotlin.jvm.internal.A.checkNotNull(a0, "null cannot be cast to non-null type kotlinx.coroutines.channels.BufferedChannel<E of kotlinx.coroutines.channels.ReceiveChannel>");
        return ((BufferedChannel)a0).getOnReceiveOrNull();
    }

    @f
    public static void getOnReceiveOrNull$annotations() {
    }

    public static void isClosedForReceive$annotations() {
    }

    public static void isEmpty$annotations() {
    }

    @f
    public static Object poll(A a0) {
        Object object0 = a0.tryReceive-PtdJZtk();
        if(r.isSuccess-impl(object0)) {
            return r.getOrThrow-impl(object0);
        }
        Throwable throwable0 = r.exceptionOrNull-impl(object0);
        if(throwable0 != null) {
            throw throwable0;
        }
        return null;
    }

    @f
    public static Object receiveOrNull(A a0, d d0) {
        ReceiveChannel.receiveOrNull.1 receiveChannel$receiveOrNull$10;
        if(d0 instanceof ReceiveChannel.receiveOrNull.1) {
            receiveChannel$receiveOrNull$10 = (ReceiveChannel.receiveOrNull.1)d0;
            int v = receiveChannel$receiveOrNull$10.label;
            if((v & 0x80000000) == 0) {
                receiveChannel$receiveOrNull$10 = new ReceiveChannel.receiveOrNull.1(d0);
            }
            else {
                receiveChannel$receiveOrNull$10.label = v ^ 0x80000000;
            }
        }
        else {
            receiveChannel$receiveOrNull$10 = new ReceiveChannel.receiveOrNull.1(d0);
        }
        Object object0 = receiveChannel$receiveOrNull$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(receiveChannel$receiveOrNull$10.label) {
            case 0: {
                kotlin.r.throwOnFailure(object0);
                receiveChannel$receiveOrNull$10.label = 1;
                Object object2 = a0.receiveCatching-JP2dKIU(receiveChannel$receiveOrNull$10);
                return object2 == object1 ? object1 : r.getOrNull-impl(object2);
            }
            case 1: {
                kotlin.r.throwOnFailure(object0);
                return r.getOrNull-impl(((r)object0).unbox-impl());
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

