package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info;

import android.content.Context;
import android.view.MenuItem;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.c;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.util.H;
import net.daum.android.cafe.v5.presentation.base.i;
import net.daum.android.cafe.v5.presentation.model.OcafeProfileInfo;
import r.j1;

public final class g implements c, j1 {
    public final OcafeProfileInfoFragment b;

    public g(OcafeProfileInfoFragment ocafeProfileInfoFragment0) {
        this.b = ocafeProfileInfoFragment0;
        super();
    }

    @Override  // androidx.activity.result.c
    public void onActivityResult(Object object0) {
        A.checkNotNullParameter(((ActivityResult)object0), "it");
        this.b.m().fetchProfileInfo();
    }

    @Override  // r.j1
    public boolean onMenuItemClick(MenuItem menuItem0) {
        int v = menuItem0.getItemId();
        OcafeProfileInfoFragment ocafeProfileInfoFragment0 = this.b;
        if(v == T0.menu_copy_profile_id) {
            Context context0 = ocafeProfileInfoFragment0.requireContext();
            A.checkNotNullExpressionValue(context0, "requireContext(...)");
            OcafeProfileInfo ocafeProfileInfo0 = (OcafeProfileInfo)((i)ocafeProfileInfoFragment0.m().getProfileInfo()).getValue();
            H.copy(context0, (ocafeProfileInfo0 == null ? null : ocafeProfileInfo0.getProfileId()), Z0.chat_message_action_copy_done);
            return true;
        }
        if(v == T0.menu_delete_profile) {
            ocafeProfileInfoFragment0.m().deleteProfileForDebug();
            return true;
        }
        if(v == T0.menu_hide_profile) {
            ocafeProfileInfoFragment0.m().hideUserProfileForAdmin();
            return true;
        }
        if(v == T0.menu_restore_hide_profile) {
            ocafeProfileInfoFragment0.m().restoreHideUserProfileForAdmin();
        }
        return true;
    }
}

