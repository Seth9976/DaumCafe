package net.daum.android.cafe.external.tiara;

import androidx.compose.animation.j0;
import com.google.common.base.z;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class n {
    public static final int $stable;
    public final Section a;
    public final Page b;
    public final Page c;
    public final boolean d;
    public final boolean e;

    public n(Section section0, Page page0, Page page1, boolean z, boolean z1) {
        A.checkNotNullParameter(section0, "section");
        A.checkNotNullParameter(page0, "page");
        super();
        this.a = section0;
        this.b = page0;
        this.c = page1;
        this.d = z;
        this.e = z1;
    }

    public n(Section section0, Page page0, Page page1, boolean z, boolean z1, int v, s s0) {
        if((v & 4) != 0) {
            page1 = null;
        }
        this(section0, page0, page1, ((v & 8) == 0 ? z : false), ((v & 16) == 0 ? z1 : false));
    }

    public final Section component1() {
        return this.a;
    }

    public final Page component2() {
        return this.b;
    }

    public final Page component3() {
        return this.c;
    }

    public final boolean component4() {
        return this.d;
    }

    public final boolean component5() {
        return this.e;
    }

    public final n copy(Section section0, Page page0, Page page1, boolean z, boolean z1) {
        A.checkNotNullParameter(section0, "section");
        A.checkNotNullParameter(page0, "page");
        return new n(section0, page0, page1, z, z1);
    }

    public static n copy$default(n n0, Section section0, Page page0, Page page1, boolean z, boolean z1, int v, Object object0) {
        if((v & 1) != 0) {
            section0 = n0.a;
        }
        if((v & 2) != 0) {
            page0 = n0.b;
        }
        if((v & 4) != 0) {
            page1 = n0.c;
        }
        if((v & 8) != 0) {
            z = n0.d;
        }
        if((v & 16) != 0) {
            z1 = n0.e;
        }
        return n0.copy(section0, page0, page1, z, z1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof n)) {
            return false;
        }
        if(this.a != ((n)object0).a) {
            return false;
        }
        if(this.b != ((n)object0).b) {
            return false;
        }
        if(this.c != ((n)object0).c) {
            return false;
        }
        return this.d == ((n)object0).d ? this.e == ((n)object0).e : false;
    }

    public final Page getPage() {
        return this.b;
    }

    public final Section getSection() {
        return this.a;
    }

    public final Page getUserActionPage() {
        return this.c;
    }

    @Override
    public int hashCode() {
        int v = this.a.hashCode();
        int v1 = this.b.hashCode();
        return this.c == null ? Boolean.hashCode(this.e) + j0.f((v1 + v * 0x1F) * 961, 0x1F, this.d) : Boolean.hashCode(this.e) + j0.f(((v1 + v * 0x1F) * 0x1F + this.c.hashCode()) * 0x1F, 0x1F, this.d);
    }

    public final boolean isEnabledPV() {
        return this.d;
    }

    public final boolean isEnabledUsage() {
        return this.e;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("TiaraSection(section=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", page=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", userActionPage=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", isEnabledPV=");
        stringBuilder0.append(this.d);
        stringBuilder0.append(", isEnabledUsage=");
        return z.l(stringBuilder0, this.e, ")");
    }
}

