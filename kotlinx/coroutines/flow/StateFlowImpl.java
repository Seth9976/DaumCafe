package kotlinx.coroutines.flow;

import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.m;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.Q0;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.internal.a;
import kotlinx.coroutines.flow.internal.c;
import kotlinx.coroutines.flow.internal.p;
import kotlinx.coroutines.flow.internal.s;

public final class StateFlowImpl extends a implements P, b, p {
    private volatile Object _state$volatile;
    public int f;
    public static final AtomicReferenceFieldUpdater g;

    static {
        StateFlowImpl.g = AtomicReferenceFieldUpdater.newUpdater(StateFlowImpl.class, Object.class, "_state$volatile");
    }

    public StateFlowImpl(Object object0) {
        super();
        this._state$volatile = object0;
    }

    public final boolean c(Object object0, Object object1) {
        c[] arr_c;
        int v1;
        int v;
        __monitor_enter(this);
        try {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = StateFlowImpl.g;
            Object object2 = atomicReferenceFieldUpdater0.get(this);
            if(object0 == null || A.areEqual(object2, object0)) {
                if(!A.areEqual(object2, object1)) {
                    atomicReferenceFieldUpdater0.set(this, object1);
                    v = this.f;
                    if((v & 1) == 0) {
                        v1 = v + 1;
                        this.f = v1;
                        arr_c = this.b;
                        goto label_11;
                    }
                    goto label_32;
                }
                goto label_39;
            }
            goto label_41;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_11:
        __monitor_exit(this);
        while(true) {
            g0[] arr_g0 = (g0[])arr_c;
            if(arr_g0 != null) {
                int v2 = arr_g0.length;
                for(int v3 = 0; v3 < v2; ++v3) {
                    g0 g00 = arr_g0[v3];
                    if(g00 != null) {
                        g00.makePending();
                    }
                }
            }
            __monitor_enter(this);
            int v4 = this.f;
            if(v4 == v1) {
                break;
            }
            __monitor_exit(this);
            arr_c = this.b;
            v1 = v4;
        }
        this.f = v1 + 1;
        __monitor_exit(this);
        return true;
        try {
        label_32:
            this.f = v + 2;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return true;
    label_39:
        __monitor_exit(this);
        return true;
    label_41:
        __monitor_exit(this);
        return false;
    }

    @Override  // kotlinx.coroutines.flow.P, kotlinx.coroutines.flow.b, kotlinx.coroutines.flow.internal.p
    public Object collect(i i0, d d0) {
        Object object2;
        N0 n00;
        i i1;
        g0 g01;
        StateFlowImpl stateFlowImpl0;
        kotlinx.coroutines.flow.StateFlowImpl.collect.1 stateFlowImpl$collect$10;
        if(d0 instanceof kotlinx.coroutines.flow.StateFlowImpl.collect.1) {
            stateFlowImpl$collect$10 = (kotlinx.coroutines.flow.StateFlowImpl.collect.1)d0;
            int v = stateFlowImpl$collect$10.label;
            if((v & 0x80000000) == 0) {
                stateFlowImpl$collect$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    Object L$4;
                    int label;
                    Object result;

                    {
                        StateFlowImpl.this = stateFlowImpl0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return StateFlowImpl.this.collect(null, this);
                    }
                };
            }
            else {
                stateFlowImpl$collect$10.label = v ^ 0x80000000;
            }
        }
        else {
            stateFlowImpl$collect$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                int label;
                Object result;

                {
                    StateFlowImpl.this = stateFlowImpl0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return StateFlowImpl.this.collect(null, this);
                }
            };
        }
        Object object0 = stateFlowImpl$collect$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(stateFlowImpl$collect$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                g0 g00 = (g0)this.a();
                try {
                    if(i0 instanceof SubscribedFlowCollector) {
                        stateFlowImpl$collect$10.L$0 = this;
                        stateFlowImpl$collect$10.L$1 = i0;
                        stateFlowImpl$collect$10.L$2 = g00;
                        stateFlowImpl$collect$10.label = 1;
                        if(((SubscribedFlowCollector)i0).onSubscription(stateFlowImpl$collect$10) == object1) {
                            return object1;
                        }
                    }
                    stateFlowImpl0 = this;
                    g01 = g00;
                    i1 = i0;
                    n00 = (N0)stateFlowImpl$collect$10.getContext().get(N0.Key);
                    object2 = null;
                    goto label_50;
                }
                catch(Throwable throwable0) {
                    stateFlowImpl0 = this;
                    g01 = g00;
                    break;
                }
            }
            case 1: {
                g01 = (g0)stateFlowImpl$collect$10.L$2;
                i0 = (i)stateFlowImpl$collect$10.L$1;
                stateFlowImpl0 = (StateFlowImpl)stateFlowImpl$collect$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    i1 = i0;
                    n00 = (N0)stateFlowImpl$collect$10.getContext().get(N0.Key);
                    object2 = null;
                    goto label_50;
                }
                catch(Throwable throwable0) {
                    break;
                }
            }
            case 2: {
                object2 = stateFlowImpl$collect$10.L$4;
                n00 = (N0)stateFlowImpl$collect$10.L$3;
                g01 = (g0)stateFlowImpl$collect$10.L$2;
                i1 = (i)stateFlowImpl$collect$10.L$1;
                stateFlowImpl0 = (StateFlowImpl)stateFlowImpl$collect$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    goto label_63;
                }
                catch(Throwable throwable0) {
                    break;
                }
            }
            case 3: {
                object2 = stateFlowImpl$collect$10.L$4;
                n00 = (N0)stateFlowImpl$collect$10.L$3;
                g01 = (g0)stateFlowImpl$collect$10.L$2;
                i1 = (i)stateFlowImpl$collect$10.L$1;
                stateFlowImpl0 = (StateFlowImpl)stateFlowImpl$collect$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    do {
                        do {
                        label_50:
                            Object object3 = StateFlowImpl.g.get(stateFlowImpl0);
                            if(n00 != null) {
                                Q0.ensureActive(n00);
                            }
                            if(object2 == null || !A.areEqual(object2, object3)) {
                                stateFlowImpl$collect$10.L$0 = stateFlowImpl0;
                                stateFlowImpl$collect$10.L$1 = i1;
                                stateFlowImpl$collect$10.L$2 = g01;
                                stateFlowImpl$collect$10.L$3 = n00;
                                stateFlowImpl$collect$10.L$4 = object3;
                                stateFlowImpl$collect$10.label = 2;
                                if(i1.emit((object3 == s.NULL ? null : object3), stateFlowImpl$collect$10) == object1) {
                                    return object1;
                                }
                                object2 = object3;
                            }
                        label_63:
                        }
                        while(g01.takePending());
                        stateFlowImpl$collect$10.L$0 = stateFlowImpl0;
                        stateFlowImpl$collect$10.L$1 = i1;
                        stateFlowImpl$collect$10.L$2 = g01;
                        stateFlowImpl$collect$10.L$3 = n00;
                        stateFlowImpl$collect$10.L$4 = object2;
                        stateFlowImpl$collect$10.label = 3;
                    }
                    while(g01.awaitPending(stateFlowImpl$collect$10) != object1);
                    return object1;
                }
                catch(Throwable throwable0) {
                }
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        stateFlowImpl0.b(g01);
        throw throwable0;
    }

    @Override  // kotlinx.coroutines.flow.P
    public boolean compareAndSet(Object object0, Object object1) {
        if(object0 == null) {
            object0 = s.NULL;
        }
        if(object1 == null) {
            object1 = s.NULL;
        }
        return this.c(object0, object1);
    }

    @Override  // kotlinx.coroutines.flow.internal.a
    public c createSlot() {
        return new g0();
    }

    @Override  // kotlinx.coroutines.flow.internal.a
    public c[] createSlotArray(int v) {
        return new g0[v];
    }

    @Override  // kotlinx.coroutines.flow.P
    public Object emit(Object object0, d d0) {
        this.setValue(object0);
        return L.INSTANCE;
    }

    @Override  // kotlinx.coroutines.flow.internal.p
    public h fuse(m m0, int v, BufferOverflow bufferOverflow0) {
        return f0.fuseStateFlow(this, m0, v, bufferOverflow0);
    }

    @Override  // kotlinx.coroutines.flow.P
    public List getReplayCache() {
        return kotlin.collections.f0.listOf(this.getValue());
    }

    @Override  // kotlinx.coroutines.flow.P
    public Object getValue() {
        Object object0 = StateFlowImpl.g.get(this);
        return object0 == s.NULL ? null : object0;
    }

    @Override  // kotlinx.coroutines.flow.P
    public void resetReplayCache() {
        throw new UnsupportedOperationException("MutableStateFlow.resetReplayCache is not supported");
    }

    @Override  // kotlinx.coroutines.flow.P
    public void setValue(Object object0) {
        if(object0 == null) {
            object0 = s.NULL;
        }
        this.c(null, object0);
    }

    @Override  // kotlinx.coroutines.flow.P
    public boolean tryEmit(Object object0) {
        this.setValue(object0);
        return true;
    }
}

