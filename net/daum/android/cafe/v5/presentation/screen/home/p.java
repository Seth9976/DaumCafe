package net.daum.android.cafe.v5.presentation.screen.home;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.home.HomeRecommendFanCafeItem.StarArticle;

public final class p extends r {
    public static final int $stable = 8;
    public final StarArticle a;

    public p(StarArticle homeRecommendFanCafeItem$StarArticle0) {
        A.checkNotNullParameter(homeRecommendFanCafeItem$StarArticle0, "article");
        super(null);
        this.a = homeRecommendFanCafeItem$StarArticle0;
    }

    public final StarArticle component1() {
        return this.a;
    }

    public final p copy(StarArticle homeRecommendFanCafeItem$StarArticle0) {
        A.checkNotNullParameter(homeRecommendFanCafeItem$StarArticle0, "article");
        return new p(homeRecommendFanCafeItem$StarArticle0);
    }

    public static p copy$default(p p0, StarArticle homeRecommendFanCafeItem$StarArticle0, int v, Object object0) {
        if((v & 1) != 0) {
            homeRecommendFanCafeItem$StarArticle0 = p0.a;
        }
        return p0.copy(homeRecommendFanCafeItem$StarArticle0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof p ? A.areEqual(this.a, ((p)object0).a) : false;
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
        return "GoFanCafeArticle(article=" + this.a + ")";
    }
}

