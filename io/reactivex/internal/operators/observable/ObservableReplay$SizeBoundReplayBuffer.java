package io.reactivex.internal.operators.observable;

final class ObservableReplay.SizeBoundReplayBuffer extends ObservableReplay.BoundedReplayBuffer {
    final int limit;
    private static final long serialVersionUID = 0xAE25160E83344772L;

    public ObservableReplay.SizeBoundReplayBuffer(int v) {
        super();
        this.limit = v;
    }

    @Override  // io.reactivex.internal.operators.observable.ObservableReplay$BoundedReplayBuffer
    public void truncate() {
        if(this.size > this.limit) {
            this.removeFirst();
        }
    }
}

