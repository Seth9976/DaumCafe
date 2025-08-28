package androidx.compose.ui;

import U7.l;
import U7.p;

public interface u extends w {
    static boolean access$all$jd(u u0, l l0) {
        return u0.super.all(l0);
    }

    static boolean access$any$jd(u u0, l l0) {
        return u0.super.any(l0);
    }

    static Object access$foldIn$jd(u u0, Object object0, p p0) {
        return u0.super.foldIn(object0, p0);
    }

    static Object access$foldOut$jd(u u0, Object object0, p p0) {
        return u0.super.foldOut(object0, p0);
    }

    static w access$then$jd(u u0, w w0) {
        return u0.super.then(w0);
    }

    @Override  // androidx.compose.ui.w
    default boolean all(l l0) {
        return ((Boolean)l0.invoke(this)).booleanValue();
    }

    @Override  // androidx.compose.ui.w
    default boolean any(l l0) {
        return ((Boolean)l0.invoke(this)).booleanValue();
    }

    @Override  // androidx.compose.ui.w
    default Object foldIn(Object object0, p p0) {
        return p0.invoke(object0, this);
    }

    @Override  // androidx.compose.ui.w
    default Object foldOut(Object object0, p p0) {
        return p0.invoke(this, object0);
    }

    @Override  // androidx.compose.ui.w
    default w then(w w0) {
        return w.super.then(w0);
    }
}

