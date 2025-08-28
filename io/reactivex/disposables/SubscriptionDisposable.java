package io.reactivex.disposables;

import oe.d;

final class SubscriptionDisposable extends ReferenceDisposable {
    private static final long serialVersionUID = -707001650852963139L;

    public SubscriptionDisposable(d d0) {
        super(d0);
    }

    @Override  // io.reactivex.disposables.ReferenceDisposable
    public void onDisposed(Object object0) {
        this.onDisposed(((d)object0));
    }

    public void onDisposed(d d0) {
        d0.cancel();
    }
}

