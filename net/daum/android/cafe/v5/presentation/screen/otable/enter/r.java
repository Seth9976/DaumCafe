package net.daum.android.cafe.v5.presentation.screen.otable.enter;

import U7.a;
import U7.l;
import android.content.Context;
import android.content.Intent;
import androidx.activity.result.f;
import androidx.fragment.app.A0;
import androidx.room.S;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.activity.setting.keyword.j;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.v5.presentation.model.TableJoinConditionOfUser;
import net.daum.android.cafe.v5.presentation.screen.ocafe.certified.CertifiedTableCertifyFragment;
import net.daum.android.cafe.v5.presentation.screen.ocafe.certified.CertifiedTableEnterFragment;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.certified.d;
import net.daum.android.cafe.v5.presentation.screen.otable.OtableActivity;
import net.daum.android.cafe.v5.presentation.screen.otable.OtableViewModel;

public final class r {
    public static final int $stable;
    public static final q Companion;
    public final a a;
    public final f b;
    public final j c;

    static {
        r.Companion = new q(null);
        r.$stable = 8;
    }

    public r(OtableActivity otableActivity0, A0 a00, OtableViewModel otableViewModel0, l l0, l l1, a a0, s s0) {
        super();
        this.a = a0;
        d d0 = new d(otableViewModel0, 2);
        o o0 = new o(this, 0);
        this.b = net.daum.android.cafe.activity.webbrowser.a.INSTANCE.createResultLauncher(otableActivity0, d0, o0);
        this.c = new j(11, otableViewModel0, l0);
        FlowKt.launchWithLifecycle$default(otableViewModel0.getOtableEnterEvent(), otableActivity0, null, new OtableStartDelegator.1(this, a00, l0, l1, otableActivity0, otableViewModel0, null), 2, null);
        OtableViewModel.fetchOtableHome$default(otableViewModel0, false, 1, null);
    }

    public static final l access$getOnEnterInternal$p(r r0) {
        return r0.c;
    }

    public static final void access$showCertifiedTableCertifyDialog(r r0, A0 a00, String s, String s1, TableJoinConditionOfUser tableJoinConditionOfUser0, a a0) {
        r0.getClass();
        S s2 = new S(a0, 12);
        o o0 = new o(r0, 1);
        CertifiedTableCertifyFragment.Companion.create(s, s1, tableJoinConditionOfUser0, s2, o0).show(a00, CertifiedTableCertifyFragment.Companion.getTAG());
    }

    public static final void access$showCertifiedTableEnterDialog(r r0, A0 a00, String s, String s1, TableJoinConditionOfUser tableJoinConditionOfUser0, boolean z, a a0) {
        r0.getClass();
        S s2 = new S(a0, 13);
        o o0 = new o(r0, 2);
        CertifiedTableEnterFragment.Companion.create(s, s1, tableJoinConditionOfUser0, z, s2, o0).show(a00, CertifiedTableEnterFragment.Companion.getTAG());
    }

    public static final void access$startRealNameCheckActivity(r r0, Context context0) {
        r0.getClass();
        Intent intent0 = net.daum.android.cafe.activity.webbrowser.a.newIntent(context0);
        r0.b.launch(intent0);
    }
}

