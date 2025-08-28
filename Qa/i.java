package qa;

import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;

public final class i {
    public static final int $stable;
    public final String a;
    public final String b;
    public final String c;
    public final int d;
    public final String e;

    public i(String s, String s1, String s2, int v, String s3) {
        A.checkNotNullParameter(s1, "title");
        A.checkNotNullParameter(s2, "cafeName");
        A.checkNotNullParameter(s3, "schemeUrl");
        super();
        this.a = s;
        this.b = s1;
        this.c = s2;
        this.d = v;
        this.e = s3;
    }

    public final String component1() {
        return this.a;
    }

    public final String component2() {
        return this.b;
    }

    public final String component3() {
        return this.c;
    }

    public final int component4() {
        return this.d;
    }

    public final String component5() {
        return this.e;
    }

    public final i copy(String s, String s1, String s2, int v, String s3) {
        A.checkNotNullParameter(s1, "title");
        A.checkNotNullParameter(s2, "cafeName");
        A.checkNotNullParameter(s3, "schemeUrl");
        return new i(s, s1, s2, v, s3);
    }

    public static i copy$default(i i0, String s, String s1, String s2, int v, String s3, int v1, Object object0) {
        if((v1 & 1) != 0) {
            s = i0.a;
        }
        if((v1 & 2) != 0) {
            s1 = i0.b;
        }
        if((v1 & 4) != 0) {
            s2 = i0.c;
        }
        if((v1 & 8) != 0) {
            v = i0.d;
        }
        if((v1 & 16) != 0) {
            s3 = i0.e;
        }
        return i0.copy(s, s1, s2, v, s3);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof i)) {
            return false;
        }
        if(!A.areEqual(this.a, ((i)object0).a)) {
            return false;
        }
        if(!A.areEqual(this.b, ((i)object0).b)) {
            return false;
        }
        if(!A.areEqual(this.c, ((i)object0).c)) {
            return false;
        }
        return this.d == ((i)object0).d ? A.areEqual(this.e, ((i)object0).e) : false;
    }

    public final String getCafeName() {
        return this.c;
    }

    public final int getCommentCount() {
        return this.d;
    }

    public final String getSchemeUrl() {
        return this.e;
    }

    public final String getThumbnail() {
        return this.a;
    }

    public final String getTitle() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return this.a == null ? this.e.hashCode() + j0.c(this.d, j0.e(j0.e(0, 0x1F, this.b), 0x1F, this.c), 0x1F) : this.e.hashCode() + j0.c(this.d, j0.e(j0.e(this.a.hashCode() * 0x1F, 0x1F, this.b), 0x1F, this.c), 0x1F);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("Item(thumbnail=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", title=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", cafeName=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", commentCount=");
        stringBuilder0.append(this.d);
        stringBuilder0.append(", schemeUrl=");
        return j0.r(stringBuilder0, this.e, ")");
    }
}

