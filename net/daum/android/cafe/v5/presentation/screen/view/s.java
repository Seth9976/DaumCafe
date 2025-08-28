package net.daum.android.cafe.v5.presentation.screen.view;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.v5.presentation.model.OcafeProfile;

public final class s extends t {
    public static final int $stable = 8;
    public final OcafeProfile b;

    public s(OcafeProfile ocafeProfile0) {
        A.checkNotNullParameter(ocafeProfile0, "profile");
        super(S0.dayonly_image_default, null);
        this.b = ocafeProfile0;
    }

    public final OcafeProfile getProfile() {
        return this.b;
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.view.t
    public boolean hasProfile() {
        return true;
    }
}

