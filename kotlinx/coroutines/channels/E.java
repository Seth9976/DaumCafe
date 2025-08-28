package kotlinx.coroutines.channels;

public final class e extends v {
    public final BroadcastChannelImpl n;

    public e(BroadcastChannelImpl broadcastChannelImpl0) {
        this.n = broadcastChannelImpl0;
        super(1, BufferOverflow.DROP_OLDEST, null, 4, null);
    }

    public boolean cancelImpl(Throwable throwable0) {
        BroadcastChannelImpl.access$removeSubscriber(this.n, this);
        return super.cancelImpl$kotlinx_coroutines_core(throwable0);
    }

    @Override  // kotlinx.coroutines.channels.BufferedChannel
    public boolean cancelImpl$kotlinx_coroutines_core(Throwable throwable0) {
        return this.cancelImpl(throwable0);
    }
}

