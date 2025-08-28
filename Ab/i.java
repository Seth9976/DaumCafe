package Ab;

import android.content.Context;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.uploader.UploadErrorCodes;
import net.daum.android.cafe.util.C0;
import xd.m;
import xd.q;

public final class i implements Runnable {
    public final int b;
    public final o c;
    public final int d;

    public i(o o0, int v, int v1) {
        this.b = v1;
        this.c = o0;
        this.d = v;
        super();
    }

    @Override
    public final void run() {
        if(this.b != 0) {
            o o0 = this.c;
            o0.getClass();
            int v = UploadErrorCodes.getMessage(this.d);
            Context context0 = o0.a;
            if(C0.isEnableToShowDialog(context0)) {
                q q0 = o0.f;
                if(q0 != null) {
                    q0.dismiss();
                }
                o0.f = new m(context0).setTitle(v).setPositiveButton(Z0.Common_button_image_upload_fail_retry, new b(o0, 1)).setNegativeButton(Z0.close, new f(0)).setOnCancelListener(new g(0)).setCancelable(true).show();
            }
            return;
        }
        o o1 = this.c;
        o1.getClass();
        int v1 = UploadErrorCodes.getMessage(this.d);
        Context context1 = o1.a;
        if(C0.isEnableToShowDialog(context1)) {
            q q1 = o1.f;
            if(q1 != null) {
                q1.dismiss();
            }
            o1.f = new m(context1).setTitle(v1).setPositiveButton(Z0.close, new f(1)).setOnCancelListener(new g(1)).setCancelable(true).show();
        }
    }
}

