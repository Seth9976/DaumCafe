package net.daum.android.cafe.activity.homemain;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.widget.cafelayout.tabbar.main.MainTab;

public final class b extends f {
    public static final int $stable;
    public final MainTab a;

    public b(MainTab mainTab0) {
        A.checkNotNullParameter(mainTab0, "tab");
        super(null);
        this.a = mainTab0;
    }

    public final MainTab component1() {
        return this.a;
    }

    public final b copy(MainTab mainTab0) {
        A.checkNotNullParameter(mainTab0, "tab");
        return new b(mainTab0);
    }

    public static b copy$default(b b0, MainTab mainTab0, int v, Object object0) {
        if((v & 1) != 0) {
            mainTab0 = b0.a;
        }
        return b0.copy(mainTab0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof b ? this.a == ((b)object0).a : false;
    }

    public final MainTab getTab() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return "MoveToTab(tab=" + this.a + ")";
    }
}

