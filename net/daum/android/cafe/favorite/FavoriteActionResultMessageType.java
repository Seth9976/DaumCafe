package net.daum.android.cafe.favorite;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\n"}, d2 = {"Lnet/daum/android/cafe/favorite/FavoriteActionResultMessageType;", "", "<init>", "(Ljava/lang/String;I)V", "NONE", "FAVORITE_REMOVED", "FAVORITE_ADDED", "SUBSCRIBED", "UNSUBSCRIBED", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class FavoriteActionResultMessageType extends Enum {
    private static final a $ENTRIES;
    private static final FavoriteActionResultMessageType[] $VALUES;
    public static final l Companion;
    public static final enum FavoriteActionResultMessageType FAVORITE_ADDED;
    public static final enum FavoriteActionResultMessageType FAVORITE_REMOVED;
    public static final enum FavoriteActionResultMessageType NONE;
    public static final enum FavoriteActionResultMessageType SUBSCRIBED;
    public static final enum FavoriteActionResultMessageType UNSUBSCRIBED;

    private static final FavoriteActionResultMessageType[] $values() [...] // Inlined contents

    static {
        FavoriteActionResultMessageType.NONE = new FavoriteActionResultMessageType("NONE", 0);
        FavoriteActionResultMessageType.FAVORITE_REMOVED = new FavoriteActionResultMessageType("FAVORITE_REMOVED", 1);
        FavoriteActionResultMessageType.FAVORITE_ADDED = new FavoriteActionResultMessageType("FAVORITE_ADDED", 2);
        FavoriteActionResultMessageType.SUBSCRIBED = new FavoriteActionResultMessageType("SUBSCRIBED", 3);
        FavoriteActionResultMessageType.UNSUBSCRIBED = new FavoriteActionResultMessageType("UNSUBSCRIBED", 4);
        FavoriteActionResultMessageType[] arr_favoriteActionResultMessageType = {FavoriteActionResultMessageType.NONE, FavoriteActionResultMessageType.FAVORITE_REMOVED, FavoriteActionResultMessageType.FAVORITE_ADDED, FavoriteActionResultMessageType.SUBSCRIBED, FavoriteActionResultMessageType.UNSUBSCRIBED};
        FavoriteActionResultMessageType.$VALUES = arr_favoriteActionResultMessageType;
        A.checkNotNullParameter(arr_favoriteActionResultMessageType, "entries");
        FavoriteActionResultMessageType.$ENTRIES = new EnumEntriesList(arr_favoriteActionResultMessageType);
        FavoriteActionResultMessageType.Companion = new l(null);
    }

    private FavoriteActionResultMessageType(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return FavoriteActionResultMessageType.$ENTRIES;
    }

    public static FavoriteActionResultMessageType valueOf(String s) {
        return (FavoriteActionResultMessageType)Enum.valueOf(FavoriteActionResultMessageType.class, s);
    }

    public static FavoriteActionResultMessageType[] values() {
        return (FavoriteActionResultMessageType[])FavoriteActionResultMessageType.$VALUES.clone();
    }
}

