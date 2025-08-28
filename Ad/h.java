package Ad;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.widget.cafelayout.tabbar.main.MainTab;

public final class h {
    public static final int $stable;
    public final MainTab a;
    public final boolean b;

    public h(MainTab mainTab0, boolean z) {
        A.checkNotNullParameter(mainTab0, "mainTab");
        super();
        this.a = mainTab0;
        this.b = z;
    }

    public final MainTab component1() {
        return this.a;
    }

    public final boolean component2() {
        return this.b;
    }

    public final h copy(MainTab mainTab0, boolean z) {
        A.checkNotNullParameter(mainTab0, "mainTab");
        return new h(mainTab0, z);
    }

    public static h copy$default(h h0, MainTab mainTab0, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            mainTab0 = h0.a;
        }
        if((v & 2) != 0) {
            z = h0.b;
        }
        return h0.copy(mainTab0, z);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof h)) {
            return false;
        }
        return this.a == ((h)object0).a ? this.b == ((h)object0).b : false;
    }

    public final MainTab getMainTab() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.b) + this.a.hashCode() * 0x1F;
    }

    public final boolean isBadgeOn() {
        return this.b;
    }

    @Override
    public String toString() {
        return "MainTabItem(mainTab=" + this.a + ", isBadgeOn=" + this.b + ")";
    }
}

