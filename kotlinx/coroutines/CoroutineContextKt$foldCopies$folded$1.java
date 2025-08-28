package kotlinx.coroutines;

import U7.p;
import kotlin.Metadata;
import kotlin.coroutines.k;
import kotlin.coroutines.m;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref.ObjectRef;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001A\u00020\u00002\u0006\u0010\u0001\u001A\u00020\u00002\u0006\u0010\u0003\u001A\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlin/coroutines/m;", "result", "Lkotlin/coroutines/k;", "element", "invoke", "(Lkotlin/coroutines/m;Lkotlin/coroutines/k;)Lkotlin/coroutines/m;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
final class CoroutineContextKt.foldCopies.folded.1 extends Lambda implements p {
    final boolean $isNewCoroutine;
    final Ref.ObjectRef $leftoverContext;

    public CoroutineContextKt.foldCopies.folded.1(Ref.ObjectRef ref$ObjectRef0, boolean z) {
        this.$leftoverContext = ref$ObjectRef0;
        this.$isNewCoroutine = z;
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((m)object0), ((k)object1));
    }

    public final m invoke(m m0, k k0) {
        return m0.plus(k0);
    }
}

