package kotlinx.coroutines.flow.internal;

import U7.q;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.flow.i;

@Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
final class SafeCollectorKt.emitFun.1 extends FunctionReferenceImpl implements q {
    public static final SafeCollectorKt.emitFun.1 INSTANCE;

    static {
        SafeCollectorKt.emitFun.1.INSTANCE = new SafeCollectorKt.emitFun.1();
    }

    public SafeCollectorKt.emitFun.1() {
        super(3, i.class, "emit", "emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
    }

    @Override  // U7.q
    public Object invoke(Object object0, Object object1, Object object2) {
        return this.invoke(((i)object0), object1, ((d)object2));
    }

    public final Object invoke(i i0, Object object0, d d0) {
        return i0.emit(object0, d0);
    }
}

