package net.daum.android.cafe.v5.presentation.screen.otable;

import android.os.Bundle;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.c;
import androidx.fragment.app.I0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.extension.y;
import net.daum.android.cafe.v5.presentation.model.OcafeProfile;

public final class o implements c, I0 {
    public final OtableActivity b;

    public o(OtableActivity otableActivity0) {
        this.b = otableActivity0;
        super();
    }

    @Override  // androidx.activity.result.c
    public void onActivityResult(Object object0) {
        A.checkNotNullParameter(((ActivityResult)object0), "it");
        OtableActivity otableActivity0 = this.b;
        if(((ActivityResult)object0).getResultCode() == -1) {
            otableActivity0.h();
            return;
        }
        if(!otableActivity0.i().isOtableHomeFetched()) {
            otableActivity0.finish();
        }
    }

    @Override  // androidx.fragment.app.I0
    public void onFragmentResult(String s, Bundle bundle0) {
        A.checkNotNullParameter(s, "<unused var>");
        A.checkNotNullParameter(bundle0, "bundle");
        OcafeProfile ocafeProfile0 = (OcafeProfile)y.getParcelableCompat(bundle0, "OCAFE_PROFILE", OcafeProfile.class);
        if(ocafeProfile0 != null) {
            this.b.i().requestJoinTable(ocafeProfile0.getProfileId());
        }
    }
}

