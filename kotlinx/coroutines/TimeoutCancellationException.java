package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001E\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00060\u0001j\u0002`\u00022\b\u0012\u0004\u0012\u00020\u00000\u0003B\u001B\b\u0000\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tB\u0011\b\u0010\u0012\u0006\u0010\u0005\u001A\u00020\u0004¢\u0006\u0004\b\b\u0010\nJ\u000F\u0010\u000B\u001A\u00020\u0000H\u0016¢\u0006\u0004\b\u000B\u0010\fR\u0016\u0010\u0007\u001A\u0004\u0018\u00010\u00068\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\r¨\u0006\u000E"}, d2 = {"Lkotlinx/coroutines/TimeoutCancellationException;", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "Lkotlinx/coroutines/I;", "", "message", "Lkotlinx/coroutines/N0;", "coroutine", "<init>", "(Ljava/lang/String;Lkotlinx/coroutines/N0;)V", "(Ljava/lang/String;)V", "createCopy", "()Lkotlinx/coroutines/TimeoutCancellationException;", "Lkotlinx/coroutines/N0;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class TimeoutCancellationException extends CancellationException implements I {
    public final transient N0 coroutine;

    public TimeoutCancellationException(String s) {
        this(s, null);
    }

    public TimeoutCancellationException(String s, N0 n00) {
        super(s);
        this.coroutine = n00;
    }

    @Override  // kotlinx.coroutines.I
    public Throwable createCopy() {
        return this.createCopy();
    }

    public TimeoutCancellationException createCopy() {
        TimeoutCancellationException timeoutCancellationException0 = new TimeoutCancellationException((this.getMessage() == null ? "" : this.getMessage()), this.coroutine);
        timeoutCancellationException0.initCause(this);
        return timeoutCancellationException0;
    }
}

