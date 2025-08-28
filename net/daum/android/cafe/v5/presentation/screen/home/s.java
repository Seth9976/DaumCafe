package net.daum.android.cafe.v5.presentation.screen.home;

import Tc.n;
import Yb.d;
import Yb.f;
import androidx.compose.animation.j0;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.InitNotice;
import net.daum.android.cafe.util.h0;
import net.daum.android.cafe.v5.presentation.model.home.HomeAdItem;
import net.daum.android.cafe.v5.presentation.model.home.HomeTopItem.LoggedIn;
import net.daum.android.cafe.v5.presentation.model.home.HomeTopItem.None;
import net.daum.android.cafe.v5.presentation.model.home.HomeTopItem.ThemeMode;
import net.daum.android.cafe.v5.presentation.model.home.HomeTopItem;

public final class s implements net.daum.android.cafe.v5.presentation.base.s {
    public static final int $stable = 8;
    public final f a;
    public final boolean b;
    public final boolean c;
    public final InitNotice d;
    public final HomeTopItem e;
    public final n f;
    public final String g;

    public s() {
        this(null, false, false, null, null, null, null, 0x7F, null);
    }

    public s(f f0, boolean z, boolean z1, InitNotice initNotice0, HomeTopItem homeTopItem0, n n0, String s) {
        A.checkNotNullParameter(f0, "loginState");
        A.checkNotNullParameter(initNotice0, "notice");
        A.checkNotNullParameter(homeTopItem0, "topItem");
        A.checkNotNullParameter(n0, "homeItems");
        A.checkNotNullParameter(s, "homeItemsKey");
        super();
        this.a = f0;
        this.b = z;
        this.c = z1;
        this.d = initNotice0;
        this.e = homeTopItem0;
        this.f = n0;
        this.g = s;
    }

    public s(f f0, boolean z, boolean z1, InitNotice initNotice0, HomeTopItem homeTopItem0, n n0, String s, int v, kotlin.jvm.internal.s s1) {
        if((v & 1) != 0) {
            f0 = d.INSTANCE;
        }
        if((v & 8) != 0) {
            initNotice0 = new InitNotice();
        }
        if((v & 16) != 0) {
            homeTopItem0 = None.INSTANCE;
        }
        if((v & 0x20) != 0) {
            n0 = new n(null, null, 3, null);
        }
        if((v & 0x40) != 0) {
            s = "";
        }
        this(f0, ((v & 2) == 0 ? z : false), ((v & 4) == 0 ? z1 : false), initNotice0, homeTopItem0, n0, s);
    }

    public final f component1() {
        return this.a;
    }

    public final boolean component2() {
        return this.b;
    }

    public final boolean component3() {
        return this.c;
    }

    public final InitNotice component4() {
        return this.d;
    }

    public final HomeTopItem component5() {
        return this.e;
    }

    public final n component6() {
        return this.f;
    }

    public final String component7() {
        return this.g;
    }

    public final s copy(f f0, boolean z, boolean z1, InitNotice initNotice0, HomeTopItem homeTopItem0, n n0, String s) {
        A.checkNotNullParameter(f0, "loginState");
        A.checkNotNullParameter(initNotice0, "notice");
        A.checkNotNullParameter(homeTopItem0, "topItem");
        A.checkNotNullParameter(n0, "homeItems");
        A.checkNotNullParameter(s, "homeItemsKey");
        return new s(f0, z, z1, initNotice0, homeTopItem0, n0, s);
    }

    public static s copy$default(s s0, f f0, boolean z, boolean z1, InitNotice initNotice0, HomeTopItem homeTopItem0, n n0, String s1, int v, Object object0) {
        if((v & 1) != 0) {
            f0 = s0.a;
        }
        if((v & 2) != 0) {
            z = s0.b;
        }
        if((v & 4) != 0) {
            z1 = s0.c;
        }
        if((v & 8) != 0) {
            initNotice0 = s0.d;
        }
        if((v & 16) != 0) {
            homeTopItem0 = s0.e;
        }
        if((v & 0x20) != 0) {
            n0 = s0.f;
        }
        if((v & 0x40) != 0) {
            s1 = s0.g;
        }
        return s0.copy(f0, z, z1, initNotice0, homeTopItem0, n0, s1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof s)) {
            return false;
        }
        if(!A.areEqual(this.a, ((s)object0).a)) {
            return false;
        }
        if(this.b != ((s)object0).b) {
            return false;
        }
        if(this.c != ((s)object0).c) {
            return false;
        }
        if(!A.areEqual(this.d, ((s)object0).d)) {
            return false;
        }
        if(!A.areEqual(this.e, ((s)object0).e)) {
            return false;
        }
        return A.areEqual(this.f, ((s)object0).f) ? A.areEqual(this.g, ((s)object0).g) : false;
    }

    public final List getAdIds() {
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: this.f.getItems()) {
            if(object0 instanceof HomeAdItem) {
                arrayList0.add(object0);
            }
        }
        List list0 = new ArrayList(i0.collectionSizeOrDefault(arrayList0, 10));
        for(Object object1: arrayList0) {
            list0.add(((HomeAdItem)object1).getId());
        }
        return list0;
    }

    public final n getHomeItems() {
        return this.f;
    }

    public final String getHomeItemsKey() {
        return this.g;
    }

    public final f getLoginState() {
        return this.a;
    }

    public final InitNotice getNotice() {
        return this.d;
    }

    public final HomeTopItem getTopItem() {
        return this.e;
    }

    @Override
    public int hashCode() {
        return this.g.hashCode() + (this.f.hashCode() + (this.e.hashCode() + (this.d.hashCode() + j0.f(j0.f(this.a.hashCode() * 0x1F, 0x1F, this.b), 0x1F, this.c)) * 0x1F) * 0x1F) * 0x1F;
    }

    public final boolean isLoggedIn() {
        return this.a.isLogin();
    }

    public final boolean isSearchTooltipVisible() {
        return this.c;
    }

    public final boolean isSettingBadgeOn() {
        return this.b;
    }

    public final boolean isSystemThemeNight() {
        return h0.INSTANCE.isNightMode();
    }

    public final boolean isTopThemeNight() {
        return !(this.e instanceof LoggedIn) || ((LoggedIn)this.e).getMode() == ThemeMode.SYSTEM ? this.isSystemThemeNight() : ((LoggedIn)this.e).getMode().isNight();
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("HomeUiState(loginState=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", isSettingBadgeOn=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", isSearchTooltipVisible=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", notice=");
        stringBuilder0.append(this.d);
        stringBuilder0.append(", topItem=");
        stringBuilder0.append(this.e);
        stringBuilder0.append(", homeItems=");
        stringBuilder0.append(this.f);
        stringBuilder0.append(", homeItemsKey=");
        return j0.r(stringBuilder0, this.g, ")");
    }
}

