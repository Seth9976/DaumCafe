package net.daum.android.cafe.v5.presentation.model.home;

import B.e;
import androidx.compose.animation.j0;
import com.google.common.base.z;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.home.HomeAllCafePopularArticleModel;
import net.daum.android.cafe.v5.presentation.base.a;
import net.daum.android.cafe.v5.presentation.model.OcafeImage;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0002\b4\n\u0002\u0010\u000B\n\u0002\b\u0005\b\u0087\b\u0018\u0000 >2\u00020\u0001:\u0001>B\u0087\u0001\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\u0006\u0010\u0007\u001A\u00020\u0005\u0012\u0006\u0010\b\u001A\u00020\u0005\u0012\u0006\u0010\t\u001A\u00020\u0005\u0012\u0006\u0010\n\u001A\u00020\u0005\u0012\u0006\u0010\u000B\u001A\u00020\u0005\u0012\u0006\u0010\f\u001A\u00020\u0005\u0012\u0006\u0010\r\u001A\u00020\u0005\u0012\u0006\u0010\u000E\u001A\u00020\u0005\u0012\u0006\u0010\u000F\u001A\u00020\u0005\u0012\u0006\u0010\u0010\u001A\u00020\u0003\u0012\u0006\u0010\u0011\u001A\u00020\u0005\u0012\u0006\u0010\u0012\u001A\u00020\u0005\u0012\u0006\u0010\u0013\u001A\u00020\u0003\u00A2\u0006\u0004\b\u0014\u0010\u0015J\t\u0010(\u001A\u00020\u0003H\u00C6\u0003J\t\u0010)\u001A\u00020\u0005H\u00C6\u0003J\t\u0010*\u001A\u00020\u0005H\u00C6\u0003J\t\u0010+\u001A\u00020\u0005H\u00C6\u0003J\t\u0010,\u001A\u00020\u0005H\u00C6\u0003J\t\u0010-\u001A\u00020\u0005H\u00C6\u0003J\t\u0010.\u001A\u00020\u0005H\u00C6\u0003J\t\u0010/\u001A\u00020\u0005H\u00C6\u0003J\t\u00100\u001A\u00020\u0005H\u00C6\u0003J\t\u00101\u001A\u00020\u0005H\u00C6\u0003J\t\u00102\u001A\u00020\u0005H\u00C6\u0003J\t\u00103\u001A\u00020\u0005H\u00C6\u0003J\t\u00104\u001A\u00020\u0003H\u00C6\u0003J\t\u00105\u001A\u00020\u0005H\u00C6\u0003J\t\u00106\u001A\u00020\u0005H\u00C6\u0003J\t\u00107\u001A\u00020\u0003H\u00C6\u0003J\u00A9\u0001\u00108\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00052\b\b\u0002\u0010\u0007\u001A\u00020\u00052\b\b\u0002\u0010\b\u001A\u00020\u00052\b\b\u0002\u0010\t\u001A\u00020\u00052\b\b\u0002\u0010\n\u001A\u00020\u00052\b\b\u0002\u0010\u000B\u001A\u00020\u00052\b\b\u0002\u0010\f\u001A\u00020\u00052\b\b\u0002\u0010\r\u001A\u00020\u00052\b\b\u0002\u0010\u000E\u001A\u00020\u00052\b\b\u0002\u0010\u000F\u001A\u00020\u00052\b\b\u0002\u0010\u0010\u001A\u00020\u00032\b\b\u0002\u0010\u0011\u001A\u00020\u00052\b\b\u0002\u0010\u0012\u001A\u00020\u00052\b\b\u0002\u0010\u0013\u001A\u00020\u0003H\u00C6\u0001J\u0013\u00109\u001A\u00020:2\b\u0010;\u001A\u0004\u0018\u00010\u0001H\u00D6\u0003J\t\u0010<\u001A\u00020\u0003H\u00D6\u0001J\t\u0010=\u001A\u00020\u0005H\u00D6\u0001R\u0011\u0010\u0002\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0006\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001A\u0010\u0019R\u0011\u0010\u0007\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001B\u0010\u0019R\u0011\u0010\b\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001C\u0010\u0019R\u0011\u0010\t\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001D\u0010\u0019R\u0011\u0010\n\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001E\u0010\u0019R\u0011\u0010\u000B\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001F\u0010\u0019R\u0011\u0010\f\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b \u0010\u0019R\u0011\u0010\r\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b!\u0010\u0019R\u0011\u0010\u000E\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\"\u0010\u0019R\u0011\u0010\u000F\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b#\u0010\u0019R\u0011\u0010\u0010\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b$\u0010\u0017R\u0011\u0010\u0011\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b%\u0010\u0019R\u0011\u0010\u0012\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b&\u0010\u0019R\u0011\u0010\u0013\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\'\u0010\u0017\u00A8\u0006?"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeAllCafePopularArticle;", "", "cmtCnt", "", "content", "", "dataId", "fldId", "grpCode", "grpId", "grpName", "largeImage", "image", "link", "nickname", "regDt", "rNum", "thumbYn", "title", "viewCnt", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;I)V", "getCmtCnt", "()I", "getContent", "()Ljava/lang/String;", "getDataId", "getFldId", "getGrpCode", "getGrpId", "getGrpName", "getLargeImage", "getImage", "getLink", "getNickname", "getRegDt", "getRNum", "getThumbYn", "getTitle", "getViewCnt", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "copy", "equals", "", "other", "hashCode", "toString", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class HomeAllCafePopularArticle {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeAllCafePopularArticle$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeAllCafePopularArticleModel;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeAllCafePopularArticle;", "<init>", "()V", "from", "model", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements a {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        @Override  // net.daum.android.cafe.v5.presentation.base.a
        public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
            return this.from(((HomeAllCafePopularArticleModel)a0));
        }

        public HomeAllCafePopularArticle from(HomeAllCafePopularArticleModel homeAllCafePopularArticleModel0) {
            A.checkNotNullParameter(homeAllCafePopularArticleModel0, "model");
            return new HomeAllCafePopularArticle(homeAllCafePopularArticleModel0.getCmtCnt(), homeAllCafePopularArticleModel0.getContent(), homeAllCafePopularArticleModel0.getDataId(), homeAllCafePopularArticleModel0.getFldId(), homeAllCafePopularArticleModel0.getGrpCode(), homeAllCafePopularArticleModel0.getGrpId(), homeAllCafePopularArticleModel0.getGrpName(), new OcafeImage(homeAllCafePopularArticleModel0.getImgUrl()).getLargeForFeed(), new OcafeImage(homeAllCafePopularArticleModel0.getImgUrl()).getSmall(), homeAllCafePopularArticleModel0.getLink(), homeAllCafePopularArticleModel0.getNickname(), homeAllCafePopularArticleModel0.getRegDt(), homeAllCafePopularArticleModel0.getRNum(), homeAllCafePopularArticleModel0.getThumbYn(), homeAllCafePopularArticleModel0.getTitle(), homeAllCafePopularArticleModel0.getViewCnt());
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private final int cmtCnt;
    private final String content;
    private final String dataId;
    private final String fldId;
    private final String grpCode;
    private final String grpId;
    private final String grpName;
    private final String image;
    private final String largeImage;
    private final String link;
    private final String nickname;
    private final int rNum;
    private final String regDt;
    private final String thumbYn;
    private final String title;
    private final int viewCnt;

    static {
        HomeAllCafePopularArticle.Companion = new Companion(null);
    }

    public HomeAllCafePopularArticle(int v, String s, String s1, String s2, String s3, String s4, String s5, String s6, String s7, String s8, String s9, String s10, int v1, String s11, String s12, int v2) {
        A.checkNotNullParameter(s, "content");
        A.checkNotNullParameter(s1, "dataId");
        A.checkNotNullParameter(s2, "fldId");
        A.checkNotNullParameter(s3, "grpCode");
        A.checkNotNullParameter(s4, "grpId");
        A.checkNotNullParameter(s5, "grpName");
        A.checkNotNullParameter(s6, "largeImage");
        A.checkNotNullParameter(s7, "image");
        A.checkNotNullParameter(s8, "link");
        A.checkNotNullParameter(s9, "nickname");
        A.checkNotNullParameter(s10, "regDt");
        A.checkNotNullParameter(s11, "thumbYn");
        A.checkNotNullParameter(s12, "title");
        super();
        this.cmtCnt = v;
        this.content = s;
        this.dataId = s1;
        this.fldId = s2;
        this.grpCode = s3;
        this.grpId = s4;
        this.grpName = s5;
        this.largeImage = s6;
        this.image = s7;
        this.link = s8;
        this.nickname = s9;
        this.regDt = s10;
        this.rNum = v1;
        this.thumbYn = s11;
        this.title = s12;
        this.viewCnt = v2;
    }

    public final int component1() {
        return this.cmtCnt;
    }

    public final String component10() {
        return this.link;
    }

    public final String component11() {
        return this.nickname;
    }

    public final String component12() {
        return this.regDt;
    }

    public final int component13() {
        return this.rNum;
    }

    public final String component14() {
        return this.thumbYn;
    }

    public final String component15() {
        return this.title;
    }

    public final int component16() {
        return this.viewCnt;
    }

    public final String component2() {
        return this.content;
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

    public final String component8() {
        return this.largeImage;
    }

    public final String component9() {
        return this.image;
    }

    public final HomeAllCafePopularArticle copy(int v, String s, String s1, String s2, String s3, String s4, String s5, String s6, String s7, String s8, String s9, String s10, int v1, String s11, String s12, int v2) {
        A.checkNotNullParameter(s, "content");
        A.checkNotNullParameter(s1, "dataId");
        A.checkNotNullParameter(s2, "fldId");
        A.checkNotNullParameter(s3, "grpCode");
        A.checkNotNullParameter(s4, "grpId");
        A.checkNotNullParameter(s5, "grpName");
        A.checkNotNullParameter(s6, "largeImage");
        A.checkNotNullParameter(s7, "image");
        A.checkNotNullParameter(s8, "link");
        A.checkNotNullParameter(s9, "nickname");
        A.checkNotNullParameter(s10, "regDt");
        A.checkNotNullParameter(s11, "thumbYn");
        A.checkNotNullParameter(s12, "title");
        return new HomeAllCafePopularArticle(v, s, s1, s2, s3, s4, s5, s6, s7, s8, s9, s10, v1, s11, s12, v2);
    }

    public static HomeAllCafePopularArticle copy$default(HomeAllCafePopularArticle homeAllCafePopularArticle0, int v, String s, String s1, String s2, String s3, String s4, String s5, String s6, String s7, String s8, String s9, String s10, int v1, String s11, String s12, int v2, int v3, Object object0) {
        int v4 = (v3 & 1) == 0 ? v : homeAllCafePopularArticle0.cmtCnt;
        String s13 = (v3 & 2) == 0 ? s : homeAllCafePopularArticle0.content;
        String s14 = (v3 & 4) == 0 ? s1 : homeAllCafePopularArticle0.dataId;
        String s15 = (v3 & 8) == 0 ? s2 : homeAllCafePopularArticle0.fldId;
        String s16 = (v3 & 16) == 0 ? s3 : homeAllCafePopularArticle0.grpCode;
        String s17 = (v3 & 0x20) == 0 ? s4 : homeAllCafePopularArticle0.grpId;
        String s18 = (v3 & 0x40) == 0 ? s5 : homeAllCafePopularArticle0.grpName;
        String s19 = (v3 & 0x80) == 0 ? s6 : homeAllCafePopularArticle0.largeImage;
        String s20 = (v3 & 0x100) == 0 ? s7 : homeAllCafePopularArticle0.image;
        String s21 = (v3 & 0x200) == 0 ? s8 : homeAllCafePopularArticle0.link;
        String s22 = (v3 & 0x400) == 0 ? s9 : homeAllCafePopularArticle0.nickname;
        String s23 = (v3 & 0x800) == 0 ? s10 : homeAllCafePopularArticle0.regDt;
        int v5 = (v3 & 0x1000) == 0 ? v1 : homeAllCafePopularArticle0.rNum;
        String s24 = (v3 & 0x2000) == 0 ? s11 : homeAllCafePopularArticle0.thumbYn;
        String s25 = (v3 & 0x4000) == 0 ? s12 : homeAllCafePopularArticle0.title;
        return (v3 & 0x8000) == 0 ? homeAllCafePopularArticle0.copy(v4, s13, s14, s15, s16, s17, s18, s19, s20, s21, s22, s23, v5, s24, s25, v2) : homeAllCafePopularArticle0.copy(v4, s13, s14, s15, s16, s17, s18, s19, s20, s21, s22, s23, v5, s24, s25, homeAllCafePopularArticle0.viewCnt);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof HomeAllCafePopularArticle)) {
            return false;
        }
        if(this.cmtCnt != ((HomeAllCafePopularArticle)object0).cmtCnt) {
            return false;
        }
        if(!A.areEqual(this.content, ((HomeAllCafePopularArticle)object0).content)) {
            return false;
        }
        if(!A.areEqual(this.dataId, ((HomeAllCafePopularArticle)object0).dataId)) {
            return false;
        }
        if(!A.areEqual(this.fldId, ((HomeAllCafePopularArticle)object0).fldId)) {
            return false;
        }
        if(!A.areEqual(this.grpCode, ((HomeAllCafePopularArticle)object0).grpCode)) {
            return false;
        }
        if(!A.areEqual(this.grpId, ((HomeAllCafePopularArticle)object0).grpId)) {
            return false;
        }
        if(!A.areEqual(this.grpName, ((HomeAllCafePopularArticle)object0).grpName)) {
            return false;
        }
        if(!A.areEqual(this.largeImage, ((HomeAllCafePopularArticle)object0).largeImage)) {
            return false;
        }
        if(!A.areEqual(this.image, ((HomeAllCafePopularArticle)object0).image)) {
            return false;
        }
        if(!A.areEqual(this.link, ((HomeAllCafePopularArticle)object0).link)) {
            return false;
        }
        if(!A.areEqual(this.nickname, ((HomeAllCafePopularArticle)object0).nickname)) {
            return false;
        }
        if(!A.areEqual(this.regDt, ((HomeAllCafePopularArticle)object0).regDt)) {
            return false;
        }
        if(this.rNum != ((HomeAllCafePopularArticle)object0).rNum) {
            return false;
        }
        if(!A.areEqual(this.thumbYn, ((HomeAllCafePopularArticle)object0).thumbYn)) {
            return false;
        }
        return A.areEqual(this.title, ((HomeAllCafePopularArticle)object0).title) ? this.viewCnt == ((HomeAllCafePopularArticle)object0).viewCnt : false;
    }

    public final int getCmtCnt() {
        return this.cmtCnt;
    }

    public final String getContent() {
        return this.content;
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

    public final String getImage() {
        return this.image;
    }

    public final String getLargeImage() {
        return this.largeImage;
    }

    public final String getLink() {
        return this.link;
    }

    public final String getNickname() {
        return this.nickname;
    }

    public final int getRNum() {
        return this.rNum;
    }

    public final String getRegDt() {
        return this.regDt;
    }

    public final String getThumbYn() {
        return this.thumbYn;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getViewCnt() {
        return this.viewCnt;
    }

    @Override
    public int hashCode() {
        return this.viewCnt + j0.e(j0.e(j0.c(this.rNum, j0.e(j0.e(j0.e(j0.e(j0.e(j0.e(j0.e(j0.e(j0.e(j0.e(j0.e(this.cmtCnt * 0x1F, 0x1F, this.content), 0x1F, this.dataId), 0x1F, this.fldId), 0x1F, this.grpCode), 0x1F, this.grpId), 0x1F, this.grpName), 0x1F, this.largeImage), 0x1F, this.image), 0x1F, this.link), 0x1F, this.nickname), 0x1F, this.regDt), 0x1F), 0x1F, this.thumbYn), 0x1F, this.title);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = e.w("HomeAllCafePopularArticle(cmtCnt=", this.cmtCnt, ", content=", this.content, ", dataId=");
        z.z(stringBuilder0, this.dataId, ", fldId=", this.fldId, ", grpCode=");
        z.z(stringBuilder0, this.grpCode, ", grpId=", this.grpId, ", grpName=");
        z.z(stringBuilder0, this.grpName, ", largeImage=", this.largeImage, ", image=");
        z.z(stringBuilder0, this.image, ", link=", this.link, ", nickname=");
        z.z(stringBuilder0, this.nickname, ", regDt=", this.regDt, ", rNum=");
        j0.y(this.rNum, ", thumbYn=", this.thumbYn, ", title=", stringBuilder0);
        stringBuilder0.append(this.title);
        stringBuilder0.append(", viewCnt=");
        stringBuilder0.append(this.viewCnt);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }
}

