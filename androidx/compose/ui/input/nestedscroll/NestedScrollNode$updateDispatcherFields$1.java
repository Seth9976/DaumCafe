package androidx.compose.ui.input.nestedscroll;

import U7.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.V;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlinx/coroutines/V;", "invoke", "()Lkotlinx/coroutines/V;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class NestedScrollNode.updateDispatcherFields.1 extends Lambda implements a {
    public NestedScrollNode.updateDispatcherFields.1(NestedScrollNode nestedScrollNode0) {
        NestedScrollNode.this = nestedScrollNode0;
        super(0);
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }

    public final V invoke() {
        return NestedScrollNode.access$getNestedCoroutineScope(NestedScrollNode.this);
    }
}

