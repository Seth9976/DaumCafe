package androidx.glance;

import U7.l;
import U7.p;

public final class w implements y {
    public static final w a;

    static {
        w.a = new w();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // androidx.glance.y
    public boolean all(l l0) {
        return true;
    }

    @Override  // androidx.glance.y
    public boolean any(l l0) {
        return false;
    }

    @Override  // androidx.glance.y
    public Object foldIn(Object object0, p p0) {
        return object0;
    }

    @Override  // androidx.glance.y
    public Object foldOut(Object object0, p p0) {
        return object0;
    }

    @Override  // androidx.glance.y
    public y then(y y0) {
        return y0;
    }

    @Override
    public String toString() {
        return "Modifier";
    }
}

