package net.daum.android.cafe.v5.presentation.screen.otable.post;

import Ib.I;
import Id.e;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.contentcapture.a;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.reflect.z;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.login.LoginFacade;
import net.daum.android.cafe.util.i;
import net.daum.android.cafe.util.k;
import net.daum.android.cafe.v5.presentation.model.OtablePostComment;
import net.daum.android.cafe.v5.presentation.screen.view.BottomMenuItemView;

public final class p extends e {
    public static final int $stable;
    public static final m Companion;
    public final q c;
    public final OtablePostComment d;
    public final n e;
    public final i f;
    public static final z[] g;
    public static final String h;

    static {
        p.g = new z[]{a.z(p.class, "binding", "getBinding()Lnet/daum/android/cafe/databinding/BottomMenuOtableCommentBinding;", 0)};
        p.Companion = new m(null);
        p.$stable = 8;
        p.h = p.class.getCanonicalName();
    }

    public p(q q0, OtablePostComment otablePostComment0, n n0, s s0) {
        super();
        this.c = q0;
        this.d = otablePostComment0;
        this.e = n0;
        this.f = k.autoCleared(this);
    }

    public static final String access$getTAG$cp() {
        return p.h;
    }

    public final I i() {
        return (I)this.f.getValue(this, p.g[0]);
    }

    @Override  // androidx.fragment.app.J
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        A.checkNotNullParameter(layoutInflater0, "inflater");
        View view0 = I.inflate(layoutInflater0).getRoot();
        A.checkNotNullExpressionValue(view0, "getRoot(...)");
        return view0;
    }

    @Override  // Id.e
    public void onViewCreated(View view0, Bundle bundle0) {
        int v1;
        int v;
        A.checkNotNullParameter(view0, "view");
        super.onViewCreated(view0, bundle0);
        I i0 = I.bind(view0);
        A.checkNotNullExpressionValue(i0, "bind(...)");
        boolean z = false;
        this.f.setValue(this, p.g[0], i0);
        BottomMenuItemView bottomMenuItemView0 = this.i().popupMenuSuspendProfile;
        q q0 = this.c;
        ViewKt.setVisibleOrGone(bottomMenuItemView0, q0.isTableCreator() && !q0.isMyComment());
        ViewKt.setVisibleOrGone(this.i().popupMenuButtonEdit, q0.isMyComment());
        ViewKt.setVisibleOrGone(this.i().popupMenuButtonDelete, q0.isMyComment());
        ViewKt.setVisibleOrGone(this.i().popupMenuButtonReport, !q0.isMyComment());
        BottomMenuItemView bottomMenuItemView1 = this.i().popupMenuButtonBlock;
        if(!q0.isMyComment() && LoginFacade.INSTANCE.isLoggedIn()) {
            z = true;
        }
        ViewKt.setVisibleOrGone(bottomMenuItemView1, z);
        BottomMenuItemView bottomMenuItemView2 = this.i().popupMenuSuspendProfile;
        int[] arr_v = o.$EnumSwitchMapping$0;
        switch(arr_v[q0.getCommentWriterSuspended().ordinal()]) {
            case 1: {
                v = Z0.OtablePostFragment_bottom_menu_mode_unsuspend_activity;
                break;
            }
            case 2: {
                v = Z0.OtablePostFragment_bottom_menu_mode_suspend_activity;
                break;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        bottomMenuItemView2.setText(v);
        BottomMenuItemView bottomMenuItemView3 = this.i().popupMenuSuspendProfile;
        switch(arr_v[q0.getCommentWriterSuspended().ordinal()]) {
            case 1: {
                v1 = S0.ico_48_prohibit_off;
                break;
            }
            case 2: {
                v1 = S0.ico_48_prohibit_on;
                break;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        bottomMenuItemView3.setIcon(v1);
        I i1 = this.i();
        A.checkNotNullExpressionValue(i1.popupMenuSuspendProfile, "popupMenuSuspendProfile");
        l l0 = new l(this, 0);
        ViewKt.onClick$default(i1.popupMenuSuspendProfile, 0L, 0, false, false, false, l0, 0x1F, null);
        I i2 = this.i();
        A.checkNotNullExpressionValue(i2.popupMenuButtonEdit, "popupMenuButtonEdit");
        l l1 = new l(this, 1);
        ViewKt.onClick$default(i2.popupMenuButtonEdit, 0L, 0, false, false, false, l1, 0x1F, null);
        I i3 = this.i();
        A.checkNotNullExpressionValue(i3.popupMenuButtonDelete, "popupMenuButtonDelete");
        l l2 = new l(this, 2);
        ViewKt.onClick$default(i3.popupMenuButtonDelete, 0L, 0, false, false, false, l2, 0x1F, null);
        I i4 = this.i();
        A.checkNotNullExpressionValue(i4.popupMenuButtonReport, "popupMenuButtonReport");
        l l3 = new l(this, 3);
        ViewKt.onClick$default(i4.popupMenuButtonReport, 0L, 0, false, false, false, l3, 0x1F, null);
        I i5 = this.i();
        A.checkNotNullExpressionValue(i5.popupMenuButtonBlock, "popupMenuButtonBlock");
        l l4 = new l(this, 4);
        ViewKt.onClick$default(i5.popupMenuButtonBlock, 0L, 0, false, false, false, l4, 0x1F, null);
    }
}

