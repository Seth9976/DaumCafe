package ea;

import android.graphics.RectF;

public final class k extends i {
    public k(int v) {
        super(v);
    }

    @Override  // ea.i
    public final Object a() {
        return new RectF();
    }

    @Override  // ea.i
    public final Object b(Object object0) {
        ((RectF)object0).setEmpty();
        return (RectF)object0;
    }
}

