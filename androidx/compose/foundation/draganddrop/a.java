package androidx.compose.foundation.draganddrop;

import O.l;
import U7.p;
import androidx.compose.ui.draganddrop.DragAndDropNode;
import androidx.compose.ui.draganddrop.d;
import androidx.compose.ui.draganddrop.h;
import androidx.compose.ui.input.pointer.H;
import androidx.compose.ui.platform.F1;
import g0.B;
import g0.o;

public final class a implements b, H {
    public final H b;
    public final d c;
    public final DragAndDropSourceNode d;

    public a(H h0, d d0, DragAndDropSourceNode dragAndDropSourceNode0) {
        super();
        this.c = d0;
        this.d = dragAndDropSourceNode0;
        this.b = h0;
    }

    @Override  // androidx.compose.foundation.draganddrop.b, androidx.compose.ui.input.pointer.H
    public Object awaitPointerEventScope(p p0, kotlin.coroutines.d d0) {
        return this.b.awaitPointerEventScope(p0, d0);
    }

    @Override  // androidx.compose.foundation.draganddrop.b, androidx.compose.ui.input.pointer.H
    public float getDensity() {
        return this.b.getDensity();
    }

    @Override  // androidx.compose.foundation.draganddrop.b, androidx.compose.ui.input.pointer.H
    public long getExtendedTouchPadding-NH-jbRc() {
        return this.b.getExtendedTouchPadding-NH-jbRc();
    }

    @Override  // androidx.compose.foundation.draganddrop.b, androidx.compose.ui.input.pointer.H
    public float getFontScale() {
        return this.b.getFontScale();
    }

    @Override  // androidx.compose.foundation.draganddrop.b, androidx.compose.ui.input.pointer.H
    public boolean getInterceptOutOfBoundsChildEvents() {
        return this.b.getInterceptOutOfBoundsChildEvents();
    }

    @Override  // androidx.compose.foundation.draganddrop.b, androidx.compose.ui.input.pointer.H
    public long getSize-YbymL2g() {
        return this.b.getSize-YbymL2g();
    }

    @Override  // androidx.compose.foundation.draganddrop.b, androidx.compose.ui.input.pointer.H
    public F1 getViewConfiguration() {
        return this.b.getViewConfiguration();
    }

    @Override  // androidx.compose.foundation.draganddrop.b, androidx.compose.ui.input.pointer.H
    public int roundToPx--R2X_6o(long v) {
        return this.b.roundToPx--R2X_6o(v);
    }

    @Override  // androidx.compose.foundation.draganddrop.b, androidx.compose.ui.input.pointer.H
    public int roundToPx-0680j_4(float f) {
        return this.b.roundToPx-0680j_4(f);
    }

    @Override  // androidx.compose.foundation.draganddrop.b, androidx.compose.ui.input.pointer.H
    public void setInterceptOutOfBoundsChildEvents(boolean z) {
        this.b.setInterceptOutOfBoundsChildEvents(z);
    }

    @Override  // androidx.compose.foundation.draganddrop.b
    public void startTransfer(h h0) {
        long v = B.toSize-ozmzZPI(this.getSize-YbymL2g());
        ((DragAndDropNode)this.c).drag-12SF9DM(h0, v, this.d.getDrawDragDecoration());
    }

    @Override  // androidx.compose.foundation.draganddrop.b, androidx.compose.ui.input.pointer.H
    public float toDp-GaN1DYA(long v) {
        return this.b.toDp-GaN1DYA(v);
    }

    @Override  // androidx.compose.foundation.draganddrop.b, androidx.compose.ui.input.pointer.H
    public float toDp-u2uoSUM(float f) {
        return this.b.toDp-u2uoSUM(f);
    }

    @Override  // androidx.compose.foundation.draganddrop.b, androidx.compose.ui.input.pointer.H
    public float toDp-u2uoSUM(int v) {
        return this.b.toDp-u2uoSUM(v);
    }

    @Override  // androidx.compose.foundation.draganddrop.b, androidx.compose.ui.input.pointer.H
    public long toDpSize-k-rfVVM(long v) {
        return this.b.toDpSize-k-rfVVM(v);
    }

    @Override  // androidx.compose.foundation.draganddrop.b, androidx.compose.ui.input.pointer.H
    public float toPx--R2X_6o(long v) {
        return this.b.toPx--R2X_6o(v);
    }

    @Override  // androidx.compose.foundation.draganddrop.b, androidx.compose.ui.input.pointer.H
    public float toPx-0680j_4(float f) {
        return this.b.toPx-0680j_4(f);
    }

    @Override  // androidx.compose.foundation.draganddrop.b, androidx.compose.ui.input.pointer.H
    public l toRect(o o0) {
        return this.b.toRect(o0);
    }

    @Override  // androidx.compose.foundation.draganddrop.b, androidx.compose.ui.input.pointer.H
    public long toSize-XkaWNTQ(long v) {
        return this.b.toSize-XkaWNTQ(v);
    }

    @Override  // androidx.compose.foundation.draganddrop.b, androidx.compose.ui.input.pointer.H
    public long toSp-0xMU5do(float f) {
        return this.b.toSp-0xMU5do(f);
    }

    @Override  // androidx.compose.foundation.draganddrop.b, androidx.compose.ui.input.pointer.H
    public long toSp-kPz2Gy4(float f) {
        return this.b.toSp-kPz2Gy4(f);
    }

    @Override  // androidx.compose.foundation.draganddrop.b, androidx.compose.ui.input.pointer.H
    public long toSp-kPz2Gy4(int v) {
        return this.b.toSp-kPz2Gy4(v);
    }
}

