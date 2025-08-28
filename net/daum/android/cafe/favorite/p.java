package net.daum.android.cafe.favorite;

public abstract class p {
    public static final int[] $EnumSwitchMapping$0;
    public static final int[] $EnumSwitchMapping$1;

    static {
        int[] arr_v = new int[FavoriteActionResultMessageType.values().length];
        try {
            arr_v[FavoriteActionResultMessageType.FAVORITE_ADDED.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[FavoriteActionResultMessageType.FAVORITE_REMOVED.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[FavoriteActionResultMessageType.SUBSCRIBED.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[FavoriteActionResultMessageType.UNSUBSCRIBED.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        p.$EnumSwitchMapping$0 = arr_v;
        int[] arr_v1 = new int[FavoriteToggleType.values().length];
        try {
            arr_v1[FavoriteToggleType.Subscribe.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        p.$EnumSwitchMapping$1 = arr_v1;
    }
}

