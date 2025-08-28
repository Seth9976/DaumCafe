package net.daum.android.cafe.v5.presentation.screen.otable.details.modify;

import android.content.Context;
import androidx.activity.G;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import xd.m;

public final class h extends G {
    public final OtableModifyFragment a;

    public h(OtableModifyFragment otableModifyFragment0) {
        this.a = otableModifyFragment0;
        super(false);
    }

    @Override  // androidx.activity.G
    public void handleOnBackPressed() {
        Context context0 = this.a.requireContext();
        A.checkNotNullExpressionValue(context0, "requireContext(...)");
        new m(context0, 0, 2, null).setTitle(Z0.OtableModifyFragment_alert_title_back).setMessage(Z0.OtableModifyFragment_alert_message_back).setPositiveButton(Z0.finish, new d(this.a, 1)).setNegativeButton(Z0.cancel, new net.daum.android.cafe.activity.profile.view.G(27)).show();
    }
}

