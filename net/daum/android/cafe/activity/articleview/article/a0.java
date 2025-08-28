package net.daum.android.cafe.activity.articleview.article;

import com.google.common.base.z;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.Article;

public final class a0 implements g0 {
    public static final int $stable = 8;
    public final ArticleViewType a;
    public final Article b;
    public final boolean c;

    public a0(ArticleViewType articleViewType0, Article article0, boolean z) {
        A.checkNotNullParameter(articleViewType0, "viewType");
        A.checkNotNullParameter(article0, "article");
        super();
        this.a = articleViewType0;
        this.b = article0;
        this.c = z;
    }

    public final ArticleViewType component1() {
        return this.a;
    }

    public final Article component2() {
        return this.b;
    }

    public final boolean component3() {
        return this.c;
    }

    public final a0 copy(ArticleViewType articleViewType0, Article article0, boolean z) {
        A.checkNotNullParameter(articleViewType0, "viewType");
        A.checkNotNullParameter(article0, "article");
        return new a0(articleViewType0, article0, z);
    }

    public static a0 copy$default(a0 a00, ArticleViewType articleViewType0, Article article0, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            articleViewType0 = a00.a;
        }
        if((v & 2) != 0) {
            article0 = a00.b;
        }
        if((v & 4) != 0) {
            z = a00.c;
        }
        return a00.copy(articleViewType0, article0, z);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof a0)) {
            return false;
        }
        if(this.a != ((a0)object0).a) {
            return false;
        }
        return A.areEqual(this.b, ((a0)object0).b) ? this.c == ((a0)object0).c : false;
    }

    public final Article getArticle() {
        return this.b;
    }

    public final ArticleViewType getViewType() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.c) + (this.b.hashCode() + this.a.hashCode() * 0x1F) * 0x1F;
    }

    public final boolean isNightMode() {
        return this.c;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("ShowMoreDialog(viewType=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", article=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", isNightMode=");
        return z.l(stringBuilder0, this.c, ")");
    }
}

