package net.daum.android.cafe.v5.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;
import net.daum.android.cafe.v5.domain.model.home.HomeTrendKeywordItemModel;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000B\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000F\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\b\u001A\u00020\tJ\t\u0010\n\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\u000B\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001A\u00020\t2\b\u0010\r\u001A\u0004\u0018\u00010\u000EHÖ\u0003J\t\u0010\u000F\u001A\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001A\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/SearchMainModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "trendKeyword", "Lnet/daum/android/cafe/v5/domain/model/home/HomeTrendKeywordItemModel;", "<init>", "(Lnet/daum/android/cafe/v5/domain/model/home/HomeTrendKeywordItemModel;)V", "getTrendKeyword", "()Lnet/daum/android/cafe/v5/domain/model/home/HomeTrendKeywordItemModel;", "isTrendKeywordEmpty", "", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class SearchMainModel implements a {
    public static final int $stable = 8;
    private final HomeTrendKeywordItemModel trendKeyword;

    public SearchMainModel(HomeTrendKeywordItemModel homeTrendKeywordItemModel0) {
        A.checkNotNullParameter(homeTrendKeywordItemModel0, "trendKeyword");
        super();
        this.trendKeyword = homeTrendKeywordItemModel0;
    }

    public final HomeTrendKeywordItemModel component1() {
        return this.trendKeyword;
    }

    public final SearchMainModel copy(HomeTrendKeywordItemModel homeTrendKeywordItemModel0) {
        A.checkNotNullParameter(homeTrendKeywordItemModel0, "trendKeyword");
        return new SearchMainModel(homeTrendKeywordItemModel0);
    }

    public static SearchMainModel copy$default(SearchMainModel searchMainModel0, HomeTrendKeywordItemModel homeTrendKeywordItemModel0, int v, Object object0) {
        if((v & 1) != 0) {
            homeTrendKeywordItemModel0 = searchMainModel0.trendKeyword;
        }
        return searchMainModel0.copy(homeTrendKeywordItemModel0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof SearchMainModel ? A.areEqual(this.trendKeyword, ((SearchMainModel)object0).trendKeyword) : false;
    }

    public final HomeTrendKeywordItemModel getTrendKeyword() {
        return this.trendKeyword;
    }

    @Override
    public int hashCode() {
        return this.trendKeyword.hashCode();
    }

    public final boolean isTrendKeywordEmpty() {
        return this.trendKeyword.getSearchTerms().isEmpty();
    }

    @Override
    public String toString() {
        return "SearchMainModel(trendKeyword=" + this.trendKeyword + ")";
    }
}

