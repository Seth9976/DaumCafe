package net.daum.android.cafe.v5.domain.model.home;

import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001A\u00020\u0003HÆ\u0003J\t\u0010\r\u001A\u00020\u0005HÆ\u0003J\u001D\u0010\u000E\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u0005HÆ\u0001J\u0013\u0010\u000F\u001A\u00020\u00102\b\u0010\u0011\u001A\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001A\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000B¨\u0006\u0016"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/home/HomeCategoryArticleModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "cafeName", "", "content", "Lnet/daum/android/cafe/v5/domain/model/home/HomeCategoryContentModel;", "<init>", "(Ljava/lang/String;Lnet/daum/android/cafe/v5/domain/model/home/HomeCategoryContentModel;)V", "getCafeName", "()Ljava/lang/String;", "getContent", "()Lnet/daum/android/cafe/v5/domain/model/home/HomeCategoryContentModel;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class HomeCategoryArticleModel implements a {
    public static final int $stable;
    private final String cafeName;
    private final HomeCategoryContentModel content;

    public HomeCategoryArticleModel(String s, HomeCategoryContentModel homeCategoryContentModel0) {
        A.checkNotNullParameter(s, "cafeName");
        A.checkNotNullParameter(homeCategoryContentModel0, "content");
        super();
        this.cafeName = s;
        this.content = homeCategoryContentModel0;
    }

    public final String component1() {
        return this.cafeName;
    }

    public final HomeCategoryContentModel component2() {
        return this.content;
    }

    public final HomeCategoryArticleModel copy(String s, HomeCategoryContentModel homeCategoryContentModel0) {
        A.checkNotNullParameter(s, "cafeName");
        A.checkNotNullParameter(homeCategoryContentModel0, "content");
        return new HomeCategoryArticleModel(s, homeCategoryContentModel0);
    }

    public static HomeCategoryArticleModel copy$default(HomeCategoryArticleModel homeCategoryArticleModel0, String s, HomeCategoryContentModel homeCategoryContentModel0, int v, Object object0) {
        if((v & 1) != 0) {
            s = homeCategoryArticleModel0.cafeName;
        }
        if((v & 2) != 0) {
            homeCategoryContentModel0 = homeCategoryArticleModel0.content;
        }
        return homeCategoryArticleModel0.copy(s, homeCategoryContentModel0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof HomeCategoryArticleModel)) {
            return false;
        }
        return A.areEqual(this.cafeName, ((HomeCategoryArticleModel)object0).cafeName) ? A.areEqual(this.content, ((HomeCategoryArticleModel)object0).content) : false;
    }

    public final String getCafeName() {
        return this.cafeName;
    }

    public final HomeCategoryContentModel getContent() {
        return this.content;
    }

    @Override
    public int hashCode() {
        return this.content.hashCode() + this.cafeName.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "HomeCategoryArticleModel(cafeName=" + this.cafeName + ", content=" + this.content + ")";
    }
}

