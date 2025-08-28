package coil.request;

import androidx.lifecycle.F;
import androidx.lifecycle.i;

public interface u extends i {
    default void assertActive() {
    }

    default void complete() {
    }

    default void dispose() {
    }

    @Override  // androidx.lifecycle.i
    default void onCreate(F f0) {
        i.super.onCreate(f0);
    }

    @Override  // androidx.lifecycle.i
    default void onDestroy(F f0) {
        i.super.onDestroy(f0);
    }

    @Override  // androidx.lifecycle.i
    default void onPause(F f0) {
        i.super.onPause(f0);
    }

    @Override  // androidx.lifecycle.i
    default void onResume(F f0) {
        i.super.onResume(f0);
    }

    @Override  // androidx.lifecycle.i
    default void onStart(F f0) {
        i.super.onStart(f0);
    }

    @Override  // androidx.lifecycle.i
    default void onStop(F f0) {
        i.super.onStop(f0);
    }

    default void start() {
    }
}

