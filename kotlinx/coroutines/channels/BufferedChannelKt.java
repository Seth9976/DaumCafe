package kotlinx.coroutines.channels;

import U7.l;
import U7.p;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.reflect.h;
import kotlinx.coroutines.internal.N;
import kotlinx.coroutines.internal.O;
import kotlinx.coroutines.r;

public abstract class BufferedChannelKt {
    public static final N BUFFERED;
    public static final int SEGMENT_SIZE;
    public static final s a;
    public static final int b;
    public static final N c;
    public static final N d;
    public static final N e;
    public static final N f;
    public static final N g;
    public static final N h;
    public static final N i;
    public static final N j;
    public static final N k;
    public static final N l;
    public static final N m;
    public static final N n;
    public static final N o;
    public static final N p;
    public static final N q;

    static {
        BufferedChannelKt.a = new s(-1L, null, null, 0);
        BufferedChannelKt.SEGMENT_SIZE = O.systemProp$default("kotlinx.coroutines.bufferedChannel.segmentSize", 0x20, 0, 0, 12, null);
        BufferedChannelKt.b = O.systemProp$default("kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations", 10000, 0, 0, 12, null);
        BufferedChannelKt.BUFFERED = new N("BUFFERED");
        BufferedChannelKt.c = new N("SHOULD_BUFFER");
        BufferedChannelKt.d = new N("S_RESUMING_BY_RCV");
        BufferedChannelKt.e = new N("RESUMING_BY_EB");
        BufferedChannelKt.f = new N("POISONED");
        BufferedChannelKt.g = new N("DONE_RCV");
        BufferedChannelKt.h = new N("INTERRUPTED_SEND");
        BufferedChannelKt.i = new N("INTERRUPTED_RCV");
        BufferedChannelKt.j = new N("CHANNEL_CLOSED");
        BufferedChannelKt.k = new N("SUSPEND");
        BufferedChannelKt.l = new N("SUSPEND_NO_WAITER");
        BufferedChannelKt.m = new N("FAILED");
        BufferedChannelKt.n = new N("NO_RECEIVE_RESULT");
        BufferedChannelKt.o = new N("CLOSE_HANDLER_CLOSED");
        BufferedChannelKt.p = new N("CLOSE_HANDLER_INVOKED");
        BufferedChannelKt.q = new N("NO_CLOSE_CAUSE");
    }

    // 去混淆评级： 低(20)
    public static final long access$constructEBCompletedAndPauseFlag(long v, boolean z) {
        return z ? v + 0x4000000000000000L : v;
    }

    public static final long access$constructSendersAndCloseStatus(long v, int v1) [...] // Inlined contents

    public static final s access$createSegment(long v, s s0) {
        return new s(v, s0, s0.getChannel(), 0);
    }

    public static final N access$getCLOSE_HANDLER_CLOSED$p() {
        return BufferedChannelKt.o;
    }

    public static final N access$getCLOSE_HANDLER_INVOKED$p() {
        return BufferedChannelKt.p;
    }

    public static final int access$getEXPAND_BUFFER_COMPLETION_WAIT_ITERATIONS$p() {
        return BufferedChannelKt.b;
    }

    public static final N access$getIN_BUFFER$p() {
        return BufferedChannelKt.c;
    }

    public static final N access$getNO_CLOSE_CAUSE$p() {
        return BufferedChannelKt.q;
    }

    public static final s access$getNULL_SEGMENT$p() {
        return BufferedChannelKt.a;
    }

    public static final N access$getPOISONED$p() {
        return BufferedChannelKt.f;
    }

    public static final long access$initialBufferEnd(int v) {
        switch(v) {
            case 0: {
                return 0L;
            }
            case 0x7FFFFFFF: {
                return 0x7FFFFFFFFFFFFFFFL;
            }
            default: {
                return (long)v;
            }
        }
    }

    public static final boolean access$tryResume0(r r0, Object object0, l l0) {
        Object object1 = r0.tryResume(object0, null, l0);
        if(object1 != null) {
            r0.completeResume(object1);
            return true;
        }
        return false;
    }

    public static final h createSegmentFunction() {
        return kotlinx.coroutines.channels.BufferedChannelKt.createSegmentFunction.1.INSTANCE;

        @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
        final class kotlinx.coroutines.channels.BufferedChannelKt.createSegmentFunction.1 extends FunctionReferenceImpl implements p {
            public static final kotlinx.coroutines.channels.BufferedChannelKt.createSegmentFunction.1 INSTANCE;

            static {
                kotlinx.coroutines.channels.BufferedChannelKt.createSegmentFunction.1.INSTANCE = new kotlinx.coroutines.channels.BufferedChannelKt.createSegmentFunction.1();
            }

            public kotlinx.coroutines.channels.BufferedChannelKt.createSegmentFunction.1() {
                super(2, BufferedChannelKt.class, "createSegment", "createSegment(JLkotlinx/coroutines/channels/ChannelSegment;)Lkotlinx/coroutines/channels/ChannelSegment;", 1);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((Number)object0).longValue(), ((s)object1));
            }

            public final s invoke(long v, s s0) {
                return BufferedChannelKt.access$createSegment(v, s0);
            }
        }

    }

    public static final N getCHANNEL_CLOSED() {
        return BufferedChannelKt.j;
    }
}

