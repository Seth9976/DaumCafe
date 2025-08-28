package Vc;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.home.HomeRecommendFanCafeItem.StarArticle;

public final class v implements N {
    public static final int $stable = 8;
    public final StarArticle a;

    public v(StarArticle homeRecommendFanCafeItem$StarArticle0) {
        A.checkNotNullParameter(homeRecommendFanCafeItem$StarArticle0, "article");
        super();
        this.a = homeRecommendFanCafeItem$StarArticle0;
    }

    public final StarArticle component1() {
        return this.a;
    }

    public final v copy(StarArticle homeRecommendFanCafeItem$StarArticle0) {
        A.checkNotNullParameter(homeRecommendFanCafeItem$StarArticle0, "article");
        return new v(homeRecommendFanCafeItem$StarArticle0);
    }

    public static v copy$default(v v0, StarArticle homeRecommendFanCafeItem$StarArticle0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            homeRecommendFanCafeItem$StarArticle0 = v0.a;
        }
        return v0.copy(homeRecommendFanCafeItem$StarArticle0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof v ? A.areEqual(this.a, ((v)object0).a) : false;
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

