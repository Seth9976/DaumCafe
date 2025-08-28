package kotlinx.coroutines;

import java.util.concurrent.CancellationException;

public abstract class y0 {
    public static final CancellationException CancellationException(String s, Throwable throwable0) {
        CancellationException cancellationException0 = new CancellationException(s);
        cancellationException0.initCause(throwable0);
        return cancellationException0;
    }
}

