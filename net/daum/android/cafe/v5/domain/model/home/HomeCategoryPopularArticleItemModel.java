package net.daum.android.cafe.v5.domain.model.home;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001D\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001A\u00020\u0003HÆ\u0003J\u000F\u0010\u000E\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000F\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\u000E\b\u0002\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001A\u00020\u00112\b\u0010\u0012\u001A\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001A\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\f¨\u0006\u0017"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/home/HomeCategoryPopularArticleItemModel;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeItemModel;", "date", "", "articles", "", "Lnet/daum/android/cafe/v5/domain/model/home/HomeCategoryPopularArticleModel;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getDate", "()Ljava/lang/String;", "getArticles", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class HomeCategoryPopularArticleItemModel implements HomeItemModel {
    public static final int $stable = 8;
    private final List articles;
    private final String date;

    public HomeCategoryPopularArticleItemModel(String s, List list0) {
        A.checkNotNullParameter(s, "date");
        A.checkNotNullParameter(list0, "articles");
        super();
        this.date = s;
        this.articles = list0;
    }

    public final String component1() {
        return this.date;
    }

    public final List component2() {
        return this.articles;
    }

    public final HomeCategoryPopularArticleItemModel copy(String s, List list0) {
        A.checkNotNullParameter(s, "date");
        A.checkNotNullParameter(list0, "articles");
        return new HomeCategoryPopularArticleItemModel(s, list0);
    }

    public static HomeCategoryPopularArticleItemModel copy$default(HomeCategoryPopularArticleItemModel homeCategoryPopularArticleItemModel0, String s, List list0, int v, Object object0) {
        if((v & 1) != 0) {
            s = homeCategoryPopularArticleItemModel0.date;
        }
        if((v & 2) != 0) {
            list0 = homeCategoryPopularArticleItemModel0.articles;
        }
        return homeCategoryPopularArticleItemModel0.copy(s, list0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof HomeCategoryPopularArticleItemModel)) {
            return false;
        }
        return A.areEqual(this.date, ((HomeCategoryPopularArticleItemModel)object0).date) ? A.areEqual(this.articles, ((HomeCategoryPopularArticleItemModel)object0).articles) : false;
    }

    public final List getArticles() {
        return this.articles;
    }

    public final String getDate() {
        return this.date;
    }

    @Override
    public int hashCode() {
        return this.articles.hashCode() + this.date.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "HomeCategoryPopularArticleItemModel(date=" + this.date + ", articles=" + this.articles + ")";
    }
}

