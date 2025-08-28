package net.daum.android.cafe.activity.cafe.home.edit;

import androidx.compose.animation.j0;
import com.google.common.base.z;
import kotlin.jvm.internal.A;

public final class o extends q {
    public static final int $stable;
    public final String a;
    public final String b;
    public final boolean c;
    public final boolean d;

    public o(String s, String s1, boolean z, boolean z1) {
        A.checkNotNullParameter(s, "iconImage");
        A.checkNotNullParameter(s1, "homeImage");
        super(null);
        this.a = s;
        this.b = s1;
        this.c = z;
        this.d = z1;
    }

    public final String component1() {
        return this.a;
    }

    public final String component2() {
        return this.b;
    }

    public final boolean component3() {
        return this.c;
    }

    public final boolean component4() {
        return this.d;
    }

    public final o copy(String s, String s1, boolean z, boolean z1) {
        A.checkNotNullParameter(s, "iconImage");
        A.checkNotNullParameter(s1, "homeImage");
        return new o(s, s1, z, z1);
    }

    public static o copy$default(o o0, String s, String s1, boolean z, boolean z1, int v, Object object0) {
        if((v & 1) != 0) {
            s = o0.a;
        }
        if((v & 2) != 0) {
            s1 = o0.b;
        }
        if((v & 4) != 0) {
            z = o0.c;
        }
        if((v & 8) != 0) {
            z1 = o0.d;
        }
        return o0.copy(s, s1, z, z1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof o)) {
            return false;
        }
        if(!A.areEqual(this.a, ((o)object0).a)) {
            return false;
        }
        if(!A.areEqual(this.b, ((o)object0).b)) {
            return false;
        }
        return this.c == ((o)object0).c ? this.d == ((o)object0).d : false;
    }

    public final String getHomeImage() {
        return this.b;
    }

    public final String getIconImage() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.d) + j0.f(j0.e(this.a.hashCode() * 0x1F, 0x1F, this.b), 0x1F, this.c);
    }

    public final boolean isDefaultHomeImage() {
        return this.d;
    }

    public final boolean isDefaultIconImage() {
        return this.c;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("UploadSuccess(iconImage=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", homeImage=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", isDefaultIconImage=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", isDefaultHomeImage=");
        return z.l(stringBuilder0, this.d, ")");
    }
}

