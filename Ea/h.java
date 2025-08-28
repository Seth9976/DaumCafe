package ea;

import android.graphics.Matrix;

public final class h extends i {
    public h(int v) {
        super(v);
    }

    @Override  // ea.i
    public final Object a() {
        return new Matrix();
    }

    @Override  // ea.i
    public final Object b(Object object0) {
        ((Matrix)object0).reset();
        return (Matrix)object0;
    }
}

