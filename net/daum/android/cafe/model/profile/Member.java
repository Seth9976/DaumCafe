package net.daum.android.cafe.model.profile;

import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import com.google.common.base.z;
import java.io.Serializable;
import java.text.ParseException;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.favorite.FavoriteState.Favorite.Subscribed;
import net.daum.android.cafe.favorite.FavoriteState.Favorite.UnSubscribed;
import net.daum.android.cafe.favorite.FavoriteState.None;
import net.daum.android.cafe.favorite.FavoriteState;
import net.daum.android.cafe.util.K;
import r6.c;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0007\n\u0002\u0010\u000B\n\u0002\b5\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b%\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u00D9\u0001\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0003\u0012\u0006\u0010\u0007\u001A\u00020\u0003\u0012\u0006\u0010\b\u001A\u00020\u0003\u0012\u0006\u0010\t\u001A\u00020\u0003\u0012\u0006\u0010\n\u001A\u00020\u000B\u0012\u0006\u0010\f\u001A\u00020\u0003\u0012\u0006\u0010\r\u001A\u00020\u0003\u0012\u0006\u0010\u000E\u001A\u00020\u0003\u0012\u0006\u0010\u000F\u001A\u00020\u0003\u0012\u0006\u0010\u0010\u001A\u00020\u0003\u0012\u0006\u0010\u0011\u001A\u00020\u0003\u0012\b\u0010\u0012\u001A\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0013\u001A\u00020\u000B\u0012\u0006\u0010\u0014\u001A\u00020\u0003\u0012\u0006\u0010\u0015\u001A\u00020\u0003\u0012\u0006\u0010\u0016\u001A\u00020\u0003\u0012\u0006\u0010\u0017\u001A\u00020\u0003\u0012\u0006\u0010\u0018\u001A\u00020\u0003\u0012\u0006\u0010\u0019\u001A\u00020\u0003\u0012\u0006\u0010\u001A\u001A\u00020\u0003\u0012\u0006\u0010\u001B\u001A\u00020\u0003\u0012\u0006\u0010\u001C\u001A\u00020\u000B\u0012\u0006\u0010\u001D\u001A\u00020\u000B\u00A2\u0006\u0004\b\u001E\u0010\u001FJ\u0006\u0010>\u001A\u00020\u0003J\t\u0010N\u001A\u00020\u0003H\u00C6\u0003J\t\u0010O\u001A\u00020\u0003H\u00C6\u0003J\t\u0010P\u001A\u00020\u0003H\u00C2\u0003J\t\u0010Q\u001A\u00020\u0003H\u00C6\u0003J\t\u0010R\u001A\u00020\u0003H\u00C6\u0003J\t\u0010S\u001A\u00020\u0003H\u00C6\u0003J\t\u0010T\u001A\u00020\u0003H\u00C6\u0003J\t\u0010U\u001A\u00020\u000BH\u00C6\u0003J\t\u0010V\u001A\u00020\u0003H\u00C6\u0003J\t\u0010W\u001A\u00020\u0003H\u00C6\u0003J\t\u0010X\u001A\u00020\u0003H\u00C6\u0003J\t\u0010Y\u001A\u00020\u0003H\u00C6\u0003J\t\u0010Z\u001A\u00020\u0003H\u00C6\u0003J\t\u0010[\u001A\u00020\u0003H\u00C6\u0003J\u000B\u0010\\\u001A\u0004\u0018\u00010\u0003H\u00C6\u0003J\t\u0010]\u001A\u00020\u000BH\u00C6\u0003J\t\u0010^\u001A\u00020\u0003H\u00C6\u0003J\t\u0010_\u001A\u00020\u0003H\u00C6\u0003J\t\u0010`\u001A\u00020\u0003H\u00C6\u0003J\t\u0010a\u001A\u00020\u0003H\u00C6\u0003J\t\u0010b\u001A\u00020\u0003H\u00C6\u0003J\t\u0010c\u001A\u00020\u0003H\u00C6\u0003J\t\u0010d\u001A\u00020\u0003H\u00C6\u0003J\t\u0010e\u001A\u00020\u0003H\u00C6\u0003J\t\u0010f\u001A\u00020\u000BH\u00C6\u0003J\t\u0010g\u001A\u00020\u000BH\u00C6\u0003J\u008F\u0002\u0010h\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u00032\b\b\u0002\u0010\u0006\u001A\u00020\u00032\b\b\u0002\u0010\u0007\u001A\u00020\u00032\b\b\u0002\u0010\b\u001A\u00020\u00032\b\b\u0002\u0010\t\u001A\u00020\u00032\b\b\u0002\u0010\n\u001A\u00020\u000B2\b\b\u0002\u0010\f\u001A\u00020\u00032\b\b\u0002\u0010\r\u001A\u00020\u00032\b\b\u0002\u0010\u000E\u001A\u00020\u00032\b\b\u0002\u0010\u000F\u001A\u00020\u00032\b\b\u0002\u0010\u0010\u001A\u00020\u00032\b\b\u0002\u0010\u0011\u001A\u00020\u00032\n\b\u0002\u0010\u0012\u001A\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0013\u001A\u00020\u000B2\b\b\u0002\u0010\u0014\u001A\u00020\u00032\b\b\u0002\u0010\u0015\u001A\u00020\u00032\b\b\u0002\u0010\u0016\u001A\u00020\u00032\b\b\u0002\u0010\u0017\u001A\u00020\u00032\b\b\u0002\u0010\u0018\u001A\u00020\u00032\b\b\u0002\u0010\u0019\u001A\u00020\u00032\b\b\u0002\u0010\u001A\u001A\u00020\u00032\b\b\u0002\u0010\u001B\u001A\u00020\u00032\b\b\u0002\u0010\u001C\u001A\u00020\u000B2\b\b\u0002\u0010\u001D\u001A\u00020\u000BH\u00C6\u0001J\u0013\u0010i\u001A\u00020\u000B2\b\u0010j\u001A\u0004\u0018\u00010kH\u00D6\u0003J\t\u0010l\u001A\u00020mH\u00D6\u0001J\t\u0010n\u001A\u00020\u0003H\u00D6\u0001R\u0011\u0010\u0002\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b \u0010!R\u0011\u0010\u0004\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\"\u0010!R\u000E\u0010\u0005\u001A\u00020\u0003X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b#\u0010!R\u0011\u0010\u0007\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b$\u0010!R\u0011\u0010\b\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b%\u0010!R\u0011\u0010\t\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b&\u0010!R\u0011\u0010\n\u001A\u00020\u000B\u00A2\u0006\b\n\u0000\u001A\u0004\b\n\u0010\'R\u0011\u0010\f\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b(\u0010!R\u0011\u0010\r\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b)\u0010!R\u0011\u0010\u000E\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b*\u0010!R\u0011\u0010\u000F\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b+\u0010!R\u0011\u0010\u0010\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b,\u0010!R\u0011\u0010\u0011\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b-\u0010!R\u0013\u0010\u0012\u001A\u0004\u0018\u00010\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b.\u0010!R\u0016\u0010\u0013\u001A\u00020\u000B8\u0006X\u0087\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\'R\u0011\u0010\u0014\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b/\u0010!R\u001A\u0010\u0015\u001A\u00020\u0003X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b0\u0010!\"\u0004\b1\u00102R\u001A\u0010\u0016\u001A\u00020\u0003X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b3\u0010!\"\u0004\b4\u00102R\u001A\u0010\u0017\u001A\u00020\u0003X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b5\u0010!\"\u0004\b6\u00102R\u001A\u0010\u0018\u001A\u00020\u0003X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b7\u0010!\"\u0004\b8\u00102R\u001A\u0010\u0019\u001A\u00020\u0003X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b9\u0010!\"\u0004\b:\u00102R\u0011\u0010\u001A\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b;\u0010!R\u001A\u0010\u001B\u001A\u00020\u0003X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b<\u0010!\"\u0004\b=\u00102R\u0016\u0010\u001C\u001A\u00020\u000B8\u0006X\u0087\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001C\u0010\'R\u0016\u0010\u001D\u001A\u00020\u000B8\u0006X\u0087\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001D\u0010\'R\u0011\u0010?\u001A\u00020\u000B8F\u00A2\u0006\u0006\u001A\u0004\b?\u0010\'R\u0011\u0010@\u001A\u00020A8F\u00A2\u0006\u0006\u001A\u0004\bB\u0010CR\u0013\u0010D\u001A\u0004\u0018\u00010E8F\u00A2\u0006\u0006\u001A\u0004\bF\u0010GR\u0011\u0010H\u001A\u00020\u000B8F\u00A2\u0006\u0006\u001A\u0004\bI\u0010\'R\u0011\u0010J\u001A\u00020\u000B8F\u00A2\u0006\u0006\u001A\u0004\bK\u0010\'R\u0011\u0010L\u001A\u00020\u000B8F\u00A2\u0006\u0006\u001A\u0004\bM\u0010\'\u00A8\u0006o"}, d2 = {"Lnet/daum/android/cafe/model/profile/Member;", "Ljava/io/Serializable;", "name", "", "rolecode", "rolename", "userid", "grpid", "grpcode", "profileimage", "isDefaultProfileImage", "", "notiyn", "followingyn", "followyn", "profileResetDttm", "lastcntdt", "email", "sexNage", "isNoReadPermMemeberInfo", "homeVisitCnt", "idopenlvl", "saopenlvl", "ldtopenlvl", "mailrcvyn", "msgrcvyn", "regdt", "giftreceived", "isSleeping", "isGroupMailReceivable", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)V", "getName", "()Ljava/lang/String;", "getRolecode", "getUserid", "getGrpid", "getGrpcode", "getProfileimage", "()Z", "getNotiyn", "getFollowingyn", "getFollowyn", "getProfileResetDttm", "getLastcntdt", "getEmail", "getSexNage", "getHomeVisitCnt", "getIdopenlvl", "setIdopenlvl", "(Ljava/lang/String;)V", "getSaopenlvl", "setSaopenlvl", "getLdtopenlvl", "setLdtopenlvl", "getMailrcvyn", "setMailrcvyn", "getMsgrcvyn", "setMsgrcvyn", "getRegdt", "getGiftreceived", "setGiftreceived", "getRoleName", "isFollowable", "favoriteState", "Lnet/daum/android/cafe/favorite/FavoriteState;", "getFavoriteState", "()Lnet/daum/android/cafe/favorite/FavoriteState;", "profileResetDttmToLong", "", "getProfileResetDttmToLong", "()Ljava/lang/Long;", "msgrcvynToBoolean", "getMsgrcvynToBoolean", "mailrcvynToBoolean", "getMailrcvynToBoolean", "giftreceivedToBoolean", "getGiftreceivedToBoolean", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "copy", "equals", "other", "", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class Member implements Serializable {
    public static final int $stable = 8;
    private final String email;
    private final String followingyn;
    private final String followyn;
    private String giftreceived;
    private final String grpcode;
    private final String grpid;
    private final String homeVisitCnt;
    private String idopenlvl;
    private final boolean isDefaultProfileImage;
    @c("groupMailReceivable")
    private final boolean isGroupMailReceivable;
    @c("noReadPermMemeberInfo")
    private final boolean isNoReadPermMemeberInfo;
    @c("sleeping")
    private final boolean isSleeping;
    private final String lastcntdt;
    private String ldtopenlvl;
    private String mailrcvyn;
    private String msgrcvyn;
    private final String name;
    private final String notiyn;
    private final String profileResetDttm;
    private final String profileimage;
    private final String regdt;
    private final String rolecode;
    private final String rolename;
    private String saopenlvl;
    private final String sexNage;
    private final String userid;

    public Member(String s, String s1, String s2, String s3, String s4, String s5, String s6, boolean z, String s7, String s8, String s9, String s10, String s11, String s12, String s13, boolean z1, String s14, String s15, String s16, String s17, String s18, String s19, String s20, String s21, boolean z2, boolean z3) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "rolecode");
        A.checkNotNullParameter(s2, "rolename");
        A.checkNotNullParameter(s3, "userid");
        A.checkNotNullParameter(s4, "grpid");
        A.checkNotNullParameter(s5, "grpcode");
        A.checkNotNullParameter(s6, "profileimage");
        A.checkNotNullParameter(s7, "notiyn");
        A.checkNotNullParameter(s8, "followingyn");
        A.checkNotNullParameter(s9, "followyn");
        A.checkNotNullParameter(s10, "profileResetDttm");
        A.checkNotNullParameter(s11, "lastcntdt");
        A.checkNotNullParameter(s12, "email");
        A.checkNotNullParameter(s14, "homeVisitCnt");
        A.checkNotNullParameter(s15, "idopenlvl");
        A.checkNotNullParameter(s16, "saopenlvl");
        A.checkNotNullParameter(s17, "ldtopenlvl");
        A.checkNotNullParameter(s18, "mailrcvyn");
        A.checkNotNullParameter(s19, "msgrcvyn");
        A.checkNotNullParameter(s20, "regdt");
        A.checkNotNullParameter(s21, "giftreceived");
        super();
        this.name = s;
        this.rolecode = s1;
        this.rolename = s2;
        this.userid = s3;
        this.grpid = s4;
        this.grpcode = s5;
        this.profileimage = s6;
        this.isDefaultProfileImage = z;
        this.notiyn = s7;
        this.followingyn = s8;
        this.followyn = s9;
        this.profileResetDttm = s10;
        this.lastcntdt = s11;
        this.email = s12;
        this.sexNage = s13;
        this.isNoReadPermMemeberInfo = z1;
        this.homeVisitCnt = s14;
        this.idopenlvl = s15;
        this.saopenlvl = s16;
        this.ldtopenlvl = s17;
        this.mailrcvyn = s18;
        this.msgrcvyn = s19;
        this.regdt = s20;
        this.giftreceived = s21;
        this.isSleeping = z2;
        this.isGroupMailReceivable = z3;
    }

    public final String component1() {
        return this.name;
    }

    public final String component10() {
        return this.followingyn;
    }

    public final String component11() {
        return this.followyn;
    }

    public final String component12() {
        return this.profileResetDttm;
    }

    public final String component13() {
        return this.lastcntdt;
    }

    public final String component14() {
        return this.email;
    }

    public final String component15() {
        return this.sexNage;
    }

    public final boolean component16() {
        return this.isNoReadPermMemeberInfo;
    }

    public final String component17() {
        return this.homeVisitCnt;
    }

    public final String component18() {
        return this.idopenlvl;
    }

    public final String component19() {
        return this.saopenlvl;
    }

    public final String component2() {
        return this.rolecode;
    }

    public final String component20() {
        return this.ldtopenlvl;
    }

    public final String component21() {
        return this.mailrcvyn;
    }

    public final String component22() {
        return this.msgrcvyn;
    }

    public final String component23() {
        return this.regdt;
    }

    public final String component24() {
        return this.giftreceived;
    }

    public final boolean component25() {
        return this.isSleeping;
    }

    public final boolean component26() {
        return this.isGroupMailReceivable;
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
        return this.profileimage;
    }

    public final boolean component8() {
        return this.isDefaultProfileImage;
    }

    public final String component9() {
        return this.notiyn;
    }

    public final Member copy(String s, String s1, String s2, String s3, String s4, String s5, String s6, boolean z, String s7, String s8, String s9, String s10, String s11, String s12, String s13, boolean z1, String s14, String s15, String s16, String s17, String s18, String s19, String s20, String s21, boolean z2, boolean z3) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "rolecode");
        A.checkNotNullParameter(s2, "rolename");
        A.checkNotNullParameter(s3, "userid");
        A.checkNotNullParameter(s4, "grpid");
        A.checkNotNullParameter(s5, "grpcode");
        A.checkNotNullParameter(s6, "profileimage");
        A.checkNotNullParameter(s7, "notiyn");
        A.checkNotNullParameter(s8, "followingyn");
        A.checkNotNullParameter(s9, "followyn");
        A.checkNotNullParameter(s10, "profileResetDttm");
        A.checkNotNullParameter(s11, "lastcntdt");
        A.checkNotNullParameter(s12, "email");
        A.checkNotNullParameter(s14, "homeVisitCnt");
        A.checkNotNullParameter(s15, "idopenlvl");
        A.checkNotNullParameter(s16, "saopenlvl");
        A.checkNotNullParameter(s17, "ldtopenlvl");
        A.checkNotNullParameter(s18, "mailrcvyn");
        A.checkNotNullParameter(s19, "msgrcvyn");
        A.checkNotNullParameter(s20, "regdt");
        A.checkNotNullParameter(s21, "giftreceived");
        return new Member(s, s1, s2, s3, s4, s5, s6, z, s7, s8, s9, s10, s11, s12, s13, z1, s14, s15, s16, s17, s18, s19, s20, s21, z2, z3);
    }

    public static Member copy$default(Member member0, String s, String s1, String s2, String s3, String s4, String s5, String s6, boolean z, String s7, String s8, String s9, String s10, String s11, String s12, String s13, boolean z1, String s14, String s15, String s16, String s17, String s18, String s19, String s20, String s21, boolean z2, boolean z3, int v, Object object0) {
        String s22 = (v & 1) == 0 ? s : member0.name;
        String s23 = (v & 2) == 0 ? s1 : member0.rolecode;
        String s24 = (v & 4) == 0 ? s2 : member0.rolename;
        String s25 = (v & 8) == 0 ? s3 : member0.userid;
        String s26 = (v & 16) == 0 ? s4 : member0.grpid;
        String s27 = (v & 0x20) == 0 ? s5 : member0.grpcode;
        String s28 = (v & 0x40) == 0 ? s6 : member0.profileimage;
        boolean z4 = (v & 0x80) == 0 ? z : member0.isDefaultProfileImage;
        String s29 = (v & 0x100) == 0 ? s7 : member0.notiyn;
        String s30 = (v & 0x200) == 0 ? s8 : member0.followingyn;
        String s31 = (v & 0x400) == 0 ? s9 : member0.followyn;
        String s32 = (v & 0x800) == 0 ? s10 : member0.profileResetDttm;
        String s33 = (v & 0x1000) == 0 ? s11 : member0.lastcntdt;
        String s34 = (v & 0x2000) == 0 ? s12 : member0.email;
        String s35 = (v & 0x4000) == 0 ? s13 : member0.sexNage;
        boolean z5 = (v & 0x8000) == 0 ? z1 : member0.isNoReadPermMemeberInfo;
        String s36 = (v & 0x10000) == 0 ? s14 : member0.homeVisitCnt;
        String s37 = (v & 0x20000) == 0 ? s15 : member0.idopenlvl;
        String s38 = (v & 0x40000) == 0 ? s16 : member0.saopenlvl;
        String s39 = (v & 0x80000) == 0 ? s17 : member0.ldtopenlvl;
        String s40 = (v & 0x100000) == 0 ? s18 : member0.mailrcvyn;
        String s41 = (v & 0x200000) == 0 ? s19 : member0.msgrcvyn;
        String s42 = (v & 0x400000) == 0 ? s20 : member0.regdt;
        String s43 = (v & 0x800000) == 0 ? s21 : member0.giftreceived;
        boolean z6 = (v & 0x1000000) == 0 ? z2 : member0.isSleeping;
        return (v & 0x2000000) == 0 ? member0.copy(s22, s23, s24, s25, s26, s27, s28, z4, s29, s30, s31, s32, s33, s34, s35, z5, s36, s37, s38, s39, s40, s41, s42, s43, z6, z3) : member0.copy(s22, s23, s24, s25, s26, s27, s28, z4, s29, s30, s31, s32, s33, s34, s35, z5, s36, s37, s38, s39, s40, s41, s42, s43, z6, member0.isGroupMailReceivable);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof Member)) {
            return false;
        }
        Member member0 = (Member)object0;
        if(!A.areEqual(this.name, member0.name)) {
            return false;
        }
        if(!A.areEqual(this.rolecode, member0.rolecode)) {
            return false;
        }
        if(!A.areEqual(this.rolename, member0.rolename)) {
            return false;
        }
        if(!A.areEqual(this.userid, member0.userid)) {
            return false;
        }
        if(!A.areEqual(this.grpid, member0.grpid)) {
            return false;
        }
        if(!A.areEqual(this.grpcode, member0.grpcode)) {
            return false;
        }
        if(!A.areEqual(this.profileimage, member0.profileimage)) {
            return false;
        }
        if(this.isDefaultProfileImage != member0.isDefaultProfileImage) {
            return false;
        }
        if(!A.areEqual(this.notiyn, member0.notiyn)) {
            return false;
        }
        if(!A.areEqual(this.followingyn, member0.followingyn)) {
            return false;
        }
        if(!A.areEqual(this.followyn, member0.followyn)) {
            return false;
        }
        if(!A.areEqual(this.profileResetDttm, member0.profileResetDttm)) {
            return false;
        }
        if(!A.areEqual(this.lastcntdt, member0.lastcntdt)) {
            return false;
        }
        if(!A.areEqual(this.email, member0.email)) {
            return false;
        }
        if(!A.areEqual(this.sexNage, member0.sexNage)) {
            return false;
        }
        if(this.isNoReadPermMemeberInfo != member0.isNoReadPermMemeberInfo) {
            return false;
        }
        if(!A.areEqual(this.homeVisitCnt, member0.homeVisitCnt)) {
            return false;
        }
        if(!A.areEqual(this.idopenlvl, member0.idopenlvl)) {
            return false;
        }
        if(!A.areEqual(this.saopenlvl, member0.saopenlvl)) {
            return false;
        }
        if(!A.areEqual(this.ldtopenlvl, member0.ldtopenlvl)) {
            return false;
        }
        if(!A.areEqual(this.mailrcvyn, member0.mailrcvyn)) {
            return false;
        }
        if(!A.areEqual(this.msgrcvyn, member0.msgrcvyn)) {
            return false;
        }
        if(!A.areEqual(this.regdt, member0.regdt)) {
            return false;
        }
        if(!A.areEqual(this.giftreceived, member0.giftreceived)) {
            return false;
        }
        return this.isSleeping == member0.isSleeping ? this.isGroupMailReceivable == member0.isGroupMailReceivable : false;
    }

    public final String getEmail() {
        return this.email;
    }

    public final FavoriteState getFavoriteState() {
        if(A.areEqual("Y", this.followingyn)) {
            return A.areEqual("Y", this.notiyn) ? Subscribed.INSTANCE : UnSubscribed.INSTANCE;
        }
        return None.INSTANCE;
    }

    public final String getFollowingyn() {
        return this.followingyn;
    }

    public final String getFollowyn() {
        return this.followyn;
    }

    public final String getGiftreceived() {
        return this.giftreceived;
    }

    public final boolean getGiftreceivedToBoolean() {
        return A.areEqual("Y", this.giftreceived);
    }

    public final String getGrpcode() {
        return this.grpcode;
    }

    public final String getGrpid() {
        return this.grpid;
    }

    public final String getHomeVisitCnt() {
        return this.homeVisitCnt;
    }

    public final String getIdopenlvl() {
        return this.idopenlvl;
    }

    public final String getLastcntdt() {
        return this.lastcntdt;
    }

    public final String getLdtopenlvl() {
        return this.ldtopenlvl;
    }

    public final String getMailrcvyn() {
        return this.mailrcvyn;
    }

    public final boolean getMailrcvynToBoolean() {
        return A.areEqual("Y", this.mailrcvyn);
    }

    public final String getMsgrcvyn() {
        return this.msgrcvyn;
    }

    public final boolean getMsgrcvynToBoolean() {
        return A.areEqual("Y", this.msgrcvyn);
    }

    public final String getName() {
        return this.name;
    }

    public final String getNotiyn() {
        return this.notiyn;
    }

    public final String getProfileResetDttm() {
        return this.profileResetDttm;
    }

    public final Long getProfileResetDttmToLong() {
        if(this.profileResetDttm.length() > 0) {
            try {
                return K.parseYYYYMMddHHmmss(this.profileResetDttm).getTime();
            }
            catch(ParseException unused_ex) {
            }
        }
        return null;
    }

    public final String getProfileimage() {
        return this.profileimage;
    }

    public final String getRegdt() {
        return this.regdt;
    }

    // 去混淆评级： 低(20)
    public final String getRoleName() {
        return this.rolename.length() != 0 || !A.areEqual("0", this.rolecode) && !A.areEqual("1Z", this.rolecode) ? this.rolename : "활동중지";
    }

    public final String getRolecode() {
        return this.rolecode;
    }

    public final String getSaopenlvl() {
        return this.saopenlvl;
    }

    public final String getSexNage() {
        return this.sexNage;
    }

    public final String getUserid() {
        return this.userid;
    }

    @Override
    public int hashCode() {
        int v = j0.e(j0.e(j0.e(j0.e(j0.e(j0.e(j0.f(j0.e(j0.e(j0.e(j0.e(j0.e(j0.e(this.name.hashCode() * 0x1F, 0x1F, this.rolecode), 0x1F, this.rolename), 0x1F, this.userid), 0x1F, this.grpid), 0x1F, this.grpcode), 0x1F, this.profileimage), 0x1F, this.isDefaultProfileImage), 0x1F, this.notiyn), 0x1F, this.followingyn), 0x1F, this.followyn), 0x1F, this.profileResetDttm), 0x1F, this.lastcntdt), 0x1F, this.email);
        return this.sexNage == null ? Boolean.hashCode(this.isGroupMailReceivable) + j0.f(j0.e(j0.e(j0.e(j0.e(j0.e(j0.e(j0.e(j0.e(j0.f(v * 0x1F, 0x1F, this.isNoReadPermMemeberInfo), 0x1F, this.homeVisitCnt), 0x1F, this.idopenlvl), 0x1F, this.saopenlvl), 0x1F, this.ldtopenlvl), 0x1F, this.mailrcvyn), 0x1F, this.msgrcvyn), 0x1F, this.regdt), 0x1F, this.giftreceived), 0x1F, this.isSleeping) : Boolean.hashCode(this.isGroupMailReceivable) + j0.f(j0.e(j0.e(j0.e(j0.e(j0.e(j0.e(j0.e(j0.e(j0.f((v + this.sexNage.hashCode()) * 0x1F, 0x1F, this.isNoReadPermMemeberInfo), 0x1F, this.homeVisitCnt), 0x1F, this.idopenlvl), 0x1F, this.saopenlvl), 0x1F, this.ldtopenlvl), 0x1F, this.mailrcvyn), 0x1F, this.msgrcvyn), 0x1F, this.regdt), 0x1F, this.giftreceived), 0x1F, this.isSleeping);
    }

    public final boolean isDefaultProfileImage() {
        return this.isDefaultProfileImage;
    }

    public final boolean isFollowable() {
        return A.areEqual("Y", this.followyn);
    }

    public final boolean isGroupMailReceivable() {
        return this.isGroupMailReceivable;
    }

    public final boolean isNoReadPermMemeberInfo() {
        return this.isNoReadPermMemeberInfo;
    }

    public final boolean isSleeping() {
        return this.isSleeping;
    }

    public final void setGiftreceived(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.giftreceived = s;
    }

    public final void setIdopenlvl(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.idopenlvl = s;
    }

    public final void setLdtopenlvl(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.ldtopenlvl = s;
    }

    public final void setMailrcvyn(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.mailrcvyn = s;
    }

    public final void setMsgrcvyn(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.msgrcvyn = s;
    }

    public final void setSaopenlvl(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.saopenlvl = s;
    }

    @Override
    public String toString() {
        String s = this.idopenlvl;
        String s1 = this.saopenlvl;
        String s2 = this.ldtopenlvl;
        String s3 = this.mailrcvyn;
        String s4 = this.msgrcvyn;
        String s5 = this.giftreceived;
        StringBuilder stringBuilder0 = a.w("Member(name=", this.name, ", rolecode=", this.rolecode, ", rolename=");
        z.z(stringBuilder0, this.rolename, ", userid=", this.userid, ", grpid=");
        z.z(stringBuilder0, this.grpid, ", grpcode=", this.grpcode, ", profileimage=");
        stringBuilder0.append(this.profileimage);
        stringBuilder0.append(", isDefaultProfileImage=");
        stringBuilder0.append(this.isDefaultProfileImage);
        stringBuilder0.append(", notiyn=");
        z.z(stringBuilder0, this.notiyn, ", followingyn=", this.followingyn, ", followyn=");
        z.z(stringBuilder0, this.followyn, ", profileResetDttm=", this.profileResetDttm, ", lastcntdt=");
        z.z(stringBuilder0, this.lastcntdt, ", email=", this.email, ", sexNage=");
        stringBuilder0.append(this.sexNage);
        stringBuilder0.append(", isNoReadPermMemeberInfo=");
        stringBuilder0.append(this.isNoReadPermMemeberInfo);
        stringBuilder0.append(", homeVisitCnt=");
        z.z(stringBuilder0, this.homeVisitCnt, ", idopenlvl=", s, ", saopenlvl=");
        z.z(stringBuilder0, s1, ", ldtopenlvl=", s2, ", mailrcvyn=");
        z.z(stringBuilder0, s3, ", msgrcvyn=", s4, ", regdt=");
        z.z(stringBuilder0, this.regdt, ", giftreceived=", s5, ", isSleeping=");
        stringBuilder0.append(this.isSleeping);
        stringBuilder0.append(", isGroupMailReceivable=");
        stringBuilder0.append(this.isGroupMailReceivable);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }
}

