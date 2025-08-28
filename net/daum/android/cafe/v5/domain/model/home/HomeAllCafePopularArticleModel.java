package net.daum.android.cafe.v5.domain.model.home;

import B.e;
import androidx.compose.animation.j0;
import com.google.common.base.z;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0002\b1\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B\u007F\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\u0006\u0010\u0007\u001A\u00020\u0005\u0012\u0006\u0010\b\u001A\u00020\u0005\u0012\u0006\u0010\t\u001A\u00020\u0005\u0012\u0006\u0010\n\u001A\u00020\u0005\u0012\u0006\u0010\u000B\u001A\u00020\u0005\u0012\u0006\u0010\f\u001A\u00020\u0005\u0012\u0006\u0010\r\u001A\u00020\u0005\u0012\u0006\u0010\u000E\u001A\u00020\u0005\u0012\u0006\u0010\u000F\u001A\u00020\u0003\u0012\u0006\u0010\u0010\u001A\u00020\u0005\u0012\u0006\u0010\u0011\u001A\u00020\u0005\u0012\u0006\u0010\u0012\u001A\u00020\u0003\u00A2\u0006\u0004\b\u0013\u0010\u0014J\t\u0010&\u001A\u00020\u0003H\u00C6\u0003J\t\u0010\'\u001A\u00020\u0005H\u00C6\u0003J\t\u0010(\u001A\u00020\u0005H\u00C6\u0003J\t\u0010)\u001A\u00020\u0005H\u00C6\u0003J\t\u0010*\u001A\u00020\u0005H\u00C6\u0003J\t\u0010+\u001A\u00020\u0005H\u00C6\u0003J\t\u0010,\u001A\u00020\u0005H\u00C6\u0003J\t\u0010-\u001A\u00020\u0005H\u00C6\u0003J\t\u0010.\u001A\u00020\u0005H\u00C6\u0003J\t\u0010/\u001A\u00020\u0005H\u00C6\u0003J\t\u00100\u001A\u00020\u0005H\u00C6\u0003J\t\u00101\u001A\u00020\u0003H\u00C6\u0003J\t\u00102\u001A\u00020\u0005H\u00C6\u0003J\t\u00103\u001A\u00020\u0005H\u00C6\u0003J\t\u00104\u001A\u00020\u0003H\u00C6\u0003J\u009F\u0001\u00105\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00052\b\b\u0002\u0010\u0007\u001A\u00020\u00052\b\b\u0002\u0010\b\u001A\u00020\u00052\b\b\u0002\u0010\t\u001A\u00020\u00052\b\b\u0002\u0010\n\u001A\u00020\u00052\b\b\u0002\u0010\u000B\u001A\u00020\u00052\b\b\u0002\u0010\f\u001A\u00020\u00052\b\b\u0002\u0010\r\u001A\u00020\u00052\b\b\u0002\u0010\u000E\u001A\u00020\u00052\b\b\u0002\u0010\u000F\u001A\u00020\u00032\b\b\u0002\u0010\u0010\u001A\u00020\u00052\b\b\u0002\u0010\u0011\u001A\u00020\u00052\b\b\u0002\u0010\u0012\u001A\u00020\u0003H\u00C6\u0001J\u0013\u00106\u001A\u0002072\b\u00108\u001A\u0004\u0018\u000109H\u00D6\u0003J\t\u0010:\u001A\u00020\u0003H\u00D6\u0001J\t\u0010;\u001A\u00020\u0005H\u00D6\u0001R\u0011\u0010\u0002\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0006\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0019\u0010\u0018R\u0011\u0010\u0007\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001A\u0010\u0018R\u0011\u0010\b\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001B\u0010\u0018R\u0011\u0010\t\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001C\u0010\u0018R\u0011\u0010\n\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001D\u0010\u0018R\u0011\u0010\u000B\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001E\u0010\u0018R\u0011\u0010\f\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001F\u0010\u0018R\u0011\u0010\r\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b \u0010\u0018R\u0011\u0010\u000E\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b!\u0010\u0018R\u0011\u0010\u000F\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\"\u0010\u0016R\u0011\u0010\u0010\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b#\u0010\u0018R\u0011\u0010\u0011\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b$\u0010\u0018R\u0011\u0010\u0012\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b%\u0010\u0016\u00A8\u0006<"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/home/HomeAllCafePopularArticleModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "cmtCnt", "", "content", "", "dataId", "fldId", "grpCode", "grpId", "grpName", "imgUrl", "link", "nickname", "regDt", "rNum", "thumbYn", "title", "viewCnt", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;I)V", "getCmtCnt", "()I", "getContent", "()Ljava/lang/String;", "getDataId", "getFldId", "getGrpCode", "getGrpId", "getGrpName", "getImgUrl", "getLink", "getNickname", "getRegDt", "getRNum", "getThumbYn", "getTitle", "getViewCnt", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "equals", "", "other", "", "hashCode", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class HomeAllCafePopularArticleModel implements a {
    public static final int $stable;
    private final int cmtCnt;
    private final String content;
    private final String dataId;
    private final String fldId;
    private final String grpCode;
    private final String grpId;
    private final String grpName;
    private final String imgUrl;
    private final String link;
    private final String nickname;
    private final int rNum;
    private final String regDt;
    private final String thumbYn;
    private final String title;
    private final int viewCnt;

    public HomeAllCafePopularArticleModel(int v, String s, String s1, String s2, String s3, String s4, String s5, String s6, String s7, String s8, String s9, int v1, String s10, String s11, int v2) {
        A.checkNotNullParameter(s, "content");
        A.checkNotNullParameter(s1, "dataId");
        A.checkNotNullParameter(s2, "fldId");
        A.checkNotNullParameter(s3, "grpCode");
        A.checkNotNullParameter(s4, "grpId");
        A.checkNotNullParameter(s5, "grpName");
        A.checkNotNullParameter(s6, "imgUrl");
        A.checkNotNullParameter(s7, "link");
        A.checkNotNullParameter(s8, "nickname");
        A.checkNotNullParameter(s9, "regDt");
        A.checkNotNullParameter(s10, "thumbYn");
        A.checkNotNullParameter(s11, "title");
        super();
        this.cmtCnt = v;
        this.content = s;
        this.dataId = s1;
        this.fldId = s2;
        this.grpCode = s3;
        this.grpId = s4;
        this.grpName = s5;
        this.imgUrl = s6;
        this.link = s7;
        this.nickname = s8;
        this.regDt = s9;
        this.rNum = v1;
        this.thumbYn = s10;
        this.title = s11;
        this.viewCnt = v2;
    }

    public final int component1() {
        return this.cmtCnt;
    }

    public final String component10() {
        return this.nickname;
    }

    public final String component11() {
        return this.regDt;
    }

    public final int component12() {
        return this.rNum;
    }

    public final String component13() {
        return this.thumbYn;
    }

    public final String component14() {
        return this.title;
    }

    public final int component15() {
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
        return this.imgUrl;
    }

    public final String component9() {
        return this.link;
    }

    public final HomeAllCafePopularArticleModel copy(int v, String s, String s1, String s2, String s3, String s4, String s5, String s6, String s7, String s8, String s9, int v1, String s10, String s11, int v2) {
        A.checkNotNullParameter(s, "content");
        A.checkNotNullParameter(s1, "dataId");
        A.checkNotNullParameter(s2, "fldId");
        A.checkNotNullParameter(s3, "grpCode");
        A.checkNotNullParameter(s4, "grpId");
        A.checkNotNullParameter(s5, "grpName");
        A.checkNotNullParameter(s6, "imgUrl");
        A.checkNotNullParameter(s7, "link");
        A.checkNotNullParameter(s8, "nickname");
        A.checkNotNullParameter(s9, "regDt");
        A.checkNotNullParameter(s10, "thumbYn");
        A.checkNotNullParameter(s11, "title");
        return new HomeAllCafePopularArticleModel(v, s, s1, s2, s3, s4, s5, s6, s7, s8, s9, v1, s10, s11, v2);
    }

    public static HomeAllCafePopularArticleModel copy$default(HomeAllCafePopularArticleModel homeAllCafePopularArticleModel0, int v, String s, String s1, String s2, String s3, String s4, String s5, String s6, String s7, String s8, String s9, int v1, String s10, String s11, int v2, int v3, Object object0) {
        int v4 = (v3 & 1) == 0 ? v : homeAllCafePopularArticleModel0.cmtCnt;
        String s12 = (v3 & 2) == 0 ? s : homeAllCafePopularArticleModel0.content;
        String s13 = (v3 & 4) == 0 ? s1 : homeAllCafePopularArticleModel0.dataId;
        String s14 = (v3 & 8) == 0 ? s2 : homeAllCafePopularArticleModel0.fldId;
        String s15 = (v3 & 16) == 0 ? s3 : homeAllCafePopularArticleModel0.grpCode;
        String s16 = (v3 & 0x20) == 0 ? s4 : homeAllCafePopularArticleModel0.grpId;
        String s17 = (v3 & 0x40) == 0 ? s5 : homeAllCafePopularArticleModel0.grpName;
        String s18 = (v3 & 0x80) == 0 ? s6 : homeAllCafePopularArticleModel0.imgUrl;
        String s19 = (v3 & 0x100) == 0 ? s7 : homeAllCafePopularArticleModel0.link;
        String s20 = (v3 & 0x200) == 0 ? s8 : homeAllCafePopularArticleModel0.nickname;
        String s21 = (v3 & 0x400) == 0 ? s9 : homeAllCafePopularArticleModel0.regDt;
        int v5 = (v3 & 0x800) == 0 ? v1 : homeAllCafePopularArticleModel0.rNum;
        String s22 = (v3 & 0x1000) == 0 ? s10 : homeAllCafePopularArticleModel0.thumbYn;
        String s23 = (v3 & 0x2000) == 0 ? s11 : homeAllCafePopularArticleModel0.title;
        return (v3 & 0x4000) == 0 ? homeAllCafePopularArticleModel0.copy(v4, s12, s13, s14, s15, s16, s17, s18, s19, s20, s21, v5, s22, s23, v2) : homeAllCafePopularArticleModel0.copy(v4, s12, s13, s14, s15, s16, s17, s18, s19, s20, s21, v5, s22, s23, homeAllCafePopularArticleModel0.viewCnt);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof HomeAllCafePopularArticleModel)) {
            return false;
        }
        if(this.cmtCnt != ((HomeAllCafePopularArticleModel)object0).cmtCnt) {
            return false;
        }
        if(!A.areEqual(this.content, ((HomeAllCafePopularArticleModel)object0).content)) {
            return false;
        }
        if(!A.areEqual(this.dataId, ((HomeAllCafePopularArticleModel)object0).dataId)) {
            return false;
        }
        if(!A.areEqual(this.fldId, ((HomeAllCafePopularArticleModel)object0).fldId)) {
            return false;
        }
        if(!A.areEqual(this.grpCode, ((HomeAllCafePopularArticleModel)object0).grpCode)) {
            return false;
        }
        if(!A.areEqual(this.grpId, ((HomeAllCafePopularArticleModel)object0).grpId)) {
            return false;
        }
        if(!A.areEqual(this.grpName, ((HomeAllCafePopularArticleModel)object0).grpName)) {
            return false;
        }
        if(!A.areEqual(this.imgUrl, ((HomeAllCafePopularArticleModel)object0).imgUrl)) {
            return false;
        }
        if(!A.areEqual(this.link, ((HomeAllCafePopularArticleModel)object0).link)) {
            return false;
        }
        if(!A.areEqual(this.nickname, ((HomeAllCafePopularArticleModel)object0).nickname)) {
            return false;
        }
        if(!A.areEqual(this.regDt, ((HomeAllCafePopularArticleModel)object0).regDt)) {
            return false;
        }
        if(this.rNum != ((HomeAllCafePopularArticleModel)object0).rNum) {
            return false;
        }
        if(!A.areEqual(this.thumbYn, ((HomeAllCafePopularArticleModel)object0).thumbYn)) {
            return false;
        }
        return A.areEqual(this.title, ((HomeAllCafePopularArticleModel)object0).title) ? this.viewCnt == ((HomeAllCafePopularArticleModel)object0).viewCnt : false;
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

    public final String getImgUrl() {
        return this.imgUrl;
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
        return this.viewCnt + j0.e(j0.e(j0.c(this.rNum, j0.e(j0.e(j0.e(j0.e(j0.e(j0.e(j0.e(j0.e(j0.e(j0.e(this.cmtCnt * 0x1F, 0x1F, this.content), 0x1F, this.dataId), 0x1F, this.fldId), 0x1F, this.grpCode), 0x1F, this.grpId), 0x1F, this.grpName), 0x1F, this.imgUrl), 0x1F, this.link), 0x1F, this.nickname), 0x1F, this.regDt), 0x1F), 0x1F, this.thumbYn), 0x1F, this.title);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = e.w("HomeAllCafePopularArticleModel(cmtCnt=", this.cmtCnt, ", content=", this.content, ", dataId=");
        z.z(stringBuilder0, this.dataId, ", fldId=", this.fldId, ", grpCode=");
        z.z(stringBuilder0, this.grpCode, ", grpId=", this.grpId, ", grpName=");
        z.z(stringBuilder0, this.grpName, ", imgUrl=", this.imgUrl, ", link=");
        z.z(stringBuilder0, this.link, ", nickname=", this.nickname, ", regDt=");
        androidx.compose.ui.contentcapture.a.A(this.rNum, this.regDt, ", rNum=", ", thumbYn=", stringBuilder0);
        z.z(stringBuilder0, this.thumbYn, ", title=", this.title, ", viewCnt=");
        return e.l(this.viewCnt, ")", stringBuilder0);
    }
}

