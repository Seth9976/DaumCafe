package net.daum.android.cafe.v5.domain.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000E\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000B"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/OcafeSideMenuSection;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "RecentlyVisited", "Favorite", "CreatedTables", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OcafeSideMenuSection extends Enum {
    private static final a $ENTRIES;
    private static final OcafeSideMenuSection[] $VALUES;
    public static final enum OcafeSideMenuSection CreatedTables;
    public static final enum OcafeSideMenuSection Favorite;
    public static final enum OcafeSideMenuSection RecentlyVisited;
    private final String key;

    private static final OcafeSideMenuSection[] $values() [...] // Inlined contents

    static {
        OcafeSideMenuSection.RecentlyVisited = new OcafeSideMenuSection("RecentlyVisited", 0, "SIDE_MENU_FOLD_RECENT");
        OcafeSideMenuSection.Favorite = new OcafeSideMenuSection("Favorite", 1, "SIDE_MENU_FOLD_FAVORITE");
        OcafeSideMenuSection.CreatedTables = new OcafeSideMenuSection("CreatedTables", 2, "SIDE_MENU_FOLD_CREATED");
        OcafeSideMenuSection[] arr_ocafeSideMenuSection = {OcafeSideMenuSection.RecentlyVisited, OcafeSideMenuSection.Favorite, OcafeSideMenuSection.CreatedTables};
        OcafeSideMenuSection.$VALUES = arr_ocafeSideMenuSection;
        A.checkNotNullParameter(arr_ocafeSideMenuSection, "entries");
        OcafeSideMenuSection.$ENTRIES = new EnumEntriesList(arr_ocafeSideMenuSection);
    }

    private OcafeSideMenuSection(String s, int v, String s1) {
        super(s, v);
        this.key = s1;
    }

    public static a getEntries() {
        return OcafeSideMenuSection.$ENTRIES;
    }

    public final String getKey() {
        return this.key;
    }

    public static OcafeSideMenuSection valueOf(String s) {
        return (OcafeSideMenuSection)Enum.valueOf(OcafeSideMenuSection.class, s);
    }

    public static OcafeSideMenuSection[] values() {
        return (OcafeSideMenuSection[])OcafeSideMenuSection.$VALUES.clone();
    }
}

