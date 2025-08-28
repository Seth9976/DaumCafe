package net.daum.android.cafe.v5.presentation.model.home;

import androidx.compose.animation.j0;
import com.google.common.base.z;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.f0;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.extension.x;
import net.daum.android.cafe.v5.domain.model.home.HomeRecommendCafeItemModel;
import net.daum.android.cafe.v5.presentation.base.a;
import net.daum.android.cafe.v5.presentation.model.OcafeImage;
import net.daum.android.cafe.widget.errorlayout.d;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0005\b\u0087\b\u0018\u0000 \u00132\u00020\u0001:\u0004\u0013\u0014\u0015\u0016B\u0015\u0012\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000F\u0010\t\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001A\u00020\u00002\u000E\b\u0002\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000B\u001A\u00020\f2\b\u0010\r\u001A\u0004\u0018\u00010\u000EHÖ\u0003J\t\u0010\u000F\u001A\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001A\u00020\u0012HÖ\u0001R\u0017\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\b¨\u0006\u0017"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeRecommendCafeItem;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeItem;", "recommends", "", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeRecommendCafeItem$Recommend;", "<init>", "(Ljava/util/List;)V", "getRecommends", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "Companion", "Recommend", "Cafe", "CafeArticle", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class HomeRecommendCafeItem implements HomeItem {
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000B\n\u0002\b\u0005\b\u0087\b\u0018\u0000 ,2\u00020\u0001:\u0001,BU\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0003\u0012\u0006\u0010\u0007\u001A\u00020\u0003\u0012\u0006\u0010\b\u001A\u00020\u0003\u0012\u0006\u0010\t\u001A\u00020\u0003\u0012\u0006\u0010\n\u001A\u00020\u000B\u0012\f\u0010\f\u001A\b\u0012\u0004\u0012\u00020\u000E0\r\u00A2\u0006\u0004\b\u000F\u0010\u0010J\t\u0010\u001D\u001A\u00020\u0003H\u00C6\u0003J\t\u0010\u001E\u001A\u00020\u0003H\u00C6\u0003J\t\u0010\u001F\u001A\u00020\u0003H\u00C6\u0003J\t\u0010 \u001A\u00020\u0003H\u00C6\u0003J\t\u0010!\u001A\u00020\u0003H\u00C6\u0003J\t\u0010\"\u001A\u00020\u0003H\u00C6\u0003J\t\u0010#\u001A\u00020\u0003H\u00C6\u0003J\t\u0010$\u001A\u00020\u000BH\u00C6\u0003J\u000F\u0010%\u001A\b\u0012\u0004\u0012\u00020\u000E0\rH\u00C6\u0003Ji\u0010&\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u00032\b\b\u0002\u0010\u0006\u001A\u00020\u00032\b\b\u0002\u0010\u0007\u001A\u00020\u00032\b\b\u0002\u0010\b\u001A\u00020\u00032\b\b\u0002\u0010\t\u001A\u00020\u00032\b\b\u0002\u0010\n\u001A\u00020\u000B2\u000E\b\u0002\u0010\f\u001A\b\u0012\u0004\u0012\u00020\u000E0\rH\u00C6\u0001J\u0013\u0010\'\u001A\u00020(2\b\u0010)\u001A\u0004\u0018\u00010\u0001H\u00D6\u0003J\t\u0010*\u001A\u00020\u000BH\u00D6\u0001J\t\u0010+\u001A\u00020\u0003H\u00D6\u0001R\u0011\u0010\u0002\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0012R\u0011\u0010\u0006\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u0012R\u0011\u0010\u0007\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0012R\u0011\u0010\b\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0017\u0010\u0012R\u0011\u0010\t\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0018\u0010\u0012R\u0011\u0010\n\u001A\u00020\u000B\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0019\u0010\u001AR\u0017\u0010\f\u001A\b\u0012\u0004\u0012\u00020\u000E0\r\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001B\u0010\u001C\u00A8\u0006-"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeRecommendCafeItem$Cafe;", "", "grpId", "", "grpCode", "grpName", "description", "iconImg", "memberCount", "cafeLevel", "cafeLevelRank", "", "articles", "", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeRecommendCafeItem$CafeArticle;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;)V", "getGrpId", "()Ljava/lang/String;", "getGrpCode", "getGrpName", "getDescription", "getIconImg", "getMemberCount", "getCafeLevel", "getCafeLevelRank", "()I", "getArticles", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Cafe {
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeRecommendCafeItem$Cafe$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeRecommendCafeItemModel$Cafe;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeRecommendCafeItem$Cafe;", "<init>", "()V", "from", "model", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        public static final class Companion implements a {
            private Companion() {
                super();
            }

            public Companion(s s0) {
                this();
            }

            @Override  // net.daum.android.cafe.v5.presentation.base.a
            public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
                return this.from(((net.daum.android.cafe.v5.domain.model.home.HomeRecommendCafeItemModel.Cafe)a0));
            }

            public Cafe from(net.daum.android.cafe.v5.domain.model.home.HomeRecommendCafeItemModel.Cafe homeRecommendCafeItemModel$Cafe0) {
                A.checkNotNullParameter(homeRecommendCafeItemModel$Cafe0, "model");
                String s = homeRecommendCafeItemModel$Cafe0.getGrpId();
                String s1 = homeRecommendCafeItemModel$Cafe0.getGrpCode();
                String s2 = homeRecommendCafeItemModel$Cafe0.getGrpName();
                String s3 = homeRecommendCafeItemModel$Cafe0.getDescription();
                String s4 = new OcafeImage(homeRecommendCafeItemModel$Cafe0.getIconImg()).getSmall();
                String s5 = x.getFormattedCountWithMaxAppendUnit(homeRecommendCafeItemModel$Cafe0.getMemberCount(), 0x98967F);
                String s6 = homeRecommendCafeItemModel$Cafe0.getRankLevelName();
                int v = homeRecommendCafeItemModel$Cafe0.getRankLevel();
                Iterable iterable0 = homeRecommendCafeItemModel$Cafe0.getArticles();
                ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
                for(Object object0: iterable0) {
                    arrayList0.add(new CafeArticle(new OcafeImage(((net.daum.android.cafe.v5.domain.model.home.HomeRecommendCafeItemModel.CafeArticle)object0).getRepresentationImage()).getLargeForFeed(), ((net.daum.android.cafe.v5.domain.model.home.HomeRecommendCafeItemModel.CafeArticle)object0).getTitle(), ((net.daum.android.cafe.v5.domain.model.home.HomeRecommendCafeItemModel.CafeArticle)object0).getGroCode(), ((net.daum.android.cafe.v5.domain.model.home.HomeRecommendCafeItemModel.CafeArticle)object0).getGrpId(), ((net.daum.android.cafe.v5.domain.model.home.HomeRecommendCafeItemModel.CafeArticle)object0).getFldId(), String.valueOf(((net.daum.android.cafe.v5.domain.model.home.HomeRecommendCafeItemModel.CafeArticle)object0).getDataId())));
                }
                return new Cafe(s, s1, s2, s3, s4, s5, s6, v, arrayList0);
            }
        }

        public static final int $stable;
        public static final Companion Companion;
        private final List articles;
        private final String cafeLevel;
        private final int cafeLevelRank;
        private final String description;
        private final String grpCode;
        private final String grpId;
        private final String grpName;
        private final String iconImg;
        private final String memberCount;

        static {
            Cafe.Companion = new Companion(null);
            Cafe.$stable = 8;
        }

        public Cafe(String s, String s1, String s2, String s3, String s4, String s5, String s6, int v, List list0) {
            A.checkNotNullParameter(s, "grpId");
            A.checkNotNullParameter(s1, "grpCode");
            A.checkNotNullParameter(s2, "grpName");
            A.checkNotNullParameter(s3, "description");
            A.checkNotNullParameter(s4, "iconImg");
            A.checkNotNullParameter(s5, "memberCount");
            A.checkNotNullParameter(s6, "cafeLevel");
            A.checkNotNullParameter(list0, "articles");
            super();
            this.grpId = s;
            this.grpCode = s1;
            this.grpName = s2;
            this.description = s3;
            this.iconImg = s4;
            this.memberCount = s5;
            this.cafeLevel = s6;
            this.cafeLevelRank = v;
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

        public final String component4() {
            return this.description;
        }

        public final String component5() {
            return this.iconImg;
        }

        public final String component6() {
            return this.memberCount;
        }

        public final String component7() {
            return this.cafeLevel;
        }

        public final int component8() {
            return this.cafeLevelRank;
        }

        public final List component9() {
            return this.articles;
        }

        public final Cafe copy(String s, String s1, String s2, String s3, String s4, String s5, String s6, int v, List list0) {
            A.checkNotNullParameter(s, "grpId");
            A.checkNotNullParameter(s1, "grpCode");
            A.checkNotNullParameter(s2, "grpName");
            A.checkNotNullParameter(s3, "description");
            A.checkNotNullParameter(s4, "iconImg");
            A.checkNotNullParameter(s5, "memberCount");
            A.checkNotNullParameter(s6, "cafeLevel");
            A.checkNotNullParameter(list0, "articles");
            return new Cafe(s, s1, s2, s3, s4, s5, s6, v, list0);
        }

        public static Cafe copy$default(Cafe homeRecommendCafeItem$Cafe0, String s, String s1, String s2, String s3, String s4, String s5, String s6, int v, List list0, int v1, Object object0) {
            String s7 = (v1 & 1) == 0 ? s : homeRecommendCafeItem$Cafe0.grpId;
            String s8 = (v1 & 2) == 0 ? s1 : homeRecommendCafeItem$Cafe0.grpCode;
            String s9 = (v1 & 4) == 0 ? s2 : homeRecommendCafeItem$Cafe0.grpName;
            String s10 = (v1 & 8) == 0 ? s3 : homeRecommendCafeItem$Cafe0.description;
            String s11 = (v1 & 16) == 0 ? s4 : homeRecommendCafeItem$Cafe0.iconImg;
            String s12 = (v1 & 0x20) == 0 ? s5 : homeRecommendCafeItem$Cafe0.memberCount;
            String s13 = (v1 & 0x40) == 0 ? s6 : homeRecommendCafeItem$Cafe0.cafeLevel;
            int v2 = (v1 & 0x80) == 0 ? v : homeRecommendCafeItem$Cafe0.cafeLevelRank;
            return (v1 & 0x100) == 0 ? homeRecommendCafeItem$Cafe0.copy(s7, s8, s9, s10, s11, s12, s13, v2, list0) : homeRecommendCafeItem$Cafe0.copy(s7, s8, s9, s10, s11, s12, s13, v2, homeRecommendCafeItem$Cafe0.articles);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof Cafe)) {
                return false;
            }
            if(!A.areEqual(this.grpId, ((Cafe)object0).grpId)) {
                return false;
            }
            if(!A.areEqual(this.grpCode, ((Cafe)object0).grpCode)) {
                return false;
            }
            if(!A.areEqual(this.grpName, ((Cafe)object0).grpName)) {
                return false;
            }
            if(!A.areEqual(this.description, ((Cafe)object0).description)) {
                return false;
            }
            if(!A.areEqual(this.iconImg, ((Cafe)object0).iconImg)) {
                return false;
            }
            if(!A.areEqual(this.memberCount, ((Cafe)object0).memberCount)) {
                return false;
            }
            if(!A.areEqual(this.cafeLevel, ((Cafe)object0).cafeLevel)) {
                return false;
            }
            return this.cafeLevelRank == ((Cafe)object0).cafeLevelRank ? A.areEqual(this.articles, ((Cafe)object0).articles) : false;
        }

        public final List getArticles() {
            return this.articles;
        }

        public final String getCafeLevel() {
            return this.cafeLevel;
        }

        public final int getCafeLevelRank() {
            return this.cafeLevelRank;
        }

        public final String getDescription() {
            return this.description;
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

        public final String getIconImg() {
            return this.iconImg;
        }

        public final String getMemberCount() {
            return this.memberCount;
        }

        @Override
        public int hashCode() {
            return this.articles.hashCode() + j0.c(this.cafeLevelRank, j0.e(j0.e(j0.e(j0.e(j0.e(j0.e(this.grpId.hashCode() * 0x1F, 0x1F, this.grpCode), 0x1F, this.grpName), 0x1F, this.description), 0x1F, this.iconImg), 0x1F, this.memberCount), 0x1F, this.cafeLevel), 0x1F);
        }

        @Override
        public String toString() {
            StringBuilder stringBuilder0 = androidx.compose.ui.contentcapture.a.w("Cafe(grpId=", this.grpId, ", grpCode=", this.grpCode, ", grpName=");
            z.z(stringBuilder0, this.grpName, ", description=", this.description, ", iconImg=");
            z.z(stringBuilder0, this.iconImg, ", memberCount=", this.memberCount, ", cafeLevel=");
            androidx.compose.ui.contentcapture.a.A(this.cafeLevelRank, this.cafeLevel, ", cafeLevelRank=", ", articles=", stringBuilder0);
            return d.d(stringBuilder0, this.articles, ")");
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0016\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0003\u0012\u0006\u0010\u0007\u001A\u00020\u0003\u0012\u0006\u0010\b\u001A\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001A\u00020\u0003HÆ\u0003JE\u0010\u0018\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u00032\b\b\u0002\u0010\u0006\u001A\u00020\u00032\b\b\u0002\u0010\u0007\u001A\u00020\u00032\b\b\u0002\u0010\b\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\u0019\u001A\u00020\u001A2\b\u0010\u001B\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001C\u001A\u00020\u001DHÖ\u0001J\t\u0010\u001E\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\fR\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\fR\u0011\u0010\u0006\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\fR\u0011\u0010\u0007\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\f¨\u0006\u001F"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeRecommendCafeItem$CafeArticle;", "", "representationImage", "", "title", "grpCode", "grpId", "fldId", "dataId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getRepresentationImage", "()Ljava/lang/String;", "getTitle", "getGrpCode", "getGrpId", "getFldId", "getDataId", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class CafeArticle {
        public static final int $stable;
        private final String dataId;
        private final String fldId;
        private final String grpCode;
        private final String grpId;
        private final String representationImage;
        private final String title;

        public CafeArticle(String s, String s1, String s2, String s3, String s4, String s5) {
            A.checkNotNullParameter(s, "representationImage");
            A.checkNotNullParameter(s1, "title");
            A.checkNotNullParameter(s2, "grpCode");
            A.checkNotNullParameter(s3, "grpId");
            A.checkNotNullParameter(s4, "fldId");
            A.checkNotNullParameter(s5, "dataId");
            super();
            this.representationImage = s;
            this.title = s1;
            this.grpCode = s2;
            this.grpId = s3;
            this.fldId = s4;
            this.dataId = s5;
        }

        public final String component1() {
            return this.representationImage;
        }

        public final String component2() {
            return this.title;
        }

        public final String component3() {
            return this.grpCode;
        }

        public final String component4() {
            return this.grpId;
        }

        public final String component5() {
            return this.fldId;
        }

        public final String component6() {
            return this.dataId;
        }

        public final CafeArticle copy(String s, String s1, String s2, String s3, String s4, String s5) {
            A.checkNotNullParameter(s, "representationImage");
            A.checkNotNullParameter(s1, "title");
            A.checkNotNullParameter(s2, "grpCode");
            A.checkNotNullParameter(s3, "grpId");
            A.checkNotNullParameter(s4, "fldId");
            A.checkNotNullParameter(s5, "dataId");
            return new CafeArticle(s, s1, s2, s3, s4, s5);
        }

        public static CafeArticle copy$default(CafeArticle homeRecommendCafeItem$CafeArticle0, String s, String s1, String s2, String s3, String s4, String s5, int v, Object object0) {
            if((v & 1) != 0) {
                s = homeRecommendCafeItem$CafeArticle0.representationImage;
            }
            if((v & 2) != 0) {
                s1 = homeRecommendCafeItem$CafeArticle0.title;
            }
            if((v & 4) != 0) {
                s2 = homeRecommendCafeItem$CafeArticle0.grpCode;
            }
            if((v & 8) != 0) {
                s3 = homeRecommendCafeItem$CafeArticle0.grpId;
            }
            if((v & 16) != 0) {
                s4 = homeRecommendCafeItem$CafeArticle0.fldId;
            }
            if((v & 0x20) != 0) {
                s5 = homeRecommendCafeItem$CafeArticle0.dataId;
            }
            return homeRecommendCafeItem$CafeArticle0.copy(s, s1, s2, s3, s4, s5);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof CafeArticle)) {
                return false;
            }
            if(!A.areEqual(this.representationImage, ((CafeArticle)object0).representationImage)) {
                return false;
            }
            if(!A.areEqual(this.title, ((CafeArticle)object0).title)) {
                return false;
            }
            if(!A.areEqual(this.grpCode, ((CafeArticle)object0).grpCode)) {
                return false;
            }
            if(!A.areEqual(this.grpId, ((CafeArticle)object0).grpId)) {
                return false;
            }
            return A.areEqual(this.fldId, ((CafeArticle)object0).fldId) ? A.areEqual(this.dataId, ((CafeArticle)object0).dataId) : false;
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

        public final String getGrpId() {
            return this.grpId;
        }

        public final String getRepresentationImage() {
            return this.representationImage;
        }

        public final String getTitle() {
            return this.title;
        }

        @Override
        public int hashCode() {
            return this.dataId.hashCode() + j0.e(j0.e(j0.e(j0.e(this.representationImage.hashCode() * 0x1F, 0x1F, this.title), 0x1F, this.grpCode), 0x1F, this.grpId), 0x1F, this.fldId);
        }

        @Override
        public String toString() {
            StringBuilder stringBuilder0 = androidx.compose.ui.contentcapture.a.w("CafeArticle(representationImage=", this.representationImage, ", title=", this.title, ", grpCode=");
            z.z(stringBuilder0, this.grpCode, ", grpId=", this.grpId, ", fldId=");
            return androidx.compose.ui.contentcapture.a.t(stringBuilder0, this.fldId, ", dataId=", this.dataId, ")");
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeRecommendCafeItem$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeRecommendCafeItemModel;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeRecommendCafeItem;", "<init>", "()V", "from", "model", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class net.daum.android.cafe.v5.presentation.model.home.HomeRecommendCafeItem.Companion implements a {
        private net.daum.android.cafe.v5.presentation.model.home.HomeRecommendCafeItem.Companion() {
            super();
        }

        public net.daum.android.cafe.v5.presentation.model.home.HomeRecommendCafeItem.Companion(s s0) {
            this();
        }

        @Override  // net.daum.android.cafe.v5.presentation.base.a
        public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
            return this.from(((HomeRecommendCafeItemModel)a0));
        }

        public HomeRecommendCafeItem from(HomeRecommendCafeItemModel homeRecommendCafeItemModel0) {
            A.checkNotNullParameter(homeRecommendCafeItemModel0, "model");
            Iterable iterable0 = homeRecommendCafeItemModel0.getRecommends();
            net.daum.android.cafe.v5.presentation.model.home.HomeRecommendCafeItem.Recommend.Companion homeRecommendCafeItem$Recommend$Companion0 = Recommend.Companion;
            ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
            for(Object object0: iterable0) {
                arrayList0.add(homeRecommendCafeItem$Recommend$Companion0.from(((net.daum.android.cafe.v5.domain.model.home.HomeRecommendCafeItemModel.Recommend)object0)));
            }
            return new HomeRecommendCafeItem(f0.shuffled(arrayList0));
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u001B2\u00020\u0001:\u0001\u001BB%\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\f\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001A\u00020\u0005HÆ\u0003J\u000F\u0010\u0013\u001A\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J-\u0010\u0014\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\u000E\b\u0002\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0015\u001A\u00020\u00162\b\u0010\u0017\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001A\u00020\u0019HÖ\u0001J\t\u0010\u001A\u001A\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\fR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u000ER\u0017\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010¨\u0006\u001C"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeRecommendCafeItem$Recommend;", "", "id", "", "name", "", "cafes", "", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeRecommendCafeItem$Cafe;", "<init>", "(JLjava/lang/String;Ljava/util/List;)V", "getId", "()J", "getName", "()Ljava/lang/String;", "getCafes", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Recommend {
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeRecommendCafeItem$Recommend$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeRecommendCafeItemModel$Recommend;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeRecommendCafeItem$Recommend;", "<init>", "()V", "from", "model", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        public static final class net.daum.android.cafe.v5.presentation.model.home.HomeRecommendCafeItem.Recommend.Companion implements a {
            private net.daum.android.cafe.v5.presentation.model.home.HomeRecommendCafeItem.Recommend.Companion() {
                super();
            }

            public net.daum.android.cafe.v5.presentation.model.home.HomeRecommendCafeItem.Recommend.Companion(s s0) {
                this();
            }

            @Override  // net.daum.android.cafe.v5.presentation.base.a
            public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
                return this.from(((net.daum.android.cafe.v5.domain.model.home.HomeRecommendCafeItemModel.Recommend)a0));
            }

            public Recommend from(net.daum.android.cafe.v5.domain.model.home.HomeRecommendCafeItemModel.Recommend homeRecommendCafeItemModel$Recommend0) {
                A.checkNotNullParameter(homeRecommendCafeItemModel$Recommend0, "model");
                long v = homeRecommendCafeItemModel$Recommend0.getCategory().getId();
                String s = homeRecommendCafeItemModel$Recommend0.getCategory().getName();
                Iterable iterable0 = s0.take(homeRecommendCafeItemModel$Recommend0.getCafes(), 2);
                Companion homeRecommendCafeItem$Cafe$Companion0 = Cafe.Companion;
                ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
                for(Object object0: iterable0) {
                    arrayList0.add(homeRecommendCafeItem$Cafe$Companion0.from(((net.daum.android.cafe.v5.domain.model.home.HomeRecommendCafeItemModel.Cafe)object0)));
                }
                return new Recommend(v, s, arrayList0);
            }
        }

        public static final int $stable;
        public static final net.daum.android.cafe.v5.presentation.model.home.HomeRecommendCafeItem.Recommend.Companion Companion;
        private final List cafes;
        private final long id;
        private final String name;

        static {
            Recommend.Companion = new net.daum.android.cafe.v5.presentation.model.home.HomeRecommendCafeItem.Recommend.Companion(null);
            Recommend.$stable = 8;
        }

        public Recommend(long v, String s, List list0) {
            A.checkNotNullParameter(s, "name");
            A.checkNotNullParameter(list0, "cafes");
            super();
            this.id = v;
            this.name = s;
            this.cafes = list0;
        }

        public final long component1() {
            return this.id;
        }

        public final String component2() {
            return this.name;
        }

        public final List component3() {
            return this.cafes;
        }

        public final Recommend copy(long v, String s, List list0) {
            A.checkNotNullParameter(s, "name");
            A.checkNotNullParameter(list0, "cafes");
            return new Recommend(v, s, list0);
        }

        public static Recommend copy$default(Recommend homeRecommendCafeItem$Recommend0, long v, String s, List list0, int v1, Object object0) {
            if((v1 & 1) != 0) {
                v = homeRecommendCafeItem$Recommend0.id;
            }
            if((v1 & 2) != 0) {
                s = homeRecommendCafeItem$Recommend0.name;
            }
            if((v1 & 4) != 0) {
                list0 = homeRecommendCafeItem$Recommend0.cafes;
            }
            return homeRecommendCafeItem$Recommend0.copy(v, s, list0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof Recommend)) {
                return false;
            }
            if(this.id != ((Recommend)object0).id) {
                return false;
            }
            return A.areEqual(this.name, ((Recommend)object0).name) ? A.areEqual(this.cafes, ((Recommend)object0).cafes) : false;
        }

        public final List getCafes() {
            return this.cafes;
        }

        public final long getId() {
            return this.id;
        }

        public final String getName() {
            return this.name;
        }

        @Override
        public int hashCode() {
            return this.cafes.hashCode() + j0.e(Long.hashCode(this.id) * 0x1F, 0x1F, this.name);
        }

        @Override
        public String toString() {
            StringBuilder stringBuilder0 = z.n("Recommend(id=", this.id, ", name=", this.name);
            stringBuilder0.append(", cafes=");
            stringBuilder0.append(this.cafes);
            stringBuilder0.append(")");
            return stringBuilder0.toString();
        }
    }

    public static final int $stable;
    public static final net.daum.android.cafe.v5.presentation.model.home.HomeRecommendCafeItem.Companion Companion;
    private final List recommends;

    static {
        HomeRecommendCafeItem.Companion = new net.daum.android.cafe.v5.presentation.model.home.HomeRecommendCafeItem.Companion(null);
        HomeRecommendCafeItem.$stable = 8;
    }

    public HomeRecommendCafeItem(List list0) {
        A.checkNotNullParameter(list0, "recommends");
        super();
        this.recommends = list0;
    }

    public final List component1() {
        return this.recommends;
    }

    public final HomeRecommendCafeItem copy(List list0) {
        A.checkNotNullParameter(list0, "recommends");
        return new HomeRecommendCafeItem(list0);
    }

    public static HomeRecommendCafeItem copy$default(HomeRecommendCafeItem homeRecommendCafeItem0, List list0, int v, Object object0) {
        if((v & 1) != 0) {
            list0 = homeRecommendCafeItem0.recommends;
        }
        return homeRecommendCafeItem0.copy(list0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof HomeRecommendCafeItem ? A.areEqual(this.recommends, ((HomeRecommendCafeItem)object0).recommends) : false;
    }

    @Override  // net.daum.android.cafe.v5.presentation.model.home.HomeItem
    public String getContentType() {
        return HomeItem.super.getContentType();
    }

    public final List getRecommends() {
        return this.recommends;
    }

    @Override  // net.daum.android.cafe.v5.presentation.model.home.HomeItem
    public boolean hasBottomSpace() {
        return HomeItem.super.hasBottomSpace();
    }

    @Override
    public int hashCode() {
        return this.recommends.hashCode();
    }

    @Override
    public String toString() {
        return "HomeRecommendCafeItem(recommends=" + this.recommends + ")";
    }
}

