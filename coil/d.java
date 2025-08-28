package coil;

import android.graphics.Bitmap;
import coil.decode.f;
import coil.decode.j;
import coil.fetch.n;
import coil.request.e;
import coil.request.l;
import coil.request.p;
import coil.request.w;
import l2.g;

public final class d implements h {
    @Override  // coil.h
    public void decodeEnd(l l0, j j0, p p0, f f0) {
        h.super.decodeEnd(l0, j0, p0, f0);
    }

    @Override  // coil.h
    public void decodeStart(l l0, j j0, p p0) {
        h.super.decodeStart(l0, j0, p0);
    }

    @Override  // coil.h
    public void fetchEnd(l l0, n n0, p p0, coil.fetch.l l1) {
        h.super.fetchEnd(l0, n0, p0, l1);
    }

    @Override  // coil.h
    public void fetchStart(l l0, n n0, p p0) {
        h.super.fetchStart(l0, n0, p0);
    }

    @Override  // coil.h
    public void keyEnd(l l0, String s) {
        h.super.keyEnd(l0, s);
    }

    @Override  // coil.h
    public void keyStart(l l0, Object object0) {
        h.super.keyStart(l0, object0);
    }

    @Override  // coil.h
    public void mapEnd(l l0, Object object0) {
        h.super.mapEnd(l0, object0);
    }

    @Override  // coil.h
    public void mapStart(l l0, Object object0) {
        h.super.mapStart(l0, object0);
    }

    @Override  // coil.h
    public void onCancel(l l0) {
        h.super.onCancel(l0);
    }

    @Override  // coil.h
    public void onError(l l0, e e0) {
        h.super.onError(l0, e0);
    }

    @Override  // coil.h
    public void onStart(l l0) {
        h.super.onStart(l0);
    }

    @Override  // coil.h
    public void onSuccess(l l0, w w0) {
        h.super.onSuccess(l0, w0);
    }

    @Override  // coil.h
    public void resolveSizeEnd(l l0, coil.size.j j0) {
        h.super.resolveSizeEnd(l0, j0);
    }

    @Override  // coil.h
    public void resolveSizeStart(l l0) {
        h.super.resolveSizeStart(l0);
    }

    @Override  // coil.h
    public void transformEnd(l l0, Bitmap bitmap0) {
        h.super.transformEnd(l0, bitmap0);
    }

    @Override  // coil.h
    public void transformStart(l l0, Bitmap bitmap0) {
        h.super.transformStart(l0, bitmap0);
    }

    @Override  // coil.h
    public void transitionEnd(l l0, g g0) {
        h.super.transitionEnd(l0, g0);
    }

    @Override  // coil.h
    public void transitionStart(l l0, g g0) {
        h.super.transitionStart(l0, g0);
    }
}

