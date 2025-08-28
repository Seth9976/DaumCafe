package w6;

import pe.b;
import v7.A;
import v7.H;

public abstract class a extends A {
    public a() {
        super();
    }

    public abstract void d(H arg1);

    public abstract Object getInitialValue();

    public final A skipInitialValue() {
        return new b(this);
    }

    @Override  // v7.A
    public final void subscribeActual(H h0) {
        this.d(h0);
        h0.onNext(this.getInitialValue());
    }
}

