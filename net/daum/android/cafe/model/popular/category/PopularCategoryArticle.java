package net.daum.android.cafe.model.popular.category;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001D\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001A\u00020\u0003HÆ\u0003J\u000F\u0010\u000E\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000F\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\u000E\b\u0002\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001A\u00020\u00112\b\u0010\u0012\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001A\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001A\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\f¨\u0006\u0017"}, d2 = {"Lnet/daum/android/cafe/model/popular/category/PopularCategoryArticle;", "", "category", "Lnet/daum/android/cafe/model/popular/category/Category;", "articles", "", "Lnet/daum/android/cafe/model/popular/category/Article;", "<init>", "(Lnet/daum/android/cafe/model/popular/category/Category;Ljava/util/List;)V", "getCategory", "()Lnet/daum/android/cafe/model/popular/category/Category;", "getArticles", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class PopularCategoryArticle {
    public static final int $stable = 8;
    private final List articles;
    private final Category category;

    public PopularCategoryArticle(Category category0, List list0) {
        A.checkNotNullParameter(category0, "category");
        A.checkNotNullParameter(list0, "articles");
        super();
        this.category = category0;
        this.articles = list0;
    }

    public final Category component1() {
        return this.category;
    }

    public final List component2() {
        return this.articles;
    }

    public final PopularCategoryArticle copy(Category category0, List list0) {
        A.checkNotNullParameter(category0, "category");
        A.checkNotNullParameter(list0, "articles");
        return new PopularCategoryArticle(category0, list0);
    }

    public static PopularCategoryArticle copy$default(PopularCategoryArticle popularCategoryArticle0, Category category0, List list0, int v, Object object0) {
        if((v & 1) != 0) {
            category0 = popularCategoryArticle0.category;
        }
        if((v & 2) != 0) {
            list0 = popularCategoryArticle0.articles;
        }
        return popularCategoryArticle0.copy(category0, list0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof PopularCategoryArticle)) {
            return false;
        }
        return A.areEqual(this.category, ((PopularCategoryArticle)object0).category) ? A.areEqual(this.articles, ((PopularCategoryArticle)object0).articles) : false;
    }

    public final List getArticles() {
        return this.articles;
    }

    public final Category getCategory() {
        return this.category;
    }

    @Override
    public int hashCode() {
        return this.articles.hashCode() + this.category.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "PopularCategoryArticle(category=" + this.category + ", articles=" + this.articles + ")";
    }
}

