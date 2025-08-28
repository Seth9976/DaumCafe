package I;

import U7.l;

public final class v {
    public static final int $stable = 8;
    public w a;
    public final int b;

    public v(w w0, int v) {
        super();
        this.a = w0;
        this.b = v;
    }

    public final w getNode() {
        return this.a;
    }

    public final int getSizeDelta() {
        return this.b;
    }

    public final v replaceNode(l l0) {
        this.setNode(((w)l0.invoke(this.getNode())));
        return this;
    }

    public final void setNode(w w0) {
        this.a = w0;
    }
}

