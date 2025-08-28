package net.daum.android.cafe.v5.presentation.model.home;

import M7.e;
import androidx.compose.animation.j0;
import com.google.common.base.z;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.F0;
import kotlin.collections.G0;
import kotlin.collections.f0;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.enums.EnumEntriesList;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.r;
import kotlin.t;
import net.daum.android.cafe.v5.domain.model.home.HomeQuickIconsItemModel.UnknownQuickIcon;
import net.daum.android.cafe.v5.domain.model.home.HomeQuickIconsItemModel;
import net.daum.android.cafe.v5.presentation.base.a;
import net.daum.android.cafe.v5.presentation.model.OcafeImage;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\b\b\u0087\b\u0018\u0000 $2\u00020\u0001:\u0007$%&\'()*B9\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0018\u0010\u0006\u001A\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007\u0012\u0006\u0010\n\u001A\u00020\u000B¢\u0006\u0004\b\f\u0010\rJ\u0014\u0010\u0016\u001A\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0017\u001A\u00020\u000BJ\t\u0010\u0018\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001A\u00020\u0005HÆ\u0003J\u001B\u0010\u001A\u001A\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007HÆ\u0003J\t\u0010\u001B\u001A\u00020\u000BHÆ\u0003JC\u0010\u001C\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\u001A\b\u0002\u0010\u0006\u001A\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\b\b\u0002\u0010\n\u001A\u00020\u000BHÆ\u0001J\u0013\u0010\u001D\u001A\u00020\u001E2\b\u0010\u001F\u001A\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001A\u00020\u000BHÖ\u0001J\t\u0010\"\u001A\u00020#HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000FR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u0011R#\u0010\u0006\u001A\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0013R\u0011\u0010\n\u001A\u00020\u000B¢\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0015¨\u0006+"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeQuickIconsItem;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeHeaderItem;", "type", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeQuickIconsItem$HomeQuickIconsType;", "lastSelectedType", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeQuickIconType;", "mapItems", "", "", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeQuickIconsItem$QuickIcon;", "maxItemCount", "", "<init>", "(Lnet/daum/android/cafe/v5/presentation/model/home/HomeQuickIconsItem$HomeQuickIconsType;Lnet/daum/android/cafe/v5/presentation/model/home/HomeQuickIconType;Ljava/util/Map;I)V", "getType", "()Lnet/daum/android/cafe/v5/presentation/model/home/HomeQuickIconsItem$HomeQuickIconsType;", "getLastSelectedType", "()Lnet/daum/android/cafe/v5/presentation/model/home/HomeQuickIconType;", "getMapItems", "()Ljava/util/Map;", "getMaxItemCount", "()I", "recommendItems", "itemColumns", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", "", "Companion", "HomeQuickIconsType", "QuickIcon", "CafeQuickIcon", "TableQuickIcon", "CafeBoardQuickIcon", "HomeQuickIconUnknownItem", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class HomeQuickIconsItem implements HomeHeaderItem {
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b#\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0087\b\u0018\u0000 /2\u00020\u0001:\u0001/BY\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001A\u00020\u0003\u0012\u0006\u0010\b\u001A\u00020\u0003\u0012\u0006\u0010\t\u001A\u00020\u0003\u0012\u0006\u0010\n\u001A\u00020\u0003\u0012\u0006\u0010\u000B\u001A\u00020\u0003\u0012\u0006\u0010\f\u001A\u00020\u0003\u0012\u0006\u0010\r\u001A\u00020\u0003\u00A2\u0006\u0004\b\u000E\u0010\u000FJ\t\u0010\u001D\u001A\u00020\u0003H\u00C6\u0003J\t\u0010\u001E\u001A\u00020\u0003H\u00C6\u0003J\u0010\u0010\u001F\u001A\u0004\u0018\u00010\u0006H\u00C6\u0003\u00A2\u0006\u0002\u0010\u0014J\t\u0010 \u001A\u00020\u0003H\u00C6\u0003J\t\u0010!\u001A\u00020\u0003H\u00C6\u0003J\t\u0010\"\u001A\u00020\u0003H\u00C6\u0003J\t\u0010#\u001A\u00020\u0003H\u00C6\u0003J\t\u0010$\u001A\u00020\u0003H\u00C6\u0003J\t\u0010%\u001A\u00020\u0003H\u00C6\u0003J\t\u0010&\u001A\u00020\u0003H\u00C6\u0003Jt\u0010\'\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001A\u00020\u00032\b\b\u0002\u0010\b\u001A\u00020\u00032\b\b\u0002\u0010\t\u001A\u00020\u00032\b\b\u0002\u0010\n\u001A\u00020\u00032\b\b\u0002\u0010\u000B\u001A\u00020\u00032\b\b\u0002\u0010\f\u001A\u00020\u00032\b\b\u0002\u0010\r\u001A\u00020\u0003H\u00C6\u0001\u00A2\u0006\u0002\u0010(J\u0013\u0010)\u001A\u00020*2\b\u0010+\u001A\u0004\u0018\u00010,H\u00D6\u0003J\t\u0010-\u001A\u00020\u0006H\u00D6\u0001J\t\u0010.\u001A\u00020\u0003H\u00D6\u0001R\u0014\u0010\u0002\u001A\u00020\u0003X\u0096\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0004\u001A\u00020\u0003X\u0096\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0011R\u0015\u0010\u0005\u001A\u0004\u0018\u00010\u0006\u00A2\u0006\n\n\u0002\u0010\u0015\u001A\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0007\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0011R\u0011\u0010\b\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0017\u0010\u0011R\u0011\u0010\t\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0018\u0010\u0011R\u0011\u0010\n\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0019\u0010\u0011R\u0011\u0010\u000B\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001A\u0010\u0011R\u0011\u0010\f\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001B\u0010\u0011R\u0011\u0010\r\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001C\u0010\u0011\u00A8\u00060"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeQuickIconsItem$CafeBoardQuickIcon;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeQuickIconsItem$QuickIcon;", "image", "", "name", "originalOrder", "", "grpId", "grpName", "grpCode", "fldId", "fldName", "fldType", "imgUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getImage", "()Ljava/lang/String;", "getName", "getOriginalOrder", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getGrpId", "getGrpName", "getGrpCode", "getFldId", "getFldName", "getFldType", "getImgUrl", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lnet/daum/android/cafe/v5/presentation/model/home/HomeQuickIconsItem$CafeBoardQuickIcon;", "equals", "", "other", "", "hashCode", "toString", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class CafeBoardQuickIcon implements QuickIcon {
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeQuickIconsItem$CafeBoardQuickIcon$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeQuickIconsItemModel$CafeBoardQuickIcon;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeQuickIconsItem$CafeBoardQuickIcon;", "<init>", "()V", "from", "model", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        public static final class Companion implements a {
            private Companion() {
                super();
            }

            public Companion(s s0) {
                this();
            }

            @Override  // net.daum.android.cafe.v5.presentation.base.a
            public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
                return this.from(((net.daum.android.cafe.v5.domain.model.home.HomeQuickIconsItemModel.CafeBoardQuickIcon)a0));
            }

            public CafeBoardQuickIcon from(net.daum.android.cafe.v5.domain.model.home.HomeQuickIconsItemModel.CafeBoardQuickIcon homeQuickIconsItemModel$CafeBoardQuickIcon0) {
                A.checkNotNullParameter(homeQuickIconsItemModel$CafeBoardQuickIcon0, "model");
                return new CafeBoardQuickIcon(new OcafeImage(homeQuickIconsItemModel$CafeBoardQuickIcon0.getImgUrl()).getSmall(), homeQuickIconsItemModel$CafeBoardQuickIcon0.getFldName(), homeQuickIconsItemModel$CafeBoardQuickIcon0.getOriginalOrder(), homeQuickIconsItemModel$CafeBoardQuickIcon0.getGrpId(), homeQuickIconsItemModel$CafeBoardQuickIcon0.getGrpName(), homeQuickIconsItemModel$CafeBoardQuickIcon0.getGrpCode(), homeQuickIconsItemModel$CafeBoardQuickIcon0.getFldId(), homeQuickIconsItemModel$CafeBoardQuickIcon0.getFldName(), homeQuickIconsItemModel$CafeBoardQuickIcon0.getFldType(), homeQuickIconsItemModel$CafeBoardQuickIcon0.getImgUrl());
            }
        }

        public static final int $stable;
        public static final Companion Companion;
        private final String fldId;
        private final String fldName;
        private final String fldType;
        private final String grpCode;
        private final String grpId;
        private final String grpName;
        private final String image;
        private final String imgUrl;
        private final String name;
        private final Integer originalOrder;

        static {
            CafeBoardQuickIcon.Companion = new Companion(null);
        }

        public CafeBoardQuickIcon(String s, String s1, Integer integer0, String s2, String s3, String s4, String s5, String s6, String s7, String s8) {
            A.checkNotNullParameter(s, "image");
            A.checkNotNullParameter(s1, "name");
            A.checkNotNullParameter(s2, "grpId");
            A.checkNotNullParameter(s3, "grpName");
            A.checkNotNullParameter(s4, "grpCode");
            A.checkNotNullParameter(s5, "fldId");
            A.checkNotNullParameter(s6, "fldName");
            A.checkNotNullParameter(s7, "fldType");
            A.checkNotNullParameter(s8, "imgUrl");
            super();
            this.image = s;
            this.name = s1;
            this.originalOrder = integer0;
            this.grpId = s2;
            this.grpName = s3;
            this.grpCode = s4;
            this.fldId = s5;
            this.fldName = s6;
            this.fldType = s7;
            this.imgUrl = s8;
        }

        public final String component1() {
            return this.image;
        }

        public final String component10() {
            return this.imgUrl;
        }

        public final String component2() {
            return this.name;
        }

        public final Integer component3() {
            return this.originalOrder;
        }

        public final String component4() {
            return this.grpId;
        }

        public final String component5() {
            return this.grpName;
        }

        public final String component6() {
            return this.grpCode;
        }

        public final String component7() {
            return this.fldId;
        }

        public final String component8() {
            return this.fldName;
        }

        public final String component9() {
            return this.fldType;
        }

        public final CafeBoardQuickIcon copy(String s, String s1, Integer integer0, String s2, String s3, String s4, String s5, String s6, String s7, String s8) {
            A.checkNotNullParameter(s, "image");
            A.checkNotNullParameter(s1, "name");
            A.checkNotNullParameter(s2, "grpId");
            A.checkNotNullParameter(s3, "grpName");
            A.checkNotNullParameter(s4, "grpCode");
            A.checkNotNullParameter(s5, "fldId");
            A.checkNotNullParameter(s6, "fldName");
            A.checkNotNullParameter(s7, "fldType");
            A.checkNotNullParameter(s8, "imgUrl");
            return new CafeBoardQuickIcon(s, s1, integer0, s2, s3, s4, s5, s6, s7, s8);
        }

        public static CafeBoardQuickIcon copy$default(CafeBoardQuickIcon homeQuickIconsItem$CafeBoardQuickIcon0, String s, String s1, Integer integer0, String s2, String s3, String s4, String s5, String s6, String s7, String s8, int v, Object object0) {
            String s9 = (v & 1) == 0 ? s : homeQuickIconsItem$CafeBoardQuickIcon0.image;
            String s10 = (v & 2) == 0 ? s1 : homeQuickIconsItem$CafeBoardQuickIcon0.name;
            Integer integer1 = (v & 4) == 0 ? integer0 : homeQuickIconsItem$CafeBoardQuickIcon0.originalOrder;
            String s11 = (v & 8) == 0 ? s2 : homeQuickIconsItem$CafeBoardQuickIcon0.grpId;
            String s12 = (v & 16) == 0 ? s3 : homeQuickIconsItem$CafeBoardQuickIcon0.grpName;
            String s13 = (v & 0x20) == 0 ? s4 : homeQuickIconsItem$CafeBoardQuickIcon0.grpCode;
            String s14 = (v & 0x40) == 0 ? s5 : homeQuickIconsItem$CafeBoardQuickIcon0.fldId;
            String s15 = (v & 0x80) == 0 ? s6 : homeQuickIconsItem$CafeBoardQuickIcon0.fldName;
            String s16 = (v & 0x100) == 0 ? s7 : homeQuickIconsItem$CafeBoardQuickIcon0.fldType;
            return (v & 0x200) == 0 ? homeQuickIconsItem$CafeBoardQuickIcon0.copy(s9, s10, integer1, s11, s12, s13, s14, s15, s16, s8) : homeQuickIconsItem$CafeBoardQuickIcon0.copy(s9, s10, integer1, s11, s12, s13, s14, s15, s16, homeQuickIconsItem$CafeBoardQuickIcon0.imgUrl);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof CafeBoardQuickIcon)) {
                return false;
            }
            if(!A.areEqual(this.image, ((CafeBoardQuickIcon)object0).image)) {
                return false;
            }
            if(!A.areEqual(this.name, ((CafeBoardQuickIcon)object0).name)) {
                return false;
            }
            if(!A.areEqual(this.originalOrder, ((CafeBoardQuickIcon)object0).originalOrder)) {
                return false;
            }
            if(!A.areEqual(this.grpId, ((CafeBoardQuickIcon)object0).grpId)) {
                return false;
            }
            if(!A.areEqual(this.grpName, ((CafeBoardQuickIcon)object0).grpName)) {
                return false;
            }
            if(!A.areEqual(this.grpCode, ((CafeBoardQuickIcon)object0).grpCode)) {
                return false;
            }
            if(!A.areEqual(this.fldId, ((CafeBoardQuickIcon)object0).fldId)) {
                return false;
            }
            if(!A.areEqual(this.fldName, ((CafeBoardQuickIcon)object0).fldName)) {
                return false;
            }
            return A.areEqual(this.fldType, ((CafeBoardQuickIcon)object0).fldType) ? A.areEqual(this.imgUrl, ((CafeBoardQuickIcon)object0).imgUrl) : false;
        }

        public final String getFldId() {
            return this.fldId;
        }

        public final String getFldName() {
            return this.fldName;
        }

        public final String getFldType() {
            return this.fldType;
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

        @Override  // net.daum.android.cafe.v5.presentation.model.home.HomeQuickIconsItem$QuickIcon
        public String getImage() {
            return this.image;
        }

        public final String getImgUrl() {
            return this.imgUrl;
        }

        @Override  // net.daum.android.cafe.v5.presentation.model.home.HomeQuickIconsItem$QuickIcon
        public String getName() {
            return this.name;
        }

        public final Integer getOriginalOrder() {
            return this.originalOrder;
        }

        @Override
        public int hashCode() {
            int v = j0.e(this.image.hashCode() * 0x1F, 0x1F, this.name);
            return this.originalOrder == null ? this.imgUrl.hashCode() + j0.e(j0.e(j0.e(j0.e(j0.e(j0.e(v * 0x1F, 0x1F, this.grpId), 0x1F, this.grpName), 0x1F, this.grpCode), 0x1F, this.fldId), 0x1F, this.fldName), 0x1F, this.fldType) : this.imgUrl.hashCode() + j0.e(j0.e(j0.e(j0.e(j0.e(j0.e((v + this.originalOrder.hashCode()) * 0x1F, 0x1F, this.grpId), 0x1F, this.grpName), 0x1F, this.grpCode), 0x1F, this.fldId), 0x1F, this.fldName), 0x1F, this.fldType);
        }

        @Override
        public String toString() {
            StringBuilder stringBuilder0 = androidx.compose.ui.contentcapture.a.w("CafeBoardQuickIcon(image=", this.image, ", name=", this.name, ", originalOrder=");
            stringBuilder0.append(this.originalOrder);
            stringBuilder0.append(", grpId=");
            stringBuilder0.append(this.grpId);
            stringBuilder0.append(", grpName=");
            z.z(stringBuilder0, this.grpName, ", grpCode=", this.grpCode, ", fldId=");
            z.z(stringBuilder0, this.fldId, ", fldName=", this.fldName, ", fldType=");
            return androidx.compose.ui.contentcapture.a.t(stringBuilder0, this.fldType, ", imgUrl=", this.imgUrl, ")");
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0017\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0087\b\u0018\u0000 #2\u00020\u0001:\u0001#B9\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001A\u00020\u0003\u0012\u0006\u0010\b\u001A\u00020\u0003\u0012\u0006\u0010\t\u001A\u00020\u0003¢\u0006\u0004\b\n\u0010\u000BJ\t\u0010\u0015\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001A\u00020\u0003HÆ\u0003J\u0010\u0010\u0017\u001A\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0010J\t\u0010\u0018\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001A\u00020\u0003HÆ\u0003J\t\u0010\u001A\u001A\u00020\u0003HÆ\u0003JL\u0010\u001B\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001A\u00020\u00032\b\b\u0002\u0010\b\u001A\u00020\u00032\b\b\u0002\u0010\t\u001A\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010\u001CJ\u0013\u0010\u001D\u001A\u00020\u001E2\b\u0010\u001F\u001A\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001A\u00020\u0006HÖ\u0001J\t\u0010\"\u001A\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001A\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u0014\u0010\u0004\u001A\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\rR\u0015\u0010\u0005\u001A\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0011\u001A\u0004\b\u000F\u0010\u0010R\u0011\u0010\u0007\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\rR\u0011\u0010\b\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\rR\u0011\u0010\t\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\r¨\u0006$"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeQuickIconsItem$CafeQuickIcon;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeQuickIconsItem$QuickIcon;", "image", "", "name", "originalOrder", "", "grpId", "grpName", "grpCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getImage", "()Ljava/lang/String;", "getName", "getOriginalOrder", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getGrpId", "getGrpName", "getGrpCode", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lnet/daum/android/cafe/v5/presentation/model/home/HomeQuickIconsItem$CafeQuickIcon;", "equals", "", "other", "", "hashCode", "toString", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class CafeQuickIcon implements QuickIcon {
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeQuickIconsItem$CafeQuickIcon$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeQuickIconsItemModel$CafeQuickIcon;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeQuickIconsItem$CafeQuickIcon;", "<init>", "()V", "from", "model", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        public static final class net.daum.android.cafe.v5.presentation.model.home.HomeQuickIconsItem.CafeQuickIcon.Companion implements a {
            private net.daum.android.cafe.v5.presentation.model.home.HomeQuickIconsItem.CafeQuickIcon.Companion() {
                super();
            }

            public net.daum.android.cafe.v5.presentation.model.home.HomeQuickIconsItem.CafeQuickIcon.Companion(s s0) {
                this();
            }

            @Override  // net.daum.android.cafe.v5.presentation.base.a
            public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
                return this.from(((net.daum.android.cafe.v5.domain.model.home.HomeQuickIconsItemModel.CafeQuickIcon)a0));
            }

            public CafeQuickIcon from(net.daum.android.cafe.v5.domain.model.home.HomeQuickIconsItemModel.CafeQuickIcon homeQuickIconsItemModel$CafeQuickIcon0) {
                A.checkNotNullParameter(homeQuickIconsItemModel$CafeQuickIcon0, "model");
                return new CafeQuickIcon(new OcafeImage(homeQuickIconsItemModel$CafeQuickIcon0.getImgUrl()).getSmall(), homeQuickIconsItemModel$CafeQuickIcon0.getGrpName(), homeQuickIconsItemModel$CafeQuickIcon0.getOriginalOrder(), homeQuickIconsItemModel$CafeQuickIcon0.getGrpId(), homeQuickIconsItemModel$CafeQuickIcon0.getGrpName(), homeQuickIconsItemModel$CafeQuickIcon0.getGrpCode());
            }
        }

        public static final int $stable;
        public static final net.daum.android.cafe.v5.presentation.model.home.HomeQuickIconsItem.CafeQuickIcon.Companion Companion;
        private final String grpCode;
        private final String grpId;
        private final String grpName;
        private final String image;
        private final String name;
        private final Integer originalOrder;

        static {
            CafeQuickIcon.Companion = new net.daum.android.cafe.v5.presentation.model.home.HomeQuickIconsItem.CafeQuickIcon.Companion(null);
        }

        public CafeQuickIcon(String s, String s1, Integer integer0, String s2, String s3, String s4) {
            A.checkNotNullParameter(s, "image");
            A.checkNotNullParameter(s1, "name");
            A.checkNotNullParameter(s2, "grpId");
            A.checkNotNullParameter(s3, "grpName");
            A.checkNotNullParameter(s4, "grpCode");
            super();
            this.image = s;
            this.name = s1;
            this.originalOrder = integer0;
            this.grpId = s2;
            this.grpName = s3;
            this.grpCode = s4;
        }

        public final String component1() {
            return this.image;
        }

        public final String component2() {
            return this.name;
        }

        public final Integer component3() {
            return this.originalOrder;
        }

        public final String component4() {
            return this.grpId;
        }

        public final String component5() {
            return this.grpName;
        }

        public final String component6() {
            return this.grpCode;
        }

        public final CafeQuickIcon copy(String s, String s1, Integer integer0, String s2, String s3, String s4) {
            A.checkNotNullParameter(s, "image");
            A.checkNotNullParameter(s1, "name");
            A.checkNotNullParameter(s2, "grpId");
            A.checkNotNullParameter(s3, "grpName");
            A.checkNotNullParameter(s4, "grpCode");
            return new CafeQuickIcon(s, s1, integer0, s2, s3, s4);
        }

        public static CafeQuickIcon copy$default(CafeQuickIcon homeQuickIconsItem$CafeQuickIcon0, String s, String s1, Integer integer0, String s2, String s3, String s4, int v, Object object0) {
            if((v & 1) != 0) {
                s = homeQuickIconsItem$CafeQuickIcon0.image;
            }
            if((v & 2) != 0) {
                s1 = homeQuickIconsItem$CafeQuickIcon0.name;
            }
            if((v & 4) != 0) {
                integer0 = homeQuickIconsItem$CafeQuickIcon0.originalOrder;
            }
            if((v & 8) != 0) {
                s2 = homeQuickIconsItem$CafeQuickIcon0.grpId;
            }
            if((v & 16) != 0) {
                s3 = homeQuickIconsItem$CafeQuickIcon0.grpName;
            }
            if((v & 0x20) != 0) {
                s4 = homeQuickIconsItem$CafeQuickIcon0.grpCode;
            }
            return homeQuickIconsItem$CafeQuickIcon0.copy(s, s1, integer0, s2, s3, s4);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof CafeQuickIcon)) {
                return false;
            }
            if(!A.areEqual(this.image, ((CafeQuickIcon)object0).image)) {
                return false;
            }
            if(!A.areEqual(this.name, ((CafeQuickIcon)object0).name)) {
                return false;
            }
            if(!A.areEqual(this.originalOrder, ((CafeQuickIcon)object0).originalOrder)) {
                return false;
            }
            if(!A.areEqual(this.grpId, ((CafeQuickIcon)object0).grpId)) {
                return false;
            }
            return A.areEqual(this.grpName, ((CafeQuickIcon)object0).grpName) ? A.areEqual(this.grpCode, ((CafeQuickIcon)object0).grpCode) : false;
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

        @Override  // net.daum.android.cafe.v5.presentation.model.home.HomeQuickIconsItem$QuickIcon
        public String getImage() {
            return this.image;
        }

        @Override  // net.daum.android.cafe.v5.presentation.model.home.HomeQuickIconsItem$QuickIcon
        public String getName() {
            return this.name;
        }

        public final Integer getOriginalOrder() {
            return this.originalOrder;
        }

        @Override
        public int hashCode() {
            int v = j0.e(this.image.hashCode() * 0x1F, 0x1F, this.name);
            return this.originalOrder == null ? this.grpCode.hashCode() + j0.e(j0.e(v * 0x1F, 0x1F, this.grpId), 0x1F, this.grpName) : this.grpCode.hashCode() + j0.e(j0.e((v + this.originalOrder.hashCode()) * 0x1F, 0x1F, this.grpId), 0x1F, this.grpName);
        }

        @Override
        public String toString() {
            StringBuilder stringBuilder0 = androidx.compose.ui.contentcapture.a.w("CafeQuickIcon(image=", this.image, ", name=", this.name, ", originalOrder=");
            stringBuilder0.append(this.originalOrder);
            stringBuilder0.append(", grpId=");
            stringBuilder0.append(this.grpId);
            stringBuilder0.append(", grpName=");
            return androidx.compose.ui.contentcapture.a.t(stringBuilder0, this.grpName, ", grpCode=", this.grpCode, ")");
        }
    }

    @Metadata(d1 = {"\u0000\u001C\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016R\u000E\u0010\b\u001A\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\n\u001A\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000B"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeQuickIconsItem$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeQuickIconsItemModel;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeQuickIconsItem;", "<init>", "()V", "from", "model", "MAX_SIZE", "", "CAFE_MAX_SIZE", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class net.daum.android.cafe.v5.presentation.model.home.HomeQuickIconsItem.Companion implements a {
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        public static final class WhenMappings {
            public static final int[] $EnumSwitchMapping$0;

            static {
                int[] arr_v = new int[HomeQuickIconsType.values().length];
                try {
                    arr_v[HomeQuickIconsType.RECOMMEND.ordinal()] = 1;
                }
                catch(NoSuchFieldError unused_ex) {
                }
                try {
                    arr_v[HomeQuickIconsType.JOIN_CAFE.ordinal()] = 2;
                }
                catch(NoSuchFieldError unused_ex) {
                }
                try {
                    arr_v[HomeQuickIconsType.FAVORITE.ordinal()] = 3;
                }
                catch(NoSuchFieldError unused_ex) {
                }
                WhenMappings.$EnumSwitchMapping$0 = arr_v;
            }
        }

        private net.daum.android.cafe.v5.presentation.model.home.HomeQuickIconsItem.Companion() {
            super();
        }

        public net.daum.android.cafe.v5.presentation.model.home.HomeQuickIconsItem.Companion(s s0) {
            this();
        }

        @Override  // net.daum.android.cafe.v5.presentation.base.a
        public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
            return this.from(((HomeQuickIconsItemModel)a0));
        }

        public HomeQuickIconsItem from(HomeQuickIconsItemModel homeQuickIconsItemModel0) {
            Map map0;
            A.checkNotNullParameter(homeQuickIconsItemModel0, "model");
            HomeQuickIconsType homeQuickIconsItem$HomeQuickIconsType0 = HomeQuickIconsType.Companion.from(homeQuickIconsItemModel0.getType());
            Iterable iterable0 = homeQuickIconsItemModel0.getList();
            net.daum.android.cafe.v5.presentation.model.home.HomeQuickIconsItem.QuickIcon.Companion homeQuickIconsItem$QuickIcon$Companion0 = QuickIcon.Companion;
            ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
            for(Object object0: iterable0) {
                arrayList0.add(homeQuickIconsItem$QuickIcon$Companion0.from(((net.daum.android.cafe.v5.domain.model.home.HomeQuickIconsItemModel.QuickIcon)object0)));
            }
            switch(WhenMappings.$EnumSwitchMapping$0[homeQuickIconsItem$HomeQuickIconsType0.ordinal()]) {
                case 1: {
                    HomeQuickIconType homeQuickIconType0 = HomeQuickIconType.CAFE;
                    ArrayList arrayList1 = new ArrayList();
                    for(Object object1: arrayList0) {
                        if(object1 instanceof CafeQuickIcon) {
                            arrayList1.add(object1);
                        }
                    }
                    Pair pair0 = t.to(homeQuickIconType0, arrayList1);
                    HomeQuickIconType homeQuickIconType1 = HomeQuickIconType.TABLE;
                    ArrayList arrayList2 = new ArrayList();
                    for(Object object2: arrayList0) {
                        if(object2 instanceof TableQuickIcon) {
                            arrayList2.add(object2);
                        }
                    }
                    map0 = G0.mapOf(new Pair[]{pair0, t.to(homeQuickIconType1, arrayList2)});
                    break;
                }
                case 2: {
                    List list0 = s0.take(arrayList0, 40);
                    map0 = G0.mapOf(new Pair[]{t.to(HomeQuickIconType.ALL, list0), t.to(HomeQuickIconType.CAFE, h0.emptyList()), t.to(HomeQuickIconType.TABLE, h0.emptyList())});
                    break;
                }
                case 3: {
                    Map map1 = F0.createMapBuilder();
                    List list1 = s0.take(arrayList0, 40);
                    map1.put(HomeQuickIconType.ALL, list1);
                    ArrayList arrayList3 = new ArrayList();
                    for(Object object3: arrayList0) {
                        if(object3 instanceof CafeQuickIcon) {
                            arrayList3.add(object3);
                        }
                    }
                    ArrayList arrayList4 = new ArrayList();
                    for(Object object4: arrayList3) {
                        if(((CafeQuickIcon)object4).getOriginalOrder() != null) {
                            arrayList4.add(object4);
                        }
                    }
                    List list2 = s0.take(s0.sortedWith(arrayList4, new net.daum.android.cafe.v5.presentation.model.home.HomeQuickIconsItem.Companion.from.lambda.4..inlined.sortedBy.1()), 30);
                    map1.put(HomeQuickIconType.CAFE, list2);
                    ArrayList arrayList5 = new ArrayList();
                    for(Object object5: arrayList0) {
                        if(object5 instanceof CafeBoardQuickIcon) {
                            arrayList5.add(object5);
                        }
                    }
                    ArrayList arrayList6 = new ArrayList();
                    for(Object object6: arrayList5) {
                        if(((CafeBoardQuickIcon)object6).getOriginalOrder() != null) {
                            arrayList6.add(object6);
                        }
                    }
                    List list3 = s0.take(s0.sortedWith(arrayList6, new net.daum.android.cafe.v5.presentation.model.home.HomeQuickIconsItem.Companion.from.lambda.4..inlined.sortedBy.2()), 40);
                    if(!list3.isEmpty()) {
                        map1.put(HomeQuickIconType.CAFE_BOARD, list3);
                    }
                    ArrayList arrayList7 = new ArrayList();
                    for(Object object7: arrayList0) {
                        if(object7 instanceof TableQuickIcon) {
                            arrayList7.add(object7);
                        }
                    }
                    List list4 = s0.take(arrayList7, 40);
                    map1.put(HomeQuickIconType.TABLE, list4);
                    map0 = F0.build(map1);
                    break;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
            HomeQuickIconType homeQuickIconType2 = HomeQuickIconType.Companion.from(homeQuickIconsItemModel0.getLastSelectedType());
            Iterator iterator8 = map0.values().iterator();
            if(!iterator8.hasNext()) {
                throw new NoSuchElementException();
            }
            Object object8 = iterator8.next();
            int v = ((List)object8).size();
            while(iterator8.hasNext()) {
                Object object9 = iterator8.next();
                int v1 = ((List)object9).size();
                if(v < v1) {
                    v = v1;
                }
            }
            return new HomeQuickIconsItem(homeQuickIconsItem$HomeQuickIconsType0, homeQuickIconType2, map0, v);

            @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
            public final class net.daum.android.cafe.v5.presentation.model.home.HomeQuickIconsItem.Companion.from.lambda.4..inlined.sortedBy.1 implements Comparator {
                public net.daum.android.cafe.v5.presentation.model.home.HomeQuickIconsItem.Companion.from.lambda.4..inlined.sortedBy.1() {
                    super();
                }

                @Override
                public final int compare(Object object0, Object object1) {
                    return e.compareValues(((CafeQuickIcon)object0).getOriginalOrder(), ((CafeQuickIcon)object1).getOriginalOrder());
                }
            }


            @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
            public final class net.daum.android.cafe.v5.presentation.model.home.HomeQuickIconsItem.Companion.from.lambda.4..inlined.sortedBy.2 implements Comparator {
                public net.daum.android.cafe.v5.presentation.model.home.HomeQuickIconsItem.Companion.from.lambda.4..inlined.sortedBy.2() {
                    super();
                }

                @Override
                public final int compare(Object object0, Object object1) {
                    return e.compareValues(((CafeBoardQuickIcon)object0).getOriginalOrder(), ((CafeBoardQuickIcon)object1).getOriginalOrder());
                }
            }

        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0002\b\u0005\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\n\u001A\u00020\u000B2\b\u0010\f\u001A\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000E\u001A\u00020\u000FHÖ\u0001J\t\u0010\u0010\u001A\u00020\u0005HÖ\u0001R\u0014\u0010\u0004\u001A\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001A\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\u0007¨\u0006\u0011"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeQuickIconsItem$HomeQuickIconUnknownItem;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeQuickIconsItem$QuickIcon;", "<init>", "()V", "image", "", "getImage", "()Ljava/lang/String;", "name", "getName", "equals", "", "other", "", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class HomeQuickIconUnknownItem implements QuickIcon {
        public static final int $stable;
        public static final HomeQuickIconUnknownItem INSTANCE;
        private static final String image;
        private static final String name;

        static {
            HomeQuickIconUnknownItem.INSTANCE = new HomeQuickIconUnknownItem();
            HomeQuickIconUnknownItem.image = "";
            HomeQuickIconUnknownItem.name = "";
        }

        private HomeQuickIconUnknownItem() {
            super();
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof HomeQuickIconUnknownItem;
        }

        @Override  // net.daum.android.cafe.v5.presentation.model.home.HomeQuickIconsItem$QuickIcon
        public String getImage() {
            return HomeQuickIconUnknownItem.image;
        }

        @Override  // net.daum.android.cafe.v5.presentation.model.home.HomeQuickIconsItem$QuickIcon
        public String getName() {
            return HomeQuickIconUnknownItem.name;
        }

        @Override
        public int hashCode() {
            return -1260861558;
        }

        @Override
        public String toString() {
            return "HomeQuickIconUnknownItem";
        }
    }

    // 部分失败：枚举糖化
    // 枚举按原样呈现，而不是糖化为Java 5枚举。
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeQuickIconsItem$HomeQuickIconsType;", "", "<init>", "(Ljava/lang/String;I)V", "RECOMMEND", "JOIN_CAFE", "FAVORITE", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class HomeQuickIconsType extends Enum {
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000E\u0010\u0004\u001A\u00020\u00052\u0006\u0010\u0006\u001A\u00020\u0007¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeQuickIconsItem$HomeQuickIconsType$Companion;", "", "<init>", "()V", "from", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeQuickIconsItem$HomeQuickIconsType;", "value", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        public static final class net.daum.android.cafe.v5.presentation.model.home.HomeQuickIconsItem.HomeQuickIconsType.Companion {
            private net.daum.android.cafe.v5.presentation.model.home.HomeQuickIconsItem.HomeQuickIconsType.Companion() {
                super();
            }

            public net.daum.android.cafe.v5.presentation.model.home.HomeQuickIconsItem.HomeQuickIconsType.Companion(s s0) {
                this();
            }

            public final HomeQuickIconsType from(String s) {
                Object object0;
                A.checkNotNullParameter(s, "value");
                try {
                    String s1 = s.toUpperCase(Locale.ROOT);
                    A.checkNotNullExpressionValue(s1, "toUpperCase(...)");
                    object0 = Result.constructor-impl(HomeQuickIconsType.valueOf(s1));
                }
                catch(Throwable throwable0) {
                    object0 = Result.constructor-impl(r.createFailure(throwable0));
                }
                HomeQuickIconsType homeQuickIconsItem$HomeQuickIconsType0 = HomeQuickIconsType.RECOMMEND;
                if(Result.isFailure-impl(object0)) {
                    object0 = homeQuickIconsItem$HomeQuickIconsType0;
                }
                return (HomeQuickIconsType)object0;
            }
        }

        private static final kotlin.enums.a $ENTRIES;
        private static final HomeQuickIconsType[] $VALUES;
        public static final net.daum.android.cafe.v5.presentation.model.home.HomeQuickIconsItem.HomeQuickIconsType.Companion Companion;
        public static final enum HomeQuickIconsType FAVORITE;
        public static final enum HomeQuickIconsType JOIN_CAFE;
        public static final enum HomeQuickIconsType RECOMMEND;

        private static final HomeQuickIconsType[] $values() [...] // Inlined contents

        static {
            HomeQuickIconsType.RECOMMEND = new HomeQuickIconsType("RECOMMEND", 0);
            HomeQuickIconsType.JOIN_CAFE = new HomeQuickIconsType("JOIN_CAFE", 1);
            HomeQuickIconsType.FAVORITE = new HomeQuickIconsType("FAVORITE", 2);
            HomeQuickIconsType[] arr_homeQuickIconsItem$HomeQuickIconsType = {HomeQuickIconsType.RECOMMEND, HomeQuickIconsType.JOIN_CAFE, HomeQuickIconsType.FAVORITE};
            HomeQuickIconsType.$VALUES = arr_homeQuickIconsItem$HomeQuickIconsType;
            A.checkNotNullParameter(arr_homeQuickIconsItem$HomeQuickIconsType, "entries");
            HomeQuickIconsType.$ENTRIES = new EnumEntriesList(arr_homeQuickIconsItem$HomeQuickIconsType);
            HomeQuickIconsType.Companion = new net.daum.android.cafe.v5.presentation.model.home.HomeQuickIconsItem.HomeQuickIconsType.Companion(null);
        }

        private HomeQuickIconsType(String s, int v) {
            super(s, v);
        }

        public static kotlin.enums.a getEntries() {
            return HomeQuickIconsType.$ENTRIES;
        }

        public static HomeQuickIconsType valueOf(String s) {
            return (HomeQuickIconsType)Enum.valueOf(HomeQuickIconsType.class, s);
        }

        public static HomeQuickIconsType[] values() {
            return (HomeQuickIconsType[])HomeQuickIconsType.$VALUES.clone();
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000 \b2\u00020\u0001:\u0001\bR\u0012\u0010\u0002\u001A\u00020\u0003X¦\u0004¢\u0006\u0006\u001A\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001A\u00020\u0003X¦\u0004¢\u0006\u0006\u001A\u0004\b\u0007\u0010\u0005\u0082\u0001\u0004\t\n\u000B\f¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeQuickIconsItem$QuickIcon;", "", "image", "", "getImage", "()Ljava/lang/String;", "name", "getName", "Companion", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeQuickIconsItem$CafeBoardQuickIcon;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeQuickIconsItem$CafeQuickIcon;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeQuickIconsItem$HomeQuickIconUnknownItem;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeQuickIconsItem$TableQuickIcon;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public interface QuickIcon {
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeQuickIconsItem$QuickIcon$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeQuickIconsItemModel$QuickIcon;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeQuickIconsItem$QuickIcon;", "<init>", "()V", "from", "model", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        public static final class net.daum.android.cafe.v5.presentation.model.home.HomeQuickIconsItem.QuickIcon.Companion implements a {
            static final net.daum.android.cafe.v5.presentation.model.home.HomeQuickIconsItem.QuickIcon.Companion $$INSTANCE;

            static {
                net.daum.android.cafe.v5.presentation.model.home.HomeQuickIconsItem.QuickIcon.Companion.$$INSTANCE = new net.daum.android.cafe.v5.presentation.model.home.HomeQuickIconsItem.QuickIcon.Companion();
            }

            private net.daum.android.cafe.v5.presentation.model.home.HomeQuickIconsItem.QuickIcon.Companion() {
                super();
            }

            @Override  // net.daum.android.cafe.v5.presentation.base.a
            public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
                return this.from(((net.daum.android.cafe.v5.domain.model.home.HomeQuickIconsItemModel.QuickIcon)a0));
            }

            public QuickIcon from(net.daum.android.cafe.v5.domain.model.home.HomeQuickIconsItemModel.QuickIcon homeQuickIconsItemModel$QuickIcon0) {
                A.checkNotNullParameter(homeQuickIconsItemModel$QuickIcon0, "model");
                if(homeQuickIconsItemModel$QuickIcon0 instanceof net.daum.android.cafe.v5.domain.model.home.HomeQuickIconsItemModel.CafeQuickIcon) {
                    return CafeQuickIcon.Companion.from(((net.daum.android.cafe.v5.domain.model.home.HomeQuickIconsItemModel.CafeQuickIcon)homeQuickIconsItemModel$QuickIcon0));
                }
                if(homeQuickIconsItemModel$QuickIcon0 instanceof net.daum.android.cafe.v5.domain.model.home.HomeQuickIconsItemModel.TableQuickIcon) {
                    return TableQuickIcon.Companion.from(((net.daum.android.cafe.v5.domain.model.home.HomeQuickIconsItemModel.TableQuickIcon)homeQuickIconsItemModel$QuickIcon0));
                }
                if(homeQuickIconsItemModel$QuickIcon0 instanceof net.daum.android.cafe.v5.domain.model.home.HomeQuickIconsItemModel.CafeBoardQuickIcon) {
                    return CafeBoardQuickIcon.Companion.from(((net.daum.android.cafe.v5.domain.model.home.HomeQuickIconsItemModel.CafeBoardQuickIcon)homeQuickIconsItemModel$QuickIcon0));
                }
                if(!A.areEqual(homeQuickIconsItemModel$QuickIcon0, UnknownQuickIcon.INSTANCE)) {
                    throw new NoWhenBranchMatchedException();
                }
                return HomeQuickIconUnknownItem.INSTANCE;
            }
        }

        public static final net.daum.android.cafe.v5.presentation.model.home.HomeQuickIconsItem.QuickIcon.Companion Companion;

        static {
            QuickIcon.Companion = net.daum.android.cafe.v5.presentation.model.home.HomeQuickIconsItem.QuickIcon.Companion.$$INSTANCE;
        }

        String getImage();

        String getName();
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u001F\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000E\u001A\u00020\u0003HÆ\u0003J\t\u0010\u000F\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001A\u00020\u0006HÆ\u0003J\'\u0010\u0011\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001A\u00020\u00132\b\u0010\u0014\u001A\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001A\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001A\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001A\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001A\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\nR\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\r¨\u0006\u001A"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeQuickIconsItem$TableQuickIcon;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeQuickIconsItem$QuickIcon;", "image", "", "name", "tableId", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;J)V", "getImage", "()Ljava/lang/String;", "getName", "getTableId", "()J", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class TableQuickIcon implements QuickIcon {
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeQuickIconsItem$TableQuickIcon$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeQuickIconsItemModel$TableQuickIcon;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeQuickIconsItem$TableQuickIcon;", "<init>", "()V", "from", "model", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        public static final class net.daum.android.cafe.v5.presentation.model.home.HomeQuickIconsItem.TableQuickIcon.Companion implements a {
            private net.daum.android.cafe.v5.presentation.model.home.HomeQuickIconsItem.TableQuickIcon.Companion() {
                super();
            }

            public net.daum.android.cafe.v5.presentation.model.home.HomeQuickIconsItem.TableQuickIcon.Companion(s s0) {
                this();
            }

            @Override  // net.daum.android.cafe.v5.presentation.base.a
            public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
                return this.from(((net.daum.android.cafe.v5.domain.model.home.HomeQuickIconsItemModel.TableQuickIcon)a0));
            }

            public TableQuickIcon from(net.daum.android.cafe.v5.domain.model.home.HomeQuickIconsItemModel.TableQuickIcon homeQuickIconsItemModel$TableQuickIcon0) {
                A.checkNotNullParameter(homeQuickIconsItemModel$TableQuickIcon0, "model");
                return new TableQuickIcon(new OcafeImage(homeQuickIconsItemModel$TableQuickIcon0.getImgUrl()).getSmall(), homeQuickIconsItemModel$TableQuickIcon0.getName(), homeQuickIconsItemModel$TableQuickIcon0.getTableId());
            }
        }

        public static final int $stable;
        public static final net.daum.android.cafe.v5.presentation.model.home.HomeQuickIconsItem.TableQuickIcon.Companion Companion;
        private final String image;
        private final String name;
        private final long tableId;

        static {
            TableQuickIcon.Companion = new net.daum.android.cafe.v5.presentation.model.home.HomeQuickIconsItem.TableQuickIcon.Companion(null);
        }

        public TableQuickIcon(String s, String s1, long v) {
            A.checkNotNullParameter(s, "image");
            A.checkNotNullParameter(s1, "name");
            super();
            this.image = s;
            this.name = s1;
            this.tableId = v;
        }

        public final String component1() {
            return this.image;
        }

        public final String component2() {
            return this.name;
        }

        public final long component3() {
            return this.tableId;
        }

        public final TableQuickIcon copy(String s, String s1, long v) {
            A.checkNotNullParameter(s, "image");
            A.checkNotNullParameter(s1, "name");
            return new TableQuickIcon(s, s1, v);
        }

        public static TableQuickIcon copy$default(TableQuickIcon homeQuickIconsItem$TableQuickIcon0, String s, String s1, long v, int v1, Object object0) {
            if((v1 & 1) != 0) {
                s = homeQuickIconsItem$TableQuickIcon0.image;
            }
            if((v1 & 2) != 0) {
                s1 = homeQuickIconsItem$TableQuickIcon0.name;
            }
            if((v1 & 4) != 0) {
                v = homeQuickIconsItem$TableQuickIcon0.tableId;
            }
            return homeQuickIconsItem$TableQuickIcon0.copy(s, s1, v);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof TableQuickIcon)) {
                return false;
            }
            if(!A.areEqual(this.image, ((TableQuickIcon)object0).image)) {
                return false;
            }
            return A.areEqual(this.name, ((TableQuickIcon)object0).name) ? this.tableId == ((TableQuickIcon)object0).tableId : false;
        }

        @Override  // net.daum.android.cafe.v5.presentation.model.home.HomeQuickIconsItem$QuickIcon
        public String getImage() {
            return this.image;
        }

        @Override  // net.daum.android.cafe.v5.presentation.model.home.HomeQuickIconsItem$QuickIcon
        public String getName() {
            return this.name;
        }

        public final long getTableId() {
            return this.tableId;
        }

        @Override
        public int hashCode() {
            return Long.hashCode(this.tableId) + j0.e(this.image.hashCode() * 0x1F, 0x1F, this.name);
        }

        @Override
        public String toString() {
            StringBuilder stringBuilder0 = androidx.compose.ui.contentcapture.a.w("TableQuickIcon(image=", this.image, ", name=", this.name, ", tableId=");
            return B.e.n(this.tableId, ")", stringBuilder0);
        }
    }

    public static final int $stable = 0;
    private static final int CAFE_MAX_SIZE = 30;
    public static final net.daum.android.cafe.v5.presentation.model.home.HomeQuickIconsItem.Companion Companion = null;
    private static final int MAX_SIZE = 40;
    private final HomeQuickIconType lastSelectedType;
    private final Map mapItems;
    private final int maxItemCount;
    private final HomeQuickIconsType type;

    static {
        HomeQuickIconsItem.Companion = new net.daum.android.cafe.v5.presentation.model.home.HomeQuickIconsItem.Companion(null);
        HomeQuickIconsItem.$stable = 8;
    }

    public HomeQuickIconsItem(HomeQuickIconsType homeQuickIconsItem$HomeQuickIconsType0, HomeQuickIconType homeQuickIconType0, Map map0, int v) {
        A.checkNotNullParameter(homeQuickIconsItem$HomeQuickIconsType0, "type");
        A.checkNotNullParameter(homeQuickIconType0, "lastSelectedType");
        A.checkNotNullParameter(map0, "mapItems");
        super();
        this.type = homeQuickIconsItem$HomeQuickIconsType0;
        this.lastSelectedType = homeQuickIconType0;
        this.mapItems = map0;
        this.maxItemCount = v;
    }

    public final HomeQuickIconsType component1() {
        return this.type;
    }

    public final HomeQuickIconType component2() {
        return this.lastSelectedType;
    }

    public final Map component3() {
        return this.mapItems;
    }

    public final int component4() {
        return this.maxItemCount;
    }

    public final HomeQuickIconsItem copy(HomeQuickIconsType homeQuickIconsItem$HomeQuickIconsType0, HomeQuickIconType homeQuickIconType0, Map map0, int v) {
        A.checkNotNullParameter(homeQuickIconsItem$HomeQuickIconsType0, "type");
        A.checkNotNullParameter(homeQuickIconType0, "lastSelectedType");
        A.checkNotNullParameter(map0, "mapItems");
        return new HomeQuickIconsItem(homeQuickIconsItem$HomeQuickIconsType0, homeQuickIconType0, map0, v);
    }

    public static HomeQuickIconsItem copy$default(HomeQuickIconsItem homeQuickIconsItem0, HomeQuickIconsType homeQuickIconsItem$HomeQuickIconsType0, HomeQuickIconType homeQuickIconType0, Map map0, int v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            homeQuickIconsItem$HomeQuickIconsType0 = homeQuickIconsItem0.type;
        }
        if((v1 & 2) != 0) {
            homeQuickIconType0 = homeQuickIconsItem0.lastSelectedType;
        }
        if((v1 & 4) != 0) {
            map0 = homeQuickIconsItem0.mapItems;
        }
        if((v1 & 8) != 0) {
            v = homeQuickIconsItem0.maxItemCount;
        }
        return homeQuickIconsItem0.copy(homeQuickIconsItem$HomeQuickIconsType0, homeQuickIconType0, map0, v);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof HomeQuickIconsItem)) {
            return false;
        }
        if(this.type != ((HomeQuickIconsItem)object0).type) {
            return false;
        }
        if(this.lastSelectedType != ((HomeQuickIconsItem)object0).lastSelectedType) {
            return false;
        }
        return A.areEqual(this.mapItems, ((HomeQuickIconsItem)object0).mapItems) ? this.maxItemCount == ((HomeQuickIconsItem)object0).maxItemCount : false;
    }

    @Override  // net.daum.android.cafe.v5.presentation.model.home.HomeItem
    public String getContentType() {
        return super.getContentType();
    }

    public final HomeQuickIconType getLastSelectedType() {
        return this.lastSelectedType;
    }

    public final Map getMapItems() {
        return this.mapItems;
    }

    public final int getMaxItemCount() {
        return this.maxItemCount;
    }

    public final HomeQuickIconsType getType() {
        return this.type;
    }

    @Override  // net.daum.android.cafe.v5.presentation.model.home.HomeItem
    public boolean hasBottomSpace() {
        return super.hasBottomSpace();
    }

    @Override
    public int hashCode() {
        return this.maxItemCount + (this.mapItems.hashCode() + (this.lastSelectedType.hashCode() + this.type.hashCode() * 0x1F) * 0x1F) * 0x1F;
    }

    public final List recommendItems(int v) {
        List list0 = f0.createListBuilder();
        List list1 = (List)this.mapItems.get(HomeQuickIconType.CAFE);
        if(list1 != null) {
            List list2 = s0.take(list1, v);
            if(list2 != null) {
                list0.addAll(list2);
            }
        }
        List list3 = (List)this.mapItems.get(HomeQuickIconType.TABLE);
        if(list3 != null) {
            List list4 = s0.take(list3, v);
            if(list4 != null) {
                list0.addAll(list4);
            }
        }
        return f0.build(list0);
    }

    @Override
    public String toString() {
        return "HomeQuickIconsItem(type=" + this.type + ", lastSelectedType=" + this.lastSelectedType + ", mapItems=" + this.mapItems + ", maxItemCount=" + this.maxItemCount + ")";
    }
}

