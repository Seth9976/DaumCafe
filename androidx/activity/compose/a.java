package androidx.activity.compose;

import androidx.activity.result.f;
import kotlin.L;
import s0.r;

public final class a {
    public static final int $stable = 8;
    public f a;

    public a() {
        super();
    }

    public final f getLauncher() {
        return this.a;
    }

    public final void launch(Object object0, r r0) {
        L l0;
        f f0 = this.a;
        if(f0 == null) {
            l0 = null;
        }
        else {
            f0.launch(object0, r0);
            l0 = L.INSTANCE;
        }
        if(l0 == null) {
            throw new IllegalStateException("Launcher has not been initialized");
        }
    }

    public final void setLauncher(f f0) {
        this.a = f0;
    }

    public final void unregister() {
        L l0;
        f f0 = this.a;
        if(f0 == null) {
            l0 = null;
        }
        else {
            f0.unregister();
            l0 = L.INSTANCE;
        }
        if(l0 == null) {
            throw new IllegalStateException("Launcher has not been initialized");
        }
    }
}

