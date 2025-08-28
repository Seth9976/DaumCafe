package net.daum.android.cafe.v5.presentation.screen.view;

import Ib.N2;
import Qb.m;
import Qb.z;
import android.view.View;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.S0;

public final class o {
    public static final int $stable = 8;
    public final N2 a;

    public o(View view0) {
        A.checkNotNullParameter(view0, "targetView");
        super();
        N2 n20 = N2.bind(view0);
        A.checkNotNullExpressionValue(n20, "bind(...)");
        this.a = n20;
    }

    public final N2 getBinding() {
        return this.a;
    }

    public final void loadProfileImage(t t0) {
        A.checkNotNullParameter(t0, "profileImage");
        N2 n20 = this.a;
        if(t0 instanceof s) {
            A.checkNotNullExpressionValue(n20.squircleImage, "squircleImage");
            String s = ((s)t0).getProfile().getImage().getSmall();
            z z0 = z.Companion.getBorderCropKeepRatio().placeholder(S0.dayonly_image_default);
            m.loadImage$default(n20.squircleImage, s, z0, null, null, null, 28, null);
            return;
        }
        if(t0 instanceof r) {
            n20.squircleImage.setImageResource(t0.getResDefaultImage());
            return;
        }
        if(!(t0 instanceof q)) {
            throw new NoWhenBranchMatchedException();
        }
        n20.squircleImage.setImageResource(t0.getResDefaultImage());
    }
}

