package net.daum.android.cafe.v5.presentation.screen.drawer;

import android.content.Context;
import android.content.Intent;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.c;
import androidx.fragment.app.O;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.extension.y;
import net.daum.android.cafe.v5.presentation.model.OcafeProfile;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.OcafeProfileActivity;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.d;

public final class o implements c {
    public final int b;
    public final OcafeDrawerFragment c;

    public o(OcafeDrawerFragment ocafeDrawerFragment0, int v) {
        this.b = v;
        this.c = ocafeDrawerFragment0;
        super();
    }

    @Override  // androidx.activity.result.c
    public final void onActivityResult(Object object0) {
        OcafeDrawerFragment ocafeDrawerFragment0 = this.c;
        if(this.b != 0) {
            A.checkNotNullParameter(((ActivityResult)object0), "it");
            if(((ActivityResult)object0).getResultCode() == -1) {
                Intent intent0 = ((ActivityResult)object0).getData();
                if(intent0 != null) {
                    OcafeProfile ocafeProfile0 = (OcafeProfile)y.getParcelableExtraCompat(intent0, "OCAFE_PROFILE", OcafeProfile.class);
                    if(ocafeProfile0 != null) {
                        Context context0 = ocafeDrawerFragment0.requireContext();
                        A.checkNotNullExpressionValue(context0, "requireContext(...)");
                        Intent intent1 = d.newIntent$default(OcafeProfileActivity.Companion, context0, ocafeProfile0.getProfileId(), null, 4, null);
                        ocafeDrawerFragment0.y.launch(intent1);
                    }
                }
            }
            return;
        }
        A.checkNotNullParameter(((ActivityResult)object0), "it");
        O o0 = ocafeDrawerFragment0.getActivity();
        b b0 = o0 instanceof b ? ((b)o0) : null;
        if(b0 != null) {
            b0.updateDrawer(T0.drawer_right_ocafe);
        }
    }
}

