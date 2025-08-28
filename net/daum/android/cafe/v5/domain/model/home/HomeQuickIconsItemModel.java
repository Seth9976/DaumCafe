package net.daum.android.cafe.v5.domain.model.home;

import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import com.google.common.base.z;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.widget.errorlayout.d;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001:\u0005\u001A\u001B\u001C\u001D\u001EB%\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\f\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000F\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001A\u00020\u0003HÆ\u0003J\u000F\u0010\u0011\u001A\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J-\u0010\u0012\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\u000E\b\u0002\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0013\u001A\u00020\u00142\b\u0010\u0015\u001A\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001A\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000BR\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\u000BR\u0017\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u000E¨\u0006\u001F"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/home/HomeQuickIconsItemModel;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeHeaderItemModel;", "type", "", "lastSelectedType", "list", "", "Lnet/daum/android/cafe/v5/domain/model/home/HomeQuickIconsItemModel$QuickIcon;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getType", "()Ljava/lang/String;", "getLastSelectedType", "getList", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "QuickIcon", "CafeQuickIcon", "TableQuickIcon", "CafeBoardQuickIcon", "UnknownQuickIcon", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class HomeQuickIconsItemModel implements HomeHeaderItemModel {
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0018\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0003\u0012\u0006\u0010\u0007\u001A\u00020\u0003\u0012\u0006\u0010\b\u001A\u00020\u0003\u0012\u0006\u0010\t\u001A\u00020\u0003\u0012\b\u0010\n\u001A\u0004\u0018\u00010\u000B\u00A2\u0006\u0004\b\f\u0010\rJ\t\u0010\u0019\u001A\u00020\u0003H\u00C6\u0003J\t\u0010\u001A\u001A\u00020\u0003H\u00C6\u0003J\t\u0010\u001B\u001A\u00020\u0003H\u00C6\u0003J\t\u0010\u001C\u001A\u00020\u0003H\u00C6\u0003J\t\u0010\u001D\u001A\u00020\u0003H\u00C6\u0003J\t\u0010\u001E\u001A\u00020\u0003H\u00C6\u0003J\t\u0010\u001F\u001A\u00020\u0003H\u00C6\u0003J\u0010\u0010 \u001A\u0004\u0018\u00010\u000BH\u00C6\u0003\u00A2\u0006\u0002\u0010\u0017J`\u0010!\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u00032\b\b\u0002\u0010\u0006\u001A\u00020\u00032\b\b\u0002\u0010\u0007\u001A\u00020\u00032\b\b\u0002\u0010\b\u001A\u00020\u00032\b\b\u0002\u0010\t\u001A\u00020\u00032\n\b\u0002\u0010\n\u001A\u0004\u0018\u00010\u000BH\u00C6\u0001\u00A2\u0006\u0002\u0010\"J\u0013\u0010#\u001A\u00020$2\b\u0010%\u001A\u0004\u0018\u00010&H\u00D6\u0003J\t\u0010\'\u001A\u00020\u000BH\u00D6\u0001J\t\u0010(\u001A\u00020\u0003H\u00D6\u0001R\u0011\u0010\u0002\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000FR\u0011\u0010\u0004\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u000FR\u0011\u0010\u0005\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u000FR\u0011\u0010\u0006\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u000FR\u0011\u0010\u0007\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u000FR\u0011\u0010\b\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u000FR\u0011\u0010\t\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u000FR\u0015\u0010\n\u001A\u0004\u0018\u00010\u000B\u00A2\u0006\n\n\u0002\u0010\u0018\u001A\u0004\b\u0016\u0010\u0017\u00A8\u0006)"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/home/HomeQuickIconsItemModel$CafeBoardQuickIcon;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeQuickIconsItemModel$QuickIcon;", "grpId", "", "grpName", "grpCode", "fldId", "fldName", "fldType", "imgUrl", "originalOrder", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "getGrpId", "()Ljava/lang/String;", "getGrpName", "getGrpCode", "getFldId", "getFldName", "getFldType", "getImgUrl", "getOriginalOrder", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lnet/daum/android/cafe/v5/domain/model/home/HomeQuickIconsItemModel$CafeBoardQuickIcon;", "equals", "", "other", "", "hashCode", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class CafeBoardQuickIcon implements QuickIcon {
        public static final int $stable;
        private final String fldId;
        private final String fldName;
        private final String fldType;
        private final String grpCode;
        private final String grpId;
        private final String grpName;
        private final String imgUrl;
        private final Integer originalOrder;

        public CafeBoardQuickIcon(String s, String s1, String s2, String s3, String s4, String s5, String s6, Integer integer0) {
            A.checkNotNullParameter(s, "grpId");
            A.checkNotNullParameter(s1, "grpName");
            A.checkNotNullParameter(s2, "grpCode");
            A.checkNotNullParameter(s3, "fldId");
            A.checkNotNullParameter(s4, "fldName");
            A.checkNotNullParameter(s5, "fldType");
            A.checkNotNullParameter(s6, "imgUrl");
            super();
            this.grpId = s;
            this.grpName = s1;
            this.grpCode = s2;
            this.fldId = s3;
            this.fldName = s4;
            this.fldType = s5;
            this.imgUrl = s6;
            this.originalOrder = integer0;
        }

        public final String component1() {
            return this.grpId;
        }

        public final String component2() {
            return this.grpName;
        }

        public final String component3() {
            return this.grpCode;
        }

        public final String component4() {
            return this.fldId;
        }

        public final String component5() {
            return this.fldName;
        }

        public final String component6() {
            return this.fldType;
        }

        public final String component7() {
            return this.imgUrl;
        }

        public final Integer component8() {
            return this.originalOrder;
        }

        public final CafeBoardQuickIcon copy(String s, String s1, String s2, String s3, String s4, String s5, String s6, Integer integer0) {
            A.checkNotNullParameter(s, "grpId");
            A.checkNotNullParameter(s1, "grpName");
            A.checkNotNullParameter(s2, "grpCode");
            A.checkNotNullParameter(s3, "fldId");
            A.checkNotNullParameter(s4, "fldName");
            A.checkNotNullParameter(s5, "fldType");
            A.checkNotNullParameter(s6, "imgUrl");
            return new CafeBoardQuickIcon(s, s1, s2, s3, s4, s5, s6, integer0);
        }

        public static CafeBoardQuickIcon copy$default(CafeBoardQuickIcon homeQuickIconsItemModel$CafeBoardQuickIcon0, String s, String s1, String s2, String s3, String s4, String s5, String s6, Integer integer0, int v, Object object0) {
            String s7 = (v & 1) == 0 ? s : homeQuickIconsItemModel$CafeBoardQuickIcon0.grpId;
            String s8 = (v & 2) == 0 ? s1 : homeQuickIconsItemModel$CafeBoardQuickIcon0.grpName;
            String s9 = (v & 4) == 0 ? s2 : homeQuickIconsItemModel$CafeBoardQuickIcon0.grpCode;
            String s10 = (v & 8) == 0 ? s3 : homeQuickIconsItemModel$CafeBoardQuickIcon0.fldId;
            String s11 = (v & 16) == 0 ? s4 : homeQuickIconsItemModel$CafeBoardQuickIcon0.fldName;
            String s12 = (v & 0x20) == 0 ? s5 : homeQuickIconsItemModel$CafeBoardQuickIcon0.fldType;
            String s13 = (v & 0x40) == 0 ? s6 : homeQuickIconsItemModel$CafeBoardQuickIcon0.imgUrl;
            return (v & 0x80) == 0 ? homeQuickIconsItemModel$CafeBoardQuickIcon0.copy(s7, s8, s9, s10, s11, s12, s13, integer0) : homeQuickIconsItemModel$CafeBoardQuickIcon0.copy(s7, s8, s9, s10, s11, s12, s13, homeQuickIconsItemModel$CafeBoardQuickIcon0.originalOrder);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof CafeBoardQuickIcon)) {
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
            if(!A.areEqual(this.fldType, ((CafeBoardQuickIcon)object0).fldType)) {
                return false;
            }
            return A.areEqual(this.imgUrl, ((CafeBoardQuickIcon)object0).imgUrl) ? A.areEqual(this.originalOrder, ((CafeBoardQuickIcon)object0).originalOrder) : false;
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

        public final String getImgUrl() {
            return this.imgUrl;
        }

        public final Integer getOriginalOrder() {
            return this.originalOrder;
        }

        @Override
        public int hashCode() {
            int v = j0.e(j0.e(j0.e(j0.e(j0.e(j0.e(this.grpId.hashCode() * 0x1F, 0x1F, this.grpName), 0x1F, this.grpCode), 0x1F, this.fldId), 0x1F, this.fldName), 0x1F, this.fldType), 0x1F, this.imgUrl);
            return this.originalOrder == null ? v : v + this.originalOrder.hashCode();
        }

        @Override
        public String toString() {
            StringBuilder stringBuilder0 = a.w("CafeBoardQuickIcon(grpId=", this.grpId, ", grpName=", this.grpName, ", grpCode=");
            z.z(stringBuilder0, this.grpCode, ", fldId=", this.fldId, ", fldName=");
            z.z(stringBuilder0, this.fldName, ", fldType=", this.fldType, ", imgUrl=");
            stringBuilder0.append(this.imgUrl);
            stringBuilder0.append(", originalOrder=");
            stringBuilder0.append(this.originalOrder);
            stringBuilder0.append(")");
            return stringBuilder0.toString();
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0003\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0013\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001A\u00020\u0003HÆ\u0003J\u0010\u0010\u0017\u001A\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0011JB\u0010\u0018\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u00032\b\b\u0002\u0010\u0006\u001A\u00020\u00032\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u0019J\u0013\u0010\u001A\u001A\u00020\u001B2\b\u0010\u001C\u001A\u0004\u0018\u00010\u001DHÖ\u0003J\t\u0010\u001E\u001A\u00020\bHÖ\u0001J\t\u0010\u001F\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\fR\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\fR\u0011\u0010\u0006\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\fR\u0015\u0010\u0007\u001A\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0012\u001A\u0004\b\u0010\u0010\u0011¨\u0006 "}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/home/HomeQuickIconsItemModel$CafeQuickIcon;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeQuickIconsItemModel$QuickIcon;", "grpId", "", "grpName", "grpCode", "imgUrl", "originalOrder", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "getGrpId", "()Ljava/lang/String;", "getGrpName", "getGrpCode", "getImgUrl", "getOriginalOrder", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lnet/daum/android/cafe/v5/domain/model/home/HomeQuickIconsItemModel$CafeQuickIcon;", "equals", "", "other", "", "hashCode", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class CafeQuickIcon implements QuickIcon {
        public static final int $stable;
        private final String grpCode;
        private final String grpId;
        private final String grpName;
        private final String imgUrl;
        private final Integer originalOrder;

        public CafeQuickIcon(String s, String s1, String s2, String s3, Integer integer0) {
            A.checkNotNullParameter(s, "grpId");
            A.checkNotNullParameter(s1, "grpName");
            A.checkNotNullParameter(s2, "grpCode");
            A.checkNotNullParameter(s3, "imgUrl");
            super();
            this.grpId = s;
            this.grpName = s1;
            this.grpCode = s2;
            this.imgUrl = s3;
            this.originalOrder = integer0;
        }

        public final String component1() {
            return this.grpId;
        }

        public final String component2() {
            return this.grpName;
        }

        public final String component3() {
            return this.grpCode;
        }

        public final String component4() {
            return this.imgUrl;
        }

        public final Integer component5() {
            return this.originalOrder;
        }

        public final CafeQuickIcon copy(String s, String s1, String s2, String s3, Integer integer0) {
            A.checkNotNullParameter(s, "grpId");
            A.checkNotNullParameter(s1, "grpName");
            A.checkNotNullParameter(s2, "grpCode");
            A.checkNotNullParameter(s3, "imgUrl");
            return new CafeQuickIcon(s, s1, s2, s3, integer0);
        }

        public static CafeQuickIcon copy$default(CafeQuickIcon homeQuickIconsItemModel$CafeQuickIcon0, String s, String s1, String s2, String s3, Integer integer0, int v, Object object0) {
            if((v & 1) != 0) {
                s = homeQuickIconsItemModel$CafeQuickIcon0.grpId;
            }
            if((v & 2) != 0) {
                s1 = homeQuickIconsItemModel$CafeQuickIcon0.grpName;
            }
            if((v & 4) != 0) {
                s2 = homeQuickIconsItemModel$CafeQuickIcon0.grpCode;
            }
            if((v & 8) != 0) {
                s3 = homeQuickIconsItemModel$CafeQuickIcon0.imgUrl;
            }
            if((v & 16) != 0) {
                integer0 = homeQuickIconsItemModel$CafeQuickIcon0.originalOrder;
            }
            return homeQuickIconsItemModel$CafeQuickIcon0.copy(s, s1, s2, s3, integer0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof CafeQuickIcon)) {
                return false;
            }
            if(!A.areEqual(this.grpId, ((CafeQuickIcon)object0).grpId)) {
                return false;
            }
            if(!A.areEqual(this.grpName, ((CafeQuickIcon)object0).grpName)) {
                return false;
            }
            if(!A.areEqual(this.grpCode, ((CafeQuickIcon)object0).grpCode)) {
                return false;
            }
            return A.areEqual(this.imgUrl, ((CafeQuickIcon)object0).imgUrl) ? A.areEqual(this.originalOrder, ((CafeQuickIcon)object0).originalOrder) : false;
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

        public final String getImgUrl() {
            return this.imgUrl;
        }

        public final Integer getOriginalOrder() {
            return this.originalOrder;
        }

        @Override
        public int hashCode() {
            int v = j0.e(j0.e(j0.e(this.grpId.hashCode() * 0x1F, 0x1F, this.grpName), 0x1F, this.grpCode), 0x1F, this.imgUrl);
            return this.originalOrder == null ? v : v + this.originalOrder.hashCode();
        }

        @Override
        public String toString() {
            StringBuilder stringBuilder0 = a.w("CafeQuickIcon(grpId=", this.grpId, ", grpName=", this.grpName, ", grpCode=");
            z.z(stringBuilder0, this.grpCode, ", imgUrl=", this.imgUrl, ", originalOrder=");
            stringBuilder0.append(this.originalOrder);
            stringBuilder0.append(")");
            return stringBuilder0.toString();
        }
    }

    @Metadata(d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001\u0082\u0001\u0004\u0002\u0003\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/home/HomeQuickIconsItemModel$QuickIcon;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeQuickIconsItemModel$CafeBoardQuickIcon;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeQuickIconsItemModel$CafeQuickIcon;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeQuickIconsItemModel$TableQuickIcon;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeQuickIconsItemModel$UnknownQuickIcon;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public interface QuickIcon extends net.daum.android.cafe.v5.domain.base.a {
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0002\b\r\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001F\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000E\u001A\u00020\u0003HÆ\u0003J\t\u0010\u000F\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001A\u00020\u0005HÆ\u0003J\'\u0010\u0011\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001A\u00020\u00132\b\u0010\u0014\u001A\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001A\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001A\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\fR\u0011\u0010\u0006\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\f¨\u0006\u0019"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/home/HomeQuickIconsItemModel$TableQuickIcon;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeQuickIconsItemModel$QuickIcon;", "tableId", "", "name", "", "imgUrl", "<init>", "(JLjava/lang/String;Ljava/lang/String;)V", "getTableId", "()J", "getName", "()Ljava/lang/String;", "getImgUrl", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class TableQuickIcon implements QuickIcon {
        public static final int $stable;
        private final String imgUrl;
        private final String name;
        private final long tableId;

        public TableQuickIcon(long v, String s, String s1) {
            A.checkNotNullParameter(s, "name");
            A.checkNotNullParameter(s1, "imgUrl");
            super();
            this.tableId = v;
            this.name = s;
            this.imgUrl = s1;
        }

        public final long component1() {
            return this.tableId;
        }

        public final String component2() {
            return this.name;
        }

        public final String component3() {
            return this.imgUrl;
        }

        public final TableQuickIcon copy(long v, String s, String s1) {
            A.checkNotNullParameter(s, "name");
            A.checkNotNullParameter(s1, "imgUrl");
            return new TableQuickIcon(v, s, s1);
        }

        public static TableQuickIcon copy$default(TableQuickIcon homeQuickIconsItemModel$TableQuickIcon0, long v, String s, String s1, int v1, Object object0) {
            if((v1 & 1) != 0) {
                v = homeQuickIconsItemModel$TableQuickIcon0.tableId;
            }
            if((v1 & 2) != 0) {
                s = homeQuickIconsItemModel$TableQuickIcon0.name;
            }
            if((v1 & 4) != 0) {
                s1 = homeQuickIconsItemModel$TableQuickIcon0.imgUrl;
            }
            return homeQuickIconsItemModel$TableQuickIcon0.copy(v, s, s1);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof TableQuickIcon)) {
                return false;
            }
            if(this.tableId != ((TableQuickIcon)object0).tableId) {
                return false;
            }
            return A.areEqual(this.name, ((TableQuickIcon)object0).name) ? A.areEqual(this.imgUrl, ((TableQuickIcon)object0).imgUrl) : false;
        }

        public final String getImgUrl() {
            return this.imgUrl;
        }

        public final String getName() {
            return this.name;
        }

        public final long getTableId() {
            return this.tableId;
        }

        @Override
        public int hashCode() {
            return this.imgUrl.hashCode() + j0.e(Long.hashCode(this.tableId) * 0x1F, 0x1F, this.name);
        }

        @Override
        public String toString() {
            return a.s(z.n("TableQuickIcon(tableId=", this.tableId, ", name=", this.name), ", imgUrl=", this.imgUrl, ")");
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001A\u00020\tHÖ\u0001J\t\u0010\n\u001A\u00020\u000BHÖ\u0001¨\u0006\f"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/home/HomeQuickIconsItemModel$UnknownQuickIcon;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeQuickIconsItemModel$QuickIcon;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class UnknownQuickIcon implements QuickIcon {
        public static final int $stable;
        public static final UnknownQuickIcon INSTANCE;

        static {
            UnknownQuickIcon.INSTANCE = new UnknownQuickIcon();
        }

        private UnknownQuickIcon() {
            super();
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof UnknownQuickIcon;
        }

        @Override
        public int hashCode() {
            return -1016616379;
        }

        @Override
        public String toString() {
            return "UnknownQuickIcon";
        }
    }

    public static final int $stable = 8;
    private final String lastSelectedType;
    private final List list;
    private final String type;

    public HomeQuickIconsItemModel(String s, String s1, List list0) {
        A.checkNotNullParameter(s, "type");
        A.checkNotNullParameter(s1, "lastSelectedType");
        A.checkNotNullParameter(list0, "list");
        super();
        this.type = s;
        this.lastSelectedType = s1;
        this.list = list0;
    }

    public final String component1() {
        return this.type;
    }

    public final String component2() {
        return this.lastSelectedType;
    }

    public final List component3() {
        return this.list;
    }

    public final HomeQuickIconsItemModel copy(String s, String s1, List list0) {
        A.checkNotNullParameter(s, "type");
        A.checkNotNullParameter(s1, "lastSelectedType");
        A.checkNotNullParameter(list0, "list");
        return new HomeQuickIconsItemModel(s, s1, list0);
    }

    public static HomeQuickIconsItemModel copy$default(HomeQuickIconsItemModel homeQuickIconsItemModel0, String s, String s1, List list0, int v, Object object0) {
        if((v & 1) != 0) {
            s = homeQuickIconsItemModel0.type;
        }
        if((v & 2) != 0) {
            s1 = homeQuickIconsItemModel0.lastSelectedType;
        }
        if((v & 4) != 0) {
            list0 = homeQuickIconsItemModel0.list;
        }
        return homeQuickIconsItemModel0.copy(s, s1, list0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof HomeQuickIconsItemModel)) {
            return false;
        }
        if(!A.areEqual(this.type, ((HomeQuickIconsItemModel)object0).type)) {
            return false;
        }
        return A.areEqual(this.lastSelectedType, ((HomeQuickIconsItemModel)object0).lastSelectedType) ? A.areEqual(this.list, ((HomeQuickIconsItemModel)object0).list) : false;
    }

    public final String getLastSelectedType() {
        return this.lastSelectedType;
    }

    public final List getList() {
        return this.list;
    }

    public final String getType() {
        return this.type;
    }

    @Override
    public int hashCode() {
        return this.list.hashCode() + j0.e(this.type.hashCode() * 0x1F, 0x1F, this.lastSelectedType);
    }

    @Override
    public String toString() {
        return d.d(a.w("HomeQuickIconsItemModel(type=", this.type, ", lastSelectedType=", this.lastSelectedType, ", list="), this.list, ")");
    }
}

