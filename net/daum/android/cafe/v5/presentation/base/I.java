package net.daum.android.cafe.v5.presentation.base;

import kotlin.jvm.internal.A;
import kotlinx.coroutines.flow.P;
import kotlinx.coroutines.flow.StateFlowImpl;

public final class i extends h implements t {
    public final P d;

    public i(P p0) {
        A.checkNotNullParameter(p0, "mutableStateFlow");
        super(p0);
        this.d = p0;
    }

    public final P asMutableStateFlow() {
        return this.d;
    }

    public final boolean compareAndSet(Object object0, Object object1) {
        return ((StateFlowImpl)this.d).compareAndSet(object0, object1);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.t
    public Object getValue() {
        return ((StateFlowImpl)this.d).getValue();
    }
}

