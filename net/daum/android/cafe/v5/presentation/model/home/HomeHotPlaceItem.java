package net.daum.android.cafe.v5.presentation.model.home;

import androidx.compose.animation.j0;
import com.google.common.base.z;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.extension.m;
import net.daum.android.cafe.extension.w;
import net.daum.android.cafe.extension.x;
import net.daum.android.cafe.v5.domain.model.home.HomeHotPlaceArticleModel;
import net.daum.android.cafe.v5.domain.model.home.HomeHotPlaceItemModel;
import net.daum.android.cafe.v5.domain.model.home.HomeHotPlaceModel;
import net.daum.android.cafe.v5.presentation.base.a;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u001B2\u00020\u0001:\u0003\u001B\u001C\u001DB\u001D\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\r\u001A\u00020\u000EJ$\u0010\u000F\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005*\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0010\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005J\t\u0010\u0011\u001A\u00020\u0003HÆ\u0003J\u000F\u0010\u0012\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u0013\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\u000E\b\u0002\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0014\u001A\u00020\u00152\b\u0010\u0016\u001A\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001A\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001A\u00020\u001AHÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\f¨\u0006\u001E"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeHotPlaceItem;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeItem;", "hour", "", "hotPlaces", "", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeHotPlaceItem$HomeHotPlace;", "<init>", "(ILjava/util/List;)V", "getHour", "()I", "getHotPlaces", "()Ljava/util/List;", "getHourMin", "Lnet/daum/android/cafe/extension/HourMin;", "merge", "source", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "Companion", "HomeHotPlace", "HotPlaceArticle", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class HomeHotPlaceItem implements HomeItem {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeHotPlaceItem$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeHotPlaceItemModel;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeHotPlaceItem;", "<init>", "()V", "from", "model", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements a {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        @Override  // net.daum.android.cafe.v5.presentation.base.a
        public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
            return this.from(((HomeHotPlaceItemModel)a0));
        }

        public HomeHotPlaceItem from(HomeHotPlaceItemModel homeHotPlaceItemModel0) {
            A.checkNotNullParameter(homeHotPlaceItemModel0, "model");
            int v = homeHotPlaceItemModel0.getHour();
            Iterable iterable0 = homeHotPlaceItemModel0.getHotPlaces();
            net.daum.android.cafe.v5.presentation.model.home.HomeHotPlaceItem.HomeHotPlace.Companion homeHotPlaceItem$HomeHotPlace$Companion0 = HomeHotPlace.Companion;
            ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
            for(Object object0: iterable0) {
                arrayList0.add(homeHotPlaceItem$HomeHotPlace$Companion0.from(((HomeHotPlaceModel)object0)));
            }
            return new HomeHotPlaceItem(v, arrayList0);
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u001D\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001A\u00020\u0003HÆ\u0003J\u000F\u0010\u000E\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000F\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\u000E\b\u0002\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001A\u00020\u00112\b\u0010\u0012\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001A\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\f¨\u0006\u0017"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeHotPlaceItem$HomeHotPlace;", "", "title", "", "articles", "", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeHotPlaceItem$HotPlaceArticle;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getTitle", "()Ljava/lang/String;", "getArticles", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class HomeHotPlace {
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeHotPlaceItem$HomeHotPlace$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeHotPlaceModel;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeHotPlaceItem$HomeHotPlace;", "<init>", "()V", "from", "model", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        public static final class net.daum.android.cafe.v5.presentation.model.home.HomeHotPlaceItem.HomeHotPlace.Companion implements a {
            private net.daum.android.cafe.v5.presentation.model.home.HomeHotPlaceItem.HomeHotPlace.Companion() {
                super();
            }

            public net.daum.android.cafe.v5.presentation.model.home.HomeHotPlaceItem.HomeHotPlace.Companion(s s0) {
                this();
            }

            @Override  // net.daum.android.cafe.v5.presentation.base.a
            public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
                return this.from(((HomeHotPlaceModel)a0));
            }

            public HomeHotPlace from(HomeHotPlaceModel homeHotPlaceModel0) {
                A.checkNotNullParameter(homeHotPlaceModel0, "model");
                String s = homeHotPlaceModel0.getGrpName();
                Iterable iterable0 = homeHotPlaceModel0.getArticles();
                ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
                for(Object object0: iterable0) {
                    arrayList0.add(HotPlaceArticle.Companion.from(homeHotPlaceModel0.getGrpCode(), ((HomeHotPlaceArticleModel)object0)));
                }
                return new HomeHotPlace(s, arrayList0);
            }
        }

        public static final int $stable;
        public static final net.daum.android.cafe.v5.presentation.model.home.HomeHotPlaceItem.HomeHotPlace.Companion Companion;
        private final List articles;
        private final String title;

        static {
            HomeHotPlace.Companion = new net.daum.android.cafe.v5.presentation.model.home.HomeHotPlaceItem.HomeHotPlace.Companion(null);
            HomeHotPlace.$stable = 8;
        }

        public HomeHotPlace(String s, List list0) {
            A.checkNotNullParameter(s, "title");
            A.checkNotNullParameter(list0, "articles");
            super();
            this.title = s;
            this.articles = list0;
        }

        public final String component1() {
            return this.title;
        }

        public final List component2() {
            return this.articles;
        }

        public final HomeHotPlace copy(String s, List list0) {
            A.checkNotNullParameter(s, "title");
            A.checkNotNullParameter(list0, "articles");
            return new HomeHotPlace(s, list0);
        }

        public static HomeHotPlace copy$default(HomeHotPlace homeHotPlaceItem$HomeHotPlace0, String s, List list0, int v, Object object0) {
            if((v & 1) != 0) {
                s = homeHotPlaceItem$HomeHotPlace0.title;
            }
            if((v & 2) != 0) {
                list0 = homeHotPlaceItem$HomeHotPlace0.articles;
            }
            return homeHotPlaceItem$HomeHotPlace0.copy(s, list0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof HomeHotPlace)) {
                return false;
            }
            return A.areEqual(this.title, ((HomeHotPlace)object0).title) ? A.areEqual(this.articles, ((HomeHotPlace)object0).articles) : false;
        }

        public final List getArticles() {
            return this.articles;
        }

        public final String getTitle() {
            return this.title;
        }

        @Override
        public int hashCode() {
            return this.articles.hashCode() + this.title.hashCode() * 0x1F;
        }

        @Override
        public String toString() {
            return "HomeHotPlace(title=" + this.title + ", articles=" + this.articles + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0016\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u001F2\u00020\u0001:\u0001\u001FB7\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0003\u0012\u0006\u0010\u0007\u001A\u00020\u0003\u0012\u0006\u0010\b\u001A\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001A\u00020\u0003HÆ\u0003JE\u0010\u0018\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u00032\b\b\u0002\u0010\u0006\u001A\u00020\u00032\b\b\u0002\u0010\u0007\u001A\u00020\u00032\b\b\u0002\u0010\b\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\u0019\u001A\u00020\u001A2\b\u0010\u001B\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001C\u001A\u00020\u001DHÖ\u0001J\t\u0010\u001E\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\fR\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\fR\u0011\u0010\u0006\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\fR\u0011\u0010\u0007\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\f¨\u0006 "}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeHotPlaceItem$HotPlaceArticle;", "", "grpCode", "", "fldId", "dataId", "title", "boardName", "commentCount", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getGrpCode", "()Ljava/lang/String;", "getFldId", "getDataId", "getTitle", "getBoardName", "getCommentCount", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class HotPlaceArticle {
        @Metadata(d1 = {"\u0000\u001E\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001A\u00020\u00052\u0006\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t¨\u0006\n"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeHotPlaceItem$HotPlaceArticle$Companion;", "", "<init>", "()V", "from", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeHotPlaceItem$HotPlaceArticle;", "grpCode", "", "model", "Lnet/daum/android/cafe/v5/domain/model/home/HomeHotPlaceArticleModel;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        public static final class net.daum.android.cafe.v5.presentation.model.home.HomeHotPlaceItem.HotPlaceArticle.Companion {
            private net.daum.android.cafe.v5.presentation.model.home.HomeHotPlaceItem.HotPlaceArticle.Companion() {
                super();
            }

            public net.daum.android.cafe.v5.presentation.model.home.HomeHotPlaceItem.HotPlaceArticle.Companion(s s0) {
                this();
            }

            public final HotPlaceArticle from(String s, HomeHotPlaceArticleModel homeHotPlaceArticleModel0) {
                A.checkNotNullParameter(s, "grpCode");
                A.checkNotNullParameter(homeHotPlaceArticleModel0, "model");
                return new HotPlaceArticle(s, homeHotPlaceArticleModel0.getFldId(), String.valueOf(homeHotPlaceArticleModel0.getDataId()), homeHotPlaceArticleModel0.getTitle(), homeHotPlaceArticleModel0.getBoardName(), x.getFormattedCountWithMax(homeHotPlaceArticleModel0.getCommentCount(), 0x270F));
            }
        }

        public static final int $stable;
        public static final net.daum.android.cafe.v5.presentation.model.home.HomeHotPlaceItem.HotPlaceArticle.Companion Companion;
        private final String boardName;
        private final String commentCount;
        private final String dataId;
        private final String fldId;
        private final String grpCode;
        private final String title;

        static {
            HotPlaceArticle.Companion = new net.daum.android.cafe.v5.presentation.model.home.HomeHotPlaceItem.HotPlaceArticle.Companion(null);
        }

        public HotPlaceArticle(String s, String s1, String s2, String s3, String s4, String s5) {
            A.checkNotNullParameter(s, "grpCode");
            A.checkNotNullParameter(s1, "fldId");
            A.checkNotNullParameter(s2, "dataId");
            A.checkNotNullParameter(s3, "title");
            A.checkNotNullParameter(s4, "boardName");
            A.checkNotNullParameter(s5, "commentCount");
            super();
            this.grpCode = s;
            this.fldId = s1;
            this.dataId = s2;
            this.title = s3;
            this.boardName = s4;
            this.commentCount = s5;
        }

        public final String component1() {
            return this.grpCode;
        }

        public final String component2() {
            return this.fldId;
        }

        public final String component3() {
            return this.dataId;
        }

        public final String component4() {
            return this.title;
        }

        public final String component5() {
            return this.boardName;
        }

        public final String component6() {
            return this.commentCount;
        }

        public final HotPlaceArticle copy(String s, String s1, String s2, String s3, String s4, String s5) {
            A.checkNotNullParameter(s, "grpCode");
            A.checkNotNullParameter(s1, "fldId");
            A.checkNotNullParameter(s2, "dataId");
            A.checkNotNullParameter(s3, "title");
            A.checkNotNullParameter(s4, "boardName");
            A.checkNotNullParameter(s5, "commentCount");
            return new HotPlaceArticle(s, s1, s2, s3, s4, s5);
        }

        public static HotPlaceArticle copy$default(HotPlaceArticle homeHotPlaceItem$HotPlaceArticle0, String s, String s1, String s2, String s3, String s4, String s5, int v, Object object0) {
            if((v & 1) != 0) {
                s = homeHotPlaceItem$HotPlaceArticle0.grpCode;
            }
            if((v & 2) != 0) {
                s1 = homeHotPlaceItem$HotPlaceArticle0.fldId;
            }
            if((v & 4) != 0) {
                s2 = homeHotPlaceItem$HotPlaceArticle0.dataId;
            }
            if((v & 8) != 0) {
                s3 = homeHotPlaceItem$HotPlaceArticle0.title;
            }
            if((v & 16) != 0) {
                s4 = homeHotPlaceItem$HotPlaceArticle0.boardName;
            }
            if((v & 0x20) != 0) {
                s5 = homeHotPlaceItem$HotPlaceArticle0.commentCount;
            }
            return homeHotPlaceItem$HotPlaceArticle0.copy(s, s1, s2, s3, s4, s5);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof HotPlaceArticle)) {
                return false;
            }
            if(!A.areEqual(this.grpCode, ((HotPlaceArticle)object0).grpCode)) {
                return false;
            }
            if(!A.areEqual(this.fldId, ((HotPlaceArticle)object0).fldId)) {
                return false;
            }
            if(!A.areEqual(this.dataId, ((HotPlaceArticle)object0).dataId)) {
                return false;
            }
            if(!A.areEqual(this.title, ((HotPlaceArticle)object0).title)) {
                return false;
            }
            return A.areEqual(this.boardName, ((HotPlaceArticle)object0).boardName) ? A.areEqual(this.commentCount, ((HotPlaceArticle)object0).commentCount) : false;
        }

        public final String getBoardName() {
            return this.boardName;
        }

        public final String getCommentCount() {
            return this.commentCount;
        }

        public final String getDataId() {
            return this.dataId;
        }

        public final String getFldId() {
            return this.fldId;
        }

        public final String getGrpCode() {
            return this.grpCode;
        }

        public final String getTitle() {
            return this.title;
        }

        @Override
        public int hashCode() {
            return this.commentCount.hashCode() + j0.e(j0.e(j0.e(j0.e(this.grpCode.hashCode() * 0x1F, 0x1F, this.fldId), 0x1F, this.dataId), 0x1F, this.title), 0x1F, this.boardName);
        }

        @Override
        public String toString() {
            StringBuilder stringBuilder0 = androidx.compose.ui.contentcapture.a.w("HotPlaceArticle(grpCode=", this.grpCode, ", fldId=", this.fldId, ", dataId=");
            z.z(stringBuilder0, this.dataId, ", title=", this.title, ", boardName=");
            return androidx.compose.ui.contentcapture.a.t(stringBuilder0, this.boardName, ", commentCount=", this.commentCount, ")");
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private final List hotPlaces;
    private final int hour;

    static {
        HomeHotPlaceItem.Companion = new Companion(null);
        HomeHotPlaceItem.$stable = 8;
    }

    public HomeHotPlaceItem(int v, List list0) {
        A.checkNotNullParameter(list0, "hotPlaces");
        super();
        this.hour = v;
        this.hotPlaces = list0;
    }

    public final int component1() {
        return this.hour;
    }

    public final List component2() {
        return this.hotPlaces;
    }

    public final HomeHotPlaceItem copy(int v, List list0) {
        A.checkNotNullParameter(list0, "hotPlaces");
        return new HomeHotPlaceItem(v, list0);
    }

    public static HomeHotPlaceItem copy$default(HomeHotPlaceItem homeHotPlaceItem0, int v, List list0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = homeHotPlaceItem0.hour;
        }
        if((v1 & 2) != 0) {
            list0 = homeHotPlaceItem0.hotPlaces;
        }
        return homeHotPlaceItem0.copy(v, list0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof HomeHotPlaceItem)) {
            return false;
        }
        return this.hour == ((HomeHotPlaceItem)object0).hour ? A.areEqual(this.hotPlaces, ((HomeHotPlaceItem)object0).hotPlaces) : false;
    }

    @Override  // net.daum.android.cafe.v5.presentation.model.home.HomeItem
    public String getContentType() {
        return HomeItem.super.getContentType();
    }

    public final List getHotPlaces() {
        return this.hotPlaces;
    }

    public final int getHour() {
        return this.hour;
    }

    public final w getHourMin() {
        int v = m.getCurrentHourMin().getMin();
        return new w(this.hour, v);
    }

    @Override  // net.daum.android.cafe.v5.presentation.model.home.HomeItem
    public boolean hasBottomSpace() {
        return HomeItem.super.hasBottomSpace();
    }

    @Override
    public int hashCode() {
        return this.hotPlaces.hashCode() + this.hour * 0x1F;
    }

    public final List merge(List list0, List list1) {
        Object object1;
        Boolean boolean0;
        A.checkNotNullParameter(list0, "<this>");
        A.checkNotNullParameter(list1, "source");
        List list2 = new ArrayList();
        for(Object object0: list0) {
            HomeHotPlace homeHotPlaceItem$HomeHotPlace0 = (HomeHotPlace)object0;
            Iterator iterator1 = list1.iterator();
            do {
                boolean0 = null;
                if(!iterator1.hasNext()) {
                    goto label_13;
                }
                object1 = iterator1.next();
            }
            while(!A.areEqual(((HomeHotPlace)object1).getTitle(), homeHotPlaceItem$HomeHotPlace0.getTitle()));
            goto label_14;
        label_13:
            object1 = null;
        label_14:
            if(((HomeHotPlace)object1) != null) {
                boolean0 = Boolean.valueOf(list2.add(((HomeHotPlace)object1)));
            }
            if(boolean0 == null) {
                list2.add(homeHotPlaceItem$HomeHotPlace0);
            }
        }
        return list2;
    }

    @Override
    public String toString() {
        return "HomeHotPlaceItem(hour=" + this.hour + ", hotPlaces=" + this.hotPlaces + ")";
    }
}

