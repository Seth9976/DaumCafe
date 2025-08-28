package qa;

import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import com.google.common.base.z;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.MainApplication;
import net.daum.android.cafe.activity.myfeed.subscribe.entity.ArticleType;
import net.daum.android.cafe.activity.myfeed.subscribe.entity.FeedItemType;
import net.daum.android.cafe.activity.myfeed.subscribe.entity.ThumbnailType;
import net.daum.android.cafe.util.K;

public final class g extends m {
    public static final int $stable = 8;
    public final String A;
    public final boolean B;
    public final boolean C;
    public final String b;
    public final FeedItemType c;
    public final ArticleType d;
    public final boolean e;
    public final String f;
    public String g;
    public final String h;
    public final String i;
    public final String j;
    public String k;
    public final long l;
    public final int m;
    public final String n;
    public String o;
    public boolean p;
    public String q;
    public ThumbnailType r;
    public int s;
    public final String t;
    public final String u;
    public final String v;
    public final String w;
    public final String x;
    public final String y;
    public final String z;

    public g(String s, FeedItemType feedItemType0, ArticleType articleType0, boolean z, String s1, String s2, String s3, String s4, String s5, String s6, long v, int v1, String s7, String s8, boolean z1, String s9, ThumbnailType thumbnailType0, int v2, String s10, String s11, String s12, String s13, String s14, String s15, String s16, String s17) {
        A.checkNotNullParameter(s, "id");
        A.checkNotNullParameter(feedItemType0, "type");
        A.checkNotNullParameter(articleType0, "articleType");
        A.checkNotNullParameter(s1, "cafeProfileImage");
        A.checkNotNullParameter(s2, "userProfileImage");
        A.checkNotNullParameter(s3, "cafeName");
        A.checkNotNullParameter(s4, "keyword");
        A.checkNotNullParameter(s5, "boardName");
        A.checkNotNullParameter(s6, "nickName");
        A.checkNotNullParameter(s7, "title");
        A.checkNotNullParameter(s8, "content");
        A.checkNotNullParameter(s9, "thumbnail");
        A.checkNotNullParameter(thumbnailType0, "thumbnailType");
        A.checkNotNullParameter(s10, "grpId");
        A.checkNotNullParameter(s11, "grpCode");
        A.checkNotNullParameter(s12, "fldId");
        A.checkNotNullParameter(s13, "dataId");
        A.checkNotNullParameter(s14, "userId");
        A.checkNotNullParameter(s15, "keywordFldId");
        A.checkNotNullParameter(s16, "keywordAllFldId");
        A.checkNotNullParameter(s17, "date");
        super(s, null);
        this.b = s;
        this.c = feedItemType0;
        this.d = articleType0;
        this.e = z;
        this.f = s1;
        this.g = s2;
        this.h = s3;
        this.i = s4;
        this.j = s5;
        this.k = s6;
        this.l = v;
        this.m = v1;
        this.n = s7;
        this.o = s8;
        this.p = z1;
        this.q = s9;
        this.r = thumbnailType0;
        this.s = v2;
        this.t = s10;
        this.u = s11;
        this.v = s12;
        this.w = s13;
        this.x = s14;
        this.y = s15;
        this.z = s16;
        this.A = s17;
        boolean z2 = false;
        this.B = s15.length() > 0;
        if(s16.length() > 0) {
            z2 = true;
        }
        this.C = z2;
    }

    public g(String s, FeedItemType feedItemType0, ArticleType articleType0, boolean z, String s1, String s2, String s3, String s4, String s5, String s6, long v, int v1, String s7, String s8, boolean z1, String s9, ThumbnailType thumbnailType0, int v2, String s10, String s11, String s12, String s13, String s14, String s15, String s16, String s17, int v3, s s18) {
        String s20;
        ThumbnailType thumbnailType1 = (0x10000 & v3) == 0 ? thumbnailType0 : ThumbnailType.NONE;
        if((v3 & 0x2000000) == 0) {
            s20 = s17;
        }
        else {
            String s19 = K.formatTimeline(MainApplication.Companion.getInstance(), K.parse(v));
            A.checkNotNullExpressionValue(s19, "formatTimeline(...)");
            s20 = s19;
        }
        this(s, feedItemType0, articleType0, z, s1, ((v3 & 0x20) == 0 ? s2 : ""), s3, s4, s5, ((v3 & 0x200) == 0 ? s6 : ""), v, v1, s7, ((v3 & 0x2000) == 0 ? s8 : ""), ((v3 & 0x4000) == 0 ? z1 : false), ((0x8000 & v3) == 0 ? s9 : ""), thumbnailType1, ((0x20000 & v3) == 0 ? v2 : 0), s10, s11, s12, s13, s14, s15, s16, s20);
    }

