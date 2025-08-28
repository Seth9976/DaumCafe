package kotlinx.coroutines.internal;

import U7.p;
import kotlin.Metadata;
import kotlin.coroutines.k;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.q1;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001A\u0004\u0018\u00010\u00002\b\u0010\u0001\u001A\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001A\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "countOrElement", "Lkotlin/coroutines/k;", "element", "invoke", "(Ljava/lang/Object;Lkotlin/coroutines/k;)Ljava/lang/Object;", "<no name provided>"}, k = 3, mv = {1, 9, 0})
final class ThreadContextKt.countAll.1 extends Lambda implements p {
    public static final ThreadContextKt.countAll.1 INSTANCE;

    static {
        ThreadContextKt.countAll.1.INSTANCE = new ThreadContextKt.countAll.1();
    }

    public ThreadContextKt.countAll.1() {
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(object0, ((k)object1));
    }

    public final Object invoke(Object object0, k k0) {
        if(k0 instanceof q1) {
            Integer integer0 = object0 instanceof Integer ? ((Integer)object0) : null;
            int v = integer0 == null ? 1 : ((int)integer0);
            return v != 0 ? ((int)(v + 1)) : k0;
        }
        return object0;
    }
}

