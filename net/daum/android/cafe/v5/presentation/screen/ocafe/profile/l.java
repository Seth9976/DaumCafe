package net.daum.android.cafe.v5.presentation.screen.ocafe.profile;

import android.content.Context;
import java.util.List;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.photo.z;
import net.daum.android.cafe.util.x0;

public final class l implements z {
    public final OcafeProfileCreateOrEditFragment a;

    public l(OcafeProfileCreateOrEditFragment ocafeProfileCreateOrEditFragment0) {
        super();
        this.a = ocafeProfileCreateOrEditFragment0;
    }

    @Override  // net.daum.android.cafe.activity.photo.z
    public void onFailed(int v) {
        z.super.onFailed(v);
    }

    @Override  // net.daum.android.cafe.activity.photo.z
    public void onSucceed(List list0, List list1) {
        A.checkNotNullParameter(list0, "urlList");
        A.checkNotNullParameter(list1, "pickPhotoExtras");
        String s = (String)s0.getOrNull(list0, 0);
        OcafeProfileCreateOrEditFragment ocafeProfileCreateOrEditFragment0 = this.a;
        if(s != null) {
            ocafeProfileCreateOrEditFragment0.n().updateImageUrl(s);
            return;
        }
        Context context0 = ocafeProfileCreateOrEditFragment0.getContext();
        if(context0 != null) {
            x0.showToast(context0, Z0.ResizePhotoException_attach_fail);
        }
    }
}

