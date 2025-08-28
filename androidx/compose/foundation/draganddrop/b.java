package androidx.compose.foundation.draganddrop;

import O.l;
import U7.p;
import androidx.compose.ui.draganddrop.h;
import androidx.compose.ui.input.pointer.H;
import androidx.compose.ui.platform.F1;
import g0.o;
import kotlin.coroutines.d;

public interface b extends H {
    @Override  // androidx.compose.ui.input.pointer.H
    Object awaitPointerEventScope(p arg1, d arg2);

    @Override  // androidx.compose.ui.input.pointer.H
    float getDensity();

    @Override  // androidx.compose.ui.input.pointer.H
    default long getExtendedTouchPadding-NH-jbRc() {
        return H.super.getExtendedTouchPadding-NH-jbRc();
    }

    @Override  // androidx.compose.ui.input.pointer.H
    float getFontScale();

    @Override  // androidx.compose.ui.input.pointer.H
    default boolean getInterceptOutOfBoundsChildEvents() {
        return H.super.getInterceptOutOfBoundsChildEvents();
    }

    @Override  // androidx.compose.ui.input.pointer.H
    long getSize-YbymL2g();

    @Override  // androidx.compose.ui.input.pointer.H
    F1 getViewConfiguration();

    @Override  // androidx.compose.ui.input.pointer.H
    default int roundToPx--R2X_6o(long v) {
        return super.roundToPx--R2X_6o(v);
    }

    @Override  // androidx.compose.ui.input.pointer.H
    default int roundToPx-0680j_4(float f) {
        return super.roundToPx-0680j_4(f);
    }

    @Override  // androidx.compose.ui.input.pointer.H
    default void setInterceptOutOfBoundsChildEvents(boolean z) {
        H.super.setInterceptOutOfBoundsChildEvents(z);
    }

    void startTransfer(h arg1);

    @Override  // androidx.compose.ui.input.pointer.H
    default float toDp-GaN1DYA(long v) {
        return super.toDp-GaN1DYA(v);
    }

    @Override  // androidx.compose.ui.input.pointer.H
    default float toDp-u2uoSUM(float f) {
        return super.toDp-u2uoSUM(f);
    }

    @Override  // androidx.compose.ui.input.pointer.H
    default float toDp-u2uoSUM(int v) {
        return super.toDp-u2uoSUM(v);
    }

    @Override  // androidx.compose.ui.input.pointer.H
    default long toDpSize-k-rfVVM(long v) {
        return super.toDpSize-k-rfVVM(v);
    }

    @Override  // androidx.compose.ui.input.pointer.H
    default float toPx--R2X_6o(long v) {
        return super.toPx--R2X_6o(v);
    }

    @Override  // androidx.compose.ui.input.pointer.H
    default float toPx-0680j_4(float f) {
        return super.toPx-0680j_4(f);
    }

    @Override  // androidx.compose.ui.input.pointer.H
    default l toRect(o o0) {
        return super.toRect(o0);
    }

    @Override  // androidx.compose.ui.input.pointer.H
    default long toSize-XkaWNTQ(long v) {
        return super.toSize-XkaWNTQ(v);
    }

    @Override  // androidx.compose.ui.input.pointer.H
    default long toSp-0xMU5do(float f) {
        return super.toSp-0xMU5do(f);
    }

    @Override  // androidx.compose.ui.input.pointer.H
    default long toSp-kPz2Gy4(float f) {
        return super.toSp-kPz2Gy4(f);
    }

    @Override  // androidx.compose.ui.input.pointer.H
    default long toSp-kPz2Gy4(int v) {
        return super.toSp-kPz2Gy4(v);
    }
}

