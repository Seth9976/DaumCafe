package Vc;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.widget.cafelayout.tabbar.main.MainTab;

public final class w implements N {
    public static final int $stable;
    public final MainTab a;

    public w(MainTab mainTab0) {
        A.checkNotNullParameter(mainTab0, "tab");
        super();
        this.a = mainTab0;
    }

    public final MainTab component1() {
        return this.a;
    }

    public final w copy(MainTab mainTab0) {
        A.checkNotNullParameter(mainTab0, "tab");
        return new w(mainTab0);
    }

    public static w copy$default(w w0, MainTab mainTab0, int v, Object object0) {
        if((v & 1) != 0) {
            mainTab0 = w0.a;
        }
        return w0.copy(mainTab0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof w ? this.a == ((w)object0).a : false;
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
        return "GoMainTab(tab=" + this.a + ")";
    }
}

