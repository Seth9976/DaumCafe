package net.daum.android.cafe.v5.presentation.model.home;

import B.e;
import Tb.l;
import androidx.compose.animation.j0;
import com.google.common.base.z;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.extension.x;
import net.daum.android.cafe.v5.domain.model.home.HomeRecommendFanCafeItemModel.RecommendFanCafe;
import net.daum.android.cafe.v5.domain.model.home.HomeRecommendFanCafeItemModel.StarArticle;
import net.daum.android.cafe.v5.domain.model.home.HomeRecommendFanCafeItemModel.StarArticles;
import net.daum.android.cafe.v5.domain.model.home.HomeRecommendFanCafeItemModel;
import net.daum.android.cafe.v5.presentation.base.a;
import net.daum.android.cafe.v5.presentation.model.OcafeImage;
import net.daum.android.cafe.widget.errorlayout.d;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000B\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0006\b\u0087\b\u0018\u0000 \u001B2\u00020\u0001:\u0005\u001B\u001C\u001D\u001E\u001FB1\u0012\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\f\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\u0004\b\t\u0010\nJ\u000F\u0010\u000F\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000F\u0010\u0010\u001A\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\u000F\u0010\u0011\u001A\b\u0012\u0004\u0012\u00020\b0\u0003HÆ\u0003J9\u0010\u0012\u001A\u00020\u00002\u000E\b\u0002\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u00032\u000E\b\u0002\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00060\u00032\u000E\b\u0002\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\b0\u0003HÆ\u0001J\u0013\u0010\u0013\u001A\u00020\u00142\b\u0010\u0015\u001A\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001A\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001A\u00020\u001AHÖ\u0001R\u0017\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\fR\u0017\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\fR\u0017\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\f¨\u0006 "}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeRecommendFanCafeItem;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeItem;", "recommendFanCafes", "", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeRecommendFanCafeItem$RecommendFanCafe;", "fandomCafes", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeRecommendFanCafeItem$FandomCafe;", "starArticles", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeRecommendFanCafeItem$StarArticle;", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getRecommendFanCafes", "()Ljava/util/List;", "getFandomCafes", "getStarArticles", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "Companion", "RecommendFanCafe", "FanCafe", "FandomCafe", "StarArticle", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class HomeRecommendFanCafeItem implements HomeItem {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeRecommendFanCafeItem$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeRecommendFanCafeItemModel;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeRecommendFanCafeItem;", "<init>", "()V", "from", "model", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements a {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        @Override  // net.daum.android.cafe.v5.presentation.base.a
        public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
            return this.from(((HomeRecommendFanCafeItemModel)a0));
        }

        public HomeRecommendFanCafeItem from(HomeRecommendFanCafeItemModel homeRecommendFanCafeItemModel0) {
            A.checkNotNullParameter(homeRecommendFanCafeItemModel0, "model");
            Iterable iterable0 = homeRecommendFanCafeItemModel0.getRecommendFanCafes();
            ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
            for(Object object0: iterable0) {
                RecommendFanCafe homeRecommendFanCafeItemModel$RecommendFanCafe0 = (RecommendFanCafe)object0;
                Iterable iterable1 = homeRecommendFanCafeItemModel$RecommendFanCafe0.getFanCafes();
                ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(iterable1, 10));
                for(Object object1: iterable1) {
                    arrayList1.add(new net.daum.android.cafe.v5.presentation.model.home.HomeRecommendFanCafeItem.RecommendFanCafe(homeRecommendFanCafeItemModel$RecommendFanCafe0.getId(), homeRecommendFanCafeItemModel$RecommendFanCafe0.getSubject(), FanCafe.Companion.from(((net.daum.android.cafe.v5.domain.model.home.HomeRecommendFanCafeItemModel.FanCafe)object1))));
                }
                arrayList0.add(arrayList1);
            }
            List list0 = i0.flatten(arrayList0);
            Iterable iterable2 = homeRecommendFanCafeItemModel0.getFandomCafe();
            net.daum.android.cafe.v5.presentation.model.home.HomeRecommendFanCafeItem.FandomCafe.Companion homeRecommendFanCafeItem$FandomCafe$Companion0 = FandomCafe.Companion;
            ArrayList arrayList2 = new ArrayList(i0.collectionSizeOrDefault(iterable2, 10));
            for(Object object2: iterable2) {
                arrayList2.add(homeRecommendFanCafeItem$FandomCafe$Companion0.from(((net.daum.android.cafe.v5.domain.model.home.HomeRecommendFanCafeItemModel.FandomCafe)object2)));
            }
            Iterable iterable3 = homeRecommendFanCafeItemModel0.getStarArticles();
            ArrayList arrayList3 = new ArrayList(i0.collectionSizeOrDefault(iterable3, 10));
            for(Object object3: iterable3) {
                StarArticle homeRecommendFanCafeItemModel$StarArticle0 = ((StarArticles)object3).getStarArticle();
                arrayList3.add(net.daum.android.cafe.v5.presentation.model.home.HomeRecommendFanCafeItem.StarArticle.Companion.from(homeRecommendFanCafeItemModel$StarArticle0));
            }
            return new HomeRecommendFanCafeItem(list0, arrayList2, arrayList3);
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0004\n\u0002\u0010\u000B\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 #2\u00020\u0001:\u0001#BG\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0003\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\u0006\u0010\t\u001A\u00020\b\u0012\u0006\u0010\n\u001A\u00020\b\u0012\u0006\u0010\u000B\u001A\u00020\u0003¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0015\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001A\u00020\bHÆ\u0003J\t\u0010\u001A\u001A\u00020\bHÆ\u0003J\t\u0010\u001B\u001A\u00020\bHÆ\u0003J\t\u0010\u001C\u001A\u00020\u0003HÆ\u0003JY\u0010\u001D\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u00032\b\b\u0002\u0010\u0006\u001A\u00020\u00032\b\b\u0002\u0010\u0007\u001A\u00020\b2\b\b\u0002\u0010\t\u001A\u00020\b2\b\b\u0002\u0010\n\u001A\u00020\b2\b\b\u0002\u0010\u000B\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\u001E\u001A\u00020\b2\b\u0010\u001F\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001A\u00020!HÖ\u0001J\t\u0010\"\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000FR\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u000FR\u0011\u0010\u0005\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u000FR\u0011\u0010\u0006\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u000FR\u0011\u0010\u0007\u001A\u00020\b¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\u0013R\u0011\u0010\t\u001A\u00020\b¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\u0013R\u0011\u0010\n\u001A\u00020\b¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u0013R\u0011\u0010\u000B\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u000F¨\u0006$"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeRecommendFanCafeItem$FanCafe;", "", "grpId", "", "grpCode", "grpName", "starName", "isOfficial", "", "isManage", "isStarJoin", "starImage", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZLjava/lang/String;)V", "getGrpId", "()Ljava/lang/String;", "getGrpCode", "getGrpName", "getStarName", "()Z", "getStarImage", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "", "toString", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class FanCafe {
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeRecommendFanCafeItem$FanCafe$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeRecommendFanCafeItemModel$FanCafe;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeRecommendFanCafeItem$FanCafe;", "<init>", "()V", "from", "model", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        public static final class net.daum.android.cafe.v5.presentation.model.home.HomeRecommendFanCafeItem.FanCafe.Companion implements a {
            private net.daum.android.cafe.v5.presentation.model.home.HomeRecommendFanCafeItem.FanCafe.Companion() {
                super();
            }

            public net.daum.android.cafe.v5.presentation.model.home.HomeRecommendFanCafeItem.FanCafe.Companion(s s0) {
                this();
            }

            @Override  // net.daum.android.cafe.v5.presentation.base.a
            public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
                return this.from(((net.daum.android.cafe.v5.domain.model.home.HomeRecommendFanCafeItemModel.FanCafe)a0));
            }

            public FanCafe from(net.daum.android.cafe.v5.domain.model.home.HomeRecommendFanCafeItemModel.FanCafe homeRecommendFanCafeItemModel$FanCafe0) {
                A.checkNotNullParameter(homeRecommendFanCafeItemModel$FanCafe0, "model");
                return new FanCafe(homeRecommendFanCafeItemModel$FanCafe0.getGrpId(), homeRecommendFanCafeItemModel$FanCafe0.getGrpCode(), homeRecommendFanCafeItemModel$FanCafe0.getGrpName(), homeRecommendFanCafeItemModel$FanCafe0.getStarName(), homeRecommendFanCafeItemModel$FanCafe0.isOfficial(), homeRecommendFanCafeItemModel$FanCafe0.isManage(), homeRecommendFanCafeItemModel$FanCafe0.isStarJoin(), new OcafeImage(homeRecommendFanCafeItemModel$FanCafe0.getTopRankImageUrl()).getLargeForFeed());
            }
        }

        public static final int $stable;
        public static final net.daum.android.cafe.v5.presentation.model.home.HomeRecommendFanCafeItem.FanCafe.Companion Companion;
        private final String grpCode;
        private final String grpId;
        private final String grpName;
        private final boolean isManage;
        private final boolean isOfficial;
        private final boolean isStarJoin;
        private final String starImage;
        private final String starName;

        static {
            FanCafe.Companion = new net.daum.android.cafe.v5.presentation.model.home.HomeRecommendFanCafeItem.FanCafe.Companion(null);
        }

        public FanCafe(String s, String s1, String s2, String s3, boolean z, boolean z1, boolean z2, String s4) {
            A.checkNotNullParameter(s, "grpId");
            A.checkNotNullParameter(s1, "grpCode");
            A.checkNotNullParameter(s2, "grpName");
            A.checkNotNullParameter(s3, "starName");
            A.checkNotNullParameter(s4, "starImage");
            super();
            this.grpId = s;
            this.grpCode = s1;
            this.grpName = s2;
            this.starName = s3;
            this.isOfficial = z;
            this.isManage = z1;
            this.isStarJoin = z2;
            this.starImage = s4;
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
            return this.starName;
        }

        public final boolean component5() {
            return this.isOfficial;
        }

        public final boolean component6() {
            return this.isManage;
        }

        public final boolean component7() {
            return this.isStarJoin;
        }

        public final String component8() {
            return this.starImage;
        }

        public final FanCafe copy(String s, String s1, String s2, String s3, boolean z, boolean z1, boolean z2, String s4) {
            A.checkNotNullParameter(s, "grpId");
            A.checkNotNullParameter(s1, "grpCode");
            A.checkNotNullParameter(s2, "grpName");
            A.checkNotNullParameter(s3, "starName");
            A.checkNotNullParameter(s4, "starImage");
            return new FanCafe(s, s1, s2, s3, z, z1, z2, s4);
        }

        public static FanCafe copy$default(FanCafe homeRecommendFanCafeItem$FanCafe0, String s, String s1, String s2, String s3, boolean z, boolean z1, boolean z2, String s4, int v, Object object0) {
            String s5 = (v & 1) == 0 ? s : homeRecommendFanCafeItem$FanCafe0.grpId;
            String s6 = (v & 2) == 0 ? s1 : homeRecommendFanCafeItem$FanCafe0.grpCode;
            String s7 = (v & 4) == 0 ? s2 : homeRecommendFanCafeItem$FanCafe0.grpName;
            String s8 = (v & 8) == 0 ? s3 : homeRecommendFanCafeItem$FanCafe0.starName;
            boolean z3 = (v & 16) == 0 ? z : homeRecommendFanCafeItem$FanCafe0.isOfficial;
            boolean z4 = (v & 0x20) == 0 ? z1 : homeRecommendFanCafeItem$FanCafe0.isManage;
            boolean z5 = (v & 0x40) == 0 ? z2 : homeRecommendFanCafeItem$FanCafe0.isStarJoin;
            return (v & 0x80) == 0 ? homeRecommendFanCafeItem$FanCafe0.copy(s5, s6, s7, s8, z3, z4, z5, s4) : homeRecommendFanCafeItem$FanCafe0.copy(s5, s6, s7, s8, z3, z4, z5, homeRecommendFanCafeItem$FanCafe0.starImage);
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
            if(this.isManage != ((FanCafe)object0).isManage) {
                return false;
            }
            return this.isStarJoin == ((FanCafe)object0).isStarJoin ? A.areEqual(this.starImage, ((FanCafe)object0).starImage) : false;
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

        public final String getStarImage() {
            return this.starImage;
        }

        public final String getStarName() {
            return this.starName;
        }

        @Override
        public int hashCode() {
            return this.starImage.hashCode() + j0.f(j0.f(j0.f(j0.e(j0.e(j0.e(this.grpId.hashCode() * 0x1F, 0x1F, this.grpCode), 0x1F, this.grpName), 0x1F, this.starName), 0x1F, this.isOfficial), 0x1F, this.isManage), 0x1F, this.isStarJoin);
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
            stringBuilder0.append(", isManage=");
            stringBuilder0.append(this.isManage);
            stringBuilder0.append(", isStarJoin=");
            stringBuilder0.append(this.isStarJoin);
            stringBuilder0.append(", starImage=");
            stringBuilder0.append(this.starImage);
            stringBuilder0.append(")");
            return stringBuilder0.toString();
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\'\b\u0087\b\u0018\u0000 32\u00020\u0001:\u00013Bg\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0003\u0012\u0006\u0010\u0007\u001A\u00020\u0003\u0012\u0006\u0010\b\u001A\u00020\t\u0012\u0006\u0010\n\u001A\u00020\u0003\u0012\u0006\u0010\u000B\u001A\u00020\t\u0012\u0006\u0010\f\u001A\u00020\r\u0012\u0006\u0010\u000E\u001A\u00020\r\u0012\u0006\u0010\u000F\u001A\u00020\r\u0012\u0006\u0010\u0010\u001A\u00020\u0003\u00A2\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\"\u001A\u00020\u0003H\u00C6\u0003J\t\u0010#\u001A\u00020\u0003H\u00C6\u0003J\t\u0010$\u001A\u00020\u0003H\u00C6\u0003J\t\u0010%\u001A\u00020\u0003H\u00C6\u0003J\t\u0010&\u001A\u00020\u0003H\u00C6\u0003J\t\u0010\'\u001A\u00020\tH\u00C6\u0003J\t\u0010(\u001A\u00020\u0003H\u00C6\u0003J\t\u0010)\u001A\u00020\tH\u00C6\u0003J\t\u0010*\u001A\u00020\rH\u00C6\u0003J\t\u0010+\u001A\u00020\rH\u00C6\u0003J\t\u0010,\u001A\u00020\rH\u00C6\u0003J\t\u0010-\u001A\u00020\u0003H\u00C6\u0003J\u0081\u0001\u0010.\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u00032\b\b\u0002\u0010\u0006\u001A\u00020\u00032\b\b\u0002\u0010\u0007\u001A\u00020\u00032\b\b\u0002\u0010\b\u001A\u00020\t2\b\b\u0002\u0010\n\u001A\u00020\u00032\b\b\u0002\u0010\u000B\u001A\u00020\t2\b\b\u0002\u0010\f\u001A\u00020\r2\b\b\u0002\u0010\u000E\u001A\u00020\r2\b\b\u0002\u0010\u000F\u001A\u00020\r2\b\b\u0002\u0010\u0010\u001A\u00020\u0003H\u00C6\u0001J\u0013\u0010/\u001A\u00020\r2\b\u00100\u001A\u0004\u0018\u00010\u0001H\u00D6\u0003J\t\u00101\u001A\u00020\tH\u00D6\u0001J\t\u00102\u001A\u00020\u0003H\u00D6\u0001R\u0011\u0010\u0002\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0005\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0014R\u0011\u0010\u0006\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0017\u0010\u0014R\u0011\u0010\u0007\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0018\u0010\u0014R\u0011\u0010\b\u001A\u00020\t\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0019\u0010\u001AR\u0011\u0010\n\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001B\u0010\u0014R\u0011\u0010\u000B\u001A\u00020\t\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001C\u0010\u001AR\u0011\u0010\f\u001A\u00020\r\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001D\u0010\u001ER\u0011\u0010\u000E\u001A\u00020\r\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001F\u0010\u001ER\u0011\u0010\u000F\u001A\u00020\r\u00A2\u0006\b\n\u0000\u001A\u0004\b \u0010\u001ER\u0011\u0010\u0010\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b!\u0010\u0014\u00A8\u00064"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeRecommendFanCafeItem$FandomCafe;", "", "grpId", "", "grpCode", "grpName", "starName", "profileImage", "fandomCurrRank", "", "cafeLevel", "cafeCurrRank", "manage", "", "starJoin", "official", "memberCount", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;IZZZLjava/lang/String;)V", "getGrpId", "()Ljava/lang/String;", "getGrpCode", "getGrpName", "getStarName", "getProfileImage", "getFandomCurrRank", "()I", "getCafeLevel", "getCafeCurrRank", "getManage", "()Z", "getStarJoin", "getOfficial", "getMemberCount", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "other", "hashCode", "toString", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class FandomCafe {
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeRecommendFanCafeItem$FandomCafe$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeRecommendFanCafeItemModel$FandomCafe;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeRecommendFanCafeItem$FandomCafe;", "<init>", "()V", "from", "model", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        public static final class net.daum.android.cafe.v5.presentation.model.home.HomeRecommendFanCafeItem.FandomCafe.Companion implements a {
            private net.daum.android.cafe.v5.presentation.model.home.HomeRecommendFanCafeItem.FandomCafe.Companion() {
                super();
            }

            public net.daum.android.cafe.v5.presentation.model.home.HomeRecommendFanCafeItem.FandomCafe.Companion(s s0) {
                this();
            }

            @Override  // net.daum.android.cafe.v5.presentation.base.a
            public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
                return this.from(((net.daum.android.cafe.v5.domain.model.home.HomeRecommendFanCafeItemModel.FandomCafe)a0));
            }

            public FandomCafe from(net.daum.android.cafe.v5.domain.model.home.HomeRecommendFanCafeItemModel.FandomCafe homeRecommendFanCafeItemModel$FandomCafe0) {
                A.checkNotNullParameter(homeRecommendFanCafeItemModel$FandomCafe0, "model");
                return new FandomCafe(homeRecommendFanCafeItemModel$FandomCafe0.getGrpId(), homeRecommendFanCafeItemModel$FandomCafe0.getGrpCode(), homeRecommendFanCafeItemModel$FandomCafe0.getGrpName(), homeRecommendFanCafeItemModel$FandomCafe0.getStarName(), new OcafeImage(homeRecommendFanCafeItemModel$FandomCafe0.getProfileImageUrl()).getSmall(), homeRecommendFanCafeItemModel$FandomCafe0.getFandomCurrRank(), homeRecommendFanCafeItemModel$FandomCafe0.getCafeLevelName(), homeRecommendFanCafeItemModel$FandomCafe0.getCafeCurrRank(), homeRecommendFanCafeItemModel$FandomCafe0.getManage(), homeRecommendFanCafeItemModel$FandomCafe0.getStarJoin(), homeRecommendFanCafeItemModel$FandomCafe0.getOfficial(), x.getFormattedCountWithMaxAppendUnit(homeRecommendFanCafeItemModel$FandomCafe0.getMemberCount(), 0x98967F));
            }
        }

        public static final int $stable;
        public static final net.daum.android.cafe.v5.presentation.model.home.HomeRecommendFanCafeItem.FandomCafe.Companion Companion;
        private final int cafeCurrRank;
        private final String cafeLevel;
        private final int fandomCurrRank;
        private final String grpCode;
        private final String grpId;
        private final String grpName;
        private final boolean manage;
        private final String memberCount;
        private final boolean official;
        private final String profileImage;
        private final boolean starJoin;
        private final String starName;

        static {
            FandomCafe.Companion = new net.daum.android.cafe.v5.presentation.model.home.HomeRecommendFanCafeItem.FandomCafe.Companion(null);
        }

        public FandomCafe(String s, String s1, String s2, String s3, String s4, int v, String s5, int v1, boolean z, boolean z1, boolean z2, String s6) {
            A.checkNotNullParameter(s, "grpId");
            A.checkNotNullParameter(s1, "grpCode");
            A.checkNotNullParameter(s2, "grpName");
            A.checkNotNullParameter(s3, "starName");
            A.checkNotNullParameter(s4, "profileImage");
            A.checkNotNullParameter(s5, "cafeLevel");
            A.checkNotNullParameter(s6, "memberCount");
            super();
            this.grpId = s;
            this.grpCode = s1;
            this.grpName = s2;
            this.starName = s3;
            this.profileImage = s4;
            this.fandomCurrRank = v;
            this.cafeLevel = s5;
            this.cafeCurrRank = v1;
            this.manage = z;
            this.starJoin = z1;
            this.official = z2;
            this.memberCount = s6;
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

        public final String component12() {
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
            return this.profileImage;
        }

        public final int component6() {
            return this.fandomCurrRank;
        }

        public final String component7() {
            return this.cafeLevel;
        }

        public final int component8() {
            return this.cafeCurrRank;
        }

        public final boolean component9() {
            return this.manage;
        }

        public final FandomCafe copy(String s, String s1, String s2, String s3, String s4, int v, String s5, int v1, boolean z, boolean z1, boolean z2, String s6) {
            A.checkNotNullParameter(s, "grpId");
            A.checkNotNullParameter(s1, "grpCode");
            A.checkNotNullParameter(s2, "grpName");
            A.checkNotNullParameter(s3, "starName");
            A.checkNotNullParameter(s4, "profileImage");
            A.checkNotNullParameter(s5, "cafeLevel");
            A.checkNotNullParameter(s6, "memberCount");
            return new FandomCafe(s, s1, s2, s3, s4, v, s5, v1, z, z1, z2, s6);
        }

        public static FandomCafe copy$default(FandomCafe homeRecommendFanCafeItem$FandomCafe0, String s, String s1, String s2, String s3, String s4, int v, String s5, int v1, boolean z, boolean z1, boolean z2, String s6, int v2, Object object0) {
            String s7 = (v2 & 1) == 0 ? s : homeRecommendFanCafeItem$FandomCafe0.grpId;
            String s8 = (v2 & 2) == 0 ? s1 : homeRecommendFanCafeItem$FandomCafe0.grpCode;
            String s9 = (v2 & 4) == 0 ? s2 : homeRecommendFanCafeItem$FandomCafe0.grpName;
            String s10 = (v2 & 8) == 0 ? s3 : homeRecommendFanCafeItem$FandomCafe0.starName;
            String s11 = (v2 & 16) == 0 ? s4 : homeRecommendFanCafeItem$FandomCafe0.profileImage;
            int v3 = (v2 & 0x20) == 0 ? v : homeRecommendFanCafeItem$FandomCafe0.fandomCurrRank;
            String s12 = (v2 & 0x40) == 0 ? s5 : homeRecommendFanCafeItem$FandomCafe0.cafeLevel;
            int v4 = (v2 & 0x80) == 0 ? v1 : homeRecommendFanCafeItem$FandomCafe0.cafeCurrRank;
            boolean z3 = (v2 & 0x100) == 0 ? z : homeRecommendFanCafeItem$FandomCafe0.manage;
            boolean z4 = (v2 & 0x200) == 0 ? z1 : homeRecommendFanCafeItem$FandomCafe0.starJoin;
            boolean z5 = (v2 & 0x400) == 0 ? z2 : homeRecommendFanCafeItem$FandomCafe0.official;
            return (v2 & 0x800) == 0 ? homeRecommendFanCafeItem$FandomCafe0.copy(s7, s8, s9, s10, s11, v3, s12, v4, z3, z4, z5, s6) : homeRecommendFanCafeItem$FandomCafe0.copy(s7, s8, s9, s10, s11, v3, s12, v4, z3, z4, z5, homeRecommendFanCafeItem$FandomCafe0.memberCount);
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
            if(!A.areEqual(this.profileImage, ((FandomCafe)object0).profileImage)) {
                return false;
            }
            if(this.fandomCurrRank != ((FandomCafe)object0).fandomCurrRank) {
                return false;
            }
            if(!A.areEqual(this.cafeLevel, ((FandomCafe)object0).cafeLevel)) {
                return false;
            }
            if(this.cafeCurrRank != ((FandomCafe)object0).cafeCurrRank) {
                return false;
            }
            if(this.manage != ((FandomCafe)object0).manage) {
                return false;
            }
            if(this.starJoin != ((FandomCafe)object0).starJoin) {
                return false;
            }
            return this.official == ((FandomCafe)object0).official ? A.areEqual(this.memberCount, ((FandomCafe)object0).memberCount) : false;
        }

        public final int getCafeCurrRank() {
            return this.cafeCurrRank;
        }

        public final String getCafeLevel() {
            return this.cafeLevel;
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

        public final String getMemberCount() {
            return this.memberCount;
        }

        public final boolean getOfficial() {
            return this.official;
        }

        public final String getProfileImage() {
            return this.profileImage;
        }

        public final boolean getStarJoin() {
            return this.starJoin;
        }

        public final String getStarName() {
            return this.starName;
        }

        @Override
        public int hashCode() {
            return this.memberCount.hashCode() + j0.f(j0.f(j0.f(j0.c(this.cafeCurrRank, j0.e(j0.c(this.fandomCurrRank, j0.e(j0.e(j0.e(j0.e(this.grpId.hashCode() * 0x1F, 0x1F, this.grpCode), 0x1F, this.grpName), 0x1F, this.starName), 0x1F, this.profileImage), 0x1F), 0x1F, this.cafeLevel), 0x1F), 0x1F, this.manage), 0x1F, this.starJoin), 0x1F, this.official);
        }

        @Override
        public String toString() {
            StringBuilder stringBuilder0 = androidx.compose.ui.contentcapture.a.w("FandomCafe(grpId=", this.grpId, ", grpCode=", this.grpCode, ", grpName=");
            z.z(stringBuilder0, this.grpName, ", starName=", this.starName, ", profileImage=");
            androidx.compose.ui.contentcapture.a.A(this.fandomCurrRank, this.profileImage, ", fandomCurrRank=", ", cafeLevel=", stringBuilder0);
            androidx.compose.ui.contentcapture.a.A(this.cafeCurrRank, this.cafeLevel, ", cafeCurrRank=", ", manage=", stringBuilder0);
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

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B\u001F\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001A\u00020\u0007HÆ\u0003J\'\u0010\u0013\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001A\u00020\u00152\b\u0010\u0016\u001A\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001A\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001A\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000BR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001A\u00020\u0007¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000F¨\u0006\u001A"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeRecommendFanCafeItem$RecommendFanCafe;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "id", "", "subject", "", "fanCafe", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeRecommendFanCafeItem$FanCafe;", "<init>", "(ILjava/lang/String;Lnet/daum/android/cafe/v5/presentation/model/home/HomeRecommendFanCafeItem$FanCafe;)V", "getId", "()I", "getSubject", "()Ljava/lang/String;", "getFanCafe", "()Lnet/daum/android/cafe/v5/presentation/model/home/HomeRecommendFanCafeItem$FanCafe;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class net.daum.android.cafe.v5.presentation.model.home.HomeRecommendFanCafeItem.RecommendFanCafe implements net.daum.android.cafe.v5.domain.base.a {
        public static final int $stable;
        private final FanCafe fanCafe;
        private final int id;
        private final String subject;

        public net.daum.android.cafe.v5.presentation.model.home.HomeRecommendFanCafeItem.RecommendFanCafe(int v, String s, FanCafe homeRecommendFanCafeItem$FanCafe0) {
            A.checkNotNullParameter(s, "subject");
            A.checkNotNullParameter(homeRecommendFanCafeItem$FanCafe0, "fanCafe");
            super();
            this.id = v;
            this.subject = s;
            this.fanCafe = homeRecommendFanCafeItem$FanCafe0;
        }

        public final int component1() {
            return this.id;
        }

        public final String component2() {
            return this.subject;
        }

        public final FanCafe component3() {
            return this.fanCafe;
        }

        public final net.daum.android.cafe.v5.presentation.model.home.HomeRecommendFanCafeItem.RecommendFanCafe copy(int v, String s, FanCafe homeRecommendFanCafeItem$FanCafe0) {
            A.checkNotNullParameter(s, "subject");
            A.checkNotNullParameter(homeRecommendFanCafeItem$FanCafe0, "fanCafe");
            return new net.daum.android.cafe.v5.presentation.model.home.HomeRecommendFanCafeItem.RecommendFanCafe(v, s, homeRecommendFanCafeItem$FanCafe0);
        }

        public static net.daum.android.cafe.v5.presentation.model.home.HomeRecommendFanCafeItem.RecommendFanCafe copy$default(net.daum.android.cafe.v5.presentation.model.home.HomeRecommendFanCafeItem.RecommendFanCafe homeRecommendFanCafeItem$RecommendFanCafe0, int v, String s, FanCafe homeRecommendFanCafeItem$FanCafe0, int v1, Object object0) {
            if((v1 & 1) != 0) {
                v = homeRecommendFanCafeItem$RecommendFanCafe0.id;
            }
            if((v1 & 2) != 0) {
                s = homeRecommendFanCafeItem$RecommendFanCafe0.subject;
            }
            if((v1 & 4) != 0) {
                homeRecommendFanCafeItem$FanCafe0 = homeRecommendFanCafeItem$RecommendFanCafe0.fanCafe;
            }
            return homeRecommendFanCafeItem$RecommendFanCafe0.copy(v, s, homeRecommendFanCafeItem$FanCafe0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof net.daum.android.cafe.v5.presentation.model.home.HomeRecommendFanCafeItem.RecommendFanCafe)) {
                return false;
            }
            if(this.id != ((net.daum.android.cafe.v5.presentation.model.home.HomeRecommendFanCafeItem.RecommendFanCafe)object0).id) {
                return false;
            }
            return A.areEqual(this.subject, ((net.daum.android.cafe.v5.presentation.model.home.HomeRecommendFanCafeItem.RecommendFanCafe)object0).subject) ? A.areEqual(this.fanCafe, ((net.daum.android.cafe.v5.presentation.model.home.HomeRecommendFanCafeItem.RecommendFanCafe)object0).fanCafe) : false;
        }

        public final FanCafe getFanCafe() {
            return this.fanCafe;
        }

        public final int getId() {
            return this.id;
        }

        public final String getSubject() {
            return this.subject;
        }

        @Override
        public int hashCode() {
            return this.fanCafe.hashCode() + j0.e(this.id * 0x1F, 0x1F, this.subject);
        }

        @Override
        public String toString() {
            StringBuilder stringBuilder0 = e.w("RecommendFanCafe(id=", this.id, ", subject=", this.subject, ", fanCafe=");
            stringBuilder0.append(this.fanCafe);
            stringBuilder0.append(")");
            return stringBuilder0.toString();
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0007\n\u0002\u0010\u000B\n\u0002\b)\b\u0087\b\u0018\u0000 72\u00020\u0001:\u00017Bo\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\u0006\u0010\b\u001A\u00020\u0007\u0012\u0006\u0010\t\u001A\u00020\u0007\u0012\u0006\u0010\n\u001A\u00020\u0007\u0012\u0006\u0010\u000B\u001A\u00020\u0007\u0012\u0006\u0010\f\u001A\u00020\u0003\u0012\u0006\u0010\r\u001A\u00020\u0007\u0012\u0006\u0010\u000E\u001A\u00020\u000F\u0012\u0006\u0010\u0010\u001A\u00020\u0007\u0012\u0006\u0010\u0011\u001A\u00020\u0007\u0012\u0006\u0010\u0012\u001A\u00020\u0007\u00A2\u0006\u0004\b\u0013\u0010\u0014J\t\u0010%\u001A\u00020\u0003H\u00C6\u0003J\t\u0010&\u001A\u00020\u0005H\u00C6\u0003J\t\u0010\'\u001A\u00020\u0007H\u00C6\u0003J\t\u0010(\u001A\u00020\u0007H\u00C6\u0003J\t\u0010)\u001A\u00020\u0007H\u00C6\u0003J\t\u0010*\u001A\u00020\u0007H\u00C6\u0003J\t\u0010+\u001A\u00020\u0007H\u00C6\u0003J\t\u0010,\u001A\u00020\u0003H\u00C6\u0003J\t\u0010-\u001A\u00020\u0007H\u00C6\u0003J\t\u0010.\u001A\u00020\u000FH\u00C6\u0003J\t\u0010/\u001A\u00020\u0007H\u00C6\u0003J\t\u00100\u001A\u00020\u0007H\u00C6\u0003J\t\u00101\u001A\u00020\u0007H\u00C6\u0003J\u008B\u0001\u00102\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00072\b\b\u0002\u0010\b\u001A\u00020\u00072\b\b\u0002\u0010\t\u001A\u00020\u00072\b\b\u0002\u0010\n\u001A\u00020\u00072\b\b\u0002\u0010\u000B\u001A\u00020\u00072\b\b\u0002\u0010\f\u001A\u00020\u00032\b\b\u0002\u0010\r\u001A\u00020\u00072\b\b\u0002\u0010\u000E\u001A\u00020\u000F2\b\b\u0002\u0010\u0010\u001A\u00020\u00072\b\b\u0002\u0010\u0011\u001A\u00020\u00072\b\b\u0002\u0010\u0012\u001A\u00020\u0007H\u00C6\u0001J\u0013\u00103\u001A\u00020\u000F2\b\u00104\u001A\u0004\u0018\u00010\u0001H\u00D6\u0003J\t\u00105\u001A\u00020\u0003H\u00D6\u0001J\t\u00106\u001A\u00020\u0007H\u00D6\u0001R\u0011\u0010\u0002\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0006\u001A\u00020\u0007\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0019\u0010\u001AR\u0011\u0010\b\u001A\u00020\u0007\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001B\u0010\u001AR\u0011\u0010\t\u001A\u00020\u0007\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001C\u0010\u001AR\u0011\u0010\n\u001A\u00020\u0007\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001D\u0010\u001AR\u0011\u0010\u000B\u001A\u00020\u0007\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001E\u0010\u001AR\u0011\u0010\f\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001F\u0010\u0016R\u0011\u0010\r\u001A\u00020\u0007\u00A2\u0006\b\n\u0000\u001A\u0004\b \u0010\u001AR\u0011\u0010\u000E\u001A\u00020\u000F\u00A2\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010!R\u0011\u0010\u0010\u001A\u00020\u0007\u00A2\u0006\b\n\u0000\u001A\u0004\b\"\u0010\u001AR\u0011\u0010\u0011\u001A\u00020\u0007\u00A2\u0006\b\n\u0000\u001A\u0004\b#\u0010\u001AR\u0011\u0010\u0012\u001A\u00020\u0007\u00A2\u0006\b\n\u0000\u001A\u0004\b$\u0010\u001A\u00A8\u00068"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeRecommendFanCafeItem$StarArticle;", "", "commentCnt", "", "createdDate", "Ljava/util/Date;", "dataId", "", "fldId", "grpCode", "grpId", "grpName", "hour", "image", "isSearchOpen", "", "keyword", "regDate", "title", "<init>", "(ILjava/util/Date;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCommentCnt", "()I", "getCreatedDate", "()Ljava/util/Date;", "getDataId", "()Ljava/lang/String;", "getFldId", "getGrpCode", "getGrpId", "getGrpName", "getHour", "getImage", "()Z", "getKeyword", "getRegDate", "getTitle", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", "other", "hashCode", "toString", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class net.daum.android.cafe.v5.presentation.model.home.HomeRecommendFanCafeItem.StarArticle {
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeRecommendFanCafeItem$StarArticle$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeRecommendFanCafeItemModel$StarArticle;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeRecommendFanCafeItem$StarArticle;", "<init>", "()V", "from", "model", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        public static final class net.daum.android.cafe.v5.presentation.model.home.HomeRecommendFanCafeItem.StarArticle.Companion implements a {
            private net.daum.android.cafe.v5.presentation.model.home.HomeRecommendFanCafeItem.StarArticle.Companion() {
                super();
            }

            public net.daum.android.cafe.v5.presentation.model.home.HomeRecommendFanCafeItem.StarArticle.Companion(s s0) {
                this();
            }

            @Override  // net.daum.android.cafe.v5.presentation.base.a
            public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
                return this.from(((StarArticle)a0));
            }

            public net.daum.android.cafe.v5.presentation.model.home.HomeRecommendFanCafeItem.StarArticle from(StarArticle homeRecommendFanCafeItemModel$StarArticle0) {
                A.checkNotNullParameter(homeRecommendFanCafeItemModel$StarArticle0, "model");
                return new net.daum.android.cafe.v5.presentation.model.home.HomeRecommendFanCafeItem.StarArticle(homeRecommendFanCafeItemModel$StarArticle0.getCommentCnt(), l.toDate(homeRecommendFanCafeItemModel$StarArticle0.getCreatedDate()), String.valueOf(homeRecommendFanCafeItemModel$StarArticle0.getDataId()), homeRecommendFanCafeItemModel$StarArticle0.getFldId(), homeRecommendFanCafeItemModel$StarArticle0.getGrpCode(), homeRecommendFanCafeItemModel$StarArticle0.getGrpId(), homeRecommendFanCafeItemModel$StarArticle0.getGrpName(), homeRecommendFanCafeItemModel$StarArticle0.getHour(), new OcafeImage(homeRecommendFanCafeItemModel$StarArticle0.getImgUrl()).getSmall(), homeRecommendFanCafeItemModel$StarArticle0.isSearchOpen(), homeRecommendFanCafeItemModel$StarArticle0.getKeyword(), homeRecommendFanCafeItemModel$StarArticle0.getRegDate(), homeRecommendFanCafeItemModel$StarArticle0.getTitle());
            }
        }

        public static final int $stable;
        public static final net.daum.android.cafe.v5.presentation.model.home.HomeRecommendFanCafeItem.StarArticle.Companion Companion;
        private final int commentCnt;
        private final Date createdDate;
        private final String dataId;
        private final String fldId;
        private final String grpCode;
        private final String grpId;
        private final String grpName;
        private final int hour;
        private final String image;
        private final boolean isSearchOpen;
        private final String keyword;
        private final String regDate;
        private final String title;

        static {
            net.daum.android.cafe.v5.presentation.model.home.HomeRecommendFanCafeItem.StarArticle.Companion = new net.daum.android.cafe.v5.presentation.model.home.HomeRecommendFanCafeItem.StarArticle.Companion(null);
            net.daum.android.cafe.v5.presentation.model.home.HomeRecommendFanCafeItem.StarArticle.$stable = 8;
        }

        public net.daum.android.cafe.v5.presentation.model.home.HomeRecommendFanCafeItem.StarArticle(int v, Date date0, String s, String s1, String s2, String s3, String s4, int v1, String s5, boolean z, String s6, String s7, String s8) {
            A.checkNotNullParameter(date0, "createdDate");
            A.checkNotNullParameter(s, "dataId");
            A.checkNotNullParameter(s1, "fldId");
            A.checkNotNullParameter(s2, "grpCode");
            A.checkNotNullParameter(s3, "grpId");
            A.checkNotNullParameter(s4, "grpName");
            A.checkNotNullParameter(s5, "image");
            A.checkNotNullParameter(s6, "keyword");
            A.checkNotNullParameter(s7, "regDate");
            A.checkNotNullParameter(s8, "title");
            super();
            this.commentCnt = v;
            this.createdDate = date0;
            this.dataId = s;
            this.fldId = s1;
            this.grpCode = s2;
            this.grpId = s3;
            this.grpName = s4;
            this.hour = v1;
            this.image = s5;
            this.isSearchOpen = z;
            this.keyword = s6;
            this.regDate = s7;
            this.title = s8;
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

        public final Date component2() {
            return this.createdDate;
        }

        public final String component3() {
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
            return this.image;
        }

        public final net.daum.android.cafe.v5.presentation.model.home.HomeRecommendFanCafeItem.StarArticle copy(int v, Date date0, String s, String s1, String s2, String s3, String s4, int v1, String s5, boolean z, String s6, String s7, String s8) {
            A.checkNotNullParameter(date0, "createdDate");
            A.checkNotNullParameter(s, "dataId");
            A.checkNotNullParameter(s1, "fldId");
            A.checkNotNullParameter(s2, "grpCode");
            A.checkNotNullParameter(s3, "grpId");
            A.checkNotNullParameter(s4, "grpName");
            A.checkNotNullParameter(s5, "image");
            A.checkNotNullParameter(s6, "keyword");
            A.checkNotNullParameter(s7, "regDate");
            A.checkNotNullParameter(s8, "title");
            return new net.daum.android.cafe.v5.presentation.model.home.HomeRecommendFanCafeItem.StarArticle(v, date0, s, s1, s2, s3, s4, v1, s5, z, s6, s7, s8);
        }

        public static net.daum.android.cafe.v5.presentation.model.home.HomeRecommendFanCafeItem.StarArticle copy$default(net.daum.android.cafe.v5.presentation.model.home.HomeRecommendFanCafeItem.StarArticle homeRecommendFanCafeItem$StarArticle0, int v, Date date0, String s, String s1, String s2, String s3, String s4, int v1, String s5, boolean z, String s6, String s7, String s8, int v2, Object object0) {
            int v3 = (v2 & 1) == 0 ? v : homeRecommendFanCafeItem$StarArticle0.commentCnt;
            Date date1 = (v2 & 2) == 0 ? date0 : homeRecommendFanCafeItem$StarArticle0.createdDate;
            String s9 = (v2 & 4) == 0 ? s : homeRecommendFanCafeItem$StarArticle0.dataId;
            String s10 = (v2 & 8) == 0 ? s1 : homeRecommendFanCafeItem$StarArticle0.fldId;
            String s11 = (v2 & 16) == 0 ? s2 : homeRecommendFanCafeItem$StarArticle0.grpCode;
            String s12 = (v2 & 0x20) == 0 ? s3 : homeRecommendFanCafeItem$StarArticle0.grpId;
            String s13 = (v2 & 0x40) == 0 ? s4 : homeRecommendFanCafeItem$StarArticle0.grpName;
            int v4 = (v2 & 0x80) == 0 ? v1 : homeRecommendFanCafeItem$StarArticle0.hour;
            String s14 = (v2 & 0x100) == 0 ? s5 : homeRecommendFanCafeItem$StarArticle0.image;
            boolean z1 = (v2 & 0x200) == 0 ? z : homeRecommendFanCafeItem$StarArticle0.isSearchOpen;
            String s15 = (v2 & 0x400) == 0 ? s6 : homeRecommendFanCafeItem$StarArticle0.keyword;
            String s16 = (v2 & 0x800) == 0 ? s7 : homeRecommendFanCafeItem$StarArticle0.regDate;
            return (v2 & 0x1000) == 0 ? homeRecommendFanCafeItem$StarArticle0.copy(v3, date1, s9, s10, s11, s12, s13, v4, s14, z1, s15, s16, s8) : homeRecommendFanCafeItem$StarArticle0.copy(v3, date1, s9, s10, s11, s12, s13, v4, s14, z1, s15, s16, homeRecommendFanCafeItem$StarArticle0.title);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof net.daum.android.cafe.v5.presentation.model.home.HomeRecommendFanCafeItem.StarArticle)) {
                return false;
            }
            if(this.commentCnt != ((net.daum.android.cafe.v5.presentation.model.home.HomeRecommendFanCafeItem.StarArticle)object0).commentCnt) {
                return false;
            }
            if(!A.areEqual(this.createdDate, ((net.daum.android.cafe.v5.presentation.model.home.HomeRecommendFanCafeItem.StarArticle)object0).createdDate)) {
                return false;
            }
            if(!A.areEqual(this.dataId, ((net.daum.android.cafe.v5.presentation.model.home.HomeRecommendFanCafeItem.StarArticle)object0).dataId)) {
                return false;
            }
            if(!A.areEqual(this.fldId, ((net.daum.android.cafe.v5.presentation.model.home.HomeRecommendFanCafeItem.StarArticle)object0).fldId)) {
                return false;
            }
            if(!A.areEqual(this.grpCode, ((net.daum.android.cafe.v5.presentation.model.home.HomeRecommendFanCafeItem.StarArticle)object0).grpCode)) {
                return false;
            }
            if(!A.areEqual(this.grpId, ((net.daum.android.cafe.v5.presentation.model.home.HomeRecommendFanCafeItem.StarArticle)object0).grpId)) {
                return false;
            }
            if(!A.areEqual(this.grpName, ((net.daum.android.cafe.v5.presentation.model.home.HomeRecommendFanCafeItem.StarArticle)object0).grpName)) {
                return false;
            }
            if(this.hour != ((net.daum.android.cafe.v5.presentation.model.home.HomeRecommendFanCafeItem.StarArticle)object0).hour) {
                return false;
            }
            if(!A.areEqual(this.image, ((net.daum.android.cafe.v5.presentation.model.home.HomeRecommendFanCafeItem.StarArticle)object0).image)) {
                return false;
            }
            if(this.isSearchOpen != ((net.daum.android.cafe.v5.presentation.model.home.HomeRecommendFanCafeItem.StarArticle)object0).isSearchOpen) {
                return false;
            }
            if(!A.areEqual(this.keyword, ((net.daum.android.cafe.v5.presentation.model.home.HomeRecommendFanCafeItem.StarArticle)object0).keyword)) {
                return false;
            }
            return A.areEqual(this.regDate, ((net.daum.android.cafe.v5.presentation.model.home.HomeRecommendFanCafeItem.StarArticle)object0).regDate) ? A.areEqual(this.title, ((net.daum.android.cafe.v5.presentation.model.home.HomeRecommendFanCafeItem.StarArticle)object0).title) : false;
        }

        public final int getCommentCnt() {
            return this.commentCnt;
        }

        public final Date getCreatedDate() {
            return this.createdDate;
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

        public final String getGrpName() {
            return this.grpName;
        }

        public final int getHour() {
            return this.hour;
        }

        public final String getImage() {
            return this.image;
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
            return this.title.hashCode() + j0.e(j0.e(j0.f(j0.e(j0.c(this.hour, j0.e(j0.e(j0.e(j0.e(j0.e((this.createdDate.hashCode() + this.commentCnt * 0x1F) * 0x1F, 0x1F, this.dataId), 0x1F, this.fldId), 0x1F, this.grpCode), 0x1F, this.grpId), 0x1F, this.grpName), 0x1F), 0x1F, this.image), 0x1F, this.isSearchOpen), 0x1F, this.keyword), 0x1F, this.regDate);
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
            z.z(stringBuilder0, this.dataId, ", fldId=", this.fldId, ", grpCode=");
            z.z(stringBuilder0, this.grpCode, ", grpId=", this.grpId, ", grpName=");
            androidx.compose.ui.contentcapture.a.A(this.hour, this.grpName, ", hour=", ", image=", stringBuilder0);
            stringBuilder0.append(this.image);
            stringBuilder0.append(", isSearchOpen=");
            stringBuilder0.append(this.isSearchOpen);
            stringBuilder0.append(", keyword=");
            z.z(stringBuilder0, this.keyword, ", regDate=", this.regDate, ", title=");
            return j0.r(stringBuilder0, this.title, ")");
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private final List fandomCafes;
    private final List recommendFanCafes;
    private final List starArticles;

    static {
        HomeRecommendFanCafeItem.Companion = new Companion(null);
        HomeRecommendFanCafeItem.$stable = 8;
    }

    public HomeRecommendFanCafeItem(List list0, List list1, List list2) {
        A.checkNotNullParameter(list0, "recommendFanCafes");
        A.checkNotNullParameter(list1, "fandomCafes");
        A.checkNotNullParameter(list2, "starArticles");
        super();
        this.recommendFanCafes = list0;
        this.fandomCafes = list1;
        this.starArticles = list2;
    }

    public final List component1() {
        return this.recommendFanCafes;
    }

    public final List component2() {
        return this.fandomCafes;
    }

    public final List component3() {
        return this.starArticles;
    }

    public final HomeRecommendFanCafeItem copy(List list0, List list1, List list2) {
        A.checkNotNullParameter(list0, "recommendFanCafes");
        A.checkNotNullParameter(list1, "fandomCafes");
        A.checkNotNullParameter(list2, "starArticles");
        return new HomeRecommendFanCafeItem(list0, list1, list2);
    }

    public static HomeRecommendFanCafeItem copy$default(HomeRecommendFanCafeItem homeRecommendFanCafeItem0, List list0, List list1, List list2, int v, Object object0) {
        if((v & 1) != 0) {
            list0 = homeRecommendFanCafeItem0.recommendFanCafes;
        }
        if((v & 2) != 0) {
            list1 = homeRecommendFanCafeItem0.fandomCafes;
        }
        if((v & 4) != 0) {
            list2 = homeRecommendFanCafeItem0.starArticles;
        }
        return homeRecommendFanCafeItem0.copy(list0, list1, list2);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof HomeRecommendFanCafeItem)) {
            return false;
        }
        if(!A.areEqual(this.recommendFanCafes, ((HomeRecommendFanCafeItem)object0).recommendFanCafes)) {
            return false;
        }
        return A.areEqual(this.fandomCafes, ((HomeRecommendFanCafeItem)object0).fandomCafes) ? A.areEqual(this.starArticles, ((HomeRecommendFanCafeItem)object0).starArticles) : false;
    }

    @Override  // net.daum.android.cafe.v5.presentation.model.home.HomeItem
    public String getContentType() {
        return HomeItem.super.getContentType();
    }

    public final List getFandomCafes() {
        return this.fandomCafes;
    }

    public final List getRecommendFanCafes() {
        return this.recommendFanCafes;
    }

    public final List getStarArticles() {
        return this.starArticles;
    }

    @Override  // net.daum.android.cafe.v5.presentation.model.home.HomeItem
    public boolean hasBottomSpace() {
        return HomeItem.super.hasBottomSpace();
    }

    @Override
    public int hashCode() {
        return this.starArticles.hashCode() + j0.i(this.fandomCafes, this.recommendFanCafes.hashCode() * 0x1F, 0x1F);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("HomeRecommendFanCafeItem(recommendFanCafes=");
        stringBuilder0.append(this.recommendFanCafes);
        stringBuilder0.append(", fandomCafes=");
        stringBuilder0.append(this.fandomCafes);
        stringBuilder0.append(", starArticles=");
        return d.d(stringBuilder0, this.starArticles, ")");
    }
}

