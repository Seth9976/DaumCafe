package od;

import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.presentation.screen.otable.post.w0;

public final class d {
    public static final int $stable;
    public final w0 a;
    public final boolean b;
    public final int c;
    public final boolean d;

    public d() {
        this(null, false, 0, false, 15, null);
    }

    public d(w0 w00, boolean z, int v, boolean z1) {
        super();
        this.a = w00;
        this.b = z;
        this.c = v;
        this.d = z1;
    }

    public d(w0 w00, boolean z, int v, boolean z1, int v1, s s0) {
        if((v1 & 1) != 0) {
            w00 = null;
        }
        if((v1 & 2) != 0) {
            z = true;
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        if((v1 & 8) != 0) {
            z1 = true;
        }
        this(w00, z, v, z1);
    }

    public final w0 component1() {
        return this.a;
    }

    public final int component3() {
        return this.c;
    }

    public final boolean component4() {
        return this.d;
    }

    public final d copy(w0 w00, boolean z, int v, boolean z1) {
        return new d(w00, z, v, z1);
    }

    public static d copy$default(d d0, w0 w00, boolean z, int v, boolean z1, int v1, Object object0) {
        if((v1 & 1) != 0) {
            w00 = d0.a;
        }
        if((v1 & 2) != 0) {
            z = d0.b;
        }
        if((v1 & 4) != 0) {
            v = d0.c;
        }
        if((v1 & 8) != 0) {
            z1 = d0.d;
        }
        return d0.copy(w00, z, v, z1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof d)) {
            return false;
        }
        if(!A.areEqual(this.a, ((d)object0).a)) {
            return false;
        }
        if(this.b != ((d)object0).b) {
            return false;
        }
        return this.c == ((d)object0).c ? this.d == ((d)object0).d : false;
    }

    public final int getCommentCount() {
        return this.c;
    }

    public final boolean getMoreEnabled() {
        return this.d;
    }

    public final w0 getType() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a == null ? Boolean.hashCode(this.d) + j0.c(this.c, j0.f(0, 0x1F, this.b), 0x1F) : Boolean.hashCode(this.d) + j0.c(this.c, j0.f(this.a.hashCode() * 0x1F, 0x1F, this.b), 0x1F);
    }

    public final boolean isVisible() {
        return this.a != null && this.b;
    }

    @Override
    public String toString() {
        return "OtablePostBottomTabBarState(type=" + this.a + ", isVisible=" + this.b + ", commentCount=" + this.c + ", moreEnabled=" + this.d + ")";
    }
}

