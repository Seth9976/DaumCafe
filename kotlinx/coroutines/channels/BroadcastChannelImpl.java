package kotlinx.coroutines.channels;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.L;
import kotlin.collections.h0;
import kotlin.collections.s0;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.l;
import kotlinx.coroutines.selects.n;

public final class BroadcastChannelImpl extends BufferedChannel implements c {
    public final int m;
    public final ReentrantLock n;
    public List o;
    public Object p;
    public final HashMap q;

    public BroadcastChannelImpl(int v) {
        super(0, null);
        this.m = v;
        if(v < 1 && v != -1) {
            throw new IllegalArgumentException(("BroadcastChannel capacity must be positive or Channel.CONFLATED, but " + v + " was specified").toString());
        }
        this.n = new ReentrantLock();
        this.o = h0.emptyList();
        this.p = f.access$getNO_ELEMENT$p();
        this.q = new HashMap();
    }

    public static final HashMap access$getOnSendInternalResult$p(BroadcastChannelImpl broadcastChannelImpl0) {
        return broadcastChannelImpl0.q;
    }

    public static final void access$removeSubscriber(BroadcastChannelImpl broadcastChannelImpl0, A a0) {
        ReentrantLock reentrantLock0 = broadcastChannelImpl0.n;
        reentrantLock0.lock();
        try {
            Iterable iterable0 = broadcastChannelImpl0.o;
            ArrayList arrayList0 = new ArrayList();
            for(Object object0: iterable0) {
                if(((BufferedChannel)object0) != a0) {
                    arrayList0.add(object0);
                }
            }
            broadcastChannelImpl0.o = arrayList0;
        }
        catch(Throwable throwable0) {
            reentrantLock0.unlock();
            throw throwable0;
        }
        reentrantLock0.unlock();
    }

    @Override  // kotlinx.coroutines.channels.BufferedChannel
    public boolean cancelImpl$kotlinx_coroutines_core(Throwable throwable0) {
        boolean z;
        ReentrantLock reentrantLock0 = this.n;
        reentrantLock0.lock();
        try {
            for(Object object0: this.o) {
                ((BufferedChannel)object0).cancelImpl$kotlinx_coroutines_core(throwable0);
            }
            this.p = f.access$getNO_ELEMENT$p();
            z = super.cancelImpl$kotlinx_coroutines_core(throwable0);
        }
        catch(Throwable throwable1) {
            reentrantLock0.unlock();
            throw throwable1;
        }
        reentrantLock0.unlock();
        return z;
    }

    @Override  // kotlinx.coroutines.channels.BufferedChannel, kotlinx.coroutines.channels.c
    public boolean close(Throwable throwable0) {
        boolean z;
        ReentrantLock reentrantLock0 = this.n;
        reentrantLock0.lock();
        try {
            for(Object object0: this.o) {
                ((BufferedChannel)object0).close(throwable0);
            }
            Iterable iterable0 = this.o;
            ArrayList arrayList0 = new ArrayList();
            for(Object object1: iterable0) {
                if(((BufferedChannel)object1).hasElements$kotlinx_coroutines_core()) {
                    arrayList0.add(object1);
                }
            }
            this.o = arrayList0;
            z = super.close(throwable0);
        }
        catch(Throwable throwable1) {
            reentrantLock0.unlock();
            throw throwable1;
        }
        reentrantLock0.unlock();
        return z;
    }

    public final int getCapacity() {
        return this.m;
    }

    public final Object getValue() {
        Object object0;
        ReentrantLock reentrantLock0 = this.n;
        reentrantLock0.lock();
        try {
            if(this.isClosedForSend()) {
                Throwable throwable1 = this.g();
                if(throwable1 == null) {
                    throwable1 = new IllegalStateException("This broadcast channel is closed");
                }
                throw throwable1;
            }
            if(this.p == f.access$getNO_ELEMENT$p()) {
                throw new IllegalStateException("No value");
            }
            object0 = this.p;
        }
        catch(Throwable throwable0) {
            reentrantLock0.unlock();
            throw throwable0;
        }
        reentrantLock0.unlock();
        return object0;
    }

    public static void getValue$annotations() {
    }

