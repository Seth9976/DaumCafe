package androidx.compose.ui.scrollcapture;

import androidx.compose.ui.layout.N;
import androidx.compose.ui.semantics.SemanticsNode;
import g0.x;

public final class f {
    public final SemanticsNode a;
    public final int b;
    public final x c;
    public final N d;

    public f(SemanticsNode semanticsNode0, int v, x x0, N n0) {
        super();
        this.a = semanticsNode0;
        this.b = v;
        this.c = x0;
        this.d = n0;
    }

    public final N getCoordinates() {
        return this.d;
    }

    public final int getDepth() {
        return this.b;
    }

    public final SemanticsNode getNode() {
        return this.a;
    }

    public final x getViewportBoundsInWindow() {
        return this.c;
    }

    @Override
    public String toString() {
        return "ScrollCaptureCandidate(node=" + this.a + ", depth=" + this.b + ", viewportBoundsInWindow=" + this.c + ", coordinates=" + this.d + ')';
    }
}

