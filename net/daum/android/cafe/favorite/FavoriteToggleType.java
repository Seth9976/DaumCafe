package net.daum.android.cafe.favorite;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lnet/daum/android/cafe/favorite/FavoriteToggleType;", "", "<init>", "(Ljava/lang/String;I)V", "Favorite", "Subscribe", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class FavoriteToggleType extends Enum {
    private static final a $ENTRIES;
    private static final FavoriteToggleType[] $VALUES;
    public static final enum FavoriteToggleType Favorite;
    public static final enum FavoriteToggleType Subscribe;

    private static final FavoriteToggleType[] $values() [...] // Inlined contents

    static {
        FavoriteToggleType.Favorite = new FavoriteToggleType("Favorite", 0);
        FavoriteToggleType.Subscribe = new FavoriteToggleType("Subscribe", 1);
        FavoriteToggleType[] arr_favoriteToggleType = {FavoriteToggleType.Favorite, FavoriteToggleType.Subscribe};
        FavoriteToggleType.$VALUES = arr_favoriteToggleType;
        A.checkNotNullParameter(arr_favoriteToggleType, "entries");
        FavoriteToggleType.$ENTRIES = new EnumEntriesList(arr_favoriteToggleType);
    }

    private FavoriteToggleType(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return FavoriteToggleType.$ENTRIES;
    }

    public static FavoriteToggleType valueOf(String s) {
        return (FavoriteToggleType)Enum.valueOf(FavoriteToggleType.class, s);
    }

    public static FavoriteToggleType[] values() {
        return (FavoriteToggleType[])FavoriteToggleType.$VALUES.clone();
    }
}

