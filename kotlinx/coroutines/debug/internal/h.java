package kotlinx.coroutines.debug.internal;

import O7.c;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.L;
import kotlin.collections.h0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.m;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.sequences.v;
import kotlin.sequences.x;

public final class h {
    public volatile WeakReference _lastObservedFrame;
    public volatile String _state;
    public final p a;
    public final WeakReference b;
    public int c;
    public volatile Thread lastObservedThread;
    public final long sequenceNumber;

    public h(m m0, p p0, long v) {
        super();
        this.a = p0;
        this.sequenceNumber = v;
        this.b = new WeakReference(m0);
        this._state = "CREATED";
    }

    public static final Object access$yieldFrames(h h0, v v0, c c0, d d0) {
        h h1;
        c c1;
        DebugCoroutineInfoImpl.yieldFrames.1 debugCoroutineInfoImpl$yieldFrames$10;
        h0.getClass();
        if(d0 instanceof DebugCoroutineInfoImpl.yieldFrames.1) {
            debugCoroutineInfoImpl$yieldFrames$10 = (DebugCoroutineInfoImpl.yieldFrames.1)d0;
            int v1 = debugCoroutineInfoImpl$yieldFrames$10.label;
            if((v1 & 0x80000000) == 0) {
                debugCoroutineInfoImpl$yieldFrames$10 = new DebugCoroutineInfoImpl.yieldFrames.1(h0, d0);
            }
            else {
                debugCoroutineInfoImpl$yieldFrames$10.label = v1 ^ 0x80000000;
            }
        }
        else {
            debugCoroutineInfoImpl$yieldFrames$10 = new DebugCoroutineInfoImpl.yieldFrames.1(h0, d0);
        }
        Object object0 = debugCoroutineInfoImpl$yieldFrames$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(debugCoroutineInfoImpl$yieldFrames$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                goto label_25;
            }
            case 1: {
                c1 = (c)debugCoroutineInfoImpl$yieldFrames$10.L$2;
                v0 = (v)debugCoroutineInfoImpl$yieldFrames$10.L$1;
                h1 = (h)debugCoroutineInfoImpl$yieldFrames$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        while(true) {
            c0 = c1;
            h0 = h1;
            do {
                c0 = c0.getCallerFrame();
                if(c0 == null) {
                    return L.INSTANCE;
                }
            label_25:
                if(c0 == null) {
                    return L.INSTANCE;
                }
                StackTraceElement stackTraceElement0 = c0.getStackTraceElement();
            }
            while(stackTraceElement0 == null);
            debugCoroutineInfoImpl$yieldFrames$10.L$0 = h0;
            debugCoroutineInfoImpl$yieldFrames$10.L$1 = v0;
            debugCoroutineInfoImpl$yieldFrames$10.L$2 = c0;
            debugCoroutineInfoImpl$yieldFrames$10.label = 1;
            if(v0.yield(stackTraceElement0, debugCoroutineInfoImpl$yieldFrames$10) == object1) {
                break;
            }
            h1 = h0;
            c1 = c0;
        }
        return object1;
    }

    public final m getContext() {
        return (m)this.b.get();
    }

    public final p getCreationStackBottom$kotlinx_coroutines_core() {
        return this.a;
    }

    public final List getCreationStackTrace() {
        return this.a == null ? h0.emptyList() : SequencesKt___SequencesKt.toList(x.sequence(new DebugCoroutineInfoImpl.creationStackTrace.1(this, this.a, null)));
    }

    public final c getLastObservedFrame$kotlinx_coroutines_core() {
        return this._lastObservedFrame == null ? null : ((c)this._lastObservedFrame.get());
    }

    public final String getState$kotlinx_coroutines_core() {
        return this._state;
    }

    public final List lastObservedStackTrace$kotlinx_coroutines_core() {
        c c0 = this.getLastObservedFrame$kotlinx_coroutines_core();
        if(c0 == null) {
            return h0.emptyList();
        }
        List list0 = new ArrayList();
        while(c0 != null) {
            StackTraceElement stackTraceElement0 = c0.getStackTraceElement();
            if(stackTraceElement0 != null) {
                ((ArrayList)list0).add(stackTraceElement0);
            }
            c0 = c0.getCallerFrame();
        }
        return list0;
    }

    public final void setLastObservedFrame$kotlinx_coroutines_core(c c0) {
        this._lastObservedFrame = c0 == null ? null : new WeakReference(c0);
    }

    @Override
    public String toString() {
        return "DebugCoroutineInfo(state=" + this.getState$kotlinx_coroutines_core() + ",context=" + this.getContext() + ')';
    }

    public final void updateState$kotlinx_coroutines_core(String s, d d0, boolean z) {
        __monitor_enter(this);
        try {
            if(A.areEqual(this._state, "RUNNING") && A.areEqual(s, "RUNNING") && z) {
                ++this.c;
            }
            else if(this.c > 0 && A.areEqual(s, "SUSPENDED")) {
                --this.c;
                goto label_6;
            }
            goto label_8;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_6:
        __monitor_exit(this);
        return;
        try {
        label_8:
            if(!A.areEqual(this._state, s) || !A.areEqual(s, "SUSPENDED") || this.getLastObservedFrame$kotlinx_coroutines_core() == null) {
                this._state = s;
                Thread thread0 = null;
                this.setLastObservedFrame$kotlinx_coroutines_core((d0 instanceof c ? ((c)d0) : null));
                if(A.areEqual(s, "RUNNING")) {
                    thread0 = Thread.currentThread();
                }
                this.lastObservedThread = thread0;
                goto label_19;
            }
            goto label_21;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_19:
        __monitor_exit(this);
        return;
    label_21:
        __monitor_exit(this);
    }
}

