package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info;

import U7.a;
import android.content.Context;
import android.content.Intent;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.util.linkable.b;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.certified.OcafeProfileCertifiedActivity;

public final class f implements a {
    public final int b;
    public final OcafeProfileInfoFragment c;

    public f(OcafeProfileInfoFragment ocafeProfileInfoFragment0, int v) {
        this.b = v;
        this.c = ocafeProfileInfoFragment0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        switch(this.b) {
            case 0: {
                Context context1 = this.c.requireContext();
                A.checkNotNullExpressionValue(context1, "requireContext(...)");
                Intent intent0 = net.daum.android.cafe.activity.webbrowser.a.newIntent(context1);
                this.c.v.launch(intent0);
                CafeBaseFragment.clickCode$default(this.c, Layer.verify_btn, null, null, null, 14, null);
                return L.INSTANCE;
            }
            case 1: {
                Context context2 = this.c.requireContext();
                A.checkNotNullExpressionValue(context2, "requireContext(...)");
                Intent intent1 = OcafeProfileCertifiedActivity.Companion.newIntent(context2);
                this.c.startActivity(intent1);
                CafeBaseFragment.clickCode$default(this.c, Layer.my_verify_btn, null, null, null, 14, null);
                return L.INSTANCE;
            }
            default: {
                Context context0 = this.c.requireContext();
                A.checkNotNullExpressionValue(context0, "requireContext(...)");
                return b.Companion.getInstance(context0);
            }
        }
    }
}

