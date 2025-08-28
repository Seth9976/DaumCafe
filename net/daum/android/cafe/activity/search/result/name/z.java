package net.daum.android.cafe.activity.search.result.name;

import kotlin.jvm.internal.s;
import net.daum.android.cafe.activity.search.result.post.SearchResultType;
import net.daum.android.cafe.v5.domain.model.FanCafeSupportModel;
import net.daum.android.cafe.v5.domain.model.GameCafeSupportModel;
import net.daum.android.cafe.v5.domain.model.PopularCafeSupportModel;
import net.daum.android.cafe.v5.domain.model.SearchedNameModel.CafeName;
import net.daum.android.cafe.v5.presentation.base.a;

public final class z implements a {
    public z(s s0) {
        super();
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.a
    public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
        return this.from(((CafeName)a0));
    }

    public A from(CafeName searchedNameModel$CafeName0) {
        kotlin.jvm.internal.A.checkNotNullParameter(searchedNameModel$CafeName0, "model");
        String s = searchedNameModel$CafeName0.getGrpId();
        String s1 = searchedNameModel$CafeName0.getGrpName();
        String s2 = searchedNameModel$CafeName0.getGrpCode();
        int v = searchedNameModel$CafeName0.getRanking();
        int v1 = searchedNameModel$CafeName0.getMemberCount();
        String s3 = searchedNameModel$CafeName0.getGrpDesc();
        String s4 = searchedNameModel$CafeName0.getRegDate();
        String s5 = searchedNameModel$CafeName0.getProfileImage();
        FanCafeSupportModel fanCafeSupportModel0 = searchedNameModel$CafeName0.getFanCafeSupport();
        d d0 = null;
        b b0 = fanCafeSupportModel0 == null ? null : b.Companion.from(fanCafeSupportModel0);
        PopularCafeSupportModel popularCafeSupportModel0 = searchedNameModel$CafeName0.getPopularCafeSupport();
        k k0 = popularCafeSupportModel0 == null ? null : k.Companion.from(popularCafeSupportModel0);
        GameCafeSupportModel gameCafeSupportModel0 = searchedNameModel$CafeName0.getGameCafeSupport();
        if(gameCafeSupportModel0 != null) {
            d0 = d.Companion.from(gameCafeSupportModel0);
        }
        return new A(s, s1, s2, v, v1, s3, s4, s5, b0, k0, d0, SearchResultType.Companion.from(searchedNameModel$CafeName0.getType()), searchedNameModel$CafeName0.isFanCafe(), searchedNameModel$CafeName0.isGameCafe(), searchedNameModel$CafeName0.isPopularCafe());
    }
}

