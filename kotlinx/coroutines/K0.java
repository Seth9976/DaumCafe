package kotlinx.coroutines;

import java.util.concurrent.Future;

public final class k0 implements l0 {
    public final Future b;

    public k0(Future future0) {
        super();
        this.b = future0;
    }

    @Override  // kotlinx.coroutines.l0
    public void dispose() {
        this.b.cancel(false);
    }

    @Override
    public String toString() {
        return "DisposableFutureHandle[" + this.b + ']';
    }
}

