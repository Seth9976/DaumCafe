package androidx.fragment.app;

import androidx.activity.d;

public interface u0 {
    default void onBackStackChangeCancelled() {
    }

    default void onBackStackChangeCommitted(J j0, boolean z) {
    }

    default void onBackStackChangeProgressed(d d0) {
    }

    default void onBackStackChangeStarted(J j0, boolean z) {
    }

    void onBackStackChanged();
}

