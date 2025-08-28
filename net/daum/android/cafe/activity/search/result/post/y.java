package net.daum.android.cafe.activity.search.result.post;

import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import com.google.common.base.z;
import java.time.OffsetDateTime;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.OcafeImage;
import net.daum.android.cafe.v5.presentation.model.OcafeImageKt;

public final class y {
    public static final int $stable;
    public static final x Companion;
    public final String a;
    public final String b;
    public final long c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final OcafeImage h;
    public final String i;
    public final String j;
    public final String k;
    public final int l;
    public final OffsetDateTime m;
    public final OffsetDateTime n;
    public final boolean o;

    static {
        y.Companion = new x(null);
        y.$stable = 8;
    }

    public y(String s, String s1, long v, String s2, String s3, String s4, String s5, OcafeImage ocafeImage0, String s6, String s7, String s8, int v1, OffsetDateTime offsetDateTime0, OffsetDateTime offsetDateTime1, boolean z) {
        A.checkNotNullParameter(s, "commentId");
        A.checkNotNullParameter(s1, "postId");
        A.checkNotNullParameter(s2, "tableName");
        A.checkNotNullParameter(s3, "title");
        A.checkNotNullParameter(s4, "content");
        A.checkNotNullParameter(s5, "url");
        A.checkNotNullParameter(ocafeImage0, "image");
        A.checkNotNullParameter(s6, "emoticonUrl");
        A.checkNotNullParameter(s7, "postUrl");
        A.checkNotNullParameter(s8, "nickname");
        A.checkNotNullParameter(offsetDateTime0, "createdAt");
        A.checkNotNullParameter(offsetDateTime1, "updatedAt");
        super();
        this.a = s;
        this.b = s1;
        this.c = v;
        this.d = s2;
        this.e = s3;
        this.f = s4;
        this.g = s5;
        this.h = ocafeImage0;
        this.i = s6;
        this.j = s7;
        this.k = s8;
        this.l = v1;
        this.m = offsetDateTime0;
        this.n = offsetDateTime1;
        this.o = z;
    }

    public final String component1() {
        return this.a;
    }

    public final String component10() {
        return this.j;
    }

    public final String component11() {
        return this.k;
    }

    public final int component12() {
        return this.l;
    }

    public final OffsetDateTime component13() {
        return this.m;
    }

    public final OffsetDateTime component14() {
        return this.n;
    }

    public final boolean component15() {
        return this.o;
    }

    public final String component2() {
        return this.b;
    }

    public final long component3() {
        return this.c;
    }

    public final String component4() {
        return this.d;
    }

    public final String component5() {
        return this.e;
    }

    public final String component6() {
        return this.f;
    }

    public final String component7() {
        return this.g;
    }

    public final OcafeImage component8() {
        return this.h;
    }

    public final String component9() {
        return this.i;
    }

    public final y copy(String s, String s1, long v, String s2, String s3, String s4, String s5, OcafeImage ocafeImage0, String s6, String s7, String s8, int v1, OffsetDateTime offsetDateTime0, OffsetDateTime offsetDateTime1, boolean z) {
        A.checkNotNullParameter(s, "commentId");
        A.checkNotNullParameter(s1, "postId");
        A.checkNotNullParameter(s2, "tableName");
        A.checkNotNullParameter(s3, "title");
        A.checkNotNullParameter(s4, "content");
        A.checkNotNullParameter(s5, "url");
        A.checkNotNullParameter(ocafeImage0, "image");
        A.checkNotNullParameter(s6, "emoticonUrl");
        A.checkNotNullParameter(s7, "postUrl");
        A.checkNotNullParameter(s8, "nickname");
        A.checkNotNullParameter(offsetDateTime0, "createdAt");
        A.checkNotNullParameter(offsetDateTime1, "updatedAt");
        return new y(s, s1, v, s2, s3, s4, s5, ocafeImage0, s6, s7, s8, v1, offsetDateTime0, offsetDateTime1, z);
    }

