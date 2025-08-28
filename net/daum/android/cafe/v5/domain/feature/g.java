package net.daum.android.cafe.v5.domain.feature;

import java.util.ArrayList;
import kotlin.L;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.coroutines.d;
import kotlin.enums.a;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.v5.data.local.CafeDataStore;
import net.daum.android.cafe.widget.cafelayout.tabbar.main.MainTab;

public final class g {
    public static final int $stable;
    public static final e Companion;
    public final CafeDataStore a;

    static {
        g.Companion = new e(null);
        g.$stable = 8;
    }

    public g(CafeDataStore cafeDataStore0) {
        A.checkNotNullParameter(cafeDataStore0, "dataStore");
        super();
        this.a = cafeDataStore0;
    }

    public final h isBadgeOnFlow(MainTab mainTab0) {
        A.checkNotNullParameter(mainTab0, "mainTab");
        return this.a.isMainTabBadgeOnFlow(mainTab0);
    }

    public final h isBadgesOnFlow() {
        a a0 = MainTab.getEntries();
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(a0, 10));
        for(Object object0: a0) {
            arrayList0.add(this.a.isMainTabBadgeOnFlow(((MainTab)object0)));
        }
        return new MainTabFeature.isBadgesOnFlow..inlined.combine.1(((h[])s0.toList(arrayList0).toArray(new h[0])));
    }

    public final Object setBadgeOn(MainTab mainTab0, boolean z, d d0) {
        Object object0 = this.a.setMainTabBadgeOn(mainTab0, z, d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

