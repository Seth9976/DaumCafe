package net.daum.android.cafe.model;

import androidx.compose.animation.j0;
import com.google.common.base.z;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b-\n\u0002\u0018\u0002\n\u0002\b\u001B\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B\u00D1\u0001\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\u0004\u0012\u0006\u0010\b\u001A\u00020\u0004\u0012\u0006\u0010\t\u001A\u00020\u0004\u0012\u0006\u0010\n\u001A\u00020\u0004\u0012\u0006\u0010\u000B\u001A\u00020\f\u0012\u0006\u0010\r\u001A\u00020\f\u0012\u0006\u0010\u000E\u001A\u00020\u000F\u0012\b\b\u0002\u0010\u0010\u001A\u00020\f\u0012\u0006\u0010\u0011\u001A\u00020\u0004\u0012\u0006\u0010\u0012\u001A\u00020\u0013\u0012\u0006\u0010\u0014\u001A\u00020\u0013\u0012\u0006\u0010\u0015\u001A\u00020\u0004\u0012\u0006\u0010\u0016\u001A\u00020\u0013\u0012\u0006\u0010\u0017\u001A\u00020\u0018\u0012\u0006\u0010\u0019\u001A\u00020\u001A\u0012\u0006\u0010\u001B\u001A\u00020\u0004\u0012\u0006\u0010\u001C\u001A\u00020\u0004\u0012\u0006\u0010\u001D\u001A\u00020\u0004\u0012\b\u0010\u001E\u001A\u0004\u0018\u00010\u001F\u0012\b\u0010 \u001A\u0004\u0018\u00010!\u0012\b\u0010\"\u001A\u0004\u0018\u00010#\u0012\b\u0010$\u001A\u0004\u0018\u00010%\u00A2\u0006\u0004\b&\u0010\'J\u0010\u0010P\u001A\n Q*\u0004\u0018\u00010\u00040\u0004H\u0002J\u0006\u0010R\u001A\u00020SJ\t\u0010T\u001A\u00020\u0004H\u00C6\u0003J\t\u0010U\u001A\u00020\u0006H\u00C6\u0003J\t\u0010V\u001A\u00020\u0004H\u00C6\u0003J\t\u0010W\u001A\u00020\u0004H\u00C6\u0003J\t\u0010X\u001A\u00020\u0004H\u00C6\u0003J\t\u0010Y\u001A\u00020\u0004H\u00C6\u0003J\t\u0010Z\u001A\u00020\fH\u00C6\u0003J\t\u0010[\u001A\u00020\fH\u00C6\u0003J\t\u0010\\\u001A\u00020\u000FH\u00C6\u0003J\t\u0010]\u001A\u00020\fH\u00C6\u0003J\t\u0010^\u001A\u00020\u0004H\u00C6\u0003J\t\u0010_\u001A\u00020\u0013H\u00C6\u0003J\t\u0010`\u001A\u00020\u0013H\u00C6\u0003J\t\u0010a\u001A\u00020\u0004H\u00C6\u0003J\t\u0010b\u001A\u00020\u0013H\u00C6\u0003J\t\u0010c\u001A\u00020\u0018H\u00C6\u0003J\t\u0010d\u001A\u00020\u001AH\u00C6\u0003J\t\u0010e\u001A\u00020\u0004H\u00C6\u0003J\t\u0010f\u001A\u00020\u0004H\u00C6\u0003J\t\u0010g\u001A\u00020\u0004H\u00C6\u0003J\u000B\u0010h\u001A\u0004\u0018\u00010\u001FH\u00C6\u0003J\u000B\u0010i\u001A\u0004\u0018\u00010!H\u00C6\u0003J\u000B\u0010j\u001A\u0004\u0018\u00010#H\u00C6\u0003J\u000B\u0010k\u001A\u0004\u0018\u00010%H\u00C6\u0003J\u0081\u0002\u0010l\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u00062\b\b\u0002\u0010\u0007\u001A\u00020\u00042\b\b\u0002\u0010\b\u001A\u00020\u00042\b\b\u0002\u0010\t\u001A\u00020\u00042\b\b\u0002\u0010\n\u001A\u00020\u00042\b\b\u0002\u0010\u000B\u001A\u00020\f2\b\b\u0002\u0010\r\u001A\u00020\f2\b\b\u0002\u0010\u000E\u001A\u00020\u000F2\b\b\u0002\u0010\u0010\u001A\u00020\f2\b\b\u0002\u0010\u0011\u001A\u00020\u00042\b\b\u0002\u0010\u0012\u001A\u00020\u00132\b\b\u0002\u0010\u0014\u001A\u00020\u00132\b\b\u0002\u0010\u0015\u001A\u00020\u00042\b\b\u0002\u0010\u0016\u001A\u00020\u00132\b\b\u0002\u0010\u0017\u001A\u00020\u00182\b\b\u0002\u0010\u0019\u001A\u00020\u001A2\b\b\u0002\u0010\u001B\u001A\u00020\u00042\b\b\u0002\u0010\u001C\u001A\u00020\u00042\b\b\u0002\u0010\u001D\u001A\u00020\u00042\n\b\u0002\u0010\u001E\u001A\u0004\u0018\u00010\u001F2\n\b\u0002\u0010 \u001A\u0004\u0018\u00010!2\n\b\u0002\u0010\"\u001A\u0004\u0018\u00010#2\n\b\u0002\u0010$\u001A\u0004\u0018\u00010%H\u00C6\u0001J\u0013\u0010m\u001A\u00020\f2\b\u0010n\u001A\u0004\u0018\u00010oH\u00D6\u0003J\t\u0010p\u001A\u00020\u0013H\u00D6\u0001J\t\u0010q\u001A\u00020\u0004H\u00D6\u0001R\u0011\u0010\u0003\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b(\u0010)R\u0011\u0010\u0005\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b*\u0010+R\u0011\u0010\u0007\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b,\u0010)R\u0011\u0010\b\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b-\u0010)R\u0011\u0010\t\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b.\u0010)R\u0011\u0010\n\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b/\u0010)R\u0011\u0010\u000B\u001A\u00020\f\u00A2\u0006\b\n\u0000\u001A\u0004\b\u000B\u00100R\u0011\u0010\r\u001A\u00020\f\u00A2\u0006\b\n\u0000\u001A\u0004\b\r\u00100R\u0011\u0010\u000E\u001A\u00020\u000F\u00A2\u0006\b\n\u0000\u001A\u0004\b1\u00102R\u001A\u0010\u0010\u001A\u00020\fX\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u0010\u00100\"\u0004\b3\u00104R\u0011\u0010\u0011\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b5\u0010)R\u0011\u0010\u0012\u001A\u00020\u0013\u00A2\u0006\b\n\u0000\u001A\u0004\b6\u00107R\u0011\u0010\u0014\u001A\u00020\u0013\u00A2\u0006\b\n\u0000\u001A\u0004\b8\u00107R\u0011\u0010\u0015\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b9\u0010)R\u0011\u0010\u0016\u001A\u00020\u0013\u00A2\u0006\b\n\u0000\u001A\u0004\b:\u00107R\u0011\u0010\u0017\u001A\u00020\u0018\u00A2\u0006\b\n\u0000\u001A\u0004\b;\u0010<R\u0011\u0010\u0019\u001A\u00020\u001A\u00A2\u0006\b\n\u0000\u001A\u0004\b=\u0010>R\u0011\u0010\u001B\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b?\u0010)R\u0011\u0010\u001C\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b@\u0010)R\u0011\u0010\u001D\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\bA\u0010)R\u0013\u0010\u001E\u001A\u0004\u0018\u00010\u001F\u00A2\u0006\b\n\u0000\u001A\u0004\bB\u0010CR\u0013\u0010 \u001A\u0004\u0018\u00010!\u00A2\u0006\b\n\u0000\u001A\u0004\bD\u0010ER\u0013\u0010\"\u001A\u0004\u0018\u00010#\u00A2\u0006\b\n\u0000\u001A\u0004\bF\u0010GR\u0013\u0010$\u001A\u0004\u0018\u00010%\u00A2\u0006\b\n\u0000\u001A\u0004\bH\u0010IR\u0011\u0010J\u001A\u00020\f8F\u00A2\u0006\u0006\u001A\u0004\bJ\u00100R\u0011\u0010K\u001A\u00020\f8F\u00A2\u0006\u0006\u001A\u0004\bK\u00100R\u0011\u0010L\u001A\u00020\f8F\u00A2\u0006\u0006\u001A\u0004\bL\u00100R\u0011\u0010M\u001A\u00020\u00048F\u00A2\u0006\u0006\u001A\u0004\bN\u0010)R\u0011\u0010O\u001A\u00020\f8F\u00A2\u0006\u0006\u001A\u0004\bO\u00100\u00A8\u0006r"}, d2 = {"Lnet/daum/android/cafe/model/CafeDataModel;", "Ljava/io/Serializable;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "grpid", "", "cafeInfo", "Lnet/daum/android/cafe/model/CafeInfo;", "iconImage", "homeImage", "defaultIconImage", "defaultHomeImage", "isDefaultIconImage", "", "isDefaultHomeImage", "member", "Lnet/daum/android/cafe/model/Member;", "isFavorite", "founder", "totalMember", "", "rank", "cafeRankingName", "appMember", "cafeStat", "Lnet/daum/android/cafe/model/CafeStat;", "cafeChat", "Lnet/daum/android/cafe/model/CafeChat;", "parCateId", "cateId", "cafeDesc", "appEntrance", "Lnet/daum/android/cafe/model/AppEntrance;", "promotionWebview", "Lnet/daum/android/cafe/model/PromotionWebview;", "cafeCalendar", "Lnet/daum/android/cafe/model/CafeCalendar;", "cafeBizInfo", "Lnet/daum/android/cafe/model/CafeBizInfo;", "<init>", "(Ljava/lang/String;Lnet/daum/android/cafe/model/CafeInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLnet/daum/android/cafe/model/Member;ZLjava/lang/String;IILjava/lang/String;ILnet/daum/android/cafe/model/CafeStat;Lnet/daum/android/cafe/model/CafeChat;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/model/AppEntrance;Lnet/daum/android/cafe/model/PromotionWebview;Lnet/daum/android/cafe/model/CafeCalendar;Lnet/daum/android/cafe/model/CafeBizInfo;)V", "getGrpid", "()Ljava/lang/String;", "getCafeInfo", "()Lnet/daum/android/cafe/model/CafeInfo;", "getIconImage", "getHomeImage", "getDefaultIconImage", "getDefaultHomeImage", "()Z", "getMember", "()Lnet/daum/android/cafe/model/Member;", "setFavorite", "(Z)V", "getFounder", "getTotalMember", "()I", "getRank", "getCafeRankingName", "getAppMember", "getCafeStat", "()Lnet/daum/android/cafe/model/CafeStat;", "getCafeChat", "()Lnet/daum/android/cafe/model/CafeChat;", "getParCateId", "getCateId", "getCafeDesc", "getAppEntrance", "()Lnet/daum/android/cafe/model/AppEntrance;", "getPromotionWebview", "()Lnet/daum/android/cafe/model/PromotionWebview;", "getCafeCalendar", "()Lnet/daum/android/cafe/model/CafeCalendar;", "getCafeBizInfo", "()Lnet/daum/android/cafe/model/CafeBizInfo;", "isGuest", "isMember", "isAdmin", "userid", "getUserid", "isUseChat", "getGuestRoleCode", "kotlin.jvm.PlatformType", "toCafe", "Lnet/daum/android/cafe/model/Cafe;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "copy", "equals", "other", "", "hashCode", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CafeDataModel implements Serializable, a {
    public static final int $stable = 8;
    private final AppEntrance appEntrance;
    private final int appMember;
    private final CafeBizInfo cafeBizInfo;
    private final CafeCalendar cafeCalendar;
    private final CafeChat cafeChat;
    private final String cafeDesc;
    private final CafeInfo cafeInfo;
    private final String cafeRankingName;
    private final CafeStat cafeStat;
    private final String cateId;
    private final String defaultHomeImage;
    private final String defaultIconImage;
    private final String founder;
    private final String grpid;
    private final String homeImage;
    private final String iconImage;
    private final boolean isDefaultHomeImage;
    private final boolean isDefaultIconImage;
    private boolean isFavorite;
    private final Member member;
    private final String parCateId;
    private final PromotionWebview promotionWebview;
    private final int rank;
    private final int totalMember;

    public CafeDataModel(String s, CafeInfo cafeInfo0, String s1, String s2, String s3, String s4, boolean z, boolean z1, Member member0, boolean z2, String s5, int v, int v1, String s6, int v2, CafeStat cafeStat0, CafeChat cafeChat0, String s7, String s8, String s9, AppEntrance appEntrance0, PromotionWebview promotionWebview0, CafeCalendar cafeCalendar0, CafeBizInfo cafeBizInfo0) {
        A.checkNotNullParameter(s, "grpid");
        A.checkNotNullParameter(cafeInfo0, "cafeInfo");
        A.checkNotNullParameter(s1, "iconImage");
        A.checkNotNullParameter(s2, "homeImage");
        A.checkNotNullParameter(s3, "defaultIconImage");
        A.checkNotNullParameter(s4, "defaultHomeImage");
        A.checkNotNullParameter(member0, "member");
        A.checkNotNullParameter(s5, "founder");
        A.checkNotNullParameter(s6, "cafeRankingName");
        A.checkNotNullParameter(cafeStat0, "cafeStat");
        A.checkNotNullParameter(cafeChat0, "cafeChat");
        A.checkNotNullParameter(s7, "parCateId");
        A.checkNotNullParameter(s8, "cateId");
        A.checkNotNullParameter(s9, "cafeDesc");
        super();
        this.grpid = s;
        this.cafeInfo = cafeInfo0;
        this.iconImage = s1;
        this.homeImage = s2;
        this.defaultIconImage = s3;
        this.defaultHomeImage = s4;
        this.isDefaultIconImage = z;
        this.isDefaultHomeImage = z1;
        this.member = member0;
        this.isFavorite = z2;
        this.founder = s5;
        this.totalMember = v;
        this.rank = v1;
        this.cafeRankingName = s6;
        this.appMember = v2;
        this.cafeStat = cafeStat0;
        this.cafeChat = cafeChat0;
        this.parCateId = s7;
        this.cateId = s8;
        this.cafeDesc = s9;
        this.appEntrance = appEntrance0;
        this.promotionWebview = promotionWebview0;
        this.cafeCalendar = cafeCalendar0;
        this.cafeBizInfo = cafeBizInfo0;
    }

    public CafeDataModel(String s, CafeInfo cafeInfo0, String s1, String s2, String s3, String s4, boolean z, boolean z1, Member member0, boolean z2, String s5, int v, int v1, String s6, int v2, CafeStat cafeStat0, CafeChat cafeChat0, String s7, String s8, String s9, AppEntrance appEntrance0, PromotionWebview promotionWebview0, CafeCalendar cafeCalendar0, CafeBizInfo cafeBizInfo0, int v3, s s10) {
        this(s, cafeInfo0, s1, s2, s3, s4, z, z1, member0, ((v3 & 0x200) == 0 ? z2 : false), s5, v, v1, s6, v2, cafeStat0, cafeChat0, s7, s8, s9, appEntrance0, promotionWebview0, cafeCalendar0, cafeBizInfo0);
    }

    public final String component1() {
        return this.grpid;
    }

    public final boolean component10() {
        return this.isFavorite;
    }

    public final String component11() {
        return this.founder;
    }

    public final int component12() {
        return this.totalMember;
    }

    public final int component13() {
        return this.rank;
    }

    public final String component14() {
        return this.cafeRankingName;
    }

    public final int component15() {
        return this.appMember;
    }

    public final CafeStat component16() {
        return this.cafeStat;
    }

    public final CafeChat component17() {
        return this.cafeChat;
    }

    public final String component18() {
        return this.parCateId;
    }

    public final String component19() {
        return this.cateId;
    }

    public final CafeInfo component2() {
        return this.cafeInfo;
    }

    public final String component20() {
        return this.cafeDesc;
    }

    public final AppEntrance component21() {
        return this.appEntrance;
    }

    public final PromotionWebview component22() {
        return this.promotionWebview;
    }

    public final CafeCalendar component23() {
        return this.cafeCalendar;
    }

    public final CafeBizInfo component24() {
        return this.cafeBizInfo;
    }

    public final String component3() {
        return this.iconImage;
    }

    public final String component4() {
        return this.homeImage;
    }

    public final String component5() {
        return this.defaultIconImage;
    }

    public final String component6() {
        return this.defaultHomeImage;
    }

    public final boolean component7() {
        return this.isDefaultIconImage;
    }

    public final boolean component8() {
        return this.isDefaultHomeImage;
    }

    public final Member component9() {
        return this.member;
    }

    public final CafeDataModel copy(String s, CafeInfo cafeInfo0, String s1, String s2, String s3, String s4, boolean z, boolean z1, Member member0, boolean z2, String s5, int v, int v1, String s6, int v2, CafeStat cafeStat0, CafeChat cafeChat0, String s7, String s8, String s9, AppEntrance appEntrance0, PromotionWebview promotionWebview0, CafeCalendar cafeCalendar0, CafeBizInfo cafeBizInfo0) {
        A.checkNotNullParameter(s, "grpid");
        A.checkNotNullParameter(cafeInfo0, "cafeInfo");
        A.checkNotNullParameter(s1, "iconImage");
        A.checkNotNullParameter(s2, "homeImage");
        A.checkNotNullParameter(s3, "defaultIconImage");
        A.checkNotNullParameter(s4, "defaultHomeImage");
        A.checkNotNullParameter(member0, "member");
        A.checkNotNullParameter(s5, "founder");
        A.checkNotNullParameter(s6, "cafeRankingName");
        A.checkNotNullParameter(cafeStat0, "cafeStat");
        A.checkNotNullParameter(cafeChat0, "cafeChat");
        A.checkNotNullParameter(s7, "parCateId");
        A.checkNotNullParameter(s8, "cateId");
        A.checkNotNullParameter(s9, "cafeDesc");
        return new CafeDataModel(s, cafeInfo0, s1, s2, s3, s4, z, z1, member0, z2, s5, v, v1, s6, v2, cafeStat0, cafeChat0, s7, s8, s9, appEntrance0, promotionWebview0, cafeCalendar0, cafeBizInfo0);
    }

    public static CafeDataModel copy$default(CafeDataModel cafeDataModel0, String s, CafeInfo cafeInfo0, String s1, String s2, String s3, String s4, boolean z, boolean z1, Member member0, boolean z2, String s5, int v, int v1, String s6, int v2, CafeStat cafeStat0, CafeChat cafeChat0, String s7, String s8, String s9, AppEntrance appEntrance0, PromotionWebview promotionWebview0, CafeCalendar cafeCalendar0, CafeBizInfo cafeBizInfo0, int v3, Object object0) {
        String s10 = (v3 & 1) == 0 ? s : cafeDataModel0.grpid;
        CafeInfo cafeInfo1 = (v3 & 2) == 0 ? cafeInfo0 : cafeDataModel0.cafeInfo;
        String s11 = (v3 & 4) == 0 ? s1 : cafeDataModel0.iconImage;
        String s12 = (v3 & 8) == 0 ? s2 : cafeDataModel0.homeImage;
        String s13 = (v3 & 16) == 0 ? s3 : cafeDataModel0.defaultIconImage;
        String s14 = (v3 & 0x20) == 0 ? s4 : cafeDataModel0.defaultHomeImage;
        boolean z3 = (v3 & 0x40) == 0 ? z : cafeDataModel0.isDefaultIconImage;
        boolean z4 = (v3 & 0x80) == 0 ? z1 : cafeDataModel0.isDefaultHomeImage;
        Member member1 = (v3 & 0x100) == 0 ? member0 : cafeDataModel0.member;
        boolean z5 = (v3 & 0x200) == 0 ? z2 : cafeDataModel0.isFavorite;
        String s15 = (v3 & 0x400) == 0 ? s5 : cafeDataModel0.founder;
        int v4 = (v3 & 0x800) == 0 ? v : cafeDataModel0.totalMember;
        int v5 = (v3 & 0x1000) == 0 ? v1 : cafeDataModel0.rank;
        String s16 = (v3 & 0x2000) == 0 ? s6 : cafeDataModel0.cafeRankingName;
        int v6 = (v3 & 0x4000) == 0 ? v2 : cafeDataModel0.appMember;
        CafeStat cafeStat1 = (v3 & 0x8000) == 0 ? cafeStat0 : cafeDataModel0.cafeStat;
        CafeChat cafeChat1 = (v3 & 0x10000) == 0 ? cafeChat0 : cafeDataModel0.cafeChat;
        String s17 = (v3 & 0x20000) == 0 ? s7 : cafeDataModel0.parCateId;
        String s18 = (v3 & 0x40000) == 0 ? s8 : cafeDataModel0.cateId;
        String s19 = (v3 & 0x80000) == 0 ? s9 : cafeDataModel0.cafeDesc;
        AppEntrance appEntrance1 = (v3 & 0x100000) == 0 ? appEntrance0 : cafeDataModel0.appEntrance;
        PromotionWebview promotionWebview1 = (v3 & 0x200000) == 0 ? promotionWebview0 : cafeDataModel0.promotionWebview;
        CafeCalendar cafeCalendar1 = (v3 & 0x400000) == 0 ? cafeCalendar0 : cafeDataModel0.cafeCalendar;
        return (v3 & 0x800000) == 0 ? cafeDataModel0.copy(s10, cafeInfo1, s11, s12, s13, s14, z3, z4, member1, z5, s15, v4, v5, s16, v6, cafeStat1, cafeChat1, s17, s18, s19, appEntrance1, promotionWebview1, cafeCalendar1, cafeBizInfo0) : cafeDataModel0.copy(s10, cafeInfo1, s11, s12, s13, s14, z3, z4, member1, z5, s15, v4, v5, s16, v6, cafeStat1, cafeChat1, s17, s18, s19, appEntrance1, promotionWebview1, cafeCalendar1, cafeDataModel0.cafeBizInfo);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof CafeDataModel)) {
            return false;
        }
        CafeDataModel cafeDataModel0 = (CafeDataModel)object0;
        if(!A.areEqual(this.grpid, cafeDataModel0.grpid)) {
            return false;
        }
        if(!A.areEqual(this.cafeInfo, cafeDataModel0.cafeInfo)) {
            return false;
        }
        if(!A.areEqual(this.iconImage, cafeDataModel0.iconImage)) {
            return false;
        }
        if(!A.areEqual(this.homeImage, cafeDataModel0.homeImage)) {
            return false;
        }
        if(!A.areEqual(this.defaultIconImage, cafeDataModel0.defaultIconImage)) {
            return false;
        }
        if(!A.areEqual(this.defaultHomeImage, cafeDataModel0.defaultHomeImage)) {
            return false;
        }
        if(this.isDefaultIconImage != cafeDataModel0.isDefaultIconImage) {
            return false;
        }
        if(this.isDefaultHomeImage != cafeDataModel0.isDefaultHomeImage) {
            return false;
        }
        if(!A.areEqual(this.member, cafeDataModel0.member)) {
            return false;
        }
        if(this.isFavorite != cafeDataModel0.isFavorite) {
            return false;
        }
        if(!A.areEqual(this.founder, cafeDataModel0.founder)) {
            return false;
        }
        if(this.totalMember != cafeDataModel0.totalMember) {
            return false;
        }
        if(this.rank != cafeDataModel0.rank) {
            return false;
        }
        if(!A.areEqual(this.cafeRankingName, cafeDataModel0.cafeRankingName)) {
            return false;
        }
        if(this.appMember != cafeDataModel0.appMember) {
            return false;
        }
        if(!A.areEqual(this.cafeStat, cafeDataModel0.cafeStat)) {
            return false;
        }
        if(!A.areEqual(this.cafeChat, cafeDataModel0.cafeChat)) {
            return false;
        }
        if(!A.areEqual(this.parCateId, cafeDataModel0.parCateId)) {
            return false;
        }
        if(!A.areEqual(this.cateId, cafeDataModel0.cateId)) {
            return false;
        }
        if(!A.areEqual(this.cafeDesc, cafeDataModel0.cafeDesc)) {
            return false;
        }
        if(!A.areEqual(this.appEntrance, cafeDataModel0.appEntrance)) {
            return false;
        }
        if(!A.areEqual(this.promotionWebview, cafeDataModel0.promotionWebview)) {
            return false;
        }
        return A.areEqual(this.cafeCalendar, cafeDataModel0.cafeCalendar) ? A.areEqual(this.cafeBizInfo, cafeDataModel0.cafeBizInfo) : false;
    }

    public final AppEntrance getAppEntrance() {
        return this.appEntrance;
    }

    public final int getAppMember() {
        return this.appMember;
    }

    public final CafeBizInfo getCafeBizInfo() {
        return this.cafeBizInfo;
    }

    public final CafeCalendar getCafeCalendar() {
        return this.cafeCalendar;
    }

    public final CafeChat getCafeChat() {
        return this.cafeChat;
    }

    public final String getCafeDesc() {
        return this.cafeDesc;
    }

    public final CafeInfo getCafeInfo() {
        return this.cafeInfo;
    }

    public final String getCafeRankingName() {
        return this.cafeRankingName;
    }

    public final CafeStat getCafeStat() {
        return this.cafeStat;
    }

    public final String getCateId() {
        return this.cateId;
    }

    public final String getDefaultHomeImage() {
        return this.defaultHomeImage;
    }

    public final String getDefaultIconImage() {
        return this.defaultIconImage;
    }

    public final String getFounder() {
        return this.founder;
    }

    public final String getGrpid() {
        return this.grpid;
    }

    private final String getGuestRoleCode() {
        return ((Rolecode)this.cafeInfo.getCafeRoleInfo().getRolecode().get(0)).getCode();
    }

    public final String getHomeImage() {
        return this.homeImage;
    }

    public final String getIconImage() {
        return this.iconImage;
    }

    public final Member getMember() {
        return this.member;
    }

    public final String getParCateId() {
        return this.parCateId;
    }

    public final PromotionWebview getPromotionWebview() {
        return this.promotionWebview;
    }

    public final int getRank() {
        return this.rank;
    }

    public final int getTotalMember() {
        return this.totalMember;
    }

    public final String getUserid() {
        String s = this.member.getUserid();
        A.checkNotNullExpressionValue(s, "getUserid(...)");
        return s;
    }

    @Override
    public int hashCode() {
        int v = j0.e(j0.e(j0.e((this.cafeChat.hashCode() + (this.cafeStat.hashCode() + j0.c(this.appMember, j0.e(j0.c(this.rank, j0.c(this.totalMember, j0.e(j0.f((this.member.hashCode() + j0.f(j0.f(j0.e(j0.e(j0.e(j0.e((this.cafeInfo.hashCode() + this.grpid.hashCode() * 0x1F) * 0x1F, 0x1F, this.iconImage), 0x1F, this.homeImage), 0x1F, this.defaultIconImage), 0x1F, this.defaultHomeImage), 0x1F, this.isDefaultIconImage), 0x1F, this.isDefaultHomeImage)) * 0x1F, 0x1F, this.isFavorite), 0x1F, this.founder), 0x1F), 0x1F), 0x1F, this.cafeRankingName), 0x1F)) * 0x1F) * 0x1F, 0x1F, this.parCateId), 0x1F, this.cateId), 0x1F, this.cafeDesc);
        int v1 = 0;
        int v2 = this.appEntrance == null ? 0 : this.appEntrance.hashCode();
        int v3 = this.promotionWebview == null ? 0 : this.promotionWebview.hashCode();
        int v4 = this.cafeCalendar == null ? 0 : this.cafeCalendar.hashCode();
        CafeBizInfo cafeBizInfo0 = this.cafeBizInfo;
        if(cafeBizInfo0 != null) {
            v1 = cafeBizInfo0.hashCode();
        }
        return (((v + v2) * 0x1F + v3) * 0x1F + v4) * 0x1F + v1;
    }

    public final boolean isAdmin() {
        return this.member.isAdmin();
    }

    public final boolean isDefaultHomeImage() {
        return this.isDefaultHomeImage;
    }

    public final boolean isDefaultIconImage() {
        return this.isDefaultIconImage;
    }

    public final boolean isFavorite() {
        return this.isFavorite;
    }

    public final boolean isGuest() {
        return A.areEqual(this.getGuestRoleCode(), this.member.getRolecode());
    }

    public final boolean isMember() {
        return !this.isGuest();
    }

    public final boolean isUseChat() {
        return this.cafeChat.getUseChat();
    }

    public final void setFavorite(boolean z) {
        this.isFavorite = z;
    }

    public final Cafe toCafe() {
        Cafe cafe0 = new Cafe();
        cafe0.setGrpname(this.cafeInfo.getName());
        cafe0.setIconImage(this.iconImage);
        cafe0.setGrpcode(this.cafeInfo.getGrpcode());
        cafe0.setGrpid(this.cafeInfo.getGrpid());
        cafe0.setFavorite(this.isFavorite);
        return cafe0;
    }

    @Override
    public String toString() {
        boolean z = this.isFavorite;
        StringBuilder stringBuilder0 = new StringBuilder("CafeDataModel(grpid=");
        stringBuilder0.append(this.grpid);
        stringBuilder0.append(", cafeInfo=");
        stringBuilder0.append(this.cafeInfo);
        stringBuilder0.append(", iconImage=");
        z.z(stringBuilder0, this.iconImage, ", homeImage=", this.homeImage, ", defaultIconImage=");
        z.z(stringBuilder0, this.defaultIconImage, ", defaultHomeImage=", this.defaultHomeImage, ", isDefaultIconImage=");
        stringBuilder0.append(this.isDefaultIconImage);
        stringBuilder0.append(", isDefaultHomeImage=");
        stringBuilder0.append(this.isDefaultHomeImage);
        stringBuilder0.append(", member=");
        stringBuilder0.append(this.member);
        stringBuilder0.append(", isFavorite=");
        stringBuilder0.append(z);
        stringBuilder0.append(", founder=");
        androidx.compose.ui.contentcapture.a.A(this.totalMember, this.founder, ", totalMember=", ", rank=", stringBuilder0);
        j0.y(this.rank, ", cafeRankingName=", this.cafeRankingName, ", appMember=", stringBuilder0);
        stringBuilder0.append(this.appMember);
        stringBuilder0.append(", cafeStat=");
        stringBuilder0.append(this.cafeStat);
        stringBuilder0.append(", cafeChat=");
        stringBuilder0.append(this.cafeChat);
        stringBuilder0.append(", parCateId=");
        stringBuilder0.append(this.parCateId);
        stringBuilder0.append(", cateId=");
        z.z(stringBuilder0, this.cateId, ", cafeDesc=", this.cafeDesc, ", appEntrance=");
        stringBuilder0.append(this.appEntrance);
        stringBuilder0.append(", promotionWebview=");
        stringBuilder0.append(this.promotionWebview);
        stringBuilder0.append(", cafeCalendar=");
        stringBuilder0.append(this.cafeCalendar);
        stringBuilder0.append(", cafeBizInfo=");
        stringBuilder0.append(this.cafeBizInfo);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }
}

