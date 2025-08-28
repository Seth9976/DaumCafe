package kotlinx.coroutines.channels;

import U7.l;
import U7.p;
import U7.q;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.L;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.h0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.m;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.M;
import kotlin.text.Y;
import kotlinx.coroutines.C1;
import kotlinx.coroutines.internal.K;
import kotlinx.coroutines.internal.N;
import kotlinx.coroutines.internal.OnUndeliveredElementKt;
import kotlinx.coroutines.internal.UndeliveredElementException;
import kotlinx.coroutines.internal.f;
import kotlinx.coroutines.internal.g;
import kotlinx.coroutines.r;
import kotlinx.coroutines.selects.TrySelectDetailedResult;
import kotlinx.coroutines.selects.h;
import kotlinx.coroutines.selects.i;
import kotlinx.coroutines.selects.j;
import kotlinx.coroutines.selects.n;
import kotlinx.coroutines.u;

public class BufferedChannel implements k {
    private volatile Object _closeCause$volatile;
    public final int b;
    private volatile long bufferEnd$volatile;
    private volatile Object bufferEndSegment$volatile;
    public final q c;
    private volatile Object closeHandler$volatile;
    private volatile long completedExpandBuffersAndPauseFlag$volatile;
    public static final AtomicLongFieldUpdater d;
    public static final AtomicLongFieldUpdater e;
    public static final AtomicLongFieldUpdater f;
    public static final AtomicLongFieldUpdater g;
    public static final AtomicReferenceFieldUpdater h;
    public static final AtomicReferenceFieldUpdater i;
    public static final AtomicReferenceFieldUpdater j;
    public static final AtomicReferenceFieldUpdater k;
    public static final AtomicReferenceFieldUpdater l;
    public final l onUndeliveredElement;
    private volatile Object receiveSegment$volatile;
    private volatile long receivers$volatile;
    private volatile Object sendSegment$volatile;
    private volatile long sendersAndCloseStatus$volatile;

