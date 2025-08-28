package net.daum.android.cafe.activity.cafe.home;

import S9.c;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.model.CafeDataModel;
import net.daum.android.cafe.model.CafeInfo;
import net.daum.android.cafe.model.FanCafe;

public final class k implements i {
    public static final int $stable = 8;
    public final s a;
    public final r b;
    public final CafeDataModel c;
    public final CafeInfo d;
    public final FanCafe e;

    public k(s s0, r r0, CafeDataModel cafeDataModel0) {
        A.checkNotNullParameter(s0, "view");
        A.checkNotNullParameter(r0, "repository");
        A.checkNotNullParameter(cafeDataModel0, "cafeDataModel");
        super();
        this.a = s0;
        this.b = r0;
        this.c = cafeDataModel0;
        CafeInfo cafeInfo0 = cafeDataModel0.getCafeInfo();
        this.d = cafeInfo0;
        this.e = cafeInfo0.getFanCafeInfo();
    }

    @Override  // net.daum.android.cafe.activity.cafe.home.i
    public void clickAlarm() {
        CafeDataModel cafeDataModel0 = this.c;
        boolean z = cafeDataModel0.isGuest();
        s s0 = this.a;
        if(z) {
            String s1 = this.d.getGrpcode();
            A.checkNotNullExpressionValue(s1, "getGrpcode(...)");
            s0.showJoinDialog(s1);
            return;
        }
        s0.showDialogSelectAlarmType(cafeDataModel0);
    }

    @Override  // net.daum.android.cafe.activity.cafe.home.i
    public void clickInvite() {
        String s = this.c.getCafeInfo().getGrpcode();
        A.checkNotNullExpressionValue(s, "getGrpcode(...)");
        String s1 = this.c.getCafeInfo().getName();
        A.checkNotNullExpressionValue(s1, "getName(...)");
        String s2 = this.c.getMember().getName();
        A.checkNotNullExpressionValue(s2, "getName(...)");
        this.a.showDialogSelectInviteType(s, s1, s2, this.c.getIconImage());
    }

    @Override  // net.daum.android.cafe.activity.cafe.home.i
    public void clickShortcut() {
        String s = this.c.getMember().getUserid();
        A.checkNotNullExpressionValue(s, "getUserid(...)");
        this.b.updateCountCreateShortcut(s);
        String s1 = this.d.getGrpcode();
        A.checkNotNullExpressionValue(s1, "getGrpcode(...)");
        String s2 = this.d.getName();
        A.checkNotNullExpressionValue(s2, "getName(...)");
        this.a.createShortcut(s1, s2, this.c.getIconImage());
    }

    @Override  // net.daum.android.cafe.activity.cafe.home.i
    public void onViewCreated() {
        int v1;
        String s1;
        j j0 = new j(this, 0);
        j j1 = new j(this, 1);
        this.b.loadData(j0, j1);
        CafeDataModel cafeDataModel0 = this.c;
        s s0 = this.a;
        s0.setCafeFavorite(cafeDataModel0.isFavorite());
        CafeInfo cafeInfo0 = this.d;
        FanCafe fanCafe0 = this.e;
        if(cafeInfo0.useCheerWidget()) {
            A.checkNotNull(fanCafe0);
            s1 = fanCafe0.getCheerWidget().getBgImage();
        }
        else {
            s1 = cafeDataModel0.getHomeImage();
        }
        A.checkNotNull(s1);
        s0.setBackgroundImage(s1);
        int v = 0;
        s0.setGradation(fanCafe0 != null);
        s0.setIconImage(cafeDataModel0.getIconImage());
        boolean z = cafeInfo0.isPopularEmblem();
        boolean z1 = cafeInfo0.isGameEmblem();
        boolean z2 = cafeInfo0.isFanEmblem();
        if(z) {
            v1 = S0.ico_60_popular;
        }
        else if(z1) {
            v1 = S0.ico_60_game;
        }
        else {
            v1 = z2 ? S0.ico_60_fan : S0.ico_60_popular;
        }
        if(z) {
            v = Z0.CafeProfileView_emblem_official_popular_cafe;
        }
        else if(z1) {
            v = Z0.CafeProfileView_emblem_official_game_cafe;
        }
        else if(z2) {
            v = Z0.CafeProfileView_emblem_official_fan_cafe;
        }
        s0.setCafeEmblemArea(z || z1 || z2, v1, v);
        String s2 = cafeInfo0.getName();
        A.checkNotNullExpressionValue(s2, "getName(...)");
        s0.setCafeName(s2);
        s0.setCafeMemberCount(cafeDataModel0.getTotalMember());
        s0.setCafeVisitCount(cafeDataModel0.getCafeStat().getHomeVisitCnt());
        s0.setCafeShortcutCount(cafeDataModel0.getAppMember());
        String s3 = cafeInfo0.getGrpcode();
        A.checkNotNullExpressionValue(s3, "getGrpcode(...)");
        s0.setCafeUrl(s3);
        s0.setCafeOwner(cafeDataModel0.getFounder());
        s0.setCafeRanking(cafeDataModel0.getCafeRankingName(), cafeDataModel0.getRank(), cafeInfo0.getPublic());
        String s4 = cafeInfo0.getParentCategoryName();
        A.checkNotNullExpressionValue(s4, "getParentCategoryName(...)");
        String s5 = cafeInfo0.getCategoryName();
        A.checkNotNullExpressionValue(s5, "getCategoryName(...)");
        s0.setCafeCategory(s4, s5);
        s0.setIntroduction(cafeDataModel0.getCafeDesc());
        s0.setCafeCompanyInfo(cafeDataModel0.getCafeBizInfo());
        s0.showExit(!cafeDataModel0.isGuest());
    }

    @Override  // net.daum.android.cafe.activity.cafe.home.i
    public void requestCafeExit() {
        j j0 = new j(this, 2);
        j j1 = new j(this, 3);
        this.b.deleteCafe(j0, j1);
    }

    @Override  // net.daum.android.cafe.activity.cafe.home.i
    public void setCafeFavorite(boolean z) {
        c c0 = new c(this, z, 1);
        j j0 = new j(this, 4);
        this.b.setFavoriteCafe(z, c0, j0);
    }
}

