package net.daum.android.cafe.v5.presentation.screen.home;

import android.content.Context;
import android.content.Intent;
import j.b;
import kotlin.Pair;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.join.JoinActivity;
import net.daum.android.cafe.v5.presentation.model.home.HomeRecommendFanCafeItem.StarArticle;

public final class f extends b {
    public StarArticle a;

    public f() {
        super();
    }

    @Override  // j.b
    public Intent createIntent(Context context0, Object object0) {
        return this.createIntent(context0, ((StarArticle)object0));
    }

    public Intent createIntent(Context context0, StarArticle homeRecommendFanCafeItem$StarArticle0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(homeRecommendFanCafeItem$StarArticle0, "input");
        this.a = homeRecommendFanCafeItem$StarArticle0;
        fa.b b0 = JoinActivity.Companion;
        if(homeRecommendFanCafeItem$StarArticle0 == null) {
            A.throwUninitializedPropertyAccessException("article");
            homeRecommendFanCafeItem$StarArticle0 = null;
        }
        return b0.newIntent(context0, homeRecommendFanCafeItem$StarArticle0.getGrpCode());
    }

    @Override  // j.b
    public Object parseResult(int v, Intent intent0) {
        return this.parseResult(v, intent0);
    }

    public Pair parseResult(int v, Intent intent0) {
        Integer integer0 = v;
        StarArticle homeRecommendFanCafeItem$StarArticle0 = this.a;
        if(homeRecommendFanCafeItem$StarArticle0 == null) {
            A.throwUninitializedPropertyAccessException("article");
            homeRecommendFanCafeItem$StarArticle0 = null;
        }
        return new Pair(integer0, homeRecommendFanCafeItem$StarArticle0);
    }
}

