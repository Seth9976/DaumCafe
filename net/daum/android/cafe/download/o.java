package net.daum.android.cafe.download;

import U7.a;
import android.content.Context;
import java.util.List;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.push.DownloadState;
import net.daum.android.cafe.push.NotificationController;
import net.daum.android.cafe.util.x0;
import xd.y;

public final class o implements m {
    public static final int $stable = 8;
    public final Context a;
    public final a b;
    public final n c;
    public final int d;
    public int e;
    public y f;

    public o(Context context0, List list0, a a0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(list0, "urls");
        A.checkNotNullParameter(a0, "cancelDownload");
        super();
        this.a = context0;
        this.b = a0;
        this.c = new n(0, null, 0, null, 15, null);
        this.d = list0.size();
    }

    public final Context getContext() {
        return this.a;
    }

    @Override  // net.daum.android.cafe.download.m
    public void onAddedQueue() {
        String s = this.a.getString(Z0.ImageViewerActivity_file_download_in_progress);
        A.checkNotNullExpressionValue(s, "getString(...)");
        this.c.setMessage(s);
        this.e = 0;
        net.daum.android.cafe.download.a a0 = new net.daum.android.cafe.download.a(this, 2);
        y y0 = new y(this.a, a0);
        y0.show();
        y0.setDownloadProgress(0, 0, this.d);
        this.f = y0;
        NotificationController.INSTANCE.show(this.c, DownloadState.Queued);
    }

    @Override  // net.daum.android.cafe.download.m
    public void onFailure() {
        y y0 = this.f;
        if(y0 != null) {
            y0.dismiss();
        }
        NotificationController.INSTANCE.show(this.c, DownloadState.Failure);
    }

    @Override  // net.daum.android.cafe.download.m
    public void onProgress(int v, int v1) {
        int v2 = this.d;
        int v3 = v / v2;
        if(v3 - this.e < 3 && v3 != 100) {
            return;
        }
        this.e = v3;
        y y0 = this.f;
        if(y0 != null) {
            y0.setDownloadProgress(v1, v3, v2);
        }
        this.c.setProgressPercent(v3);
        NotificationController.INSTANCE.show(this.c, DownloadState.Progress);
    }

    @Override  // net.daum.android.cafe.download.m
    public void onStartProgress() {
        m.super.onStartProgress();
    }

    @Override  // net.daum.android.cafe.download.m
    public void onSuccess() {
        y y0 = this.f;
        if(y0 != null) {
            y0.dismiss();
        }
        x0.showToast(this.a, Z0.ImageViewerActivity_download_completed);
        String s = this.a.getString(Z0.ImageViewerActivity_file_download_complete);
        this.c.setMessage(this.d + " " + s);
        NotificationController.INSTANCE.show(this.c, DownloadState.Success);
    }

    @Override  // net.daum.android.cafe.download.m
    public void updateDownloadInfoBeforeQueue(g g0) {
        m.super.updateDownloadInfoBeforeQueue(g0);
    }
}

