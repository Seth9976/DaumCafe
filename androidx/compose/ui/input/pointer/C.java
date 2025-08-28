package androidx.compose.ui.input.pointer;

import O.l;
import O.r;
import U7.p;
import androidx.compose.ui.platform.F1;
import g0.e;
import g0.o;
import kotlin.coroutines.d;

public interface c extends e {
    static long access$getExtendedTouchPadding-NH-jbRc$jd(c c0) {
        return c0.super.getExtendedTouchPadding-NH-jbRc();
    }

    static int access$roundToPx--R2X_6o$jd(c c0, long v) {
        return c0.super.roundToPx--R2X_6o(v);
    }

    static int access$roundToPx-0680j_4$jd(c c0, float f) {
        return c0.super.roundToPx-0680j_4(f);
    }

    static float access$toDp-GaN1DYA$jd(c c0, long v) {
        return c0.super.toDp-GaN1DYA(v);
    }

    static float access$toDp-u2uoSUM$jd(c c0, float f) {
        return c0.super.toDp-u2uoSUM(f);
    }

    static float access$toDp-u2uoSUM$jd(c c0, int v) {
        return c0.super.toDp-u2uoSUM(v);
    }

    static long access$toDpSize-k-rfVVM$jd(c c0, long v) {
        return c0.super.toDpSize-k-rfVVM(v);
    }

    static float access$toPx--R2X_6o$jd(c c0, long v) {
        return c0.super.toPx--R2X_6o(v);
    }

    static float access$toPx-0680j_4$jd(c c0, float f) {
        return c0.super.toPx-0680j_4(f);
    }

    static l access$toRect$jd(c c0, o o0) {
        return c0.super.toRect(o0);
    }

    static long access$toSize-XkaWNTQ$jd(c c0, long v) {
        return c0.super.toSize-XkaWNTQ(v);
    }

    static long access$toSp-0xMU5do$jd(c c0, float f) {
        return c0.super.toSp-0xMU5do(f);
    }

    static long access$toSp-kPz2Gy4$jd(c c0, float f) {
        return c0.super.toSp-kPz2Gy4(f);
    }

    static long access$toSp-kPz2Gy4$jd(c c0, int v) {
        return c0.super.toSp-kPz2Gy4(v);
    }

    static Object access$withTimeout$jd(c c0, long v, p p0, d d0) {
        return c0.super.withTimeout(v, p0, d0);
    }

    static Object access$withTimeoutOrNull$jd(c c0, long v, p p0, d d0) {
        return c0.super.withTimeoutOrNull(v, p0, d0);
    }

    Object awaitPointerEvent(PointerEventPass arg1, d arg2);

    static Object awaitPointerEvent$default(c c0, PointerEventPass pointerEventPass0, d d0, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: awaitPointerEvent");
        }
        if((v & 1) != 0) {
            pointerEventPass0 = PointerEventPass.Main;
        }
        return ((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c0).awaitPointerEvent(pointerEventPass0, d0);
    }

    m getCurrentEvent();

    @Override  // g0.e
    float getDensity();

    default long getExtendedTouchPadding-NH-jbRc() {
        return r.Companion.getZero-NH-jbRc();
    }

    @Override  // g0.e
    float getFontScale();

    long getSize-YbymL2g();

    F1 getViewConfiguration();

    @Override  // g0.e
    default int roundToPx--R2X_6o(long v) {
        return e.super.roundToPx--R2X_6o(v);
    }

    @Override  // g0.e
    default int roundToPx-0680j_4(float f) {
        return e.super.roundToPx-0680j_4(f);
    }

    @Override  // g0.e
    default float toDp-GaN1DYA(long v) {
        return super.toDp-GaN1DYA(v);
    }

    @Override  // g0.e
    default float toDp-u2uoSUM(float f) {
        return e.super.toDp-u2uoSUM(f);
    }

    @Override  // g0.e
    default float toDp-u2uoSUM(int v) {
        return e.super.toDp-u2uoSUM(v);
    }

    @Override  // g0.e
    default long toDpSize-k-rfVVM(long v) {
        return e.super.toDpSize-k-rfVVM(v);
    }

    @Override  // g0.e
    default float toPx--R2X_6o(long v) {
        return e.super.toPx--R2X_6o(v);
    }

    @Override  // g0.e
    default float toPx-0680j_4(float f) {
        return e.super.toPx-0680j_4(f);
    }

    @Override  // g0.e
    default l toRect(o o0) {
        return e.super.toRect(o0);
    }

    @Override  // g0.e
    default long toSize-XkaWNTQ(long v) {
        return e.super.toSize-XkaWNTQ(v);
    }

    @Override  // g0.e
    default long toSp-0xMU5do(float f) {
        return super.toSp-0xMU5do(f);
    }

    @Override  // g0.e
    default long toSp-kPz2Gy4(float f) {
        return e.super.toSp-kPz2Gy4(f);
    }

    @Override  // g0.e
    default long toSp-kPz2Gy4(int v) {
        return e.super.toSp-kPz2Gy4(v);
    }

    default Object withTimeout(long v, p p0, d d0) {
        return c.withTimeout$suspendImpl(this, v, p0, d0);
    }

    static Object withTimeout$suspendImpl(c c0, long v, p p0, d d0) {
        return p0.invoke(c0, d0);
    }

    default Object withTimeoutOrNull(long v, p p0, d d0) {
        return c.withTimeoutOrNull$suspendImpl(this, v, p0, d0);
    }

    static Object withTimeoutOrNull$suspendImpl(c c0, long v, p p0, d d0) {
        return p0.invoke(c0, d0);
    }
}

