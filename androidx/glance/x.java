package androidx.glance;

import U7.l;
import U7.p;

public interface x extends y {
    static boolean access$all$jd(x x0, l l0) {
        return x0.super.all(l0);
    }

    static boolean access$any$jd(x x0, l l0) {
        return x0.super.any(l0);
    }

    static Object access$foldIn$jd(x x0, Object object0, p p0) {
        return x0.super.foldIn(object0, p0);
    }

    static Object access$foldOut$jd(x x0, Object object0, p p0) {
        return x0.super.foldOut(object0, p0);
    }

    static y access$then$jd(x x0, y y0) {
        return x0.super.then(y0);
    }

    @Override  // androidx.glance.y
    default boolean all(l l0) {
        return ((Boolean)l0.invoke(this)).booleanValue();
    }

    @Override  // androidx.glance.y
    default boolean any(l l0) {
        return ((Boolean)l0.invoke(this)).booleanValue();
    }

    @Override  // androidx.glance.y
    default Object foldIn(Object object0, p p0) {
        return p0.invoke(object0, this);
    }

    @Override  // androidx.glance.y
    default Object foldOut(Object object0, p p0) {
        return p0.invoke(this, object0);
    }

    @Override  // androidx.glance.y
    default y then(y y0) {
        return y.super.then(y0);
    }
}

