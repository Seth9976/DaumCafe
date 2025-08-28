package coil.request;

public interface k {
    static void access$onCancel$jd(k k0, l l0) {
        k0.super.onCancel(l0);
    }

    static void access$onError$jd(k k0, l l0, e e0) {
        k0.super.onError(l0, e0);
    }

    static void access$onStart$jd(k k0, l l0) {
        k0.super.onStart(l0);
    }

    static void access$onSuccess$jd(k k0, l l0, w w0) {
        k0.super.onSuccess(l0, w0);
    }

    default void onCancel(l l0) {
    }

    default void onError(l l0, e e0) {
    }

    default void onStart(l l0) {
    }

    default void onSuccess(l l0, w w0) {
    }
}