    public final String component1() {
        return this.b;
    }

    public final String component10() {
        return this.k;
    }

    public final long component11() {
        return this.l;
    }

    public final int component12() {
        return this.m;
    }

    public final String component13() {
        return this.n;
    }

    public final String component14() {
        return this.o;
    }

    public final boolean component15() {
        return this.p;
    }

    public final String component16() {
        return this.q;
    }

    public final ThumbnailType component17() {
        return this.r;
    }

    public final int component18() {
        return this.s;
    }

    public final String component19() {
        return this.t;
    }

    public final FeedItemType component2() {
        return this.c;
    }

    public final String component20() {
        return this.u;
    }

    public final String component21() {
        return this.v;
    }

    public final String component22() {
        return this.w;
    }

    public final String component23() {
        return this.x;
    }

    public final String component24() {
        return this.y;
    }

    public final String component25() {
        return this.z;
    }

    public final ArticleType component3() {
        return this.d;
    }

    public final boolean component4() {
        return this.e;
    }

    public final String component5() {
        return this.f;
    }

    public final String component6() {
        return this.g;
    }

    public final String component7() {
        return this.h;
    }

    public final String component8() {
        return this.i;
    }

    public final String component9() {
        return this.j;
    }

    public final g copy(String s, FeedItemType feedItemType0, ArticleType articleType0, boolean z, String s1, String s2, String s3, String s4, String s5, String s6, long v, int v1, String s7, String s8, boolean z1, String s9, ThumbnailType thumbnailType0, int v2, String s10, String s11, String s12, String s13, String s14, String s15, String s16, String s17) {
        A.checkNotNullParameter(s, "id");
        A.checkNotNullParameter(feedItemType0, "type");
        A.checkNotNullParameter(articleType0, "articleType");
        A.checkNotNullParameter(s1, "cafeProfileImage");
        A.checkNotNullParameter(s2, "userProfileImage");
        A.checkNotNullParameter(s3, "cafeName");
        A.checkNotNullParameter(s4, "keyword");
        A.checkNotNullParameter(s5, "boardName");
        A.checkNotNullParameter(s6, "nickName");
        A.checkNotNullParameter(s7, "title");
        A.checkNotNullParameter(s8, "content");
        A.checkNotNullParameter(s9, "thumbnail");
        A.checkNotNullParameter(thumbnailType0, "thumbnailType");
        A.checkNotNullParameter(s10, "grpId");
        A.checkNotNullParameter(s11, "grpCode");
        A.checkNotNullParameter(s12, "fldId");
        A.checkNotNullParameter(s13, "dataId");
        A.checkNotNullParameter(s14, "userId");
        A.checkNotNullParameter(s15, "keywordFldId");
        A.checkNotNullParameter(s16, "keywordAllFldId");
        A.checkNotNullParameter(s17, "date");
        return new g(s, feedItemType0, articleType0, z, s1, s2, s3, s4, s5, s6, v, v1, s7, s8, z1, s9, thumbnailType0, v2, s10, s11, s12, s13, s14, s15, s16, s17);
    }

