package androidx.compose.runtime;

import U7.p;
import kotlin.coroutines.m;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.Q0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.l;

public final class p0 implements p1 {
    public static final int $stable = 8;
    public final p b;
    public final V c;
    public N0 d;

    public p0(m m0, p p0) {
        super();
        this.b = p0;
        this.c = W.CoroutineScope(m0);
    }

    @Override  // androidx.compose.runtime.p1
    public void onAbandoned() {
        N0 n00 = this.d;
        if(n00 != null) {
            n00.cancel(new LeftCompositionCancellationException());
        }
        this.d = null;
    }

    @Override  // androidx.compose.runtime.p1
    public void onForgotten() {
        N0 n00 = this.d;
        if(n00 != null) {
            n00.cancel(new LeftCompositionCancellationException());
        }
        this.d = null;
    }

    @Override  // androidx.compose.runtime.p1
    public void onRemembered() {
        N0 n00 = this.d;
        if(n00 != null) {
            Q0.cancel$default(n00, "Old job was still running!", null, 2, null);
        }
        this.d = l.launch$default(this.c, null, null, this.b, 3, null);
    }
}

