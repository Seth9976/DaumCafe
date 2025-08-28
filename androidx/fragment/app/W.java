package androidx.fragment.app;

import androidx.activity.result.f;
import j.b;
import java.util.concurrent.atomic.AtomicReference;
import s0.r;

public final class w extends f {
    public final AtomicReference a;
    public final b b;

    public w(AtomicReference atomicReference0, b b0) {
        this.a = atomicReference0;
        this.b = b0;
        super();
    }

    @Override  // androidx.activity.result.f
    public b getContract() {
        return this.b;
    }

    @Override  // androidx.activity.result.f
    public void launch(Object object0, r r0) {
        f f0 = (f)this.a.get();
        if(f0 == null) {
            throw new IllegalStateException("Operation cannot be started before fragment is in created state");
        }
        f0.launch(object0, r0);
    }

    @Override  // androidx.activity.result.f
    public void unregister() {
        f f0 = (f)this.a.getAndSet(null);
        if(f0 != null) {
            f0.unregister();
        }
    }
}

