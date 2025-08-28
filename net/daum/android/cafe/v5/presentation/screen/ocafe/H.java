package net.daum.android.cafe.v5.presentation.screen.ocafe;

import U7.l;
import android.content.Context;
import android.content.Intent;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.OcafeProfile;
import net.daum.android.cafe.v5.presentation.screen.otable.write.OtableWriteActivity;

public final class h implements l {
    public final int b;
    public final OcafeMainFragment c;

    public h(OcafeMainFragment ocafeMainFragment0, int v) {
        this.b = v;
        this.c = ocafeMainFragment0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        OcafeMainFragment ocafeMainFragment0 = this.c;
        if(this.b != 0) {
            A.checkNotNullParameter(((OcafeProfile)object0), "it");
            Context context0 = ocafeMainFragment0.requireContext();
            A.checkNotNullExpressionValue(context0, "requireContext(...)");
            Intent intent0 = OtableWriteActivity.Companion.newIntentForWrite(context0, ((OcafeProfile)object0).getProfileId());
            ocafeMainFragment0.B.launch(intent0);
            return L.INSTANCE;
        }
        return OcafeMainFragment.observeFlow.1.invokeSuspend$lambda$0(ocafeMainFragment0, ((OcafeProfile)object0));
    }
}

