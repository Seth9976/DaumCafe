package ua;

import net.daum.android.cafe.activity.myhome.adapter.MyBoardAdapter.Type;

public abstract class d {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[MyBoardAdapter.Type.values().length];
        try {
            arr_v[MyBoardAdapter.Type.FavFavoriteFolderHeader.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[MyBoardAdapter.Type.FavoriteFolderItem.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        d.$EnumSwitchMapping$0 = arr_v;
    }
}

