package kotlinx.collections.immutable.implementations.immutableMap;

import U7.l;
import kotlin.jvm.internal.A;

public final class t {
    public u a;
    public final int b;

    public t(u u0, int v) {
        A.checkNotNullParameter(u0, "node");
        super();
        this.a = u0;
        this.b = v;
    }

    public final u getNode() {
        return this.a;
    }

    public final int getSizeDelta() {
        return this.b;
    }

    public final t replaceNode(l l0) {
        A.checkNotNullParameter(l0, "operation");
        this.setNode(((u)l0.invoke(this.getNode())));
        return this;
    }

    public final void setNode(u u0) {
        A.checkNotNullParameter(u0, "<set-?>");
        this.a = u0;
    }
}

