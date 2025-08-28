package net.daum.android.cafe.favorite;

public abstract class h {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[FavoriteActionResultMessageType.values().length];
        try {
            arr_v[FavoriteActionResultMessageType.SUBSCRIBED.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[FavoriteActionResultMessageType.FAVORITE_REMOVED.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[FavoriteActionResultMessageType.FAVORITE_ADDED.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[FavoriteActionResultMessageType.UNSUBSCRIBED.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        h.$EnumSwitchMapping$0 = arr_v;
    }
}

