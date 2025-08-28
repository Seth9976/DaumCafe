package androidx.compose.ui.modifier;

import U7.l;
import U7.p;
import androidx.compose.ui.u;
import androidx.compose.ui.w;

public interface i extends u {
    static boolean access$all$jd(i i0, l l0) {
        return i0.super.all(l0);
    }

    static boolean access$any$jd(i i0, l l0) {
        return i0.super.any(l0);
    }

    static Object access$foldIn$jd(i i0, Object object0, p p0) {
        return i0.super.foldIn(object0, p0);
    }

    static Object access$foldOut$jd(i i0, Object object0, p p0) {
        return i0.super.foldOut(object0, p0);
    }

    static w access$then$jd(i i0, w w0) {
        return i0.super.then(w0);
    }

    @Override  // androidx.compose.ui.u
    default boolean all(l l0) {
        return u.super.all(l0);
    }

    @Override  // androidx.compose.ui.u
    default boolean any(l l0) {
        return u.super.any(l0);
    }

    @Override  // androidx.compose.ui.u
    default Object foldIn(Object object0, p p0) {
        return u.super.foldIn(object0, p0);
    }

    @Override  // androidx.compose.ui.u
    default Object foldOut(Object object0, p p0) {
        return u.super.foldOut(object0, p0);
    }

    androidx.compose.ui.modifier.l getKey();

    Object getValue();

    @Override  // androidx.compose.ui.u
    default w then(w w0) {
        return super.then(w0);
    }
}

