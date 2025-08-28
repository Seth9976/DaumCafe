package androidx.compose.foundation.lazy.layout;

import androidx.compose.ui.layout.o;
import kotlin.jvm.internal.Ref.ObjectRef;

public final class q implements o {
    public final r a;
    public final Ref.ObjectRef b;
    public final int c;

    public q(r r0, Ref.ObjectRef ref$ObjectRef0, int v) {
        super();
        this.a = r0;
        this.b = ref$ObjectRef0;
        this.c = v;
    }

    @Override  // androidx.compose.ui.layout.o
    public boolean getHasMoreContent() {
        return r.access$hasMoreContent-FR3nfPY(this.a, ((l)this.b.element), this.c);
    }
}

