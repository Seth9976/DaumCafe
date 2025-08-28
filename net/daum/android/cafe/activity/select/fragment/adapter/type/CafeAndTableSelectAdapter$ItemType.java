package net.daum.android.cafe.activity.select.fragment.adapter.type;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0082\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/activity/select/fragment/adapter/type/CafeAndTableSelectAdapter$ItemType;", "", "<init>", "(Ljava/lang/String;I)V", "Label", "Cafe", "Otable", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
final class CafeAndTableSelectAdapter.ItemType extends Enum {
    private static final a $ENTRIES;
    private static final CafeAndTableSelectAdapter.ItemType[] $VALUES;
    public static final enum CafeAndTableSelectAdapter.ItemType Cafe;
    public static final h Companion;
    public static final enum CafeAndTableSelectAdapter.ItemType Label;
    public static final enum CafeAndTableSelectAdapter.ItemType Otable;

    private static final CafeAndTableSelectAdapter.ItemType[] $values() [...] // Inlined contents

    static {
        CafeAndTableSelectAdapter.ItemType.Label = new CafeAndTableSelectAdapter.ItemType("Label", 0);
        CafeAndTableSelectAdapter.ItemType.Cafe = new CafeAndTableSelectAdapter.ItemType("Cafe", 1);
        CafeAndTableSelectAdapter.ItemType.Otable = new CafeAndTableSelectAdapter.ItemType("Otable", 2);
        CafeAndTableSelectAdapter.ItemType[] arr_cafeAndTableSelectAdapter$ItemType = {CafeAndTableSelectAdapter.ItemType.Label, CafeAndTableSelectAdapter.ItemType.Cafe, CafeAndTableSelectAdapter.ItemType.Otable};
        CafeAndTableSelectAdapter.ItemType.$VALUES = arr_cafeAndTableSelectAdapter$ItemType;
        A.checkNotNullParameter(arr_cafeAndTableSelectAdapter$ItemType, "entries");
        CafeAndTableSelectAdapter.ItemType.$ENTRIES = new EnumEntriesList(arr_cafeAndTableSelectAdapter$ItemType);
        CafeAndTableSelectAdapter.ItemType.Companion = new h(null);
    }

    private CafeAndTableSelectAdapter.ItemType(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return CafeAndTableSelectAdapter.ItemType.$ENTRIES;
    }

    public static CafeAndTableSelectAdapter.ItemType valueOf(String s) {
        return (CafeAndTableSelectAdapter.ItemType)Enum.valueOf(CafeAndTableSelectAdapter.ItemType.class, s);
    }

    public static CafeAndTableSelectAdapter.ItemType[] values() {
        return (CafeAndTableSelectAdapter.ItemType[])CafeAndTableSelectAdapter.ItemType.$VALUES.clone();
    }
}

