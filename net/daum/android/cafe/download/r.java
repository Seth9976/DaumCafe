package net.daum.android.cafe.download;

import U7.a;
import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.core.content.FileProvider;
import java.io.File;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.RequestCode;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.util.Permission;
import net.daum.android.cafe.util.k0;
import net.daum.android.cafe.util.x0;

public final class r implements m {
    public static final int $stable = 8;
    public final Context a;
    public final a b;
    public g c;
    public final ProgressDialog d;

    public r(Context context0, a a0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(a0, "cancelDownload");
        super();
        this.a = context0;
        this.b = a0;
        ProgressDialog progressDialog0 = ProgressDialog.show(context0, null, context0.getString(Z0.progress_now_loading));
        progressDialog0.setCancelable(true);
        progressDialog0.setCanceledOnTouchOutside(false);
        progressDialog0.setOnCancelListener(new q(this));
        A.checkNotNullExpressionValue(progressDialog0, "apply(...)");
        this.d = progressDialog0;
    }

    public final Context getContext() {
        return this.a;
    }

    @Override  // net.daum.android.cafe.download.m
    public void onAddedQueue() {
        m.super.onAddedQueue();
    }

    @Override  // net.daum.android.cafe.download.m
    public void onFailure() {
        Context context0 = this.a;
        if(k0.hasPermission(context0, Permission.READ_WRITE_SHARED_STORAGE)) {
            x0.showToast(context0, Z0.sharing_failed);
        }
        else {
            x0.showToast(context0, Z0.sharing_failed_for_permission);
            A.checkNotNull(context0, "null cannot be cast to non-null type android.app.Activity");
            k0.showCustomPermissionRationaleDialog(((Activity)context0));
        }
        this.onFinish();
    }

    public final void onFinish() {
        ProgressDialog progressDialog0 = this.d;
        if(progressDialog0.isShowing()) {
            progressDialog0.dismiss();
        }
    }

    @Override  // net.daum.android.cafe.download.m
    public void onProgress(int v, int v1) {
    }

    @Override  // net.daum.android.cafe.download.m
    public void onStartProgress() {
        m.super.onStartProgress();
    }

    @Override  // net.daum.android.cafe.download.m
    public void onSuccess() {
        g g0 = this.c;
        if(g0 == null) {
            A.throwUninitializedPropertyAccessException("downloadInfo");
            g0 = null;
        }
        Uri uri0 = g0.getDestFileUri();
        Context context0 = this.a;
        if(uri0 == null) {
            x0.showToast(context0, Z0.sharing_failed);
        }
        else {
            try {
                Uri uri1 = FileProvider.getUriForFile(context0, context0.getPackageName() + ".fileprovider", new File(uri0.getPath()));
                Intent intent0 = new Intent("android.intent.action.SEND");
                intent0.setType("image/*");
                intent0.putExtra("android.intent.extra.STREAM", uri1);
                intent0.putExtra("android.intent.extra.TEXT", "다음 카페 앱에서 보냄");
                A.checkNotNull(context0, "null cannot be cast to non-null type android.app.Activity");
                ((Activity)context0).startActivityForResult(Intent.createChooser(intent0, "보내기에 사용할 애플리케이션:"), RequestCode.ACTION_SEND_IMAGE.getCode());
                goto label_16;
            }
            catch(Exception unused_ex) {
            }
            x0.showToast(context0, Z0.sharing_failed);
            this.onFinish();
            return;
        }
    label_16:
        this.onFinish();
    }

    @Override  // net.daum.android.cafe.download.m
    public void updateDownloadInfoBeforeQueue(g g0) {
        A.checkNotNullParameter(g0, "downloadInfo");
        this.c = g0;
    }
}

