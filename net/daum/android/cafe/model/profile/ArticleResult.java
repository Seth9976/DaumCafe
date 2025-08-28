package net.daum.android.cafe.model.profile;

import B.e;
import androidx.compose.animation.j0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.RequestResult;
import net.daum.android.cafe.widget.errorlayout.d;
import r6.c;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\f\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001A\u00020\u0005HÆ\u0003J\u000F\u0010\u0013\u001A\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J-\u0010\u0014\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\u000E\b\u0002\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0015\u001A\u00020\u00162\b\u0010\u0017\u001A\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001A\u00020\u0003HÖ\u0001J\t\u0010\u001A\u001A\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\fR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u000ER\u001C\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010¨\u0006\u001B"}, d2 = {"Lnet/daum/android/cafe/model/profile/ArticleResult;", "Lnet/daum/android/cafe/model/RequestResult;", "totalSize", "", "searchCtx", "", "articleList", "", "Lnet/daum/android/cafe/model/profile/Article;", "<init>", "(ILjava/lang/String;Ljava/util/List;)V", "getTotalSize", "()I", "getSearchCtx", "()Ljava/lang/String;", "getArticleList", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class ArticleResult extends RequestResult {
    public static final int $stable = 8;
    @c("article")
    private final List articleList;
    private final String searchCtx;
    private final int totalSize;

    public ArticleResult(int v, String s, List list0) {
        A.checkNotNullParameter(s, "searchCtx");
        A.checkNotNullParameter(list0, "articleList");
        super();
        this.totalSize = v;
        this.searchCtx = s;
        this.articleList = list0;
    }

    public final int component1() {
        return this.totalSize;
    }

    public final String component2() {
        return this.searchCtx;
    }

    public final List component3() {
        return this.articleList;
    }

    public final ArticleResult copy(int v, String s, List list0) {
        A.checkNotNullParameter(s, "searchCtx");
        A.checkNotNullParameter(list0, "articleList");
        return new ArticleResult(v, s, list0);
    }

    public static ArticleResult copy$default(ArticleResult articleResult0, int v, String s, List list0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = articleResult0.totalSize;
        }
        if((v1 & 2) != 0) {
            s = articleResult0.searchCtx;
        }
        if((v1 & 4) != 0) {
            list0 = articleResult0.articleList;
        }
        return articleResult0.copy(v, s, list0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof ArticleResult)) {
            return false;
        }
        if(this.totalSize != ((ArticleResult)object0).totalSize) {
            return false;
        }
        return A.areEqual(this.searchCtx, ((ArticleResult)object0).searchCtx) ? A.areEqual(this.articleList, ((ArticleResult)object0).articleList) : false;
    }

    public final List getArticleList() {
        return this.articleList;
    }

    public final String getSearchCtx() {
        return this.searchCtx;
    }

    public final int getTotalSize() {
        return this.totalSize;
    }

    @Override
    public int hashCode() {
        return this.articleList.hashCode() + j0.e(this.totalSize * 0x1F, 0x1F, this.searchCtx);
    }

    @Override  // net.daum.android.cafe.model.RequestResult
    public String toString() {
        return d.d(e.w("ArticleResult(totalSize=", this.totalSize, ", searchCtx=", this.searchCtx, ", articleList="), this.articleList, ")");
    }
}

