package androidx.glance.layout;

import androidx.glance.y;
import f1.d;
import f1.f;
import f1.g;
import f1.h;

public abstract class v {
    public static final y fillMaxHeight(y y0) {
        return y0.then(new o(f.INSTANCE));
    }

    public static final y fillMaxSize(y y0) {
        return v.fillMaxHeight(v.fillMaxWidth(y0));
    }

    public static final y fillMaxWidth(y y0) {
        return y0.then(new w(f.INSTANCE));
    }

    public static final y height(y y0, int v) {
        return y0.then(new o(new g(v)));
    }

    public static final y height-3ABfNKs(y y0, float f) {
        return y0.then(new o(new d(f, null)));
    }

    public static final y size(y y0, int v) {
        return v.height(v.width(y0, v), v);
    }

    public static final y size(y y0, int v, int v1) {
        return v.height(v.width(y0, v), v1);
    }

    public static final y size-3ABfNKs(y y0, float f) {
        return v.height-3ABfNKs(v.width-3ABfNKs(y0, f), f);
    }

    public static final y size-VpY3zN4(y y0, float f, float f1) {
        return v.height-3ABfNKs(v.width-3ABfNKs(y0, f), f1);
    }

    public static final y width(y y0, int v) {
        return y0.then(new w(new g(v)));
    }

    public static final y width-3ABfNKs(y y0, float f) {
        return y0.then(new w(new d(f, null)));
    }

    public static final y wrapContentHeight(y y0) {
        return y0.then(new o(h.INSTANCE));
    }

    public static final y wrapContentSize(y y0) {
        return v.wrapContentWidth(v.wrapContentHeight(y0));
    }

    public static final y wrapContentWidth(y y0) {
        return y0.then(new w(h.INSTANCE));
    }
}

