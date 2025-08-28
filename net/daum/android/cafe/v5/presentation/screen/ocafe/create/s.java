package net.daum.android.cafe.v5.presentation.screen.ocafe.create;

import U7.l;
import android.content.Context;
import android.content.Intent;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.v5.presentation.model.OtableRecommendName;
import net.daum.android.cafe.v5.presentation.screen.otable.OtableActivity;

public final class s implements l {
    public final int b;
    public final OcafeCreateOtableEditNameFragment c;

    public s(OcafeCreateOtableEditNameFragment ocafeCreateOtableEditNameFragment0, int v) {
        this.b = v;
        this.c = ocafeCreateOtableEditNameFragment0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        if(this.b != 0) {
            A.checkNotNullParameter(((OtableRecommendName)object0), "it");
            long v = ((OtableRecommendName)object0).getTableId();
            this.c.getClass();
            Context context0 = this.c.requireContext();
            A.checkNotNullExpressionValue(context0, "requireContext(...)");
            Intent intent0 = OtableActivity.Companion.newIntentForHome(context0, v);
            this.c.startActivity(intent0);
            CafeBaseFragment.clickCode$default(this.c, Layer.visit_btn, null, null, null, 14, null);
            return L.INSTANCE;
        }
        this.c.n().requestSuggestNames(((CharSequence)object0).toString());
        return L.INSTANCE;
    }
}