    public static g copy$default(g g0, String s, FeedItemType feedItemType0, ArticleType articleType0, boolean z, String s1, String s2, String s3, String s4, String s5, String s6, long v, int v1, String s7, String s8, boolean z1, String s9, ThumbnailType thumbnailType0, int v2, String s10, String s11, String s12, String s13, String s14, String s15, String s16, String s17, int v3, Object object0) {
        String s18 = (v3 & 1) == 0 ? s : g0.b;
        FeedItemType feedItemType1 = (v3 & 2) == 0 ? feedItemType0 : g0.c;
        ArticleType articleType1 = (v3 & 4) == 0 ? articleType0 : g0.d;
        boolean z2 = (v3 & 8) == 0 ? z : g0.e;
        String s19 = (v3 & 16) == 0 ? s1 : g0.f;
        String s20 = (v3 & 0x20) == 0 ? s2 : g0.g;
        String s21 = (v3 & 0x40) == 0 ? s3 : g0.h;
        String s22 = (v3 & 0x80) == 0 ? s4 : g0.i;
        String s23 = (v3 & 0x100) == 0 ? s5 : g0.j;
        String s24 = (v3 & 0x200) == 0 ? s6 : g0.k;
        long v4 = (v3 & 0x400) == 0 ? v : g0.l;
        int v5 = (v3 & 0x800) == 0 ? v1 : g0.m;
        String s25 = (v3 & 0x1000) == 0 ? s7 : g0.n;
        String s26 = (v3 & 0x2000) == 0 ? s8 : g0.o;
        boolean z3 = (v3 & 0x4000) == 0 ? z1 : g0.p;
        String s27 = (v3 & 0x8000) == 0 ? s9 : g0.q;
        ThumbnailType thumbnailType1 = (v3 & 0x10000) == 0 ? thumbnailType0 : g0.r;
        int v6 = (v3 & 0x20000) == 0 ? v2 : g0.s;
        String s28 = (v3 & 0x40000) == 0 ? s10 : g0.t;
        String s29 = (v3 & 0x80000) == 0 ? s11 : g0.u;
        String s30 = (v3 & 0x100000) == 0 ? s12 : g0.v;
        String s31 = (v3 & 0x200000) == 0 ? s13 : g0.w;
        String s32 = (v3 & 0x400000) == 0 ? s14 : g0.x;
        String s33 = (v3 & 0x800000) == 0 ? s15 : g0.y;
        String s34 = (v3 & 0x1000000) == 0 ? s16 : g0.z;
        return (v3 & 0x2000000) == 0 ? g0.copy(s18, feedItemType1, articleType1, z2, s19, s20, s21, s22, s23, s24, v4, v5, s25, s26, z3, s27, thumbnailType1, v6, s28, s29, s30, s31, s32, s33, s34, s17) : g0.copy(s18, feedItemType1, articleType1, z2, s19, s20, s21, s22, s23, s24, v4, v5, s25, s26, z3, s27, thumbnailType1, v6, s28, s29, s30, s31, s32, s33, s34, g0.A);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof g)) {
            return false;
        }
        g g0 = (g)object0;
        if(!A.areEqual(this.b, g0.b)) {
            return false;
        }
        if(this.c != g0.c) {
            return false;
        }
        if(this.d != g0.d) {
            return false;
        }
        if(this.e != g0.e) {
            return false;
        }
        if(!A.areEqual(this.f, g0.f)) {
            return false;
        }
        if(!A.areEqual(this.g, g0.g)) {
            return false;
        }
        if(!A.areEqual(this.h, g0.h)) {
            return false;
        }
        if(!A.areEqual(this.i, g0.i)) {
            return false;
        }
        if(!A.areEqual(this.j, g0.j)) {
            return false;
        }
        if(!A.areEqual(this.k, g0.k)) {
            return false;
        }
        if(this.l != g0.l) {
            return false;
        }
        if(this.m != g0.m) {
            return false;
        }
        if(!A.areEqual(this.n, g0.n)) {
            return false;
        }
        if(!A.areEqual(this.o, g0.o)) {
            return false;
        }
        if(this.p != g0.p) {
            return false;
        }
        if(!A.areEqual(this.q, g0.q)) {
            return false;
        }
        if(this.r != g0.r) {
            return false;
        }
        if(this.s != g0.s) {
            return false;
        }
        if(!A.areEqual(this.t, g0.t)) {
            return false;
        }
        if(!A.areEqual(this.u, g0.u)) {
            return false;
        }
        if(!A.areEqual(this.v, g0.v)) {
            return false;
        }
        if(!A.areEqual(this.w, g0.w)) {
            return false;
        }
        if(!A.areEqual(this.x, g0.x)) {
            return false;
        }
        if(!A.areEqual(this.y, g0.y)) {
            return false;
        }
        return A.areEqual(this.z, g0.z) ? A.areEqual(this.A, g0.A) : false;
    }

    public final int getAddFileCount() {
        return this.s;
    }

    public final ArticleType getArticleType() {
        return this.d;
    }

    public final String getBoardName() {
        return this.j;
    }

    public final String getCafeName() {
        return this.h;
    }

    public final String getCafeProfileImage() {
        return this.f;
    }

    public final int getCommentCount() {
        return this.m;
    }

    public final String getContent() {
        return this.o;
    }

    public final String getDataId() {
        return this.w;
    }

    public final String getFldId() {
        return this.v;
    }

    public final String getGrpCode() {
        return this.u;
    }

    public final String getGrpId() {
        return this.t;
    }

    public final boolean getHasKeyword() {
        return this.B;
    }

    public final boolean getHasKeywordAll() {
        return this.C;
    }

    @Override  // qa.m
    public String getId() {
        return this.b;
    }

    public final String getKeyword() {
        return this.i;
    }

    public final String getKeywordAllFldId() {
        return this.z;
    }

    public final String getKeywordFldId() {
        return this.y;
    }

    public final String getNickName() {
        return this.k;
    }

    public final long getRegdttm() {
        return this.l;
    }

    public final String getThumbnail() {
        return this.q;
    }

    public final ThumbnailType getThumbnailType() {
        return this.r;
    }

    public final String getTitle() {
        return this.n;
    }

    public final FeedItemType getType() {
        return this.c;
    }

    public final String getUserId() {
        return this.x;
    }

    public final String getUserProfileImage() {
        return this.g;
    }

    @Override
    public int hashCode() {
        return this.A.hashCode() + j0.e(j0.e(j0.e(j0.e(j0.e(j0.e(j0.e(j0.c(this.s, (this.r.hashCode() + j0.e(j0.f(j0.e(j0.e(j0.c(this.m, a.c(j0.e(j0.e(j0.e(j0.e(j0.e(j0.e(j0.f((this.d.hashCode() + (this.c.hashCode() + this.b.hashCode() * 0x1F) * 0x1F) * 0x1F, 0x1F, this.e), 0x1F, this.f), 0x1F, this.g), 0x1F, this.h), 0x1F, this.i), 0x1F, this.j), 0x1F, this.k), 0x1F, this.l), 0x1F), 0x1F, this.n), 0x1F, this.o), 0x1F, this.p), 0x1F, this.q)) * 0x1F, 0x1F), 0x1F, this.t), 0x1F, this.u), 0x1F, this.v), 0x1F, this.w), 0x1F, this.x), 0x1F, this.y), 0x1F, this.z);
    }

    public final boolean isAnonymous() {
        return this.p;
    }

    public final boolean isValid() {
        return this.e;
    }

    public final void setAddFileCount(int v) {
        this.s = v;
    }

    public final void setAnonymous(boolean z) {
        this.p = z;
    }

    public final void setContent(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.o = s;
    }

    public final void setNickName(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.k = s;
    }

    public final void setThumbnail(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.q = s;
    }

    public final void setThumbnailType(ThumbnailType thumbnailType0) {
        A.checkNotNullParameter(thumbnailType0, "<set-?>");
        this.r = thumbnailType0;
    }

    public final void setUserProfileImage(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.g = s;
    }

    @Override
    public String toString() {
        String s = this.g;
        String s1 = this.k;
        String s2 = this.o;
        boolean z = this.p;
        String s3 = this.q;
        ThumbnailType thumbnailType0 = this.r;
        int v = this.s;
        StringBuilder stringBuilder0 = new StringBuilder("FeedItem(id=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", type=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", articleType=");
        stringBuilder0.append(this.d);
        stringBuilder0.append(", isValid=");
        stringBuilder0.append(this.e);
        stringBuilder0.append(", cafeProfileImage=");
        z.z(stringBuilder0, this.f, ", userProfileImage=", s, ", cafeName=");
        stringBuilder0.append(this.h);
        stringBuilder0.append(", keyword=");
        stringBuilder0.append(this.i);
        stringBuilder0.append(", boardName=");
        z.z(stringBuilder0, this.j, ", nickName=", s1, ", regdttm=");
        stringBuilder0.append(this.l);
        stringBuilder0.append(", commentCount=");
        stringBuilder0.append(this.m);
        stringBuilder0.append(", title=");
        z.z(stringBuilder0, this.n, ", content=", s2, ", isAnonymous=");
        stringBuilder0.append(z);
        stringBuilder0.append(", thumbnail=");
        stringBuilder0.append(s3);
        stringBuilder0.append(", thumbnailType=");
        stringBuilder0.append(thumbnailType0);
        stringBuilder0.append(", addFileCount=");
        stringBuilder0.append(v);
        stringBuilder0.append(", grpId=");
        stringBuilder0.append(this.t);
        stringBuilder0.append(", grpCode=");
        stringBuilder0.append(this.u);
        stringBuilder0.append(", fldId=");
        stringBuilder0.append(this.v);
        stringBuilder0.append(", dataId=");
        stringBuilder0.append(this.w);
        stringBuilder0.append(", userId=");
        stringBuilder0.append(this.x);
        stringBuilder0.append(", keywordFldId=");
        stringBuilder0.append(this.y);
        stringBuilder0.append(", keywordAllFldId=");
        stringBuilder0.append(this.z);
        stringBuilder0.append(", date=");
        return j0.r(stringBuilder0, this.A, ")");
    }
}

