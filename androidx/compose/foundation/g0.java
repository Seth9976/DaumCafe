package androidx.compose.foundation;

import kotlinx.coroutines.N0;

public final class g0 {
    public final MutatePriority a;
    public final N0 b;

    public g0(MutatePriority mutatePriority0, N0 n00) {
        super();
        this.a = mutatePriority0;
        this.b = n00;
    }

    public final boolean canInterrupt(g0 g00) {
        return this.a.compareTo(g00.a) >= 0;
    }

    public final void cancel() {
        MutationInterruptedException mutationInterruptedException0 = new MutationInterruptedException();
        this.b.cancel(mutationInterruptedException0);
    }

    public final N0 getJob() {
        return this.b;
    }

    public final MutatePriority getPriority() {
        return this.a;
    }
}

