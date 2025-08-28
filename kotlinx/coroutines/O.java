package kotlinx.coroutines;

import U7.l;

public final class o implements p {
    public final l b;

    public o(l l0) {
        super();
        this.b = l0;
    }

    @Override  // kotlinx.coroutines.p
    public void invoke(Throwable throwable0) {
        this.b.invoke(throwable0);
    }

    @Override
    public String toString() {
        return "CancelHandler.UserSupplied[" + Y.getClassSimpleName(this.b) + '@' + Y.getHexAddress(this) + ']';
    }
}

