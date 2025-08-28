package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles;

import androidx.compose.animation.j0;
import com.google.common.base.z;
import java.time.OffsetDateTime;
import kotlin.jvm.internal.A;

public final class e {
    public static final int $stable;
    public static final d Companion;
    public final String a;
    public final String b;
    public final int c;
    public final int d;
    public final boolean e;
    public final PostStatus f;
    public final OffsetDateTime g;
    public final boolean h;

    static {
        e.Companion = new d(null);
        e.$stable = 8;
    }

    public e(String s, String s1, int v, int v1, boolean z, PostStatus postStatus0, OffsetDateTime offsetDateTime0, boolean z1) {
        A.checkNotNullParameter(s, "postId");
        A.checkNotNullParameter(s1, "title");
        A.checkNotNullParameter(postStatus0, "status");
        A.checkNotNullParameter(offsetDateTime0, "createdAt");
        super();
        this.a = s;
        this.b = s1;
        this.c = v;
        this.d = v1;
        this.e = z;
        this.f = postStatus0;
        this.g = offsetDateTime0;
        this.h = z1;
    }

    public final String component1() {
        return this.a;
    }

    public final String component2() {
        return this.b;
    }

    public final int component3() {
        return this.c;
    }

    public final int component4() {
        return this.d;
    }

    public final boolean component5() {
        return this.e;
    }

    public final PostStatus component6() {
        return this.f;
    }

    public final OffsetDateTime component7() {
        return this.g;
    }

    public final boolean component8() {
        return this.h;
    }

    public final e copy(String s, String s1, int v, int v1, boolean z, PostStatus postStatus0, OffsetDateTime offsetDateTime0, boolean z1) {
        A.checkNotNullParameter(s, "postId");
        A.checkNotNullParameter(s1, "title");
        A.checkNotNullParameter(postStatus0, "status");
        A.checkNotNullParameter(offsetDateTime0, "createdAt");
        return new e(s, s1, v, v1, z, postStatus0, offsetDateTime0, z1);
    }

    public static e copy$default(e e0, String s, String s1, int v, int v1, boolean z, PostStatus postStatus0, OffsetDateTime offsetDateTime0, boolean z1, int v2, Object object0) {
        String s2 = (v2 & 1) == 0 ? s : e0.a;
        String s3 = (v2 & 2) == 0 ? s1 : e0.b;
        int v3 = (v2 & 4) == 0 ? v : e0.c;
        int v4 = (v2 & 8) == 0 ? v1 : e0.d;
        boolean z2 = (v2 & 16) == 0 ? z : e0.e;
        PostStatus postStatus1 = (v2 & 0x20) == 0 ? postStatus0 : e0.f;
        OffsetDateTime offsetDateTime1 = (v2 & 0x40) == 0 ? offsetDateTime0 : e0.g;
        return (v2 & 0x80) == 0 ? e0.copy(s2, s3, v3, v4, z2, postStatus1, offsetDateTime1, z1) : e0.copy(s2, s3, v3, v4, z2, postStatus1, offsetDateTime1, e0.h);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof e)) {
            return false;
        }
        if(!A.areEqual(this.a, ((e)object0).a)) {
            return false;
        }
        if(!A.areEqual(this.b, ((e)object0).b)) {
            return false;
        }
        if(this.c != ((e)object0).c) {
            return false;
        }
        if(this.d != ((e)object0).d) {
            return false;
        }
        if(this.e != ((e)object0).e) {
            return false;
        }
        if(this.f != ((e)object0).f) {
            return false;
        }
        return A.areEqual(this.g, ((e)object0).g) ? this.h == ((e)object0).h : false;
    }

    public final int getCommentCount() {
        return this.c;
    }

    public final OffsetDateTime getCreatedAt() {
        return this.g;
    }

    public final String getPostId() {
        return this.a;
    }

    public final int getRecommendCount() {
        return this.d;
    }

    public final PostStatus getStatus() {
        return this.f;
    }

    public final String getTitle() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.h) + z.c(this.g, (this.f.hashCode() + j0.f(j0.c(this.d, j0.c(this.c, j0.e(this.a.hashCode() * 0x1F, 0x1F, this.b), 0x1F), 0x1F), 0x1F, this.e)) * 0x1F, 0x1F);
    }

    public final boolean isCloseComment() {
        return this.e;
    }

    public final boolean isNew() {
        return this.h;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("OcafeProfilePostInfo(postId=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", title=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", commentCount=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", recommendCount=");
        stringBuilder0.append(this.d);
        stringBuilder0.append(", isCloseComment=");
        stringBuilder0.append(this.e);
        stringBuilder0.append(", status=");
        stringBuilder0.append(this.f);
        stringBuilder0.append(", createdAt=");
        stringBuilder0.append(this.g);
        stringBuilder0.append(", isNew=");
        return z.l(stringBuilder0, this.h, ")");
    }
}

