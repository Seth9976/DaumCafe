package io.reactivex.internal.operators.observable;

import java.util.concurrent.atomic.AtomicReference;

final class ObservableReplay.Node extends AtomicReference {
    private static final long serialVersionUID = 0x367AC732FAB94EAL;
    final Object value;

    public ObservableReplay.Node(Object object0) {
        super();
        this.value = object0;
    }
}

