package j2;

import android.graphics.drawable.Drawable;
import android.view.View;

public interface d extends c {
    static void access$onError$jd(d d0, Drawable drawable0) {
        d0.super.onError(drawable0);
    }

    static void access$onStart$jd(d d0, Drawable drawable0) {
        d0.super.onStart(drawable0);
    }

    static void access$onSuccess$jd(d d0, Drawable drawable0) {
        d0.super.onSuccess(drawable0);
    }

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

