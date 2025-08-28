package net.daum.android.cafe.model.popular.category;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.RequestResult;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u000B\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001D\u0012\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000F\u0010\r\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000E\u001A\u00020\u0006HÆ\u0003J#\u0010\u000F\u001A\u00020\u00002\u000E\b\u0002\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u0006HÆ\u0001J\u0013\u0010\u0010\u001A\u00020\u00062\b\u0010\u0011\u001A\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001A\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001A\u00020\u0016HÖ\u0001R\u0017\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\f¨\u0006\u0017"}, d2 = {"Lnet/daum/android/cafe/model/popular/category/PopularCategoryArticleResult;", "Lnet/daum/android/cafe/model/RequestResult;", "popularCategoryArticles", "", "Lnet/daum/android/cafe/model/popular/category/PopularCategoryArticle;", "viewCommentCnt", "", "<init>", "(Ljava/util/List;Z)V", "getPopularCategoryArticles", "()Ljava/util/List;", "getViewCommentCnt", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class PopularCategoryArticleResult extends RequestResult {
    public static final int $stable = 8;
    private final List popularCategoryArticles;
    private final boolean viewCommentCnt;

    public PopularCategoryArticleResult(List list0, boolean z) {
        A.checkNotNullParameter(list0, "popularCategoryArticles");
        super();
        this.popularCategoryArticles = list0;
        this.viewCommentCnt = z;
    }

    public final List component1() {
        return this.popularCategoryArticles;
    }

    public final boolean component2() {
        return this.viewCommentCnt;
    }

    public final PopularCategoryArticleResult copy(List list0, boolean z) {
        A.checkNotNullParameter(list0, "popularCategoryArticles");
        return new PopularCategoryArticleResult(list0, z);
    }

    public static PopularCategoryArticleResult copy$default(PopularCategoryArticleResult popularCategoryArticleResult0, List list0, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            list0 = popularCategoryArticleResult0.popularCategoryArticles;
        }
        if((v & 2) != 0) {
            z = popularCategoryArticleResult0.viewCommentCnt;
        }
        return popularCategoryArticleResult0.copy(list0, z);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof PopularCategoryArticleResult)) {
            return false;
        }
        return A.areEqual(this.popularCategoryArticles, ((PopularCategoryArticleResult)object0).popularCategoryArticles) ? this.viewCommentCnt == ((PopularCategoryArticleResult)object0).viewCommentCnt : false;
    }

    public final List getPopularCategoryArticles() {
        return this.popularCategoryArticles;
    }

    public final boolean getViewCommentCnt() {
        return this.viewCommentCnt;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.viewCommentCnt) + this.popularCategoryArticles.hashCode() * 0x1F;
    }

    @Override  // net.daum.android.cafe.model.RequestResult
    public String toString() {
        return "PopularCategoryArticleResult(popularCategoryArticles=" + this.popularCategoryArticles + ", viewCommentCnt=" + this.viewCommentCnt + ")";
    }
}

