package net.daum.android.cafe.v5.presentation.screen.drawer;

import U7.l;
import android.content.Context;
import android.content.Intent;
import kotlin.L;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.favorite.FavoriteState;
import net.daum.android.cafe.favorite.FavoriteToggleType;
import net.daum.android.cafe.v5.presentation.model.OcafeProfile;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.OcafeProfileCreateOrEditActivity;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.OcafeProfileActivity;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.list.OcafeProfileListActivity;
import net.daum.android.cafe.v5.presentation.screen.otable.OcafeFavoriteViewModel;

public final class r implements l {
    public final int b;
    public final OcafeDrawerFragment c;

    public r(OcafeDrawerFragment ocafeDrawerFragment0, int v) {
        this.b = v;
        this.c = ocafeDrawerFragment0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        if(this.b != 0) {
            A.checkNotNullParameter(((n)object0), "action");
            boolean z = A.areEqual(((n)object0), d.INSTANCE);
            OcafeDrawerFragment ocafeDrawerFragment0 = this.c;
            if(z) {
                ocafeDrawerFragment0.p();
                return L.INSTANCE;
            }
            if(((n)object0) instanceof e) {
                OcafeProfile ocafeProfile0 = ((e)(((n)object0))).getProfile();
                ocafeDrawerFragment0.getClass();
                Context context0 = ocafeDrawerFragment0.requireContext();
                A.checkNotNullExpressionValue(context0, "requireContext(...)");
                Intent intent0 = OcafeProfileCreateOrEditActivity.Companion.newIntentForEdit(context0, ocafeProfile0);
                ocafeDrawerFragment0.y.launch(intent0);
                ocafeDrawerFragment0.p();
                CafeBaseFragment.clickCode$default(ocafeDrawerFragment0, Layer.edit_profile_btn, null, null, null, 14, null);
                return L.INSTANCE;
            }
            if(((n)object0) instanceof g) {
                long v = ((g)(((n)object0))).getTableId();
                ocafeDrawerFragment0.p();
                CafeBaseFragment.clickCode$default(ocafeDrawerFragment0, Layer.table_title, null, null, null, 14, null);
                ocafeDrawerFragment0.q().selectTable(v);
                return L.INSTANCE;
            }
            if(A.areEqual(((n)object0), h.INSTANCE)) {
                ocafeDrawerFragment0.getClass();
                Context context1 = ocafeDrawerFragment0.requireContext();
                A.checkNotNullExpressionValue(context1, "requireContext(...)");
                Intent intent1 = OcafeProfileListActivity.Companion.newIntent(context1);
                ocafeDrawerFragment0.z.launch(intent1);
                CafeBaseFragment.clickCode$default(ocafeDrawerFragment0, Layer.all_profile_btn, null, null, null, 14, null);
                return L.INSTANCE;
            }
            if(((n)object0) instanceof i) {
                OcafeProfile ocafeProfile1 = ((i)(((n)object0))).getProfile();
                ocafeDrawerFragment0.getClass();
                Context context2 = ocafeDrawerFragment0.requireContext();
                A.checkNotNullExpressionValue(context2, "requireContext(...)");
                Intent intent2 = net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.d.newIntent$default(OcafeProfileActivity.Companion, context2, ocafeProfile1.getProfileId(), null, 4, null);
                ocafeDrawerFragment0.y.launch(intent2);
                ocafeDrawerFragment0.p();
                CafeBaseFragment.clickCode$default(ocafeDrawerFragment0, Layer.member_profile_3, null, null, null, 14, null);
                return L.INSTANCE;
            }
            if(A.areEqual(((n)object0), j.INSTANCE)) {
                OcafeDrawerFragment.fetchProfileData$default(ocafeDrawerFragment0, null, false, 3, null);
                return L.INSTANCE;
            }
            if(((n)object0) instanceof net.daum.android.cafe.v5.presentation.screen.drawer.l) {
                ocafeDrawerFragment0.q().setSideMenuFoldState(((net.daum.android.cafe.v5.presentation.screen.drawer.l)(((n)object0))).getSection(), ((net.daum.android.cafe.v5.presentation.screen.drawer.l)(((n)object0))).getCurrentFolded());
                return L.INSTANCE;
            }
            if(((n)object0) instanceof k) {
                long v1 = ((k)(((n)object0))).getTableId();
                FavoriteState favoriteState0 = ((k)(((n)object0))).getCurrentState();
                ocafeDrawerFragment0.getClass();
                net.daum.android.cafe.favorite.k k0 = new net.daum.android.cafe.favorite.k(new net.daum.android.cafe.favorite.e(favoriteState0, FavoriteToggleType.Favorite, v1));
                Context context3 = ocafeDrawerFragment0.requireContext();
                A.checkNotNullExpressionValue(context3, "requireContext(...)");
                k0.checkThenAction(context3, new q(ocafeDrawerFragment0, v1, favoriteState0, 0));
                CafeBaseFragment.clickCode$default(ocafeDrawerFragment0, Layer.table_favorite_btn, null, null, null, 14, null);
                return L.INSTANCE;
            }
            if(((n)object0) instanceof m) {
                long v2 = ((m)(((n)object0))).getTableId();
                FavoriteState favoriteState1 = ((m)(((n)object0))).getCurrentState();
                ocafeDrawerFragment0.getClass();
                ((OcafeFavoriteViewModel)ocafeDrawerFragment0.w.getValue(ocafeDrawerFragment0, OcafeDrawerFragment.A[1])).toggleNewPostAlim(v2, favoriteState1);
                CafeBaseFragment.clickCode$default(ocafeDrawerFragment0, Layer.table_noti_btn, null, null, null, 14, null);
                return L.INSTANCE;
            }
            if(!(((n)object0) instanceof f)) {
                throw new NoWhenBranchMatchedException();
            }
            if(((f)(((n)object0))).getFocused()) {
                CafeBaseFragment.clickCode$default(ocafeDrawerFragment0, Layer.table_search, null, null, null, 14, null);
            }
            return L.INSTANCE;
        }
        return net.daum.android.cafe.v5.presentation.screen.drawer.OcafeDrawerFragment.observeViewModel.2.invokeSuspend$lambda$0(this.c, ((OcafeProfile)object0));
    }
}

