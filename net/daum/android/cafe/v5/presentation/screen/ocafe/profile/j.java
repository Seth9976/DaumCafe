package net.daum.android.cafe.v5.presentation.screen.ocafe.profile;

import androidx.core.os.f;
import androidx.navigation.NavController;
import kotlin.Pair;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.t;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.extension.K;
import net.daum.android.cafe.v5.presentation.model.OcafeProfileInfo;
import net.daum.android.cafe.v5.presentation.model.ProfileType;

public final class j {
    public j(s s0) {
        super();
    }

    public final void navigateToProfileCreate(NavController navController0) {
        A.checkNotNullParameter(navController0, "navController");
        K.navigateSafely$default(navController0, T0.action_ocafeProfileSelectFragment_to_ocafeProfileCreateOrEditFragment, f.bundleOf(new Pair[]{t.to("EXTRA_TYPE", Type.Create), t.to("EXTRA_PROFILE_TYPE", ProfileType.CERTIFIED)}), null, 4, null);
    }

    public final void navigateToProfileEdit(NavController navController0, OcafeProfileInfo ocafeProfileInfo0) {
        A.checkNotNullParameter(navController0, "navController");
        A.checkNotNullParameter(ocafeProfileInfo0, "ocafeProfileInfo");
        K.navigateSafely$default(navController0, T0.action_ocafeProfileInfoFragment_to_ocafeProfileCreateOrEditFragment, f.bundleOf(new Pair[]{t.to("EXTRA_TYPE", Type.Edit), t.to("EXTRA_PROFILE", ocafeProfileInfo0.toOcafeProfile())}), null, 4, null);
    }
}

