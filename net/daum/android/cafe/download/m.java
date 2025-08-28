package net.daum.android.cafe.download;

import kotlin.jvm.internal.A;

public interface m {
    static void access$onAddedQueue$jd(m m0) {
        m0.super.onAddedQueue();
    }

    static void access$onStartProgress$jd(m m0) {
        m0.super.onStartProgress();
    }

    static void access$updateDownloadInfoBeforeQueue$jd(m m0, g g0) {
        m0.super.updateDownloadInfoBeforeQueue(g0);
    }

    default void onAddedQueue() {
    }

    void onFailure();

    void onProgress(int arg1, int arg2);

    default void onStartProgress() {
    }

    void onSuccess();

    default void updateDownloadInfoBeforeQueue(g g0) {
        A.checkNotNullParameter(g0, "downloadInfo");
    }
}

