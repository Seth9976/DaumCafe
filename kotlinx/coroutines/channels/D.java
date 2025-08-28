package kotlinx.coroutines.channels;

import java.util.concurrent.locks.ReentrantLock;

public final class d extends BufferedChannel {
    public final BroadcastChannelImpl m;

    public d(BroadcastChannelImpl broadcastChannelImpl0) {
        this.m = broadcastChannelImpl0;
        super(broadcastChannelImpl0.getCapacity(), null, 2, null);
    }

    public boolean cancelImpl(Throwable throwable0) {
        boolean z;
        ReentrantLock reentrantLock0 = this.m.n;
        reentrantLock0.lock();
        try {
            BroadcastChannelImpl.access$removeSubscriber(this.m, this);
            z = super.cancelImpl$kotlinx_coroutines_core(throwable0);
        }
        catch(Throwable throwable1) {
            reentrantLock0.unlock();
            throw throwable1;
        }
        reentrantLock0.unlock();
        return z;
    }

    @Override  // kotlinx.coroutines.channels.BufferedChannel
    public boolean cancelImpl$kotlinx_coroutines_core(Throwable throwable0) {
        return this.cancelImpl(throwable0);
    }
}