    public static y copy$default(y y0, String s, String s1, long v, String s2, String s3, String s4, String s5, OcafeImage ocafeImage0, String s6, String s7, String s8, int v1, OffsetDateTime offsetDateTime0, OffsetDateTime offsetDateTime1, boolean z, int v2, Object object0) {
        String s9 = (v2 & 1) == 0 ? s : y0.a;
        String s10 = (v2 & 2) == 0 ? s1 : y0.b;
        long v3 = (v2 & 4) == 0 ? v : y0.c;
        String s11 = (v2 & 8) == 0 ? s2 : y0.d;
        String s12 = (v2 & 16) == 0 ? s3 : y0.e;
        String s13 = (v2 & 0x20) == 0 ? s4 : y0.f;
        String s14 = (v2 & 0x40) == 0 ? s5 : y0.g;
        OcafeImage ocafeImage1 = (v2 & 0x80) == 0 ? ocafeImage0 : y0.h;
        String s15 = (v2 & 0x100) == 0 ? s6 : y0.i;
        String s16 = (v2 & 0x200) == 0 ? s7 : y0.j;
        String s17 = (v2 & 0x400) == 0 ? s8 : y0.k;
        int v4 = (v2 & 0x800) == 0 ? v1 : y0.l;
        OffsetDateTime offsetDateTime2 = (v2 & 0x1000) == 0 ? offsetDateTime0 : y0.m;
        OffsetDateTime offsetDateTime3 = (v2 & 0x2000) == 0 ? offsetDateTime1 : y0.n;
        return (v2 & 0x4000) == 0 ? y0.copy(s9, s10, v3, s11, s12, s13, s14, ocafeImage1, s15, s16, s17, v4, offsetDateTime2, offsetDateTime3, z) : y0.copy(s9, s10, v3, s11, s12, s13, s14, ocafeImage1, s15, s16, s17, v4, offsetDateTime2, offsetDateTime3, y0.o);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof y)) {
            return false;
        }
        if(!A.areEqual(this.a, ((y)object0).a)) {
            return false;
        }
        if(!A.areEqual(this.b, ((y)object0).b)) {
            return false;
        }
        if(this.c != ((y)object0).c) {
            return false;
        }
        if(!A.areEqual(this.d, ((y)object0).d)) {
            return false;
        }
        if(!A.areEqual(this.e, ((y)object0).e)) {
            return false;
        }
        if(!A.areEqual(this.f, ((y)object0).f)) {
            return false;
        }
        if(!A.areEqual(this.g, ((y)object0).g)) {
            return false;
        }
        if(!A.areEqual(this.h, ((y)object0).h)) {
            return false;
        }
        if(!A.areEqual(this.i, ((y)object0).i)) {
            return false;
        }
        if(!A.areEqual(this.j, ((y)object0).j)) {
            return false;
        }
        if(!A.areEqual(this.k, ((y)object0).k)) {
            return false;
        }
        if(this.l != ((y)object0).l) {
            return false;
        }
        if(!A.areEqual(this.m, ((y)object0).m)) {
            return false;
        }
        return A.areEqual(this.n, ((y)object0).n) ? this.o == ((y)object0).o : false;
    }

    public final String getCommentId() {
        return this.a;
    }

    public final String getContent() {
        return this.f;
    }

    public final OffsetDateTime getCreatedAt() {
        return this.m;
    }

    public final String getEmoticonUrl() {
        return this.i;
    }

    public final OcafeImage getImage() {
        return this.h;
    }

    public final String getNickname() {
        return this.k;
    }

    public final String getPostId() {
        return this.b;
    }

    public final String getPostUrl() {
        return this.j;
    }

    public final int getRecommendCount() {
        return this.l;
    }

    public final long getTableId() {
        return this.c;
    }

    public final String getTableName() {
        return this.d;
    }

    public final String getTitle() {
        return this.e;
    }

    public final OffsetDateTime getUpdatedAt() {
        return this.n;
    }

    public final String getUrl() {
        return this.g;
    }

    public final boolean hasThumbnail() {
        return OcafeImageKt.isNotEmpty(this.h) && this.i.length() > 0;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.o) + z.c(this.n, z.c(this.m, j0.c(this.l, j0.e(j0.e(j0.e(z.d(this.h, j0.e(j0.e(j0.e(j0.e(a.c(j0.e(this.a.hashCode() * 0x1F, 0x1F, this.b), 0x1F, this.c), 0x1F, this.d), 0x1F, this.e), 0x1F, this.f), 0x1F, this.g), 0x1F), 0x1F, this.i), 0x1F, this.j), 0x1F, this.k), 0x1F), 0x1F), 0x1F);
    }

    public final boolean isNew() {
        return this.o;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("SearchedComment(commentId=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", postId=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", tableId=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", tableName=");
        stringBuilder0.append(this.d);
        stringBuilder0.append(", title=");
        stringBuilder0.append(this.e);
        stringBuilder0.append(", content=");
        stringBuilder0.append(this.f);
        stringBuilder0.append(", url=");
        stringBuilder0.append(this.g);
        stringBuilder0.append(", image=");
        stringBuilder0.append(this.h);
        stringBuilder0.append(", emoticonUrl=");
        stringBuilder0.append(this.i);
        stringBuilder0.append(", postUrl=");
        stringBuilder0.append(this.j);
        stringBuilder0.append(", nickname=");
        stringBuilder0.append(this.k);
        stringBuilder0.append(", recommendCount=");
        stringBuilder0.append(this.l);
        stringBuilder0.append(", createdAt=");
        stringBuilder0.append(this.m);
        stringBuilder0.append(", updatedAt=");
        stringBuilder0.append(this.n);
        stringBuilder0.append(", isNew=");
        return z.l(stringBuilder0, this.o, ")");
    }
}

