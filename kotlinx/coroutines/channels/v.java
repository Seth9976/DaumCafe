package kotlinx.coroutines.channels;

import O7.a;
import U7.l;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.g;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.s;
import kotlinx.coroutines.C1;
import kotlinx.coroutines.internal.N;
import kotlinx.coroutines.internal.OnUndeliveredElementKt;
import kotlinx.coroutines.internal.UndeliveredElementException;
import kotlinx.coroutines.selects.n;

public class v extends BufferedChannel {
    public final BufferOverflow m;

    public v(int v, BufferOverflow bufferOverflow0, l l0) {
        super(v, l0);
        this.m = bufferOverflow0;
        if(bufferOverflow0 == BufferOverflow.SUSPEND) {
            throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + G.getOrCreateKotlinClass(BufferedChannel.class).getSimpleName() + " instead").toString());
        }
        if(v < 1) {
            throw new IllegalArgumentException(("Buffered channel capacity must be at least 1, but " + v + " was specified").toString());
        }
    }

    public v(int v, BufferOverflow bufferOverflow0, l l0, int v1, s s0) {
        if((v1 & 4) != 0) {
            l0 = null;
        }
        this(v, bufferOverflow0, l0);
    }

    public final Object A(Object object0, boolean z) {
        kotlinx.coroutines.channels.s s2;
        int v4;
        long v2;
        if(this.m == BufferOverflow.DROP_LATEST) {
            Object object1 = super.trySend-JP2dKIU(object0);
            if(!r.isSuccess-impl(object1) && !r.isClosed-impl(object1)) {
                if(z) {
                    l l0 = this.onUndeliveredElement;
                    if(l0 != null) {
                        UndeliveredElementException undeliveredElementException0 = OnUndeliveredElementKt.callUndeliveredElementCatchingException$default(l0, object0, null, 2, null);
                        if(undeliveredElementException0 != null) {
                            throw undeliveredElementException0;
                        }
                    }
                }
                return r.Companion.success-JP2dKIU(L.INSTANCE);
            }
            return object1;
        }
        N n0 = BufferedChannelKt.BUFFERED;
        kotlinx.coroutines.channels.s s0 = (kotlinx.coroutines.channels.s)BufferedChannel.h.get(this);
    alab1:
        while(true) {
            long v = BufferedChannel.d.getAndIncrement(this);
            long v1 = v & 0xFFFFFFFFFFFFFFFL;
            boolean z1 = BufferedChannel.access$isClosedForSend0(this, v);
            v2 = (long)BufferedChannelKt.SEGMENT_SIZE;
            long v3 = v1 / v2;
            v4 = (int)(v1 % v2);
            if(s0.id == v3) {
            label_26:
                s2 = s0;
            }
            else {
                kotlinx.coroutines.channels.s s1 = BufferedChannel.access$findSegmentSend(this, v3, s0);
                if(s1 == null) {
                    if(!z1) {
                        continue;
                    }
                    goto label_41;
                }
                else {
                    s2 = s1;
                    goto label_27;
                }
                goto label_26;
            }
        label_27:
            switch(BufferedChannel.access$updateCellSend(this, s2, v4, object0, v1, n0, z1)) {
                case 0: {
                    s2.cleanPrev();
                    return r.Companion.success-JP2dKIU(L.INSTANCE);
                }
                case 1: {
                    return r.Companion.success-JP2dKIU(L.INSTANCE);
                }
                case 2: {
                    goto label_39;
                }
                case 3: {
                    throw new IllegalStateException("unexpected");
                }
                case 4: {
                    break alab1;
                }
                case 5: {
                    s2.cleanPrev();
                    s0 = s2;
                    break;
                }
                default: {
                    s0 = s2;
                    break;
                }
            }
        }
        if(v1 >= this.getReceiversCounter$kotlinx_coroutines_core()) {
            goto label_41;
        }
        s2.cleanPrev();
        goto label_41;
    label_39:
        if(z1) {
            s2.onSlotCleaned();
        label_41:
            Throwable throwable0 = this.i();
            return r.Companion.closed-JP2dKIU(throwable0);
        }
        C1 c10 = n0 instanceof C1 ? ((C1)n0) : null;
        if(c10 != null) {
            BufferedChannel.access$prepareSenderForSuspension(this, c10, s2, v4);
        }
        this.d(s2.id * v2 + ((long)v4));
        return r.Companion.success-JP2dKIU(L.INSTANCE);
    }

    @Override  // kotlinx.coroutines.channels.BufferedChannel
    public final boolean l() {
        return this.m == BufferOverflow.DROP_OLDEST;
    }

    @Override  // kotlinx.coroutines.channels.BufferedChannel
    public Object send(Object object0, d d0) {
        Object object1 = this.A(object0, true);
        if(object1 instanceof o) {
            r.exceptionOrNull-impl(object1);
            l l0 = this.onUndeliveredElement;
            if(l0 != null) {
                UndeliveredElementException undeliveredElementException0 = OnUndeliveredElementKt.callUndeliveredElementCatchingException$default(l0, object0, null, 2, null);
                if(undeliveredElementException0 != null) {
                    g.addSuppressed(undeliveredElementException0, this.i());
                    throw undeliveredElementException0;
                }
            }
            throw this.i();
        }
        return L.INSTANCE;
    }

    @Override  // kotlinx.coroutines.channels.BufferedChannel
    public Object sendBroadcast$kotlinx_coroutines_core(Object object0, d d0) {
        Object object1 = this.A(object0, true);
        if(!(object1 instanceof q)) {
            L l0 = (L)object1;
            return a.boxBoolean(true);
        }
        return a.boxBoolean(false);
    }

    @Override  // kotlinx.coroutines.channels.BufferedChannel
    public boolean shouldSendSuspend$kotlinx_coroutines_core() {
        return false;
    }

    @Override  // kotlinx.coroutines.channels.BufferedChannel
    public final void t(n n0, Object object0) {
        Object object1 = this.trySend-JP2dKIU(object0);
        if(!(object1 instanceof q)) {
            L l0 = (L)object1;
            n0.selectInRegistrationPhase(L.INSTANCE);
            return;
        }
        if(!(object1 instanceof o)) {
            throw new IllegalStateException("unreachable");
        }
        r.exceptionOrNull-impl(object1);
        n0.selectInRegistrationPhase(BufferedChannelKt.getCHANNEL_CLOSED());
    }

    @Override  // kotlinx.coroutines.channels.BufferedChannel
    public Object trySend-JP2dKIU(Object object0) {
        return this.A(object0, false);
    }
}

