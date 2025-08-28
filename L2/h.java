package l2;

import android.graphics.drawable.Drawable;
import android.view.View;
import j2.c;

public interface h extends c {
    static void access$onError$jd(h h0, Drawable drawable0) {
        h0.super.onError(drawable0);
    }

    static void access$onStart$jd(h h0, Drawable drawable0) {
        h0.super.onStart(drawable0);
    }

    static void access$onSuccess$jd(h h0, Drawable drawable0) {
        h0.super.onSuccess(drawable0);
    }

    Drawable getDrawable();

    View getView();

    @Override  // j2.c
    default void onError(Drawable drawable0) {
        c.super.onError(drawable0);
    }

    @Override  // j2.c
    default void onStart(Drawable drawable0) {
        c.super.onStart(drawable0);
    }

    @Override  // j2.c
    default void onSuccess(Drawable drawable0) {
        c.super.onSuccess(drawable0);
    }
}

