package androidx.compose.ui.input.nestedscroll;

import O.i;
import g0.J;
import kotlin.coroutines.d;

public interface a {
    static Object access$onPostFling-RZ2iAVY$jd(a a0, long v, long v1, d d0) {
        return a0.super.onPostFling-RZ2iAVY(v, v1, d0);
    }

    static long access$onPostScroll-DzOQY0M$jd(a a0, long v, long v1, int v2) {
        return a0.super.onPostScroll-DzOQY0M(v, v1, v2);
    }

    static Object access$onPreFling-QWom1Mo$jd(a a0, long v, d d0) {
        return a0.super.onPreFling-QWom1Mo(v, d0);
    }

    static long access$onPreScroll-OzD1aCk$jd(a a0, long v, int v1) {
        return a0.super.onPreScroll-OzD1aCk(v, v1);
    }

    default Object onPostFling-RZ2iAVY(long v, long v1, d d0) {
        return a.onPostFling-RZ2iAVY$suspendImpl(this, v, v1, d0);
    }

    static Object onPostFling-RZ2iAVY$suspendImpl(a a0, long v, long v1, d d0) {
        return J.box-impl(J.Companion.getZero-9UxMQ8M());
    }

    default long onPostScroll-DzOQY0M(long v, long v1, int v2) {
        return i.Companion.getZero-F1C5BW0();
    }

    default Object onPreFling-QWom1Mo(long v, d d0) {
        return a.onPreFling-QWom1Mo$suspendImpl(this, v, d0);
    }

    static Object onPreFling-QWom1Mo$suspendImpl(a a0, long v, d d0) {
        return J.box-impl(J.Companion.getZero-9UxMQ8M());
    }

    default long onPreScroll-OzD1aCk(long v, int v1) {
        return i.Companion.getZero-F1C5BW0();
    }
}

