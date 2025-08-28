package net.daum.android.cafe.v5.presentation.screen.otable.details;

import U7.l;
import android.content.Context;
import androidx.fragment.app.O;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.P;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.profile.view.G;
import net.daum.android.cafe.v5.domain.model.SuspendProfileModel;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.OcafeProfileActivity;
import net.daum.android.cafe.v5.presentation.screen.otable.OtableViewModel;
import xd.m;

public final class q implements l {
    public final int b;
    public final OtableSuspendProfileListFragment c;

    public q(OtableSuspendProfileListFragment otableSuspendProfileListFragment0, int v) {
        this.b = v;
        this.c = otableSuspendProfileListFragment0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        OtableSuspendProfileListFragment otableSuspendProfileListFragment0 = this.c;
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(((SuspendProfileModel)object0), "suspendProfile");
                Context context0 = otableSuspendProfileListFragment0.requireContext();
                A.checkNotNullExpressionValue(context0, "requireContext(...)");
                otableSuspendProfileListFragment0.startActivity(OcafeProfileActivity.Companion.newIntent(context0, ((SuspendProfileModel)object0).getProfileId(), ((SuspendProfileModel)object0).getTableId()));
                return L.INSTANCE;
            }
            case 1: {
                A.checkNotNullParameter(((SuspendProfileModel)object0), "suspendProfile");
                O o0 = otableSuspendProfileListFragment0.requireActivity();
                A.checkNotNullExpressionValue(o0, "requireActivity(...)");
                new m(o0, 0, 2, null).setMessage(Z0.OtableDetailsFragment_alert_message_for_unsuspend_profile).setPositiveButton(Z0.ok, new Bb.m(24, otableSuspendProfileListFragment0, ((SuspendProfileModel)object0))).setNegativeButton(Z0.cancel, new G(26)).create().show();
                return L.INSTANCE;
            }
            default: {
                A.checkNotNullParameter(((x)object0), "factory");
                return ((P)(((x)object0))).create(((OtableViewModel)otableSuspendProfileListFragment0.u.getValue()).getTableId());
            }
        }
    }
}

