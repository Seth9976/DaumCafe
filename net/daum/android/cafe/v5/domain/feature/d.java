package net.daum.android.cafe.v5.domain.feature;

import Ad.h;
import androidx.compose.animation.j0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.i0;
import kotlin.enums.a;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.widget.cafelayout.tabbar.main.MainTab;

public final class d {
    public static final int $stable = 8;
    public final boolean a;
    public final List b;
    public final MainTab c;

    public d() {
        this(false, null, null, 7, null);
    }

    public d(boolean z, List list0, MainTab mainTab0) {
        A.checkNotNullParameter(list0, "mainTabItems");
        A.checkNotNullParameter(mainTab0, "selectedTab");
        super();
        this.a = z;
        this.b = list0;
        this.c = mainTab0;
    }

    public d(boolean z, List list0, MainTab mainTab0, int v, s s0) {
        if((v & 1) != 0) {
            z = true;
        }
        if((v & 2) != 0) {
            a a0 = MainTab.getEntries();
            ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(a0, 10));
            for(Object object0: a0) {
                arrayList0.add(new h(((MainTab)object0), false));
            }
            list0 = arrayList0;
        }
        if((v & 4) != 0) {
            mainTab0 = MainTab.HOME;
        }
        this(z, list0, mainTab0);
    }

    public final boolean component1() {
        return this.a;
    }

    public final List component2() {
        return this.b;
    }

    public final MainTab component3() {
        return this.c;
    }

    public final d copy(boolean z, List list0, MainTab mainTab0) {
        A.checkNotNullParameter(list0, "mainTabItems");
        A.checkNotNullParameter(mainTab0, "selectedTab");
        return new d(z, list0, mainTab0);
    }

    public static d copy$default(d d0, boolean z, List list0, MainTab mainTab0, int v, Object object0) {
        if((v & 1) != 0) {
            z = d0.a;
        }
        if((v & 2) != 0) {
            list0 = d0.b;
        }
        if((v & 4) != 0) {
            mainTab0 = d0.c;
        }
        return d0.copy(z, list0, mainTab0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof d)) {
            return false;
        }
        if(this.a != ((d)object0).a) {
            return false;
        }
        return A.areEqual(this.b, ((d)object0).b) ? this.c == ((d)object0).c : false;
    }

    public final List getMainTabItems() {
        return this.b;
    }

    public final MainTab getSelectedTab() {
        return this.c;
    }

    @Override
    public int hashCode() {
        return this.c.hashCode() + j0.i(this.b, Boolean.hashCode(this.a) * 0x1F, 0x1F);
    }

    public final boolean isQuickBadgeOn() {
        Iterable iterable0 = this.b;
        if(!(iterable0 instanceof Collection) || !((Collection)iterable0).isEmpty()) {
            for(Object object0: iterable0) {
                if(((h)object0).isBadgeOn()) {
                    return true;
                }
                if(false) {
                    break;
                }
            }
        }
        return false;
    }

    public final boolean isVisible() {
        return this.a;
    }

    @Override
    public String toString() {
        return "MainTabBarState(isVisible=" + this.a + ", mainTabItems=" + this.b + ", selectedTab=" + this.c + ")";
    }
}

