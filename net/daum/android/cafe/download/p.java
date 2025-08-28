package net.daum.android.cafe.download;

import android.content.Context;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.push.DownloadState;
import net.daum.android.cafe.push.NotificationController;
import net.daum.android.cafe.util.x0;

public final class p implements m {
    public static final int $stable = 8;
    public final Context a;
    public g b;
    public int c;

    public p(Context context0) {
        A.checkNotNullParameter(context0, "context");
        super();
        this.a = context0;
    }

    @Override  // net.daum.android.cafe.download.m
    public void onAddedQueue() {
        m.super.onAddedQueue();
    }

    @Override  // net.daum.android.cafe.download.m
    public void onFailure() {
        NotificationController.INSTANCE.show(this.b, DownloadState.Failure);
    }

    @Override  // net.daum.android.cafe.download.m
    public void onProgress(int v, int v1) {
        if(v - this.c < 3 && v != 100) {
            return;
        }
        this.c = v;
        NotificationController.INSTANCE.show(this.b, DownloadState.Progress);
    }

    @Override  // net.daum.android.cafe.download.m
    public void onStartProgress() {
        this.c = 0;
        NotificationController.INSTANCE.show(this.b, DownloadState.Queued);
    }

    @Override  // net.daum.android.cafe.download.m
    public void onSuccess() {
        x0.showToast(this.a, Z0.ImageViewerActivity_download_completed);
        NotificationController.INSTANCE.show(this.b, DownloadState.Success);
    }

    @Override  // net.daum.android.cafe.download.m
    public void updateDownloadInfoBeforeQueue(g g0) {
        A.checkNotNullParameter(g0, "downloadInfo");
        this.b = g0;
    }
}