    public final Object getValueOrNull() {
        Object object0 = null;
        ReentrantLock reentrantLock0 = this.n;
        reentrantLock0.lock();
        try {
            if(!this.isClosedForReceive() && this.p != f.access$getNO_ELEMENT$p()) {
                object0 = this.p;
            }
        }
        catch(Throwable throwable0) {
            reentrantLock0.unlock();
            throw throwable0;
        }
        reentrantLock0.unlock();
        return object0;
    }

    public static void getValueOrNull$annotations() {
    }

    @Override  // kotlinx.coroutines.channels.BufferedChannel, kotlinx.coroutines.channels.c
    public boolean isClosedForSend() {
        boolean z;
        ReentrantLock reentrantLock0 = this.n;
        reentrantLock0.lock();
        try {
            z = super.isClosedForSend();
        }
        catch(Throwable throwable0) {
            reentrantLock0.unlock();
            throw throwable0;
        }
        reentrantLock0.unlock();
        return z;
    }

    @Override  // kotlinx.coroutines.channels.c
    public A openSubscription() {
        A a0;
        ReentrantLock reentrantLock0 = this.n;
        reentrantLock0.lock();
        try {
            a0 = this.m == -1 ? new e(this) : new d(this);
            if(!this.isClosedForSend() || this.p != f.access$getNO_ELEMENT$p()) {
                if(this.p != f.access$getNO_ELEMENT$p()) {
                    ((BufferedChannel)a0).trySend-JP2dKIU(this.getValue());
                }
                this.o = s0.plus(this.o, a0);
                goto label_10;
            }
            goto label_12;
        }
        catch(Throwable throwable0) {
            reentrantLock0.unlock();
            throw throwable0;
        }
    label_10:
        reentrantLock0.unlock();
        return a0;
        try {
        label_12:
            ((BufferedChannel)a0).close(this.g());
        }
        catch(Throwable throwable0) {
            reentrantLock0.unlock();
            throw throwable0;
        }
        reentrantLock0.unlock();
        return a0;
    }

