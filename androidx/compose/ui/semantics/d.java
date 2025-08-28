package androidx.compose.ui.semantics;

import U7.l;
import androidx.compose.ui.node.f1;
import androidx.compose.ui.v;

public final class d extends v implements f1 {
    public static final int $stable = 8;
    public boolean o;
    public boolean p;
    public l q;

    public d(boolean z, boolean z1, l l0) {
        super();
        this.o = z;
        this.p = z1;
        this.q = l0;
    }

    @Override  // androidx.compose.ui.node.f1
    public void applySemantics(w w0) {
        this.q.invoke(w0);
    }

    public final boolean getMergeDescendants() {
        return this.o;
    }

    public final l getProperties() {
        return this.q;
    }

    @Override  // androidx.compose.ui.node.f1
    public boolean getShouldClearDescendantSemantics() {
        return this.p;
    }

    @Override  // androidx.compose.ui.node.f1
    public boolean getShouldMergeDescendantSemantics() {
        return this.o;
    }

    public final boolean isClearingSemantics() {
        return this.p;
    }

    public final void setClearingSemantics(boolean z) {
        this.p = z;
    }

    public final void setMergeDescendants(boolean z) {
        this.o = z;
    }

    public final void setProperties(l l0) {
        this.q = l0;
    }
}

