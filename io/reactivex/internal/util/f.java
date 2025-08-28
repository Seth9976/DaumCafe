package io.reactivex.internal.util;

import A7.g;
import io.reactivex.disposables.b;

public final class f implements g {
    public b disposable;

    public f() {
        super();
    }

    public void accept(b b0) {
        this.disposable = b0;
    }

    @Override  // A7.g
    public void accept(Object object0) {
        this.accept(((b)object0));
    }
}

