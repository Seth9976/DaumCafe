package androidx.compose.ui.semantics;

import U7.l;
import androidx.compose.ui.u;
import androidx.compose.ui.w;

public interface p extends u {
    static boolean access$all$jd(p p0, l l0) {
        return p0.super.all(l0);
    }

    static boolean access$any$jd(p p0, l l0) {
        return p0.super.any(l0);
    }

    static Object access$foldIn$jd(p p0, Object object0, U7.p p1) {
        return p0.super.foldIn(object0, p1);
    }

    static Object access$foldOut$jd(p p0, Object object0, U7.p p1) {
        return p0.super.foldOut(object0, p1);
    }

    static int access$getId$jd(p p0) {
        return p0.super.getId();
    }

    static w access$then$jd(p p0, w w0) {
        return p0.super.then(w0);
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
    default Object foldIn(Object object0, U7.p p0) {
        return u.super.foldIn(object0, p0);
    }

    @Override  // androidx.compose.ui.u
    default Object foldOut(Object object0, U7.p p0) {
        return u.super.foldOut(object0, p0);
    }

    default int getId() {
        return -1;
    }

    o getSemanticsConfiguration();

    @Override  // androidx.compose.ui.u
    default w then(w w0) {
        return super.then(w0);
    }
}

