package net.daum.android.cafe.activity.myfeed.bookmark;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.activity.myfeed.event.TabBar;

public final class a {
    public static final int $stable;
    public final TabBar a;
    public final boolean b;

    public a() {
        this(null, false, 3, null);
    }

    public a(TabBar tabBar0, boolean z) {
        A.checkNotNullParameter(tabBar0, "tabBar");
        super();
        this.a = tabBar0;
        this.b = z;
    }

    public a(TabBar tabBar0, boolean z, int v, s s0) {
        if((v & 1) != 0) {
            tabBar0 = TabBar.DEFAULT;
        }
        if((v & 2) != 0) {
            z = true;
        }
        this(tabBar0, z);
    }

    public final TabBar component1() {
        return this.a;
    }

    public final boolean component2() {
        return this.b;
    }

    public final a copy(TabBar tabBar0, boolean z) {
        A.checkNotNullParameter(tabBar0, "tabBar");
        return new a(tabBar0, z);
    }

    public static a copy$default(a a0, TabBar tabBar0, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            tabBar0 = a0.a;
        }
        if((v & 2) != 0) {
            z = a0.b;
        }
        return a0.copy(tabBar0, z);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof a)) {
            return false;
        }
        return this.a == ((a)object0).a ? this.b == ((a)object0).b : false;
    }

    public final boolean getClearEnabled() {
        return this.b;
    }

    public final TabBar getTabBar() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.b) + this.a.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "BookmarkBottomBarState(tabBar=" + this.a + ", clearEnabled=" + this.b + ")";
    }
}

