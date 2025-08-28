package kotlinx.coroutines.reactive;

import G8.a;
import kotlin.coroutines.d;
import kotlin.coroutines.m;

public final class e implements d {
    public final m b;
    public final f c;

    public e(m m0, f f0) {
        this.b = m0;
        this.c = f0;
        super();
    }

    @Override  // kotlin.coroutines.d
    public m getContext() {
        return this.b;
    }

    @Override  // kotlin.coroutines.d
    public void resumeWith(Object object0) {
        a.startCoroutineCancellable(new FlowSubscription.createInitialContinuation.1.1(this.c), this.c);
    }
}

