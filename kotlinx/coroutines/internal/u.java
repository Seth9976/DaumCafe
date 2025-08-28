package kotlinx.coroutines.internal;

import kotlin.coroutines.l;
import kotlin.jvm.internal.A;

public final class U implements l {
    public final ThreadLocal b;

    public U(ThreadLocal threadLocal0) {
        super();
        this.b = threadLocal0;
    }

    public final U copy(ThreadLocal threadLocal0) {
        return new U(threadLocal0);
    }

    public static U copy$default(U u0, ThreadLocal threadLocal0, int v, Object object0) {
        if((v & 1) != 0) {
            threadLocal0 = u0.b;
        }
        return u0.copy(threadLocal0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof U ? A.areEqual(this.b, ((U)object0).b) : false;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode();
    }

    @Override
    public String toString() {
        return "ThreadLocalKey(threadLocal=" + this.b + ')';
    }
}

