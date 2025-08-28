package net.daum.android.cafe.activity.comment;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.ArticleInfo;
import net.daum.android.cafe.model.Comment;

public final class a0 extends k0 {
    public static final int $stable = 8;
    public final Comment a;
    public final ArticleInfo b;

    public a0(Comment comment0, ArticleInfo articleInfo0) {
        A.checkNotNullParameter(comment0, "comment");
        A.checkNotNullParameter(articleInfo0, "articleInfo");
        super(null);
        this.a = comment0;
        this.b = articleInfo0;
    }

    public final Comment component1() {
        return this.a;
    }

    public final ArticleInfo component2() {
        return this.b;
    }

    public final a0 copy(Comment comment0, ArticleInfo articleInfo0) {
        A.checkNotNullParameter(comment0, "comment");
        A.checkNotNullParameter(articleInfo0, "articleInfo");
        return new a0(comment0, articleInfo0);
    }

    public static a0 copy$default(a0 a00, Comment comment0, ArticleInfo articleInfo0, int v, Object object0) {
        if((v & 1) != 0) {
            comment0 = a00.a;
        }
        if((v & 2) != 0) {
            articleInfo0 = a00.b;
        }
        return a00.copy(comment0, articleInfo0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof a0)) {
            return false;
        }
        return A.areEqual(this.a, ((a0)object0).a) ? A.areEqual(this.b, ((a0)object0).b) : false;
    }

    public final ArticleInfo getArticleInfo() {
        return this.b;
    }

    public final Comment getComment() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode() + this.a.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "ShowProfile(comment=" + this.a + ", articleInfo=" + this.b + ")";
    }
}

