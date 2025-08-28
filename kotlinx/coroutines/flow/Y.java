package kotlinx.coroutines.flow;

import kotlin.coroutines.d;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlinx.coroutines.flow.internal.AbortFlowException;

public final class y implements i {
    public final Ref.ObjectRef b;

    public y(Ref.ObjectRef ref$ObjectRef0) {
        this.b = ref$ObjectRef0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.i
    public Object emit(Object object0, d d0) {
        this.b.element = object0;
        throw new AbortFlowException(this);
    }
}

