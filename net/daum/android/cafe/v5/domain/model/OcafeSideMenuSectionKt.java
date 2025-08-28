package net.daum.android.cafe.v5.domain.model;

import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.G0;
import kotlin.t;

@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u000B\n\u0002\b\u0004\u001A0\u0010\u0000\u001A\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u00032\b\b\u0002\u0010\u0006\u001A\u00020\u0003¨\u0006\u0007"}, d2 = {"createSideMenuFoldedInfo", "", "Lnet/daum/android/cafe/v5/domain/model/OcafeSideMenuSection;", "", "recentFolded", "favoriteFolded", "createdFolded", "app_prodRelease"}, k = 2, mv = {2, 2, 0}, xi = 0x30)
public final class OcafeSideMenuSectionKt {
    public static final Map createSideMenuFoldedInfo(boolean z, boolean z1, boolean z2) {
        return G0.mapOf(new Pair[]{t.to(OcafeSideMenuSection.RecentlyVisited, Boolean.valueOf(z)), t.to(OcafeSideMenuSection.Favorite, Boolean.valueOf(z1)), t.to(OcafeSideMenuSection.CreatedTables, Boolean.valueOf(z2))});
    }

    public static Map createSideMenuFoldedInfo$default(boolean z, boolean z1, boolean z2, int v, Object object0) {
        if((v & 1) != 0) {
            z = false;
        }
        if((v & 2) != 0) {
            z1 = false;
        }
        if((v & 4) != 0) {
            z2 = false;
        }
        return OcafeSideMenuSectionKt.createSideMenuFoldedInfo(z, z1, z2);
    }
}

