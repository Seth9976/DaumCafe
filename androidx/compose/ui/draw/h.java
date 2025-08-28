package androidx.compose.ui.draw;

import U7.l;
import U7.p;
import androidx.compose.ui.graphics.drawscope.f;
import androidx.compose.ui.u;
import androidx.compose.ui.w;

public interface h extends u {
    static boolean access$all$jd(h h0, l l0) {
        return h0.super.all(l0);
    }

    static boolean access$any$jd(h h0, l l0) {
        return h0.super.any(l0);
    }

    static Object access$foldIn$jd(h h0, Object object0, p p0) {
        return h0.super.foldIn(object0, p0);
    }

    static Object access$foldOut$jd(h h0, Object object0, p p0) {
        return h0.super.foldOut(object0, p0);
    }

    static w access$then$jd(h h0, w w0) {
        return h0.super.then(w0);
    }

    @Override  // androidx.compose.ui.u
    default boolean all(l l0) {
        return u.super.all(l0);
    }

    @Override  // androidx.compose.ui.u
    default boolean any(l l0) {
        return u.super.any(l0);
    }

    void draw(f arg1);

    @Override  // androidx.compose.ui.u
    default Object foldIn(Object object0, p p0) {
        return u.super.foldIn(object0, p0);
    }

    @Override  // androidx.compose.ui.u
    default Object foldOut(Object object0, p p0) {
        return u.super.foldOut(object0, p0);
    }

    @Override  // androidx.compose.ui.u
    default w then(w w0) {
        return super.then(w0);
    }
}

