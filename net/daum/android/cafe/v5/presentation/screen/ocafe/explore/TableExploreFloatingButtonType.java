package net.daum.android.cafe.v5.presentation.screen.ocafe.explore;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/ocafe/explore/TableExploreFloatingButtonType;", "", "<init>", "(Ljava/lang/String;I)V", "ScrollTop", "CreateTable", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class TableExploreFloatingButtonType extends Enum {
    private static final a $ENTRIES;
    private static final TableExploreFloatingButtonType[] $VALUES;
    public static final enum TableExploreFloatingButtonType CreateTable;
    public static final enum TableExploreFloatingButtonType ScrollTop;

    private static final TableExploreFloatingButtonType[] $values() [...] // Inlined contents

    static {
        TableExploreFloatingButtonType.ScrollTop = new TableExploreFloatingButtonType("ScrollTop", 0);
        TableExploreFloatingButtonType.CreateTable = new TableExploreFloatingButtonType("CreateTable", 1);
        TableExploreFloatingButtonType[] arr_tableExploreFloatingButtonType = {TableExploreFloatingButtonType.ScrollTop, TableExploreFloatingButtonType.CreateTable};
        TableExploreFloatingButtonType.$VALUES = arr_tableExploreFloatingButtonType;
        A.checkNotNullParameter(arr_tableExploreFloatingButtonType, "entries");
        TableExploreFloatingButtonType.$ENTRIES = new EnumEntriesList(arr_tableExploreFloatingButtonType);
    }

    private TableExploreFloatingButtonType(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return TableExploreFloatingButtonType.$ENTRIES;
    }

    public static TableExploreFloatingButtonType valueOf(String s) {
        return (TableExploreFloatingButtonType)Enum.valueOf(TableExploreFloatingButtonType.class, s);
    }

    public static TableExploreFloatingButtonType[] values() {
        return (TableExploreFloatingButtonType[])TableExploreFloatingButtonType.$VALUES.clone();
    }
}

