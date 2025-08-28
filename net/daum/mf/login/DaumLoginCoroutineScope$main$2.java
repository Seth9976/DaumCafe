package net.daum.mf.login;

import U7.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.o1;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlinx/coroutines/V;", "invoke", "()Lkotlinx/coroutines/V;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
final class DaumLoginCoroutineScope.main.2 extends Lambda implements a {
    public static final DaumLoginCoroutineScope.main.2 INSTANCE;

    static {
        DaumLoginCoroutineScope.main.2.INSTANCE = new DaumLoginCoroutineScope.main.2();
    }

    public DaumLoginCoroutineScope.main.2() {
        super(0);
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }

    public final V invoke() {
        return W.CoroutineScope(j0.getMain().getImmediate().plus(o1.SupervisorJob$default(null, 1, null)));
    }
}

