package androidx.compose.material3.internal;

import androidx.compose.foundation.MutatePriority;
import kotlinx.coroutines.L0;
import kotlinx.coroutines.N0;

public final class z {
    public final MutatePriority a;
    public final N0 b;

    public z(MutatePriority mutatePriority0, N0 n00) {
        super();
        this.a = mutatePriority0;
        this.b = n00;
    }

    public final boolean canInterrupt(z z0) {
        return this.a.compareTo(z0.a) >= 0;
    }

    public final void cancel() {
        L0.cancel$default(this.b, null, 1, null);
    }

    public final N0 getJob() {
        return this.b;
    }

    public final MutatePriority getPriority() {
        return this.a;
    }
}

