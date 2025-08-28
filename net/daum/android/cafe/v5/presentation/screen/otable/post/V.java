package net.daum.android.cafe.v5.presentation.screen.otable.post;

import Ib.J;
import Id.e;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.ui.contentcapture.a;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import kotlin.reflect.z;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.login.LoginFacade;
import net.daum.android.cafe.util.i;
import net.daum.android.cafe.util.k;
import net.daum.android.cafe.v5.presentation.model.WriterSuspendStatus;

public final class v extends e {
    public static final int $stable;
    public static final s Companion;
    public final boolean c;
    public final boolean d;
    public final j0 e;
    public final t f;
    public final i g;
    public static final z[] h;
    public static final String i;

    static {
        v.h = new z[]{a.z(v.class, "binding", "getBinding()Lnet/daum/android/cafe/databinding/BottomMenuOtablePostBinding;", 0)};
        v.Companion = new s(null);
        v.$stable = 8;
        v.i = v.class.getCanonicalName();
    }

    public v(boolean z, boolean z1, j0 j00, t t0, kotlin.jvm.internal.s s0) {
        super();
        this.c = z;
        this.d = z1;
        this.e = j00;
        this.f = t0;
        this.g = k.autoCleared(this);
    }

    public static final String access$getTAG$cp() {
        return v.i;
    }

    public final J i() {
        return (J)this.g.getValue(this, v.h[0]);
    }

    @Override  // androidx.fragment.app.J
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        A.checkNotNullParameter(layoutInflater0, "inflater");
        View view0 = J.inflate(layoutInflater0).getRoot();
        A.checkNotNullExpressionValue(view0, "getRoot(...)");
        return view0;
    }

    @Override  // Id.e
    public void onViewCreated(View view0, Bundle bundle0) {
        int v1;
        int v;
        A.checkNotNullParameter(view0, "view");
        super.onViewCreated(view0, bundle0);
        J j0 = J.bind(view0);
        A.checkNotNullExpressionValue(j0, "bind(...)");
        boolean z = false;
        this.g.setValue(this, v.h[0], j0);
        J j1 = this.i();
        j0 j00 = this.e;
        ViewKt.setVisibleOrGone(j1.popupMenuNotice, j00.isTableCreator());
        ViewKt.setVisibleOrGone(this.i().popupMenuSuspendProfile, j00.isTableCreator() && !j00.isMyPost());
        ViewKt.setVisibleOrGone(this.i().popupMenuOpenCloseCommentInput, j00.isMyPost());
        ViewKt.setVisibleOrGone(this.i().popupMenuButtonEdit, this.c && j00.isMyPost() && j00.getPostStatus().isNormal());
        ViewKt.setVisibleOrGone(this.i().popupMenuButtonDelete, this.c && j00.isMyPost());
        ViewKt.setVisibleOrGone(this.i().popupMenuButtonReport, !j00.isMyPost());
        ViewKt.setVisibleOrGone(this.i().popupMenuButtonBlock, this.c && !j00.isMyPost() && LoginFacade.INSTANCE.isLoggedIn());
        this.i().ivPopupMenuButtonMode.setSelected(this.d);
        this.i().tvPopupMenuButtonMode.setText((this.d ? Z0.OtablePostFragment_bottom_menu_mode_light : Z0.OtablePostFragment_bottom_menu_mode_dark));
        this.i().ivPopupMenuSuspendProfile.setSelected(j00.getPostWriterSuspended() == WriterSuspendStatus.SUSPENDED);
        TextView textView0 = this.i().tvPopupMenuSuspendProfile;
        switch(u.$EnumSwitchMapping$0[j00.getPostWriterSuspended().ordinal()]) {
            case 1: {
                v = Z0.OtablePostFragment_bottom_menu_mode_suspend_activity;
                break;
            }
            case 2: {
                v = Z0.OtablePostFragment_bottom_menu_mode_unsuspend_activity;
                break;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        textView0.setText(v);
        N0 n00 = j00.getPostNoticeStatus();
        J j2 = this.i();
        boolean z1 = n00.hasNotice();
        j2.ivPopupMenuNotice.setSelected(z1);
        this.i().tvPopupMenuNotice.setText((n00.isRegisteredInThisPost() ? Z0.OtablePostFragment_bottom_menu_unregister_notice : Z0.OtablePostFragment_bottom_menu_register_notice));
        CommentInputStatus commentInputStatus0 = j00.getCommentInputStatus();
        ImageView imageView0 = this.i().ivPopupMenuOpenCloseCommentInput;
        if(commentInputStatus0 == CommentInputStatus.CLOSED) {
            z = true;
        }
        imageView0.setSelected(z);
        TextView textView1 = this.i().tvPopupMenuOpenCloseCommentInput;
        switch(u.$EnumSwitchMapping$1[commentInputStatus0.ordinal()]) {
            case 1: {
                v1 = Z0.OtablePostFragment_bottom_menu_open_comment_input;
                break;
            }
            case 2: {
                v1 = Z0.OtablePostFragment_bottom_menu_close_comment_input;
                break;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        textView1.setText(v1);
        J j3 = this.i();
        A.checkNotNullExpressionValue(j3.popupMenuSuspendProfile, "popupMenuSuspendProfile");
        r r0 = new r(this, 0);
        ViewKt.onClick$default(j3.popupMenuSuspendProfile, 0L, 0, false, false, false, r0, 0x1F, null);
        J j4 = this.i();
        A.checkNotNullExpressionValue(j4.popupMenuNotice, "popupMenuNotice");
        r r1 = new r(this, 1);
        ViewKt.onClick$default(j4.popupMenuNotice, 0L, 0, false, false, false, r1, 0x1F, null);
        J j5 = this.i();
        A.checkNotNullExpressionValue(j5.popupMenuOpenCloseCommentInput, "popupMenuOpenCloseCommentInput");
        r r2 = new r(this, 2);
        ViewKt.onClick$default(j5.popupMenuOpenCloseCommentInput, 0L, 0, false, false, false, r2, 0x1F, null);
        J j6 = this.i();
        A.checkNotNullExpressionValue(j6.popupMenuButtonEdit, "popupMenuButtonEdit");
        r r3 = new r(this, 3);
        ViewKt.onClick$default(j6.popupMenuButtonEdit, 0L, 0, false, false, false, r3, 0x1F, null);
        J j7 = this.i();
        A.checkNotNullExpressionValue(j7.popupMenuButtonDelete, "popupMenuButtonDelete");
        r r4 = new r(this, 4);
        ViewKt.onClick$default(j7.popupMenuButtonDelete, 0L, 0, false, false, false, r4, 0x1F, null);
        J j8 = this.i();
        A.checkNotNullExpressionValue(j8.popupMenuButtonReport, "popupMenuButtonReport");
        r r5 = new r(this, 5);
        ViewKt.onClick$default(j8.popupMenuButtonReport, 0L, 0, false, false, false, r5, 0x1F, null);
        J j9 = this.i();
        A.checkNotNullExpressionValue(j9.popupMenuButtonBlock, "popupMenuButtonBlock");
        r r6 = new r(this, 6);
        ViewKt.onClick$default(j9.popupMenuButtonBlock, 0L, 0, false, false, false, r6, 0x1F, null);
        J j10 = this.i();
        A.checkNotNullExpressionValue(j10.popupMenuButtonMode, "popupMenuButtonMode");
        r r7 = new r(this, 7);
        ViewKt.onClick$default(j10.popupMenuButtonMode, 0L, 0, false, false, false, r7, 0x1F, null);
    }
}