    @Override  // kotlinx.coroutines.channels.BufferedChannel, kotlinx.coroutines.channels.c
    public Object send(Object object0, kotlin.coroutines.d d0) {
        Object object4;
        Iterator iterator0;
        Object object3;
        BroadcastChannelImpl broadcastChannelImpl0;
        List list0;
        kotlinx.coroutines.channels.BroadcastChannelImpl.send.1 broadcastChannelImpl$send$10;
        if(d0 instanceof kotlinx.coroutines.channels.BroadcastChannelImpl.send.1) {
            broadcastChannelImpl$send$10 = (kotlinx.coroutines.channels.BroadcastChannelImpl.send.1)d0;
            int v = broadcastChannelImpl$send$10.label;
            if((v & 0x80000000) == 0) {
                broadcastChannelImpl$send$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    int label;
                    Object result;

                    {
                        BroadcastChannelImpl.this = broadcastChannelImpl0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return BroadcastChannelImpl.this.send(null, this);
                    }
                };
            }
            else {
                broadcastChannelImpl$send$10.label = v ^ 0x80000000;
            }
        }
        else {
            broadcastChannelImpl$send$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                Object L$2;
                int label;
                Object result;

                {
                    BroadcastChannelImpl.this = broadcastChannelImpl0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return BroadcastChannelImpl.this.send(null, this);
                }
            };
        }
        Object object1 = broadcastChannelImpl$send$10.result;
        Object object2 = a.getCOROUTINE_SUSPENDED();
        switch(broadcastChannelImpl$send$10.label) {
            case 0: {
                r.throwOnFailure(object1);
                ReentrantLock reentrantLock0 = this.n;
                reentrantLock0.lock();
                try {
                    if(this.isClosedForSend()) {
                        throw this.i();
                    }
                    if(this.m == -1) {
                        this.p = object0;
                    }
                    list0 = this.o;
                }
                catch(Throwable throwable0) {
                    reentrantLock0.unlock();
                    throw throwable0;
                }
                reentrantLock0.unlock();
                broadcastChannelImpl0 = this;
                object3 = object0;
                iterator0 = list0.iterator();
                goto label_37;
            }
            case 1: {
                iterator0 = (Iterator)broadcastChannelImpl$send$10.L$2;
                object4 = broadcastChannelImpl$send$10.L$1;
                broadcastChannelImpl0 = (BroadcastChannelImpl)broadcastChannelImpl$send$10.L$0;
                r.throwOnFailure(object1);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        while(true) {
            if(!((Boolean)object1).booleanValue() && broadcastChannelImpl0.isClosedForSend()) {
                throw broadcastChannelImpl0.i();
            }
            object3 = object4;
        label_37:
            if(!iterator0.hasNext()) {
                break;
            }
            Object object5 = iterator0.next();
            broadcastChannelImpl$send$10.L$0 = broadcastChannelImpl0;
            broadcastChannelImpl$send$10.L$1 = object3;
            broadcastChannelImpl$send$10.L$2 = iterator0;
            broadcastChannelImpl$send$10.label = 1;
            Object object6 = ((BufferedChannel)object5).sendBroadcast$kotlinx_coroutines_core(object3, broadcastChannelImpl$send$10);
            if(object6 == object2) {
                return object2;
            }
            object4 = object3;
            object1 = object6;
        }
        return L.INSTANCE;
    }

    @Override  // kotlinx.coroutines.channels.BufferedChannel
    public final void t(n n0, Object object0) {
        ReentrantLock reentrantLock0 = this.n;
        reentrantLock0.lock();
        try {
            Object object1 = this.q.remove(n0);
            if(object1 != null) {
                n0.selectInRegistrationPhase(object1);
                goto label_9;
            }
            goto label_11;
        }
        catch(Throwable throwable0) {
            reentrantLock0.unlock();
            throw throwable0;
        }
    label_9:
        reentrantLock0.unlock();
        return;
    label_11:
        reentrantLock0.unlock();
        V v0 = W.CoroutineScope(n0.getContext());
        BroadcastChannelImpl.registerSelectForSend.2 broadcastChannelImpl$registerSelectForSend$20 = new BroadcastChannelImpl.registerSelectForSend.2(this, object0, n0, null);
        l.launch$default(v0, null, CoroutineStart.UNDISPATCHED, broadcastChannelImpl$registerSelectForSend$20, 1, null);
    }

    @Override  // kotlinx.coroutines.channels.BufferedChannel
    public String toString() {
        return (this.p == f.access$getNO_ELEMENT$p() ? "" : "CONFLATED_ELEMENT=" + this.p + "; ") + "BROADCAST=<" + super.toString() + ">; SUBSCRIBERS=" + s0.joinToString$default(this.o, ";", "<", ">", 0, null, null, 56, null);
    }

    @Override  // kotlinx.coroutines.channels.BufferedChannel, kotlinx.coroutines.channels.c
    public Object trySend-JP2dKIU(Object object0) {
        Object object5;
        Object object4;
        Object object2;
        ReentrantLock reentrantLock0 = this.n;
        reentrantLock0.lock();
        try {
            if(!this.isClosedForSend()) {
                Iterable iterable0 = this.o;
                if(!(iterable0 instanceof Collection) || !((Collection)iterable0).isEmpty()) {
                    Iterator iterator0 = iterable0.iterator();
                    while(true) {
                        if(!iterator0.hasNext()) {
                            break;
                        }
                        Object object1 = iterator0.next();
                        if(((BufferedChannel)object1).shouldSendSuspend$kotlinx_coroutines_core()) {
                            object2 = kotlinx.coroutines.channels.r.Companion.failure-PtdJZtk();
                            goto label_10;
                        }
                    }
                }
                goto label_13;
            }
            goto label_23;
        }
        catch(Throwable throwable0) {
            reentrantLock0.unlock();
            throw throwable0;
        }
    label_10:
        reentrantLock0.unlock();
        return object2;
        try {
        label_13:
            if(this.m == -1) {
                this.p = object0;
            }
            for(Object object3: this.o) {
                ((BufferedChannel)object3).trySend-JP2dKIU(object0);
            }
            object4 = kotlinx.coroutines.channels.r.Companion.success-JP2dKIU(L.INSTANCE);
        }
        catch(Throwable throwable0) {
            reentrantLock0.unlock();
            throw throwable0;
        }
        reentrantLock0.unlock();
        return object4;
        try {
        label_23:
            object5 = super.trySend-JP2dKIU(object0);
        }
        catch(Throwable throwable0) {
            reentrantLock0.unlock();
            throw throwable0;
        }
        reentrantLock0.unlock();
        return object5;
    }
}

