package io.reactivex.subjects;

import java.util.concurrent.atomic.AtomicReference;

final class ReplaySubject.Node extends AtomicReference {
    private static final long serialVersionUID = 0x58E06200F2EDB94CL;
    final Object value;

    public ReplaySubject.Node(Object object0) {
        super();
        this.value = object0;
    }
}

