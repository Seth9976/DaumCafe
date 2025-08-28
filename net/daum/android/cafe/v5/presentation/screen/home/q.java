package net.daum.android.cafe.v5.presentation.screen.home;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.home.HomeRecommendFanCafeItem.StarArticle;

public final class q extends r {
    public static final int $stable = 8;
    public final StarArticle a;

    public q(StarArticle homeRecommendFanCafeItem$StarArticle0) {
        A.checkNotNullParameter(homeRecommendFanCafeItem$StarArticle0, "article");
        super(null);
        this.a = homeRecommendFanCafeItem$StarArticle0;
    }

    public final StarArticle component1() {
        return this.a;
    }

    public final q copy(StarArticle homeRecommendFanCafeItem$StarArticle0) {
        A.checkNotNullParameter(homeRecommendFanCafeItem$StarArticle0, "article");
        return new q(homeRecommendFanCafeItem$StarArticle0);
    }

    public static q copy$default(q q0, StarArticle homeRecommendFanCafeItem$StarArticle0, int v, Object object0) {
        if((v & 1) != 0) {
            homeRecommendFanCafeItem$StarArticle0 = q0.a;
        }
        return q0.copy(homeRecommendFanCafeItem$StarArticle0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof q ? A.areEqual(this.a, ((q)object0).a) : false;
    }

    public final StarArticle getArticle() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return "JoinFanCafe(article=" + this.a + ")";
    }
}

