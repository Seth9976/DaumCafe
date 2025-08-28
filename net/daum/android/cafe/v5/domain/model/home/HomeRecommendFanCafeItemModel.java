package net.daum.android.cafe.v5.domain.model.home;

import B.e;
import androidx.compose.animation.j0;
import com.google.common.base.z;
import java.time.OffsetDateTime;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;
import net.daum.android.cafe.widget.errorlayout.d;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000B\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001:\u0005\u001B\u001C\u001D\u001E\u001FB1\u0012\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\f\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\u0004\b\t\u0010\nJ\u000F\u0010\u000F\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000F\u0010\u0010\u001A\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\u000F\u0010\u0011\u001A\b\u0012\u0004\u0012\u00020\b0\u0003HÆ\u0003J9\u0010\u0012\u001A\u00020\u00002\u000E\b\u0002\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u00032\u000E\b\u0002\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00060\u00032\u000E\b\u0002\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\b0\u0003HÆ\u0001J\u0013\u0010\u0013\u001A\u00020\u00142\b\u0010\u0015\u001A\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001A\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001A\u00020\u001AHÖ\u0001R\u0017\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\fR\u0017\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\fR\u0017\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\f¨\u0006 "}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/home/HomeRecommendFanCafeItemModel;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeItemModel;", "recommendFanCafes", "", "Lnet/daum/android/cafe/v5/domain/model/home/HomeRecommendFanCafeItemModel$RecommendFanCafe;", "fandomCafe", "Lnet/daum/android/cafe/v5/domain/model/home/HomeRecommendFanCafeItemModel$FandomCafe;", "starArticles", "Lnet/daum/android/cafe/v5/domain/model/home/HomeRecommendFanCafeItemModel$StarArticles;", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getRecommendFanCafes", "()Ljava/util/List;", "getFandomCafe", "getStarArticles", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RecommendFanCafe", "FanCafe", "FandomCafe", "StarArticles", "StarArticle", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class HomeRecommendFanCafeItemModel implements HomeItemModel {
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0004\n\u0002\u0010\u000B\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b)\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B\u007F\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0003\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\u0006\u0010\t\u001A\u00020\u0003\u0012\u0006\u0010\n\u001A\u00020\b\u0012\u0006\u0010\u000B\u001A\u00020\b\u0012\u0006\u0010\f\u001A\u00020\r\u0012\u0006\u0010\u000E\u001A\u00020\b\u0012\u0006\u0010\u000F\u001A\u00020\u0003\u0012\u0006\u0010\u0010\u001A\u00020\u0003\u0012\u0006\u0010\u0011\u001A\u00020\u0003\u0012\u0006\u0010\u0012\u001A\u00020\u0003\u0012\u0006\u0010\u0013\u001A\u00020\u0003\u00A2\u0006\u0004\b\u0014\u0010\u0015J\t\u0010%\u001A\u00020\u0003H\u00C6\u0003J\t\u0010&\u001A\u00020\u0003H\u00C6\u0003J\t\u0010\'\u001A\u00020\u0003H\u00C6\u0003J\t\u0010(\u001A\u00020\u0003H\u00C6\u0003J\t\u0010)\u001A\u00020\bH\u00C6\u0003J\t\u0010*\u001A\u00020\u0003H\u00C6\u0003J\t\u0010+\u001A\u00020\bH\u00C6\u0003J\t\u0010,\u001A\u00020\bH\u00C6\u0003J\t\u0010-\u001A\u00020\rH\u00C6\u0003J\t\u0010.\u001A\u00020\bH\u00C6\u0003J\t\u0010/\u001A\u00020\u0003H\u00C6\u0003J\t\u00100\u001A\u00020\u0003H\u00C6\u0003J\t\u00101\u001A\u00020\u0003H\u00C6\u0003J\t\u00102\u001A\u00020\u0003H\u00C6\u0003J\t\u00103\u001A\u00020\u0003H\u00C6\u0003J\u009F\u0001\u00104\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u00032\b\b\u0002\u0010\u0006\u001A\u00020\u00032\b\b\u0002\u0010\u0007\u001A\u00020\b2\b\b\u0002\u0010\t\u001A\u00020\u00032\b\b\u0002\u0010\n\u001A\u00020\b2\b\b\u0002\u0010\u000B\u001A\u00020\b2\b\b\u0002\u0010\f\u001A\u00020\r2\b\b\u0002\u0010\u000E\u001A\u00020\b2\b\b\u0002\u0010\u000F\u001A\u00020\u00032\b\b\u0002\u0010\u0010\u001A\u00020\u00032\b\b\u0002\u0010\u0011\u001A\u00020\u00032\b\b\u0002\u0010\u0012\u001A\u00020\u00032\b\b\u0002\u0010\u0013\u001A\u00020\u0003H\u00C6\u0001J\u0013\u00105\u001A\u00020\b2\b\u00106\u001A\u0004\u0018\u000107H\u00D6\u0003J\t\u00108\u001A\u00020\rH\u00D6\u0001J\t\u00109\u001A\u00020\u0003H\u00D6\u0001R\u0011\u0010\u0002\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0018\u0010\u0017R\u0011\u0010\u0005\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0019\u0010\u0017R\u0011\u0010\u0006\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001A\u0010\u0017R\u0011\u0010\u0007\u001A\u00020\b\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\u001BR\u0011\u0010\t\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001C\u0010\u0017R\u0011\u0010\n\u001A\u00020\b\u00A2\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u001BR\u0011\u0010\u000B\u001A\u00020\b\u00A2\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\u001BR\u0011\u0010\f\u001A\u00020\r\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001D\u0010\u001ER\u0011\u0010\u000E\u001A\u00020\b\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001F\u0010\u001BR\u0011\u0010\u000F\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b \u0010\u0017R\u0011\u0010\u0010\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b!\u0010\u0017R\u0011\u0010\u0011\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\"\u0010\u0017R\u0011\u0010\u0012\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b#\u0010\u0017R\u0011\u0010\u0013\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b$\u0010\u0017\u00A8\u0006:"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/home/HomeRecommendFanCafeItemModel$FanCafe;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "grpId", "", "grpCode", "grpName", "starName", "isOfficial", "", "regDt", "isManage", "isStarJoin", "cheerWidgetId", "", "useCheerWidget", "categoryName", "categoryId", "sectionImageUrl", "rankingImageUrl", "topRankImageUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;ZZIZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getGrpId", "()Ljava/lang/String;", "getGrpCode", "getGrpName", "getStarName", "()Z", "getRegDt", "getCheerWidgetId", "()I", "getUseCheerWidget", "getCategoryName", "getCategoryId", "getSectionImageUrl", "getRankingImageUrl", "getTopRankImageUrl", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "equals", "other", "", "hashCode", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class FanCafe implements a {
        public static final int $stable;
        private final String categoryId;
        private final String categoryName;
        private final int cheerWidgetId;
        private final String grpCode;
        private final String grpId;
        private final String grpName;
        private final boolean isManage;
        private final boolean isOfficial;
        private final boolean isStarJoin;
        private final String rankingImageUrl;
        private final String regDt;
        private final String sectionImageUrl;
        private final String starName;
        private final String topRankImageUrl;
        private final boolean useCheerWidget;

        public FanCafe(String s, String s1, String s2, String s3, boolean z, String s4, boolean z1, boolean z2, int v, boolean z3, String s5, String s6, String s7, String s8, String s9) {
            A.checkNotNullParameter(s, "grpId");
            A.checkNotNullParameter(s1, "grpCode");
            A.checkNotNullParameter(s2, "grpName");
            A.checkNotNullParameter(s3, "starName");
            A.checkNotNullParameter(s4, "regDt");
            A.checkNotNullParameter(s5, "categoryName");
            A.checkNotNullParameter(s6, "categoryId");
            A.checkNotNullParameter(s7, "sectionImageUrl");
            A.checkNotNullParameter(s8, "rankingImageUrl");
            A.checkNotNullParameter(s9, "topRankImageUrl");
            super();
            this.grpId = s;
            this.grpCode = s1;
            this.grpName = s2;
            this.starName = s3;
            this.isOfficial = z;
            this.regDt = s4;
            this.isManage = z1;
            this.isStarJoin = z2;
            this.cheerWidgetId = v;
            this.useCheerWidget = z3;
            this.categoryName = s5;
            this.categoryId = s6;
            this.sectionImageUrl = s7;
            this.rankingImageUrl = s8;
            this.topRankImageUrl = s9;
        }

        public final String component1() {
            return this.grpId;
        }

        public final boolean component10() {
            return this.useCheerWidget;
        }

        public final String component11() {
            return this.categoryName;
        }

        public final String component12() {
            return this.categoryId;
        }

        public final String component13() {
            return this.sectionImageUrl;
        }

        public final String component14() {
            return this.rankingImageUrl;
        }

        public final String component15() {
            return this.topRankImageUrl;
        }

        public final String component2() {
            return this.grpCode;
        }

        public final String component3() {
            return this.grpName;
        }

        public final String component4() {
            return this.starName;
        }

        public final boolean component5() {
            return this.isOfficial;
        }

        public final String component6() {
            return this.regDt;
        }

        public final boolean component7() {
            return this.isManage;
        }

        public final boolean component8() {
            return this.isStarJoin;
        }

        public final int component9() {
            return this.cheerWidgetId;
        }

        public final FanCafe copy(String s, String s1, String s2, String s3, boolean z, String s4, boolean z1, boolean z2, int v, boolean z3, String s5, String s6, String s7, String s8, String s9) {
            A.checkNotNullParameter(s, "grpId");
            A.checkNotNullParameter(s1, "grpCode");
            A.checkNotNullParameter(s2, "grpName");
            A.checkNotNullParameter(s3, "starName");
            A.checkNotNullParameter(s4, "regDt");
            A.checkNotNullParameter(s5, "categoryName");
            A.checkNotNullParameter(s6, "categoryId");
            A.checkNotNullParameter(s7, "sectionImageUrl");
            A.checkNotNullParameter(s8, "rankingImageUrl");
            A.checkNotNullParameter(s9, "topRankImageUrl");
            return new FanCafe(s, s1, s2, s3, z, s4, z1, z2, v, z3, s5, s6, s7, s8, s9);
        }

        public static FanCafe copy$default(FanCafe homeRecommendFanCafeItemModel$FanCafe0, String s, String s1, String s2, String s3, boolean z, String s4, boolean z1, boolean z2, int v, boolean z3, String s5, String s6, String s7, String s8, String s9, int v1, Object object0) {
            String s10 = (v1 & 1) == 0 ? s : homeRecommendFanCafeItemModel$FanCafe0.grpId;
            String s11 = (v1 & 2) == 0 ? s1 : homeRecommendFanCafeItemModel$FanCafe0.grpCode;
            String s12 = (v1 & 4) == 0 ? s2 : homeRecommendFanCafeItemModel$FanCafe0.grpName;
            String s13 = (v1 & 8) == 0 ? s3 : homeRecommendFanCafeItemModel$FanCafe0.starName;
            boolean z4 = (v1 & 16) == 0 ? z : homeRecommendFanCafeItemModel$FanCafe0.isOfficial;
            String s14 = (v1 & 0x20) == 0 ? s4 : homeRecommendFanCafeItemModel$FanCafe0.regDt;
            boolean z5 = (v1 & 0x40) == 0 ? z1 : homeRecommendFanCafeItemModel$FanCafe0.isManage;
            boolean z6 = (v1 & 0x80) == 0 ? z2 : homeRecommendFanCafeItemModel$FanCafe0.isStarJoin;
            int v2 = (v1 & 0x100) == 0 ? v : homeRecommendFanCafeItemModel$FanCafe0.cheerWidgetId;
            boolean z7 = (v1 & 0x200) == 0 ? z3 : homeRecommendFanCafeItemModel$FanCafe0.useCheerWidget;
            String s15 = (v1 & 0x400) == 0 ? s5 : homeRecommendFanCafeItemModel$FanCafe0.categoryName;
            String s16 = (v1 & 0x800) == 0 ? s6 : homeRecommendFanCafeItemModel$FanCafe0.categoryId;
            String s17 = (v1 & 0x1000) == 0 ? s7 : homeRecommendFanCafeItemModel$FanCafe0.sectionImageUrl;
            String s18 = (v1 & 0x2000) == 0 ? s8 : homeRecommendFanCafeItemModel$FanCafe0.rankingImageUrl;
            return (v1 & 0x4000) == 0 ? homeRecommendFanCafeItemModel$FanCafe0.copy(s10, s11, s12, s13, z4, s14, z5, z6, v2, z7, s15, s16, s17, s18, s9) : homeRecommendFanCafeItemModel$FanCafe0.copy(s10, s11, s12, s13, z4, s14, z5, z6, v2, z7, s15, s16, s17, s18, homeRecommendFanCafeItemModel$FanCafe0.topRankImageUrl);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof FanCafe)) {
                return false;
            }
            if(!A.areEqual(this.grpId, ((FanCafe)object0).grpId)) {
                return false;
            }
            if(!A.areEqual(this.grpCode, ((FanCafe)object0).grpCode)) {
                return false;
            }
            if(!A.areEqual(this.grpName, ((FanCafe)object0).grpName)) {
                return false;
            }
            if(!A.areEqual(this.starName, ((FanCafe)object0).starName)) {
                return false;
            }
            if(this.isOfficial != ((FanCafe)object0).isOfficial) {
                return false;
            }
            if(!A.areEqual(this.regDt, ((FanCafe)object0).regDt)) {
                return false;
            }
            if(this.isManage != ((FanCafe)object0).isManage) {
                return false;
            }
            if(this.isStarJoin != ((FanCafe)object0).isStarJoin) {
                return false;
            }
            if(this.cheerWidgetId != ((FanCafe)object0).cheerWidgetId) {
                return false;
            }
            if(this.useCheerWidget != ((FanCafe)object0).useCheerWidget) {
                return false;
            }
            if(!A.areEqual(this.categoryName, ((FanCafe)object0).categoryName)) {
                return false;
            }
            if(!A.areEqual(this.categoryId, ((FanCafe)object0).categoryId)) {
                return false;
            }
            if(!A.areEqual(this.sectionImageUrl, ((FanCafe)object0).sectionImageUrl)) {
                return false;
            }
            return A.areEqual(this.rankingImageUrl, ((FanCafe)object0).rankingImageUrl) ? A.areEqual(this.topRankImageUrl, ((FanCafe)object0).topRankImageUrl) : false;
        }

        public final String getCategoryId() {
            return this.categoryId;
        }

        public final String getCategoryName() {
            return this.categoryName;
        }

        public final int getCheerWidgetId() {
            return this.cheerWidgetId;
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

        public final String getRankingImageUrl() {
            return this.rankingImageUrl;
        }

        public final String getRegDt() {
            return this.regDt;
        }

        public final String getSectionImageUrl() {
            return this.sectionImageUrl;
        }

        public final String getStarName() {
            return this.starName;
        }

        public final String getTopRankImageUrl() {
            return this.topRankImageUrl;
        }

        public final boolean getUseCheerWidget() {
            return this.useCheerWidget;
        }

        @Override
        public int hashCode() {
            return this.topRankImageUrl.hashCode() + j0.e(j0.e(j0.e(j0.e(j0.f(j0.c(this.cheerWidgetId, j0.f(j0.f(j0.e(j0.f(j0.e(j0.e(j0.e(this.grpId.hashCode() * 0x1F, 0x1F, this.grpCode), 0x1F, this.grpName), 0x1F, this.starName), 0x1F, this.isOfficial), 0x1F, this.regDt), 0x1F, this.isManage), 0x1F, this.isStarJoin), 0x1F), 0x1F, this.useCheerWidget), 0x1F, this.categoryName), 0x1F, this.categoryId), 0x1F, this.sectionImageUrl), 0x1F, this.rankingImageUrl);
        }

        public final boolean isManage() {
            return this.isManage;
        }

        public final boolean isOfficial() {
            return this.isOfficial;
        }

        public final boolean isStarJoin() {
            return this.isStarJoin;
        }

        @Override
        public String toString() {
            StringBuilder stringBuilder0 = androidx.compose.ui.contentcapture.a.w("FanCafe(grpId=", this.grpId, ", grpCode=", this.grpCode, ", grpName=");
            z.z(stringBuilder0, this.grpName, ", starName=", this.starName, ", isOfficial=");
            stringBuilder0.append(this.isOfficial);
            stringBuilder0.append(", regDt=");
            stringBuilder0.append(this.regDt);
            stringBuilder0.append(", isManage=");
            stringBuilder0.append(this.isManage);
            stringBuilder0.append(", isStarJoin=");
            stringBuilder0.append(this.isStarJoin);
            stringBuilder0.append(", cheerWidgetId=");
            stringBuilder0.append(this.cheerWidgetId);
            stringBuilder0.append(", useCheerWidget=");
            stringBuilder0.append(this.useCheerWidget);
            stringBuilder0.append(", categoryName=");
            z.z(stringBuilder0, this.categoryName, ", categoryId=", this.categoryId, ", sectionImageUrl=");
            z.z(stringBuilder0, this.sectionImageUrl, ", rankingImageUrl=", this.rankingImageUrl, ", topRankImageUrl=");
            return j0.r(stringBuilder0, this.topRankImageUrl, ")");
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b#\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0003\u0012\u0006\u0010\u0007\u001A\u00020\u0003\u0012\u0006\u0010\b\u001A\u00020\t\u0012\u0006\u0010\n\u001A\u00020\t\u0012\u0006\u0010\u000B\u001A\u00020\u0003\u0012\u0006\u0010\f\u001A\u00020\r\u0012\u0006\u0010\u000E\u001A\u00020\r\u0012\u0006\u0010\u000F\u001A\u00020\r\u0012\u0006\u0010\u0010\u001A\u00020\t\u00A2\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\"\u001A\u00020\u0003H\u00C6\u0003J\t\u0010#\u001A\u00020\u0003H\u00C6\u0003J\t\u0010$\u001A\u00020\u0003H\u00C6\u0003J\t\u0010%\u001A\u00020\u0003H\u00C6\u0003J\t\u0010&\u001A\u00020\u0003H\u00C6\u0003J\t\u0010\'\u001A\u00020\tH\u00C6\u0003J\t\u0010(\u001A\u00020\tH\u00C6\u0003J\t\u0010)\u001A\u00020\u0003H\u00C6\u0003J\t\u0010*\u001A\u00020\rH\u00C6\u0003J\t\u0010+\u001A\u00020\rH\u00C6\u0003J\t\u0010,\u001A\u00020\rH\u00C6\u0003J\t\u0010-\u001A\u00020\tH\u00C6\u0003J\u0081\u0001\u0010.\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u00032\b\b\u0002\u0010\u0006\u001A\u00020\u00032\b\b\u0002\u0010\u0007\u001A\u00020\u00032\b\b\u0002\u0010\b\u001A\u00020\t2\b\b\u0002\u0010\n\u001A\u00020\t2\b\b\u0002\u0010\u000B\u001A\u00020\u00032\b\b\u0002\u0010\f\u001A\u00020\r2\b\b\u0002\u0010\u000E\u001A\u00020\r2\b\b\u0002\u0010\u000F\u001A\u00020\r2\b\b\u0002\u0010\u0010\u001A\u00020\tH\u00C6\u0001J\u0013\u0010/\u001A\u00020\r2\b\u00100\u001A\u0004\u0018\u000101H\u00D6\u0003J\t\u00102\u001A\u00020\tH\u00D6\u0001J\t\u00103\u001A\u00020\u0003H\u00D6\u0001R\u0011\u0010\u0002\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0005\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0014R\u0011\u0010\u0006\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0017\u0010\u0014R\u0011\u0010\u0007\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0018\u0010\u0014R\u0011\u0010\b\u001A\u00020\t\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0019\u0010\u001AR\u0011\u0010\n\u001A\u00020\t\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001B\u0010\u001AR\u0011\u0010\u000B\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001C\u0010\u0014R\u0011\u0010\f\u001A\u00020\r\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001D\u0010\u001ER\u0011\u0010\u000E\u001A\u00020\r\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001F\u0010\u001ER\u0011\u0010\u000F\u001A\u00020\r\u00A2\u0006\b\n\u0000\u001A\u0004\b \u0010\u001ER\u0011\u0010\u0010\u001A\u00020\t\u00A2\u0006\b\n\u0000\u001A\u0004\b!\u0010\u001A\u00A8\u00064"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/home/HomeRecommendFanCafeItemModel$FandomCafe;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "grpId", "", "grpCode", "grpName", "starName", "profileImageUrl", "fandomCurrRank", "", "cafeCurrRank", "cafeLevelName", "manage", "", "starJoin", "official", "memberCount", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;ZZZI)V", "getGrpId", "()Ljava/lang/String;", "getGrpCode", "getGrpName", "getStarName", "getProfileImageUrl", "getFandomCurrRank", "()I", "getCafeCurrRank", "getCafeLevelName", "getManage", "()Z", "getStarJoin", "getOfficial", "getMemberCount", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "other", "", "hashCode", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class FandomCafe implements a {
        public static final int $stable;
        private final int cafeCurrRank;
        private final String cafeLevelName;
        private final int fandomCurrRank;
        private final String grpCode;
        private final String grpId;
        private final String grpName;
        private final boolean manage;
        private final int memberCount;
        private final boolean official;
        private final String profileImageUrl;
        private final boolean starJoin;
        private final String starName;

        public FandomCafe(String s, String s1, String s2, String s3, String s4, int v, int v1, String s5, boolean z, boolean z1, boolean z2, int v2) {
            A.checkNotNullParameter(s, "grpId");
            A.checkNotNullParameter(s1, "grpCode");
            A.checkNotNullParameter(s2, "grpName");
            A.checkNotNullParameter(s3, "starName");
            A.checkNotNullParameter(s4, "profileImageUrl");
            A.checkNotNullParameter(s5, "cafeLevelName");
            super();
            this.grpId = s;
            this.grpCode = s1;
            this.grpName = s2;
            this.starName = s3;
            this.profileImageUrl = s4;
            this.fandomCurrRank = v;
            this.cafeCurrRank = v1;
            this.cafeLevelName = s5;
            this.manage = z;
            this.starJoin = z1;
            this.official = z2;
            this.memberCount = v2;
        }

        public final String component1() {
            return this.grpId;
        }

        public final boolean component10() {
            return this.starJoin;
        }

        public final boolean component11() {
            return this.official;
        }

        public final int component12() {
            return this.memberCount;
        }

        public final String component2() {
            return this.grpCode;
        }

        public final String component3() {
            return this.grpName;
        }

        public final String component4() {
            return this.starName;
        }

        public final String component5() {
            return this.profileImageUrl;
        }

        public final int component6() {
            return this.fandomCurrRank;
        }

        public final int component7() {
            return this.cafeCurrRank;
        }

        public final String component8() {
            return this.cafeLevelName;
        }

        public final boolean component9() {
            return this.manage;
        }

        public final FandomCafe copy(String s, String s1, String s2, String s3, String s4, int v, int v1, String s5, boolean z, boolean z1, boolean z2, int v2) {
            A.checkNotNullParameter(s, "grpId");
            A.checkNotNullParameter(s1, "grpCode");
            A.checkNotNullParameter(s2, "grpName");
            A.checkNotNullParameter(s3, "starName");
            A.checkNotNullParameter(s4, "profileImageUrl");
            A.checkNotNullParameter(s5, "cafeLevelName");
            return new FandomCafe(s, s1, s2, s3, s4, v, v1, s5, z, z1, z2, v2);
        }

        public static FandomCafe copy$default(FandomCafe homeRecommendFanCafeItemModel$FandomCafe0, String s, String s1, String s2, String s3, String s4, int v, int v1, String s5, boolean z, boolean z1, boolean z2, int v2, int v3, Object object0) {
            String s6 = (v3 & 1) == 0 ? s : homeRecommendFanCafeItemModel$FandomCafe0.grpId;
            String s7 = (v3 & 2) == 0 ? s1 : homeRecommendFanCafeItemModel$FandomCafe0.grpCode;
            String s8 = (v3 & 4) == 0 ? s2 : homeRecommendFanCafeItemModel$FandomCafe0.grpName;
            String s9 = (v3 & 8) == 0 ? s3 : homeRecommendFanCafeItemModel$FandomCafe0.starName;
            String s10 = (v3 & 16) == 0 ? s4 : homeRecommendFanCafeItemModel$FandomCafe0.profileImageUrl;
            int v4 = (v3 & 0x20) == 0 ? v : homeRecommendFanCafeItemModel$FandomCafe0.fandomCurrRank;
            int v5 = (v3 & 0x40) == 0 ? v1 : homeRecommendFanCafeItemModel$FandomCafe0.cafeCurrRank;
            String s11 = (v3 & 0x80) == 0 ? s5 : homeRecommendFanCafeItemModel$FandomCafe0.cafeLevelName;
            boolean z3 = (v3 & 0x100) == 0 ? z : homeRecommendFanCafeItemModel$FandomCafe0.manage;
            boolean z4 = (v3 & 0x200) == 0 ? z1 : homeRecommendFanCafeItemModel$FandomCafe0.starJoin;
            boolean z5 = (v3 & 0x400) == 0 ? z2 : homeRecommendFanCafeItemModel$FandomCafe0.official;
            return (v3 & 0x800) == 0 ? homeRecommendFanCafeItemModel$FandomCafe0.copy(s6, s7, s8, s9, s10, v4, v5, s11, z3, z4, z5, v2) : homeRecommendFanCafeItemModel$FandomCafe0.copy(s6, s7, s8, s9, s10, v4, v5, s11, z3, z4, z5, homeRecommendFanCafeItemModel$FandomCafe0.memberCount);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof FandomCafe)) {
                return false;
            }
            if(!A.areEqual(this.grpId, ((FandomCafe)object0).grpId)) {
                return false;
            }
            if(!A.areEqual(this.grpCode, ((FandomCafe)object0).grpCode)) {
                return false;
            }
            if(!A.areEqual(this.grpName, ((FandomCafe)object0).grpName)) {
                return false;
            }
            if(!A.areEqual(this.starName, ((FandomCafe)object0).starName)) {
                return false;
            }
            if(!A.areEqual(this.profileImageUrl, ((FandomCafe)object0).profileImageUrl)) {
                return false;
            }
            if(this.fandomCurrRank != ((FandomCafe)object0).fandomCurrRank) {
                return false;
            }
            if(this.cafeCurrRank != ((FandomCafe)object0).cafeCurrRank) {
                return false;
            }
            if(!A.areEqual(this.cafeLevelName, ((FandomCafe)object0).cafeLevelName)) {
                return false;
            }
            if(this.manage != ((FandomCafe)object0).manage) {
                return false;
            }
            if(this.starJoin != ((FandomCafe)object0).starJoin) {
                return false;
            }
            return this.official == ((FandomCafe)object0).official ? this.memberCount == ((FandomCafe)object0).memberCount : false;
        }

        public final int getCafeCurrRank() {
            return this.cafeCurrRank;
        }

        public final String getCafeLevelName() {
            return this.cafeLevelName;
        }

        public final int getFandomCurrRank() {
            return this.fandomCurrRank;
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

        public final boolean getManage() {
            return this.manage;
        }

        public final int getMemberCount() {
            return this.memberCount;
        }

        public final boolean getOfficial() {
            return this.official;
        }

        public final String getProfileImageUrl() {
            return this.profileImageUrl;
        }

        public final boolean getStarJoin() {
            return this.starJoin;
        }

        public final String getStarName() {
            return this.starName;
        }

        @Override
        public int hashCode() {
            return this.memberCount + j0.f(j0.f(j0.f(j0.e(j0.c(this.cafeCurrRank, j0.c(this.fandomCurrRank, j0.e(j0.e(j0.e(j0.e(this.grpId.hashCode() * 0x1F, 0x1F, this.grpCode), 0x1F, this.grpName), 0x1F, this.starName), 0x1F, this.profileImageUrl), 0x1F), 0x1F), 0x1F, this.cafeLevelName), 0x1F, this.manage), 0x1F, this.starJoin), 0x1F, this.official);
        }

        @Override
        public String toString() {
            StringBuilder stringBuilder0 = androidx.compose.ui.contentcapture.a.w("FandomCafe(grpId=", this.grpId, ", grpCode=", this.grpCode, ", grpName=");
            z.z(stringBuilder0, this.grpName, ", starName=", this.starName, ", profileImageUrl=");
            androidx.compose.ui.contentcapture.a.A(this.fandomCurrRank, this.profileImageUrl, ", fandomCurrRank=", ", cafeCurrRank=", stringBuilder0);
            j0.y(this.cafeCurrRank, ", cafeLevelName=", this.cafeLevelName, ", manage=", stringBuilder0);
            stringBuilder0.append(this.manage);
            stringBuilder0.append(", starJoin=");
            stringBuilder0.append(this.starJoin);
            stringBuilder0.append(", official=");
            stringBuilder0.append(this.official);
            stringBuilder0.append(", memberCount=");
            stringBuilder0.append(this.memberCount);
            stringBuilder0.append(")");
            return stringBuilder0.toString();
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000F\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\f\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000BJ\t\u0010\u0013\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001A\u00020\u0005HÆ\u0003J\u000F\u0010\u0016\u001A\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J7\u0010\u0017\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00052\u000E\b\u0002\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0001J\u0013\u0010\u0018\u001A\u00020\u00192\b\u0010\u001A\u001A\u0004\u0018\u00010\u001BHÖ\u0003J\t\u0010\u001C\u001A\u00020\u0003HÖ\u0001J\t\u0010\u001D\u001A\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000FR\u0011\u0010\u0006\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u000FR\u0017\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u0012¨\u0006\u001E"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/home/HomeRecommendFanCafeItemModel$RecommendFanCafe;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "id", "", "label", "", "subject", "fanCafes", "", "Lnet/daum/android/cafe/v5/domain/model/home/HomeRecommendFanCafeItemModel$FanCafe;", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getId", "()I", "getLabel", "()Ljava/lang/String;", "getSubject", "getFanCafes", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class RecommendFanCafe implements a {
        public static final int $stable = 8;
        private final List fanCafes;
        private final int id;
        private final String label;
        private final String subject;

        public RecommendFanCafe(int v, String s, String s1, List list0) {
            A.checkNotNullParameter(s, "label");
            A.checkNotNullParameter(s1, "subject");
            A.checkNotNullParameter(list0, "fanCafes");
            super();
            this.id = v;
            this.label = s;
            this.subject = s1;
            this.fanCafes = list0;
        }

        public final int component1() {
            return this.id;
        }

        public final String component2() {
            return this.label;
        }

        public final String component3() {
            return this.subject;
        }

        public final List component4() {
            return this.fanCafes;
        }

        public final RecommendFanCafe copy(int v, String s, String s1, List list0) {
            A.checkNotNullParameter(s, "label");
            A.checkNotNullParameter(s1, "subject");
            A.checkNotNullParameter(list0, "fanCafes");
            return new RecommendFanCafe(v, s, s1, list0);
        }

        public static RecommendFanCafe copy$default(RecommendFanCafe homeRecommendFanCafeItemModel$RecommendFanCafe0, int v, String s, String s1, List list0, int v1, Object object0) {
            if((v1 & 1) != 0) {
                v = homeRecommendFanCafeItemModel$RecommendFanCafe0.id;
            }
            if((v1 & 2) != 0) {
                s = homeRecommendFanCafeItemModel$RecommendFanCafe0.label;
            }
            if((v1 & 4) != 0) {
                s1 = homeRecommendFanCafeItemModel$RecommendFanCafe0.subject;
            }
            if((v1 & 8) != 0) {
                list0 = homeRecommendFanCafeItemModel$RecommendFanCafe0.fanCafes;
            }
            return homeRecommendFanCafeItemModel$RecommendFanCafe0.copy(v, s, s1, list0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof RecommendFanCafe)) {
                return false;
            }
            if(this.id != ((RecommendFanCafe)object0).id) {
                return false;
            }
            if(!A.areEqual(this.label, ((RecommendFanCafe)object0).label)) {
                return false;
            }
            return A.areEqual(this.subject, ((RecommendFanCafe)object0).subject) ? A.areEqual(this.fanCafes, ((RecommendFanCafe)object0).fanCafes) : false;
        }

        public final List getFanCafes() {
            return this.fanCafes;
        }

        public final int getId() {
            return this.id;
        }

        public final String getLabel() {
            return this.label;
        }

        public final String getSubject() {
            return this.subject;
        }

        @Override
        public int hashCode() {
            return this.fanCafes.hashCode() + j0.e(j0.e(this.id * 0x1F, 0x1F, this.label), 0x1F, this.subject);
        }

        @Override
        public String toString() {
            StringBuilder stringBuilder0 = e.w("RecommendFanCafe(id=", this.id, ", label=", this.label, ", subject=");
            stringBuilder0.append(this.subject);
            stringBuilder0.append(", fanCafes=");
            stringBuilder0.append(this.fanCafes);
            stringBuilder0.append(")");
            return stringBuilder0.toString();
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0002\b%\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001Bo\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0003\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\u0006\u0010\t\u001A\u00020\b\u0012\u0006\u0010\n\u001A\u00020\b\u0012\u0006\u0010\u000B\u001A\u00020\b\u0012\u0006\u0010\f\u001A\u00020\u0003\u0012\u0006\u0010\r\u001A\u00020\b\u0012\u0006\u0010\u000E\u001A\u00020\u000F\u0012\u0006\u0010\u0010\u001A\u00020\b\u0012\u0006\u0010\u0011\u001A\u00020\b\u0012\u0006\u0010\u0012\u001A\u00020\b\u00A2\u0006\u0004\b\u0013\u0010\u0014J\t\u0010%\u001A\u00020\u0003H\u00C6\u0003J\t\u0010&\u001A\u00020\u0005H\u00C6\u0003J\t\u0010\'\u001A\u00020\u0003H\u00C6\u0003J\t\u0010(\u001A\u00020\bH\u00C6\u0003J\t\u0010)\u001A\u00020\bH\u00C6\u0003J\t\u0010*\u001A\u00020\bH\u00C6\u0003J\t\u0010+\u001A\u00020\bH\u00C6\u0003J\t\u0010,\u001A\u00020\u0003H\u00C6\u0003J\t\u0010-\u001A\u00020\bH\u00C6\u0003J\t\u0010.\u001A\u00020\u000FH\u00C6\u0003J\t\u0010/\u001A\u00020\bH\u00C6\u0003J\t\u00100\u001A\u00020\bH\u00C6\u0003J\t\u00101\u001A\u00020\bH\u00C6\u0003J\u008B\u0001\u00102\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00032\b\b\u0002\u0010\u0007\u001A\u00020\b2\b\b\u0002\u0010\t\u001A\u00020\b2\b\b\u0002\u0010\n\u001A\u00020\b2\b\b\u0002\u0010\u000B\u001A\u00020\b2\b\b\u0002\u0010\f\u001A\u00020\u00032\b\b\u0002\u0010\r\u001A\u00020\b2\b\b\u0002\u0010\u000E\u001A\u00020\u000F2\b\b\u0002\u0010\u0010\u001A\u00020\b2\b\b\u0002\u0010\u0011\u001A\u00020\b2\b\b\u0002\u0010\u0012\u001A\u00020\bH\u00C6\u0001J\u0013\u00103\u001A\u00020\u000F2\b\u00104\u001A\u0004\u0018\u000105H\u00D6\u0003J\t\u00106\u001A\u00020\u0003H\u00D6\u0001J\t\u00107\u001A\u00020\bH\u00D6\u0001R\u0011\u0010\u0002\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0006\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0019\u0010\u0016R\u0011\u0010\u0007\u001A\u00020\b\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001A\u0010\u001BR\u0011\u0010\t\u001A\u00020\b\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001C\u0010\u001BR\u0011\u0010\n\u001A\u00020\b\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001D\u0010\u001BR\u0011\u0010\u000B\u001A\u00020\b\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001E\u0010\u001BR\u0011\u0010\f\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001F\u0010\u0016R\u0011\u0010\r\u001A\u00020\b\u00A2\u0006\b\n\u0000\u001A\u0004\b \u0010\u001BR\u0011\u0010\u000E\u001A\u00020\u000F\u00A2\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010!R\u0011\u0010\u0010\u001A\u00020\b\u00A2\u0006\b\n\u0000\u001A\u0004\b\"\u0010\u001BR\u0011\u0010\u0011\u001A\u00020\b\u00A2\u0006\b\n\u0000\u001A\u0004\b#\u0010\u001BR\u0011\u0010\u0012\u001A\u00020\b\u00A2\u0006\b\n\u0000\u001A\u0004\b$\u0010\u001B\u00A8\u00068"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/home/HomeRecommendFanCafeItemModel$StarArticle;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "commentCnt", "", "createdDate", "Ljava/time/OffsetDateTime;", "dataId", "fldId", "", "grpCode", "grpId", "grpName", "hour", "imgUrl", "isSearchOpen", "", "keyword", "regDate", "title", "<init>", "(ILjava/time/OffsetDateTime;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCommentCnt", "()I", "getCreatedDate", "()Ljava/time/OffsetDateTime;", "getDataId", "getFldId", "()Ljava/lang/String;", "getGrpCode", "getGrpId", "getGrpName", "getHour", "getImgUrl", "()Z", "getKeyword", "getRegDate", "getTitle", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", "other", "", "hashCode", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class StarArticle implements a {
        public static final int $stable = 8;
        private final int commentCnt;
        private final OffsetDateTime createdDate;
        private final int dataId;
        private final String fldId;
        private final String grpCode;
        private final String grpId;
        private final String grpName;
        private final int hour;
        private final String imgUrl;
        private final boolean isSearchOpen;
        private final String keyword;
        private final String regDate;
        private final String title;

        public StarArticle(int v, OffsetDateTime offsetDateTime0, int v1, String s, String s1, String s2, String s3, int v2, String s4, boolean z, String s5, String s6, String s7) {
            A.checkNotNullParameter(offsetDateTime0, "createdDate");
            A.checkNotNullParameter(s, "fldId");
            A.checkNotNullParameter(s1, "grpCode");
            A.checkNotNullParameter(s2, "grpId");
            A.checkNotNullParameter(s3, "grpName");
            A.checkNotNullParameter(s4, "imgUrl");
            A.checkNotNullParameter(s5, "keyword");
            A.checkNotNullParameter(s6, "regDate");
            A.checkNotNullParameter(s7, "title");
            super();
            this.commentCnt = v;
            this.createdDate = offsetDateTime0;
            this.dataId = v1;
            this.fldId = s;
            this.grpCode = s1;
            this.grpId = s2;
            this.grpName = s3;
            this.hour = v2;
            this.imgUrl = s4;
            this.isSearchOpen = z;
            this.keyword = s5;
            this.regDate = s6;
            this.title = s7;
        }

        public final int component1() {
            return this.commentCnt;
        }

        public final boolean component10() {
            return this.isSearchOpen;
        }

        public final String component11() {
            return this.keyword;
        }

        public final String component12() {
            return this.regDate;
        }

        public final String component13() {
            return this.title;
        }

        public final OffsetDateTime component2() {
            return this.createdDate;
        }

        public final int component3() {
            return this.dataId;
        }

        public final String component4() {
            return this.fldId;
        }

        public final String component5() {
            return this.grpCode;
        }

        public final String component6() {
            return this.grpId;
        }

        public final String component7() {
            return this.grpName;
        }

        public final int component8() {
            return this.hour;
        }

        public final String component9() {
            return this.imgUrl;
        }

        public final StarArticle copy(int v, OffsetDateTime offsetDateTime0, int v1, String s, String s1, String s2, String s3, int v2, String s4, boolean z, String s5, String s6, String s7) {
            A.checkNotNullParameter(offsetDateTime0, "createdDate");
            A.checkNotNullParameter(s, "fldId");
            A.checkNotNullParameter(s1, "grpCode");
            A.checkNotNullParameter(s2, "grpId");
            A.checkNotNullParameter(s3, "grpName");
            A.checkNotNullParameter(s4, "imgUrl");
            A.checkNotNullParameter(s5, "keyword");
            A.checkNotNullParameter(s6, "regDate");
            A.checkNotNullParameter(s7, "title");
            return new StarArticle(v, offsetDateTime0, v1, s, s1, s2, s3, v2, s4, z, s5, s6, s7);
        }

        public static StarArticle copy$default(StarArticle homeRecommendFanCafeItemModel$StarArticle0, int v, OffsetDateTime offsetDateTime0, int v1, String s, String s1, String s2, String s3, int v2, String s4, boolean z, String s5, String s6, String s7, int v3, Object object0) {
            int v4 = (v3 & 1) == 0 ? v : homeRecommendFanCafeItemModel$StarArticle0.commentCnt;
            OffsetDateTime offsetDateTime1 = (v3 & 2) == 0 ? offsetDateTime0 : homeRecommendFanCafeItemModel$StarArticle0.createdDate;
            int v5 = (v3 & 4) == 0 ? v1 : homeRecommendFanCafeItemModel$StarArticle0.dataId;
            String s8 = (v3 & 8) == 0 ? s : homeRecommendFanCafeItemModel$StarArticle0.fldId;
            String s9 = (v3 & 16) == 0 ? s1 : homeRecommendFanCafeItemModel$StarArticle0.grpCode;
            String s10 = (v3 & 0x20) == 0 ? s2 : homeRecommendFanCafeItemModel$StarArticle0.grpId;
            String s11 = (v3 & 0x40) == 0 ? s3 : homeRecommendFanCafeItemModel$StarArticle0.grpName;
            int v6 = (v3 & 0x80) == 0 ? v2 : homeRecommendFanCafeItemModel$StarArticle0.hour;
            String s12 = (v3 & 0x100) == 0 ? s4 : homeRecommendFanCafeItemModel$StarArticle0.imgUrl;
            boolean z1 = (v3 & 0x200) == 0 ? z : homeRecommendFanCafeItemModel$StarArticle0.isSearchOpen;
            String s13 = (v3 & 0x400) == 0 ? s5 : homeRecommendFanCafeItemModel$StarArticle0.keyword;
            String s14 = (v3 & 0x800) == 0 ? s6 : homeRecommendFanCafeItemModel$StarArticle0.regDate;
            return (v3 & 0x1000) == 0 ? homeRecommendFanCafeItemModel$StarArticle0.copy(v4, offsetDateTime1, v5, s8, s9, s10, s11, v6, s12, z1, s13, s14, s7) : homeRecommendFanCafeItemModel$StarArticle0.copy(v4, offsetDateTime1, v5, s8, s9, s10, s11, v6, s12, z1, s13, s14, homeRecommendFanCafeItemModel$StarArticle0.title);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof StarArticle)) {
                return false;
            }
            if(this.commentCnt != ((StarArticle)object0).commentCnt) {
                return false;
            }
            if(!A.areEqual(this.createdDate, ((StarArticle)object0).createdDate)) {
                return false;
            }
            if(this.dataId != ((StarArticle)object0).dataId) {
                return false;
            }
            if(!A.areEqual(this.fldId, ((StarArticle)object0).fldId)) {
                return false;
            }
            if(!A.areEqual(this.grpCode, ((StarArticle)object0).grpCode)) {
                return false;
            }
            if(!A.areEqual(this.grpId, ((StarArticle)object0).grpId)) {
                return false;
            }
            if(!A.areEqual(this.grpName, ((StarArticle)object0).grpName)) {
                return false;
            }
            if(this.hour != ((StarArticle)object0).hour) {
                return false;
            }
            if(!A.areEqual(this.imgUrl, ((StarArticle)object0).imgUrl)) {
                return false;
            }
            if(this.isSearchOpen != ((StarArticle)object0).isSearchOpen) {
                return false;
            }
            if(!A.areEqual(this.keyword, ((StarArticle)object0).keyword)) {
                return false;
            }
            return A.areEqual(this.regDate, ((StarArticle)object0).regDate) ? A.areEqual(this.title, ((StarArticle)object0).title) : false;
        }

        public final int getCommentCnt() {
            return this.commentCnt;
        }

        public final OffsetDateTime getCreatedDate() {
            return this.createdDate;
        }

        public final int getDataId() {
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

        public final String getGrpName() {
            return this.grpName;
        }

        public final int getHour() {
            return this.hour;
        }

        public final String getImgUrl() {
            return this.imgUrl;
        }

        public final String getKeyword() {
            return this.keyword;
        }

        public final String getRegDate() {
            return this.regDate;
        }

        public final String getTitle() {
            return this.title;
        }

        @Override
        public int hashCode() {
            return this.title.hashCode() + j0.e(j0.e(j0.f(j0.e(j0.c(this.hour, j0.e(j0.e(j0.e(j0.e(j0.c(this.dataId, z.c(this.createdDate, this.commentCnt * 0x1F, 0x1F), 0x1F), 0x1F, this.fldId), 0x1F, this.grpCode), 0x1F, this.grpId), 0x1F, this.grpName), 0x1F), 0x1F, this.imgUrl), 0x1F, this.isSearchOpen), 0x1F, this.keyword), 0x1F, this.regDate);
        }

        public final boolean isSearchOpen() {
            return this.isSearchOpen;
        }

        @Override
        public String toString() {
            StringBuilder stringBuilder0 = new StringBuilder("StarArticle(commentCnt=");
            stringBuilder0.append(this.commentCnt);
            stringBuilder0.append(", createdDate=");
            stringBuilder0.append(this.createdDate);
            stringBuilder0.append(", dataId=");
            j0.y(this.dataId, ", fldId=", this.fldId, ", grpCode=", stringBuilder0);
            z.z(stringBuilder0, this.grpCode, ", grpId=", this.grpId, ", grpName=");
            androidx.compose.ui.contentcapture.a.A(this.hour, this.grpName, ", hour=", ", imgUrl=", stringBuilder0);
            stringBuilder0.append(this.imgUrl);
            stringBuilder0.append(", isSearchOpen=");
            stringBuilder0.append(this.isSearchOpen);
            stringBuilder0.append(", keyword=");
            z.z(stringBuilder0, this.keyword, ", regDate=", this.regDate, ", title=");
            return j0.r(stringBuilder0, this.title, ")");
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001A\u00020\u0003HÆ\u0003J\t\u0010\r\u001A\u00020\u0005HÆ\u0003J\u001D\u0010\u000E\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u0005HÆ\u0001J\u0013\u0010\u000F\u001A\u00020\u00102\b\u0010\u0011\u001A\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001A\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001A\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000B¨\u0006\u0017"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/home/HomeRecommendFanCafeItemModel$StarArticles;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "starArticle", "Lnet/daum/android/cafe/v5/domain/model/home/HomeRecommendFanCafeItemModel$StarArticle;", "fanCafe", "Lnet/daum/android/cafe/v5/domain/model/home/HomeRecommendFanCafeItemModel$FanCafe;", "<init>", "(Lnet/daum/android/cafe/v5/domain/model/home/HomeRecommendFanCafeItemModel$StarArticle;Lnet/daum/android/cafe/v5/domain/model/home/HomeRecommendFanCafeItemModel$FanCafe;)V", "getStarArticle", "()Lnet/daum/android/cafe/v5/domain/model/home/HomeRecommendFanCafeItemModel$StarArticle;", "getFanCafe", "()Lnet/daum/android/cafe/v5/domain/model/home/HomeRecommendFanCafeItemModel$FanCafe;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class StarArticles implements a {
        public static final int $stable = 8;
        private final FanCafe fanCafe;
        private final StarArticle starArticle;

        public StarArticles(StarArticle homeRecommendFanCafeItemModel$StarArticle0, FanCafe homeRecommendFanCafeItemModel$FanCafe0) {
            A.checkNotNullParameter(homeRecommendFanCafeItemModel$StarArticle0, "starArticle");
            A.checkNotNullParameter(homeRecommendFanCafeItemModel$FanCafe0, "fanCafe");
            super();
            this.starArticle = homeRecommendFanCafeItemModel$StarArticle0;
            this.fanCafe = homeRecommendFanCafeItemModel$FanCafe0;
        }

        public final StarArticle component1() {
            return this.starArticle;
        }

        public final FanCafe component2() {
            return this.fanCafe;
        }

        public final StarArticles copy(StarArticle homeRecommendFanCafeItemModel$StarArticle0, FanCafe homeRecommendFanCafeItemModel$FanCafe0) {
            A.checkNotNullParameter(homeRecommendFanCafeItemModel$StarArticle0, "starArticle");
            A.checkNotNullParameter(homeRecommendFanCafeItemModel$FanCafe0, "fanCafe");
            return new StarArticles(homeRecommendFanCafeItemModel$StarArticle0, homeRecommendFanCafeItemModel$FanCafe0);
        }

        public static StarArticles copy$default(StarArticles homeRecommendFanCafeItemModel$StarArticles0, StarArticle homeRecommendFanCafeItemModel$StarArticle0, FanCafe homeRecommendFanCafeItemModel$FanCafe0, int v, Object object0) {
            if((v & 1) != 0) {
                homeRecommendFanCafeItemModel$StarArticle0 = homeRecommendFanCafeItemModel$StarArticles0.starArticle;
            }
            if((v & 2) != 0) {
                homeRecommendFanCafeItemModel$FanCafe0 = homeRecommendFanCafeItemModel$StarArticles0.fanCafe;
            }
            return homeRecommendFanCafeItemModel$StarArticles0.copy(homeRecommendFanCafeItemModel$StarArticle0, homeRecommendFanCafeItemModel$FanCafe0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof StarArticles)) {
                return false;
            }
            return A.areEqual(this.starArticle, ((StarArticles)object0).starArticle) ? A.areEqual(this.fanCafe, ((StarArticles)object0).fanCafe) : false;
        }

        public final FanCafe getFanCafe() {
            return this.fanCafe;
        }

        public final StarArticle getStarArticle() {
            return this.starArticle;
        }

        @Override
        public int hashCode() {
            return this.fanCafe.hashCode() + this.starArticle.hashCode() * 0x1F;
        }

        @Override
        public String toString() {
            return "StarArticles(starArticle=" + this.starArticle + ", fanCafe=" + this.fanCafe + ")";
        }
    }

    public static final int $stable = 8;
    private final List fandomCafe;
    private final List recommendFanCafes;
    private final List starArticles;

    public HomeRecommendFanCafeItemModel(List list0, List list1, List list2) {
        A.checkNotNullParameter(list0, "recommendFanCafes");
        A.checkNotNullParameter(list1, "fandomCafe");
        A.checkNotNullParameter(list2, "starArticles");
        super();
        this.recommendFanCafes = list0;
        this.fandomCafe = list1;
        this.starArticles = list2;
    }

    public final List component1() {
        return this.recommendFanCafes;
    }

    public final List component2() {
        return this.fandomCafe;
    }

    public final List component3() {
        return this.starArticles;
    }

    public final HomeRecommendFanCafeItemModel copy(List list0, List list1, List list2) {
        A.checkNotNullParameter(list0, "recommendFanCafes");
        A.checkNotNullParameter(list1, "fandomCafe");
        A.checkNotNullParameter(list2, "starArticles");
        return new HomeRecommendFanCafeItemModel(list0, list1, list2);
    }

    public static HomeRecommendFanCafeItemModel copy$default(HomeRecommendFanCafeItemModel homeRecommendFanCafeItemModel0, List list0, List list1, List list2, int v, Object object0) {
        if((v & 1) != 0) {
            list0 = homeRecommendFanCafeItemModel0.recommendFanCafes;
        }
        if((v & 2) != 0) {
            list1 = homeRecommendFanCafeItemModel0.fandomCafe;
        }
        if((v & 4) != 0) {
            list2 = homeRecommendFanCafeItemModel0.starArticles;
        }
        return homeRecommendFanCafeItemModel0.copy(list0, list1, list2);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof HomeRecommendFanCafeItemModel)) {
            return false;
        }
        if(!A.areEqual(this.recommendFanCafes, ((HomeRecommendFanCafeItemModel)object0).recommendFanCafes)) {
            return false;
        }
        return A.areEqual(this.fandomCafe, ((HomeRecommendFanCafeItemModel)object0).fandomCafe) ? A.areEqual(this.starArticles, ((HomeRecommendFanCafeItemModel)object0).starArticles) : false;
    }

    public final List getFandomCafe() {
        return this.fandomCafe;
    }

    public final List getRecommendFanCafes() {
        return this.recommendFanCafes;
    }

    public final List getStarArticles() {
        return this.starArticles;
    }

    @Override
    public int hashCode() {
        return this.starArticles.hashCode() + j0.i(this.fandomCafe, this.recommendFanCafes.hashCode() * 0x1F, 0x1F);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("HomeRecommendFanCafeItemModel(recommendFanCafes=");
        stringBuilder0.append(this.recommendFanCafes);
        stringBuilder0.append(", fandomCafe=");
        stringBuilder0.append(this.fandomCafe);
        stringBuilder0.append(", starArticles=");
        return d.d(stringBuilder0, this.starArticles, ")");
    }
}

