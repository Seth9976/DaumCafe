package net.daum.android.cafe.v5.presentation.model.home;

import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import com.google.common.base.z;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.home.HomeMyCafePopularArticleItemModel.ArticleModel;
import net.daum.android.cafe.v5.domain.model.home.HomeMyCafePopularArticleItemModel;
import net.daum.android.cafe.v5.presentation.model.OcafeImage;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000E\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u001D2\u00020\u0001:\u0002\u001D\u001EB-\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0003\u0012\f\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001A\u00020\u0003HÆ\u0003J\u000F\u0010\u0014\u001A\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J7\u0010\u0015\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u00032\u000E\b\u0002\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0016\u001A\u00020\u00172\b\u0010\u0018\u001A\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001A\u001A\u00020\u001BHÖ\u0001J\t\u0010\u001C\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\fR\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\fR\u0017\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010¨\u0006\u001F"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeMyCafePopularArticleItem;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeItem;", "grpId", "", "grpCode", "grpName", "articles", "", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeMyCafePopularArticleItem$Article;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getGrpId", "()Ljava/lang/String;", "getGrpCode", "getGrpName", "getArticles", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Companion", "Article", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class HomeMyCafePopularArticleItem implements HomeItem {
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0017\n\u0002\u0010\u000B\n\u0002\b\u0005\b\u0087\b\u0018\u0000 &2\u00020\u0001:\u0001&BG\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0003\u0012\u0006\u0010\u0007\u001A\u00020\u0003\u0012\u0006\u0010\b\u001A\u00020\u0003\u0012\u0006\u0010\t\u001A\u00020\n\u0012\u0006\u0010\u000B\u001A\u00020\u0003¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001A\u00020\u0003HÆ\u0003J\t\u0010\u001A\u001A\u00020\u0003HÆ\u0003J\t\u0010\u001B\u001A\u00020\u0003HÆ\u0003J\t\u0010\u001C\u001A\u00020\u0003HÆ\u0003J\t\u0010\u001D\u001A\u00020\u0003HÆ\u0003J\t\u0010\u001E\u001A\u00020\nHÆ\u0003J\t\u0010\u001F\u001A\u00020\u0003HÆ\u0003JY\u0010 \u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u00032\b\b\u0002\u0010\u0006\u001A\u00020\u00032\b\b\u0002\u0010\u0007\u001A\u00020\u00032\b\b\u0002\u0010\b\u001A\u00020\u00032\b\b\u0002\u0010\t\u001A\u00020\n2\b\b\u0002\u0010\u000B\u001A\u00020\u0003HÆ\u0001J\u0013\u0010!\u001A\u00020\"2\b\u0010#\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001A\u00020\nHÖ\u0001J\t\u0010%\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000FR\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u000FR\u0011\u0010\u0005\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u000FR\u0011\u0010\u0006\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u000FR\u0011\u0010\u0007\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u000FR\u0011\u0010\b\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u000FR\u0011\u0010\t\u001A\u00020\n¢\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u0016R\u0011\u0010\u000B\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0017\u0010\u000F¨\u0006\'"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeMyCafePopularArticleItem$Article;", "", "grpId", "", "grpCode", "fldId", "dataId", "fldName", "name", "commentCount", "", "thumbnailImage", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "getGrpId", "()Ljava/lang/String;", "getGrpCode", "getFldId", "getDataId", "getFldName", "getName", "getCommentCount", "()I", "getThumbnailImage", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "toString", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Article {
        @Metadata(d1 = {"\u0000\u001E\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001A\u00020\u00052\u0006\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t¨\u0006\n"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeMyCafePopularArticleItem$Article$Companion;", "", "<init>", "()V", "from", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeMyCafePopularArticleItem$Article;", "grpCode", "", "model", "Lnet/daum/android/cafe/v5/domain/model/home/HomeMyCafePopularArticleItemModel$ArticleModel;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        public static final class Companion {
            private Companion() {
                super();
            }

            public Companion(s s0) {
                this();
            }

            public final Article from(String s, ArticleModel homeMyCafePopularArticleItemModel$ArticleModel0) {
                A.checkNotNullParameter(s, "grpCode");
                A.checkNotNullParameter(homeMyCafePopularArticleItemModel$ArticleModel0, "model");
                String s1 = homeMyCafePopularArticleItemModel$ArticleModel0.getGrpId();
                String s2 = homeMyCafePopularArticleItemModel$ArticleModel0.getFldId();
                String s3 = String.valueOf(homeMyCafePopularArticleItemModel$ArticleModel0.getDataId());
                String s4 = homeMyCafePopularArticleItemModel$ArticleModel0.getFldName();
                String s5 = homeMyCafePopularArticleItemModel$ArticleModel0.getName();
                int v = homeMyCafePopularArticleItemModel$ArticleModel0.getCommentCount();
                String s6 = (String)s0.firstOrNull(homeMyCafePopularArticleItemModel$ArticleModel0.getImageUrls());
                if(s6 == null) {
                    s6 = "";
                }
                return new Article(s1, s, s2, s3, s4, s5, v, new OcafeImage(s6).getSmall());
            }
        }

        public static final int $stable;
        public static final Companion Companion;
        private final int commentCount;
        private final String dataId;
        private final String fldId;
        private final String fldName;
        private final String grpCode;
        private final String grpId;
        private final String name;
        private final String thumbnailImage;

        static {
            Article.Companion = new Companion(null);
        }

        public Article(String s, String s1, String s2, String s3, String s4, String s5, int v, String s6) {
            A.checkNotNullParameter(s, "grpId");
            A.checkNotNullParameter(s1, "grpCode");
            A.checkNotNullParameter(s2, "fldId");
            A.checkNotNullParameter(s3, "dataId");
            A.checkNotNullParameter(s4, "fldName");
            A.checkNotNullParameter(s5, "name");
            A.checkNotNullParameter(s6, "thumbnailImage");
            super();
            this.grpId = s;
            this.grpCode = s1;
            this.fldId = s2;
            this.dataId = s3;
            this.fldName = s4;
            this.name = s5;
            this.commentCount = v;
            this.thumbnailImage = s6;
        }

        public final String component1() {
            return this.grpId;
        }

        public final String component2() {
            return this.grpCode;
        }

        public final String component3() {
            return this.fldId;
        }

        public final String component4() {
            return this.dataId;
        }

        public final String component5() {
            return this.fldName;
        }

        public final String component6() {
            return this.name;
        }

        public final int component7() {
            return this.commentCount;
        }

        public final String component8() {
            return this.thumbnailImage;
        }

        public final Article copy(String s, String s1, String s2, String s3, String s4, String s5, int v, String s6) {
            A.checkNotNullParameter(s, "grpId");
            A.checkNotNullParameter(s1, "grpCode");
            A.checkNotNullParameter(s2, "fldId");
            A.checkNotNullParameter(s3, "dataId");
            A.checkNotNullParameter(s4, "fldName");
            A.checkNotNullParameter(s5, "name");
            A.checkNotNullParameter(s6, "thumbnailImage");
            return new Article(s, s1, s2, s3, s4, s5, v, s6);
        }

        public static Article copy$default(Article homeMyCafePopularArticleItem$Article0, String s, String s1, String s2, String s3, String s4, String s5, int v, String s6, int v1, Object object0) {
            String s7 = (v1 & 1) == 0 ? s : homeMyCafePopularArticleItem$Article0.grpId;
            String s8 = (v1 & 2) == 0 ? s1 : homeMyCafePopularArticleItem$Article0.grpCode;
            String s9 = (v1 & 4) == 0 ? s2 : homeMyCafePopularArticleItem$Article0.fldId;
            String s10 = (v1 & 8) == 0 ? s3 : homeMyCafePopularArticleItem$Article0.dataId;
            String s11 = (v1 & 16) == 0 ? s4 : homeMyCafePopularArticleItem$Article0.fldName;
            String s12 = (v1 & 0x20) == 0 ? s5 : homeMyCafePopularArticleItem$Article0.name;
            int v2 = (v1 & 0x40) == 0 ? v : homeMyCafePopularArticleItem$Article0.commentCount;
            return (v1 & 0x80) == 0 ? homeMyCafePopularArticleItem$Article0.copy(s7, s8, s9, s10, s11, s12, v2, s6) : homeMyCafePopularArticleItem$Article0.copy(s7, s8, s9, s10, s11, s12, v2, homeMyCafePopularArticleItem$Article0.thumbnailImage);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof Article)) {
                return false;
            }
            if(!A.areEqual(this.grpId, ((Article)object0).grpId)) {
                return false;
            }
            if(!A.areEqual(this.grpCode, ((Article)object0).grpCode)) {
                return false;
            }
            if(!A.areEqual(this.fldId, ((Article)object0).fldId)) {
                return false;
            }
            if(!A.areEqual(this.dataId, ((Article)object0).dataId)) {
                return false;
            }
            if(!A.areEqual(this.fldName, ((Article)object0).fldName)) {
                return false;
            }
            if(!A.areEqual(this.name, ((Article)object0).name)) {
                return false;
            }
            return this.commentCount == ((Article)object0).commentCount ? A.areEqual(this.thumbnailImage, ((Article)object0).thumbnailImage) : false;
        }

        public final int getCommentCount() {
            return this.commentCount;
        }

        public final String getDataId() {
            return this.dataId;
        }

        public final String getFldId() {
            return this.fldId;
        }

        public final String getFldName() {
            return this.fldName;
        }

        public final String getGrpCode() {
            return this.grpCode;
        }

        public final String getGrpId() {
            return this.grpId;
        }

        public final String getName() {
            return this.name;
        }

        public final String getThumbnailImage() {
            return this.thumbnailImage;
        }

        @Override
        public int hashCode() {
            return this.thumbnailImage.hashCode() + j0.c(this.commentCount, j0.e(j0.e(j0.e(j0.e(j0.e(this.grpId.hashCode() * 0x1F, 0x1F, this.grpCode), 0x1F, this.fldId), 0x1F, this.dataId), 0x1F, this.fldName), 0x1F, this.name), 0x1F);
        }

        @Override
        public String toString() {
            StringBuilder stringBuilder0 = a.w("Article(grpId=", this.grpId, ", grpCode=", this.grpCode, ", fldId=");
            z.z(stringBuilder0, this.fldId, ", dataId=", this.dataId, ", fldName=");
            z.z(stringBuilder0, this.fldName, ", name=", this.name, ", commentCount=");
            stringBuilder0.append(this.commentCount);
            stringBuilder0.append(", thumbnailImage=");
            stringBuilder0.append(this.thumbnailImage);
            stringBuilder0.append(")");
            return stringBuilder0.toString();
        }
    }

    @Metadata(d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016R\u000E\u0010\b\u001A\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeMyCafePopularArticleItem$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeMyCafePopularArticleItemModel;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeMyCafePopularArticleItem;", "<init>", "()V", "from", "model", "ARTICLE_SIZE", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class net.daum.android.cafe.v5.presentation.model.home.HomeMyCafePopularArticleItem.Companion implements net.daum.android.cafe.v5.presentation.base.a {
        private net.daum.android.cafe.v5.presentation.model.home.HomeMyCafePopularArticleItem.Companion() {
            super();
        }

        public net.daum.android.cafe.v5.presentation.model.home.HomeMyCafePopularArticleItem.Companion(s s0) {
            this();
        }

        @Override  // net.daum.android.cafe.v5.presentation.base.a
        public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
            return this.from(((HomeMyCafePopularArticleItemModel)a0));
        }

        public HomeMyCafePopularArticleItem from(HomeMyCafePopularArticleItemModel homeMyCafePopularArticleItemModel0) {
            A.checkNotNullParameter(homeMyCafePopularArticleItemModel0, "model");
            String s = homeMyCafePopularArticleItemModel0.getGrpId();
            String s1 = homeMyCafePopularArticleItemModel0.getGrpCode();
            String s2 = homeMyCafePopularArticleItemModel0.getGrpName();
            Iterable iterable0 = s0.take(homeMyCafePopularArticleItemModel0.getArticles(), 5);
            ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
            for(Object object0: iterable0) {
                arrayList0.add(Article.Companion.from(homeMyCafePopularArticleItemModel0.getGrpCode(), ((ArticleModel)object0)));
            }
            return new HomeMyCafePopularArticleItem(s, s1, s2, arrayList0);
        }
    }

    public static final int $stable = 0;
    private static final int ARTICLE_SIZE = 5;
    public static final net.daum.android.cafe.v5.presentation.model.home.HomeMyCafePopularArticleItem.Companion Companion;
    private final List articles;
    private final String grpCode;
    private final String grpId;
    private final String grpName;

    static {
        HomeMyCafePopularArticleItem.Companion = new net.daum.android.cafe.v5.presentation.model.home.HomeMyCafePopularArticleItem.Companion(null);
        HomeMyCafePopularArticleItem.$stable = 8;
    }

    public HomeMyCafePopularArticleItem(String s, String s1, String s2, List list0) {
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

    public final HomeMyCafePopularArticleItem copy(String s, String s1, String s2, List list0) {
        A.checkNotNullParameter(s, "grpId");
        A.checkNotNullParameter(s1, "grpCode");
        A.checkNotNullParameter(s2, "grpName");
        A.checkNotNullParameter(list0, "articles");
        return new HomeMyCafePopularArticleItem(s, s1, s2, list0);
    }

    public static HomeMyCafePopularArticleItem copy$default(HomeMyCafePopularArticleItem homeMyCafePopularArticleItem0, String s, String s1, String s2, List list0, int v, Object object0) {
        if((v & 1) != 0) {
            s = homeMyCafePopularArticleItem0.grpId;
        }
        if((v & 2) != 0) {
            s1 = homeMyCafePopularArticleItem0.grpCode;
        }
        if((v & 4) != 0) {
            s2 = homeMyCafePopularArticleItem0.grpName;
        }
        if((v & 8) != 0) {
            list0 = homeMyCafePopularArticleItem0.articles;
        }
        return homeMyCafePopularArticleItem0.copy(s, s1, s2, list0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof HomeMyCafePopularArticleItem)) {
            return false;
        }
        if(!A.areEqual(this.grpId, ((HomeMyCafePopularArticleItem)object0).grpId)) {
            return false;
        }
        if(!A.areEqual(this.grpCode, ((HomeMyCafePopularArticleItem)object0).grpCode)) {
            return false;
        }
        return A.areEqual(this.grpName, ((HomeMyCafePopularArticleItem)object0).grpName) ? A.areEqual(this.articles, ((HomeMyCafePopularArticleItem)object0).articles) : false;
    }

    public final List getArticles() {
        return this.articles;
    }

    @Override  // net.daum.android.cafe.v5.presentation.model.home.HomeItem
    public String getContentType() {
        return HomeItem.super.getContentType();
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

    @Override  // net.daum.android.cafe.v5.presentation.model.home.HomeItem
    public boolean hasBottomSpace() {
        return HomeItem.super.hasBottomSpace();
    }

    @Override
    public int hashCode() {
        return this.articles.hashCode() + j0.e(j0.e(this.grpId.hashCode() * 0x1F, 0x1F, this.grpCode), 0x1F, this.grpName);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = a.w("HomeMyCafePopularArticleItem(grpId=", this.grpId, ", grpCode=", this.grpCode, ", grpName=");
        stringBuilder0.append(this.grpName);
        stringBuilder0.append(", articles=");
        stringBuilder0.append(this.articles);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }
}

