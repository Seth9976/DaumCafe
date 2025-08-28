package kotlinx.coroutines.internal;

import U7.p;
import kotlin.Metadata;
import kotlin.coroutines.k;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.q1;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001A\u00020\u00002\u0006\u0010\u0001\u001A\u00020\u00002\u0006\u0010\u0003\u001A\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/internal/Y;", "state", "Lkotlin/coroutines/k;", "element", "invoke", "(Lkotlinx/coroutines/internal/Y;Lkotlin/coroutines/k;)Lkotlinx/coroutines/internal/Y;", "<no name provided>"}, k = 3, mv = {1, 9, 0})
final class ThreadContextKt.updateState.1 extends Lambda implements p {
    public static final ThreadContextKt.updateState.1 INSTANCE;

    static {
        ThreadContextKt.updateState.1.INSTANCE = new ThreadContextKt.updateState.1();
    }

    public ThreadContextKt.updateState.1() {
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((Y)object0), ((k)object1));
    }

    public final Y invoke(Y y0, k k0) {
        if(k0 instanceof q1) {
            y0.append(((q1)k0), ((q1)k0).updateThreadContext(y0.context));
        }
        return y0;
    }
}

