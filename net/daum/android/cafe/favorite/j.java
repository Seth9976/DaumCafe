package net.daum.android.cafe.favorite;

public abstract class j {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[FavoriteToggleType.values().length];
        try {
            arr_v[FavoriteToggleType.Favorite.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[FavoriteToggleType.Subscribe.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        j.$EnumSwitchMapping$0 = arr_v;
    }
}

