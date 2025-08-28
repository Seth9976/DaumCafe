package net.daum.android.cafe.v5.presentation.screen.home;

import android.content.Context;
import android.content.Intent;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.c;
import kotlin.Pair;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.cafe.CafeActivity;
import net.daum.android.cafe.activity.homemain.HomeMainActivityViewModel;
import net.daum.android.cafe.extension.y;
import net.daum.android.cafe.v5.presentation.model.home.HomeRecommendFanCafeItem.StarArticle;
import net.daum.android.cafe.widget.cafelayout.tabbar.main.MainTab;

public final class b implements c {
    public final int b;
    public final HomeFragment c;

    public b(HomeFragment homeFragment0, int v) {
        this.b = v;
        this.c = homeFragment0;
        super();
    }

    @Override  // androidx.activity.result.c
    public final void onActivityResult(Object object0) {
        HomeFragment homeFragment0 = this.c;
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(((Pair)object0), "<destruct>");
                StarArticle homeRecommendFanCafeItem$StarArticle0 = (StarArticle)((Pair)object0).component2();
                if(((Number)((Pair)object0).component1()).intValue() == -1) {
                    homeFragment0.getClass();
                    Context context0 = homeFragment0.requireContext();
                    A.checkNotNullExpressionValue(context0, "requireContext(...)");
                    CafeActivity.Companion.intent(context0).grpCode(homeRecommendFanCafeItem$StarArticle0.getGrpCode()).navigationTitle(homeRecommendFanCafeItem$StarArticle0.getGrpName()).start();
                }
                return;
            }
            case 1: {
                A.checkNotNullParameter(((ActivityResult)object0), "it");
                if(((ActivityResult)object0).getResultCode() == -1) {
                    homeFragment0.p().refreshQuickIcons();
                }
                return;
            }
            default: {
                A.checkNotNullParameter(((ActivityResult)object0), "it");
                if(((ActivityResult)object0).getResultCode() == -1) {
                    Intent intent0 = ((ActivityResult)object0).getData();
                    if(intent0 != null) {
                        MainTab mainTab0 = (MainTab)y.getSerializableExtraCompat(intent0, "EXTRA_MOVE_TO_TAB", MainTab.class);
                        if(mainTab0 != null) {
                            ((HomeMainActivityViewModel)homeFragment0.u.getValue()).event(new net.daum.android.cafe.activity.homemain.b(mainTab0));
                        }
                    }
                }
            }
        }
    }
}

