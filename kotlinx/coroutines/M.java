package kotlinx.coroutines;

import java.util.concurrent.Future;

public final class m implements p {
    public final Future b;

    public m(Future future0) {
        super();
        this.b = future0;
    }

    @Override  // kotlinx.coroutines.p
    public void invoke(Throwable throwable0) {
        if(throwable0 != null) {
            this.b.cancel(false);
        }
    }

    @Override
    public String toString() {
        return "CancelFutureOnCancel[" + this.b + ']';
    }
}

