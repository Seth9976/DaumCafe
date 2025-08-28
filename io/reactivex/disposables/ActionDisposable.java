package io.reactivex.disposables;

import A7.a;
import io.reactivex.internal.util.h;

final class ActionDisposable extends ReferenceDisposable {
    private static final long serialVersionUID = 0x8DEDA7D87411765FL;

    public ActionDisposable(a a0) {
        super(a0);
    }

    public void onDisposed(a a0) {
        try {
            a0.run();
        }
        catch(Throwable throwable0) {
            throw h.wrapOrThrow(throwable0);
        }
    }

    @Override  // io.reactivex.disposables.ReferenceDisposable
    public void onDisposed(Object object0) {
        this.onDisposed(((a)object0));
    }
}

