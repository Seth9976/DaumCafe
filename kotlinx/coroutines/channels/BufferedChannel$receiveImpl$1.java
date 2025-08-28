package kotlinx.coroutines.channels;

import U7.q;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u001E\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0003\u0010\u000B\u001A\u00020\b\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\f\u0010\u0003\u001A\b\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0007\u001A\u00020\u0006H\n¢\u0006\u0004\b\t\u0010\n"}, d2 = {"R", "E", "Lkotlinx/coroutines/channels/s;", "<anonymous parameter 0>", "", "<anonymous parameter 1>", "", "<anonymous parameter 2>", "", "invoke", "(Lkotlinx/coroutines/channels/s;IJ)Ljava/lang/Void;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
public final class BufferedChannel.receiveImpl.1 extends Lambda implements q {
    public static final BufferedChannel.receiveImpl.1 INSTANCE;

    static {
        BufferedChannel.receiveImpl.1.INSTANCE = new BufferedChannel.receiveImpl.1();
    }

    public BufferedChannel.receiveImpl.1() {
        super(3);
    }

    @Override  // U7.q
    public Object invoke(Object object0, Object object1, Object object2) {
        return this.invoke(((s)object0), ((Number)object1).intValue(), ((Number)object2).longValue());
    }

    public final Void invoke(s s0, int v, long v1) {
        throw new IllegalStateException("unexpected");
    }
}

