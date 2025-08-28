package kotlinx.coroutines.channels;

import U7.l;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.coroutines.m;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.C1;
import kotlinx.coroutines.internal.K;
import kotlinx.coroutines.internal.OnUndeliveredElementKt;

public final class s extends K {
    public final BufferedChannel e;
    public final AtomicReferenceArray f;

    public s(long v, s s0, BufferedChannel bufferedChannel0, int v1) {
        super(v, s0, v1);
        this.e = bufferedChannel0;
        this.f = new AtomicReferenceArray(BufferedChannelKt.SEGMENT_SIZE * 2);
    }

    public final boolean casState$kotlinx_coroutines_core(int v, Object object0, Object object1) {
        AtomicReferenceArray atomicReferenceArray0 = this.f;
        int v1 = v * 2 + 1;
        while(!atomicReferenceArray0.compareAndSet(v1, object0, object1)) {
            if(atomicReferenceArray0.get(v1) != object0) {
                return false;
            }
            if(false) {
                break;
            }
        }
        return true;
    }

    public final void cleanElement$kotlinx_coroutines_core(int v) {
        this.f.set(v * 2, null);
    }

    public final Object getAndSetState$kotlinx_coroutines_core(int v, Object object0) {
        return this.f.getAndSet(v * 2 + 1, object0);
    }

    public final BufferedChannel getChannel() {
        A.checkNotNull(this.e);
        return this.e;
    }

    public final Object getElement$kotlinx_coroutines_core(int v) {
        return this.f.get(v * 2);
    }

    @Override  // kotlinx.coroutines.internal.K
    public int getNumberOfSlots() {
        return BufferedChannelKt.SEGMENT_SIZE;
    }

    public final Object getState$kotlinx_coroutines_core(int v) {
        return this.f.get(v * 2 + 1);
    }

    @Override  // kotlinx.coroutines.internal.K
    public void onCancellation(int v, Throwable throwable0, m m0) {
        Object object1;
        int v1 = BufferedChannelKt.SEGMENT_SIZE;
        int v2 = v < v1 ? 0 : 1;
        if(v2 != 0) {
            v -= v1;
        }
        Object object0 = this.getElement$kotlinx_coroutines_core(v);
    alab1:
        do {
            do {
                object1 = this.getState$kotlinx_coroutines_core(v);
                if(object1 instanceof C1 || object1 instanceof E) {
                    continue alab1;
                }
                if(object1 == BufferedChannelKt.h || object1 == BufferedChannelKt.i) {
                    goto label_12;
                }
            }
            while(object1 == BufferedChannelKt.e || object1 == BufferedChannelKt.d);
            if(object1 != BufferedChannelKt.g && object1 != BufferedChannelKt.BUFFERED && object1 != BufferedChannelKt.getCHANNEL_CLOSED()) {
                throw new IllegalStateException(("unexpected state: " + object1).toString());
            }
            return;
        label_12:
            this.cleanElement$kotlinx_coroutines_core(v);
            if(v2 != 0) {
                l l0 = this.getChannel().onUndeliveredElement;
                if(l0 != null) {
                    OnUndeliveredElementKt.callUndeliveredElement(l0, object0, m0);
                }
            }
            return;
        }
        while(!this.casState$kotlinx_coroutines_core(v, object1, (v2 == 0 ? BufferedChannelKt.i : BufferedChannelKt.h)));
        this.cleanElement$kotlinx_coroutines_core(v);
        this.onCancelledRequest(v, ((boolean)(v2 ^ 1)));
        if(v2 != 0) {
            l l1 = this.getChannel().onUndeliveredElement;
            if(l1 != null) {
                OnUndeliveredElementKt.callUndeliveredElement(l1, object0, m0);
            }
        }
    }

    public final void onCancelledRequest(int v, boolean z) {
        if(z) {
            this.getChannel().waitExpandBufferCompletion$kotlinx_coroutines_core(this.id * ((long)BufferedChannelKt.SEGMENT_SIZE) + ((long)v));
        }
        this.onSlotCleaned();
    }

    public final Object retrieveElement$kotlinx_coroutines_core(int v) {
        Object object0 = this.getElement$kotlinx_coroutines_core(v);
        this.cleanElement$kotlinx_coroutines_core(v);
        return object0;
    }

    public final void setState$kotlinx_coroutines_core(int v, Object object0) {
        this.f.set(v * 2 + 1, object0);
    }

    public final void storeElement$kotlinx_coroutines_core(int v, Object object0) {
        this.f.set(v * 2, object0);
    }
}

