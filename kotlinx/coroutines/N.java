package kotlinx.coroutines;

import java.util.concurrent.Future;

public final class n extends S0 {
    public final Future e;

    public n(Future future0) {
        super();
        this.e = future0;
    }

    @Override  // kotlinx.coroutines.S0
    public void invoke(Throwable throwable0) {
        if(throwable0 != null) {
            this.e.cancel(false);
        }
    }
}

