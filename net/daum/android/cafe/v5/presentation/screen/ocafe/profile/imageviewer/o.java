package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.imageviewer;

import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.text.T;
import net.daum.android.cafe.v5.presentation.model.OcafeImage;

public final class o {
    public o(s s0) {
        super();
    }

    public final Intent newIntent(Context context0, OcafeImage ocafeImage0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(ocafeImage0, "profileImage");
        Intent intent0 = new Intent(context0, ProfileImageViewerActivity.class);
        intent0.putExtra("PROFILE_IMAGE_URL", ocafeImage0);
        return intent0;
    }

    // 去混淆评级： 低(30)
    public final boolean notDefaultImage(String s, boolean z) {
        return (s != null && !T.contains$default(s, "default_member_profile_img", false, 2, null) && !T.contains$default(s, "img_profile", false, 2, null) && !z ? 0 : 1) ^ 1;
    }

    public static boolean notDefaultImage$default(o o0, String s, boolean z, int v, Object object0) {
        if((v & 2) != 0) {
            z = false;
        }
        return o0.notDefaultImage(s, z);
    }
}

