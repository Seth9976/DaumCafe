package io.reactivex.internal.operators.flowable;

final class FlowableReplay.SizeBoundReplayBuffer extends FlowableReplay.BoundedReplayBuffer {
    final int limit;
    private static final long serialVersionUID = 0xAE25160E83344772L;

    public FlowableReplay.SizeBoundReplayBuffer(int v) {
        super();
        this.limit = v;
    }

    @Override  // io.reactivex.internal.operators.flowable.FlowableReplay$BoundedReplayBuffer
    public void truncate() {
        if(this.size > this.limit) {
            this.removeFirst();
        }
    }
}

