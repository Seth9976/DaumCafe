package net.daum.android.cafe.model.profile;

import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.favorite.FavoriteState.Favorite.Subscribed;
import net.daum.android.cafe.favorite.FavoriteState.Favorite.UnSubscribed;
import net.daum.android.cafe.favorite.FavoriteState.None;
import net.daum.android.cafe.favorite.FavoriteState;
import net.daum.android.cafe.util.z;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\f\n\u0002\u0010\u000B\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bu\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0003\u0012\u0006\u0010\u0007\u001A\u00020\u0003\u0012\u0006\u0010\b\u001A\u00020\u0003\u0012\b\u0010\t\u001A\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001A\u00020\u0003\u0012\u0006\u0010\u000B\u001A\u00020\u0003\u0012\u0006\u0010\f\u001A\u00020\u0003\u0012\b\u0010\r\u001A\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000E\u001A\u00020\u0003\u0012\u0006\u0010\u000F\u001A\u00020\u0010\u00A2\u0006\u0004\b\u0011\u0010\u0012J\t\u0010.\u001A\u00020\u0003H\u00C6\u0003J\t\u0010/\u001A\u00020\u0003H\u00C6\u0003J\u000B\u00100\u001A\u0004\u0018\u00010\u0003H\u00C2\u0003J\t\u00101\u001A\u00020\u0003H\u00C6\u0003J\t\u00102\u001A\u00020\u0003H\u00C6\u0003J\t\u00103\u001A\u00020\u0003H\u00C6\u0003J\u000B\u00104\u001A\u0004\u0018\u00010\u0003H\u00C6\u0003J\t\u00105\u001A\u00020\u0003H\u00C6\u0003J\t\u00106\u001A\u00020\u0003H\u00C6\u0003J\t\u00107\u001A\u00020\u0003H\u00C6\u0003J\u000B\u00108\u001A\u0004\u0018\u00010\u0003H\u00C6\u0003J\t\u00109\u001A\u00020\u0003H\u00C6\u0003J\t\u0010:\u001A\u00020\u0010H\u00C6\u0003J\u0091\u0001\u0010;\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001A\u00020\u00032\b\b\u0002\u0010\u0007\u001A\u00020\u00032\b\b\u0002\u0010\b\u001A\u00020\u00032\n\b\u0002\u0010\t\u001A\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001A\u00020\u00032\b\b\u0002\u0010\u000B\u001A\u00020\u00032\b\b\u0002\u0010\f\u001A\u00020\u00032\n\b\u0002\u0010\r\u001A\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000E\u001A\u00020\u00032\b\b\u0002\u0010\u000F\u001A\u00020\u0010H\u00C6\u0001J\u0013\u0010<\u001A\u00020\u00102\b\u0010=\u001A\u0004\u0018\u00010>H\u00D6\u0003J\t\u0010?\u001A\u00020@H\u00D6\u0001J\t\u0010A\u001A\u00020\u0003H\u00D6\u0001R\u0011\u0010\u0002\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u0014R\u0010\u0010\u0005\u001A\u0004\u0018\u00010\u0003X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0014R\u0011\u0010\u0007\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0017\u0010\u0014R\u0011\u0010\b\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0018\u0010\u0014R\u0013\u0010\t\u001A\u0004\u0018\u00010\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0019\u0010\u0014R\u0011\u0010\n\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001A\u0010\u0014R\u0011\u0010\u000B\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001B\u0010\u0014R\u001A\u0010\f\u001A\u00020\u0003X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u001C\u0010\u0014\"\u0004\b\u001D\u0010\u001ER\u0013\u0010\r\u001A\u0004\u0018\u00010\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001F\u0010\u0014R\u0011\u0010\u000E\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b \u0010\u0014R\u0011\u0010\u000F\u001A\u00020\u0010\u00A2\u0006\b\n\u0000\u001A\u0004\b!\u0010\"R(\u0010$\u001A\u0004\u0018\u00010\u00032\b\u0010#\u001A\u0004\u0018\u00010\u00038F@FX\u0086\u000E\u00A2\u0006\f\u001A\u0004\b%\u0010\u0014\"\u0004\b&\u0010\u001ER$\u0010)\u001A\u00020(2\u0006\u0010\'\u001A\u00020(8F@FX\u0086\u000E\u00A2\u0006\f\u001A\u0004\b*\u0010+\"\u0004\b,\u0010-\u00A8\u0006B"}, d2 = {"Lnet/daum/android/cafe/model/profile/Follow;", "Ljava/io/Serializable;", "name", "", "rolecode", "rolename", "userid", "grpid", "grpcode", "grpname", "profileimage", "userProfileImg", "notiyn", "lastArticleDttm", "regdttm", "newflag", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getName", "()Ljava/lang/String;", "getRolecode", "getUserid", "getGrpid", "getGrpcode", "getGrpname", "getProfileimage", "getUserProfileImg", "getNotiyn", "setNotiyn", "(Ljava/lang/String;)V", "getLastArticleDttm", "getRegdttm", "getNewflag", "()Z", "value", "roleName", "getRoleName", "setRoleName", "state", "Lnet/daum/android/cafe/favorite/FavoriteState;", "favoriteState", "getFavoriteState", "()Lnet/daum/android/cafe/favorite/FavoriteState;", "setFavoriteState", "(Lnet/daum/android/cafe/favorite/FavoriteState;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", "other", "", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class Follow implements Serializable {
    public static final int $stable = 8;
    private final String grpcode;
    private final String grpid;
    private final String grpname;
    private final String lastArticleDttm;
    private final String name;
    private final boolean newflag;
    private String notiyn;
    private final String profileimage;
    private final String regdttm;
    private final String rolecode;
    private String rolename;
    private final String userProfileImg;
    private final String userid;

    public Follow(String s, String s1, String s2, String s3, String s4, String s5, String s6, String s7, String s8, String s9, String s10, String s11, boolean z) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "rolecode");
        A.checkNotNullParameter(s3, "userid");
        A.checkNotNullParameter(s4, "grpid");
        A.checkNotNullParameter(s5, "grpcode");
        A.checkNotNullParameter(s7, "profileimage");
        A.checkNotNullParameter(s8, "userProfileImg");
        A.checkNotNullParameter(s9, "notiyn");
        A.checkNotNullParameter(s11, "regdttm");
        super();
        this.name = s;
        this.rolecode = s1;
        this.rolename = s2;
        this.userid = s3;
        this.grpid = s4;
        this.grpcode = s5;
        this.grpname = s6;
        this.profileimage = s7;
        this.userProfileImg = s8;
        this.notiyn = s9;
        this.lastArticleDttm = s10;
        this.regdttm = s11;
        this.newflag = z;
    }

    public final String component1() {
        return this.name;
    }

    public final String component10() {
        return this.notiyn;
    }

    public final String component11() {
        return this.lastArticleDttm;
    }

    public final String component12() {
        return this.regdttm;
    }

    public final boolean component13() {
        return this.newflag;
    }

    public final String component2() {
        return this.rolecode;
    }

    private final String component3() {
        return this.rolename;
    }

    public final String component4() {
        return this.userid;
    }

    public final String component5() {
        return this.grpid;
    }

    public final String component6() {
        return this.grpcode;
    }

    public final String component7() {
        return this.grpname;
    }

    public final String component8() {
        return this.profileimage;
    }

    public final String component9() {
        return this.userProfileImg;
    }

    public final Follow copy(String s, String s1, String s2, String s3, String s4, String s5, String s6, String s7, String s8, String s9, String s10, String s11, boolean z) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "rolecode");
        A.checkNotNullParameter(s3, "userid");
        A.checkNotNullParameter(s4, "grpid");
        A.checkNotNullParameter(s5, "grpcode");
        A.checkNotNullParameter(s7, "profileimage");
        A.checkNotNullParameter(s8, "userProfileImg");
        A.checkNotNullParameter(s9, "notiyn");
        A.checkNotNullParameter(s11, "regdttm");
        return new Follow(s, s1, s2, s3, s4, s5, s6, s7, s8, s9, s10, s11, z);
    }

    public static Follow copy$default(Follow follow0, String s, String s1, String s2, String s3, String s4, String s5, String s6, String s7, String s8, String s9, String s10, String s11, boolean z, int v, Object object0) {
        String s12 = (v & 1) == 0 ? s : follow0.name;
        String s13 = (v & 2) == 0 ? s1 : follow0.rolecode;
        String s14 = (v & 4) == 0 ? s2 : follow0.rolename;
        String s15 = (v & 8) == 0 ? s3 : follow0.userid;
        String s16 = (v & 16) == 0 ? s4 : follow0.grpid;
        String s17 = (v & 0x20) == 0 ? s5 : follow0.grpcode;
        String s18 = (v & 0x40) == 0 ? s6 : follow0.grpname;
        String s19 = (v & 0x80) == 0 ? s7 : follow0.profileimage;
        String s20 = (v & 0x100) == 0 ? s8 : follow0.userProfileImg;
        String s21 = (v & 0x200) == 0 ? s9 : follow0.notiyn;
        String s22 = (v & 0x400) == 0 ? s10 : follow0.lastArticleDttm;
        String s23 = (v & 0x800) == 0 ? s11 : follow0.regdttm;
        return (v & 0x1000) == 0 ? follow0.copy(s12, s13, s14, s15, s16, s17, s18, s19, s20, s21, s22, s23, z) : follow0.copy(s12, s13, s14, s15, s16, s17, s18, s19, s20, s21, s22, s23, follow0.newflag);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof Follow)) {
            return false;
        }
        if(!A.areEqual(this.name, ((Follow)object0).name)) {
            return false;
        }
        if(!A.areEqual(this.rolecode, ((Follow)object0).rolecode)) {
            return false;
        }
        if(!A.areEqual(this.rolename, ((Follow)object0).rolename)) {
            return false;
        }
        if(!A.areEqual(this.userid, ((Follow)object0).userid)) {
            return false;
        }
        if(!A.areEqual(this.grpid, ((Follow)object0).grpid)) {
            return false;
        }
        if(!A.areEqual(this.grpcode, ((Follow)object0).grpcode)) {
            return false;
        }
        if(!A.areEqual(this.grpname, ((Follow)object0).grpname)) {
            return false;
        }
        if(!A.areEqual(this.profileimage, ((Follow)object0).profileimage)) {
            return false;
        }
        if(!A.areEqual(this.userProfileImg, ((Follow)object0).userProfileImg)) {
            return false;
        }
        if(!A.areEqual(this.notiyn, ((Follow)object0).notiyn)) {
            return false;
        }
        if(!A.areEqual(this.lastArticleDttm, ((Follow)object0).lastArticleDttm)) {
            return false;
        }
        return A.areEqual(this.regdttm, ((Follow)object0).regdttm) ? this.newflag == ((Follow)object0).newflag : false;
    }

    public final FavoriteState getFavoriteState() {
        return A.areEqual("Y", this.notiyn) ? Subscribed.INSTANCE : UnSubscribed.INSTANCE;
    }

    public final String getGrpcode() {
        return this.grpcode;
    }

    public final String getGrpid() {
        return this.grpid;
    }

    public final String getGrpname() {
        return this.grpname;
    }

    public final String getLastArticleDttm() {
        return this.lastArticleDttm;
    }

    public final String getName() {
        return this.name;
    }

    public final boolean getNewflag() {
        return this.newflag;
    }

    public final String getNotiyn() {
        return this.notiyn;
    }

    public final String getProfileimage() {
        return this.profileimage;
    }

    public final String getRegdttm() {
        return this.regdttm;
    }

    // 去混淆评级： 低(30)
    public final String getRoleName() {
        return !z.isEmpty(this.rolename) || !A.areEqual("0", this.rolecode) && !A.areEqual("1Z", this.rolecode) ? this.rolename : "활동중지";
    }

    public final String getRolecode() {
        return this.rolecode;
    }

    public final String getUserProfileImg() {
        return this.userProfileImg;
    }

    public final String getUserid() {
        return this.userid;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = j0.e(j0.e(j0.e((j0.e(j0.e(j0.e((j0.e(this.name.hashCode() * 0x1F, 0x1F, this.rolecode) + (this.rolename == null ? 0 : this.rolename.hashCode())) * 0x1F, 0x1F, this.userid), 0x1F, this.grpid), 0x1F, this.grpcode) + (this.grpname == null ? 0 : this.grpname.hashCode())) * 0x1F, 0x1F, this.profileimage), 0x1F, this.userProfileImg), 0x1F, this.notiyn);
        String s = this.lastArticleDttm;
        if(s != null) {
            v = s.hashCode();
        }
        return Boolean.hashCode(this.newflag) + j0.e((v1 + v) * 0x1F, 0x1F, this.regdttm);
    }

    public final void setFavoriteState(FavoriteState favoriteState0) {
        String s;
        A.checkNotNullParameter(favoriteState0, "state");
        if(A.areEqual(favoriteState0, None.INSTANCE) || A.areEqual(favoriteState0, UnSubscribed.INSTANCE)) {
            s = "N";
        }
        else {
            if(!A.areEqual(favoriteState0, Subscribed.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            s = "Y";
        }
        this.notiyn = s;
    }

    public final void setNotiyn(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.notiyn = s;
    }

    public final void setRoleName(String s) {
        this.rolename = s;
    }

    @Override
    public String toString() {
        String s = this.rolename;
        String s1 = this.notiyn;
        StringBuilder stringBuilder0 = a.w("Follow(name=", this.name, ", rolecode=", this.rolecode, ", rolename=");
        com.google.common.base.z.z(stringBuilder0, s, ", userid=", this.userid, ", grpid=");
        com.google.common.base.z.z(stringBuilder0, this.grpid, ", grpcode=", this.grpcode, ", grpname=");
        com.google.common.base.z.z(stringBuilder0, this.grpname, ", profileimage=", this.profileimage, ", userProfileImg=");
        com.google.common.base.z.z(stringBuilder0, this.userProfileImg, ", notiyn=", s1, ", lastArticleDttm=");
        com.google.common.base.z.z(stringBuilder0, this.lastArticleDttm, ", regdttm=", this.regdttm, ", newflag=");
        return com.google.common.base.z.l(stringBuilder0, this.newflag, ")");
    }
}