    static {
        BufferedChannel.d = AtomicLongFieldUpdater.newUpdater(BufferedChannel.class, "sendersAndCloseStatus$volatile");
        BufferedChannel.e = AtomicLongFieldUpdater.newUpdater(BufferedChannel.class, "receivers$volatile");
        BufferedChannel.f = AtomicLongFieldUpdater.newUpdater(BufferedChannel.class, "bufferEnd$volatile");
        BufferedChannel.g = AtomicLongFieldUpdater.newUpdater(BufferedChannel.class, "completedExpandBuffersAndPauseFlag$volatile");
        BufferedChannel.h = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "sendSegment$volatile");
        BufferedChannel.i = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "receiveSegment$volatile");
        BufferedChannel.j = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "bufferEndSegment$volatile");
        BufferedChannel.k = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "_closeCause$volatile");
        BufferedChannel.l = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "closeHandler$volatile");
    }

    public BufferedChannel(int v, l l0) {
        super();
        this.b = v;
        this.onUndeliveredElement = l0;
        if(v < 0) {
            throw new IllegalArgumentException(("Invalid channel capacity: " + v + ", should be >=0").toString());
        }
        this.bufferEnd$volatile = BufferedChannelKt.access$initialBufferEnd(v);
        this.completedExpandBuffersAndPauseFlag$volatile = BufferedChannel.f.get(this);
        s s0 = new s(0L, null, this, 3);
        this.sendSegment$volatile = s0;
        this.receiveSegment$volatile = s0;
        if(this.m()) {
            s0 = BufferedChannelKt.access$getNULL_SEGMENT$p();
            A.checkNotNull(s0, "null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>");
        }
        this.bufferEndSegment$volatile = s0;
        this.c = l0 == null ? null : new q() {
            {
                BufferedChannel.this = bufferedChannel0;
                super(3);
            }

            public final l invoke(n n0, Object object0, Object object1) {
                return new l(BufferedChannel.this, n0) {
                    final Object $element;
                    final n $select;

                    {
                        this.$element = object0;
                        BufferedChannel.this = bufferedChannel0;
                        this.$select = n0;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((Throwable)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(Throwable throwable0) {
                        if(this.$element != BufferedChannelKt.getCHANNEL_CLOSED()) {
                            m m0 = this.$select.getContext();
                            OnUndeliveredElementKt.callUndeliveredElement(BufferedChannel.this.onUndeliveredElement, this.$element, m0);
                        }
                    }
                };
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((n)object0), object1, object2);
            }
        };
        this._closeCause$volatile = BufferedChannelKt.access$getNO_CLOSE_CAUSE$p();
    }

    public BufferedChannel(int v, l l0, int v1, kotlin.jvm.internal.s s0) {
        if((v1 & 2) != 0) {
            l0 = null;
        }
        this(v, l0);
    }

    public final boolean a(long v) {
        return v < BufferedChannel.f.get(this) || v < this.getReceiversCounter$kotlinx_coroutines_core() + ((long)this.b);
    }

    public static final s access$findSegmentSend(BufferedChannel bufferedChannel0, long v, s s0) {
        Object object0;
        bufferedChannel0.getClass();
        p p0 = (p)BufferedChannelKt.createSegmentFunction();
    alab1:
        while(true) {
            object0 = f.findSegmentInternal(s0, v, p0);
            if(kotlinx.coroutines.internal.L.isClosed-impl(object0)) {
                break;
            }
            K k0 = kotlinx.coroutines.internal.L.getSegment-impl(object0);
            while(true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = BufferedChannel.h;
                K k1 = (K)atomicReferenceFieldUpdater0.get(bufferedChannel0);
                if(k1.id >= k0.id) {
                    break alab1;
                }
                if(!k0.tryIncPointers$kotlinx_coroutines_core()) {
                    break;
                }
                do {
                    if(atomicReferenceFieldUpdater0.compareAndSet(bufferedChannel0, k1, k0)) {
                        if(!k1.decPointers$kotlinx_coroutines_core()) {
                            break alab1;
                        }
                        k1.remove();
                        break alab1;
                    }
                }
                while(atomicReferenceFieldUpdater0.get(bufferedChannel0) == k1);
                if(k0.decPointers$kotlinx_coroutines_core()) {
                    k0.remove();
                }
            }
        }
        if(kotlinx.coroutines.internal.L.isClosed-impl(object0)) {
            bufferedChannel0.isClosedForSend();
            long v1 = bufferedChannel0.getReceiversCounter$kotlinx_coroutines_core();
            if(s0.id * ((long)BufferedChannelKt.SEGMENT_SIZE) >= v1) {
                return null;
            }
            s0.cleanPrev();
            return null;
        }
        s s1 = (s)kotlinx.coroutines.internal.L.getSegment-impl(object0);
        long v2 = s1.id;
        if(v2 > v) {
            long v3 = v2 * ((long)BufferedChannelKt.SEGMENT_SIZE);
            do {
                long v4 = BufferedChannel.d.get(bufferedChannel0);
            }
            while((0xFFFFFFFFFFFFFFFL & v4) < v3 && !BufferedChannel.d.compareAndSet(bufferedChannel0, v4, (((long)(((int)(v4 >> 60)))) << 60) + (0xFFFFFFFFFFFFFFFL & v4)));
            long v5 = bufferedChannel0.getReceiversCounter$kotlinx_coroutines_core();
            if(s1.id * ((long)BufferedChannelKt.SEGMENT_SIZE) < v5) {
                s1.cleanPrev();
                return null;
            }
            return null;
        }
        return s1;
    }

    public static final boolean access$isClosedForSend0(BufferedChannel bufferedChannel0, long v) {
        return bufferedChannel0.k(v, false);
    }

    public static final void access$onClosedReceiveCatchingOnNoWaiterSuspend(BufferedChannel bufferedChannel0, r r0) {
        bufferedChannel0.getClass();
        Throwable throwable0 = bufferedChannel0.g();
        r0.resumeWith(Result.constructor-impl(kotlinx.coroutines.channels.r.box-impl(kotlinx.coroutines.channels.r.Companion.closed-JP2dKIU(throwable0))));
    }

    public static final void access$onClosedReceiveOnNoWaiterSuspend(BufferedChannel bufferedChannel0, r r0) {
        bufferedChannel0.getClass();
        r0.resumeWith(Result.constructor-impl(kotlin.r.createFailure(bufferedChannel0.h())));
    }

    public static final Object access$onClosedSend(BufferedChannel bufferedChannel0, Object object0, d d0) {
        return bufferedChannel0.p(object0, d0);
    }

    public static final void access$onClosedSendOnNoWaiterSuspend(BufferedChannel bufferedChannel0, Object object0, r r0) {
        l l0 = bufferedChannel0.onUndeliveredElement;
        if(l0 != null) {
            OnUndeliveredElementKt.callUndeliveredElement(l0, object0, r0.getContext());
        }
        r0.resumeWith(Result.constructor-impl(kotlin.r.createFailure(bufferedChannel0.i())));
    }

    public static final void access$prepareReceiverForSuspension(BufferedChannel bufferedChannel0, C1 c10, s s0, int v) {
        bufferedChannel0.onReceiveEnqueued();
        c10.invokeOnCancellation(s0, v);
    }

    public static final void access$prepareSenderForSuspension(BufferedChannel bufferedChannel0, C1 c10, s s0, int v) {
        bufferedChannel0.getClass();
        c10.invokeOnCancellation(s0, v + BufferedChannelKt.SEGMENT_SIZE);
    }

    public static final Object access$processResultSelectReceive(BufferedChannel bufferedChannel0, Object object0, Object object1) {
        bufferedChannel0.getClass();
        if(object1 == BufferedChannelKt.getCHANNEL_CLOSED()) {
            throw bufferedChannel0.h();
        }
        return object1;
    }

    public static final Object access$processResultSelectReceiveCatching(BufferedChannel bufferedChannel0, Object object0, Object object1) {
        bufferedChannel0.getClass();
        if(object1 == BufferedChannelKt.getCHANNEL_CLOSED()) {
            Throwable throwable0 = bufferedChannel0.g();
            return kotlinx.coroutines.channels.r.box-impl(kotlinx.coroutines.channels.r.Companion.closed-JP2dKIU(throwable0));
        }
        return kotlinx.coroutines.channels.r.box-impl(kotlinx.coroutines.channels.r.Companion.success-JP2dKIU(object1));
    }

    public static final Object access$processResultSelectReceiveOrNull(BufferedChannel bufferedChannel0, Object object0, Object object1) {
        bufferedChannel0.getClass();
        if(object1 == BufferedChannelKt.getCHANNEL_CLOSED()) {
            if(bufferedChannel0.g() != null) {
                throw bufferedChannel0.h();
            }
            return null;
        }
        return object1;
    }

    public static final Object access$processResultSelectSend(BufferedChannel bufferedChannel0, Object object0, Object object1) {
        bufferedChannel0.getClass();
        if(object1 == BufferedChannelKt.getCHANNEL_CLOSED()) {
            throw bufferedChannel0.i();
        }
        return bufferedChannel0;
    }

    public static final Object access$receiveOnNoWaiterSuspend(BufferedChannel bufferedChannel0, s s0, int v, long v1, d d0) {
        return bufferedChannel0.s(s0, v, v1, d0);
    }

    public static final void access$registerSelectForReceive(BufferedChannel bufferedChannel0, n n0, Object object0) {
        Object object1;
        bufferedChannel0.getClass();
        s s0 = (s)BufferedChannel.i.get(bufferedChannel0);
        while(true) {
            if(bufferedChannel0.isClosedForReceive()) {
                n0.selectInRegistrationPhase(BufferedChannelKt.getCHANNEL_CLOSED());
                return;
            }
            long v = BufferedChannel.e.getAndIncrement(bufferedChannel0);
            long v1 = v / ((long)BufferedChannelKt.SEGMENT_SIZE);
            int v2 = (int)(v % ((long)BufferedChannelKt.SEGMENT_SIZE));
            if(s0.id != v1) {
                s s1 = bufferedChannel0.f(v1, s0);
                if(s1 == null) {
                    continue;
                }
                s0 = s1;
            }
            object1 = BufferedChannel.access$updateCellReceive(bufferedChannel0, s0, v2, v, n0);
            if(object1 == BufferedChannelKt.access$getSUSPEND$p()) {
                C1 c10 = n0 instanceof C1 ? ((C1)n0) : null;
                if(c10 == null) {
                    return;
                }
                BufferedChannel.access$prepareReceiverForSuspension(bufferedChannel0, c10, s0, v2);
                return;
            }
            if(object1 != BufferedChannelKt.access$getFAILED$p()) {
                break;
            }
            if(v < bufferedChannel0.getSendersCounter$kotlinx_coroutines_core()) {
                s0.cleanPrev();
            }
        }
        if(object1 == BufferedChannelKt.access$getSUSPEND_NO_WAITER$p()) {
            throw new IllegalStateException("unexpected");
        }
        s0.cleanPrev();
        n0.selectInRegistrationPhase(object1);
    }

    public static final Object access$sendOnNoWaiterSuspend(BufferedChannel bufferedChannel0, s s0, int v, Object object0, long v1, d d0) {
        return bufferedChannel0.v(s0, v, object0, v1, d0);
    }

    public static final Object access$updateCellReceive(BufferedChannel bufferedChannel0, s s0, int v, long v1, Object object0) {
        return bufferedChannel0.y(s0, v, object0, v1);
    }

    public static final int access$updateCellSend(BufferedChannel bufferedChannel0, s s0, int v, Object object0, long v1, Object object1, boolean z) {
        bufferedChannel0.getClass();
        s0.storeElement$kotlinx_coroutines_core(v, object0);
        if(z) {
            return bufferedChannel0.z(s0, v, object0, v1, object1, true);
        }
        Object object2 = s0.getState$kotlinx_coroutines_core(v);
        if(object2 == null) {
            if(bufferedChannel0.a(v1)) {
                return s0.casState$kotlinx_coroutines_core(v, null, BufferedChannelKt.BUFFERED) ? 1 : bufferedChannel0.z(s0, v, object0, v1, object1, false);
            }
            if(object1 == null) {
                return 3;
            }
            return s0.casState$kotlinx_coroutines_core(v, null, object1) ? 2 : bufferedChannel0.z(s0, v, object0, v1, object1, false);
        }
        if(object2 instanceof C1) {
            s0.cleanElement$kotlinx_coroutines_core(v);
            if(bufferedChannel0.w(object2, object0)) {
                s0.setState$kotlinx_coroutines_core(v, BufferedChannelKt.access$getDONE_RCV$p());
                bufferedChannel0.onReceiveDequeued();
                return 0;
            }
            if(s0.getAndSetState$kotlinx_coroutines_core(v, BufferedChannelKt.access$getINTERRUPTED_RCV$p()) != BufferedChannelKt.access$getINTERRUPTED_RCV$p()) {
                s0.onCancelledRequest(v, true);
            }
            return 5;
        }
        return bufferedChannel0.z(s0, v, object0, v1, object1, false);
    }

    public final boolean b(Throwable throwable0, boolean z) {
        Object object0;
        long v3;
        boolean z1;
        AtomicLongFieldUpdater atomicLongFieldUpdater0 = BufferedChannel.d;
        if(z) {
            while(true) {
                long v = atomicLongFieldUpdater0.get(this);
                if(((int)(v >> 60)) != 0 || atomicLongFieldUpdater0.compareAndSet(this, v, 0x1000000000000000L + (v & 0xFFFFFFFFFFFFFFFL))) {
                    break;
                }
            }
        }
        N n0 = BufferedChannelKt.access$getNO_CLOSE_CAUSE$p();
        while(true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = BufferedChannel.k;
            if(atomicReferenceFieldUpdater0.compareAndSet(this, n0, throwable0)) {
                z1 = true;
                break;
            }
            if(atomicReferenceFieldUpdater0.get(this) != n0) {
                z1 = false;
                break;
            }
        }
        if(z) {
            do {
                long v1 = atomicLongFieldUpdater0.get(this);
            }
            while(!atomicLongFieldUpdater0.compareAndSet(this, v1, 0x3000000000000000L + (v1 & 0xFFFFFFFFFFFFFFFL)));
        }
        else {
        alab1:
            while(true) {
                long v2 = atomicLongFieldUpdater0.get(this);
                switch(((int)(v2 >> 60))) {
                    case 0: {
                        v3 = 0x2000000000000000L + (v2 & 0xFFFFFFFFFFFFFFFL);
                        break;
                    }
                    case 1: {
                        v3 = 0x3000000000000000L + (v2 & 0xFFFFFFFFFFFFFFFL);
                        break;
                    }
                    default: {
                        break alab1;
                    }
                }
                if(atomicLongFieldUpdater0.compareAndSet(this, v2, v3)) {
                    break;
                }
            }
        }
        this.isClosedForSend();
        this.onClosedIdempotent();
        if(z1) {
            while(true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater1 = BufferedChannel.l;
                object0 = atomicReferenceFieldUpdater1.get(this);
                N n1 = object0 == null ? BufferedChannelKt.access$getCLOSE_HANDLER_CLOSED$p() : BufferedChannelKt.access$getCLOSE_HANDLER_INVOKED$p();
            label_30:
                if(atomicReferenceFieldUpdater1.compareAndSet(this, object0, n1)) {
                    break;
                }
                if(atomicReferenceFieldUpdater1.get(this) != object0) {
                    continue;
                }
                if(false) {
                    break;
                }
                goto label_30;
            }
            if(object0 != null) {
                l l0 = (l)M.beforeCheckcastToFunctionOfArity(object0, 1);
                ((l)object0).invoke(this.g());
                return true;
            }
        }
        return z1;
    }

    public final s c(long v) {
        Object object3;
        long v2;
        Object object0 = BufferedChannel.j.get(this);
        s s0 = (s)BufferedChannel.h.get(this);
        if(s0.id > ((s)object0).id) {
            object0 = s0;
        }
        s s1 = (s)BufferedChannel.i.get(this);
        if(s1.id > ((s)object0).id) {
            object0 = s1;
        }
        s s2 = (s)f.close(((g)object0));
        if(this.l()) {
            s s3 = s2;
        alab1:
            while(true) {
                int v1 = BufferedChannelKt.SEGMENT_SIZE - 1;
                while(-1 < v1) {
                    v2 = s3.id * ((long)BufferedChannelKt.SEGMENT_SIZE) + ((long)v1);
                    if(v2 >= this.getReceiversCounter$kotlinx_coroutines_core()) {
                        do {
                            Object object1 = s3.getState$kotlinx_coroutines_core(v1);
                            if(object1 != null && object1 != BufferedChannelKt.access$getIN_BUFFER$p()) {
                                if(object1 != BufferedChannelKt.BUFFERED) {
                                    goto label_20;
                                }
                                break alab1;
                            }
                        }
                        while(!s3.casState$kotlinx_coroutines_core(v1, object1, BufferedChannelKt.getCHANNEL_CLOSED()));
                        s3.onSlotCleaned();
                    label_20:
                        --v1;
                        continue;
                    }
                    v2 = -1L;
                    break alab1;
                }
                s3 = (s)s3.getPrev();
                if(s3 == null) {
                    v2 = -1L;
                    break;
                }
                else {
                    continue;
                }
                goto label_31;
            }
            if(v2 != -1L) {
                this.d(v2);
            }
        }
    label_31:
        Object object2 = kotlinx.coroutines.internal.q.constructor-impl$default(null, 1, null);
        s s4 = s2;
    alab2:
        while(s4 != null) {
            int v3 = BufferedChannelKt.SEGMENT_SIZE - 1;
            while(-1 < v3) {
                if(s4.id * ((long)BufferedChannelKt.SEGMENT_SIZE) + ((long)v3) < v) {
                    break alab2;
                }
            alab3:
                while(true) {
                    do {
                        do {
                            object3 = s4.getState$kotlinx_coroutines_core(v3);
                            if(object3 == null || object3 == BufferedChannelKt.access$getIN_BUFFER$p()) {
                                goto label_49;
                            }
                            if(!(object3 instanceof E)) {
                                goto label_44;
                            }
                        }
                        while(!s4.casState$kotlinx_coroutines_core(v3, object3, BufferedChannelKt.getCHANNEL_CLOSED()));
                        object2 = kotlinx.coroutines.internal.q.plus-FjFbRPM(object2, ((E)object3).waiter);
                        s4.onCancelledRequest(v3, true);
                        break alab3;
                    label_44:
                        if(!(object3 instanceof C1)) {
                            break alab3;
                        }
                    }
                    while(!s4.casState$kotlinx_coroutines_core(v3, object3, BufferedChannelKt.getCHANNEL_CLOSED()));
                    object2 = kotlinx.coroutines.internal.q.plus-FjFbRPM(object2, object3);
                    s4.onCancelledRequest(v3, true);
                    break;
                label_49:
                    if(s4.casState$kotlinx_coroutines_core(v3, object3, BufferedChannelKt.getCHANNEL_CLOSED())) {
                        s4.onSlotCleaned();
                        break;
                    }
                }
                --v3;
            }
            s4 = (s)s4.getPrev();
        }
        if(object2 != null) {
            if(!(object2 instanceof ArrayList)) {
                this.u(((C1)object2), true);
                return s2;
            }
            A.checkNotNull(object2, "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>{ kotlin.collections.TypeAliasesKt.ArrayList<E of kotlinx.coroutines.internal.InlineList> }");
            for(int v4 = ((ArrayList)object2).size() - 1; -1 < v4; --v4) {
                this.u(((C1)((ArrayList)object2).get(v4)), true);
            }
        }
        return s2;
    }

    @Override  // kotlinx.coroutines.channels.k
    public final void cancel() {
        this.cancelImpl$kotlinx_coroutines_core(null);
    }

    @Override  // kotlinx.coroutines.channels.k
    public final void cancel(CancellationException cancellationException0) {
        this.cancelImpl$kotlinx_coroutines_core(cancellationException0);
    }

    @Override  // kotlinx.coroutines.channels.k
    public final boolean cancel(Throwable throwable0) {
        return this.cancelImpl$kotlinx_coroutines_core(throwable0);
    }

    public boolean cancelImpl$kotlinx_coroutines_core(Throwable throwable0) {
        if(throwable0 == null) {
            throwable0 = new CancellationException("Channel was cancelled");
        }
        return this.b(throwable0, true);
    }

    public final void checkSegmentStructureInvariants() {
        boolean z = this.m();
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = BufferedChannel.i;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater1 = BufferedChannel.j;
        if(z) {
            if(atomicReferenceFieldUpdater1.get(this) != BufferedChannelKt.access$getNULL_SEGMENT$p()) {
                throw new IllegalStateException(("bufferEndSegment must be NULL_SEGMENT for rendezvous and unlimited channels; they do not manipulate it.\nChannel state: " + this).toString());
            }
        }
        else if(((s)atomicReferenceFieldUpdater0.get(this)).id > ((s)atomicReferenceFieldUpdater1.get(this)).id) {
            throw new IllegalStateException(("bufferEndSegment should not have lower id than receiveSegment.\nChannel state: " + this).toString());
        }
        s[] arr_s = new s[3];
        arr_s[0] = atomicReferenceFieldUpdater0.get(this);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = BufferedChannel.h;
        arr_s[1] = atomicReferenceFieldUpdater2.get(this);
        arr_s[2] = atomicReferenceFieldUpdater1.get(this);
        Iterable iterable0 = h0.listOf(arr_s);
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: iterable0) {
            if(((s)object0) != BufferedChannelKt.access$getNULL_SEGMENT$p()) {
                arrayList0.add(object0);
            }
        }
        Iterator iterator1 = arrayList0.iterator();
        if(!iterator1.hasNext()) {
            throw new NoSuchElementException();
        }
        Object object1 = iterator1.next();
        if(iterator1.hasNext()) {
            long v = ((s)object1).id;
            while(true) {
                Object object2 = iterator1.next();
                long v1 = ((s)object2).id;
                if(v > v1) {
                    object1 = object2;
                    v = v1;
                }
                if(!iterator1.hasNext()) {
                    break;
                }
            }
        }
        s s0 = (s)object1;
        if(s0.getPrev() != null) {
            throw new IllegalStateException(("All processed segments should be unreachable from the data structure, but the `prev` link of the leftmost segment is non-null.\nChannel state: " + this).toString());
        }
        while(s0.getNext() != null) {
            g g0 = s0.getNext();
            A.checkNotNull(g0);
            if(((s)g0).getPrev() != null) {
                g g1 = s0.getNext();
                A.checkNotNull(g1);
                if(((s)g1).getPrev() != s0) {
                    throw new IllegalStateException(("The `segment.next.prev === segment` invariant is violated.\nChannel state: " + this).toString());
                }
            }
            int v2 = BufferedChannelKt.SEGMENT_SIZE;
            int v4 = 0;
            for(int v3 = 0; v3 < v2; ++v3) {
                Object object3 = s0.getState$kotlinx_coroutines_core(v3);
                if(!A.areEqual(object3, BufferedChannelKt.BUFFERED) && !(object3 instanceof C1)) {
                    if(((A.areEqual(object3, BufferedChannelKt.access$getINTERRUPTED_RCV$p()) ? true : A.areEqual(object3, BufferedChannelKt.access$getINTERRUPTED_SEND$p())) ? true : A.areEqual(object3, BufferedChannelKt.getCHANNEL_CLOSED()))) {
                        if(s0.getElement$kotlinx_coroutines_core(v3) != null) {
                            throw new IllegalStateException("Check failed.");
                        }
                        ++v4;
                        continue;
                    }
                    else {
                        if(!(A.areEqual(object3, BufferedChannelKt.access$getPOISONED$p()) ? true : A.areEqual(object3, BufferedChannelKt.access$getDONE_RCV$p()))) {
                            throw new IllegalStateException(("Unexpected segment cell state: " + object3 + ".\nChannel state: " + this).toString());
                        }
                        if(s0.getElement$kotlinx_coroutines_core(v3) != null) {
                            throw new IllegalStateException("Check failed.");
                        }
                    }
                }
            }
            if(v4 == BufferedChannelKt.SEGMENT_SIZE && (s0 != atomicReferenceFieldUpdater0.get(this) && s0 != atomicReferenceFieldUpdater2.get(this) && s0 != atomicReferenceFieldUpdater1.get(this))) {
                throw new IllegalStateException(("Logically removed segment is reachable.\nChannel state: " + this).toString());
            }
            g g2 = s0.getNext();
            A.checkNotNull(g2);
            s0 = (s)g2;
        }
    }

    @Override  // kotlinx.coroutines.channels.k
    public boolean close(Throwable throwable0) {
        return this.b(throwable0, false);
    }

    public final void d(long v) {
        UndeliveredElementException undeliveredElementException0;
        l l0;
        Object object0;
        int v4;
        long v1;
        s s0 = (s)BufferedChannel.i.get(this);
        while(true) {
            while(true) {
                while(true) {
                    while(true) {
                        do {
                        label_1:
                            AtomicLongFieldUpdater atomicLongFieldUpdater0 = BufferedChannel.e;
                            v1 = atomicLongFieldUpdater0.get(this);
                            long v2 = BufferedChannel.f.get(this);
                            if(v < Math.max(((long)this.b) + v1, v2)) {
                                return;
                            }
                        }
                        while(!atomicLongFieldUpdater0.compareAndSet(this, v1, v1 + 1L));
                        long v3 = v1 / ((long)BufferedChannelKt.SEGMENT_SIZE);
                        v4 = (int)(v1 % ((long)BufferedChannelKt.SEGMENT_SIZE));
                        if(s0.id == v3) {
                            break;
                        }
                        s s1 = this.f(v3, s0);
                        if(s1 != null) {
                            s0 = s1;
                            break;
                        }
                    }
                    object0 = this.y(s0, v4, null, v1);
                    if(object0 != BufferedChannelKt.access$getFAILED$p()) {
                        break;
                    }
                    if(v1 < this.getSendersCounter$kotlinx_coroutines_core()) {
                        s0.cleanPrev();
                    }
                }
                s0.cleanPrev();
                l0 = this.onUndeliveredElement;
                if(l0 == null) {
                    goto label_1;
                }
                break;
            }
            undeliveredElementException0 = OnUndeliveredElementKt.callUndeliveredElementCatchingException$default(l0, object0, null, 2, null);
            if(undeliveredElementException0 == null) {
                goto label_1;
            }
            break;
        }
        throw undeliveredElementException0;
    }

    public final void e() {
        Object object2;
        Object object0;
        if(this.m()) {
            return;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = BufferedChannel.j;
        s s0 = (s)atomicReferenceFieldUpdater0.get(this);
    alab3:
        while(true) {
            long v = BufferedChannel.f.getAndIncrement(this);
            long v1 = v / ((long)BufferedChannelKt.SEGMENT_SIZE);
            if(this.getSendersCounter$kotlinx_coroutines_core() <= v) {
                if(s0.id < v1 && s0.getNext() != null) {
                    this.n(v1, s0);
                }
                BufferedChannel.j(this);
                return;
            }
            if(s0.id != v1) {
                p p0 = (p)BufferedChannelKt.createSegmentFunction();
            alab1:
                while(true) {
                    object0 = f.findSegmentInternal(s0, v1, p0);
                    if(kotlinx.coroutines.internal.L.isClosed-impl(object0)) {
                        break;
                    }
                    K k0 = kotlinx.coroutines.internal.L.getSegment-impl(object0);
                    while(true) {
                        K k1 = (K)atomicReferenceFieldUpdater0.get(this);
                        if(k1.id >= k0.id) {
                            break alab1;
                        }
                        if(!k0.tryIncPointers$kotlinx_coroutines_core()) {
                            break;
                        }
                        do {
                            if(atomicReferenceFieldUpdater0.compareAndSet(this, k1, k0)) {
                                if(k1.decPointers$kotlinx_coroutines_core()) {
                                    k1.remove();
                                }
                                break alab1;
                            }
                        }
                        while(atomicReferenceFieldUpdater0.get(this) == k1);
                        if(k0.decPointers$kotlinx_coroutines_core()) {
                            k0.remove();
                        }
                    }
                }
                s s1 = null;
                if(kotlinx.coroutines.internal.L.isClosed-impl(object0)) {
                    this.isClosedForSend();
                    this.n(v1, s0);
                    BufferedChannel.j(this);
                }
                else {
                    s s2 = (s)kotlinx.coroutines.internal.L.getSegment-impl(object0);
                    long v2 = s2.id;
                    if(v2 > v1) {
                        long v3 = (long)BufferedChannelKt.SEGMENT_SIZE;
                        if(BufferedChannel.f.compareAndSet(this, v + 1L, v2 * v3)) {
                            AtomicLongFieldUpdater atomicLongFieldUpdater0 = BufferedChannel.g;
                            if((atomicLongFieldUpdater0.addAndGet(this, s2.id * v3 - v) & 0x4000000000000000L) != 0L) {
                                while((atomicLongFieldUpdater0.get(this) & 0x4000000000000000L) != 0L) {
                                }
                            }
                        }
                        else {
                            BufferedChannel.j(this);
                        }
                    }
                    else {
                        s1 = s2;
                    }
                }
                if(s1 == null) {
                    continue;
                }
                s0 = s1;
            }
            int v4 = (int)(v % ((long)BufferedChannelKt.SEGMENT_SIZE));
            Object object1 = s0.getState$kotlinx_coroutines_core(v4);
            AtomicLongFieldUpdater atomicLongFieldUpdater1 = BufferedChannel.e;
            if(!(object1 instanceof C1) || v < atomicLongFieldUpdater1.get(this) || !s0.casState$kotlinx_coroutines_core(v4, object1, BufferedChannelKt.access$getRESUMING_BY_EB$p())) {
            alab2:
                do {
                    do {
                    label_60:
                        object2 = s0.getState$kotlinx_coroutines_core(v4);
                        if(!(object2 instanceof C1)) {
                            goto label_72;
                        }
                        if(v >= atomicLongFieldUpdater1.get(this)) {
                            continue alab2;
                        }
                    }
                    while(!s0.casState$kotlinx_coroutines_core(v4, object2, new E(((C1)object2))));
                    break alab3;
                }
                while(!s0.casState$kotlinx_coroutines_core(v4, object2, BufferedChannelKt.access$getRESUMING_BY_EB$p()));
                if(this.x(object2, s0, v4)) {
                    s0.setState$kotlinx_coroutines_core(v4, BufferedChannelKt.BUFFERED);
                }
                else {
                    s0.setState$kotlinx_coroutines_core(v4, BufferedChannelKt.access$getINTERRUPTED_SEND$p());
                    s0.onCancelledRequest(v4, false);
                    goto label_73;
                label_72:
                    if(object2 == BufferedChannelKt.access$getINTERRUPTED_SEND$p()) {
                    label_73:
                        BufferedChannel.j(this);
                        continue;
                    }
                    if(object2 != null) {
                        if(object2 != BufferedChannelKt.BUFFERED && object2 != BufferedChannelKt.access$getPOISONED$p() && object2 != BufferedChannelKt.access$getDONE_RCV$p() && object2 != BufferedChannelKt.access$getINTERRUPTED_RCV$p() && object2 != BufferedChannelKt.getCHANNEL_CLOSED()) {
                            if(object2 != BufferedChannelKt.access$getRESUMING_BY_RCV$p()) {
                                throw new IllegalStateException(("Unexpected cell state: " + object2).toString());
                            }
                            goto label_60;
                        }
                    }
                    else if(s0.casState$kotlinx_coroutines_core(v4, null, BufferedChannelKt.access$getIN_BUFFER$p())) {
                    }
                    else {
                        goto label_60;
                    }
                }
            }
            else if(this.x(object1, s0, v4)) {
                s0.setState$kotlinx_coroutines_core(v4, BufferedChannelKt.BUFFERED);
            }
            else {
                s0.setState$kotlinx_coroutines_core(v4, BufferedChannelKt.access$getINTERRUPTED_SEND$p());
                s0.onCancelledRequest(v4, false);
                BufferedChannel.j(this);
                continue;
            }
            break;
        }
        BufferedChannel.j(this);
    }

    public final s f(long v, s s0) {
        Object object0;
        p p0 = (p)BufferedChannelKt.createSegmentFunction();
    alab1:
        while(true) {
            object0 = f.findSegmentInternal(s0, v, p0);
            if(kotlinx.coroutines.internal.L.isClosed-impl(object0)) {
                break;
            }
            K k0 = kotlinx.coroutines.internal.L.getSegment-impl(object0);
            while(true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = BufferedChannel.i;
                K k1 = (K)atomicReferenceFieldUpdater0.get(this);
                if(k1.id >= k0.id) {
                    break alab1;
                }
                if(!k0.tryIncPointers$kotlinx_coroutines_core()) {
                    break;
                }
                do {
                    if(atomicReferenceFieldUpdater0.compareAndSet(this, k1, k0)) {
                        if(!k1.decPointers$kotlinx_coroutines_core()) {
                            break alab1;
                        }
                        k1.remove();
                        break alab1;
                    }
                }
                while(atomicReferenceFieldUpdater0.get(this) == k1);
                if(k0.decPointers$kotlinx_coroutines_core()) {
                    k0.remove();
                }
            }
        }
        if(kotlinx.coroutines.internal.L.isClosed-impl(object0)) {
            this.isClosedForSend();
            long v1 = this.getSendersCounter$kotlinx_coroutines_core();
            if(s0.id * ((long)BufferedChannelKt.SEGMENT_SIZE) >= v1) {
                return null;
            }
            s0.cleanPrev();
            return null;
        }
        s s1 = (s)kotlinx.coroutines.internal.L.getSegment-impl(object0);
        if(!this.m() && v <= BufferedChannel.f.get(this) / ((long)BufferedChannelKt.SEGMENT_SIZE)) {
            while(true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater1 = BufferedChannel.j;
                K k2 = (K)atomicReferenceFieldUpdater1.get(this);
                if(k2.id >= s1.id || !s1.tryIncPointers$kotlinx_coroutines_core()) {
                    break;
                }
            label_28:
                if(atomicReferenceFieldUpdater1.compareAndSet(this, k2, s1)) {
                    if(!k2.decPointers$kotlinx_coroutines_core()) {
                        break;
                    }
                    k2.remove();
                    break;
                }
                if(atomicReferenceFieldUpdater1.get(this) != k2) {
                    if(!s1.decPointers$kotlinx_coroutines_core()) {
                        continue;
                    }
                    s1.remove();
                    continue;
                }
                if(false) {
                    break;
                }
                goto label_28;
            }
        }
        long v2 = s1.id;
        if(v2 > v) {
            long v3 = v2 * ((long)BufferedChannelKt.SEGMENT_SIZE);
            do {
                long v4 = BufferedChannel.e.get(this);
            }
            while(v4 < v3 && !BufferedChannel.e.compareAndSet(this, v4, v3));
            long v5 = this.getSendersCounter$kotlinx_coroutines_core();
            if(s1.id * ((long)BufferedChannelKt.SEGMENT_SIZE) < v5) {
                s1.cleanPrev();
                return null;
            }
            return null;
        }
        return s1;
    }

    public final Throwable g() {
        return (Throwable)BufferedChannel.k.get(this);
    }

    @Override  // kotlinx.coroutines.channels.k
    public kotlinx.coroutines.selects.g getOnReceive() {
        A.checkNotNull(kotlinx.coroutines.channels.BufferedChannel.onReceive.1.INSTANCE, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \'clauseObject\')] kotlin.Any, @[ParameterName(name = \'select\')] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \'param\')] kotlin.Any?, kotlin.Unit>{ kotlinx.coroutines.selects.SelectKt.RegistrationFunction }");
        q q0 = (q)M.beforeCheckcastToFunctionOfArity(kotlinx.coroutines.channels.BufferedChannel.onReceive.1.INSTANCE, 3);
        A.checkNotNull(kotlinx.coroutines.channels.BufferedChannel.onReceive.2.INSTANCE, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \'clauseObject\')] kotlin.Any, @[ParameterName(name = \'param\')] kotlin.Any?, @[ParameterName(name = \'clauseResult\')] kotlin.Any?, kotlin.Any?>{ kotlinx.coroutines.selects.SelectKt.ProcessResultFunction }");
        return new h(this, q0, ((q)M.beforeCheckcastToFunctionOfArity(kotlinx.coroutines.channels.BufferedChannel.onReceive.2.INSTANCE, 3)), this.c);

        @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
        final class kotlinx.coroutines.channels.BufferedChannel.onReceive.1 extends FunctionReferenceImpl implements q {
            public static final kotlinx.coroutines.channels.BufferedChannel.onReceive.1 INSTANCE;

            static {
                kotlinx.coroutines.channels.BufferedChannel.onReceive.1.INSTANCE = new kotlinx.coroutines.channels.BufferedChannel.onReceive.1();
            }

            public kotlinx.coroutines.channels.BufferedChannel.onReceive.1() {
                super(3, BufferedChannel.class, "registerSelectForReceive", "registerSelectForReceive(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                this.invoke(((BufferedChannel)object0), ((n)object1), object2);
                return L.INSTANCE;
            }

            public final void invoke(BufferedChannel bufferedChannel0, n n0, Object object0) {
                BufferedChannel.access$registerSelectForReceive(bufferedChannel0, n0, object0);
            }
        }


        @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
        final class kotlinx.coroutines.channels.BufferedChannel.onReceive.2 extends FunctionReferenceImpl implements q {
            public static final kotlinx.coroutines.channels.BufferedChannel.onReceive.2 INSTANCE;

            static {
                kotlinx.coroutines.channels.BufferedChannel.onReceive.2.INSTANCE = new kotlinx.coroutines.channels.BufferedChannel.onReceive.2();
            }

            public kotlinx.coroutines.channels.BufferedChannel.onReceive.2() {
                super(3, BufferedChannel.class, "processResultSelectReceive", "processResultSelectReceive(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", 0);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((BufferedChannel)object0), object1, object2);
            }

            public final Object invoke(BufferedChannel bufferedChannel0, Object object0, Object object1) {
                return BufferedChannel.access$processResultSelectReceive(bufferedChannel0, object0, object1);
            }
        }

    }

    public static void getOnReceive$annotations() {
    }

    @Override  // kotlinx.coroutines.channels.k
    public kotlinx.coroutines.selects.g getOnReceiveCatching() {
        A.checkNotNull(kotlinx.coroutines.channels.BufferedChannel.onReceiveCatching.1.INSTANCE, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \'clauseObject\')] kotlin.Any, @[ParameterName(name = \'select\')] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \'param\')] kotlin.Any?, kotlin.Unit>{ kotlinx.coroutines.selects.SelectKt.RegistrationFunction }");
        q q0 = (q)M.beforeCheckcastToFunctionOfArity(kotlinx.coroutines.channels.BufferedChannel.onReceiveCatching.1.INSTANCE, 3);
        A.checkNotNull(kotlinx.coroutines.channels.BufferedChannel.onReceiveCatching.2.INSTANCE, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \'clauseObject\')] kotlin.Any, @[ParameterName(name = \'param\')] kotlin.Any?, @[ParameterName(name = \'clauseResult\')] kotlin.Any?, kotlin.Any?>{ kotlinx.coroutines.selects.SelectKt.ProcessResultFunction }");
        return new h(this, q0, ((q)M.beforeCheckcastToFunctionOfArity(kotlinx.coroutines.channels.BufferedChannel.onReceiveCatching.2.INSTANCE, 3)), this.c);

        @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
        final class kotlinx.coroutines.channels.BufferedChannel.onReceiveCatching.1 extends FunctionReferenceImpl implements q {
            public static final kotlinx.coroutines.channels.BufferedChannel.onReceiveCatching.1 INSTANCE;

            static {
                kotlinx.coroutines.channels.BufferedChannel.onReceiveCatching.1.INSTANCE = new kotlinx.coroutines.channels.BufferedChannel.onReceiveCatching.1();
            }

            public kotlinx.coroutines.channels.BufferedChannel.onReceiveCatching.1() {
                super(3, BufferedChannel.class, "registerSelectForReceive", "registerSelectForReceive(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                this.invoke(((BufferedChannel)object0), ((n)object1), object2);
                return L.INSTANCE;
            }

            public final void invoke(BufferedChannel bufferedChannel0, n n0, Object object0) {
                BufferedChannel.access$registerSelectForReceive(bufferedChannel0, n0, object0);
            }
        }


        @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
        final class kotlinx.coroutines.channels.BufferedChannel.onReceiveCatching.2 extends FunctionReferenceImpl implements q {
            public static final kotlinx.coroutines.channels.BufferedChannel.onReceiveCatching.2 INSTANCE;

            static {
                kotlinx.coroutines.channels.BufferedChannel.onReceiveCatching.2.INSTANCE = new kotlinx.coroutines.channels.BufferedChannel.onReceiveCatching.2();
            }

            public kotlinx.coroutines.channels.BufferedChannel.onReceiveCatching.2() {
                super(3, BufferedChannel.class, "processResultSelectReceiveCatching", "processResultSelectReceiveCatching(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", 0);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((BufferedChannel)object0), object1, object2);
            }

            public final Object invoke(BufferedChannel bufferedChannel0, Object object0, Object object1) {
                return BufferedChannel.access$processResultSelectReceiveCatching(bufferedChannel0, object0, object1);
            }
        }

    }

    public static void getOnReceiveCatching$annotations() {
    }

    @Override  // kotlinx.coroutines.channels.k
    public kotlinx.coroutines.selects.g getOnReceiveOrNull() {
        A.checkNotNull(kotlinx.coroutines.channels.BufferedChannel.onReceiveOrNull.1.INSTANCE, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \'clauseObject\')] kotlin.Any, @[ParameterName(name = \'select\')] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \'param\')] kotlin.Any?, kotlin.Unit>{ kotlinx.coroutines.selects.SelectKt.RegistrationFunction }");
        q q0 = (q)M.beforeCheckcastToFunctionOfArity(kotlinx.coroutines.channels.BufferedChannel.onReceiveOrNull.1.INSTANCE, 3);
        A.checkNotNull(kotlinx.coroutines.channels.BufferedChannel.onReceiveOrNull.2.INSTANCE, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \'clauseObject\')] kotlin.Any, @[ParameterName(name = \'param\')] kotlin.Any?, @[ParameterName(name = \'clauseResult\')] kotlin.Any?, kotlin.Any?>{ kotlinx.coroutines.selects.SelectKt.ProcessResultFunction }");
        return new h(this, q0, ((q)M.beforeCheckcastToFunctionOfArity(kotlinx.coroutines.channels.BufferedChannel.onReceiveOrNull.2.INSTANCE, 3)), this.c);

        @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
        final class kotlinx.coroutines.channels.BufferedChannel.onReceiveOrNull.1 extends FunctionReferenceImpl implements q {
            public static final kotlinx.coroutines.channels.BufferedChannel.onReceiveOrNull.1 INSTANCE;

            static {
                kotlinx.coroutines.channels.BufferedChannel.onReceiveOrNull.1.INSTANCE = new kotlinx.coroutines.channels.BufferedChannel.onReceiveOrNull.1();
            }

            public kotlinx.coroutines.channels.BufferedChannel.onReceiveOrNull.1() {
                super(3, BufferedChannel.class, "registerSelectForReceive", "registerSelectForReceive(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                this.invoke(((BufferedChannel)object0), ((n)object1), object2);
                return L.INSTANCE;
            }

            public final void invoke(BufferedChannel bufferedChannel0, n n0, Object object0) {
                BufferedChannel.access$registerSelectForReceive(bufferedChannel0, n0, object0);
            }
        }


        @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
        final class kotlinx.coroutines.channels.BufferedChannel.onReceiveOrNull.2 extends FunctionReferenceImpl implements q {
            public static final kotlinx.coroutines.channels.BufferedChannel.onReceiveOrNull.2 INSTANCE;

            static {
                kotlinx.coroutines.channels.BufferedChannel.onReceiveOrNull.2.INSTANCE = new kotlinx.coroutines.channels.BufferedChannel.onReceiveOrNull.2();
            }

            public kotlinx.coroutines.channels.BufferedChannel.onReceiveOrNull.2() {
                super(3, BufferedChannel.class, "processResultSelectReceiveOrNull", "processResultSelectReceiveOrNull(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", 0);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((BufferedChannel)object0), object1, object2);
            }

            public final Object invoke(BufferedChannel bufferedChannel0, Object object0, Object object1) {
                return BufferedChannel.access$processResultSelectReceiveOrNull(bufferedChannel0, object0, object1);
            }
        }

    }

    public static void getOnReceiveOrNull$annotations() {
    }

    @Override  // kotlinx.coroutines.channels.k
    public i getOnSend() {
        A.checkNotNull(kotlinx.coroutines.channels.BufferedChannel.onSend.1.INSTANCE, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \'clauseObject\')] kotlin.Any, @[ParameterName(name = \'select\')] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \'param\')] kotlin.Any?, kotlin.Unit>{ kotlinx.coroutines.selects.SelectKt.RegistrationFunction }");
        Object object0 = M.beforeCheckcastToFunctionOfArity(kotlinx.coroutines.channels.BufferedChannel.onSend.1.INSTANCE, 3);
        A.checkNotNull(kotlinx.coroutines.channels.BufferedChannel.onSend.2.INSTANCE, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \'clauseObject\')] kotlin.Any, @[ParameterName(name = \'param\')] kotlin.Any?, @[ParameterName(name = \'clauseResult\')] kotlin.Any?, kotlin.Any?>{ kotlinx.coroutines.selects.SelectKt.ProcessResultFunction }");
        return new j(this, ((q)object0), ((q)M.beforeCheckcastToFunctionOfArity(kotlinx.coroutines.channels.BufferedChannel.onSend.2.INSTANCE, 3)), null, 8, null);

        @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
        final class kotlinx.coroutines.channels.BufferedChannel.onSend.1 extends FunctionReferenceImpl implements q {
            public static final kotlinx.coroutines.channels.BufferedChannel.onSend.1 INSTANCE;

            static {
                kotlinx.coroutines.channels.BufferedChannel.onSend.1.INSTANCE = new kotlinx.coroutines.channels.BufferedChannel.onSend.1();
            }

            public kotlinx.coroutines.channels.BufferedChannel.onSend.1() {
                super(3, BufferedChannel.class, "registerSelectForSend", "registerSelectForSend(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                this.invoke(((BufferedChannel)object0), ((n)object1), object2);
                return L.INSTANCE;
            }

            public final void invoke(BufferedChannel bufferedChannel0, n n0, Object object0) {
                bufferedChannel0.t(n0, object0);
            }
        }


        @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
        final class kotlinx.coroutines.channels.BufferedChannel.onSend.2 extends FunctionReferenceImpl implements q {
            public static final kotlinx.coroutines.channels.BufferedChannel.onSend.2 INSTANCE;

            static {
                kotlinx.coroutines.channels.BufferedChannel.onSend.2.INSTANCE = new kotlinx.coroutines.channels.BufferedChannel.onSend.2();
            }

            public kotlinx.coroutines.channels.BufferedChannel.onSend.2() {
                super(3, BufferedChannel.class, "processResultSelectSend", "processResultSelectSend(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", 0);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((BufferedChannel)object0), object1, object2);
            }

            public final Object invoke(BufferedChannel bufferedChannel0, Object object0, Object object1) {
                return BufferedChannel.access$processResultSelectSend(bufferedChannel0, object0, object1);
            }
        }

    }

    public static void getOnSend$annotations() {
    }

    public final long getReceiversCounter$kotlinx_coroutines_core() {
        return BufferedChannel.e.get(this);
    }

    public final long getSendersCounter$kotlinx_coroutines_core() {
        return BufferedChannel.d.get(this) & 0xFFFFFFFFFFFFFFFL;
    }

    public final Throwable h() {
        Throwable throwable0 = this.g();
        return throwable0 == null ? new ClosedReceiveChannelException("Channel was closed") : throwable0;
    }

    public final boolean hasElements$kotlinx_coroutines_core() {
        while(true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = BufferedChannel.i;
            s s0 = (s)atomicReferenceFieldUpdater0.get(this);
            long v = this.getReceiversCounter$kotlinx_coroutines_core();
            if(Long.compare(this.getSendersCounter$kotlinx_coroutines_core(), v) <= 0) {
                return false;
            }
            int v1 = BufferedChannelKt.SEGMENT_SIZE;
            long v2 = v / ((long)v1);
            if(s0.id != v2) {
                s s1 = this.f(v2, s0);
                if(s1 == null) {
                    if(((s)atomicReferenceFieldUpdater0.get(this)).id >= v2) {
                        continue;
                    }
                    return false;
                }
                else {
                    s0 = s1;
                }
            }
            s0.cleanPrev();
            int v3 = (int)(v % ((long)v1));
            while(true) {
                Object object0 = s0.getState$kotlinx_coroutines_core(v3);
                if(object0 != null && object0 != BufferedChannelKt.access$getIN_BUFFER$p()) {
                    if(object0 != BufferedChannelKt.BUFFERED && (object0 == BufferedChannelKt.access$getINTERRUPTED_SEND$p() || object0 == BufferedChannelKt.getCHANNEL_CLOSED() || object0 == BufferedChannelKt.access$getDONE_RCV$p() || object0 == BufferedChannelKt.access$getPOISONED$p() || object0 != BufferedChannelKt.access$getRESUMING_BY_EB$p() && (object0 == BufferedChannelKt.access$getRESUMING_BY_RCV$p() || v != this.getReceiversCounter$kotlinx_coroutines_core()))) {
                        break;
                    }
                    return true;
                }
                if(s0.casState$kotlinx_coroutines_core(v3, object0, BufferedChannelKt.access$getPOISONED$p())) {
                    this.e();
                    break;
                }
            }
            BufferedChannel.e.compareAndSet(this, v, v + 1L);
        }
    }

    public final Throwable i() {
        Throwable throwable0 = this.g();
        return throwable0 == null ? new ClosedSendChannelException("Channel was closed") : throwable0;
    }

    @Override  // kotlinx.coroutines.channels.k
    public void invokeOnClose(l l0) {
        do {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = BufferedChannel.l;
            if(atomicReferenceFieldUpdater0.compareAndSet(this, null, l0)) {
                return;
            }
        }
        while(atomicReferenceFieldUpdater0.get(this) == null);
        Object object0;
        while((object0 = atomicReferenceFieldUpdater0.get(this)) == BufferedChannelKt.access$getCLOSE_HANDLER_CLOSED$p()) {
            N n0 = BufferedChannelKt.access$getCLOSE_HANDLER_CLOSED$p();
            N n1 = BufferedChannelKt.access$getCLOSE_HANDLER_INVOKED$p();
            do {
                if(atomicReferenceFieldUpdater0.compareAndSet(this, n0, n1)) {
                    l0.invoke(this.g());
                    return;
                }
            }
            while(atomicReferenceFieldUpdater0.get(this) == n0);
        }
        throw object0 == BufferedChannelKt.access$getCLOSE_HANDLER_INVOKED$p() ? new IllegalStateException("Another handler was already registered and successfully invoked") : new IllegalStateException(("Another handler is already registered: " + object0).toString());
    }

    @Override  // kotlinx.coroutines.channels.k
    public boolean isClosedForReceive() {
        return this.k(BufferedChannel.d.get(this), true);
    }

    public static void isClosedForReceive$annotations() {
    }

    @Override  // kotlinx.coroutines.channels.k
    public boolean isClosedForSend() {
        return this.k(BufferedChannel.d.get(this), false);
    }

    public static void isClosedForSend$annotations() {
    }

    @Override  // kotlinx.coroutines.channels.k
    public boolean isEmpty() {
        if(this.isClosedForReceive()) {
            return false;
        }
        return this.hasElements$kotlinx_coroutines_core() ? false : !this.isClosedForReceive();
    }

    public static void isEmpty$annotations() {
    }

    @Override  // kotlinx.coroutines.channels.k
    public kotlinx.coroutines.channels.m iterator() {
        return new kotlinx.coroutines.channels.g(this);
    }

    public static void j(BufferedChannel bufferedChannel0) {
        bufferedChannel0.getClass();
        AtomicLongFieldUpdater atomicLongFieldUpdater0 = BufferedChannel.g;
        if((atomicLongFieldUpdater0.addAndGet(bufferedChannel0, 1L) & 0x4000000000000000L) != 0L) {
            while((atomicLongFieldUpdater0.get(bufferedChannel0) & 0x4000000000000000L) != 0L) {
            }
        }
    }

    public final boolean k(long v, boolean z) {
        C1 c10;
        Object object1;
        switch(((int)(v >> 60))) {
            case 0: 
            case 1: {
                return false;
            }
            case 2: {
                this.c(v & 0xFFFFFFFFFFFFFFFL);
                return !z || !this.hasElements$kotlinx_coroutines_core();
            }
            case 3: {
                s s0 = this.c(v & 0xFFFFFFFFFFFFFFFL);
                l l0 = this.onUndeliveredElement;
                Throwable throwable0 = null;
                Object object0 = kotlinx.coroutines.internal.q.constructor-impl$default(null, 1, null);
            alab1:
                do {
                    int v1 = BufferedChannelKt.SEGMENT_SIZE - 1;
                    while(-1 < v1) {
                        long v2 = s0.id * ((long)BufferedChannelKt.SEGMENT_SIZE) + ((long)v1);
                    alab2:
                        do {
                            do {
                                do {
                                    do {
                                        object1 = s0.getState$kotlinx_coroutines_core(v1);
                                        if(object1 == BufferedChannelKt.access$getDONE_RCV$p()) {
                                            break alab1;
                                        }
                                        if(object1 != BufferedChannelKt.BUFFERED) {
                                            goto label_22;
                                        }
                                        if(v2 < this.getReceiversCounter$kotlinx_coroutines_core()) {
                                            break alab1;
                                        }
                                    }
                                    while(!s0.casState$kotlinx_coroutines_core(v1, object1, BufferedChannelKt.getCHANNEL_CLOSED()));
                                    if(l0 != null) {
                                        throwable0 = OnUndeliveredElementKt.callUndeliveredElementCatchingException(l0, s0.getElement$kotlinx_coroutines_core(v1), ((UndeliveredElementException)throwable0));
                                    }
                                    s0.cleanElement$kotlinx_coroutines_core(v1);
                                    s0.onSlotCleaned();
                                    break;
                                label_22:
                                    if(object1 == BufferedChannelKt.access$getIN_BUFFER$p() || object1 == null) {
                                        continue alab2;
                                    }
                                    if(object1 instanceof C1 || object1 instanceof E) {
                                        goto label_27;
                                    }
                                    if(object1 == BufferedChannelKt.access$getRESUMING_BY_EB$p() || object1 == BufferedChannelKt.access$getRESUMING_BY_RCV$p()) {
                                        break alab1;
                                    }
                                }
                                while(object1 == BufferedChannelKt.access$getRESUMING_BY_EB$p());
                                goto label_38;
                            label_27:
                                if(v2 < this.getReceiversCounter$kotlinx_coroutines_core()) {
                                    break alab1;
                                }
                                c10 = object1 instanceof E ? ((E)object1).waiter : ((C1)object1);
                            }
                            while(!s0.casState$kotlinx_coroutines_core(v1, object1, BufferedChannelKt.getCHANNEL_CLOSED()));
                            if(l0 != null) {
                                throwable0 = OnUndeliveredElementKt.callUndeliveredElementCatchingException(l0, s0.getElement$kotlinx_coroutines_core(v1), ((UndeliveredElementException)throwable0));
                            }
                            object0 = kotlinx.coroutines.internal.q.plus-FjFbRPM(object0, c10);
                            s0.cleanElement$kotlinx_coroutines_core(v1);
                            s0.onSlotCleaned();
                            goto label_38;
                        }
                        while(!s0.casState$kotlinx_coroutines_core(v1, object1, BufferedChannelKt.getCHANNEL_CLOSED()));
                        s0.onSlotCleaned();
                    label_38:
                        --v1;
                    }
                    s0 = (s)s0.getPrev();
                }
                while(s0 != null);
                if(object0 != null) {
                    if(object0 instanceof ArrayList) {
                        A.checkNotNull(object0, "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>{ kotlin.collections.TypeAliasesKt.ArrayList<E of kotlinx.coroutines.internal.InlineList> }");
                        for(int v3 = ((ArrayList)object0).size() - 1; -1 < v3; --v3) {
                            this.u(((C1)((ArrayList)object0).get(v3)), false);
                        }
                    }
                    else {
                        this.u(((C1)object0), false);
                    }
                }
                if(throwable0 != null) {
                    throw throwable0;
                }
                return true;
            }
            default: {
                throw new IllegalStateException(("unexpected close status: " + ((int)(v >> 60))).toString());
            }
        }
    }

    public boolean l() {
        return false;
    }

    public final boolean m() {
        long v = BufferedChannel.f.get(this);
        return v == 0L || v == 0x7FFFFFFFFFFFFFFFL;
    }

    public final void n(long v, s s0) {
        while(s0.id < v) {
            s s1 = (s)s0.getNext();
            if(s1 == null) {
                break;
            }
            s0 = s1;
        }
    alab1:
        while(true) {
            if(s0.isRemoved()) {
                s s2 = (s)s0.getNext();
                if(s2 != null) {
                    s0 = s2;
                    continue;
                }
            }
            while(true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = BufferedChannel.j;
                K k0 = (K)atomicReferenceFieldUpdater0.get(this);
                if(k0.id >= s0.id) {
                    break alab1;
                }
                if(!s0.tryIncPointers$kotlinx_coroutines_core()) {
                    break;
                }
                do {
                    if(atomicReferenceFieldUpdater0.compareAndSet(this, k0, s0)) {
                        if(!k0.decPointers$kotlinx_coroutines_core()) {
                            break alab1;
                        }
                        k0.remove();
                        return;
                    }
                }
                while(atomicReferenceFieldUpdater0.get(this) == k0);
                if(s0.decPointers$kotlinx_coroutines_core()) {
                    s0.remove();
                }
            }
        }
    }

    public final void o(n n0, Object object0) {
        l l0 = this.onUndeliveredElement;
        if(l0 != null) {
            OnUndeliveredElementKt.callUndeliveredElement(l0, object0, n0.getContext());
        }
        n0.selectInRegistrationPhase(BufferedChannelKt.getCHANNEL_CLOSED());
    }

    @Override  // kotlinx.coroutines.channels.k
    @kotlin.f
    public boolean offer(Object object0) {
        return kotlinx.coroutines.channels.i.offer(this, object0);
    }

    public void onClosedIdempotent() {
    }

    public void onReceiveDequeued() {
    }

    public void onReceiveEnqueued() {
    }

    public final Object p(Object object0, d d0) {
        kotlinx.coroutines.s s0 = new kotlinx.coroutines.s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(d0), 1);
        s0.initCancellability();
        l l0 = this.onUndeliveredElement;
        if(l0 == null) {
            s0.resumeWith(Result.constructor-impl(kotlin.r.createFailure(this.i())));
        }
        else {
            UndeliveredElementException undeliveredElementException0 = OnUndeliveredElementKt.callUndeliveredElementCatchingException$default(l0, object0, null, 2, null);
            if(undeliveredElementException0 == null) {
                s0.resumeWith(Result.constructor-impl(kotlin.r.createFailure(this.i())));
            }
            else {
                kotlin.g.addSuppressed(undeliveredElementException0, this.i());
                s0.resumeWith(Result.constructor-impl(kotlin.r.createFailure(undeliveredElementException0)));
            }
        }
        Object object1 = s0.getResult();
        if(object1 == a.getCOROUTINE_SUSPENDED()) {
            O7.f.probeCoroutineSuspended(d0);
        }
        return object1 == a.getCOROUTINE_SUSPENDED() ? object1 : L.INSTANCE;
    }

    @Override  // kotlinx.coroutines.channels.k
    @kotlin.f
    public Object poll() {
        return kotlinx.coroutines.channels.i.poll(this);
    }

    public static Object q(BufferedChannel bufferedChannel0, d d0) {
        BufferedChannel.receiveCatching.1 bufferedChannel$receiveCatching$10;
        if(d0 instanceof BufferedChannel.receiveCatching.1) {
            bufferedChannel$receiveCatching$10 = (BufferedChannel.receiveCatching.1)d0;
            int v = bufferedChannel$receiveCatching$10.label;
            if((v & 0x80000000) == 0) {
                bufferedChannel$receiveCatching$10 = new BufferedChannel.receiveCatching.1(bufferedChannel0, d0);
            }
            else {
                bufferedChannel$receiveCatching$10.label = v ^ 0x80000000;
            }
        }
        else {
            bufferedChannel$receiveCatching$10 = new BufferedChannel.receiveCatching.1(bufferedChannel0, d0);
        }
        Object object0 = bufferedChannel$receiveCatching$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(bufferedChannel$receiveCatching$10.label) {
            case 0: {
                kotlin.r.throwOnFailure(object0);
                s s0 = (s)BufferedChannel.i.get(bufferedChannel0);
                while(true) {
                    if(bufferedChannel0.isClosedForReceive()) {
                        Throwable throwable0 = bufferedChannel0.g();
                        return kotlinx.coroutines.channels.r.Companion.closed-JP2dKIU(throwable0);
                    }
                    long v1 = BufferedChannel.e.getAndIncrement(bufferedChannel0);
                    long v2 = v1 / ((long)BufferedChannelKt.SEGMENT_SIZE);
                    int v3 = (int)(v1 % ((long)BufferedChannelKt.SEGMENT_SIZE));
                    if(s0.id != v2) {
                        s s1 = bufferedChannel0.f(v2, s0);
                        if(s1 == null) {
                            continue;
                        }
                        s0 = s1;
                    }
                    Object object2 = BufferedChannel.access$updateCellReceive(bufferedChannel0, s0, v3, v1, null);
                    if(object2 == BufferedChannelKt.access$getSUSPEND$p()) {
                        break;
                    }
                    if(object2 == BufferedChannelKt.access$getFAILED$p()) {
                        if(v1 >= bufferedChannel0.getSendersCounter$kotlinx_coroutines_core()) {
                            continue;
                        }
                        s0.cleanPrev();
                        continue;
                    }
                    if(object2 == BufferedChannelKt.access$getSUSPEND_NO_WAITER$p()) {
                        bufferedChannel$receiveCatching$10.label = 1;
                        Object object3 = bufferedChannel0.r(s0, v3, v1, bufferedChannel$receiveCatching$10);
                        return object3 == object1 ? object1 : object3;
                    }
                    s0.cleanPrev();
                    return kotlinx.coroutines.channels.r.Companion.success-JP2dKIU(object2);
                }
                throw new IllegalStateException("unexpected");
            }
            case 1: {
                kotlin.r.throwOnFailure(object0);
                return ((kotlinx.coroutines.channels.r)object0).unbox-impl();
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }

    public final Object r(s s0, int v, long v1, d d0) {
        kotlinx.coroutines.channels.r r0;
        BufferedChannel.receiveCatchingOnNoWaiterSuspend.1 bufferedChannel$receiveCatchingOnNoWaiterSuspend$10;
        if(d0 instanceof BufferedChannel.receiveCatchingOnNoWaiterSuspend.1) {
            bufferedChannel$receiveCatchingOnNoWaiterSuspend$10 = (BufferedChannel.receiveCatchingOnNoWaiterSuspend.1)d0;
            int v2 = bufferedChannel$receiveCatchingOnNoWaiterSuspend$10.label;
            if((v2 & 0x80000000) == 0) {
                bufferedChannel$receiveCatchingOnNoWaiterSuspend$10 = new BufferedChannel.receiveCatchingOnNoWaiterSuspend.1(this, d0);
            }
            else {
                bufferedChannel$receiveCatchingOnNoWaiterSuspend$10.label = v2 ^ 0x80000000;
            }
        }
        else {
            bufferedChannel$receiveCatchingOnNoWaiterSuspend$10 = new BufferedChannel.receiveCatchingOnNoWaiterSuspend.1(this, d0);
        }
        Object object0 = bufferedChannel$receiveCatchingOnNoWaiterSuspend$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(bufferedChannel$receiveCatchingOnNoWaiterSuspend$10.label) {
            case 0: {
                kotlin.r.throwOnFailure(object0);
                bufferedChannel$receiveCatchingOnNoWaiterSuspend$10.L$0 = this;
                bufferedChannel$receiveCatchingOnNoWaiterSuspend$10.L$1 = s0;
                bufferedChannel$receiveCatchingOnNoWaiterSuspend$10.I$0 = v;
                bufferedChannel$receiveCatchingOnNoWaiterSuspend$10.J$0 = v1;
                bufferedChannel$receiveCatchingOnNoWaiterSuspend$10.label = 1;
                kotlinx.coroutines.s s1 = u.getOrCreateCancellableContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(bufferedChannel$receiveCatchingOnNoWaiterSuspend$10));
                try {
                    l l0 = null;
                    A.checkNotNull(s1, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuationImpl<kotlinx.coroutines.channels.ChannelResult<E of kotlinx.coroutines.channels.BufferedChannel.receiveCatchingOnNoWaiterSuspend_GKJJFZk$lambda$38>>");
                    z z0 = new z(s1);
                    Object object2 = BufferedChannel.access$updateCellReceive(this, s0, v, v1, z0);
                    if(object2 == BufferedChannelKt.access$getSUSPEND$p()) {
                        BufferedChannel.access$prepareReceiverForSuspension(this, z0, s0, v);
                    }
                    else {
                        if(object2 == BufferedChannelKt.access$getFAILED$p()) {
                            if(v1 < this.getSendersCounter$kotlinx_coroutines_core()) {
                                s0.cleanPrev();
                            }
                            s s2 = (s)BufferedChannel.i.get(this);
                            while(!this.isClosedForReceive()) {
                                long v3 = BufferedChannel.e.getAndIncrement(this);
                                long v4 = v3 / ((long)BufferedChannelKt.SEGMENT_SIZE);
                                int v5 = (int)(v3 % ((long)BufferedChannelKt.SEGMENT_SIZE));
                                if(s2.id != v4) {
                                    s s3 = this.f(v4, s2);
                                    if(s3 == null) {
                                        continue;
                                    }
                                    s2 = s3;
                                }
                                Object object3 = BufferedChannel.access$updateCellReceive(this, s2, v5, v3, z0);
                                if(object3 == BufferedChannelKt.access$getSUSPEND$p()) {
                                    BufferedChannel.access$prepareReceiverForSuspension(this, z0, s2, v5);
                                    goto label_67;
                                }
                                if(object3 == BufferedChannelKt.access$getFAILED$p()) {
                                    if(v3 >= this.getSendersCounter$kotlinx_coroutines_core()) {
                                        continue;
                                    }
                                    s2.cleanPrev();
                                    continue;
                                }
                                if(object3 == BufferedChannelKt.access$getSUSPEND_NO_WAITER$p()) {
                                    throw new IllegalStateException("unexpected");
                                }
                                s2.cleanPrev();
                                r0 = kotlinx.coroutines.channels.r.box-impl(kotlinx.coroutines.channels.r.Companion.success-JP2dKIU(object3));
                                l l1 = this.onUndeliveredElement;
                                if(l1 != null) {
                                    l0 = OnUndeliveredElementKt.bindCancellationFun(l1, object3, s1.getContext());
                                }
                                goto label_60;
                            }
                            BufferedChannel.access$onClosedReceiveCatchingOnNoWaiterSuspend(this, s1);
                            goto label_67;
                        }
                        else {
                            s0.cleanPrev();
                            r0 = kotlinx.coroutines.channels.r.box-impl(kotlinx.coroutines.channels.r.Companion.success-JP2dKIU(object2));
                            l l2 = this.onUndeliveredElement;
                            if(l2 != null) {
                                l0 = OnUndeliveredElementKt.bindCancellationFun(l2, object2, s1.getContext());
                            }
                        }
                    label_60:
                        s1.resume(r0, l0);
                    }
                }
                catch(Throwable throwable0) {
                    s1.releaseClaimedReusableContinuation$kotlinx_coroutines_core();
                    throw throwable0;
                }
            label_67:
                object0 = s1.getResult();
                if(object0 == a.getCOROUTINE_SUSPENDED()) {
                    O7.f.probeCoroutineSuspended(bufferedChannel$receiveCatchingOnNoWaiterSuspend$10);
                }
                return object0 == object1 ? object1 : ((kotlinx.coroutines.channels.r)object0).unbox-impl();
            }
            case 1: {
                s s4 = (s)bufferedChannel$receiveCatchingOnNoWaiterSuspend$10.L$1;
                BufferedChannel bufferedChannel0 = (BufferedChannel)bufferedChannel$receiveCatchingOnNoWaiterSuspend$10.L$0;
                kotlin.r.throwOnFailure(object0);
                return ((kotlinx.coroutines.channels.r)object0).unbox-impl();
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }

    @Override  // kotlinx.coroutines.channels.k
    public Object receive(d d0) {
        s s0 = (s)BufferedChannel.i.get(this);
        while(!this.isClosedForReceive()) {
            long v = BufferedChannel.e.getAndIncrement(this);
            long v1 = v / ((long)BufferedChannelKt.SEGMENT_SIZE);
            int v2 = (int)(v % ((long)BufferedChannelKt.SEGMENT_SIZE));
            if(s0.id != v1) {
                s s1 = this.f(v1, s0);
                if(s1 == null) {
                    continue;
                }
                s0 = s1;
            }
            Object object0 = BufferedChannel.access$updateCellReceive(this, s0, v2, v, null);
            if(object0 == BufferedChannelKt.access$getSUSPEND$p()) {
                throw new IllegalStateException("unexpected");
            }
            if(object0 == BufferedChannelKt.access$getFAILED$p()) {
                if(v >= this.getSendersCounter$kotlinx_coroutines_core()) {
                    continue;
                }
                s0.cleanPrev();
                continue;
            }
            if(object0 == BufferedChannelKt.access$getSUSPEND_NO_WAITER$p()) {
                return this.s(s0, v2, v, d0);
            }
            s0.cleanPrev();
            return object0;
        }
        throw kotlinx.coroutines.internal.M.recoverStackTrace(this.h());
    }

    @Override  // kotlinx.coroutines.channels.k
    public Object receiveCatching-JP2dKIU(d d0) {
        return BufferedChannel.q(this, d0);
    }

    @Override  // kotlinx.coroutines.channels.k
    @kotlin.f
    public Object receiveOrNull(d d0) {
        return kotlinx.coroutines.channels.i.receiveOrNull(this, d0);
    }

    public final Object s(s s0, int v, long v1, d d0) {
        kotlinx.coroutines.s s1 = u.getOrCreateCancellableContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(d0));
        try {
            l l0 = null;
            Object object0 = BufferedChannel.access$updateCellReceive(this, s0, v, v1, s1);
            if(object0 == BufferedChannelKt.access$getSUSPEND$p()) {
                BufferedChannel.access$prepareReceiverForSuspension(this, s1, s0, v);
            }
            else if(object0 == BufferedChannelKt.access$getFAILED$p()) {
                if(v1 < this.getSendersCounter$kotlinx_coroutines_core()) {
                    s0.cleanPrev();
                }
                s s2 = (s)BufferedChannel.i.get(this);
                while(!this.isClosedForReceive()) {
                    long v2 = BufferedChannel.e.getAndIncrement(this);
                    long v3 = v2 / ((long)BufferedChannelKt.SEGMENT_SIZE);
                    int v4 = (int)(v2 % ((long)BufferedChannelKt.SEGMENT_SIZE));
                    if(s2.id != v3) {
                        s s3 = this.f(v3, s2);
                        if(s3 == null) {
                            continue;
                        }
                        s2 = s3;
                    }
                    object0 = BufferedChannel.access$updateCellReceive(this, s2, v4, v2, s1);
                    if(object0 == BufferedChannelKt.access$getSUSPEND$p()) {
                        goto label_31;
                    }
                    if(object0 == BufferedChannelKt.access$getFAILED$p()) {
                        if(v2 >= this.getSendersCounter$kotlinx_coroutines_core()) {
                            continue;
                        }
                        s2.cleanPrev();
                        continue;
                    }
                    if(object0 == BufferedChannelKt.access$getSUSPEND_NO_WAITER$p()) {
                        throw new IllegalStateException("unexpected");
                    }
                    s2.cleanPrev();
                    l l1 = this.onUndeliveredElement;
                    if(l1 == null) {
                        s1.resume(object0, null);
                        goto label_49;
                    label_31:
                        if(s1 != null) {
                            l0 = s1;
                        }
                        if(l0 != null) {
                            BufferedChannel.access$prepareReceiverForSuspension(this, ((C1)l0), s2, v4);
                        }
                    }
                    else {
                        s1.resume(object0, OnUndeliveredElementKt.bindCancellationFun(l1, object0, s1.getContext()));
                    }
                    goto label_49;
                }
                BufferedChannel.access$onClosedReceiveOnNoWaiterSuspend(this, s1);
            }
            else {
                s0.cleanPrev();
                l l2 = this.onUndeliveredElement;
                if(l2 != null) {
                    l0 = OnUndeliveredElementKt.bindCancellationFun(l2, object0, s1.getContext());
                }
                s1.resume(object0, l0);
            }
        }
        catch(Throwable throwable0) {
            s1.releaseClaimedReusableContinuation$kotlinx_coroutines_core();
            throw throwable0;
        }
    label_49:
        Object object1 = s1.getResult();
        if(object1 == a.getCOROUTINE_SUSPENDED()) {
            O7.f.probeCoroutineSuspended(d0);
        }
        return object1;
    }

    @Override  // kotlinx.coroutines.channels.k
    public Object send(Object object0, d d0) {
        Object object1;
        int v3;
        long v1;
        s s0 = (s)BufferedChannel.h.get(this);
    alab1:
        while(true) {
            long v = BufferedChannel.d.getAndIncrement(this);
            v1 = 0xFFFFFFFFFFFFFFFL & v;
            boolean z = BufferedChannel.access$isClosedForSend0(this, v);
            long v2 = v1 / ((long)BufferedChannelKt.SEGMENT_SIZE);
            v3 = (int)(v1 % ((long)BufferedChannelKt.SEGMENT_SIZE));
            if(s0.id != v2) {
                s s1 = BufferedChannel.access$findSegmentSend(this, v2, s0);
                if(s1 == null) {
                    if(!z) {
                        continue;
                    }
                    object1 = this.p(object0, d0);
                    return object1 != a.getCOROUTINE_SUSPENDED() ? L.INSTANCE : object1;
                }
                else {
                    s0 = s1;
                }
            }
            switch(BufferedChannel.access$updateCellSend(this, s0, v3, object0, v1, null, z)) {
                case 0: {
                    s0.cleanPrev();
                    return L.INSTANCE;
                }
                case 1: {
                    return L.INSTANCE;
                }
                case 2: {
                    goto label_27;
                }
                case 3: {
                    goto label_24;
                }
                case 4: {
                    break alab1;
                }
                case 5: {
                    s0.cleanPrev();
                }
            }
        }
        if(v1 < this.getReceiversCounter$kotlinx_coroutines_core()) {
            s0.cleanPrev();
        }
        object1 = this.p(object0, d0);
        if(object1 == a.getCOROUTINE_SUSPENDED()) {
            return object1;
        label_24:
            object1 = this.v(s0, v3, object0, v1, d0);
            if(object1 == a.getCOROUTINE_SUSPENDED()) {
                return object1;
            label_27:
                if(z) {
                    s0.onSlotCleaned();
                    object1 = this.p(object0, d0);
                    if(object1 == a.getCOROUTINE_SUSPENDED()) {
                        return object1;
                    }
                }
            }
        }
        return L.INSTANCE;
    }

    public Object sendBroadcast$kotlinx_coroutines_core(Object object0, d d0) {
        s s3;
        int v3;
        kotlinx.coroutines.s s0 = new kotlinx.coroutines.s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(d0), 1);
        s0.initCancellability();
        if(this.onUndeliveredElement != null) {
            throw new IllegalStateException("the `onUndeliveredElement` feature is unsupported for `sendBroadcast(e)`");
        }
        kotlinx.coroutines.channels.h h0 = new kotlinx.coroutines.channels.h(s0);
        s s1 = (s)BufferedChannel.h.get(this);
    alab1:
        while(true) {
            long v = BufferedChannel.d.getAndIncrement(this);
            long v1 = v & 0xFFFFFFFFFFFFFFFL;
            boolean z = BufferedChannel.access$isClosedForSend0(this, v);
            long v2 = v1 / ((long)BufferedChannelKt.SEGMENT_SIZE);
            v3 = (int)(v1 % ((long)BufferedChannelKt.SEGMENT_SIZE));
            if(Long.compare(s1.id, v2) == 0) {
            label_17:
                s3 = s1;
            }
            else {
                s s2 = BufferedChannel.access$findSegmentSend(this, v2, s1);
                if(s2 == null) {
                    if(!z) {
                        continue;
                    }
                    s0.resumeWith(O7.a.boxBoolean(false));
                    goto label_36;
                }
                else {
                    s3 = s2;
                    goto label_18;
                }
                goto label_17;
            }
        label_18:
            switch(BufferedChannel.access$updateCellSend(this, s3, v3, object0, v1, h0, z)) {
                case 0: {
                    goto label_34;
                }
                case 1: {
                    goto label_35;
                }
                case 2: {
                    goto label_28;
                }
                case 3: {
                    throw new IllegalStateException("unexpected");
                }
                case 4: {
                    break alab1;
                }
                case 5: {
                    s3.cleanPrev();
                    s1 = s3;
                    break;
                }
                default: {
                    s1 = s3;
                    break;
                }
            }
        }
        if(v1 < this.getReceiversCounter$kotlinx_coroutines_core()) {
            s3.cleanPrev();
        }
        s0.resumeWith(O7.a.boxBoolean(false));
        goto label_36;
    label_28:
        if(z) {
            s3.onSlotCleaned();
            s0.resumeWith(O7.a.boxBoolean(false));
        }
        else {
            BufferedChannel.access$prepareSenderForSuspension(this, h0, s3, v3);
            goto label_36;
        label_34:
            s3.cleanPrev();
        label_35:
            s0.resumeWith(O7.a.boxBoolean(true));
        }
    label_36:
        Object object1 = s0.getResult();
        if(object1 == a.getCOROUTINE_SUSPENDED()) {
            O7.f.probeCoroutineSuspended(d0);
        }
        return object1;
    }

    public boolean shouldSendSuspend$kotlinx_coroutines_core() {
        long v = BufferedChannel.d.get(this);
        return this.k(v, false) ? false : !this.a(v & 0xFFFFFFFFFFFFFFFL);
    }

    public void t(n n0, Object object0) {
        int v3;
        s s0 = (s)BufferedChannel.h.get(this);
    alab1:
        while(true) {
            long v = BufferedChannel.d.getAndIncrement(this);
            long v1 = 0xFFFFFFFFFFFFFFFL & v;
            boolean z = BufferedChannel.access$isClosedForSend0(this, v);
            long v2 = v1 / ((long)BufferedChannelKt.SEGMENT_SIZE);
            v3 = (int)(v1 % ((long)BufferedChannelKt.SEGMENT_SIZE));
            if(s0.id != v2) {
                s s1 = BufferedChannel.access$findSegmentSend(this, v2, s0);
                if(s1 == null) {
                    if(!z) {
                        continue;
                    }
                    this.o(n0, object0);
                    return;
                }
                else {
                    s0 = s1;
                }
            }
            switch(BufferedChannel.access$updateCellSend(this, s0, v3, object0, v1, n0, z)) {
                case 0: {
                    s0.cleanPrev();
                    n0.selectInRegistrationPhase(L.INSTANCE);
                    return;
                }
                case 1: {
                    n0.selectInRegistrationPhase(L.INSTANCE);
                    return;
                }
                case 2: {
                    goto label_22;
                }
                case 3: {
                    throw new IllegalStateException("unexpected");
                }
                case 4: {
                    break alab1;
                }
                case 5: {
                    s0.cleanPrev();
                }
            }
        }
        if(v1 >= this.getReceiversCounter$kotlinx_coroutines_core()) {
            this.o(n0, object0);
            return;
        }
        s0.cleanPrev();
        this.o(n0, object0);
        return;
    label_22:
        if(z) {
            s0.onSlotCleaned();
            this.o(n0, object0);
            return;
        }
        C1 c10 = n0 instanceof C1 ? ((C1)n0) : null;
        if(c10 != null) {
            BufferedChannel.access$prepareSenderForSuspension(this, c10, s0, v3);
        }
    }

    @Override
    public String toString() {
        String s1;
        StringBuilder stringBuilder0 = new StringBuilder();
        switch(((int)(BufferedChannel.d.get(this) >> 60))) {
            case 2: {
                stringBuilder0.append("closed,");
                break;
            }
            case 3: {
                stringBuilder0.append("cancelled,");
            }
        }
        stringBuilder0.append("capacity=" + this.b + ',');
        stringBuilder0.append("data=[");
        Iterable iterable0 = h0.listOf(new s[]{BufferedChannel.i.get(this), BufferedChannel.h.get(this), BufferedChannel.j.get(this)});
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: iterable0) {
            if(((s)object0) != BufferedChannelKt.access$getNULL_SEGMENT$p()) {
                arrayList0.add(object0);
            }
        }
        Iterator iterator1 = arrayList0.iterator();
        if(!iterator1.hasNext()) {
            throw new NoSuchElementException();
        }
        Object object1 = iterator1.next();
        if(iterator1.hasNext()) {
            long v = ((s)object1).id;
            while(true) {
                Object object2 = iterator1.next();
                long v1 = ((s)object2).id;
                if(v > v1) {
                    object1 = object2;
                    v = v1;
                }
                if(!iterator1.hasNext()) {
                    break;
                }
            }
        }
        s s0 = (s)object1;
        long v2 = this.getReceiversCounter$kotlinx_coroutines_core();
        long v3 = this.getSendersCounter$kotlinx_coroutines_core();
    alab1:
        do {
            int v4 = BufferedChannelKt.SEGMENT_SIZE;
            int v5 = 0;
            while(v5 < v4) {
                long v6 = s0.id * ((long)BufferedChannelKt.SEGMENT_SIZE) + ((long)v5);
                int v7 = Long.compare(v6, v3);
                if(v7 >= 0 && v6 >= v2) {
                    break alab1;
                }
                Object object3 = s0.getState$kotlinx_coroutines_core(v5);
                Object object4 = s0.getElement$kotlinx_coroutines_core(v5);
                if(object3 instanceof r) {
                    int v8 = Long.compare(v6, v2);
                    if(v8 < 0 && v7 >= 0) {
                        s1 = "receive";
                    }
                    else if(v7 >= 0 || v8 < 0) {
                        s1 = "cont";
                    }
                    else {
                        s1 = "send";
                    }
                    goto label_72;
                }
                else if(object3 instanceof n) {
                    int v9 = Long.compare(v6, v2);
                    if(v9 < 0 && v7 >= 0) {
                        s1 = "onReceive";
                    }
                    else if(v7 >= 0 || v9 < 0) {
                        s1 = "select";
                    }
                    else {
                        s1 = "onSend";
                    }
                    goto label_72;
                }
                else if(object3 instanceof z) {
                    s1 = "receiveCatching";
                    goto label_72;
                }
                else if(object3 instanceof kotlinx.coroutines.channels.h) {
                    s1 = "sendBroadcast";
                    goto label_72;
                }
                else if(object3 instanceof E) {
                    s1 = "EB(" + object3 + ')';
                    goto label_72;
                }
                else if((A.areEqual(object3, BufferedChannelKt.access$getRESUMING_BY_RCV$p()) ? true : A.areEqual(object3, BufferedChannelKt.access$getRESUMING_BY_EB$p()))) {
                    s1 = "resuming_sender";
                    goto label_72;
                }
                else if(!((((((object3 == null ? true : A.areEqual(object3, BufferedChannelKt.access$getIN_BUFFER$p())) ? true : A.areEqual(object3, BufferedChannelKt.access$getDONE_RCV$p())) ? true : A.areEqual(object3, BufferedChannelKt.access$getPOISONED$p())) ? true : A.areEqual(object3, BufferedChannelKt.access$getINTERRUPTED_RCV$p())) ? true : A.areEqual(object3, BufferedChannelKt.access$getINTERRUPTED_SEND$p())) ? true : A.areEqual(object3, BufferedChannelKt.getCHANNEL_CLOSED()))) {
                    s1 = object3.toString();
                label_72:
                    if(object4 == null) {
                        stringBuilder0.append(s1 + ',');
                    }
                    else {
                        stringBuilder0.append("(" + s1 + ',' + object4 + "),");
                    }
                }
                ++v5;
            }
            s0 = (s)s0.getNext();
        }
        while(s0 != null);
        if(Y.last(stringBuilder0) == 44) {
            A.checkNotNullExpressionValue(stringBuilder0.deleteCharAt(stringBuilder0.length() - 1), "deleteCharAt(...)");
        }
        stringBuilder0.append("]");
        return stringBuilder0.toString();
    }

    public final String toStringDebug$kotlinx_coroutines_core() {
        String s3;
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append("S=" + this.getSendersCounter$kotlinx_coroutines_core() + ",R=" + this.getReceiversCounter$kotlinx_coroutines_core() + ",B=" + BufferedChannel.f.get(this) + ",B\'=" + BufferedChannel.g.get(this) + ",C=" + ((int)(BufferedChannel.d.get(this) >> 60)) + ',');
        switch(((int)(BufferedChannel.d.get(this) >> 60))) {
            case 1: {
                stringBuilder0.append("CANCELLATION_STARTED,");
                break;
            }
            case 2: {
                stringBuilder0.append("CLOSED,");
                break;
            }
            case 3: {
                stringBuilder0.append("CANCELLED,");
            }
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = BufferedChannel.h;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater1 = BufferedChannel.i;
        stringBuilder0.append("SEND_SEGM=" + kotlinx.coroutines.Y.getHexAddress(atomicReferenceFieldUpdater0.get(this)) + ",RCV_SEGM=" + kotlinx.coroutines.Y.getHexAddress(atomicReferenceFieldUpdater1.get(this)));
        boolean z = this.m();
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = BufferedChannel.j;
        if(!z) {
            stringBuilder0.append(",EB_SEGM=" + kotlinx.coroutines.Y.getHexAddress(atomicReferenceFieldUpdater2.get(this)));
        }
        stringBuilder0.append("  ");
        Iterable iterable0 = h0.listOf(new s[]{atomicReferenceFieldUpdater1.get(this), atomicReferenceFieldUpdater0.get(this), atomicReferenceFieldUpdater2.get(this)});
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: iterable0) {
            if(((s)object0) != BufferedChannelKt.access$getNULL_SEGMENT$p()) {
                arrayList0.add(object0);
            }
        }
        Iterator iterator1 = arrayList0.iterator();
        if(!iterator1.hasNext()) {
            throw new NoSuchElementException();
        }
        Object object1 = iterator1.next();
        if(iterator1.hasNext()) {
            long v = ((s)object1).id;
            while(true) {
                Object object2 = iterator1.next();
                long v1 = ((s)object2).id;
                if(v > v1) {
                    object1 = object2;
                    v = v1;
                }
                if(!iterator1.hasNext()) {
                    break;
                }
            }
        }
        s s0 = (s)object1;
        do {
            s s1 = (s)s0.getPrev();
            String s2 = null;
            stringBuilder0.append(kotlinx.coroutines.Y.getHexAddress(s0) + "=[" + (s0.isRemoved() ? "*" : "") + s0.id + ",prev=" + (s1 == null ? null : kotlinx.coroutines.Y.getHexAddress(s1)) + ',');
            int v2 = BufferedChannelKt.SEGMENT_SIZE;
            for(int v3 = 0; v3 < v2; ++v3) {
                Object object3 = s0.getState$kotlinx_coroutines_core(v3);
                Object object4 = s0.getElement$kotlinx_coroutines_core(v3);
                if(object3 instanceof r) {
                    s3 = "cont";
                }
                else if(object3 instanceof n) {
                    s3 = "select";
                }
                else if(object3 instanceof z) {
                    s3 = "receiveCatching";
                }
                else if(object3 instanceof kotlinx.coroutines.channels.h) {
                    s3 = "send(broadcast)";
                }
                else {
                    s3 = object3 instanceof E ? "EB(" + object3 + ')' : String.valueOf(object3);
                }
                stringBuilder0.append("[" + v3 + "]=(" + s3 + ',' + object4 + "),");
            }
            StringBuilder stringBuilder1 = new StringBuilder("next=");
            s s4 = (s)s0.getNext();
            if(s4 != null) {
                s2 = kotlinx.coroutines.Y.getHexAddress(s4);
            }
            stringBuilder1.append(s2);
            stringBuilder1.append("]  ");
            stringBuilder0.append(stringBuilder1.toString());
            s0 = (s)s0.getNext();
        }
        while(s0 != null);
        return stringBuilder0.toString();
    }

    @Override  // kotlinx.coroutines.channels.k
    public Object tryReceive-PtdJZtk() {
        Object object0;
        s s2;
        long v = BufferedChannel.e.get(this);
        long v1 = BufferedChannel.d.get(this);
        if(this.k(v1, true)) {
            Throwable throwable0 = this.g();
            return kotlinx.coroutines.channels.r.Companion.closed-JP2dKIU(throwable0);
        }
        if(v >= (v1 & 0xFFFFFFFFFFFFFFFL)) {
            return kotlinx.coroutines.channels.r.Companion.failure-PtdJZtk();
        }
        N n0 = BufferedChannelKt.access$getINTERRUPTED_RCV$p();
        s s0 = (s)BufferedChannel.i.get(this);
        while(true) {
            if(this.isClosedForReceive()) {
                Throwable throwable1 = this.g();
                return kotlinx.coroutines.channels.r.Companion.closed-JP2dKIU(throwable1);
            }
            long v2 = BufferedChannel.e.getAndIncrement(this);
            long v3 = v2 / ((long)BufferedChannelKt.SEGMENT_SIZE);
            int v4 = (int)(v2 % ((long)BufferedChannelKt.SEGMENT_SIZE));
            if(s0.id == v3) {
                s2 = s0;
            }
            else {
                s s1 = this.f(v3, s0);
                if(s1 == null) {
                    continue;
                }
                s2 = s1;
            }
            object0 = BufferedChannel.access$updateCellReceive(this, s2, v4, v2, n0);
            if(object0 == BufferedChannelKt.access$getSUSPEND$p()) {
                C1 c10 = n0 instanceof C1 ? ((C1)n0) : null;
                if(c10 != null) {
                    BufferedChannel.access$prepareReceiverForSuspension(this, c10, s2, v4);
                }
                this.waitExpandBufferCompletion$kotlinx_coroutines_core(v2);
                s2.onSlotCleaned();
                return kotlinx.coroutines.channels.r.Companion.failure-PtdJZtk();
            }
            if(object0 != BufferedChannelKt.access$getFAILED$p()) {
                break;
            }
            if(v2 < this.getSendersCounter$kotlinx_coroutines_core()) {
                s2.cleanPrev();
            }
            s0 = s2;
        }
        if(object0 == BufferedChannelKt.access$getSUSPEND_NO_WAITER$p()) {
            throw new IllegalStateException("unexpected");
        }
        s2.cleanPrev();
        return kotlinx.coroutines.channels.r.Companion.success-JP2dKIU(object0);
    }

    @Override  // kotlinx.coroutines.channels.k
    public Object trySend-JP2dKIU(Object object0) {
        s s2;
        int v5;
        long v = BufferedChannel.d.get(this);
        int v1 = 0;
        if(!this.k(v, false)) {
            v1 = !this.a(v & 0xFFFFFFFFFFFFFFFL);
        }
        if(v1 != 0) {
            return kotlinx.coroutines.channels.r.Companion.failure-PtdJZtk();
        }
        N n0 = BufferedChannelKt.access$getINTERRUPTED_SEND$p();
        s s0 = (s)BufferedChannel.h.get(this);
    alab1:
        while(true) {
            long v2 = BufferedChannel.d.getAndIncrement(this);
            long v3 = v2 & 0xFFFFFFFFFFFFFFFL;
            boolean z = BufferedChannel.access$isClosedForSend0(this, v2);
            long v4 = v3 / ((long)BufferedChannelKt.SEGMENT_SIZE);
            v5 = (int)(v3 % ((long)BufferedChannelKt.SEGMENT_SIZE));
            if(s0.id == v4) {
            label_20:
                s2 = s0;
            }
            else {
                s s1 = BufferedChannel.access$findSegmentSend(this, v4, s0);
                if(s1 == null) {
                    if(!z) {
                        continue;
                    }
                    goto label_35;
                }
                else {
                    s2 = s1;
                    goto label_21;
                }
                goto label_20;
            }
        label_21:
            switch(BufferedChannel.access$updateCellSend(this, s2, v5, object0, v3, n0, z)) {
                case 0: {
                    s2.cleanPrev();
                    return kotlinx.coroutines.channels.r.Companion.success-JP2dKIU(L.INSTANCE);
                }
                case 1: {
                    return kotlinx.coroutines.channels.r.Companion.success-JP2dKIU(L.INSTANCE);
                }
                case 2: {
                    goto label_33;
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
        if(v3 >= this.getReceiversCounter$kotlinx_coroutines_core()) {
            goto label_35;
        }
        s2.cleanPrev();
        goto label_35;
    label_33:
        if(z) {
            s2.onSlotCleaned();
        label_35:
            Throwable throwable0 = this.i();
            return kotlinx.coroutines.channels.r.Companion.closed-JP2dKIU(throwable0);
        }
        C1 c10 = n0 instanceof C1 ? ((C1)n0) : null;
        if(c10 != null) {
            BufferedChannel.access$prepareSenderForSuspension(this, c10, s2, v5);
        }
        s2.onSlotCleaned();
        return kotlinx.coroutines.channels.r.Companion.failure-PtdJZtk();
    }

    public final void u(C1 c10, boolean z) {
        if(c10 instanceof kotlinx.coroutines.channels.h) {
            ((kotlinx.coroutines.channels.h)c10).getCont().resumeWith(Boolean.FALSE);
            return;
        }
        if(c10 instanceof r) {
            ((d)c10).resumeWith(Result.constructor-impl(kotlin.r.createFailure((z ? this.h() : this.i()))));
            return;
        }
        if(c10 instanceof z) {
            Throwable throwable0 = this.g();
            Object object0 = Result.constructor-impl(kotlinx.coroutines.channels.r.box-impl(kotlinx.coroutines.channels.r.Companion.closed-JP2dKIU(throwable0)));
            ((z)c10).cont.resumeWith(object0);
            return;
        }
        if(c10 instanceof kotlinx.coroutines.channels.g) {
            ((kotlinx.coroutines.channels.g)c10).tryResumeHasNextOnClosedChannel();
            return;
        }
        if(!(c10 instanceof n)) {
            throw new IllegalStateException(("Unexpected waiter: " + c10).toString());
        }
        ((n)c10).trySelect(this, BufferedChannelKt.getCHANNEL_CLOSED());
    }

    public final Object v(s s0, int v, Object object0, long v1, d d0) {
        Object object1;
        s s4;
        kotlinx.coroutines.s s1 = u.getOrCreateCancellableContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(d0));
        try {
        alab1:
            switch(BufferedChannel.access$updateCellSend(this, s0, v, object0, v1, s1, false)) {
                case 0: {
                    s0.cleanPrev();
                    object1 = L.INSTANCE;
                    break;
                }
                case 1: {
                    object1 = L.INSTANCE;
                    break;
                }
                case 2: {
                    BufferedChannel.access$prepareSenderForSuspension(this, s1, s0, v);
                    goto label_55;
                }
                case 4: {
                    if(v1 < this.getReceiversCounter$kotlinx_coroutines_core()) {
                        s0.cleanPrev();
                    }
                    BufferedChannel.access$onClosedSendOnNoWaiterSuspend(this, object0, s1);
                    goto label_55;
                }
                case 5: {
                    s0.cleanPrev();
                    s s2 = (s)BufferedChannel.h.get(this);
                    while(true) {
                        long v2 = BufferedChannel.d.getAndIncrement(this);
                        long v3 = v2 & 0xFFFFFFFFFFFFFFFL;
                        boolean z = BufferedChannel.access$isClosedForSend0(this, v2);
                        long v4 = v3 / ((long)BufferedChannelKt.SEGMENT_SIZE);
                        int v5 = (int)(v3 % ((long)BufferedChannelKt.SEGMENT_SIZE));
                        if(s2.id == v4) {
                        label_17:
                            s4 = s2;
                        }
                        else {
                            s s3 = BufferedChannel.access$findSegmentSend(this, v4, s2);
                            if(s3 == null) {
                                if(!z) {
                                    continue;
                                }
                                BufferedChannel.access$onClosedSendOnNoWaiterSuspend(this, object0, s1);
                                goto label_55;
                            }
                            else {
                                s4 = s3;
                                goto label_18;
                            }
                            goto label_17;
                        }
                    label_18:
                        switch(BufferedChannel.access$updateCellSend(this, s4, v5, object0, v3, s1, z)) {
                            case 0: {
                                s4.cleanPrev();
                                object1 = L.INSTANCE;
                                break alab1;
                            }
                            case 1: {
                                object1 = L.INSTANCE;
                                break alab1;
                            }
                            case 2: {
                                if(z) {
                                    s4.onSlotCleaned();
                                    BufferedChannel.access$onClosedSendOnNoWaiterSuspend(this, object0, s1);
                                    goto label_55;
                                }
                                kotlinx.coroutines.s s5 = s1 == null ? null : s1;
                                if(s5 == null) {
                                    goto label_55;
                                }
                                BufferedChannel.access$prepareSenderForSuspension(this, s5, s4, v5);
                                goto label_55;
                            }
                            case 3: {
                                throw new IllegalStateException("unexpected");
                            }
                            case 4: {
                                if(v3 < this.getReceiversCounter$kotlinx_coroutines_core()) {
                                    s4.cleanPrev();
                                }
                                BufferedChannel.access$onClosedSendOnNoWaiterSuspend(this, object0, s1);
                                goto label_55;
                            }
                            case 5: {
                                s4.cleanPrev();
                            }
                        }
                        s2 = s4;
                    }
                }
                default: {
                    throw new IllegalStateException("unexpected");
                }
            }
            s1.resumeWith(object1);
        }
        catch(Throwable throwable0) {
            s1.releaseClaimedReusableContinuation$kotlinx_coroutines_core();
            throw throwable0;
        }
    label_55:
        Object object2 = s1.getResult();
        if(object2 == a.getCOROUTINE_SUSPENDED()) {
            O7.f.probeCoroutineSuspended(d0);
        }
        return object2 == a.getCOROUTINE_SUSPENDED() ? object2 : L.INSTANCE;
    }

    public final boolean w(Object object0, Object object1) {
        l l0 = null;
        if(object0 instanceof n) {
            return ((n)object0).trySelect(this, object1);
        }
        if(object0 instanceof z) {
            A.checkNotNull(object0, "null cannot be cast to non-null type kotlinx.coroutines.channels.ReceiveCatching<E of kotlinx.coroutines.channels.BufferedChannel>");
            kotlinx.coroutines.s s0 = ((z)object0).cont;
            kotlinx.coroutines.channels.r r0 = kotlinx.coroutines.channels.r.box-impl(kotlinx.coroutines.channels.r.Companion.success-JP2dKIU(object1));
            l l1 = this.onUndeliveredElement;
            if(l1 != null) {
                l0 = OnUndeliveredElementKt.bindCancellationFun(l1, object1, ((z)object0).cont.getContext());
            }
            return BufferedChannelKt.access$tryResume0(s0, r0, l0);
        }
        if(object0 instanceof kotlinx.coroutines.channels.g) {
            A.checkNotNull(object0, "null cannot be cast to non-null type kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator<E of kotlinx.coroutines.channels.BufferedChannel>");
            return ((kotlinx.coroutines.channels.g)object0).tryResumeHasNext(object1);
        }
        if(!(object0 instanceof r)) {
            throw new IllegalStateException(("Unexpected receiver type: " + object0).toString());
        }
        A.checkNotNull(object0, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<E of kotlinx.coroutines.channels.BufferedChannel>");
        l l2 = this.onUndeliveredElement;
        if(l2 != null) {
            l0 = OnUndeliveredElementKt.bindCancellationFun(l2, object1, ((r)object0).getContext());
        }
        return BufferedChannelKt.access$tryResume0(((r)object0), object1, l0);
    }

    public final void waitExpandBufferCompletion$kotlinx_coroutines_core(long v) {
        AtomicLongFieldUpdater atomicLongFieldUpdater2;
        AtomicLongFieldUpdater atomicLongFieldUpdater1;
        AtomicLongFieldUpdater atomicLongFieldUpdater0;
        if(this.m()) {
            return;
        }
        do {
            atomicLongFieldUpdater0 = BufferedChannel.f;
        }
        while(atomicLongFieldUpdater0.get(this) <= v);
        int v1 = BufferedChannelKt.access$getEXPAND_BUFFER_COMPLETION_WAIT_ITERATIONS$p();
        for(int v2 = 0; true; ++v2) {
            atomicLongFieldUpdater1 = BufferedChannel.g;
            if(v2 >= v1) {
                break;
            }
            long v3 = atomicLongFieldUpdater0.get(this);
            if(v3 == (atomicLongFieldUpdater1.get(this) & 0x3FFFFFFFFFFFFFFFL) && v3 == atomicLongFieldUpdater0.get(this)) {
                return;
            }
        }
        do {
            long v4 = atomicLongFieldUpdater1.get(this);
        }
        while(!atomicLongFieldUpdater1.compareAndSet(this, v4, BufferedChannelKt.access$constructEBCompletedAndPauseFlag(v4 & 0x3FFFFFFFFFFFFFFFL, true)));
        while(true) {
            long v5 = atomicLongFieldUpdater0.get(this);
            atomicLongFieldUpdater2 = BufferedChannel.g;
            long v6 = atomicLongFieldUpdater2.get(this);
            long v7 = v6 & 0x3FFFFFFFFFFFFFFFL;
            if(v5 == v7 && v5 == atomicLongFieldUpdater0.get(this)) {
                break;
            }
            if((0x4000000000000000L & v6) == 0L) {
                atomicLongFieldUpdater2.compareAndSet(this, v6, BufferedChannelKt.access$constructEBCompletedAndPauseFlag(v7, true));
            }
        }
        do {
            long v8 = atomicLongFieldUpdater2.get(this);
        }
        while(!atomicLongFieldUpdater2.compareAndSet(this, v8, BufferedChannelKt.access$constructEBCompletedAndPauseFlag(v8 & 0x3FFFFFFFFFFFFFFFL, false)));
    }

    public final boolean x(Object object0, s s0, int v) {
        if(object0 instanceof r) {
            A.checkNotNull(object0, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            Object object1 = ((r)object0).tryResume(L.INSTANCE, null, null);
            if(object1 == null) {
                return false;
            }
            ((r)object0).completeResume(object1);
            return true;
        }
        if(object0 instanceof n) {
            A.checkNotNull(object0, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation<*>");
            TrySelectDetailedResult trySelectDetailedResult0 = ((kotlinx.coroutines.selects.m)object0).trySelectDetailed(this, L.INSTANCE);
            if(trySelectDetailedResult0 == TrySelectDetailedResult.REREGISTER) {
                s0.cleanElement$kotlinx_coroutines_core(v);
            }
            return trySelectDetailedResult0 == TrySelectDetailedResult.SUCCESSFUL;
        }
        if(!(object0 instanceof kotlinx.coroutines.channels.h)) {
            throw new IllegalStateException(("Unexpected waiter: " + object0).toString());
        }
        r r0 = ((kotlinx.coroutines.channels.h)object0).getCont();
        Object object2 = r0.tryResume(Boolean.TRUE, null, null);
        if(object2 != null) {
            r0.completeResume(object2);
            return true;
        }
        return false;
    }

    public final Object y(s s0, int v, Object object0, long v1) {
        Object object2;
        Object object1 = s0.getState$kotlinx_coroutines_core(v);
        AtomicLongFieldUpdater atomicLongFieldUpdater0 = BufferedChannel.d;
        if(object1 == null) {
            if(v1 >= (atomicLongFieldUpdater0.get(this) & 0xFFFFFFFFFFFFFFFL)) {
                if(object0 == null) {
                    return BufferedChannelKt.access$getSUSPEND_NO_WAITER$p();
                }
                if(s0.casState$kotlinx_coroutines_core(v, null, object0)) {
                    this.e();
                    return BufferedChannelKt.access$getSUSPEND$p();
                }
            }
        }
        else if(object1 == BufferedChannelKt.BUFFERED && s0.casState$kotlinx_coroutines_core(v, object1, BufferedChannelKt.access$getDONE_RCV$p())) {
            this.e();
            return s0.retrieveElement$kotlinx_coroutines_core(v);
        }
        do {
            while(true) {
            alab1:
                while(true) {
                    do {
                        object2 = s0.getState$kotlinx_coroutines_core(v);
                        if(object2 == null || object2 == BufferedChannelKt.access$getIN_BUFFER$p()) {
                            break alab1;
                        }
                        if(object2 != BufferedChannelKt.BUFFERED) {
                            goto label_18;
                        }
                    }
                    while(!s0.casState$kotlinx_coroutines_core(v, object2, BufferedChannelKt.access$getDONE_RCV$p()));
                    this.e();
                    return s0.retrieveElement$kotlinx_coroutines_core(v);
                label_18:
                    if(object2 == BufferedChannelKt.access$getINTERRUPTED_SEND$p()) {
                        return BufferedChannelKt.access$getFAILED$p();
                    }
                    if(object2 == BufferedChannelKt.access$getPOISONED$p()) {
                        return BufferedChannelKt.access$getFAILED$p();
                    }
                    if(object2 == BufferedChannelKt.getCHANNEL_CLOSED()) {
                        this.e();
                        return BufferedChannelKt.access$getFAILED$p();
                    }
                    if(object2 != BufferedChannelKt.access$getRESUMING_BY_EB$p() && s0.casState$kotlinx_coroutines_core(v, object2, BufferedChannelKt.access$getRESUMING_BY_RCV$p())) {
                        boolean z = object2 instanceof E;
                        if(z) {
                            object2 = ((E)object2).waiter;
                        }
                        if(this.x(object2, s0, v)) {
                            s0.setState$kotlinx_coroutines_core(v, BufferedChannelKt.access$getDONE_RCV$p());
                            this.e();
                            return s0.retrieveElement$kotlinx_coroutines_core(v);
                        }
                        s0.setState$kotlinx_coroutines_core(v, BufferedChannelKt.access$getINTERRUPTED_SEND$p());
                        s0.onCancelledRequest(v, false);
                        if(z) {
                            this.e();
                        }
                        return BufferedChannelKt.access$getFAILED$p();
                    }
                }
                if(v1 >= (atomicLongFieldUpdater0.get(this) & 0xFFFFFFFFFFFFFFFL)) {
                    break;
                }
                if(s0.casState$kotlinx_coroutines_core(v, object2, BufferedChannelKt.access$getPOISONED$p())) {
                    this.e();
                    return BufferedChannelKt.access$getFAILED$p();
                }
            }
            if(object0 == null) {
                return BufferedChannelKt.access$getSUSPEND_NO_WAITER$p();
            }
        }
        while(!s0.casState$kotlinx_coroutines_core(v, object2, object0));
        this.e();
        return BufferedChannelKt.access$getSUSPEND$p();
    }

    public final int z(s s0, int v, Object object0, long v1, Object object1, boolean z) {
        Object object2;
        while(true) {
        alab1:
            while(true) {
                do {
                    do {
                        object2 = s0.getState$kotlinx_coroutines_core(v);
                        if(object2 != null) {
                            break alab1;
                        }
                        if(!this.a(v1) || z) {
                            goto label_5;
                        }
                    }
                    while(!s0.casState$kotlinx_coroutines_core(v, null, BufferedChannelKt.BUFFERED));
                    return 1;
                label_5:
                    if(!z) {
                        goto label_9;
                    }
                }
                while(!s0.casState$kotlinx_coroutines_core(v, null, BufferedChannelKt.access$getINTERRUPTED_SEND$p()));
                s0.onCancelledRequest(v, false);
                return 4;
            label_9:
                if(object1 == null) {
                    return 3;
                }
                if(s0.casState$kotlinx_coroutines_core(v, null, object1)) {
                    return 2;
                }
            }
            if(object2 != BufferedChannelKt.access$getIN_BUFFER$p()) {
                break;
            }
            if(s0.casState$kotlinx_coroutines_core(v, object2, BufferedChannelKt.BUFFERED)) {
                return 1;
            }
        }
        if(object2 == BufferedChannelKt.access$getINTERRUPTED_RCV$p()) {
            s0.cleanElement$kotlinx_coroutines_core(v);
            return 5;
        }
        if(object2 == BufferedChannelKt.access$getPOISONED$p()) {
            s0.cleanElement$kotlinx_coroutines_core(v);
            return 5;
        }
        if(object2 == BufferedChannelKt.getCHANNEL_CLOSED()) {
            s0.cleanElement$kotlinx_coroutines_core(v);
            this.isClosedForSend();
            return 4;
        }
        s0.cleanElement$kotlinx_coroutines_core(v);
        if(object2 instanceof E) {
            object2 = ((E)object2).waiter;
        }
        if(this.w(object2, object0)) {
            s0.setState$kotlinx_coroutines_core(v, BufferedChannelKt.access$getDONE_RCV$p());
            this.onReceiveDequeued();
            return 0;
        }
        if(s0.getAndSetState$kotlinx_coroutines_core(v, BufferedChannelKt.access$getINTERRUPTED_RCV$p()) != BufferedChannelKt.access$getINTERRUPTED_RCV$p()) {
            s0.onCancelledRequest(v, true);
        }
        return 5;
    }
}

