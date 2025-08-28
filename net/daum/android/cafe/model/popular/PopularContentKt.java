package net.daum.android.cafe.model.popular;

import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.article.ArticleMeta;

@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001A\u0012\u0010\u0000\u001A\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001A\u00020\u0004¨\u0006\u0005"}, d2 = {"toArticleMeta", "Lnet/daum/android/cafe/model/article/ArticleMeta;", "Lnet/daum/android/cafe/model/popular/PopularContent;", "category", "Lnet/daum/android/cafe/model/popular/PopularCategory;", "app_prodRelease"}, k = 2, mv = {2, 2, 0}, xi = 0x30)
public final class PopularContentKt {
    public static final ArticleMeta toArticleMeta(PopularContent popularContent0, PopularCategory popularCategory0) {
        A.checkNotNullParameter(popularContent0, "<this>");
        A.checkNotNullParameter(popularCategory0, "category");
        return new ArticleMeta(popularContent0.getGrpcode(), popularContent0.getFldid(), popularContent0.getDataid(), popularCategory0.getType(), popularCategory0.getId());
    }
}

