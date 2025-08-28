package id;

import androidx.compose.animation.j0;
import com.google.common.base.z;
import kotlin.jvm.internal.s;

public final class b {
    public static final int $stable;
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public b() {
        this(false, false, false, 7, null);
    }

    public b(boolean z, boolean z1, boolean z2) {
        super();
        this.a = z;
        this.b = z1;
        this.c = z2;
    }

    public b(boolean z, boolean z1, boolean z2, int v, s s0) {
        if((v & 1) != 0) {
            z = true;
        }
        if((v & 2) != 0) {
            z1 = true;
        }
        if((v & 4) != 0) {
            z2 = true;
        }
        this(z, z1, z2);
    }

    public final boolean component1() {
        return this.a;
    }

    public final boolean component2() {
        return this.b;
    }

    public final boolean component3() {
        return this.c;
    }

    public final b copy(boolean z, boolean z1, boolean z2) {
        return new b(z, z1, z2);
    }

    public static b copy$default(b b0, boolean z, boolean z1, boolean z2, int v, Object object0) {
        if((v & 1) != 0) {
            z = b0.a;
        }
        if((v & 2) != 0) {
            z1 = b0.b;
        }
        if((v & 4) != 0) {
            z2 = b0.c;
        }
        return b0.copy(z, z1, z2);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof b)) {
            return false;
        }
        if(this.a != ((b)object0).a) {
            return false;
        }
        return this.b == ((b)object0).b ? this.c == ((b)object0).c : false;
    }

    public final boolean getToFirstCommentEnabled() {
        return this.c;
    }

    public final boolean getWriteEnabled() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.c) + j0.f(Boolean.hashCode(this.a) * 0x1F, 0x1F, this.b);
    }

    public final boolean isVisible() {
        return this.a;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("CommentsBottomTabBarState(isVisible=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", writeEnabled=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", toFirstCommentEnabled=");
        return z.l(stringBuilder0, this.c, ")");
    }
}

