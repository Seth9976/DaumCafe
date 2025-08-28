package net.daum.android.cafe.v5.domain.model.home;

import androidx.compose.animation.j0;
import com.google.common.base.z;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;
import net.daum.android.cafe.widget.errorlayout.d;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001:\u0004\u0013\u0014\u0015\u0016B\u0015\u0012\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000F\u0010\t\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001A\u00020\u00002\u000E\b\u0002\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000B\u001A\u00020\f2\b\u0010\r\u001A\u0004\u0018\u00010\u000EHÖ\u0003J\t\u0010\u000F\u001A\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001A\u00020\u0012HÖ\u0001R\u0017\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\b¨\u0006\u0017"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/home/HomeRecommendCafeItemModel;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeItemModel;", "recommends", "", "Lnet/daum/android/cafe/v5/domain/model/home/HomeRecommendCafeItemModel$Recommend;", "<init>", "(Ljava/util/List;)V", "getRecommends", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "Recommend", "Cafe", "CafeArticle", "Category", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class HomeRecommendCafeItemModel implements HomeItemModel {
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0003\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001A\u00020\t\u0012\u0006\u0010\n\u001A\u00020\u0003\u0012\u0006\u0010\u000B\u001A\u00020\t\u0012\f\u0010\f\u001A\b\u0012\u0004\u0012\u00020\u000E0\r\u00A2\u0006\u0004\b\u000F\u0010\u0010J\t\u0010\u001D\u001A\u00020\u0003H\u00C6\u0003J\t\u0010\u001E\u001A\u00020\u0003H\u00C6\u0003J\t\u0010\u001F\u001A\u00020\u0003H\u00C6\u0003J\t\u0010 \u001A\u00020\u0003H\u00C6\u0003J\u000B\u0010!\u001A\u0004\u0018\u00010\u0003H\u00C6\u0003J\t\u0010\"\u001A\u00020\tH\u00C6\u0003J\t\u0010#\u001A\u00020\u0003H\u00C6\u0003J\t\u0010$\u001A\u00020\tH\u00C6\u0003J\u000F\u0010%\u001A\b\u0012\u0004\u0012\u00020\u000E0\rH\u00C6\u0003Jk\u0010&\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u00032\b\b\u0002\u0010\u0006\u001A\u00020\u00032\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001A\u00020\t2\b\b\u0002\u0010\n\u001A\u00020\u00032\b\b\u0002\u0010\u000B\u001A\u00020\t2\u000E\b\u0002\u0010\f\u001A\b\u0012\u0004\u0012\u00020\u000E0\rH\u00C6\u0001J\u0013\u0010\'\u001A\u00020(2\b\u0010)\u001A\u0004\u0018\u00010*H\u00D6\u0003J\t\u0010+\u001A\u00020\tH\u00D6\u0001J\t\u0010,\u001A\u00020\u0003H\u00D6\u0001R\u0011\u0010\u0002\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0012R\u0011\u0010\u0006\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u0012R\u0013\u0010\u0007\u001A\u0004\u0018\u00010\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0012R\u0011\u0010\b\u001A\u00020\t\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0017\u0010\u0018R\u0011\u0010\n\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0019\u0010\u0012R\u0011\u0010\u000B\u001A\u00020\t\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001A\u0010\u0018R\u0017\u0010\f\u001A\b\u0012\u0004\u0012\u00020\u000E0\r\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001B\u0010\u001C\u00A8\u0006-"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/home/HomeRecommendCafeItemModel$Cafe;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "grpId", "", "grpCode", "grpName", "description", "iconImg", "memberCount", "", "rankLevelName", "rankLevel", "articles", "", "Lnet/daum/android/cafe/v5/domain/model/home/HomeRecommendCafeItemModel$CafeArticle;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ILjava/util/List;)V", "getGrpId", "()Ljava/lang/String;", "getGrpCode", "getGrpName", "getDescription", "getIconImg", "getMemberCount", "()I", "getRankLevelName", "getRankLevel", "getArticles", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "hashCode", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Cafe implements a {
        public static final int $stable = 8;
        private final List articles;
        private final String description;
        private final String grpCode;
        private final String grpId;
        private final String grpName;
        private final String iconImg;
        private final int memberCount;
        private final int rankLevel;
        private final String rankLevelName;

        public Cafe(String s, String s1, String s2, String s3, String s4, int v, String s5, int v1, List list0) {
            A.checkNotNullParameter(s, "grpId");
            A.checkNotNullParameter(s1, "grpCode");
            A.checkNotNullParameter(s2, "grpName");
            A.checkNotNullParameter(s3, "description");
            A.checkNotNullParameter(s5, "rankLevelName");
            A.checkNotNullParameter(list0, "articles");
            super();
            this.grpId = s;
            this.grpCode = s1;
            this.grpName = s2;
            this.description = s3;
            this.iconImg = s4;
            this.memberCount = v;
            this.rankLevelName = s5;
            this.rankLevel = v1;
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

        public final int component6() {
            return this.memberCount;
        }

        public final String component7() {
            return this.rankLevelName;
        }

        public final int component8() {
            return this.rankLevel;
        }

        public final List component9() {
            return this.articles;
        }

        public final Cafe copy(String s, String s1, String s2, String s3, String s4, int v, String s5, int v1, List list0) {
            A.checkNotNullParameter(s, "grpId");
            A.checkNotNullParameter(s1, "grpCode");
            A.checkNotNullParameter(s2, "grpName");
            A.checkNotNullParameter(s3, "description");
            A.checkNotNullParameter(s5, "rankLevelName");
            A.checkNotNullParameter(list0, "articles");
            return new Cafe(s, s1, s2, s3, s4, v, s5, v1, list0);
        }

        public static Cafe copy$default(Cafe homeRecommendCafeItemModel$Cafe0, String s, String s1, String s2, String s3, String s4, int v, String s5, int v1, List list0, int v2, Object object0) {
            String s6 = (v2 & 1) == 0 ? s : homeRecommendCafeItemModel$Cafe0.grpId;
            String s7 = (v2 & 2) == 0 ? s1 : homeRecommendCafeItemModel$Cafe0.grpCode;
            String s8 = (v2 & 4) == 0 ? s2 : homeRecommendCafeItemModel$Cafe0.grpName;
            String s9 = (v2 & 8) == 0 ? s3 : homeRecommendCafeItemModel$Cafe0.description;
            String s10 = (v2 & 16) == 0 ? s4 : homeRecommendCafeItemModel$Cafe0.iconImg;
            int v3 = (v2 & 0x20) == 0 ? v : homeRecommendCafeItemModel$Cafe0.memberCount;
            String s11 = (v2 & 0x40) == 0 ? s5 : homeRecommendCafeItemModel$Cafe0.rankLevelName;
            int v4 = (v2 & 0x80) == 0 ? v1 : homeRecommendCafeItemModel$Cafe0.rankLevel;
            return (v2 & 0x100) == 0 ? homeRecommendCafeItemModel$Cafe0.copy(s6, s7, s8, s9, s10, v3, s11, v4, list0) : homeRecommendCafeItemModel$Cafe0.copy(s6, s7, s8, s9, s10, v3, s11, v4, homeRecommendCafeItemModel$Cafe0.articles);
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
            if(this.memberCount != ((Cafe)object0).memberCount) {
                return false;
            }
            if(!A.areEqual(this.rankLevelName, ((Cafe)object0).rankLevelName)) {
                return false;
            }
            return this.rankLevel == ((Cafe)object0).rankLevel ? A.areEqual(this.articles, ((Cafe)object0).articles) : false;
        }

        public final List getArticles() {
            return this.articles;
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

        public final int getMemberCount() {
            return this.memberCount;
        }

        public final int getRankLevel() {
            return this.rankLevel;
        }

        public final String getRankLevelName() {
            return this.rankLevelName;
        }

        @Override
        public int hashCode() {
            int v = j0.e(j0.e(j0.e(this.grpId.hashCode() * 0x1F, 0x1F, this.grpCode), 0x1F, this.grpName), 0x1F, this.description);
            return this.iconImg == null ? this.articles.hashCode() + j0.c(this.rankLevel, j0.e(j0.c(this.memberCount, v * 0x1F, 0x1F), 0x1F, this.rankLevelName), 0x1F) : this.articles.hashCode() + j0.c(this.rankLevel, j0.e(j0.c(this.memberCount, (v + this.iconImg.hashCode()) * 0x1F, 0x1F), 0x1F, this.rankLevelName), 0x1F);
        }

        @Override
        public String toString() {
            StringBuilder stringBuilder0 = androidx.compose.ui.contentcapture.a.w("Cafe(grpId=", this.grpId, ", grpCode=", this.grpCode, ", grpName=");
            z.z(stringBuilder0, this.grpName, ", description=", this.description, ", iconImg=");
            androidx.compose.ui.contentcapture.a.A(this.memberCount, this.iconImg, ", memberCount=", ", rankLevelName=", stringBuilder0);
            androidx.compose.ui.contentcapture.a.A(this.rankLevel, this.rankLevelName, ", rankLevel=", ", articles=", stringBuilder0);
            return d.d(stringBuilder0, this.articles, ")");
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0003\u0012\u0006\u0010\u0007\u001A\u00020\u0003\u0012\u0006\u0010\b\u001A\u00020\t¢\u0006\u0004\b\n\u0010\u000BJ\u000B\u0010\u0014\u001A\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0015\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001A\u00020\tHÆ\u0003JG\u0010\u001A\u001A\u00020\u00002\n\b\u0002\u0010\u0002\u001A\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u00032\b\b\u0002\u0010\u0006\u001A\u00020\u00032\b\b\u0002\u0010\u0007\u001A\u00020\u00032\b\b\u0002\u0010\b\u001A\u00020\tHÆ\u0001J\u0013\u0010\u001B\u001A\u00020\u001C2\b\u0010\u001D\u001A\u0004\u0018\u00010\u001EHÖ\u0003J\t\u0010\u001F\u001A\u00020 HÖ\u0001J\t\u0010!\u001A\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\rR\u0011\u0010\u0005\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\rR\u0011\u0010\u0006\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001A\u00020\t¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0013¨\u0006\""}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/home/HomeRecommendCafeItemModel$CafeArticle;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "representationImage", "", "title", "grpId", "groCode", "fldId", "dataId", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "getRepresentationImage", "()Ljava/lang/String;", "getTitle", "getGrpId", "getGroCode", "getFldId", "getDataId", "()J", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class CafeArticle implements a {
        public static final int $stable;
        private final long dataId;
        private final String fldId;
        private final String groCode;
        private final String grpId;
        private final String representationImage;
        private final String title;

        public CafeArticle(String s, String s1, String s2, String s3, String s4, long v) {
            A.checkNotNullParameter(s1, "title");
            A.checkNotNullParameter(s2, "grpId");
            A.checkNotNullParameter(s3, "groCode");
            A.checkNotNullParameter(s4, "fldId");
            super();
            this.representationImage = s;
            this.title = s1;
            this.grpId = s2;
            this.groCode = s3;
            this.fldId = s4;
            this.dataId = v;
        }

        public final String component1() {
            return this.representationImage;
        }

        public final String component2() {
            return this.title;
        }

        public final String component3() {
            return this.grpId;
        }

        public final String component4() {
            return this.groCode;
        }

        public final String component5() {
            return this.fldId;
        }

        public final long component6() {
            return this.dataId;
        }

        public final CafeArticle copy(String s, String s1, String s2, String s3, String s4, long v) {
            A.checkNotNullParameter(s1, "title");
            A.checkNotNullParameter(s2, "grpId");
            A.checkNotNullParameter(s3, "groCode");
            A.checkNotNullParameter(s4, "fldId");
            return new CafeArticle(s, s1, s2, s3, s4, v);
        }

        public static CafeArticle copy$default(CafeArticle homeRecommendCafeItemModel$CafeArticle0, String s, String s1, String s2, String s3, String s4, long v, int v1, Object object0) {
            if((v1 & 1) != 0) {
                s = homeRecommendCafeItemModel$CafeArticle0.representationImage;
            }
            if((v1 & 2) != 0) {
                s1 = homeRecommendCafeItemModel$CafeArticle0.title;
            }
            if((v1 & 4) != 0) {
                s2 = homeRecommendCafeItemModel$CafeArticle0.grpId;
            }
            if((v1 & 8) != 0) {
                s3 = homeRecommendCafeItemModel$CafeArticle0.groCode;
            }
            if((v1 & 16) != 0) {
                s4 = homeRecommendCafeItemModel$CafeArticle0.fldId;
            }
            if((v1 & 0x20) != 0) {
                v = homeRecommendCafeItemModel$CafeArticle0.dataId;
            }
            return homeRecommendCafeItemModel$CafeArticle0.copy(s, s1, s2, s3, s4, v);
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
            if(!A.areEqual(this.grpId, ((CafeArticle)object0).grpId)) {
                return false;
            }
            if(!A.areEqual(this.groCode, ((CafeArticle)object0).groCode)) {
                return false;
            }
            return A.areEqual(this.fldId, ((CafeArticle)object0).fldId) ? this.dataId == ((CafeArticle)object0).dataId : false;
        }

        public final long getDataId() {
            return this.dataId;
        }

        public final String getFldId() {
            return this.fldId;
        }

        public final String getGroCode() {
            return this.groCode;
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
            return this.representationImage == null ? Long.hashCode(this.dataId) + j0.e(j0.e(j0.e(j0.e(0, 0x1F, this.title), 0x1F, this.grpId), 0x1F, this.groCode), 0x1F, this.fldId) : Long.hashCode(this.dataId) + j0.e(j0.e(j0.e(j0.e(this.representationImage.hashCode() * 0x1F, 0x1F, this.title), 0x1F, this.grpId), 0x1F, this.groCode), 0x1F, this.fldId);
        }

        @Override
        public String toString() {
            StringBuilder stringBuilder0 = androidx.compose.ui.contentcapture.a.w("CafeArticle(representationImage=", this.representationImage, ", title=", this.title, ", grpId=");
            z.z(stringBuilder0, this.grpId, ", groCode=", this.groCode, ", fldId=");
            stringBuilder0.append(this.fldId);
            stringBuilder0.append(", dataId=");
            stringBuilder0.append(this.dataId);
            stringBuilder0.append(")");
            return stringBuilder0.toString();
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0002\b\n\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001A\u00020\u0003HÆ\u0003J\t\u0010\r\u001A\u00020\u0005HÆ\u0003J\u001D\u0010\u000E\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u0005HÆ\u0001J\u0013\u0010\u000F\u001A\u00020\u00102\b\u0010\u0011\u001A\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001A\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001A\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000B¨\u0006\u0016"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/home/HomeRecommendCafeItemModel$Category;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "id", "", "name", "", "<init>", "(JLjava/lang/String;)V", "getId", "()J", "getName", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Category implements a {
        public static final int $stable;
        private final long id;
        private final String name;

        public Category(long v, String s) {
            A.checkNotNullParameter(s, "name");
            super();
            this.id = v;
            this.name = s;
        }

        public final long component1() {
            return this.id;
        }

        public final String component2() {
            return this.name;
        }

        public final Category copy(long v, String s) {
            A.checkNotNullParameter(s, "name");
            return new Category(v, s);
        }

        public static Category copy$default(Category homeRecommendCafeItemModel$Category0, long v, String s, int v1, Object object0) {
            if((v1 & 1) != 0) {
                v = homeRecommendCafeItemModel$Category0.id;
            }
            if((v1 & 2) != 0) {
                s = homeRecommendCafeItemModel$Category0.name;
            }
            return homeRecommendCafeItemModel$Category0.copy(v, s);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof Category)) {
                return false;
            }
            return this.id == ((Category)object0).id ? A.areEqual(this.name, ((Category)object0).name) : false;
        }

        public final long getId() {
            return this.id;
        }

        public final String getName() {
            return this.name;
        }

        @Override
        public int hashCode() {
            return this.name.hashCode() + Long.hashCode(this.id) * 0x1F;
        }

        @Override
        public String toString() {
            StringBuilder stringBuilder0 = z.n("Category(id=", this.id, ", name=", this.name);
            stringBuilder0.append(")");
            return stringBuilder0.toString();
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001D\u0012\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000F\u0010\r\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000E\u001A\u00020\u0006HÆ\u0003J#\u0010\u000F\u001A\u00020\u00002\u000E\b\u0002\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u0006HÆ\u0001J\u0013\u0010\u0010\u001A\u00020\u00112\b\u0010\u0012\u001A\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001A\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001A\u00020\u0017HÖ\u0001R\u0017\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\f¨\u0006\u0018"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/home/HomeRecommendCafeItemModel$Recommend;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "cafes", "", "Lnet/daum/android/cafe/v5/domain/model/home/HomeRecommendCafeItemModel$Cafe;", "category", "Lnet/daum/android/cafe/v5/domain/model/home/HomeRecommendCafeItemModel$Category;", "<init>", "(Ljava/util/List;Lnet/daum/android/cafe/v5/domain/model/home/HomeRecommendCafeItemModel$Category;)V", "getCafes", "()Ljava/util/List;", "getCategory", "()Lnet/daum/android/cafe/v5/domain/model/home/HomeRecommendCafeItemModel$Category;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Recommend implements a {
        public static final int $stable = 8;
        private final List cafes;
        private final Category category;

        public Recommend(List list0, Category homeRecommendCafeItemModel$Category0) {
            A.checkNotNullParameter(list0, "cafes");
            A.checkNotNullParameter(homeRecommendCafeItemModel$Category0, "category");
            super();
            this.cafes = list0;
            this.category = homeRecommendCafeItemModel$Category0;
        }

        public final List component1() {
            return this.cafes;
        }

        public final Category component2() {
            return this.category;
        }

        public final Recommend copy(List list0, Category homeRecommendCafeItemModel$Category0) {
            A.checkNotNullParameter(list0, "cafes");
            A.checkNotNullParameter(homeRecommendCafeItemModel$Category0, "category");
            return new Recommend(list0, homeRecommendCafeItemModel$Category0);
        }

        public static Recommend copy$default(Recommend homeRecommendCafeItemModel$Recommend0, List list0, Category homeRecommendCafeItemModel$Category0, int v, Object object0) {
            if((v & 1) != 0) {
                list0 = homeRecommendCafeItemModel$Recommend0.cafes;
            }
            if((v & 2) != 0) {
                homeRecommendCafeItemModel$Category0 = homeRecommendCafeItemModel$Recommend0.category;
            }
            return homeRecommendCafeItemModel$Recommend0.copy(list0, homeRecommendCafeItemModel$Category0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof Recommend)) {
                return false;
            }
            return A.areEqual(this.cafes, ((Recommend)object0).cafes) ? A.areEqual(this.category, ((Recommend)object0).category) : false;
        }

        public final List getCafes() {
            return this.cafes;
        }

        public final Category getCategory() {
            return this.category;
        }

        @Override
        public int hashCode() {
            return this.category.hashCode() + this.cafes.hashCode() * 0x1F;
        }

        @Override
        public String toString() {
            return "Recommend(cafes=" + this.cafes + ", category=" + this.category + ")";
        }
    }

    public static final int $stable = 8;
    private final List recommends;

    public HomeRecommendCafeItemModel(List list0) {
        A.checkNotNullParameter(list0, "recommends");
        super();
        this.recommends = list0;
    }

    public final List component1() {
        return this.recommends;
    }

    public final HomeRecommendCafeItemModel copy(List list0) {
        A.checkNotNullParameter(list0, "recommends");
        return new HomeRecommendCafeItemModel(list0);
    }

    public static HomeRecommendCafeItemModel copy$default(HomeRecommendCafeItemModel homeRecommendCafeItemModel0, List list0, int v, Object object0) {
        if((v & 1) != 0) {
            list0 = homeRecommendCafeItemModel0.recommends;
        }
        return homeRecommendCafeItemModel0.copy(list0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof HomeRecommendCafeItemModel ? A.areEqual(this.recommends, ((HomeRecommendCafeItemModel)object0).recommends) : false;
    }

    public final List getRecommends() {
        return this.recommends;
    }

    @Override
    public int hashCode() {
        return this.recommends.hashCode();
    }

    @Override
    public String toString() {
        return "HomeRecommendCafeItemModel(recommends=" + this.recommends + ")";
    }
}

