package net.daum.android.cafe.v5.presentation.screen.home;

import U7.a;
import U7.l;
import Vc.f0;
import android.content.Context;
import android.content.Intent;
import kotlin.L;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.extension.n;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.TiaraSectionKt;
import net.daum.android.cafe.v5.presentation.model.home.HomeRecommendFanCafeItem.StarArticle;
import net.daum.android.cafe.v5.presentation.model.home.HomeTrendKeywordItem;
import net.daum.android.cafe.v5.presentation.screen.home.create.HomeCreateActivity;

public final class u implements a {
    public final int b;
    public final Object c;
    public final Object d;

    public u(int v, Object object0, Object object1) {
        this.b = v;
        this.c = object0;
        this.d = object1;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        switch(this.b) {
            case 0: {
                h h0 = ((HomeViewModel)this.c).v.invoke();
                net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.updateTrend.1.1 homeViewModel$updateTrend$1$10 = new net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.updateTrend.1.1(HomeTrendKeywordItem.Companion);
                h h1 = ((HomeViewModel)this.c).mapData(h0, homeViewModel$updateTrend$1$10);
                net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.updateTrend.1.2 homeViewModel$updateTrend$1$20 = new net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.updateTrend.1.2(((HomeViewModel)this.c), ((n)this.d), null);
                return ((HomeViewModel)this.c).onSuccess(h1, homeViewModel$updateTrend$1$20);
            }
            case 1: {
                return net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.checkFanCafeMemberExist.1.invokeSuspend$lambda$0(((HomeViewModel)this.c), ((StarArticle)this.d));
            }
            case 2: {
                return net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.fetch.1.invokeSuspend$lambda$1(((HomeViewModel)this.c), ((s)this.d));
            }
            case 3: {
                Intent intent0 = HomeCreateActivity.Companion.newIntent(((Context)this.d));
                ((HomeFragment)this.c).z.launch(intent0);
                return L.INSTANCE;
            }
            default: {
                ((l)this.c).invoke(f0.INSTANCE);
                TiaraSectionKt.clickCode$default(((net.daum.android.cafe.external.tiara.n)this.d), Layer.login_btn, null, null, null, 14, null);
                return L.INSTANCE;
            }
        }
    }
}

