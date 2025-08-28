package androidx.compose.ui.semantics;

import U7.l;
import androidx.compose.ui.node.f1;
import androidx.compose.ui.v;
import kotlin.jvm.internal.Lambda;

public final class r extends v implements f1 {
    public final Lambda o;

    public r(l l0) {
        this.o = (Lambda)l0;
        super();
    }

    @Override  // androidx.compose.ui.node.f1
    public void applySemantics(w w0) {
        ((l)this.o).invoke(w0);
    }

    @Override  // androidx.compose.ui.node.f1
    public boolean getShouldClearDescendantSemantics() {
        return f1.super.getShouldClearDescendantSemantics();
    }

    @Override  // androidx.compose.ui.node.f1
    public boolean getShouldMergeDescendantSemantics() {
        return f1.super.getShouldMergeDescendantSemantics();
    }
}

