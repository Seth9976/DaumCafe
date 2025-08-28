package coil;

import android.graphics.Bitmap;
import coil.decode.f;
import coil.decode.j;
import coil.fetch.n;
import coil.request.k;
import coil.request.l;
import coil.request.p;
import coil.request.w;
import l2.g;

public interface h extends k {
    public static final e Companion;
    public static final h NONE;

    static {
        h.Companion = e.a;
        h.NONE = new d();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    static void access$decodeEnd$jd(h h0, l l0, j j0, p p0, f f0) {
        h0.super.decodeEnd(l0, j0, p0, f0);
    }

    static void access$decodeStart$jd(h h0, l l0, j j0, p p0) {
        h0.super.decodeStart(l0, j0, p0);
    }

    static void access$fetchEnd$jd(h h0, l l0, n n0, p p0, coil.fetch.l l1) {
        h0.super.fetchEnd(l0, n0, p0, l1);
    }

    static void access$fetchStart$jd(h h0, l l0, n n0, p p0) {
        h0.super.fetchStart(l0, n0, p0);
    }

    static void access$keyEnd$jd(h h0, l l0, String s) {
        h0.super.keyEnd(l0, s);
    }

    static void access$keyStart$jd(h h0, l l0, Object object0) {
        h0.super.keyStart(l0, object0);
    }

    static void access$mapEnd$jd(h h0, l l0, Object object0) {
        h0.super.mapEnd(l0, object0);
    }

    static void access$mapStart$jd(h h0, l l0, Object object0) {
        h0.super.mapStart(l0, object0);
    }

    static void access$onCancel$jd(h h0, l l0) {
        h0.super.onCancel(l0);
    }

    static void access$onError$jd(h h0, l l0, coil.request.e e0) {
        h0.super.onError(l0, e0);
    }

    static void access$onStart$jd(h h0, l l0) {
        h0.super.onStart(l0);
    }

    static void access$onSuccess$jd(h h0, l l0, w w0) {
        h0.super.onSuccess(l0, w0);
    }

    static void access$resolveSizeEnd$jd(h h0, l l0, coil.size.j j0) {
        h0.super.resolveSizeEnd(l0, j0);
    }

    static void access$resolveSizeStart$jd(h h0, l l0) {
        h0.super.resolveSizeStart(l0);
    }

    static void access$transformEnd$jd(h h0, l l0, Bitmap bitmap0) {
        h0.super.transformEnd(l0, bitmap0);
    }

    static void access$transformStart$jd(h h0, l l0, Bitmap bitmap0) {
        h0.super.transformStart(l0, bitmap0);
    }

    static void access$transitionEnd$jd(h h0, l l0, g g0) {
        h0.super.transitionEnd(l0, g0);
    }

    static void access$transitionStart$jd(h h0, l l0, g g0) {
        h0.super.transitionStart(l0, g0);
    }

    default void decodeEnd(l l0, j j0, p p0, f f0) {
    }

    default void decodeStart(l l0, j j0, p p0) {
    }

    default void fetchEnd(l l0, n n0, p p0, coil.fetch.l l1) {
    }

    default void fetchStart(l l0, n n0, p p0) {
    }

    default void keyEnd(l l0, String s) {
    }

    default void keyStart(l l0, Object object0) {
    }

    default void mapEnd(l l0, Object object0) {
    }

    default void mapStart(l l0, Object object0) {
    }

    @Override  // coil.request.k
    default void onCancel(l l0) {
    }

    @Override  // coil.request.k
    default void onError(l l0, coil.request.e e0) {
    }

    @Override  // coil.request.k
    default void onStart(l l0) {
    }

    @Override  // coil.request.k
    default void onSuccess(l l0, w w0) {
    }

    default void resolveSizeEnd(l l0, coil.size.j j0) {
    }

    default void resolveSizeStart(l l0) {
    }

    default void transformEnd(l l0, Bitmap bitmap0) {
    }

    default void transformStart(l l0, Bitmap bitmap0) {
    }

    default void transitionEnd(l l0, g g0) {
    }

    default void transitionStart(l l0, g g0) {
    }
}

