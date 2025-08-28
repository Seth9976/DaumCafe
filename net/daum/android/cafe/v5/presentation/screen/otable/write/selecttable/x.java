package net.daum.android.cafe.v5.presentation.screen.otable.write.selecttable;

import net.daum.android.cafe.v5.presentation.model.WriteSelectTableListType;

public abstract class x {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[WriteSelectTableListType.values().length];
        try {
            arr_v[WriteSelectTableListType.Recommend.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[WriteSelectTableListType.RecentlyVisited.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[WriteSelectTableListType.Favorite.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[WriteSelectTableListType.CreatedTables.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        x.$EnumSwitchMapping$0 = arr_v;
    }
}

