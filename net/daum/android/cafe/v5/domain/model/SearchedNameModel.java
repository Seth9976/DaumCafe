package net.daum.android.cafe.v5.domain.model;

import androidx.compose.animation.j0;
import com.google.common.base.z;
import java.time.OffsetDateTime;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/SearchedNameModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "<init>", "()V", "TableName", "CafeName", "Lnet/daum/android/cafe/v5/domain/model/SearchedNameModel$CafeName;", "Lnet/daum/android/cafe/v5/domain/model/SearchedNameModel$TableName;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public abstract class SearchedNameModel implements a {
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b)\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B\u0085\u0001\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\u0006\u0010\b\u001A\u00020\u0007\u0012\u0006\u0010\t\u001A\u00020\u0003\u0012\u0006\u0010\n\u001A\u00020\u0003\u0012\u0006\u0010\u000B\u001A\u00020\u0003\u0012\b\u0010\f\u001A\u0004\u0018\u00010\r\u0012\b\u0010\u000E\u001A\u0004\u0018\u00010\u000F\u0012\b\u0010\u0010\u001A\u0004\u0018\u00010\u0011\u0012\u0006\u0010\u0012\u001A\u00020\u0013\u0012\u0006\u0010\u0014\u001A\u00020\u0015\u0012\u0006\u0010\u0016\u001A\u00020\u0015\u0012\u0006\u0010\u0017\u001A\u00020\u0015\u00A2\u0006\u0004\b\u0018\u0010\u0019J\t\u0010-\u001A\u00020\u0003H\u00C6\u0003J\t\u0010.\u001A\u00020\u0003H\u00C6\u0003J\t\u0010/\u001A\u00020\u0003H\u00C6\u0003J\t\u00100\u001A\u00020\u0007H\u00C6\u0003J\t\u00101\u001A\u00020\u0007H\u00C6\u0003J\t\u00102\u001A\u00020\u0003H\u00C6\u0003J\t\u00103\u001A\u00020\u0003H\u00C6\u0003J\t\u00104\u001A\u00020\u0003H\u00C6\u0003J\u000B\u00105\u001A\u0004\u0018\u00010\rH\u00C6\u0003J\u000B\u00106\u001A\u0004\u0018\u00010\u000FH\u00C6\u0003J\u000B\u00107\u001A\u0004\u0018\u00010\u0011H\u00C6\u0003J\t\u00108\u001A\u00020\u0013H\u00C6\u0003J\t\u00109\u001A\u00020\u0015H\u00C6\u0003J\t\u0010:\u001A\u00020\u0015H\u00C6\u0003J\t\u0010;\u001A\u00020\u0015H\u00C6\u0003J\u00A5\u0001\u0010<\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u00032\b\b\u0002\u0010\u0006\u001A\u00020\u00072\b\b\u0002\u0010\b\u001A\u00020\u00072\b\b\u0002\u0010\t\u001A\u00020\u00032\b\b\u0002\u0010\n\u001A\u00020\u00032\b\b\u0002\u0010\u000B\u001A\u00020\u00032\n\b\u0002\u0010\f\u001A\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000E\u001A\u0004\u0018\u00010\u000F2\n\b\u0002\u0010\u0010\u001A\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0012\u001A\u00020\u00132\b\b\u0002\u0010\u0014\u001A\u00020\u00152\b\b\u0002\u0010\u0016\u001A\u00020\u00152\b\b\u0002\u0010\u0017\u001A\u00020\u0015H\u00C6\u0001J\u0013\u0010=\u001A\u00020\u00152\b\u0010>\u001A\u0004\u0018\u00010?H\u00D6\u0003J\t\u0010@\u001A\u00020\u0007H\u00D6\u0001J\t\u0010A\u001A\u00020\u0003H\u00D6\u0001R\u0011\u0010\u0002\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001A\u0010\u001BR\u0011\u0010\u0004\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001C\u0010\u001BR\u0011\u0010\u0005\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001D\u0010\u001BR\u0011\u0010\u0006\u001A\u00020\u0007\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001E\u0010\u001FR\u0011\u0010\b\u001A\u00020\u0007\u00A2\u0006\b\n\u0000\u001A\u0004\b \u0010\u001FR\u0011\u0010\t\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b!\u0010\u001BR\u0011\u0010\n\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\"\u0010\u001BR\u0011\u0010\u000B\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b#\u0010\u001BR\u0013\u0010\f\u001A\u0004\u0018\u00010\r\u00A2\u0006\b\n\u0000\u001A\u0004\b$\u0010%R\u0013\u0010\u000E\u001A\u0004\u0018\u00010\u000F\u00A2\u0006\b\n\u0000\u001A\u0004\b&\u0010\'R\u0013\u0010\u0010\u001A\u0004\u0018\u00010\u0011\u00A2\u0006\b\n\u0000\u001A\u0004\b(\u0010)R\u0011\u0010\u0012\u001A\u00020\u0013\u00A2\u0006\b\n\u0000\u001A\u0004\b*\u0010+R\u0011\u0010\u0014\u001A\u00020\u0015\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010,R\u0011\u0010\u0016\u001A\u00020\u0015\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010,R\u0011\u0010\u0017\u001A\u00020\u0015\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0017\u0010,\u00A8\u0006B"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/SearchedNameModel$CafeName;", "Lnet/daum/android/cafe/v5/domain/model/SearchedNameModel;", "grpId", "", "grpName", "grpCode", "ranking", "", "memberCount", "grpDesc", "regDate", "profileImage", "fanCafeSupport", "Lnet/daum/android/cafe/v5/domain/model/FanCafeSupportModel;", "popularCafeSupport", "Lnet/daum/android/cafe/v5/domain/model/PopularCafeSupportModel;", "gameCafeSupport", "Lnet/daum/android/cafe/v5/domain/model/GameCafeSupportModel;", "type", "Lnet/daum/android/cafe/v5/domain/model/SearchResultTypeModel;", "isFanCafe", "", "isGameCafe", "isPopularCafe", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/v5/domain/model/FanCafeSupportModel;Lnet/daum/android/cafe/v5/domain/model/PopularCafeSupportModel;Lnet/daum/android/cafe/v5/domain/model/GameCafeSupportModel;Lnet/daum/android/cafe/v5/domain/model/SearchResultTypeModel;ZZZ)V", "getGrpId", "()Ljava/lang/String;", "getGrpName", "getGrpCode", "getRanking", "()I", "getMemberCount", "getGrpDesc", "getRegDate", "getProfileImage", "getFanCafeSupport", "()Lnet/daum/android/cafe/v5/domain/model/FanCafeSupportModel;", "getPopularCafeSupport", "()Lnet/daum/android/cafe/v5/domain/model/PopularCafeSupportModel;", "getGameCafeSupport", "()Lnet/daum/android/cafe/v5/domain/model/GameCafeSupportModel;", "getType", "()Lnet/daum/android/cafe/v5/domain/model/SearchResultTypeModel;", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "equals", "other", "", "hashCode", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class CafeName extends SearchedNameModel {
        public static final int $stable;
        private final FanCafeSupportModel fanCafeSupport;
        private final GameCafeSupportModel gameCafeSupport;
        private final String grpCode;
        private final String grpDesc;
        private final String grpId;
        private final String grpName;
        private final boolean isFanCafe;
        private final boolean isGameCafe;
        private final boolean isPopularCafe;
        private final int memberCount;
        private final PopularCafeSupportModel popularCafeSupport;
        private final String profileImage;
        private final int ranking;
        private final String regDate;
        private final SearchResultTypeModel type;

        public CafeName(String s, String s1, String s2, int v, int v1, String s3, String s4, String s5, FanCafeSupportModel fanCafeSupportModel0, PopularCafeSupportModel popularCafeSupportModel0, GameCafeSupportModel gameCafeSupportModel0, SearchResultTypeModel searchResultTypeModel0, boolean z, boolean z1, boolean z2) {
            A.checkNotNullParameter(s, "grpId");
            A.checkNotNullParameter(s1, "grpName");
            A.checkNotNullParameter(s2, "grpCode");
            A.checkNotNullParameter(s3, "grpDesc");
            A.checkNotNullParameter(s4, "regDate");
            A.checkNotNullParameter(s5, "profileImage");
            A.checkNotNullParameter(searchResultTypeModel0, "type");
            super(null);
            this.grpId = s;
            this.grpName = s1;
            this.grpCode = s2;
            this.ranking = v;
            this.memberCount = v1;
            this.grpDesc = s3;
            this.regDate = s4;
            this.profileImage = s5;
            this.fanCafeSupport = fanCafeSupportModel0;
            this.popularCafeSupport = popularCafeSupportModel0;
            this.gameCafeSupport = gameCafeSupportModel0;
            this.type = searchResultTypeModel0;
            this.isFanCafe = z;
            this.isGameCafe = z1;
            this.isPopularCafe = z2;
        }

        public final String component1() {
            return this.grpId;
        }

        public final PopularCafeSupportModel component10() {
            return this.popularCafeSupport;
        }

        public final GameCafeSupportModel component11() {
            return this.gameCafeSupport;
        }

        public final SearchResultTypeModel component12() {
            return this.type;
        }

        public final boolean component13() {
            return this.isFanCafe;
        }

        public final boolean component14() {
            return this.isGameCafe;
        }

        public final boolean component15() {
            return this.isPopularCafe;
        }

        public final String component2() {
            return this.grpName;
        }

        public final String component3() {
            return this.grpCode;
        }

        public final int component4() {
            return this.ranking;
        }

        public final int component5() {
            return this.memberCount;
        }

        public final String component6() {
            return this.grpDesc;
        }

        public final String component7() {
            return this.regDate;
        }

        public final String component8() {
            return this.profileImage;
        }

        public final FanCafeSupportModel component9() {
            return this.fanCafeSupport;
        }

        public final CafeName copy(String s, String s1, String s2, int v, int v1, String s3, String s4, String s5, FanCafeSupportModel fanCafeSupportModel0, PopularCafeSupportModel popularCafeSupportModel0, GameCafeSupportModel gameCafeSupportModel0, SearchResultTypeModel searchResultTypeModel0, boolean z, boolean z1, boolean z2) {
            A.checkNotNullParameter(s, "grpId");
            A.checkNotNullParameter(s1, "grpName");
            A.checkNotNullParameter(s2, "grpCode");
            A.checkNotNullParameter(s3, "grpDesc");
            A.checkNotNullParameter(s4, "regDate");
            A.checkNotNullParameter(s5, "profileImage");
            A.checkNotNullParameter(searchResultTypeModel0, "type");
            return new CafeName(s, s1, s2, v, v1, s3, s4, s5, fanCafeSupportModel0, popularCafeSupportModel0, gameCafeSupportModel0, searchResultTypeModel0, z, z1, z2);
        }

        public static CafeName copy$default(CafeName searchedNameModel$CafeName0, String s, String s1, String s2, int v, int v1, String s3, String s4, String s5, FanCafeSupportModel fanCafeSupportModel0, PopularCafeSupportModel popularCafeSupportModel0, GameCafeSupportModel gameCafeSupportModel0, SearchResultTypeModel searchResultTypeModel0, boolean z, boolean z1, boolean z2, int v2, Object object0) {
            String s6 = (v2 & 1) == 0 ? s : searchedNameModel$CafeName0.grpId;
            String s7 = (v2 & 2) == 0 ? s1 : searchedNameModel$CafeName0.grpName;
            String s8 = (v2 & 4) == 0 ? s2 : searchedNameModel$CafeName0.grpCode;
            int v3 = (v2 & 8) == 0 ? v : searchedNameModel$CafeName0.ranking;
            int v4 = (v2 & 16) == 0 ? v1 : searchedNameModel$CafeName0.memberCount;
            String s9 = (v2 & 0x20) == 0 ? s3 : searchedNameModel$CafeName0.grpDesc;
            String s10 = (v2 & 0x40) == 0 ? s4 : searchedNameModel$CafeName0.regDate;
            String s11 = (v2 & 0x80) == 0 ? s5 : searchedNameModel$CafeName0.profileImage;
            FanCafeSupportModel fanCafeSupportModel1 = (v2 & 0x100) == 0 ? fanCafeSupportModel0 : searchedNameModel$CafeName0.fanCafeSupport;
            PopularCafeSupportModel popularCafeSupportModel1 = (v2 & 0x200) == 0 ? popularCafeSupportModel0 : searchedNameModel$CafeName0.popularCafeSupport;
            GameCafeSupportModel gameCafeSupportModel1 = (v2 & 0x400) == 0 ? gameCafeSupportModel0 : searchedNameModel$CafeName0.gameCafeSupport;
            SearchResultTypeModel searchResultTypeModel1 = (v2 & 0x800) == 0 ? searchResultTypeModel0 : searchedNameModel$CafeName0.type;
            boolean z3 = (v2 & 0x1000) == 0 ? z : searchedNameModel$CafeName0.isFanCafe;
            boolean z4 = (v2 & 0x2000) == 0 ? z1 : searchedNameModel$CafeName0.isGameCafe;
            return (v2 & 0x4000) == 0 ? searchedNameModel$CafeName0.copy(s6, s7, s8, v3, v4, s9, s10, s11, fanCafeSupportModel1, popularCafeSupportModel1, gameCafeSupportModel1, searchResultTypeModel1, z3, z4, z2) : searchedNameModel$CafeName0.copy(s6, s7, s8, v3, v4, s9, s10, s11, fanCafeSupportModel1, popularCafeSupportModel1, gameCafeSupportModel1, searchResultTypeModel1, z3, z4, searchedNameModel$CafeName0.isPopularCafe);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof CafeName)) {
                return false;
            }
            if(!A.areEqual(this.grpId, ((CafeName)object0).grpId)) {
                return false;
            }
            if(!A.areEqual(this.grpName, ((CafeName)object0).grpName)) {
                return false;
            }
            if(!A.areEqual(this.grpCode, ((CafeName)object0).grpCode)) {
                return false;
            }
            if(this.ranking != ((CafeName)object0).ranking) {
                return false;
            }
            if(this.memberCount != ((CafeName)object0).memberCount) {
                return false;
            }
            if(!A.areEqual(this.grpDesc, ((CafeName)object0).grpDesc)) {
                return false;
            }
            if(!A.areEqual(this.regDate, ((CafeName)object0).regDate)) {
                return false;
            }
            if(!A.areEqual(this.profileImage, ((CafeName)object0).profileImage)) {
                return false;
            }
            if(!A.areEqual(this.fanCafeSupport, ((CafeName)object0).fanCafeSupport)) {
                return false;
            }
            if(!A.areEqual(this.popularCafeSupport, ((CafeName)object0).popularCafeSupport)) {
                return false;
            }
            if(!A.areEqual(this.gameCafeSupport, ((CafeName)object0).gameCafeSupport)) {
                return false;
            }
            if(this.type != ((CafeName)object0).type) {
                return false;
            }
            if(this.isFanCafe != ((CafeName)object0).isFanCafe) {
                return false;
            }
            return this.isGameCafe == ((CafeName)object0).isGameCafe ? this.isPopularCafe == ((CafeName)object0).isPopularCafe : false;
        }

        public final FanCafeSupportModel getFanCafeSupport() {
            return this.fanCafeSupport;
        }

        public final GameCafeSupportModel getGameCafeSupport() {
            return this.gameCafeSupport;
        }

        public final String getGrpCode() {
            return this.grpCode;
        }

        public final String getGrpDesc() {
            return this.grpDesc;
        }

        public final String getGrpId() {
            return this.grpId;
        }

        public final String getGrpName() {
            return this.grpName;
        }

        public final int getMemberCount() {
            return this.memberCount;
        }

        public final PopularCafeSupportModel getPopularCafeSupport() {
            return this.popularCafeSupport;
        }

        public final String getProfileImage() {
            return this.profileImage;
        }

        public final int getRanking() {
            return this.ranking;
        }

        public final String getRegDate() {
            return this.regDate;
        }

        public final SearchResultTypeModel getType() {
            return this.type;
        }

        @Override
        public int hashCode() {
            int v = j0.e(j0.e(j0.e(j0.c(this.memberCount, j0.c(this.ranking, j0.e(j0.e(this.grpId.hashCode() * 0x1F, 0x1F, this.grpName), 0x1F, this.grpCode), 0x1F), 0x1F), 0x1F, this.grpDesc), 0x1F, this.regDate), 0x1F, this.profileImage);
            int v1 = 0;
            int v2 = this.fanCafeSupport == null ? 0 : this.fanCafeSupport.hashCode();
            int v3 = this.popularCafeSupport == null ? 0 : this.popularCafeSupport.hashCode();
            GameCafeSupportModel gameCafeSupportModel0 = this.gameCafeSupport;
            if(gameCafeSupportModel0 != null) {
                v1 = gameCafeSupportModel0.hashCode();
            }
            return Boolean.hashCode(this.isPopularCafe) + j0.f(j0.f((this.type.hashCode() + (((v + v2) * 0x1F + v3) * 0x1F + v1) * 0x1F) * 0x1F, 0x1F, this.isFanCafe), 0x1F, this.isGameCafe);
        }

        public final boolean isFanCafe() {
            return this.isFanCafe;
        }

        public final boolean isGameCafe() {
            return this.isGameCafe;
        }

        public final boolean isPopularCafe() {
            return this.isPopularCafe;
        }

        @Override
        public String toString() {
            StringBuilder stringBuilder0 = androidx.compose.ui.contentcapture.a.w("CafeName(grpId=", this.grpId, ", grpName=", this.grpName, ", grpCode=");
            androidx.compose.ui.contentcapture.a.A(this.ranking, this.grpCode, ", ranking=", ", memberCount=", stringBuilder0);
            j0.y(this.memberCount, ", grpDesc=", this.grpDesc, ", regDate=", stringBuilder0);
            z.z(stringBuilder0, this.regDate, ", profileImage=", this.profileImage, ", fanCafeSupport=");
            stringBuilder0.append(this.fanCafeSupport);
            stringBuilder0.append(", popularCafeSupport=");
            stringBuilder0.append(this.popularCafeSupport);
            stringBuilder0.append(", gameCafeSupport=");
            stringBuilder0.append(this.gameCafeSupport);
            stringBuilder0.append(", type=");
            stringBuilder0.append(this.type);
            stringBuilder0.append(", isFanCafe=");
            stringBuilder0.append(this.isFanCafe);
            stringBuilder0.append(", isGameCafe=");
            stringBuilder0.append(this.isGameCafe);
            stringBuilder0.append(", isPopularCafe=");
            return z.l(stringBuilder0, this.isPopularCafe, ")");
        }
    }

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001C\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\u0006\u0010\u0007\u001A\u00020\u0005\u0012\u0006\u0010\b\u001A\u00020\u0005\u0012\u0006\u0010\t\u001A\u00020\n\u0012\u0006\u0010\u000B\u001A\u00020\f\u0012\u0006\u0010\r\u001A\u00020\u000E\u0012\u0006\u0010\u000F\u001A\u00020\u0010\u00A2\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\"\u001A\u00020\u0003H\u00C6\u0003J\t\u0010#\u001A\u00020\u0005H\u00C6\u0003J\t\u0010$\u001A\u00020\u0005H\u00C6\u0003J\t\u0010%\u001A\u00020\u0005H\u00C6\u0003J\t\u0010&\u001A\u00020\u0005H\u00C6\u0003J\t\u0010\'\u001A\u00020\nH\u00C6\u0003J\t\u0010(\u001A\u00020\fH\u00C6\u0003J\t\u0010)\u001A\u00020\u000EH\u00C6\u0003J\t\u0010*\u001A\u00020\u0010H\u00C6\u0003Jc\u0010+\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00052\b\b\u0002\u0010\u0007\u001A\u00020\u00052\b\b\u0002\u0010\b\u001A\u00020\u00052\b\b\u0002\u0010\t\u001A\u00020\n2\b\b\u0002\u0010\u000B\u001A\u00020\f2\b\b\u0002\u0010\r\u001A\u00020\u000E2\b\b\u0002\u0010\u000F\u001A\u00020\u0010H\u00C6\u0001J\u0013\u0010,\u001A\u00020-2\b\u0010.\u001A\u0004\u0018\u00010/H\u00D6\u0003J\t\u00100\u001A\u00020\nH\u00D6\u0001J\t\u00101\u001A\u00020\u0005H\u00D6\u0001R\u0011\u0010\u0002\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0017\u0010\u0016R\u0011\u0010\u0007\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0018\u0010\u0016R\u0011\u0010\b\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0019\u0010\u0016R\u0011\u0010\t\u001A\u00020\n\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001A\u0010\u001BR\u0011\u0010\u000B\u001A\u00020\f\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001C\u0010\u001DR\u0011\u0010\r\u001A\u00020\u000E\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001E\u0010\u001FR\u0011\u0010\u000F\u001A\u00020\u0010\u00A2\u0006\b\n\u0000\u001A\u0004\b \u0010!\u00A8\u00062"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/SearchedNameModel$TableName;", "Lnet/daum/android/cafe/v5/domain/model/SearchedNameModel;", "tableId", "", "tableName", "", "description", "url", "imageUrl", "favoriteCount", "", "tableType", "Lnet/daum/android/cafe/v5/domain/model/TableTypeModel;", "createdAt", "Ljava/time/OffsetDateTime;", "type", "Lnet/daum/android/cafe/v5/domain/model/SearchResultTypeModel;", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILnet/daum/android/cafe/v5/domain/model/TableTypeModel;Ljava/time/OffsetDateTime;Lnet/daum/android/cafe/v5/domain/model/SearchResultTypeModel;)V", "getTableId", "()J", "getTableName", "()Ljava/lang/String;", "getDescription", "getUrl", "getImageUrl", "getFavoriteCount", "()I", "getTableType", "()Lnet/daum/android/cafe/v5/domain/model/TableTypeModel;", "getCreatedAt", "()Ljava/time/OffsetDateTime;", "getType", "()Lnet/daum/android/cafe/v5/domain/model/SearchResultTypeModel;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "hashCode", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class TableName extends SearchedNameModel {
        public static final int $stable = 8;
        private final OffsetDateTime createdAt;
        private final String description;
        private final int favoriteCount;
        private final String imageUrl;
        private final long tableId;
        private final String tableName;
        private final TableTypeModel tableType;
        private final SearchResultTypeModel type;
        private final String url;

        public TableName(long v, String s, String s1, String s2, String s3, int v1, TableTypeModel tableTypeModel0, OffsetDateTime offsetDateTime0, SearchResultTypeModel searchResultTypeModel0) {
            A.checkNotNullParameter(s, "tableName");
            A.checkNotNullParameter(s1, "description");
            A.checkNotNullParameter(s2, "url");
            A.checkNotNullParameter(s3, "imageUrl");
            A.checkNotNullParameter(tableTypeModel0, "tableType");
            A.checkNotNullParameter(offsetDateTime0, "createdAt");
            A.checkNotNullParameter(searchResultTypeModel0, "type");
            super(null);
            this.tableId = v;
            this.tableName = s;
            this.description = s1;
            this.url = s2;
            this.imageUrl = s3;
            this.favoriteCount = v1;
            this.tableType = tableTypeModel0;
            this.createdAt = offsetDateTime0;
            this.type = searchResultTypeModel0;
        }

        public final long component1() {
            return this.tableId;
        }

        public final String component2() {
            return this.tableName;
        }

        public final String component3() {
            return this.description;
        }

        public final String component4() {
            return this.url;
        }

        public final String component5() {
            return this.imageUrl;
        }

        public final int component6() {
            return this.favoriteCount;
        }

        public final TableTypeModel component7() {
            return this.tableType;
        }

        public final OffsetDateTime component8() {
            return this.createdAt;
        }

        public final SearchResultTypeModel component9() {
            return this.type;
        }

        public final TableName copy(long v, String s, String s1, String s2, String s3, int v1, TableTypeModel tableTypeModel0, OffsetDateTime offsetDateTime0, SearchResultTypeModel searchResultTypeModel0) {
            A.checkNotNullParameter(s, "tableName");
            A.checkNotNullParameter(s1, "description");
            A.checkNotNullParameter(s2, "url");
            A.checkNotNullParameter(s3, "imageUrl");
            A.checkNotNullParameter(tableTypeModel0, "tableType");
            A.checkNotNullParameter(offsetDateTime0, "createdAt");
            A.checkNotNullParameter(searchResultTypeModel0, "type");
            return new TableName(v, s, s1, s2, s3, v1, tableTypeModel0, offsetDateTime0, searchResultTypeModel0);
        }

        public static TableName copy$default(TableName searchedNameModel$TableName0, long v, String s, String s1, String s2, String s3, int v1, TableTypeModel tableTypeModel0, OffsetDateTime offsetDateTime0, SearchResultTypeModel searchResultTypeModel0, int v2, Object object0) {
            long v3 = (v2 & 1) == 0 ? v : searchedNameModel$TableName0.tableId;
            String s4 = (v2 & 2) == 0 ? s : searchedNameModel$TableName0.tableName;
            String s5 = (v2 & 4) == 0 ? s1 : searchedNameModel$TableName0.description;
            String s6 = (v2 & 8) == 0 ? s2 : searchedNameModel$TableName0.url;
            String s7 = (v2 & 16) == 0 ? s3 : searchedNameModel$TableName0.imageUrl;
            int v4 = (v2 & 0x20) == 0 ? v1 : searchedNameModel$TableName0.favoriteCount;
            TableTypeModel tableTypeModel1 = (v2 & 0x40) == 0 ? tableTypeModel0 : searchedNameModel$TableName0.tableType;
            OffsetDateTime offsetDateTime1 = (v2 & 0x80) == 0 ? offsetDateTime0 : searchedNameModel$TableName0.createdAt;
            return (v2 & 0x100) == 0 ? searchedNameModel$TableName0.copy(v3, s4, s5, s6, s7, v4, tableTypeModel1, offsetDateTime1, searchResultTypeModel0) : searchedNameModel$TableName0.copy(v3, s4, s5, s6, s7, v4, tableTypeModel1, offsetDateTime1, searchedNameModel$TableName0.type);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof TableName)) {
                return false;
            }
            if(this.tableId != ((TableName)object0).tableId) {
                return false;
            }
            if(!A.areEqual(this.tableName, ((TableName)object0).tableName)) {
                return false;
            }
            if(!A.areEqual(this.description, ((TableName)object0).description)) {
                return false;
            }
            if(!A.areEqual(this.url, ((TableName)object0).url)) {
                return false;
            }
            if(!A.areEqual(this.imageUrl, ((TableName)object0).imageUrl)) {
                return false;
            }
            if(this.favoriteCount != ((TableName)object0).favoriteCount) {
                return false;
            }
            if(this.tableType != ((TableName)object0).tableType) {
                return false;
            }
            return A.areEqual(this.createdAt, ((TableName)object0).createdAt) ? this.type == ((TableName)object0).type : false;
        }

        public final OffsetDateTime getCreatedAt() {
            return this.createdAt;
        }

        public final String getDescription() {
            return this.description;
        }

        public final int getFavoriteCount() {
            return this.favoriteCount;
        }

        public final String getImageUrl() {
            return this.imageUrl;
        }

        public final long getTableId() {
            return this.tableId;
        }

        public final String getTableName() {
            return this.tableName;
        }

        public final TableTypeModel getTableType() {
            return this.tableType;
        }

        public final SearchResultTypeModel getType() {
            return this.type;
        }

        public final String getUrl() {
            return this.url;
        }

        @Override
        public int hashCode() {
            return this.type.hashCode() + z.c(this.createdAt, (this.tableType.hashCode() + j0.c(this.favoriteCount, j0.e(j0.e(j0.e(j0.e(Long.hashCode(this.tableId) * 0x1F, 0x1F, this.tableName), 0x1F, this.description), 0x1F, this.url), 0x1F, this.imageUrl), 0x1F)) * 0x1F, 0x1F);
        }

        @Override
        public String toString() {
            StringBuilder stringBuilder0 = z.n("TableName(tableId=", this.tableId, ", tableName=", this.tableName);
            z.z(stringBuilder0, ", description=", this.description, ", url=", this.url);
            stringBuilder0.append(", imageUrl=");
            stringBuilder0.append(this.imageUrl);
            stringBuilder0.append(", favoriteCount=");
            stringBuilder0.append(this.favoriteCount);
            stringBuilder0.append(", tableType=");
            stringBuilder0.append(this.tableType);
            stringBuilder0.append(", createdAt=");
            stringBuilder0.append(this.createdAt);
            stringBuilder0.append(", type=");
            stringBuilder0.append(this.type);
            stringBuilder0.append(")");
            return stringBuilder0.toString();
        }
    }

    public static final int $stable;

    private SearchedNameModel() {
        super();
    }

    public SearchedNameModel(s s0) {
        this();
    }
}

