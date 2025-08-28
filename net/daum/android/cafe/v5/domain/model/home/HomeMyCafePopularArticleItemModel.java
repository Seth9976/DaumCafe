package net.daum.android.cafe.v5.domain.model.home;

import androidx.compose.animation.j0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000E\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u001DB-\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0003\u0012\f\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001A\u00020\u0003HÆ\u0003J\u000F\u0010\u0014\u001A\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J7\u0010\u0015\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u00032\u000E\b\u0002\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0016\u001A\u00020\u00172\b\u0010\u0018\u001A\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001A\u001A\u00020\u001BHÖ\u0001J\t\u0010\u001C\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\fR\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\fR\u0017\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010¨\u0006\u001E"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/home/HomeMyCafePopularArticleItemModel;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeItemModel;", "grpId", "", "grpCode", "grpName", "articles", "", "Lnet/daum/android/cafe/v5/domain/model/home/HomeMyCafePopularArticleItemModel$ArticleModel;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getGrpId", "()Ljava/lang/String;", "getGrpCode", "getGrpName", "getArticles", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "ArticleModel", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class HomeMyCafePopularArticleItemModel implements HomeItemModel {
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0016\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\u0003\u0012\u0006\u0010\b\u001A\u00020\u0003\u0012\u0006\u0010\t\u001A\u00020\n\u0012\f\u0010\u000B\u001A\b\u0012\u0004\u0012\u00020\u00030\f¢\u0006\u0004\b\r\u0010\u000EJ\t\u0010\u001A\u001A\u00020\u0003HÆ\u0003J\t\u0010\u001B\u001A\u00020\u0003HÆ\u0003J\t\u0010\u001C\u001A\u00020\u0006HÆ\u0003J\t\u0010\u001D\u001A\u00020\u0003HÆ\u0003J\t\u0010\u001E\u001A\u00020\u0003HÆ\u0003J\t\u0010\u001F\u001A\u00020\nHÆ\u0003J\u000F\u0010 \u001A\b\u0012\u0004\u0012\u00020\u00030\fHÆ\u0003JU\u0010!\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u00062\b\b\u0002\u0010\u0007\u001A\u00020\u00032\b\b\u0002\u0010\b\u001A\u00020\u00032\b\b\u0002\u0010\t\u001A\u00020\n2\u000E\b\u0002\u0010\u000B\u001A\b\u0012\u0004\u0012\u00020\u00030\fHÆ\u0001J\u0013\u0010\"\u001A\u00020#2\b\u0010$\u001A\u0004\u0018\u00010%HÖ\u0003J\t\u0010&\u001A\u00020\nHÖ\u0001J\t\u0010\'\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010R\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0010R\u0011\u0010\b\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u0010R\u0011\u0010\t\u001A\u00020\n¢\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0017R\u0017\u0010\u000B\u001A\b\u0012\u0004\u0012\u00020\u00030\f¢\u0006\b\n\u0000\u001A\u0004\b\u0018\u0010\u0019¨\u0006("}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/home/HomeMyCafePopularArticleItemModel$ArticleModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "grpId", "", "fldId", "dataId", "", "fldName", "name", "commentCount", "", "imageUrls", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;ILjava/util/List;)V", "getGrpId", "()Ljava/lang/String;", "getFldId", "getDataId", "()J", "getFldName", "getName", "getCommentCount", "()I", "getImageUrls", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class ArticleModel implements a {
        public static final int $stable = 8;
        private final int commentCount;
        private final long dataId;
        private final String fldId;
        private final String fldName;
        private final String grpId;
        private final List imageUrls;
        private final String name;

        public ArticleModel(String s, String s1, long v, String s2, String s3, int v1, List list0) {
            A.checkNotNullParameter(s, "grpId");
            A.checkNotNullParameter(s1, "fldId");
            A.checkNotNullParameter(s2, "fldName");
            A.checkNotNullParameter(s3, "name");
            A.checkNotNullParameter(list0, "imageUrls");
            super();
            this.grpId = s;
            this.fldId = s1;
            this.dataId = v;
            this.fldName = s2;
            this.name = s3;
            this.commentCount = v1;
            this.imageUrls = list0;
        }

        public final String component1() {
            return this.grpId;
        }

        public final String component2() {
            return this.fldId;
        }

        public final long component3() {
            return this.dataId;
        }

        public final String component4() {
            return this.fldName;
        }

        public final String component5() {
            return this.name;
        }

        public final int component6() {
            return this.commentCount;
        }

        public final List component7() {
            return this.imageUrls;
        }

        public final ArticleModel copy(String s, String s1, long v, String s2, String s3, int v1, List list0) {
            A.checkNotNullParameter(s, "grpId");
            A.checkNotNullParameter(s1, "fldId");
            A.checkNotNullParameter(s2, "fldName");
            A.checkNotNullParameter(s3, "name");
            A.checkNotNullParameter(list0, "imageUrls");
            return new ArticleModel(s, s1, v, s2, s3, v1, list0);
        }

        public static ArticleModel copy$default(ArticleModel homeMyCafePopularArticleItemModel$ArticleModel0, String s, String s1, long v, String s2, String s3, int v1, List list0, int v2, Object object0) {
            String s4 = (v2 & 1) == 0 ? s : homeMyCafePopularArticleItemModel$ArticleModel0.grpId;
            String s5 = (v2 & 2) == 0 ? s1 : homeMyCafePopularArticleItemModel$ArticleModel0.fldId;
            long v3 = (v2 & 4) == 0 ? v : homeMyCafePopularArticleItemModel$ArticleModel0.dataId;
            String s6 = (v2 & 8) == 0 ? s2 : homeMyCafePopularArticleItemModel$ArticleModel0.fldName;
            String s7 = (v2 & 16) == 0 ? s3 : homeMyCafePopularArticleItemModel$ArticleModel0.name;
            int v4 = (v2 & 0x20) == 0 ? v1 : homeMyCafePopularArticleItemModel$ArticleModel0.commentCount;
            return (v2 & 0x40) == 0 ? homeMyCafePopularArticleItemModel$ArticleModel0.copy(s4, s5, v3, s6, s7, v4, list0) : homeMyCafePopularArticleItemModel$ArticleModel0.copy(s4, s5, v3, s6, s7, v4, homeMyCafePopularArticleItemModel$ArticleModel0.imageUrls);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof ArticleModel)) {
                return false;
            }
            if(!A.areEqual(this.grpId, ((ArticleModel)object0).grpId)) {
                return false;
            }
            if(!A.areEqual(this.fldId, ((ArticleModel)object0).fldId)) {
                return false;
            }
            if(this.dataId != ((ArticleModel)object0).dataId) {
                return false;
            }
            if(!A.areEqual(this.fldName, ((ArticleModel)object0).fldName)) {
                return false;
            }
            if(!A.areEqual(this.name, ((ArticleModel)object0).name)) {
                return false;
            }
            return this.commentCount == ((ArticleModel)object0).commentCount ? A.areEqual(this.imageUrls, ((ArticleModel)object0).imageUrls) : false;
        }

        public final int getCommentCount() {
            return this.commentCount;
        }

        public final long getDataId() {
            return this.dataId;
        }

        public final String getFldId() {
            return this.fldId;
        }

        public final String getFldName() {
            return this.fldName;
        }

        public final String getGrpId() {
            return this.grpId;
        }

        public final List getImageUrls() {
            return this.imageUrls;
        }

        public final String getName() {
            return this.name;
        }

        @Override
        public int hashCode() {
            return this.imageUrls.hashCode() + j0.c(this.commentCount, j0.e(j0.e(androidx.compose.ui.contentcapture.a.c(j0.e(this.grpId.hashCode() * 0x1F, 0x1F, this.fldId), 0x1F, this.dataId), 0x1F, this.fldName), 0x1F, this.name), 0x1F);
        }

        @Override
        public String toString() {
            StringBuilder stringBuilder0 = androidx.compose.ui.contentcapture.a.w("ArticleModel(grpId=", this.grpId, ", fldId=", this.fldId, ", dataId=");
            stringBuilder0.append(this.dataId);
            stringBuilder0.append(", fldName=");
            stringBuilder0.append(this.fldName);
            stringBuilder0.append(", name=");
            stringBuilder0.append(this.name);
            stringBuilder0.append(", commentCount=");
            stringBuilder0.append(this.commentCount);
            stringBuilder0.append(", imageUrls=");
            stringBuilder0.append(this.imageUrls);
            stringBuilder0.append(")");
            return stringBuilder0.toString();
        }
    }

    public static final int $stable = 8;
    private final List articles;
    private final String grpCode;
    private final String grpId;
    private final String grpName;

    public HomeMyCafePopularArticleItemModel(String s, String s1, String s2, List list0) {
        A.checkNotNullParameter(s, "grpId");
        A.checkNotNullParameter(s1, "grpCode");
        A.checkNotNullParameter(s2, "grpName");
        A.checkNotNullParameter(list0, "articles");
        super();
        this.grpId = s;
        this.grpCode = s1;
        this.grpName = s2;
        this.articles = list0;
    }

    public final String component1() {
        return this.grpId;
    }

    public final String component2() {
        return this.grpCode;
    }

    public final String component3() {
        return this.grpName;
    }

    public final List component4() {
        return this.articles;
    }

    public final HomeMyCafePopularArticleItemModel copy(String s, String s1, String s2, List list0) {
        A.checkNotNullParameter(s, "grpId");
        A.checkNotNullParameter(s1, "grpCode");
        A.checkNotNullParameter(s2, "grpName");
        A.checkNotNullParameter(list0, "articles");
        return new HomeMyCafePopularArticleItemModel(s, s1, s2, list0);
    }

    public static HomeMyCafePopularArticleItemModel copy$default(HomeMyCafePopularArticleItemModel homeMyCafePopularArticleItemModel0, String s, String s1, String s2, List list0, int v, Object object0) {
        if((v & 1) != 0) {
            s = homeMyCafePopularArticleItemModel0.grpId;
        }
        if((v & 2) != 0) {
            s1 = homeMyCafePopularArticleItemModel0.grpCode;
        }
        if((v & 4) != 0) {
            s2 = homeMyCafePopularArticleItemModel0.grpName;
        }
        if((v & 8) != 0) {
            list0 = homeMyCafePopularArticleItemModel0.articles;
        }
        return homeMyCafePopularArticleItemModel0.copy(s, s1, s2, list0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof HomeMyCafePopularArticleItemModel)) {
            return false;
        }
        if(!A.areEqual(this.grpId, ((HomeMyCafePopularArticleItemModel)object0).grpId)) {
            return false;
        }
        if(!A.areEqual(this.grpCode, ((HomeMyCafePopularArticleItemModel)object0).grpCode)) {
            return false;
        }
        return A.areEqual(this.grpName, ((HomeMyCafePopularArticleItemModel)object0).grpName) ? A.areEqual(this.articles, ((HomeMyCafePopularArticleItemModel)object0).articles) : false;
    }

    public final List getArticles() {
        return this.articles;
    }

    public final String getGrpCode() {
        return this.grpCode;
    }

    public final String getGrpId() {
        return this.grpId;
    }

    public final String getGrpName() {
        return this.grpName;
    }

    @Override
    public int hashCode() {
        return this.articles.hashCode() + j0.e(j0.e(this.grpId.hashCode() * 0x1F, 0x1F, this.grpCode), 0x1F, this.grpName);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = androidx.compose.ui.contentcapture.a.w("HomeMyCafePopularArticleItemModel(grpId=", this.grpId, ", grpCode=", this.grpCode, ", grpName=");
        stringBuilder0.append(this.grpName);
        stringBuilder0.append(", articles=");
        stringBuilder0.append(this.articles);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }
}

