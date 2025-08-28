package net.daum.android.cafe.v5.presentation.screen.ocafe.latest;

import android.view.View;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.v5.data.repository.T;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonType;
import net.daum.android.cafe.widget.cafelayout.navigationbar.e;

public final class m implements e {
    public final OcafeLatestPostFragment a;

    public m(OcafeLatestPostFragment ocafeLatestPostFragment0) {
        super();
        this.a = ocafeLatestPostFragment0;
    }

    @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.e
    public final void onClickButton(NavigationButtonType navigationButtonType0, View view0) {
        A.checkNotNullParameter(navigationButtonType0, "type");
        A.checkNotNullParameter(view0, "<unused var>");
        OcafeLatestPostFragment ocafeLatestPostFragment0 = this.a;
        if(navigationButtonType0 == NavigationButtonType.BACK) {
            ocafeLatestPostFragment0.j();
        }
        if(navigationButtonType0 == NavigationButtonType.WRITE) {
            CafeBaseFragment.clickCode$default(ocafeLatestPostFragment0, Layer.write_btn, null, null, null, 14, null);
            T.checkPublicProfile$default(ocafeLatestPostFragment0.getOcafeUserStatusController(), null, new l(ocafeLatestPostFragment0, 0), 1, null);
        }
    }
}

