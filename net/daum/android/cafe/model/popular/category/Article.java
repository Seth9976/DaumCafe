package net.daum.android.cafe.model.popular.category;

import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001A\u00020\u0003HÆ\u0003J\t\u0010\r\u001A\u00020\u0005HÆ\u0003J\u001D\u0010\u000E\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u0005HÆ\u0001J\u0013\u0010\u000F\u001A\u00020\u00102\b\u0010\u0011\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001A\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000B¨\u0006\u0015"}, d2 = {"Lnet/daum/android/cafe/model/popular/category/Article;", "", "cafeName", "", "content", "Lnet/daum/android/cafe/model/popular/category/Content;", "<init>", "(Ljava/lang/String;Lnet/daum/android/cafe/model/popular/category/Content;)V", "getCafeName", "()Ljava/lang/String;", "getContent", "()Lnet/daum/android/cafe/model/popular/category/Content;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class Article {
    public static final int $stable;
    private final String cafeName;
    private final Content content;

    public Article(String s, Content content0) {
        A.checkNotNullParameter(s, "cafeName");
        A.checkNotNullParameter(content0, "content");
        super();
        this.cafeName = s;
        this.content = content0;
    }

    public final String component1() {
        return this.cafeName;
    }

    public final Content component2() {
        return this.content;
    }

    public final Article copy(String s, Content content0) {
        A.checkNotNullParameter(s, "cafeName");
        A.checkNotNullParameter(content0, "content");
        return new Article(s, content0);
    }

    public static Article copy$default(Article article0, String s, Content content0, int v, Object object0) {
        if((v & 1) != 0) {
            s = article0.cafeName;
        }
        if((v & 2) != 0) {
            content0 = article0.content;
        }
        return article0.copy(s, content0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof Article)) {
            return false;
        }
        return A.areEqual(this.cafeName, ((Article)object0).cafeName) ? A.areEqual(this.content, ((Article)object0).content) : false;
    }

    public final String getCafeName() {
        return this.cafeName;
    }

    public final Content getContent() {
        return this.content;
    }

    @Override
    public int hashCode() {
        return this.content.hashCode() + this.cafeName.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "Article(cafeName=" + this.cafeName + ", content=" + this.content + ")";
    }
}

