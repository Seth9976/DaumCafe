package net.daum.android.cafe.v5.data.model.cafe;

import B.e;
import androidx.compose.animation.j0;
import com.google.common.base.z;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.model.AppEntrance;
import net.daum.android.cafe.model.CafeBizInfo;
import net.daum.android.cafe.model.CafeCalendar;
import net.daum.android.cafe.model.CafeChat;
import net.daum.android.cafe.model.CafeDataModel;
import net.daum.android.cafe.model.CafeInfo;
import net.daum.android.cafe.model.CafeStat;
import net.daum.android.cafe.model.Member;
import net.daum.android.cafe.model.PromotionWebview;
import net.daum.android.cafe.model.RequestResult;
import net.daum.android.cafe.v5.data.base.a;

@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\bF\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003B\u0087\u0002\u0012\b\b\u0002\u0010\u0005\u001A\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001A\u00020\b\u0012\b\b\u0002\u0010\t\u001A\u00020\u0006\u0012\b\b\u0002\u0010\n\u001A\u00020\u0006\u0012\n\b\u0002\u0010\u000B\u001A\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\f\u001A\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\r\u001A\u0004\u0018\u00010\u000E\u0012\n\b\u0002\u0010\u000F\u001A\u0004\u0018\u00010\u000E\u0012\u0006\u0010\u0010\u001A\u00020\u0011\u0012\b\b\u0002\u0010\u0012\u001A\u00020\u0006\u0012\u0006\u0010\u0013\u001A\u00020\u0006\u0012\u0006\u0010\u0014\u001A\u00020\u0015\u0012\u0006\u0010\u0016\u001A\u00020\u0015\u0012\u0006\u0010\u0017\u001A\u00020\u0006\u0012\u0006\u0010\u0018\u001A\u00020\u0015\u0012\u0006\u0010\u0019\u001A\u00020\u001A\u0012\u0006\u0010\u001B\u001A\u00020\u001C\u0012\u0006\u0010\u001D\u001A\u00020\u0006\u0012\u0006\u0010\u001E\u001A\u00020\u0006\u0012\u0006\u0010\u001F\u001A\u00020\u0006\u0012\b\u0010 \u001A\u0004\u0018\u00010!\u0012\b\u0010\"\u001A\u0004\u0018\u00010#\u0012\b\u0010$\u001A\u0004\u0018\u00010%\u0012\b\u0010&\u001A\u0004\u0018\u00010\'\u0012\b\b\u0002\u0010(\u001A\u00020\u0006\u0012\b\b\u0002\u0010)\u001A\u00020\u0006\u0012\b\b\u0002\u0010*\u001A\u00020\u0015\u00A2\u0006\u0004\b+\u0010,J\b\u0010N\u001A\u00020\u0004H\u0016J\t\u0010O\u001A\u00020\u0006H\u00C6\u0003J\t\u0010P\u001A\u00020\bH\u00C6\u0003J\t\u0010Q\u001A\u00020\u0006H\u00C6\u0003J\t\u0010R\u001A\u00020\u0006H\u00C6\u0003J\u000B\u0010S\u001A\u0004\u0018\u00010\u0006H\u00C6\u0003J\u000B\u0010T\u001A\u0004\u0018\u00010\u0006H\u00C6\u0003J\u0010\u0010U\u001A\u0004\u0018\u00010\u000EH\u00C6\u0003\u00A2\u0006\u0002\u00105J\u0010\u0010V\u001A\u0004\u0018\u00010\u000EH\u00C6\u0003\u00A2\u0006\u0002\u00105J\t\u0010W\u001A\u00020\u0011H\u00C6\u0003J\t\u0010X\u001A\u00020\u0006H\u00C2\u0003J\t\u0010Y\u001A\u00020\u0006H\u00C6\u0003J\t\u0010Z\u001A\u00020\u0015H\u00C6\u0003J\t\u0010[\u001A\u00020\u0015H\u00C6\u0003J\t\u0010\\\u001A\u00020\u0006H\u00C6\u0003J\t\u0010]\u001A\u00020\u0015H\u00C6\u0003J\t\u0010^\u001A\u00020\u001AH\u00C6\u0003J\t\u0010_\u001A\u00020\u001CH\u00C6\u0003J\t\u0010`\u001A\u00020\u0006H\u00C6\u0003J\t\u0010a\u001A\u00020\u0006H\u00C6\u0003J\t\u0010b\u001A\u00020\u0006H\u00C6\u0003J\u000B\u0010c\u001A\u0004\u0018\u00010!H\u00C6\u0003J\u000B\u0010d\u001A\u0004\u0018\u00010#H\u00C6\u0003J\u000B\u0010e\u001A\u0004\u0018\u00010%H\u00C6\u0003J\u000B\u0010f\u001A\u0004\u0018\u00010\'H\u00C6\u0003J\t\u0010g\u001A\u00020\u0006H\u00C2\u0003J\t\u0010h\u001A\u00020\u0006H\u00C2\u0003J\t\u0010i\u001A\u00020\u0015H\u00C2\u0003J\u00AC\u0002\u0010j\u001A\u00020\u00002\b\b\u0002\u0010\u0005\u001A\u00020\u00062\b\b\u0002\u0010\u0007\u001A\u00020\b2\b\b\u0002\u0010\t\u001A\u00020\u00062\b\b\u0002\u0010\n\u001A\u00020\u00062\n\b\u0002\u0010\u000B\u001A\u0004\u0018\u00010\u00062\n\b\u0002\u0010\f\u001A\u0004\u0018\u00010\u00062\n\b\u0002\u0010\r\u001A\u0004\u0018\u00010\u000E2\n\b\u0002\u0010\u000F\u001A\u0004\u0018\u00010\u000E2\b\b\u0002\u0010\u0010\u001A\u00020\u00112\b\b\u0002\u0010\u0012\u001A\u00020\u00062\b\b\u0002\u0010\u0013\u001A\u00020\u00062\b\b\u0002\u0010\u0014\u001A\u00020\u00152\b\b\u0002\u0010\u0016\u001A\u00020\u00152\b\b\u0002\u0010\u0017\u001A\u00020\u00062\b\b\u0002\u0010\u0018\u001A\u00020\u00152\b\b\u0002\u0010\u0019\u001A\u00020\u001A2\b\b\u0002\u0010\u001B\u001A\u00020\u001C2\b\b\u0002\u0010\u001D\u001A\u00020\u00062\b\b\u0002\u0010\u001E\u001A\u00020\u00062\b\b\u0002\u0010\u001F\u001A\u00020\u00062\n\b\u0002\u0010 \u001A\u0004\u0018\u00010!2\n\b\u0002\u0010\"\u001A\u0004\u0018\u00010#2\n\b\u0002\u0010$\u001A\u0004\u0018\u00010%2\n\b\u0002\u0010&\u001A\u0004\u0018\u00010\'2\b\b\u0002\u0010(\u001A\u00020\u00062\b\b\u0002\u0010)\u001A\u00020\u00062\b\b\u0002\u0010*\u001A\u00020\u0015H\u00C6\u0001\u00A2\u0006\u0002\u0010kJ\u0013\u0010l\u001A\u00020\u000E2\b\u0010m\u001A\u0004\u0018\u00010nH\u00D6\u0003J\t\u0010o\u001A\u00020\u0015H\u00D6\u0001J\t\u0010p\u001A\u00020\u0006H\u00D6\u0001R\u0011\u0010\u0005\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b-\u0010.R\u0011\u0010\u0007\u001A\u00020\b\u00A2\u0006\b\n\u0000\u001A\u0004\b/\u00100R\u0011\u0010\t\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b1\u0010.R\u0011\u0010\n\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b2\u0010.R\u0013\u0010\u000B\u001A\u0004\u0018\u00010\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b3\u0010.R\u0013\u0010\f\u001A\u0004\u0018\u00010\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b4\u0010.R\u0015\u0010\r\u001A\u0004\u0018\u00010\u000E\u00A2\u0006\n\n\u0002\u00106\u001A\u0004\b\r\u00105R\u0015\u0010\u000F\u001A\u0004\u0018\u00010\u000E\u00A2\u0006\n\n\u0002\u00106\u001A\u0004\b\u000F\u00105R\u0011\u0010\u0010\u001A\u00020\u0011\u00A2\u0006\b\n\u0000\u001A\u0004\b7\u00108R\u000E\u0010\u0012\u001A\u00020\u0006X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0011\u0010\u0013\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b9\u0010.R\u0011\u0010\u0014\u001A\u00020\u0015\u00A2\u0006\b\n\u0000\u001A\u0004\b:\u0010;R\u0011\u0010\u0016\u001A\u00020\u0015\u00A2\u0006\b\n\u0000\u001A\u0004\b<\u0010;R\u0011\u0010\u0017\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b=\u0010.R\u0011\u0010\u0018\u001A\u00020\u0015\u00A2\u0006\b\n\u0000\u001A\u0004\b>\u0010;R\u0011\u0010\u0019\u001A\u00020\u001A\u00A2\u0006\b\n\u0000\u001A\u0004\b?\u0010@R\u0011\u0010\u001B\u001A\u00020\u001C\u00A2\u0006\b\n\u0000\u001A\u0004\bA\u0010BR\u0011\u0010\u001D\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\bC\u0010.R\u0011\u0010\u001E\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\bD\u0010.R\u0011\u0010\u001F\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\bE\u0010.R\u0013\u0010 \u001A\u0004\u0018\u00010!\u00A2\u0006\b\n\u0000\u001A\u0004\bF\u0010GR\u0013\u0010\"\u001A\u0004\u0018\u00010#\u00A2\u0006\b\n\u0000\u001A\u0004\bH\u0010IR\u0013\u0010$\u001A\u0004\u0018\u00010%\u00A2\u0006\b\n\u0000\u001A\u0004\bJ\u0010KR\u0013\u0010&\u001A\u0004\u0018\u00010\'\u00A2\u0006\b\n\u0000\u001A\u0004\bL\u0010MR\u000E\u0010(\u001A\u00020\u0006X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010)\u001A\u00020\u0006X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010*\u001A\u00020\u0015X\u0082\u0004\u00A2\u0006\u0002\n\u0000\u00A8\u0006q"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/cafe/CafeDataDTO;", "Lnet/daum/android/cafe/model/RequestResult;", "Ljava/io/Serializable;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/model/CafeDataModel;", "grpid", "", "cafeInfo", "Lnet/daum/android/cafe/model/CafeInfo;", "iconImage", "homeImage", "defaultIconImage", "defaultHomeImage", "isIconImageDefault", "", "isHomeImageDefault", "member", "Lnet/daum/android/cafe/model/Member;", "favoriteYn", "founder", "totalMember", "", "rank", "cafeRankingName", "appMember", "cafeStat", "Lnet/daum/android/cafe/model/CafeStat;", "cafeChat", "Lnet/daum/android/cafe/model/CafeChat;", "parCateId", "cateId", "cafeDesc", "appEntrance", "Lnet/daum/android/cafe/model/AppEntrance;", "promotionWebview", "Lnet/daum/android/cafe/model/PromotionWebview;", "cafeCalendar", "Lnet/daum/android/cafe/model/CafeCalendar;", "cafeBizInfo", "Lnet/daum/android/cafe/model/CafeBizInfo;", "founderUserid", "pubDate", "favoriteCnt", "<init>", "(Ljava/lang/String;Lnet/daum/android/cafe/model/CafeInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Lnet/daum/android/cafe/model/Member;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;ILnet/daum/android/cafe/model/CafeStat;Lnet/daum/android/cafe/model/CafeChat;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/model/AppEntrance;Lnet/daum/android/cafe/model/PromotionWebview;Lnet/daum/android/cafe/model/CafeCalendar;Lnet/daum/android/cafe/model/CafeBizInfo;Ljava/lang/String;Ljava/lang/String;I)V", "getGrpid", "()Ljava/lang/String;", "getCafeInfo", "()Lnet/daum/android/cafe/model/CafeInfo;", "getIconImage", "getHomeImage", "getDefaultIconImage", "getDefaultHomeImage", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getMember", "()Lnet/daum/android/cafe/model/Member;", "getFounder", "getTotalMember", "()I", "getRank", "getCafeRankingName", "getAppMember", "getCafeStat", "()Lnet/daum/android/cafe/model/CafeStat;", "getCafeChat", "()Lnet/daum/android/cafe/model/CafeChat;", "getParCateId", "getCateId", "getCafeDesc", "getAppEntrance", "()Lnet/daum/android/cafe/model/AppEntrance;", "getPromotionWebview", "()Lnet/daum/android/cafe/model/PromotionWebview;", "getCafeCalendar", "()Lnet/daum/android/cafe/model/CafeCalendar;", "getCafeBizInfo", "()Lnet/daum/android/cafe/model/CafeBizInfo;", "toModel", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "copy", "(Ljava/lang/String;Lnet/daum/android/cafe/model/CafeInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Lnet/daum/android/cafe/model/Member;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;ILnet/daum/android/cafe/model/CafeStat;Lnet/daum/android/cafe/model/CafeChat;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/model/AppEntrance;Lnet/daum/android/cafe/model/PromotionWebview;Lnet/daum/android/cafe/model/CafeCalendar;Lnet/daum/android/cafe/model/CafeBizInfo;Ljava/lang/String;Ljava/lang/String;I)Lnet/daum/android/cafe/v5/data/model/cafe/CafeDataDTO;", "equals", "other", "", "hashCode", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CafeDataDTO extends RequestResult implements Serializable, a {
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
    private final int favoriteCnt;
    private final String favoriteYn;
    private final String founder;
    private final String founderUserid;
    private final String grpid;
    private final String homeImage;
    private final String iconImage;
    private final Boolean isHomeImageDefault;
    private final Boolean isIconImageDefault;
    private final Member member;
    private final String parCateId;
    private final PromotionWebview promotionWebview;
    private final String pubDate;
    private final int rank;
    private final int totalMember;

    public CafeDataDTO(String s, CafeInfo cafeInfo0, String s1, String s2, String s3, String s4, Boolean boolean0, Boolean boolean1, Member member0, String s5, String s6, int v, int v1, String s7, int v2, CafeStat cafeStat0, CafeChat cafeChat0, String s8, String s9, String s10, AppEntrance appEntrance0, PromotionWebview promotionWebview0, CafeCalendar cafeCalendar0, CafeBizInfo cafeBizInfo0, String s11, String s12, int v3) {
        A.checkNotNullParameter(s, "grpid");
        A.checkNotNullParameter(cafeInfo0, "cafeInfo");
        A.checkNotNullParameter(s1, "iconImage");
        A.checkNotNullParameter(s2, "homeImage");
        A.checkNotNullParameter(member0, "member");
        A.checkNotNullParameter(s5, "favoriteYn");
        A.checkNotNullParameter(s6, "founder");
        A.checkNotNullParameter(s7, "cafeRankingName");
        A.checkNotNullParameter(cafeStat0, "cafeStat");
        A.checkNotNullParameter(cafeChat0, "cafeChat");
        A.checkNotNullParameter(s8, "parCateId");
        A.checkNotNullParameter(s9, "cateId");
        A.checkNotNullParameter(s10, "cafeDesc");
        A.checkNotNullParameter(s11, "founderUserid");
        A.checkNotNullParameter(s12, "pubDate");
        super();
        this.grpid = s;
        this.cafeInfo = cafeInfo0;
        this.iconImage = s1;
        this.homeImage = s2;
        this.defaultIconImage = s3;
        this.defaultHomeImage = s4;
        this.isIconImageDefault = boolean0;
        this.isHomeImageDefault = boolean1;
        this.member = member0;
        this.favoriteYn = s5;
        this.founder = s6;
        this.totalMember = v;
        this.rank = v1;
        this.cafeRankingName = s7;
        this.appMember = v2;
        this.cafeStat = cafeStat0;
        this.cafeChat = cafeChat0;
        this.parCateId = s8;
        this.cateId = s9;
        this.cafeDesc = s10;
        this.appEntrance = appEntrance0;
        this.promotionWebview = promotionWebview0;
        this.cafeCalendar = cafeCalendar0;
        this.cafeBizInfo = cafeBizInfo0;
        this.founderUserid = s11;
        this.pubDate = s12;
        this.favoriteCnt = v3;
    }

    public CafeDataDTO(String s, CafeInfo cafeInfo0, String s1, String s2, String s3, String s4, Boolean boolean0, Boolean boolean1, Member member0, String s5, String s6, int v, int v1, String s7, int v2, CafeStat cafeStat0, CafeChat cafeChat0, String s8, String s9, String s10, AppEntrance appEntrance0, PromotionWebview promotionWebview0, CafeCalendar cafeCalendar0, CafeBizInfo cafeBizInfo0, String s11, String s12, int v3, int v4, s s13) {
        this(((v4 & 1) == 0 ? s : ""), ((v4 & 2) == 0 ? cafeInfo0 : new CafeInfo()), ((v4 & 4) == 0 ? s1 : ""), ((v4 & 8) == 0 ? s2 : ""), ((v4 & 16) == 0 ? s3 : ""), ((v4 & 0x20) == 0 ? s4 : ""), ((v4 & 0x40) == 0 ? boolean0 : Boolean.TRUE), ((v4 & 0x80) == 0 ? boolean1 : Boolean.TRUE), member0, ((v4 & 0x200) == 0 ? s5 : ""), s6, v, v1, s7, v2, cafeStat0, cafeChat0, s8, s9, s10, appEntrance0, promotionWebview0, cafeCalendar0, cafeBizInfo0, ((0x1000000 & v4) == 0 ? s11 : ""), ((0x2000000 & v4) == 0 ? s12 : ""), ((v4 & 0x4000000) == 0 ? v3 : 0));
    }

    public final String component1() {
        return this.grpid;
    }

    private final String component10() {
        return this.favoriteYn;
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

    private final String component25() {
        return this.founderUserid;
    }

    private final String component26() {
        return this.pubDate;
    }

    private final int component27() {
        return this.favoriteCnt;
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

    public final Boolean component7() {
        return this.isIconImageDefault;
    }

    public final Boolean component8() {
        return this.isHomeImageDefault;
    }

    public final Member component9() {
        return this.member;
    }

    public final CafeDataDTO copy(String s, CafeInfo cafeInfo0, String s1, String s2, String s3, String s4, Boolean boolean0, Boolean boolean1, Member member0, String s5, String s6, int v, int v1, String s7, int v2, CafeStat cafeStat0, CafeChat cafeChat0, String s8, String s9, String s10, AppEntrance appEntrance0, PromotionWebview promotionWebview0, CafeCalendar cafeCalendar0, CafeBizInfo cafeBizInfo0, String s11, String s12, int v3) {
        A.checkNotNullParameter(s, "grpid");
        A.checkNotNullParameter(cafeInfo0, "cafeInfo");
        A.checkNotNullParameter(s1, "iconImage");
        A.checkNotNullParameter(s2, "homeImage");
        A.checkNotNullParameter(member0, "member");
        A.checkNotNullParameter(s5, "favoriteYn");
        A.checkNotNullParameter(s6, "founder");
        A.checkNotNullParameter(s7, "cafeRankingName");
        A.checkNotNullParameter(cafeStat0, "cafeStat");
        A.checkNotNullParameter(cafeChat0, "cafeChat");
        A.checkNotNullParameter(s8, "parCateId");
        A.checkNotNullParameter(s9, "cateId");
        A.checkNotNullParameter(s10, "cafeDesc");
        A.checkNotNullParameter(s11, "founderUserid");
        A.checkNotNullParameter(s12, "pubDate");
        return new CafeDataDTO(s, cafeInfo0, s1, s2, s3, s4, boolean0, boolean1, member0, s5, s6, v, v1, s7, v2, cafeStat0, cafeChat0, s8, s9, s10, appEntrance0, promotionWebview0, cafeCalendar0, cafeBizInfo0, s11, s12, v3);
    }

    public static CafeDataDTO copy$default(CafeDataDTO cafeDataDTO0, String s, CafeInfo cafeInfo0, String s1, String s2, String s3, String s4, Boolean boolean0, Boolean boolean1, Member member0, String s5, String s6, int v, int v1, String s7, int v2, CafeStat cafeStat0, CafeChat cafeChat0, String s8, String s9, String s10, AppEntrance appEntrance0, PromotionWebview promotionWebview0, CafeCalendar cafeCalendar0, CafeBizInfo cafeBizInfo0, String s11, String s12, int v3, int v4, Object object0) {
        String s13 = (v4 & 1) == 0 ? s : cafeDataDTO0.grpid;
        CafeInfo cafeInfo1 = (v4 & 2) == 0 ? cafeInfo0 : cafeDataDTO0.cafeInfo;
        String s14 = (v4 & 4) == 0 ? s1 : cafeDataDTO0.iconImage;
        String s15 = (v4 & 8) == 0 ? s2 : cafeDataDTO0.homeImage;
        String s16 = (v4 & 16) == 0 ? s3 : cafeDataDTO0.defaultIconImage;
        String s17 = (v4 & 0x20) == 0 ? s4 : cafeDataDTO0.defaultHomeImage;
        Boolean boolean2 = (v4 & 0x40) == 0 ? boolean0 : cafeDataDTO0.isIconImageDefault;
        Boolean boolean3 = (v4 & 0x80) == 0 ? boolean1 : cafeDataDTO0.isHomeImageDefault;
        Member member1 = (v4 & 0x100) == 0 ? member0 : cafeDataDTO0.member;
        String s18 = (v4 & 0x200) == 0 ? s5 : cafeDataDTO0.favoriteYn;
        String s19 = (v4 & 0x400) == 0 ? s6 : cafeDataDTO0.founder;
        int v5 = (v4 & 0x800) == 0 ? v : cafeDataDTO0.totalMember;
        int v6 = (v4 & 0x1000) == 0 ? v1 : cafeDataDTO0.rank;
        String s20 = (v4 & 0x2000) == 0 ? s7 : cafeDataDTO0.cafeRankingName;
        int v7 = (v4 & 0x4000) == 0 ? v2 : cafeDataDTO0.appMember;
        CafeStat cafeStat1 = (v4 & 0x8000) == 0 ? cafeStat0 : cafeDataDTO0.cafeStat;
        CafeChat cafeChat1 = (v4 & 0x10000) == 0 ? cafeChat0 : cafeDataDTO0.cafeChat;
        String s21 = (v4 & 0x20000) == 0 ? s8 : cafeDataDTO0.parCateId;
        String s22 = (v4 & 0x40000) == 0 ? s9 : cafeDataDTO0.cateId;
        String s23 = (v4 & 0x80000) == 0 ? s10 : cafeDataDTO0.cafeDesc;
        AppEntrance appEntrance1 = (v4 & 0x100000) == 0 ? appEntrance0 : cafeDataDTO0.appEntrance;
        PromotionWebview promotionWebview1 = (v4 & 0x200000) == 0 ? promotionWebview0 : cafeDataDTO0.promotionWebview;
        CafeCalendar cafeCalendar1 = (v4 & 0x400000) == 0 ? cafeCalendar0 : cafeDataDTO0.cafeCalendar;
        CafeBizInfo cafeBizInfo1 = (v4 & 0x800000) == 0 ? cafeBizInfo0 : cafeDataDTO0.cafeBizInfo;
        String s24 = (v4 & 0x1000000) == 0 ? s11 : cafeDataDTO0.founderUserid;
        String s25 = (v4 & 0x2000000) == 0 ? s12 : cafeDataDTO0.pubDate;
        return (v4 & 0x4000000) == 0 ? cafeDataDTO0.copy(s13, cafeInfo1, s14, s15, s16, s17, boolean2, boolean3, member1, s18, s19, v5, v6, s20, v7, cafeStat1, cafeChat1, s21, s22, s23, appEntrance1, promotionWebview1, cafeCalendar1, cafeBizInfo1, s24, s25, v3) : cafeDataDTO0.copy(s13, cafeInfo1, s14, s15, s16, s17, boolean2, boolean3, member1, s18, s19, v5, v6, s20, v7, cafeStat1, cafeChat1, s21, s22, s23, appEntrance1, promotionWebview1, cafeCalendar1, cafeBizInfo1, s24, s25, cafeDataDTO0.favoriteCnt);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof CafeDataDTO)) {
            return false;
        }
        CafeDataDTO cafeDataDTO0 = (CafeDataDTO)object0;
        if(!A.areEqual(this.grpid, cafeDataDTO0.grpid)) {
            return false;
        }
        if(!A.areEqual(this.cafeInfo, cafeDataDTO0.cafeInfo)) {
            return false;
        }
        if(!A.areEqual(this.iconImage, cafeDataDTO0.iconImage)) {
            return false;
        }
        if(!A.areEqual(this.homeImage, cafeDataDTO0.homeImage)) {
            return false;
        }
        if(!A.areEqual(this.defaultIconImage, cafeDataDTO0.defaultIconImage)) {
            return false;
        }
        if(!A.areEqual(this.defaultHomeImage, cafeDataDTO0.defaultHomeImage)) {
            return false;
        }
        if(!A.areEqual(this.isIconImageDefault, cafeDataDTO0.isIconImageDefault)) {
            return false;
        }
        if(!A.areEqual(this.isHomeImageDefault, cafeDataDTO0.isHomeImageDefault)) {
            return false;
        }
        if(!A.areEqual(this.member, cafeDataDTO0.member)) {
            return false;
        }
        if(!A.areEqual(this.favoriteYn, cafeDataDTO0.favoriteYn)) {
            return false;
        }
        if(!A.areEqual(this.founder, cafeDataDTO0.founder)) {
            return false;
        }
        if(this.totalMember != cafeDataDTO0.totalMember) {
            return false;
        }
        if(this.rank != cafeDataDTO0.rank) {
            return false;
        }
        if(!A.areEqual(this.cafeRankingName, cafeDataDTO0.cafeRankingName)) {
            return false;
        }
        if(this.appMember != cafeDataDTO0.appMember) {
            return false;
        }
        if(!A.areEqual(this.cafeStat, cafeDataDTO0.cafeStat)) {
            return false;
        }
        if(!A.areEqual(this.cafeChat, cafeDataDTO0.cafeChat)) {
            return false;
        }
        if(!A.areEqual(this.parCateId, cafeDataDTO0.parCateId)) {
            return false;
        }
        if(!A.areEqual(this.cateId, cafeDataDTO0.cateId)) {
            return false;
        }
        if(!A.areEqual(this.cafeDesc, cafeDataDTO0.cafeDesc)) {
            return false;
        }
        if(!A.areEqual(this.appEntrance, cafeDataDTO0.appEntrance)) {
            return false;
        }
        if(!A.areEqual(this.promotionWebview, cafeDataDTO0.promotionWebview)) {
            return false;
        }
        if(!A.areEqual(this.cafeCalendar, cafeDataDTO0.cafeCalendar)) {
            return false;
        }
        if(!A.areEqual(this.cafeBizInfo, cafeDataDTO0.cafeBizInfo)) {
            return false;
        }
        if(!A.areEqual(this.founderUserid, cafeDataDTO0.founderUserid)) {
            return false;
        }
        return A.areEqual(this.pubDate, cafeDataDTO0.pubDate) ? this.favoriteCnt == cafeDataDTO0.favoriteCnt : false;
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

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = j0.e(j0.e(j0.e((this.cafeChat.hashCode() + (this.cafeStat.hashCode() + j0.c(this.appMember, j0.e(j0.c(this.rank, j0.c(this.totalMember, j0.e(j0.e((this.member.hashCode() + ((((j0.e(j0.e((this.cafeInfo.hashCode() + this.grpid.hashCode() * 0x1F) * 0x1F, 0x1F, this.iconImage), 0x1F, this.homeImage) + (this.defaultIconImage == null ? 0 : this.defaultIconImage.hashCode())) * 0x1F + (this.defaultHomeImage == null ? 0 : this.defaultHomeImage.hashCode())) * 0x1F + (this.isIconImageDefault == null ? 0 : this.isIconImageDefault.hashCode())) * 0x1F + (this.isHomeImageDefault == null ? 0 : this.isHomeImageDefault.hashCode())) * 0x1F) * 0x1F, 0x1F, this.favoriteYn), 0x1F, this.founder), 0x1F), 0x1F), 0x1F, this.cafeRankingName), 0x1F)) * 0x1F) * 0x1F, 0x1F, this.parCateId), 0x1F, this.cateId), 0x1F, this.cafeDesc);
        int v2 = this.appEntrance == null ? 0 : this.appEntrance.hashCode();
        int v3 = this.promotionWebview == null ? 0 : this.promotionWebview.hashCode();
        int v4 = this.cafeCalendar == null ? 0 : this.cafeCalendar.hashCode();
        CafeBizInfo cafeBizInfo0 = this.cafeBizInfo;
        if(cafeBizInfo0 != null) {
            v = cafeBizInfo0.hashCode();
        }
        return this.favoriteCnt + j0.e(j0.e(((((v1 + v2) * 0x1F + v3) * 0x1F + v4) * 0x1F + v) * 0x1F, 0x1F, this.founderUserid), 0x1F, this.pubDate);
    }

    public final Boolean isHomeImageDefault() {
        return this.isHomeImageDefault;
    }

    public final Boolean isIconImageDefault() {
        return this.isIconImageDefault;
    }

    public CafeDataModel toModel() {
        boolean z = A.areEqual("Y", this.favoriteYn);
        return new CafeDataModel(this.grpid, this.cafeInfo, this.iconImage, this.homeImage, (this.defaultIconImage == null ? "" : this.defaultIconImage), (this.defaultHomeImage == null ? "" : this.defaultHomeImage), (this.isIconImageDefault == null ? true : this.isIconImageDefault.booleanValue()), (this.isHomeImageDefault == null ? true : this.isHomeImageDefault.booleanValue()), this.member, z, this.founder, this.totalMember, this.rank, this.cafeRankingName, this.appMember, this.cafeStat, this.cafeChat, this.parCateId, this.cateId, this.cafeDesc, this.appEntrance, this.promotionWebview, this.cafeCalendar, this.cafeBizInfo);
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    @Override  // net.daum.android.cafe.model.RequestResult
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("CafeDataDTO(grpid=");
        stringBuilder0.append(this.grpid);
        stringBuilder0.append(", cafeInfo=");
        stringBuilder0.append(this.cafeInfo);
        stringBuilder0.append(", iconImage=");
        z.z(stringBuilder0, this.iconImage, ", homeImage=", this.homeImage, ", defaultIconImage=");
        z.z(stringBuilder0, this.defaultIconImage, ", defaultHomeImage=", this.defaultHomeImage, ", isIconImageDefault=");
        stringBuilder0.append(this.isIconImageDefault);
        stringBuilder0.append(", isHomeImageDefault=");
        stringBuilder0.append(this.isHomeImageDefault);
        stringBuilder0.append(", member=");
        stringBuilder0.append(this.member);
        stringBuilder0.append(", favoriteYn=");
        stringBuilder0.append(this.favoriteYn);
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
        stringBuilder0.append(", founderUserid=");
        z.z(stringBuilder0, this.founderUserid, ", pubDate=", this.pubDate, ", favoriteCnt=");
        return e.l(this.favoriteCnt, ")", stringBuilder0);
    }
}

