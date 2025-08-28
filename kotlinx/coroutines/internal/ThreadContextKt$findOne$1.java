package kotlinx.coroutines.internal;

import U7.p;
import kotlin.Metadata;
import kotlin.coroutines.k;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.q1;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001A\b\u0012\u0002\b\u0003\u0018\u00010\u00002\f\u0010\u0001\u001A\b\u0012\u0002\b\u0003\u0018\u00010\u00002\u0006\u0010\u0003\u001A\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/q1;", "found", "Lkotlin/coroutines/k;", "element", "invoke", "(Lkotlinx/coroutines/q1;Lkotlin/coroutines/k;)Lkotlinx/coroutines/q1;", "<no name provided>"}, k = 3, mv = {1, 9, 0})
final class ThreadContextKt.findOne.1 extends Lambda implements p {
    public static final ThreadContextKt.findOne.1 INSTANCE;

    static {
        ThreadContextKt.findOne.1.INSTANCE = new ThreadContextKt.findOne.1();
    }

    public ThreadContextKt.findOne.1() {
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((q1)object0), ((k)object1));
    }

    public final q1 invoke(q1 q10, k k0) {
        if(q10 != null) {
            return q10;
        }
        return k0 instanceof q1 ? ((q1)k0) : null;
    }
}

