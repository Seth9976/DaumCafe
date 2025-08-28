package net.daum.android.cafe.v5.presentation.model.home;

import Tc.u;
import androidx.compose.animation.j0;
import com.google.common.base.z;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.home.HomeCategoryArticleModel;
import net.daum.android.cafe.v5.domain.model.home.HomeCategoryModel;
import net.daum.android.cafe.v5.domain.model.home.HomeCategoryPopularArticleItemModel;
import net.daum.android.cafe.v5.domain.model.home.HomeCategoryPopularArticleModel;
import net.daum.android.cafe.v5.domain.model.home.HomeCategoryTypeModel;
import net.daum.android.cafe.v5.presentation.base.a;
import net.daum.android.cafe.v5.presentation.model.OcafeImage;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0087\b\u0018\u0000 \u00182\u00020\u0001:\u0004\u0018\u0019\u001A\u001BB#\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0012\u0010\u0004\u001A\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000E\u001A\u00020\u0003HÆ\u0003J\u0015\u0010\u000F\u001A\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005HÆ\u0003J)\u0010\u0010\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\u0014\b\u0002\u0010\u0004\u001A\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005HÆ\u0001J\u0013\u0010\u0011\u001A\u00020\u00122\b\u0010\u0013\u001A\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001A\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000BR\u001D\u0010\u0004\u001A\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\r¨\u0006\u001C"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeCategoryPopularArticleItem;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeItem;", "date", "", "categoryArticles", "", "Lnet/daum/android/cafe/v5/presentation/screen/composable/foundation/CafeStateHolder;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeCategoryPopularArticleItem$CategoryAndArticles;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getDate", "()Ljava/lang/String;", "getCategoryArticles", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Companion", "CategoryAndArticles", "Category", "Article", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class HomeCategoryPopularArticleItem implements HomeItem {
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\t\n\u0002\b\u0016\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 !2\u00020\u0001:\u0001!B7\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0003\u0012\u0006\u0010\u0007\u001A\u00020\u0003\u0012\u0006\u0010\b\u001A\u00020\u0003\u0012\u0006\u0010\t\u001A\u00020\u0003¢\u0006\u0004\b\n\u0010\u000BJ\t\u0010\u0014\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001A\u00020\u0003HÆ\u0003JE\u0010\u001A\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00032\b\b\u0002\u0010\u0007\u001A\u00020\u00032\b\b\u0002\u0010\b\u001A\u00020\u00032\b\b\u0002\u0010\t\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\u001B\u001A\u00020\u001C2\b\u0010\u001D\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001E\u001A\u00020\u001FHÖ\u0001J\t\u0010 \u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000FR\u0011\u0010\u0006\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\rR\u0011\u0010\t\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\r¨\u0006\""}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeCategoryPopularArticleItem$Article;", "", "cafeName", "", "commentCnt", "", "readUrl", "representationImage", "schemeUrl", "title", "<init>", "(Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCafeName", "()Ljava/lang/String;", "getCommentCnt", "()J", "getReadUrl", "getRepresentationImage", "getSchemeUrl", "getTitle", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Article {
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeCategoryPopularArticleItem$Article$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeCategoryArticleModel;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeCategoryPopularArticleItem$Article;", "<init>", "()V", "from", "model", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        public static final class Companion implements a {
            private Companion() {
                super();
            }

            public Companion(s s0) {
                this();
            }

            @Override  // net.daum.android.cafe.v5.presentation.base.a
            public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
                return this.from(((HomeCategoryArticleModel)a0));
            }

            public Article from(HomeCategoryArticleModel homeCategoryArticleModel0) {
                A.checkNotNullParameter(homeCategoryArticleModel0, "model");
                return new Article(homeCategoryArticleModel0.getCafeName(), homeCategoryArticleModel0.getContent().getCommentCnt(), homeCategoryArticleModel0.getContent().getReadUrl(), new OcafeImage(homeCategoryArticleModel0.getContent().getRepresentationImage()).getSmall(), homeCategoryArticleModel0.getContent().getSchemeUrl(), homeCategoryArticleModel0.getContent().getTitle());
            }
        }

        public static final int $stable;
        public static final Companion Companion;
        private final String cafeName;
        private final long commentCnt;
        private final String readUrl;
        private final String representationImage;
        private final String schemeUrl;
        private final String title;

        static {
            Article.Companion = new Companion(null);
        }

        public Article(String s, long v, String s1, String s2, String s3, String s4) {
            A.checkNotNullParameter(s, "cafeName");
            A.checkNotNullParameter(s1, "readUrl");
            A.checkNotNullParameter(s2, "representationImage");
            A.checkNotNullParameter(s3, "schemeUrl");
            A.checkNotNullParameter(s4, "title");
            super();
            this.cafeName = s;
            this.commentCnt = v;
            this.readUrl = s1;
            this.representationImage = s2;
            this.schemeUrl = s3;
            this.title = s4;
        }

        public final String component1() {
            return this.cafeName;
        }

        public final long component2() {
            return this.commentCnt;
        }

        public final String component3() {
            return this.readUrl;
        }

        public final String component4() {
            return this.representationImage;
        }

        public final String component5() {
            return this.schemeUrl;
        }

        public final String component6() {
            return this.title;
        }

        public final Article copy(String s, long v, String s1, String s2, String s3, String s4) {
            A.checkNotNullParameter(s, "cafeName");
            A.checkNotNullParameter(s1, "readUrl");
            A.checkNotNullParameter(s2, "representationImage");
            A.checkNotNullParameter(s3, "schemeUrl");
            A.checkNotNullParameter(s4, "title");
            return new Article(s, v, s1, s2, s3, s4);
        }

        public static Article copy$default(Article homeCategoryPopularArticleItem$Article0, String s, long v, String s1, String s2, String s3, String s4, int v1, Object object0) {
            if((v1 & 1) != 0) {
                s = homeCategoryPopularArticleItem$Article0.cafeName;
            }
            if((v1 & 2) != 0) {
                v = homeCategoryPopularArticleItem$Article0.commentCnt;
            }
            if((v1 & 4) != 0) {
                s1 = homeCategoryPopularArticleItem$Article0.readUrl;
            }
            if((v1 & 8) != 0) {
                s2 = homeCategoryPopularArticleItem$Article0.representationImage;
            }
            if((v1 & 16) != 0) {
                s3 = homeCategoryPopularArticleItem$Article0.schemeUrl;
            }
            if((v1 & 0x20) != 0) {
                s4 = homeCategoryPopularArticleItem$Article0.title;
            }
            return homeCategoryPopularArticleItem$Article0.copy(s, v, s1, s2, s3, s4);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof Article)) {
                return false;
            }
            if(!A.areEqual(this.cafeName, ((Article)object0).cafeName)) {
                return false;
            }
            if(this.commentCnt != ((Article)object0).commentCnt) {
                return false;
            }
            if(!A.areEqual(this.readUrl, ((Article)object0).readUrl)) {
                return false;
            }
            if(!A.areEqual(this.representationImage, ((Article)object0).representationImage)) {
                return false;
            }
            return A.areEqual(this.schemeUrl, ((Article)object0).schemeUrl) ? A.areEqual(this.title, ((Article)object0).title) : false;
        }

        public final String getCafeName() {
            return this.cafeName;
        }

        public final long getCommentCnt() {
            return this.commentCnt;
        }

        public final String getReadUrl() {
            return this.readUrl;
        }

        public final String getRepresentationImage() {
            return this.representationImage;
        }

        public final String getSchemeUrl() {
            return this.schemeUrl;
        }

        public final String getTitle() {
            return this.title;
        }

        @Override
        public int hashCode() {
            return this.title.hashCode() + j0.e(j0.e(j0.e(androidx.compose.ui.contentcapture.a.c(this.cafeName.hashCode() * 0x1F, 0x1F, this.commentCnt), 0x1F, this.readUrl), 0x1F, this.representationImage), 0x1F, this.schemeUrl);
        }

        @Override
        public String toString() {
            StringBuilder stringBuilder0 = new StringBuilder("Article(cafeName=");
            stringBuilder0.append(this.cafeName);
            stringBuilder0.append(", commentCnt=");
            stringBuilder0.append(this.commentCnt);
            z.z(stringBuilder0, ", readUrl=", this.readUrl, ", representationImage=", this.representationImage);
            z.z(stringBuilder0, ", schemeUrl=", this.schemeUrl, ", title=", this.title);
            stringBuilder0.append(")");
            return stringBuilder0.toString();
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\r\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u001A2\u00020\u0001:\u0001\u001AB\u001F\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001A\u00020\u0007HÆ\u0003J\'\u0010\u0013\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001A\u00020\u00152\b\u0010\u0016\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001A\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001A\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000BR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001A\u00020\u0007¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000F¨\u0006\u001B"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeCategoryPopularArticleItem$Category;", "", "id", "", "type", "Lnet/daum/android/cafe/v5/domain/model/home/HomeCategoryTypeModel;", "name", "", "<init>", "(JLnet/daum/android/cafe/v5/domain/model/home/HomeCategoryTypeModel;Ljava/lang/String;)V", "getId", "()J", "getType", "()Lnet/daum/android/cafe/v5/domain/model/home/HomeCategoryTypeModel;", "getName", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Category {
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeCategoryPopularArticleItem$Category$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeCategoryModel;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeCategoryPopularArticleItem$Category;", "<init>", "()V", "from", "model", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        public static final class net.daum.android.cafe.v5.presentation.model.home.HomeCategoryPopularArticleItem.Category.Companion implements a {
            private net.daum.android.cafe.v5.presentation.model.home.HomeCategoryPopularArticleItem.Category.Companion() {
                super();
            }

            public net.daum.android.cafe.v5.presentation.model.home.HomeCategoryPopularArticleItem.Category.Companion(s s0) {
                this();
            }

            @Override  // net.daum.android.cafe.v5.presentation.base.a
            public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
                return this.from(((HomeCategoryModel)a0));
            }

            public Category from(HomeCategoryModel homeCategoryModel0) {
                A.checkNotNullParameter(homeCategoryModel0, "model");
                return new Category(homeCategoryModel0.getId(), homeCategoryModel0.getType(), homeCategoryModel0.getName());
            }
        }

        public static final int $stable;
        public static final net.daum.android.cafe.v5.presentation.model.home.HomeCategoryPopularArticleItem.Category.Companion Companion;
        private final long id;
        private final String name;
        private final HomeCategoryTypeModel type;

        static {
            Category.Companion = new net.daum.android.cafe.v5.presentation.model.home.HomeCategoryPopularArticleItem.Category.Companion(null);
        }

        public Category(long v, HomeCategoryTypeModel homeCategoryTypeModel0, String s) {
            A.checkNotNullParameter(homeCategoryTypeModel0, "type");
            A.checkNotNullParameter(s, "name");
            super();
            this.id = v;
            this.type = homeCategoryTypeModel0;
            this.name = s;
        }

        public final long component1() {
            return this.id;
        }

        public final HomeCategoryTypeModel component2() {
            return this.type;
        }

        public final String component3() {
            return this.name;
        }

        public final Category copy(long v, HomeCategoryTypeModel homeCategoryTypeModel0, String s) {
            A.checkNotNullParameter(homeCategoryTypeModel0, "type");
            A.checkNotNullParameter(s, "name");
            return new Category(v, homeCategoryTypeModel0, s);
        }

        public static Category copy$default(Category homeCategoryPopularArticleItem$Category0, long v, HomeCategoryTypeModel homeCategoryTypeModel0, String s, int v1, Object object0) {
            if((v1 & 1) != 0) {
                v = homeCategoryPopularArticleItem$Category0.id;
            }
            if((v1 & 2) != 0) {
                homeCategoryTypeModel0 = homeCategoryPopularArticleItem$Category0.type;
            }
            if((v1 & 4) != 0) {
                s = homeCategoryPopularArticleItem$Category0.name;
            }
            return homeCategoryPopularArticleItem$Category0.copy(v, homeCategoryTypeModel0, s);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof Category)) {
                return false;
            }
            if(this.id != ((Category)object0).id) {
                return false;
            }
            return this.type == ((Category)object0).type ? A.areEqual(this.name, ((Category)object0).name) : false;
        }

        public final long getId() {
            return this.id;
        }

        public final String getName() {
            return this.name;
        }

        public final HomeCategoryTypeModel getType() {
            return this.type;
        }

        @Override
        public int hashCode() {
            return this.name.hashCode() + (this.type.hashCode() + Long.hashCode(this.id) * 0x1F) * 0x1F;
        }

        @Override
        public String toString() {
            StringBuilder stringBuilder0 = new StringBuilder("Category(id=");
            stringBuilder0.append(this.id);
            stringBuilder0.append(", type=");
            stringBuilder0.append(this.type);
            return androidx.compose.ui.contentcapture.a.s(stringBuilder0, ", name=", this.name, ")");
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\b\u0087\b\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u001D\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001A\u00020\u0003HÆ\u0003J\u000F\u0010\u000E\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000F\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\u000E\b\u0002\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001A\u00020\u00112\b\u0010\u0012\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001A\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001A\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\f¨\u0006\u0018"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeCategoryPopularArticleItem$CategoryAndArticles;", "", "category", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeCategoryPopularArticleItem$Category;", "articles", "", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeCategoryPopularArticleItem$Article;", "<init>", "(Lnet/daum/android/cafe/v5/presentation/model/home/HomeCategoryPopularArticleItem$Category;Ljava/util/List;)V", "getCategory", "()Lnet/daum/android/cafe/v5/presentation/model/home/HomeCategoryPopularArticleItem$Category;", "getArticles", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class CategoryAndArticles {
        @Metadata(d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016R\u000E\u0010\b\u001A\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeCategoryPopularArticleItem$CategoryAndArticles$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeCategoryPopularArticleModel;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeCategoryPopularArticleItem$CategoryAndArticles;", "<init>", "()V", "from", "model", "ARTICLE_SIZE", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        public static final class net.daum.android.cafe.v5.presentation.model.home.HomeCategoryPopularArticleItem.CategoryAndArticles.Companion implements a {
            private net.daum.android.cafe.v5.presentation.model.home.HomeCategoryPopularArticleItem.CategoryAndArticles.Companion() {
                super();
            }

            public net.daum.android.cafe.v5.presentation.model.home.HomeCategoryPopularArticleItem.CategoryAndArticles.Companion(s s0) {
                this();
            }

            @Override  // net.daum.android.cafe.v5.presentation.base.a
            public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
                return this.from(((HomeCategoryPopularArticleModel)a0));
            }

            public CategoryAndArticles from(HomeCategoryPopularArticleModel homeCategoryPopularArticleModel0) {
                A.checkNotNullParameter(homeCategoryPopularArticleModel0, "model");
                Category homeCategoryPopularArticleItem$Category0 = Category.Companion.from(homeCategoryPopularArticleModel0.getCategory());
                Iterable iterable0 = s0.take(homeCategoryPopularArticleModel0.getArticles(), 4);
                Companion homeCategoryPopularArticleItem$Article$Companion0 = Article.Companion;
                ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
                for(Object object0: iterable0) {
                    arrayList0.add(homeCategoryPopularArticleItem$Article$Companion0.from(((HomeCategoryArticleModel)object0)));
                }
                return new CategoryAndArticles(homeCategoryPopularArticleItem$Category0, arrayList0);
            }
        }

        public static final int $stable = 0;
        private static final int ARTICLE_SIZE = 4;
        public static final net.daum.android.cafe.v5.presentation.model.home.HomeCategoryPopularArticleItem.CategoryAndArticles.Companion Companion;
        private final List articles;
        private final Category category;

        static {
            CategoryAndArticles.Companion = new net.daum.android.cafe.v5.presentation.model.home.HomeCategoryPopularArticleItem.CategoryAndArticles.Companion(null);
            CategoryAndArticles.$stable = 8;
        }

        public CategoryAndArticles(Category homeCategoryPopularArticleItem$Category0, List list0) {
            A.checkNotNullParameter(homeCategoryPopularArticleItem$Category0, "category");
            A.checkNotNullParameter(list0, "articles");
            super();
            this.category = homeCategoryPopularArticleItem$Category0;
            this.articles = list0;
        }

        public final Category component1() {
            return this.category;
        }

        public final List component2() {
            return this.articles;
        }

        public final CategoryAndArticles copy(Category homeCategoryPopularArticleItem$Category0, List list0) {
            A.checkNotNullParameter(homeCategoryPopularArticleItem$Category0, "category");
            A.checkNotNullParameter(list0, "articles");
            return new CategoryAndArticles(homeCategoryPopularArticleItem$Category0, list0);
        }

        public static CategoryAndArticles copy$default(CategoryAndArticles homeCategoryPopularArticleItem$CategoryAndArticles0, Category homeCategoryPopularArticleItem$Category0, List list0, int v, Object object0) {
            if((v & 1) != 0) {
                homeCategoryPopularArticleItem$Category0 = homeCategoryPopularArticleItem$CategoryAndArticles0.category;
            }
            if((v & 2) != 0) {
                list0 = homeCategoryPopularArticleItem$CategoryAndArticles0.articles;
            }
            return homeCategoryPopularArticleItem$CategoryAndArticles0.copy(homeCategoryPopularArticleItem$Category0, list0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof CategoryAndArticles)) {
                return false;
            }
            return A.areEqual(this.category, ((CategoryAndArticles)object0).category) ? A.areEqual(this.articles, ((CategoryAndArticles)object0).articles) : false;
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
            return "CategoryAndArticles(category=" + this.category + ", articles=" + this.articles + ")";
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeCategoryPopularArticleItem$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeCategoryPopularArticleItemModel;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeCategoryPopularArticleItem;", "<init>", "()V", "from", "model", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class net.daum.android.cafe.v5.presentation.model.home.HomeCategoryPopularArticleItem.Companion implements a {
        private net.daum.android.cafe.v5.presentation.model.home.HomeCategoryPopularArticleItem.Companion() {
            super();
        }

        public net.daum.android.cafe.v5.presentation.model.home.HomeCategoryPopularArticleItem.Companion(s s0) {
            this();
        }

        @Override  // net.daum.android.cafe.v5.presentation.base.a
        public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
            return this.from(((HomeCategoryPopularArticleItemModel)a0));
        }

        public HomeCategoryPopularArticleItem from(HomeCategoryPopularArticleItemModel homeCategoryPopularArticleItemModel0) {
            A.checkNotNullParameter(homeCategoryPopularArticleItemModel0, "model");
            String s = homeCategoryPopularArticleItemModel0.getDate();
            Iterable iterable0 = homeCategoryPopularArticleItemModel0.getArticles();
            ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
            for(Object object0: iterable0) {
                arrayList0.add(new Sc.a(CategoryAndArticles.Companion.from(((HomeCategoryPopularArticleModel)object0)), u.INSTANCE));
            }
            return new HomeCategoryPopularArticleItem(s, arrayList0);
        }
    }

    public static final int $stable;
    public static final net.daum.android.cafe.v5.presentation.model.home.HomeCategoryPopularArticleItem.Companion Companion;
    private final List categoryArticles;
    private final String date;

    static {
        HomeCategoryPopularArticleItem.Companion = new net.daum.android.cafe.v5.presentation.model.home.HomeCategoryPopularArticleItem.Companion(null);
        HomeCategoryPopularArticleItem.$stable = 8;
    }

    public HomeCategoryPopularArticleItem(String s, List list0) {
        A.checkNotNullParameter(s, "date");
        A.checkNotNullParameter(list0, "categoryArticles");
        super();
        this.date = s;
        this.categoryArticles = list0;
    }

    public final String component1() {
        return this.date;
    }

    public final List component2() {
        return this.categoryArticles;
    }

    public final HomeCategoryPopularArticleItem copy(String s, List list0) {
        A.checkNotNullParameter(s, "date");
        A.checkNotNullParameter(list0, "categoryArticles");
        return new HomeCategoryPopularArticleItem(s, list0);
    }

    public static HomeCategoryPopularArticleItem copy$default(HomeCategoryPopularArticleItem homeCategoryPopularArticleItem0, String s, List list0, int v, Object object0) {
        if((v & 1) != 0) {
            s = homeCategoryPopularArticleItem0.date;
        }
        if((v & 2) != 0) {
            list0 = homeCategoryPopularArticleItem0.categoryArticles;
        }
        return homeCategoryPopularArticleItem0.copy(s, list0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof HomeCategoryPopularArticleItem)) {
            return false;
        }
        return A.areEqual(this.date, ((HomeCategoryPopularArticleItem)object0).date) ? A.areEqual(this.categoryArticles, ((HomeCategoryPopularArticleItem)object0).categoryArticles) : false;
    }

    public final List getCategoryArticles() {
        return this.categoryArticles;
    }

    @Override  // net.daum.android.cafe.v5.presentation.model.home.HomeItem
    public String getContentType() {
        return HomeItem.super.getContentType();
    }

    public final String getDate() {
        return this.date;
    }

    @Override  // net.daum.android.cafe.v5.presentation.model.home.HomeItem
    public boolean hasBottomSpace() {
        return HomeItem.super.hasBottomSpace();
    }

    @Override
    public int hashCode() {
        return this.categoryArticles.hashCode() + this.date.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "HomeCategoryPopularArticleItem(date=" + this.date + ", categoryArticles=" + this.categoryArticles + ")";
    }
}

