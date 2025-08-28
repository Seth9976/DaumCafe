package ua;

import net.daum.android.cafe.activity.myhome.adapter.MyFriendAdapter.Type;

public abstract class m {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[MyFriendAdapter.Type.values().length];
        try {
            arr_v[MyFriendAdapter.Type.FavFavoriteFolderHeader.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[MyFriendAdapter.Type.FavoriteFolderItem.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        m.$EnumSwitchMapping$0 = arr_v;
    }
}

