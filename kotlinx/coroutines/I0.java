package kotlinx.coroutines;

import java.util.concurrent.Executor;
import kotlin.coroutines.EmptyCoroutineContext;

public final class i0 implements Executor {
    public final L dispatcher;

    public i0(L l0) {
        super();
        this.dispatcher = l0;
    }

    @Override
    public void execute(Runnable runnable0) {
        EmptyCoroutineContext emptyCoroutineContext0 = EmptyCoroutineContext.INSTANCE;
        if(this.dispatcher.isDispatchNeeded(emptyCoroutineContext0)) {
            this.dispatcher.dispatch(emptyCoroutineContext0, runnable0);
            return;
        }
        runnable0.run();
    }

    @Override
    public String toString() {
        return this.dispatcher.toString();
    }
}

