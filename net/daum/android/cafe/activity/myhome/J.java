package net.daum.android.cafe.activity.myhome;

import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.cafe.CafeActivity;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.t;
import net.daum.android.cafe.favorite.FavoriteState;
import net.daum.android.cafe.favorite.FavoriteToggleType;
import net.daum.android.cafe.favorite.a;
import net.daum.android.cafe.model.FavoriteFolder;
import ua.b;

public final class j implements b {
    public final l a;

    public j(l l0) {
        super();
        this.a = l0;
    }

    @Override  // ua.b
    public void onBoardImageClick(FavoriteFolder favoriteFolder0) {
        A.checkNotNullParameter(favoriteFolder0, "item");
        t.click$default(Section.top, Page.my_cafe, Layer.cafe_profile, null, null, null, 56, null);
        Context context0 = this.a.requireContext();
        A.checkNotNullExpressionValue(context0, "requireContext(...)");
        CafeActivity.Companion.intent(context0).grpCode(favoriteFolder0.getGrpcode()).navigationTitle(favoriteFolder0.getGrpname()).start();
    }

    @Override  // ua.b
    public void onBoardLayoutClick(FavoriteFolder favoriteFolder0) {
        A.checkNotNullParameter(favoriteFolder0, "item");
        boolean z = A.areEqual("Q", favoriteFolder0.getFldtype());
        l l0 = this.a;
        if(z) {
            l.access$startScheduleActivity(l0, favoriteFolder0.getGrpcode(), favoriteFolder0.getFldid(), favoriteFolder0.getFldname());
        }
        else {
            l.access$startCafeBoardActivity(l0, favoriteFolder0.getGrpcode(), favoriteFolder0.getFldid());
        }
        t.click$default(Section.top, Page.my_cafe, Layer.favorite_board_title, null, null, null, 56, null);
    }

    @Override  // ua.b
    public void onEditClick(int v) {
        l l0 = this.a;
        if(v <= 100) {
            t.click$default(Section.top, Page.my_cafe, Layer.boards_order_edit_btn, null, null, null, 56, null);
            l.access$getEditMyBoardResult$p(l0).launch(new Intent(l0.getContext(), EditMyBoardActivity.class));
            return;
        }
        l.access$showEditOverMaxMessage(l0);
    }

    @Override  // ua.b
    public void onFavoriteClick(FavoriteFolder favoriteFolder0, FavoriteState favoriteState0) {
        A.checkNotNullParameter(favoriteFolder0, "item");
        A.checkNotNullParameter(favoriteState0, "beforeState");
        String s = favoriteFolder0.getGrpcode();
        A.checkNotNullExpressionValue(s, "getGrpcode(...)");
        String s1 = favoriteFolder0.getGrpid();
        A.checkNotNullExpressionValue(s1, "getGrpid(...)");
        String s2 = favoriteFolder0.getFldid();
        A.checkNotNullExpressionValue(s2, "getFldid(...)");
        a a0 = new a(favoriteState0, FavoriteToggleType.Favorite, s, s1, s2);
        l.access$onRequestBoardFavoriteAction(this.a, a0);
        t.click$default(Section.top, Page.my_cafe, Layer.board_favorite_btn_2, null, null, null, 56, null);
    }

    @Override  // ua.b
    public void onOpenSwipeLayout(FavoriteFolder favoriteFolder0) {
        A.checkNotNullParameter(favoriteFolder0, "item");
        this.a.getView().openSwipeItem(favoriteFolder0);
    }

    @Override  // ua.b
    public void onSubscribeClick(FavoriteFolder favoriteFolder0, FavoriteState favoriteState0) {
        A.checkNotNullParameter(favoriteFolder0, "item");
        A.checkNotNullParameter(favoriteState0, "beforeState");
        String s = favoriteFolder0.getGrpcode();
        A.checkNotNullExpressionValue(s, "getGrpcode(...)");
        String s1 = favoriteFolder0.getGrpid();
        A.checkNotNullExpressionValue(s1, "getGrpid(...)");
        String s2 = favoriteFolder0.getFldid();
        A.checkNotNullExpressionValue(s2, "getFldid(...)");
        a a0 = new a(favoriteState0, FavoriteToggleType.Subscribe, s, s1, s2);
        l.access$onRequestBoardFavoriteAction(this.a, a0);
        t.click$default(Section.top, Page.my_cafe, Layer.board_noti_btn, null, null, null, 56, null);
    }
}

