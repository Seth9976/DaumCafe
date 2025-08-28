package net.daum.android.cafe.activity.cafe.home.view;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;
import v9.k;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/activity/cafe/home/view/EntrancePagerAdapter$ViewType;", "", "<init>", "(Ljava/lang/String;I)V", "ENTRANCE_IMAGE", "ADVERTISEMENT", "NEW_ADVERTISEMENT", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class EntrancePagerAdapter.ViewType extends Enum {
    private static final a $ENTRIES;
    private static final EntrancePagerAdapter.ViewType[] $VALUES;
    public static final enum EntrancePagerAdapter.ViewType ADVERTISEMENT;
    public static final k Companion;
    public static final enum EntrancePagerAdapter.ViewType ENTRANCE_IMAGE;
    public static final enum EntrancePagerAdapter.ViewType NEW_ADVERTISEMENT;

    private static final EntrancePagerAdapter.ViewType[] $values() [...] // Inlined contents

    static {
        EntrancePagerAdapter.ViewType.ENTRANCE_IMAGE = new EntrancePagerAdapter.ViewType("ENTRANCE_IMAGE", 0);
        EntrancePagerAdapter.ViewType.ADVERTISEMENT = new EntrancePagerAdapter.ViewType("ADVERTISEMENT", 1);
        EntrancePagerAdapter.ViewType.NEW_ADVERTISEMENT = new EntrancePagerAdapter.ViewType("NEW_ADVERTISEMENT", 2);
        EntrancePagerAdapter.ViewType[] arr_entrancePagerAdapter$ViewType = {EntrancePagerAdapter.ViewType.ENTRANCE_IMAGE, EntrancePagerAdapter.ViewType.ADVERTISEMENT, EntrancePagerAdapter.ViewType.NEW_ADVERTISEMENT};
        EntrancePagerAdapter.ViewType.$VALUES = arr_entrancePagerAdapter$ViewType;
        A.checkNotNullParameter(arr_entrancePagerAdapter$ViewType, "entries");
        EntrancePagerAdapter.ViewType.$ENTRIES = new EnumEntriesList(arr_entrancePagerAdapter$ViewType);
        EntrancePagerAdapter.ViewType.Companion = new k(null);
    }

    private EntrancePagerAdapter.ViewType(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return EntrancePagerAdapter.ViewType.$ENTRIES;
    }

    public static EntrancePagerAdapter.ViewType valueOf(String s) {
        return (EntrancePagerAdapter.ViewType)Enum.valueOf(EntrancePagerAdapter.ViewType.class, s);
    }

    public static EntrancePagerAdapter.ViewType[] values() {
        return (EntrancePagerAdapter.ViewType[])EntrancePagerAdapter.ViewType.$VALUES.clone();
    }
}

