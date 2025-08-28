package j2;

import android.graphics.drawable.Drawable;

public interface c {
    static void access$onError$jd(c c0, Drawable drawable0) {
        c0.super.onError(drawable0);
    }

    static void access$onStart$jd(c c0, Drawable drawable0) {
        c0.super.onStart(drawable0);
    }

    static void access$onSuccess$jd(c c0, Drawable drawable0) {
        c0.super.onSuccess(drawable0);
    }

    default void onError(Drawable drawable0) {
    }

    default void onStart(Drawable drawable0) {
    }

    default void onSuccess(Drawable drawable0) {
    }
}

