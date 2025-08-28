package kotlinx.coroutines.channels;

import kotlin.jvm.internal.A;

public final class o extends q {
    public final Throwable cause;

    public o(Throwable throwable0) {
        super();
        this.cause = throwable0;
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof o && A.areEqual(this.cause, ((o)object0).cause);
    }

    @Override
    public int hashCode() {
        return this.cause == null ? 0 : this.cause.hashCode();
    }

    @Override  // kotlinx.coroutines.channels.q
    public String toString() {
        return "Closed(" + this.cause + ')';
    }
}

