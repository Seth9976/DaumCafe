package kotlinx.coroutines.channels;

import U7.r;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0003\u0010\f\u001A\u00020\t\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\f\u0010\u0003\u001A\b\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0006\u001A\u00028\u00012\u0006\u0010\b\u001A\u00020\u0007H\n¢\u0006\u0004\b\n\u0010\u000B"}, d2 = {"R", "E", "Lkotlinx/coroutines/channels/s;", "<anonymous parameter 0>", "", "<anonymous parameter 1>", "<anonymous parameter 2>", "", "<anonymous parameter 3>", "", "invoke", "(Lkotlinx/coroutines/channels/s;ILjava/lang/Object;J)Ljava/lang/Void;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
public final class BufferedChannel.sendImpl.1 extends Lambda implements r {
    public static final BufferedChannel.sendImpl.1 INSTANCE;

    static {
        BufferedChannel.sendImpl.1.INSTANCE = new BufferedChannel.sendImpl.1();
    }

    public BufferedChannel.sendImpl.1() {
        super(4);
    }

    @Override  // U7.r
    public Object invoke(Object object0, Object object1, Object object2, Object object3) {
        return this.invoke(((s)object0), ((Number)object1).intValue(), object2, ((Number)object3).longValue());
    }

    public final Void invoke(s s0, int v, Object object0, long v1) {
        throw new IllegalStateException("unexpected");
    }
}

