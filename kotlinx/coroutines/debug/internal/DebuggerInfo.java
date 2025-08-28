package kotlinx.coroutines.debug.internal;

import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.g;
import kotlin.coroutines.m;
import kotlinx.coroutines.S;
import kotlinx.coroutines.U;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000E\n\u0002\b\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0005\u001A\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0019\u0010\t\u001A\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001A\u0004\b\u000B\u0010\fR\u0019\u0010\u000E\u001A\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000E\u0010\u000F\u001A\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0012\u001A\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u000F\u001A\u0004\b\u0013\u0010\u0011R\u0017\u0010\u0014\u001A\u00020\r8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u000F\u001A\u0004\b\u0015\u0010\u0011R\u0019\u0010\u0016\u001A\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u000F\u001A\u0004\b\u0017\u0010\u0011R\u0019\u0010\u0018\u001A\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u000F\u001A\u0004\b\u0019\u0010\u0011R\u001D\u0010\u001C\u001A\b\u0012\u0004\u0012\u00020\u001B0\u001A8\u0006¢\u0006\f\n\u0004\b\u001C\u0010\u001D\u001A\u0004\b\u001E\u0010\u001FR\u0017\u0010 \u001A\u00020\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001A\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lkotlinx/coroutines/debug/internal/DebuggerInfo;", "Ljava/io/Serializable;", "Lkotlinx/coroutines/debug/internal/h;", "source", "Lkotlin/coroutines/m;", "context", "<init>", "(Lkotlinx/coroutines/debug/internal/h;Lkotlin/coroutines/m;)V", "", "coroutineId", "Ljava/lang/Long;", "getCoroutineId", "()Ljava/lang/Long;", "", "dispatcher", "Ljava/lang/String;", "getDispatcher", "()Ljava/lang/String;", "name", "getName", "state", "getState", "lastObservedThreadState", "getLastObservedThreadState", "lastObservedThreadName", "getLastObservedThreadName", "", "Ljava/lang/StackTraceElement;", "lastObservedStackTrace", "Ljava/util/List;", "getLastObservedStackTrace", "()Ljava/util/List;", "sequenceNumber", "J", "getSequenceNumber", "()J", "kotlinx-coroutines-core"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class DebuggerInfo implements Serializable {
    private final Long coroutineId;
    private final String dispatcher;
    private final List lastObservedStackTrace;
    private final String lastObservedThreadName;
    private final String lastObservedThreadState;
    private final String name;
    private final long sequenceNumber;
    private final String state;

    public DebuggerInfo(h h0, m m0) {
        super();
        String s2;
        S s0 = (S)m0.get(S.Key);
        String s1 = null;
        this.coroutineId = s0 == null ? null : s0.getId();
        g g0 = (g)m0.get(g.Key);
        this.dispatcher = g0 == null ? null : g0.toString();
        U u0 = (U)m0.get(U.Key);
        this.name = u0 == null ? null : u0.getName();
        this.state = h0.getState$kotlinx_coroutines_core();
        Thread thread0 = h0.lastObservedThread;
        if(thread0 == null) {
            s2 = null;
        }
        else {
            Thread.State thread$State0 = thread0.getState();
            s2 = thread$State0 == null ? null : thread$State0.toString();
        }
        this.lastObservedThreadState = s2;
        Thread thread1 = h0.lastObservedThread;
        if(thread1 != null) {
            s1 = thread1.getName();
        }
        this.lastObservedThreadName = s1;
        this.lastObservedStackTrace = h0.lastObservedStackTrace$kotlinx_coroutines_core();
        this.sequenceNumber = h0.sequenceNumber;
    }

    public final Long getCoroutineId() {
        return this.coroutineId;
    }

    public final String getDispatcher() {
        return this.dispatcher;
    }

    public final List getLastObservedStackTrace() {
        return this.lastObservedStackTrace;
    }

    public final String getLastObservedThreadName() {
        return this.lastObservedThreadName;
    }

    public final String getLastObservedThreadState() {
        return this.lastObservedThreadState;
    }

    public final String getName() {
        return this.name;
    }

    public final long getSequenceNumber() {
        return this.sequenceNumber;
    }

    public final String getState() {
        return this.state;
    }
}

