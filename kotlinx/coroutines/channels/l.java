package kotlinx.coroutines.channels;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.d;
import kotlin.coroutines.m;
import kotlin.f;
import kotlinx.coroutines.JobCancellationException;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.a;
import kotlinx.coroutines.selects.g;
import kotlinx.coroutines.selects.i;

public class l extends a implements k {
    public final k e;

    public l(m m0, k k0, boolean z, boolean z1) {
        super(m0, z, z1);
        this.e = k0;
    }

    @Override  // kotlinx.coroutines.channels.k, kotlinx.coroutines.JobSupport
    @f
    public void cancel() {
        this.cancelInternal(new JobCancellationException(this.f(), null, this));
    }

    @Override  // kotlinx.coroutines.channels.k, kotlinx.coroutines.JobSupport
    public final void cancel(CancellationException cancellationException0) {
        if(this.isCancelled()) {
            return;
        }
        if(cancellationException0 == null) {
            cancellationException0 = new JobCancellationException(this.f(), null, this);
        }
        this.cancelInternal(cancellationException0);
    }

    @Override  // kotlinx.coroutines.channels.k, kotlinx.coroutines.JobSupport
    @f
    public final boolean cancel(Throwable throwable0) {
        this.cancelInternal(new JobCancellationException(this.f(), null, this));
        return true;
    }

    @Override  // kotlinx.coroutines.JobSupport
    public void cancelInternal(Throwable throwable0) {
        CancellationException cancellationException0 = JobSupport.toCancellationException$default(this, throwable0, null, 1, null);
        this.e.cancel(cancellationException0);
        this.cancelCoroutine(cancellationException0);
    }

    @Override  // kotlinx.coroutines.channels.k
    public boolean close(Throwable throwable0) {
        return this.e.close(throwable0);
    }

    public final k getChannel() {
        return this;
    }

    @Override  // kotlinx.coroutines.channels.k
    public g getOnReceive() {
        return this.e.getOnReceive();
    }

    @Override  // kotlinx.coroutines.channels.k
    public g getOnReceiveCatching() {
        return this.e.getOnReceiveCatching();
    }

    @Override  // kotlinx.coroutines.channels.k
    public g getOnReceiveOrNull() {
        return this.e.getOnReceiveOrNull();
    }

    @Override  // kotlinx.coroutines.channels.k
    public i getOnSend() {
        return this.e.getOnSend();
    }

    @Override  // kotlinx.coroutines.channels.k
    public void invokeOnClose(U7.l l0) {
        this.e.invokeOnClose(l0);
    }

    @Override  // kotlinx.coroutines.channels.k
    public boolean isClosedForReceive() {
        return this.e.isClosedForReceive();
    }

    @Override  // kotlinx.coroutines.channels.k
    public boolean isClosedForSend() {
        return this.e.isClosedForSend();
    }

    @Override  // kotlinx.coroutines.channels.k
    public boolean isEmpty() {
        return this.e.isEmpty();
    }

    @Override  // kotlinx.coroutines.channels.k
    public kotlinx.coroutines.channels.m iterator() {
        return this.e.iterator();
    }

    @Override  // kotlinx.coroutines.channels.k
    @f
    public boolean offer(Object object0) {
        return this.e.offer(object0);
    }

    @Override  // kotlinx.coroutines.channels.k
    @f
    public Object poll() {
        return this.e.poll();
    }

    @Override  // kotlinx.coroutines.channels.k
    public Object receive(d d0) {
        return this.e.receive(d0);
    }

    @Override  // kotlinx.coroutines.channels.k
    public Object receiveCatching-JP2dKIU(d d0) {
        return this.e.receiveCatching-JP2dKIU(d0);
    }

    @Override  // kotlinx.coroutines.channels.k
    @f
    public Object receiveOrNull(d d0) {
        return this.e.receiveOrNull(d0);
    }

    @Override  // kotlinx.coroutines.channels.k
    public Object send(Object object0, d d0) {
        return this.e.send(object0, d0);
    }

    @Override  // kotlinx.coroutines.channels.k
    public Object tryReceive-PtdJZtk() {
        return this.e.tryReceive-PtdJZtk();
    }

    @Override  // kotlinx.coroutines.channels.k
    public Object trySend-JP2dKIU(Object object0) {
        return this.e.trySend-JP2dKIU(object0);
    }
}

