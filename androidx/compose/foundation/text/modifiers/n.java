package androidx.compose.foundation.text.modifiers;

import androidx.compose.ui.graphics.U0;
import androidx.compose.ui.layout.N;
import androidx.compose.ui.text.a0;
import androidx.compose.ui.text.style.Q;

public final class n {
    public static final int $stable;
    public static final m Companion;
    public final N a;
    public final a0 b;
    public static final n c;

    static {
        n.Companion = new m(null);
        n.$stable = 8;
        n.c = new n(null, null);
    }

    public n(N n0, a0 a00) {
        super();
        this.a = n0;
        this.b = a00;
    }

    public static final n access$getEmpty$cp() {
        return n.c;
    }

    public final n copy(N n0, a0 a00) {
        return new n(n0, a00);
    }

    public static n copy$default(n n0, N n1, a0 a00, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if((v & 1) != 0) {
            n1 = n0.a;
        }
        if((v & 2) != 0) {
            a00 = n0.b;
        }
        return n0.copy(n1, a00);
    }

    public final N getLayoutCoordinates() {
        return this.a;
    }

    public U0 getPathForRange(int v, int v1) {
        return this.b == null ? null : this.b.getPathForRange(v, v1);
    }

    // 去混淆评级： 低(20)
    public boolean getShouldClip() {
        return this.b != null && !Q.equals-impl0(this.b.getLayoutInput().getOverflow-gIe3tQ8(), Q.Companion.getVisible-gIe3tQ8()) && this.b.getHasVisualOverflow();
    }

    public final a0 getTextLayoutResult() {
        return this.b;
    }
}

