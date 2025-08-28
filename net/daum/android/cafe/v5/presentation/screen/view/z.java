package net.daum.android.cafe.v5.presentation.screen.view;

import Ib.S;
import U7.a;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Window;
import kotlin.jvm.internal.A;
import l.b0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.certified.d;

public final class z extends b0 {
    public static final int $stable = 8;
    public final a g;
    public final S h;
    public int i;
    public boolean j;

    public z(Context context0, a a0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(a0, "onCancelClicked");
        super(context0);
        this.g = a0;
        S s0 = S.inflate(LayoutInflater.from(context0));
        A.checkNotNullExpressionValue(s0, "inflate(...)");
        this.h = s0;
        this.j = true;
    }

    public final void initThenShow(int v, boolean z, boolean z1) {
        this.i = v;
        this.j = z;
        this.setUploadProgress(0, 0);
        this.setCancelable(z1);
        this.setCanceledOnTouchOutside(false);
        this.show();
    }

    public static void initThenShow$default(z z0, int v, boolean z1, boolean z2, int v1, Object object0) {
        if((v1 & 4) != 0) {
            z2 = true;
        }
        z0.initThenShow(v, z1, z2);
    }

    @Override  // l.b0
    public final void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        S s0 = this.h;
        this.setContentView(s0.getRoot());
        Window window0 = this.getWindow();
        if(window0 != null) {
            window0.setBackgroundDrawable(new ColorDrawable(0));
        }
        A.checkNotNullExpressionValue(s0.btnCancel, "btnCancel");
        d d0 = new d(this, 8);
        ViewKt.onClick$default(s0.btnCancel, 0L, 0, false, false, false, d0, 0x1F, null);
    }

    @Override  // android.app.Dialog
    public void setCancelable(boolean z) {
        super.setCancelable(z);
        this.h.btnCancel.setEnabled(z);
        this.h.btnCancel.setText((z ? Z0.cancel : Z0.AlertDialog_select_button_wait));
    }

    public final void setShotProgress(float f) {
        this.h.pbShot.setProgress(((int)((((float)this.i) + f) / ((float)(this.i + this.j)) * 100.0f)));
        String s = this.getContext().getString(Z0.ShotProgressDialog_shot_progress);
        this.h.tvText.setText(s);
    }

    public final void setUploadProgress(int v, int v1) {
        this.h.pbShot.setProgress(v1 * this.i / (this.i + this.j));
        this.setUploadProgressText(v);
    }

    public final void setUploadProgressText(int v) {
        String s = this.getContext().getString(Z0.ShotProgressDialog_upload_progress, new Object[]{((int)(v + 1)), this.i});
        this.h.tvText.setText(s);
    }
}

