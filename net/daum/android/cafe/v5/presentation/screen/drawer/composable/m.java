package net.daum.android.cafe.v5.presentation.screen.drawer.composable;

import net.daum.android.cafe.v5.domain.model.OcafeSideMenuSection;

public abstract class m {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[OcafeSideMenuSection.values().length];
        try {
            arr_v[OcafeSideMenuSection.RecentlyVisited.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[OcafeSideMenuSection.Favorite.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[OcafeSideMenuSection.CreatedTables.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        m.$EnumSwitchMapping$0 = arr_v;
    }
}

